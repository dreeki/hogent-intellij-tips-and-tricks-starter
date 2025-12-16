package main;

import java.util.List;

class Startup {

  // TODO: generate this field with live template: sc
//  private Scanner scanner = new Scanner(System.in);

  static void main() {
    // TODO: create this list using the '.var' postfix completion on the following expression
    List.of("eerste", "tweede");
    // List<String> woorden = List.of("eerste", "tweede");

    //TODO: create this for each loop with the '.fori' postfix completion
  /*
  for (int i = 0; i < woorden.size(); i++) {
    System.out.println(woorden.get(i));
  }*/

    //IDE detects RuntimeErrors
    // TODO: uncomment the following line
    // Can the integrated AI tool detect this error?
    //  woorden.get(2);

    String[] menu = {"0. Stoppen", "1. Voeg een nieuw woord toe"};
    int keuze = leesKeuze(menu);
  }

  private static int leesKeuze(String[] menu) {
    // TODO: maak een postfix completion die het onderstaande invult bij: menu.lees
//    int keuze;
//    boolean geldig;
//    do {
//      System.out.println("Maak een keuze uit het menu:");
//      for (int i = 0; i < menu.length; i++) {
//        System.out.printf("\t%d. %s%n", i, menu[i]);
//      }
//      keuze = scanner.nextInt();
//      geldig = keuze >= 0 && keuze < menu.length;
//      if (!geldig) {
//        System.out.println("Ongeldige keuze");
//      }
//    } while (!geldig);
//    return keuze;
    throw new UnsupportedOperationException();
  }
}