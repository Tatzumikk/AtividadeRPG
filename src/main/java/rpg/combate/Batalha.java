package rpg.combate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

import rpg.armas.Arma;
import rpg.personagens.Personagem;
import rpg.util.RandomUtil;

public class Batalha {
    private final List<Personagem> equipeA = new ArrayList<>();
    private final List<Personagem> equipeB = new ArrayList<>();
    private int turno = 1;

    public Batalha(List<Personagem> equipeA, List<Personagem> equipeB) {
        this.equipeA.addAll(equipeA);
        this.equipeB.addAll(equipeB);
    }

    public List<Personagem> getInimigos(Personagem p) {
        return equipeA.contains(p) ? vivos(equipeB) : vivos(equipeA);
    }

    public List<Personagem> vivos(List<Personagem> list) {
        List<Personagem> vivos = new ArrayList<>();
        for (Personagem p : list) if (p.vivo()) vivos.add(p);
        return vivos;
    }

    public boolean encerrada() {
        return vivos(equipeA).isEmpty() || vivos(equipeB).isEmpty();
    }

    public String vencedor() {
        if (!encerrada()) return null;
        if (vivos(equipeA).isEmpty() && vivos(equipeB).isEmpty()) return "Empate";
        return vivos(equipeA).isEmpty() ? "Equipe B" : "Equipe A";
    }

    public List<String> executarTurno(Supplier<AcoesTurno> decidirAcoes) {
        List<String> logs = new ArrayList<>();
        logs.add("--- Turno " + turno + " ---");

        // Ordem: todos os vivos agem A -> B
        List<Personagem> ordem = new ArrayList<>();
        ordem.addAll(vivos(equipeA));
        ordem.addAll(vivos(equipeB));

        AcoesTurno acoes = decidirAcoes.get();

        for (Personagem p : ordem) {
            if (!p.vivo()) continue;
            AtaqueResultado res = new AtaqueResultado(0, false, false);
            p.inicioDoTurno(res);

            if (!p.vivo()) { logs.addAll(res.logs); continue; }
            if (p.estaAtordoado()) {
                logs.addAll(res.logs);
                logs.add(p.getNome() + " está atordoado e perde o turno.");
                continue;
            }

            // Checar ação definida (atacar ou trocar arma)
            Acao acao = acoes.escolherAcao(p, this);
            if (acao instanceof AcaoTrocarArma) {
                AcaoTrocarArma t = (AcaoTrocarArma) acao;
                boolean ok = p.equipar(t.arma);
                logs.addAll(res.logs);
                logs.add(p.getNome() + (ok ? " equipou " + t.arma.nome() : " falhou ao equipar arma."));
                continue;
            }

            // Atacar
            List<Personagem> inimigos = getInimigos(p);
            if (inimigos.isEmpty()) break;
            Personagem alvoPrincipal = inimigos.get(0);

            if (p.getArma() == null) {
                logs.addAll(res.logs);
                logs.add(p.getNome() + " não possui arma equipada.");
                continue;
            }

            Arma arma = p.getArma();
            if (p.getMana() < arma.custoMana()) {
                // Ataque básico sem custo de mana (sempre único alvo, sem efeitos especiais)
                logs.addAll(res.logs);
                logs.add(p.getNome() + " não possui mana suficiente para usar " + arma.nome() + ". Realiza ataque básico.");
                executarAtaqueBasico(p, alvoPrincipal, arma, res);
                logs.addAll(res.logs);
            } else {
                // Definir alvos (área ou único)
                List<Personagem> alvos = arma.area() ? inimigos : Arrays.asList(alvoPrincipal);
                p.consumirMana(arma.custoMana());
                arma.executarAtaque(p, alvos, this, res);
                logs.addAll(res.logs);
            }
        }

        turno++;
        return logs;
    }

    // Tipos de ação
    public interface Acao {}
    public static class AcaoAtacar implements Acao {}
    public static class AcaoTrocarArma implements Acao {
        public final Arma arma;
        public AcaoTrocarArma(Arma arma) { this.arma = arma; }
    }

    // Interface de decisão externa (IA/usuário)
    public interface AcoesTurno {
        Acao escolherAcao(Personagem p, Batalha batalha);
    }

    private void executarAtaqueBasico(Personagem atacante, Personagem alvo, Arma arma, AtaqueResultado res) {
        if (alvo == null || !alvo.vivo()) return;
        res.addLog(atacante.getNome() + " realiza ataque básico com " + arma.nome());
        // Variância ±20%
        double variancia = 0.8 + (RandomUtil.nextInt(0, 40) / 100.0);
        int base = (int)Math.round(arma.danoBase() * variancia);
        boolean crit = RandomUtil.chance(10);
        int dano = crit ? base * 2 : base;
        if (crit) res.addLog("Acerto crítico!");
        alvo.receberDano(dano, false, res);
    }
}
