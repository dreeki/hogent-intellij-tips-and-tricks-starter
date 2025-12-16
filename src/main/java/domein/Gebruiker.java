package domein;

import java.time.LocalDate;

public class Gebruiker {
  private String naam;
  private String voornaam;
  private String email;
  private LocalDate geboortedatum;

  // TODO: generate getters, setters, toString()

  public Gebruiker(String naam, String voornaam, String email, LocalDate geboortedatum) {
    this.naam = naam;
    this.voornaam = voornaam;
    this.email = email;
    this.geboortedatum = geboortedatum;
  }
}
