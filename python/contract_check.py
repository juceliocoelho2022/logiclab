"""Compare both engines against independent expected results."""
import subprocess, sys
from pathlib import Path
ROOT = Path(__file__).resolve().parents[1]
CLASSES = sys.argv[1] if len(sys.argv)>1 else str(ROOT / 'target' / 'classes') + __import__('os').pathsep + str(ROOT / 'target' / 'test-classes')
cases = [
 (['convert','FF','16','10'],'255'),
 (['convert','-42','10','2'],'-101010'),
 (['convert',' +0010 ','10','16'],'A'),
 (['convert','1_0','10','2'],None),
 (['convert','0xFF','16','10'],None),
 (['convert','１２','10','2'],None),
 (['convert','١٢','10','2'],None),
 (['convert','ＦＦ','16','10'],None),
 (['convert','2','2','10'],None),
 (['convert','9'*257,'10','2'],None),
 (['convert','1','3','2'],None),
 (['variables','10','5'],'a = 10\nb = 5\nsoma = 15\nproduto = 50'),
 (['variables','1000000','1000000'],'a = 1000000\nb = 1000000\nsoma = 2000000\nproduto = 1000000000000'),
 (['variables','1000001','0'],None),
 (['condition','3','5'],'a = 3\nb = 5\na > b: false\nResultado: B maior'),
 (['condition','5','5'],'a = 5\nb = 5\na > b: false\nResultado: Iguais'),
 (['condition','5','3'],'a = 5\nb = 3\na > b: true\nResultado: A maior'),
 (['loop','3','0'],'soma = 0\ni = 1; soma = 1\ni = 2; soma = 3\ni = 3; soma = 6\nResultado: 6'),
 (['loop','0','0'],'soma = 0\nResultado: 0'),
 (['loop','101','0'],None), (['loop','-1','0'],None),
]
cases += [
 (['bubble','3,1,2','0'],'Inicio: [3, 1, 2]\n[1, 3, 2]\n[1, 2, 3]\n[1, 2, 3]\nResultado: [1, 2, 3]\nComparacoes: 3\nTrocas: 2'),
 (['selection','3,1,2','0'],'Inicio: [3, 1, 2]\n[1, 3, 2]\n[1, 2, 3]\nResultado: [1, 2, 3]\nComparacoes: 3\nTrocas: 2'),
 (['insertion','3,1,2','0'],'Inicio: [3, 1, 2]\n[1, 3, 2]\n[1, 2, 3]\nResultado: [1, 2, 3]\nComparacoes: 3\nTrocas: 2'),
 (['linear','3,1,2','1'],'Inicio: [3, 1, 2]\nIndice: 0\nIndice: 1\nResultado: [3, 1, 2]\nComparacoes: 2\nTrocas: 0\nEncontrado: 1'),
 (['binary','1,2,3','2'],'Inicio: [1, 2, 3]\nIndice: 1\nResultado: [1, 2, 3]\nComparacoes: 1\nTrocas: 0\nEncontrado: 1'),
 (['binary','3,1,2','1'],None),
 (['bubble','1,,2','0'],None),
]
cases += [
 (['merge','3,1,2','0'],'Inicio: [3, 1, 2]\n[3, 1, 2]\n[1, 2, 3]\nResultado: [1, 2, 3]\nComparacoes: 3\nTrocas: 0'),
 (['quick','3,1,2','0'],'Inicio: [3, 1, 2]\n[1, 3, 2]\n[1, 2, 3]\nResultado: [1, 2, 3]\nComparacoes: 2\nTrocas: 2'),
]
for args, expected in cases:
    for cmd in (['java','-Dfile.encoding=UTF-8','-cp',CLASSES,'br.com.logiclab.ContractProbe'],[sys.executable,'-X','utf8','python/logic_engine.py']):
        wire_args = [arg.encode("utf-8").hex() for arg in args] if cmd[0] == "java" else args
        result=subprocess.run(cmd+wire_args,cwd=ROOT,capture_output=True,encoding='utf-8',timeout=10)
        if not (result.returncode == 1 if expected is None else result.returncode == 0 and result.stdout.rstrip('\n') == expected):
            raise AssertionError((args, cmd, result))
print(f'{len(cases)} casos de contrato aprovados em ambos os motores')
