package rpg.personagens;

import java.util.EnumSet;

import rpg.armas.WeaponKind;
import rpg.combate.AtaqueResultado;

public class Paladino extends Personagem {
    public Paladino(String nome) {
        super(nome,
              new Atributos(12, 9, 12),
              110,
              100,
              EnumSet.of(WeaponKind.ESPADA, WeaponKind.MACHADO, WeaponKind.CAJADO));
    }

    @Override
    protected int modificarDanoRecebido(int dano, boolean deEfeito) {
        // Reduz DOT em 30%
        if (deEfeito) return (int)Math.ceil(dano * 0.7);
        return dano;
    }

    @Override
    protected int regeneracaoMana() { return 5; }

    @Override
    public void inicioDoTurno(AtaqueResultado log) {
        super.inicioDoTurno(log);
        // Cura leve por turno
        this.curar(5, log);
    }
}
