# Lab4-PPP — Padrões de Projeto em Java

Laboratório 4 da disciplina de **Padrões de Projeto em Programação (PPP)**.  
Implementações dos padrões estruturais **Decorator** e **Facade** em Java, organizadas em quatro exercícios independentes.

---

## Estrutura do Projeto

```
Lab4-PPP/
└── src/
    ├── Exercicio1/   → Decorator — Pizzaria
    ├── Exercicio2/   → Decorator — Cafeteria
    ├── Exercicio3/   → Facade   — Cinemateca
    └── Exercicio4/   → Facade   — Carro
```

---

## Pré-requisitos

- **Java JDK 8+**
- **IntelliJ IDEA** (o projeto já contém as configurações `.idea/`)

---

## Como Executar

1. Abra o projeto no IntelliJ IDEA (`File > Open > Lab4-PPP`)
2. Aguarde a indexação do projeto
3. Navegue até a classe `main` do exercício desejado
4. Clique com o botão direito e selecione **Run**

Cada exercício possui sua própria classe `main` independente.

---

## Exercícios

### Exercício 1 — Decorator: Pizzaria

**Padrão:** Decorator  
**Classe principal:** `Exercicio1.Pizzaria`

Simula um sistema de montagem de pizzas. Pizzas são criadas a partir de uma massa base e decoradas dinamicamente com ingredientes (toppings).

| Classe | Tipo | Descrição |
|---|---|---|
| `Pizza` | Interface | Contrato base: `getDescricao()` e `getCusto()` |
| `MassaFinaPizza` | Base concreta | Pizza de massa fina (R$ 15,00) |
| `MassaEspessaPizza` | Base concreta | Pizza de massa espessa (R$ 18,00) |
| `ToppingDecorator` | Decorator abstrato | Envolve qualquer `Pizza` |
| `Queijo` | Decorator concreto | Adiciona queijo (+R$ 3,00) |
| `Tomate` | Decorator concreto | Adiciona tomate (+R$ 2,00) |
| `Ovo` | Decorator concreto | Adiciona ovo (+R$ 4,00) |

**Pizzas demonstradas:**
- **Marguerita** → Massa Fina + Queijo + Tomate
- **Portuguesa** → Massa Espessa + Queijo + Ovo + Tomate

---

### Exercício 2 — Decorator: Cafeteria

**Padrão:** Decorator  
**Classe principal:** `Exercicio2.Cafeteria`

Simula um sistema de pedidos de bebidas. Bebidas base são decoradas com ingredientes extras que alteram descrição e custo.

| Classe | Tipo | Descrição |
|---|---|---|
| `Bebida` | Interface | Contrato base: `getDescricao()` e `calculaCusto()` |
| `Espresso` | Base concreta | Café espresso (R$ 5,00) |
| `Decaf` | Base concreta | Café descafeinado (R$ 4,50) |
| `DecoracaoDecorator` | Decorator abstrato | Envolve qualquer `Bebida` |
| `Leite` | Decorator concreto | Adiciona leite (+R$ 1,50) |
| `Canela` | Decorator concreto | Adiciona canela (+R$ 0,75) |
| `Chocolate` | Decorator concreto | Adiciona chocolate (+R$ 2,00) |

**Bebidas demonstradas:**
- Espresso simples
- Espresso + Leite + Canela
- Decaf + Chocolate + Leite

---

### Exercício 3 — Facade: Cinemateca

**Padrão:** Facade  
**Classe principal:** `Exercicio3.Cinemateca`

Simula o ritual de preparação de uma sessão de cinema em casa. A fachada `CinematecaFachada` coordena múltiplos subsistemas com dois métodos de alto nível.

| Classe | Tipo | Responsabilidade |
|---|---|---|
| `CinematecaFachada` | **Fachada** | Orquestra todos os subsistemas |
| `Amplificador` | Subsistema | `liga()`, `desliga()`, `ajustaVolume()` |
| `Luzes` | Subsistema | `liga()`, `desliga()` |
| `MaquinaDePipoca` | Subsistema | `liga()`, `desliga()`, `arrebentaPipoca()` |
| `Projetor` | Subsistema | `liga()`, `desliga()` |
| `StreamPlayer` | Subsistema | `liga()`, `desliga()`, `play()` |
| `Telao` | Subsistema | `abaixa()`, `sobe()` |

**Métodos da fachada:**
- `assistirFilme(String filme)` → executa o ritual completo de preparação
- `fimDoFilme()` → desliga e recolhe todos os equipamentos

---

### Exercício 4 — Facade: Carro

**Padrão:** Facade  
**Classe principal:** `Exercicio4.Carro`

Simula o processo de ligar e desligar um carro. A fachada `CarroFachada` abstrai a sequência de operações sobre os componentes internos.

| Classe | Tipo | Responsabilidade |
|---|---|---|
| `CarroFachada` | **Fachada** | Orquestra todos os subsistemas |
| `Motor` | Subsistema | `ligar()`, `desligar()` |
| `CintoDeSeguranca` | Subsistema | `travar()`, `destravar()` |
| `Porta` | Subsistema | `trancar()`, `destrancar()` |
| `Farol` | Subsistema | `acender()`, `apagar()` |
| `Radio` | Subsistema | `ligar()`, `desligar()`, `sintonizar()` |

**Métodos da fachada:**
- `iniciarCorrida(String estacao)` → liga motor, tranca portas, trava cinto, acende farol, liga e sintoniza o rádio
- `finalizarCorrida()` → desfaz tudo na ordem inversa

---

## Padrões Utilizados

### Decorator
Permite adicionar responsabilidades a um objeto dinamicamente, sem alterar sua classe. O decorator implementa a mesma interface do objeto decorado e o envolve, acrescentando comportamento antes ou depois de delegar a chamada.

```
[Interface]
     ↑
[Base concreta]   [Decorator abstrato] ← também implementa a interface
                         ↑
                  [Decorators concretos]
```

### Facade
Fornece uma interface simplificada para um conjunto de subsistemas complexos. O cliente interage apenas com a fachada, sem precisar conhecer ou coordenar os subsistemas diretamente.

```
[Cliente] → [Fachada] → [Subsistema A]
                      → [Subsistema B]
                      → [Subsistema C]
```
