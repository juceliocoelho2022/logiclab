"""Deterministic algorithm traces, matching the Java contract."""
import re

def execute(mode, raw, target):
    def parse(s):
        if not re.fullmatch(r'[+-]?[0-9]{1,4}', s) or abs(int(s)) > 999:
            raise ValueError('Inteiro invalido')
        return int(s)
    a = [parse(s.strip()) for s in raw.split(',')]
    if len(a) > 30:
        raise ValueError('Maximo: 30 elementos')
    steps = [f'Inicio: {a}']
    c = swaps = 0
    found = -1
    if mode == 'bubble':
        for i in range(len(a)-1, 0, -1):
            changed = False
            for j in range(i):
                c += 1
                if a[j] > a[j+1]:
                    a[j], a[j+1] = a[j+1], a[j]
                    swaps += 1
                    changed = True
                steps.append(str(a))
            if not changed: break
    elif mode == 'selection':
        for i in range(len(a)-1):
            m = i
            for j in range(i+1,len(a)):
                c += 1
                if a[j] < a[m]: m = j
            if m != i:
                a[i], a[m] = a[m], a[i]
                swaps += 1
            steps.append(str(a))
    elif mode == 'insertion':
        for i in range(1,len(a)):
            for j in range(i,0,-1):
                c += 1
                if a[j-1] <= a[j]: break
                a[j-1], a[j] = a[j], a[j-1]
                swaps += 1
                steps.append(str(a))
    elif mode == 'merge':
        def merge(lo, hi):
            nonlocal c
            if hi-lo <= 1: return
            mid = (lo+hi)//2
            merge(lo, mid)
            merge(mid, hi)
            left, right = a[lo:mid], a[mid:hi]
            i = j = 0
            for k in range(lo, hi):
                if i == len(left): a[k] = right[j]; j += 1
                elif j == len(right): a[k] = left[i]; i += 1
                else:
                    c += 1
                    if left[i] <= right[j]: a[k] = left[i]; i += 1
                    else: a[k] = right[j]; j += 1
            steps.append(str(a))
        merge(0, len(a))
    elif mode == 'quick':
        def quick(lo, hi):
            nonlocal c, swaps
            if lo >= hi: return
            pivot, i = a[hi], lo
            for j in range(lo, hi):
                c += 1
                if a[j] <= pivot:
                    if i != j:
                        a[i], a[j] = a[j], a[i]; swaps += 1; steps.append(str(a))
                    i += 1
            if i != hi:
                a[i], a[hi] = a[hi], a[i]; swaps += 1; steps.append(str(a))
            quick(lo, i-1)
            quick(i+1, hi)
        quick(0, len(a)-1)
    elif mode == 'linear':
        key = parse(target)
        for i, n in enumerate(a):
            c += 1
            steps.append(f'Indice: {i}')
            if n == key:
                found = i
                break
    elif mode == 'binary':
        key = parse(target)
        if any(a[i-1] > a[i] for i in range(1,len(a))): raise ValueError('Vetor deve estar ordenado')
        lo, hi = 0, len(a)-1
        while lo <= hi:
            mid = (lo+hi)//2
            c += 1
            steps.append(f'Indice: {mid}')
            if a[mid] == key:
                found = mid
                break
            if a[mid] < key: lo = mid+1
            else: hi = mid-1
    else: raise ValueError('Modo invalido')
    steps += [f'Resultado: {a}', f'Comparacoes: {c}', f'Trocas: {swaps}']
    if mode in ('linear','binary'): steps.append(f'Encontrado: {found}')
    return '\n'.join(steps)
