package rpg.personagens;

import java.util.EnumSet;

import rpg.armas.WeaponKind;

public class Mago extends Personagem {
    public Mago(String nome) {
        super(nome,
              new Atributos(5, 7, 18),
              70,
              150,
              EnumSet.of(WeaponKind.CAJADO, WeaponKind.ADAGA));
    }

    @Override
    protected int regeneracaoMana() { return 10; }
}
