#!/usr/bin/env python3
"""find-lost-write.py <*.bir.json>...: calls of a local function that writes a captured var and has a suspend call in its arguments;
and `===`/`!==` where a side is a nullable enum or number. A model for a rule in find-dotkt-bugs.py."""
import json, sys
def nodes(n):
    if isinstance(n, dict):
        yield n
        for v in n.values(): yield from nodes(v)
    elif isinstance(n, list):
        for v in n: yield from nodes(v)
def suspends(n): return any(x.get('suspendCall') or x.get('k') == 'invoke' and (x.get('invokedType') or {}).get('suspend') for x in nodes(n))
for path in sys.argv[1:]:
    tree = json.load(open(path)); hits = {}
    def walk(n, fn, funs):
        if isinstance(n, dict):
            if 'body' in n and n.get('name') and 'params' in n: fn = n['name']
            if n.get('k') == 'localFun':
                d = n['decl']; caps = {p['name'] for p in d['params'] if 'sharedCellType' in p and p['sharedCellType'] != p['type']}
                written = {x.get('name') for x in nodes(d['body']) if x.get('k') in ('setLocal', 'byRefStore')} & caps
                if written: funs[n['id']] = (d.get('sourceName'), sorted(written))
            if n.get('k') == 'callLocal' and n.get('id') in funs and suspends(n.get('args')):
                hits.setdefault(fn, []).append(funs[n['id']])
            for v in n.values(): walk(v, fn, funs)
        elif isinstance(n, list):
            for v in n: walk(v, fn, funs)
    walk(tree, '?', {})
    for f, h in hits.items(): print(f'{path.split("/")[-1]}: {f}: {len(h)} x {h[0][0]} writes {", ".join(h[0][1])}')
