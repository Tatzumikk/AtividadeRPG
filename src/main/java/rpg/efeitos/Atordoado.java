package rpg.efeitos;

public class Atordoado extends StatusEffect {
    public Atordoado(int turnos) { super(turnos); }

    @Override
    public boolean impedeAcao() { return ativo(); }
}
