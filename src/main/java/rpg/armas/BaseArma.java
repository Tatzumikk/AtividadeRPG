package rpg.armas;

import java.util.List;

import rpg.combate.AtaqueResultado;
import rpg.combate.Batalha;
import rpg.personagens.Personagem;

public abstract class BaseArma implements Arma {
    protected final String nome;
    protected final WeaponKind tipo;
    protected final int danoBase;
    protected final int custoMana;

    protected BaseArma(String nome, WeaponKind tipo, int danoBase, int custoMana) {
        this.nome = nome;
        this.tipo = tipo;
        this.danoBase = danoBase;
        this.custoMana = custoMana;
    }

    @Override public String nome() { return nome; }
    @Override public WeaponKind tipo() { return tipo; }
    @Override public int danoBase() { return danoBase; }
    @Override public int custoMana() { return custoMana; }

    @Override
    public boolean requisitosAtendidos(Personagem p) { return true; }

    @Override
    public boolean area() { return false; }

    protected void aplicarDanoBase(Personagem atacante, Personagem alvo, AtaqueResultado res) {
        // Variância de dano ±20%
        double variancia = 0.8 + (rpg.util.RandomUtil.nextInt(0, 40) / 100.0); // 0.8 a 1.2
        int base = (int) Math.round(danoBase() * variancia);
        // Crítico 10% x2
        boolean crit = rpg.util.RandomUtil.chance(10);
        int finalDano = crit ? base * 2 : base;
        if (crit) res.addLog("Acerto crítico!");
        alvo.receberDano(finalDano, false, res);
    }
}
