#!/usr/bin/env python3
"""List where the NativeAOT results differ from the JIT results. Exit 1 when they do, 2 when results are missing.

    compare.py all <jit> <aot>                 grouped by operation and error
    compare.py alone <jit> <aot> <alone.txt>   one line per program that differs; the last line is "failing: <numbers>"
"""
import collections, re, sys

mode, jit, aot = sys.argv[1:4]


def short(text):
    return re.sub(r'\d{4,}', 'N', re.sub(r'^THROWS ', '', text))[:170]


if mode == 'all':
    def read(path):
        rows, last = {}, None
        for line in open(path, errors='replace').read().splitlines():
            m = re.match(r'(\d+) \| (.*?) \| (.*?) \| (.*?) \| ?(.*)$', line)
            if m: last = m[1]; rows[last] = m.groups()[1:]
            elif last and line.startswith('CRASH'): rows[last] = rows[last][:3] + (line,)
        return rows
    a, b = read(jit), read(aot)
    missing = [k for k in a if k not in b]
    groups = collections.defaultdict(lambda: collections.defaultdict(set))
    count = 0
    for k, (view, op, receiver, value) in a.items():
        if k in b and b[k][3] != value:
            count += 1
            groups[(op, short(b[k][3]))][view].add(receiver)
    print(f'{len(a)} results, {count} differ, {len(missing)} missing\n')
    errors = collections.Counter()
    for (op, error), views in groups.items(): errors[error] += sum(map(len, views.values()))
    for error, n in errors.most_common():
        print(f'### {n} x {error}')
        for (op, e), views in groups.items():
            if e == error:
                print(f'- {op}: ' + '; '.join(f'{v} on {", ".join(sorted(r)[:12])}' for v, r in views.items()))
        print()
    sys.exit(2 if missing else 1 if count else 0)


def read(path):
    rows, n = {}, None
    for line in open(path, errors='replace').read().splitlines():
        if re.fullmatch(r'#\d+', line): n = line[1:]; rows[n] = []
        elif n: rows[n].append(line)
    return rows


a, b = read(jit), read(aot)
names = dict((l.split('\t')[0], l.rstrip('\n').split('\t')[1:]) for l in open(sys.argv[4]))
failing = [n for n in b if b[n] != a[n]]
broken = [n for n in b if any(l.startswith('PUBLISH FAILED') for l in b[n])]
print(f'{len(b)} programs, {len(failing)} differ, {len(broken)} not published')
for n in sorted(failing, key=int):
    wrong = [short(y) for x, y in zip(a[n], b[n] + ['nothing'] * len(a[n])) if x != y] or b[n][-1:]
    print(f'{n}\t' + '\t'.join(names[n]) + f'\t{len(wrong)} of {len(a[n])}\t{wrong[0]}')
print('failing: ' + ' '.join(sorted(failing, key=int)))
sys.exit(2 if broken else 1 if failing else 0)
