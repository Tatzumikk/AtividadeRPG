package rpg.armas;

import java.util.List;

import rpg.combate.AtaqueResultado;
import rpg.combate.Batalha;
import rpg.personagens.Personagem;

public class ArcoElfico extends BaseArma {
    public ArcoElfico() { super("Arco Élfico", WeaponKind.ARCO, 12, 15); }

    @Override
    public boolean requisitosAtendidos(Personagem p) { return p.getAtributos().destreza >= 8; }

    @Override
    public boolean area() { return true; }

    @Override
    public void executarAtaque(Personagem atacante, List<Personagem> alvos, Batalha batalha, AtaqueResultado resultado) {
        resultado.addLog(atacante.getNome() + " usa Chuva de Flechas!");
        for (Personagem alvo : alvos) {
            aplicarDanoBase(atacante, alvo, resultado);
        }
    }
}
