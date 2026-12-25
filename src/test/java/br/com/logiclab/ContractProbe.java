package br.com.logiclab;
public class ContractProbe {
 public static void main(String[] args) {
  try {
   for (int i = 0; i < args.length; i++) {
    args[i] = new String(java.util.HexFormat.of().parseHex(args[i]), java.nio.charset.StandardCharsets.UTF_8);
   }
   System.out.println(new br.com.logiclab.adapter.JavaEngine().execute(new br.com.logiclab.application.SimulationRequest(args[0], java.util.Arrays.asList(args).subList(1,args.length))));
  } catch(IllegalArgumentException e) { System.exit(1); }
 }
}
