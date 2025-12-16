package cui;

import java.util.Scanner;

public class Applicatie {
  private Scanner scanner = new Scanner(System.in);

  public void start() {

  }

  // TODO: put this in a live template
  private int leesKeuze() {
      int keuze;
      boolean geldig;
      do {
          System.out.println("""
              Maak een keuze uit het menu:
                  0. Stoppen
                  1. 
              """);
          keuze = scanner.nextInt();
          // TODO: geldig instantieëren
          geldig = true;
          if(!geldig) {
              System.out.println("Ongeldige keuze");
          }
      } while (!geldig);
      return keuze;
  }


}
