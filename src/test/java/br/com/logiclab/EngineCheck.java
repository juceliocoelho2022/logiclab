package br.com.logiclab;
public class EngineCheck {
    public static void main(String[] args) {
        String[] expected={"0001","0111","1100","0110","1110","1000","1101","1001"};
        int n=0;
        for(var op:Engine.Op.values()) for(int i=0;i<4;i++) {
            if(Engine.calculate(i>=2,i%2==1,op)!=(expected[op.ordinal()].charAt(i)=='1')) throw new AssertionError(op+" "+i); n++;
        }
        if(!Engine.convert("FF",16,10).equals("255")) throw new AssertionError(); n++;
        if(!Engine.convert("-42",10,2).equals("-101010")) throw new AssertionError(); n++;
        try {Engine.convert("2",2,10);throw new AssertionError();} catch(NumberFormatException expectedError){n++;}
        System.out.println(n+" verificações Java aprovadas");
    }
}
