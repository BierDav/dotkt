"""Lists comparisons DotKt 0.9.41 miscompiles, from JSON BIR (build with -p:DotKtBirFormat=json).
A comparison operand that is primitive arithmetic with a result wider than its left operand gets the left operand's type."""
import json,sys,pathlib
CMP={'greater','greaterOrEqual','less','lessOrEqual','equals','eqeq','ieee754equals','EQEQ','eq'}
seen=set()
ops=set()
def line(o,cur):
    s=o.get('span') or o.get('pos')
    return (s.get('f'),s.get('l')) if isinstance(s,dict) and 'l' in s else cur
def walk(o,cur):
    if isinstance(o,dict):
        cur=line(o,cur)
        if o.get('k')=='irOperation':
            ops.add(o.get('op'))
            for a in o.get('args',[]):
                if isinstance(a,dict) and a.get('k')=='primitiveOperation' and a.get('ownerType')!=a.get('ret'):
                    seen.add((str(cur[0]),cur[1],o['op'],a['op'],a['ownerType'].get('name'),a['ret'].get('name')))
        for v in o.values(): walk(v,cur)
    elif isinstance(o,list):
        for v in o:
            if isinstance(v,dict): cur=line(v,cur)
            walk(v,cur)
for root in sys.argv[1:]:
    for f in pathlib.Path(root).rglob('*.bir.json'): walk(json.loads(f.read_text()),('?',0))
for s in sorted(seen,key=str): print(*s)
print('ops',sorted(x for x in ops if x))
