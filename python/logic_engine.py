"""Motor independente de lógica computacional."""
import sys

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
    return format(int(value, source), formats[target])

def main(args):
    mode, *params = args
    if mode == 'logic':
        op, a, b = params
        if a not in ('0','1') or b not in ('0','1'):
            raise ValueError('Entradas devem ser 0 ou 1')
        print('Resultado:', str(calculate(a == '1', b == '1', op)).lower())
        print('\nTabela-verdade:', op, '\nA  B  Saida')
        for x in (False, True):
            for y in (False, True):
                if op == 'NOT' and y: continue
                print(int(x), '-' if op == 'NOT' else int(y), int(calculate(x,y,op)), sep='  ')
    elif mode == 'convert':
        value, source, target = params
        print(convert(value, int(source), int(target)))
    else: raise ValueError('Modo inválido')

if __name__ == '__main__':
    try: main(sys.argv[1:])
    except (ValueError, TypeError) as exc:
        print('Erro:', exc, file=sys.stderr)
        sys.exit(1)
