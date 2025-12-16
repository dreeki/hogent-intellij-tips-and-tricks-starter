package domein;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.*;

class GebruikerTest {
  @Test
  void maakGebruiker_GeldigeWaarden_MaaktGebruiker() {
    assertThatCode(() -> new Gebruiker("Andreas", "De Witte", "andreas.dewitte@hogent.be", LocalDate.of(1994, 8, 27)))
        .doesNotThrowAnyException();
  }

  @Test
  void maakGebruiker_OngeldigeVoornaam_WerptException() {
    assertThatIllegalArgumentException()
        .isThrownBy(() -> new Gebruiker("", "De Witte", "andreas.dewitte@hogent.be", LocalDate.of(1994, 8, 27)));
  }

  @Test
  void maakGebruiker_OngeldigeAchternaam_WerptException() {
    assertThatIllegalArgumentException()
        .isThrownBy(() -> new Gebruiker("Andreas", "", "andreas.dewitte@hogent.be", LocalDate.of(1994, 8, 27)));
  }

  @Test
  void maakGebruiker_OngeldigeEmail_WerptException() {
    assertThatIllegalArgumentException()
        .isThrownBy(() -> new Gebruiker("Andreas", "De Witte", "", LocalDate.of(1994, 8, 27)));
  }
}