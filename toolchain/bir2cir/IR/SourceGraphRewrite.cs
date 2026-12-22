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
        var childScope = scope;
        node.VisitSourceParameters((name, _) => childScope = childScope.Remove(name));
        var bound = node switch {
            BirForIn loop => loop.Var.OrDefault(), BirForArray loop => loop.Var.OrDefault(),
            BirCatch handler => handler.Var.OrDefault(), _ => null,
        };
        node.VisitSourceChildren(slot => visit(slot, childScope), region => {
            var current = bound == null ? childScope : childScope.Remove(bound);
            var statements = region.Statements;
            for (var index = 0; index < statements.Length; index++)
            {
                var at = index;
                current = visit(new BirGraphSlot(() => (BirGraphValue)statements[at],
                    replacement => statements[at] = (IBirStatement)replacement), current);
            }
            if (region.Result is { } result) visit(result, current);
        });
    }
}
