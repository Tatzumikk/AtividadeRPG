package rpg.armas;

import java.util.List;

import rpg.combate.AtaqueResultado;
import rpg.combate.Batalha;
import rpg.personagens.Personagem;

public interface Arma {
    String nome();
    WeaponKind tipo();
    int danoBase();
    int custoMana();
    boolean requisitosAtendidos(Personagem personagem);
    boolean area();

    // Executa o ataque. Deve aplicar dano/efeitos nos alvos e preencher logs no resultado.
    void executarAtaque(Personagem atacante, List<Personagem> alvos, Batalha batalha, AtaqueResultado resultado);
}
