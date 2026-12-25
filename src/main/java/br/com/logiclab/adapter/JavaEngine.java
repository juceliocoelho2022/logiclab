package br.com.logiclab.adapter;

import br.com.logiclab.Engine;
import br.com.logiclab.Programming;
import br.com.logiclab.application.SimulationEngine;
import br.com.logiclab.application.SimulationRequest;

public final class JavaEngine implements SimulationEngine {
    @Override public String execute(SimulationRequest request) {
        var args = request.arguments();
        return switch (request.mode()) {
            case "convert" -> Engine.convert(args.get(0), Integer.parseInt(args.get(1)), Integer.parseInt(args.get(2)));
            case "logic" -> logic(Engine.Op.valueOf(args.get(0)), bit(args.get(1)), bit(args.get(2)));
            case "bubble", "selection", "insertion", "linear", "binary", "merge", "quick" -> br.com.logiclab.Algorithms.execute(request.mode(), args.get(0), args.get(1));
            default -> Programming.simulate(request.mode(), args.get(0), args.get(1));
        };
    }
    private static boolean bit(String value) {
        return switch (value) {
            case "1" -> true;
            case "0" -> false;
            default -> throw new IllegalArgumentException("Entradas devem ser 0 ou 1");
        };
    }
    private static String logic(Engine.Op op, boolean a, boolean b) {
        StringBuilder result = new StringBuilder("Resultado: " + Engine.calculate(a,b,op) + "\n\nTabela-verdade: " + op + "\nA  B  Saida\n");
        for (boolean x : new boolean[]{false,true}) {
            for (boolean y : new boolean[]{false,true}) {
                if (op == Engine.Op.NOT && y) continue;
                result.append(x?1:0).append("  ").append(op == Engine.Op.NOT ? "-" : y?"1":"0").append("  ").append(Engine.calculate(x,y,op)?1:0).append('\n');
            }
        }
        return result.toString().stripTrailing();
    }
}
