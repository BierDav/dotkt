using System;
using System.Collections.Generic;
using System.Collections.Immutable;
using DotKt.Bir;
using DotKt.Bir.Lowering;

// Source recognition's lexical walk, shared by passes that consume source type
// facts. Statement-vector boundaries come from the maintained owning schema.
static partial class SourceGraphRewrite
{
    internal static BirGraphValue Rewrite(BirGraphValue root,
        Func<BirGraphValue, IReadOnlyDictionary<string, TypeNode>, BirGraphValue> rewrite)
    {
        ArgumentNullException.ThrowIfNull(rewrite);
        return Walk(root, ImmutableDictionary.Create<string, TypeNode>(StringComparer.Ordinal));

        BirGraphValue Walk(BirGraphValue node, ImmutableDictionary<string, TypeNode> scope)
        {
            if (node == null || node is IBirExecutablePayload) return node;
            var childScope = scope;
            node.VisitSourceParameters((name, type) => childScope = childScope.SetItem(name, type));
            node.VisitSourceChildren(slot => slot.Replace(Walk(slot.Value, childScope)), region => {
                var current = childScope;
                var statements = region.Statements;
                for (var index = 0; index < statements.Length; index++)
                {
                    statements[index] = (IBirStatement)Walk((BirGraphValue)statements[index], current);
                    if (statements[index] is BirVariable { Name.HasValue: true, Type.HasValue: true } variable)
                        current = current.SetItem(variable.Name.Value, variable.Type.Value);
                }
                if (region.Result is { } result) result.Replace(Walk(result.Value, current));
            });
            return rewrite(node, scope);
        }
    }

    // The same environment for an in-place walk that keeps its own fact per
    // declaration. The visitor returns the environment of the next statement.
    internal static void VisitChildren<T>(BirGraphValue node, ImmutableDictionary<string, T> scope,
        Func<BirGraphSlot, ImmutableDictionary<string, T>, ImmutableDictionary<string, T>> visit)
    {
        node.VisitSourceParameters((name, _) => scope = scope.Remove(name));
        var bound = node switch {
            BirForIn loop => loop.Var.OrDefault(), BirForArray loop => loop.Var.OrDefault(),
            BirFor loop => loop.Var.OrDefault(), BirForRange loop => loop.Var.OrDefault(),
            BirCatch handler => handler.Var.OrDefault(), _ => null,
        };
        // A constructor's prologue runs first. Its delegation arguments and its body read the locals it declares.
        var prologue = (node as BirConstructor)?.PreStmts.OrDefault();
        if (prologue != null) scope = Statements(prologue, scope);
        node.VisitSourceChildren(slot => visit(slot, scope), region => {
            if (prologue != null && ReferenceEquals(region.Statements, prologue)) return;
            var current = Statements(region.Statements, bound == null ? scope : scope.Remove(bound));
            if (region.Result is { } result) visit(result, current);
        });

        ImmutableDictionary<string, T> Statements(IBirStatement[] statements, ImmutableDictionary<string, T> current)
        {
            for (var index = 0; index < statements.Length; index++)
            {
                var at = index;
                current = visit(new BirGraphSlot(() => (BirGraphValue)statements[at],
                    replacement => statements[at] = (IBirStatement)replacement), current);
            }
            return current;
        }
    }

    // Whether anything in `owner`, the node that holds this declaration, assigns the local it declares. This reads
    // the tree being walked: lowering copies and moves declarations, so an answer kept per declaration gets lost.
    internal static bool Reassigns(BirGraphValue owner, BirVariable declaration)
    {
        var found = false;
        VisitChildren(owner, ImmutableDictionary.Create<string, bool>(StringComparer.Ordinal), Visit);
        return found;

        ImmutableDictionary<string, bool> Visit(BirGraphSlot slot, ImmutableDictionary<string, bool> scope)
        {
            var node = slot.Value;
            if (node is null or IBirExecutablePayload) return scope;
            found |= node is BirSetLocal { Name.HasValue: true } write && scope.ContainsKey(write.Name.Value);
            VisitChildren(node, scope, Visit);
            return node is not BirVariable { Name.HasValue: true } local ? scope
                : ReferenceEquals(local, declaration) ? scope.SetItem(local.Name.Value, true) : scope.Remove(local.Name.Value);
        }
    }
}
