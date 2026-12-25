"""Motor independente de lógica computacional."""
import sys
import re
from algorithms import execute as execute_algorithm

def calculate(a: bool, b: bool, op: str) -> bool:
    match op:
        case 'AND': return a and b
        case 'OR': return a or b
        case 'NOT': return not a
        case 'XOR': return a != b
        case 'NAND': return not (a and b)
        case 'NOR': return not (a or b)
        case 'IMPLIES': return not a or b
        case 'EQUIV': return a == b
        case _: raise ValueError('Operador inválido')

def convert(value: str, source: int, target: int) -> str:
    formats = {2: 'b', 8: 'o', 10: 'd', 16: 'X'}
    if source not in formats or target not in formats:
        raise ValueError('Base inválida')
    value = value.strip(' \t\r\n')
    digits = {2:'[01]',8:'[0-7]',10:'[0-9]',16:'[0-9A-Fa-f]'}[source]
    if not re.fullmatch('[+-]?' + digits + '{1,256}', value):
        raise ValueError('Valor inválido')
    return format(int(value, source), formats[target])

def simulate(mode, first, second):
    def parse(raw):
        if not re.fullmatch(r'[+-]?[0-9]{1,7}', raw):
            raise ValueError('Inteiro inválido')
        n = int(raw)
        if abs(n) > 1000000:
            raise ValueError('Limite: 1000000')
        return n
    a = parse(first)
    if mode == 'variables':
        b = parse(second)
        return f'a = {a}\nb = {b}\nsoma = {a+b}\nproduto = {a*b}'
    if mode == 'condition':
        b = parse(second)
        result = 'A maior' if a>b else 'Iguais' if a==b else 'B maior'
        return f'a = {a}\nb = {b}\na > b: {str(a>b).lower()}\nResultado: {result}'
    if mode == 'loop':
        if not 0 <= a <= 100:
            raise ValueError('Limite: 0 a 100')
        trace = ['soma = 0']
        total = 0
        for i in range(1, a+1):
            total += i
            trace.append(f'i = {i}; soma = {total}')
        return '\n'.join(trace + [f'Resultado: {total}'])
    raise ValueError('Modo inválido')

def main(args):
    if args and args[0] == "--hex":
        args = [bytes.fromhex(arg).decode("utf-8") for arg in args[1:]]
    mode, *params = args
    if mode == 'logic':
        op, a, b = params
        if a not in ('0','1') or b not in ('0','1'):
            raise ValueError('Entradas devem ser 0 ou 1')
        print('Resultado:', str(calculate(a == '1', b == '1', op)).lower())
        print(f'\nTabela-verdade: {op}\nA  B  Saida')
        for x in (False, True):
            for y in (False, True):
                if op == 'NOT' and y: continue
                print(int(x), '-' if op == 'NOT' else int(y), int(calculate(x,y,op)), sep='  ')
    elif mode == 'convert':
        value, source, target = params
        print(convert(value, int(source), int(target)))
    elif mode in ('variables','condition','loop'):
        print(simulate(mode, *params))
    elif mode in ('bubble','selection','insertion','linear','binary','merge','quick'):
        print(execute_algorithm(mode, *params))
    else: raise ValueError('Modo inválido')

if __name__ == '__main__':
    try: main(sys.argv[1:])
    except (ValueError, TypeError) as exc:
        print('Erro:', exc, file=sys.stderr)
        sys.exit(1)
