package rpg.efeitos;

import rpg.personagens.Personagem;

public class Queimadura extends StatusEffect {
    private final int danoPorTurno;

    public Queimadura(int turnos, int danoPorTurno) {
        super(turnos);
        this.danoPorTurno = danoPorTurno;
    }

    @Override
    public int aplicarInicioTurno(Personagem alvo) {
        return alvo.vivo() ? Math.max(0, danoPorTurno) : 0;
    }
}
