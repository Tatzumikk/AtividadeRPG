package rpg.armas;

import java.util.List;

import rpg.combate.AtaqueResultado;
import rpg.combate.Batalha;
import rpg.efeitos.Queimadura;
import rpg.personagens.Personagem;

public class CajadoArcano extends BaseArma {
    public CajadoArcano() { super("Cajado Arcano", WeaponKind.CAJADO, 8, 25); }

    @Override
    public boolean requisitosAtendidos(Personagem p) { return p.getAtributos().inteligencia >= 12; }

    @Override
    public void executarAtaque(Personagem atacante, List<Personagem> alvos, Batalha batalha, AtaqueResultado resultado) {
        Personagem alvo = alvos.get(0);
        resultado.addLog(atacante.getNome() + " lança Bola de Fogo!");
        aplicarDanoBase(atacante, alvo, resultado);
        alvo.adicionarEfeito(new Queimadura(2, 10));
        resultado.addLog(alvo.getNome() + " está queimando!");
    }
}
