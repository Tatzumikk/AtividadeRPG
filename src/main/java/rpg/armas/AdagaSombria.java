package rpg.armas;

import java.util.List;

import rpg.combate.AtaqueResultado;
import rpg.combate.Batalha;
import rpg.efeitos.Atordoado;
import rpg.personagens.Personagem;

public class AdagaSombria extends BaseArma {
    public AdagaSombria() { super("Adaga Sombria", WeaponKind.ADAGA, 10, 10); }

    @Override
    public boolean requisitosAtendidos(Personagem p) { return p.getAtributos().destreza >= 12; }

    @Override
    public void executarAtaque(Personagem atacante, List<Personagem> alvos, Batalha batalha, AtaqueResultado resultado) {
        Personagem alvo = alvos.get(0);
        boolean desprevenido = alvo.possuiEfeito(Atordoado.class);
        int dano = danoBase();
        if (desprevenido) dano *= 3;
        resultado.addLog(atacante.getNome() + " realiza Ataque Furtivo!");
        alvo.receberDano(dano, false, resultado);
    }
}
