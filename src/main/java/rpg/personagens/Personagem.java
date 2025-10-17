package rpg.personagens;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import rpg.armas.Arma;
import rpg.armas.WeaponKind;
import rpg.combate.AtaqueResultado;
import rpg.efeitos.StatusEffect;

public abstract class Personagem {
    protected final String nome;
    protected final Atributos atributos;
    protected final int vidaMax;
    protected final int manaMax;
    protected int vida;
    protected int mana;
    protected Arma arma;
    protected final Set<WeaponKind> permitidas;
    protected final List<StatusEffect> efeitos = new ArrayList<>();

    protected Personagem(String nome, Atributos atributos, int vidaMax, int manaMax, Set<WeaponKind> permitidas) {
        this.nome = nome;
        this.atributos = atributos;
        this.vidaMax = vidaMax;
        this.manaMax = manaMax;
        this.vida = vidaMax;
        this.mana = manaMax;
        this.permitidas = EnumSet.copyOf(permitidas);
    }

    public String getNome() { return nome; }
    public int getVida() { return vida; }
    public int getMana() { return mana; }
    public int getVidaMax() { return vidaMax; }
    public int getManaMax() { return manaMax; }
    public Atributos getAtributos() { return atributos; }
    public Arma getArma() { return arma; }

    public boolean vivo() { return vida > 0; }

    public boolean possuiEfeito(Class<? extends StatusEffect> tipo) {
        for (StatusEffect e : efeitos) {
            if (tipo.isInstance(e) && e.ativo()) return true;
        }
        return false;
    }

    public boolean podeEquipar(WeaponKind kind) { return permitidas.contains(kind); }

    public boolean equipar(Arma nova) {
        if (nova == null) return false;
        if (!podeEquipar(nova.tipo())) return false;
        if (!nova.requisitosAtendidos(this)) return false;
        this.arma = nova;
        return true;
    }

    public void adicionarEfeito(StatusEffect efeito) {
        if (efeito != null) {
            efeitos.add(efeito);
        }
    }

    public void inicioDoTurno(AtaqueResultado logAcumulado) {
        // Passiva: regeneração de mana
        int regen = regeneracaoMana();
        if (regen > 0) {
            int antes = mana;
            mana = Math.min(manaMax, mana + regen);
            if (logAcumulado != null) logAcumulado.addLog(nome + " regenera " + (mana - antes) + " de mana.");
        }

        // Aplicar efeitos de status (DOT etc)
        Iterator<StatusEffect> it = efeitos.iterator();
        List<StatusEffect> vivos = new ArrayList<>();
        while (it.hasNext()) {
            StatusEffect e = it.next();
            if (!e.ativo()) continue;
            int dano = e.aplicarInicioTurno(this);
            if (dano > 0) {
                // Dano de efeito não é esquivável
                this.receberDano(dano, true, logAcumulado);
            }
            e.reduzirTurno();
            if (e.ativo()) vivos.add(e);
        }
        efeitos.clear();
        efeitos.addAll(vivos);
    }

    public boolean estaAtordoado() {
        for (StatusEffect e : efeitos) if (e.impedeAcao()) return true;
        return false;
    }

    public void consumirMana(int custo) {
        if (custo <= 0) return;
        mana = Math.max(0, mana - custo);
    }

    public void receberDano(int dano, boolean deEfeito, AtaqueResultado resultado) {
        if (dano <= 0) return;
        // Esquiva só para ataques diretos
        if (!deEfeito && tentarEsquivarAtaque()) {
            if (resultado != null) resultado.addLog(nome + " esquivou!");
            return;
        }
        int mod = modificarDanoRecebido(dano, deEfeito);
        int antes = vida;
        vida = Math.max(0, vida - mod);
        if (resultado != null) resultado.addLog(nome + " recebeu " + (antes - vida) + " de dano.");
    }

    public void curar(int pontos, AtaqueResultado resultado) {
        if (pontos <= 0) return;
        int antes = vida;
        vida = Math.min(vidaMax, vida + pontos);
        if (resultado != null) resultado.addLog(nome + " curou " + (vida - antes) + " de vida.");
    }

    // Hooks das passivas
    protected boolean tentarEsquivarAtaque() { return false; }

    protected int modificarDanoRecebido(int dano, boolean deEfeito) { return dano; }

    protected int regeneracaoMana() { return 0; }
}
