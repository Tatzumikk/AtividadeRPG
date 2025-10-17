# AtividadeRPG – Sistema de Combate (Java)

Implementação de um mini-sistema de combate em Java usando o padrão Strategy para armas, com efeitos de status, classes de personagens e um gerenciador de batalha por turnos.

## Requisitos atendidos
- Interface `Arma` (Strategy) e 6 armas: Espada Longa, Arco Élfico, Cajado Arcano, Machado de Guerra, Adaga Sombria, Martelo Sagrado
- Classes de personagem: Guerreiro, Arqueiro, Mago, Paladino (híbrido)
- Ataque com dano básico + efeitos especiais (sangramento, queimadura, atordoado)
- Sistema de `StatusEffect` com aplicação e duração por turno
- Batalha com turnos, esquiva, redução de dano, regeneração de mana e troca de arma durante a batalha
- Lógica de vitória/derrota
- Sistema de crítico e variância de dano: 10% de crítico (x2) e variância ±20% aplicados aos ataques
- Ataque básico sem custo de mana quando não for possível usar a arma especial (evita empates)

## Como executar

```powershell
javac -d bin (Get-ChildItem -Recurse src/main/java/*.java).FullName; java -cp bin rpg.Main
```

## Estrutura
- `rpg.armas` – Armas e enum `WeaponKind`
- `rpg.efeitos` – Efeitos de status (sangramento, queimadura, atordoado)
- `rpg.personagens` – Base `Personagem`, atributos e classes específicas
- `rpg.combate` – `Batalha` e `AtaqueResultado`
- `rpg.util` – Utilidades gerais
- `rpg.Main` – Demonstração do sistema

## Observações de design
- Passiva do Guerreiro (Pele Dura): reduz todo dano recebido (inclusive DOT) em 20%.
- Passiva do Arqueiro (Esquiva): 25% de chance de evitar ataques diretos (não evita dano por turno de efeitos).
- Passiva do Mago (Regeneração): +10 de mana no início do seu turno (limitado ao máximo).
- Passiva do Paladino (Híbrido): reduz dano de DOT em 30%, regenera +5 de mana/turno e cura 5 de vida no início do turno.
- Arco Élfico realiza ataque em área (todos os inimigos) ao custo de mana.
- Adaga Sombria causa dano triplo se o alvo estiver atordoado (considerado “desprevenido”).
- Troca de arma é suportada e consome a ação do turno (no exemplo, agendada no turno 3).
- Quando o personagem não tem mana suficiente para usar a arma, ele realiza um ataque básico sem custo (com crítico e variância), assegurando que a batalha progride até um vencedor.

## Personagens
- Guerreiro
	- Atributos: Força 15, Destreza 8, Inteligência 5 | Vida 120, Mana 50
	- Passiva: Pele Dura (−20% de dano recebido)
	- Armas permitidas: Espadas, Machados
- Arqueiro
	- Atributos: Força 8, Destreza 15, Inteligência 7 | Vida 90, Mana 80
	- Passiva: Esquiva (25% de chance de evitar ataques diretos)
	- Armas permitidas: Arcos, Adagas
- Mago
	- Atributos: Força 5, Destreza 7, Inteligência 18 | Vida 70, Mana 150
	- Passiva: Regeneração (+10 de mana por turno)
	- Armas permitidas: Cajados, Adagas
- Paladino (Híbrido)
	- Atributos: Força 12, Destreza 9, Inteligência 12 | Vida 110, Mana 100
	- Passivas: −30% de dano por DOT; +5 de mana/turno; cura 5 de vida/turno
	- Armas permitidas: Espadas, Machados, Cajados

## Armas e efeitos
- Espada Longa (`ESPADA`)
	- Dano Base: 15 | Custo Mana: 0 | Requisito: Força ≥ 10
	- Efeito: Corte Profundo – 30% de causar Sangramento (5 por 3 turnos)
- Arco Élfico (`ARCO`)
	- Dano Base: 12 | Custo Mana: 15 | Requisito: Destreza ≥ 8
	- Efeito: Chuva de Flechas – Ataque em área (todos os inimigos)
- Cajado Arcano (`CAJADO`)
	- Dano Base: 8 | Custo Mana: 25 | Requisito: Inteligência ≥ 12
	- Efeito: Bola de Fogo – Aplica Queimadura (10 por 2 turnos)
- Machado de Guerra (`MACHADO`)
	- Dano Base: 18 | Custo Mana: 5 | Requisito: Força ≥ 15
	- Efeito: Golpe Esmagador – 25% de Atordoar (perde 1 turno)
- Adaga Sombria (`ADAGA`)
	- Dano Base: 10 | Custo Mana: 10 | Requisito: Destreza ≥ 12
	- Efeito: Ataque Furtivo – Dano triplo se o alvo estiver atordoado
- Martelo Sagrado (`MACHADO`)
	- Dano Base: 16 | Custo Mana: 20 | Requisitos: Força ≥ 12 e Inteligência ≥ 10
	- Efeitos únicos:
		- Roubo de Vida – cura 30% do dano causado
		- Sinergia Sagrada – se o alvo estiver com Sangramento ou Queimadura, causa +6 de dano adicional

## Crítico e variância
- Todos os ataques (especiais e básicos) aplicam:
	- Variância de dano: ±20%
	- Crítico: 10% de chance, multiplicador x2

## Ataque básico sem mana
- Se o personagem não tiver mana suficiente para usar sua arma especial:
	- Realiza um ataque básico único alvo usando o dano base da arma
	- Aplica também variância e crítico
	- Não aplica os efeitos especiais da arma

## Batalha e término
- A batalha roda em turnos até que um dos times fique sem personagens vivos.
- Existe um limite de segurança alto no `Main` apenas para evitar loops infinitos por bug.
