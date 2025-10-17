package rpg.armas;

import java.util.List;

import rpg.combate.AtaqueResultado;
import rpg.combate.Batalha;
import rpg.efeitos.Sangramento;
import rpg.personagens.Personagem;
import rpg.util.RandomUtil;

public class EspadaLonga extends BaseArma {
    public EspadaLonga() { super("Espada Longa", WeaponKind.ESPADA, 15, 0); }

    @Override
    public boolean requisitosAtendidos(Personagem p) { return p.getAtributos().forca >= 10; }

    @Override
    public void executarAtaque(Personagem atacante, List<Personagem> alvos, Batalha batalha, AtaqueResultado resultado) {
        resultado.addLog(atacante.getNome() + " ataca com " + nome());
        for (Personagem alvo : alvos) {
            aplicarDanoBase(atacante, alvo, resultado);
            if (RandomUtil.chance(30)) {
                alvo.adicionarEfeito(new Sangramento(3, 5));
                resultado.addLog(alvo.getNome() + " sofreu Corte Profundo (Sangramento)." );
            }
        }
    }
}
