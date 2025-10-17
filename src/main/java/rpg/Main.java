package rpg;

import java.util.Arrays;
import java.util.List;

import rpg.armas.AdagaSombria;
import rpg.armas.ArcoElfico;
import rpg.armas.CajadoArcano;
import rpg.armas.MachadoDeGuerra;
import rpg.combate.Batalha;
import rpg.combate.Batalha.AcaoAtacar;
import rpg.combate.Batalha.AcaoTrocarArma;
import rpg.personagens.Arqueiro;
import rpg.personagens.Guerreiro;
import rpg.personagens.Mago;
import rpg.personagens.Personagem;
import rpg.personagens.Paladino;
import rpg.armas.MarteloSagrado;

public class Main {
    public static void main(String[] args) {
    // Equipe A: Paladino + Arqueiro
    Paladino p1 = new Paladino("Sir Alaric");
    Arqueiro a1 = new Arqueiro("Lyris");
    p1.equipar(new MarteloSagrado());
    a1.equipar(new ArcoElfico());

        // Equipe B: Mago + Guerreiro
        Mago m2 = new Mago("Eldar");
        Guerreiro g2 = new Guerreiro("Brak");
        m2.equipar(new CajadoArcano());
        g2.equipar(new MachadoDeGuerra());

    List<Personagem> equipeA = Arrays.asList(p1, a1);
    List<Personagem> equipeB = Arrays.asList(m2, g2);

        Batalha batalha = new Batalha(equipeA, equipeB);

    // Loop até haver vencedor; segurança: limite máximo alto para evitar laços infinitos por bug
    int turno = 1;
    int limiteSeguranca = 200;
    while (!batalha.encerrada() && turno <= limiteSeguranca) {
            final int turnoAtual = turno;
            List<String> logs = batalha.executarTurno(() -> (p, b) -> {
                if (b == null) { // referencia para evitar warning de parâmetro não usado
                    return new AcaoAtacar();
                }
                // Exemplo: no turno 3, Lyris troca para Adaga Sombria
                if (turnoAtual == 3 && p == a1) {
                    return new AcaoTrocarArma(new AdagaSombria());
                }
                return new AcaoAtacar();
            });
            for (String l : logs) System.out.println(l);
            turno++;
        }

    System.out.println("=== Fim da batalha ===");
        System.out.println("Vencedor: " + (batalha.vencedor() == null ? "Indefinido" : batalha.vencedor()));
        for (Personagem p : Arrays.asList(p1, a1, m2, g2)) {
            System.out.println(p.getNome() + " - Vida:" + p.getVida() + "/" + p.getVidaMax() + " Mana:" + p.getMana() + "/" + p.getManaMax());
        }
    }
}
