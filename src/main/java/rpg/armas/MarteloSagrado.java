package rpg.armas;

import java.util.List;

import rpg.combate.AtaqueResultado;
import rpg.combate.Batalha;
import rpg.efeitos.Sangramento;
import rpg.efeitos.Queimadura;
import rpg.personagens.Personagem;

public class MarteloSagrado extends BaseArma {
    public MarteloSagrado() { super("Martelo Sagrado", WeaponKind.MACHADO, 16, 20); }

    @Override
    public boolean requisitosAtendidos(Personagem p) {
        return p.getAtributos().forca >= 12 && p.getAtributos().inteligencia >= 10;
    }

    @Override
    public void executarAtaque(Personagem atacante, List<Personagem> alvos, Batalha batalha, AtaqueResultado resultado) {
        Personagem alvo = alvos.get(0);
        resultado.addLog(atacante.getNome() + " brandiu o Martelo Sagrado!");
        int vidaAntesAlvo = alvo.getVida();
        aplicarDanoBase(atacante, alvo, resultado);
        int danoCausado = Math.max(0, vidaAntesAlvo - alvo.getVida());

        // Roubo de vida 30% do dano causado
        int cura = (int)Math.round(danoCausado * 0.3);
        if (cura > 0) atacante.curar(cura, resultado);

        // Sinergia: se o alvo estiver com DOT (Sangramento/Queimadura), aplica dano sagrado extra fixo
        boolean comDot = alvo.possuiEfeito(Sangramento.class) || alvo.possuiEfeito(Queimadura.class);
        if (comDot) {
            resultado.addLog("Dano Sagrado adicional!");
            alvo.receberDano(6, false, resultado);
        }
    }
}
