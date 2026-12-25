import unittest
from algorithms import execute
class AlgorithmsTest(unittest.TestCase):
    def test_sort(self):
        for mode in ('bubble','selection','insertion','merge','quick'):
            self.assertIn('Resultado: [-1, 0, 3, 3]', execute(mode,'3,-1,3,0','0'))
    def test_search(self):
        self.assertTrue(execute('binary','1,2,3','2').endswith('Encontrado: 1'))
        self.assertTrue(execute('linear','1,2,3','4').endswith('Encontrado: -1'))
    def test_invalid(self):
        with self.assertRaises(ValueError): execute('binary','3,1','1')
