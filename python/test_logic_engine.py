import unittest
from logic_engine import calculate, convert
class EngineTest(unittest.TestCase):
    def test_truth_tables(self):
        for op, expected in zip(('AND','OR','NOT','XOR','NAND','NOR','IMPLIES','EQUIV'),('0001','0111','1100','0110','1110','1000','1101','1001')):
            for i, bit in enumerate(expected):
                with self.subTest(op=op,i=i): self.assertEqual(calculate(i>=2,i%2==1,op),bit=='1')
    def test_convert(self):
        self.assertEqual(convert('FF',16,10),'255')
        self.assertEqual(convert('-42',10,2),'-101010')
    def test_invalid(self):
        with self.assertRaises(ValueError): convert('2',2,10)
        with self.assertRaises(ValueError): calculate(True,False,'BAD')
