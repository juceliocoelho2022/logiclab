package br.com.logiclab;
public class ContractProbe {
 public static void main(String[] args) {
  try {
   for (int i = 0; i < args.length; i++) {
    args[i] = new String(java.util.HexFormat.of().parseHex(args[i]), java.nio.charset.StandardCharsets.UTF_8);
   }
   if(args[0].equals("convert")) System.out.println(Engine.convert(args[1],Integer.parseInt(args[2]),Integer.parseInt(args[3])));
   else System.out.println(Programming.simulate(args[0],args[1],args[2]));
  } catch(IllegalArgumentException e) { System.exit(1); }
 }
}
