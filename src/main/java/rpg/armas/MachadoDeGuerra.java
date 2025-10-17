package rpg.armas;

import java.util.List;

import rpg.combate.AtaqueResultado;
import rpg.combate.Batalha;
import rpg.efeitos.Atordoado;
import rpg.personagens.Personagem;
import rpg.util.RandomUtil;

public class MachadoDeGuerra extends BaseArma {
    public MachadoDeGuerra() { super("Machado de Guerra", WeaponKind.MACHADO, 18, 5); }

    @Override
    public boolean requisitosAtendidos(Personagem p) { return p.getAtributos().forca >= 15; }

    @Override
    public void executarAtaque(Personagem atacante, List<Personagem> alvos, Batalha batalha, AtaqueResultado resultado) {
        Personagem alvo = alvos.get(0);
        resultado.addLog(atacante.getNome() + " usa Golpe Esmagador!");
        aplicarDanoBase(atacante, alvo, resultado);
        if (RandomUtil.chance(25)) {
            alvo.adicionarEfeito(new Atordoado(1));
            resultado.addLog(alvo.getNome() + " ficou atordoado!");
        }
    }
}
