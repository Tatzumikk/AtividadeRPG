package rpg.efeitos;

import rpg.personagens.Personagem;

public abstract class StatusEffect {
    protected int turnosRestantes;

    public StatusEffect(int turnos) {
        this.turnosRestantes = turnos;
    }

    public boolean ativo() {
        return turnosRestantes > 0;
    }

    public String nome() {
        return this.getClass().getSimpleName();
    }

    public boolean impedeAcao() { return false; }

    public int aplicarInicioTurno(Personagem alvo) { return 0; }

    public void reduzirTurno() { if (turnosRestantes > 0) turnosRestantes--; }
}
