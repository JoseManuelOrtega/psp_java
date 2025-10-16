

import java.util.*;
public class Ej1_Basico {
  public static void main(String[] args) throws Exception {
    Process p = new ProcessBuilder(Utils.sh(args[0])).start();
    int rc = p.waitFor();
    System.out.println("RC=" + rc);
  }
 }