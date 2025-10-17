package rpg.personagens;

import java.util.EnumSet;

import rpg.armas.WeaponKind;

public class Guerreiro extends Personagem {
    public Guerreiro(String nome) {
        super(nome,
              new Atributos(15, 8, 5),
              120,
              50,
              EnumSet.of(WeaponKind.ESPADA, WeaponKind.MACHADO));
    }

    @Override
    protected int modificarDanoRecebido(int dano, boolean deEfeito) {
        // Pele Dura: reduz dano recebido em 20%
        return (int)Math.ceil(dano * 0.8);
    }
}
