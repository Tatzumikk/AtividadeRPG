package rpg.personagens;

import java.util.EnumSet;

import rpg.armas.WeaponKind;
import rpg.util.RandomUtil;

public class Arqueiro extends Personagem {
    public Arqueiro(String nome) {
        super(nome,
              new Atributos(8, 15, 7),
              90,
              80,
              EnumSet.of(WeaponKind.ARCO, WeaponKind.ADAGA));
    }

    @Override
    protected boolean tentarEsquivarAtaque() {
        // Esquiva: 25%
        return RandomUtil.chance(25);
    }
}
