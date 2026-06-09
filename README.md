# 🌿 Sistema de Monitoramento e Priorização de Roçada
 
## 🛣️ Sobre o Projeto
Este sistema foi desenvolvido para a **Sprint 2 da disciplina de Programação Orientada a Objetos (POO)**. O objetivo principal é automatizar o processo de monitorização, previsão de crescimento de vegetação e priorização de intervenções operacionais (roçada mecânica, roçada manual ou pulverização) nas bermas das rodovias administradas pela Motiva.
 
O algoritmo varre os trechos de rodovia registados, analisa o nível crítico da vegetação com base em regras de negócio específicas (como a influência da humidade no ritmo de crescimento) e gera automaticamente um relatório operacional de prioridades.
 
---
 
## 🏗️ Conceitos de POO Aplicados
 
O projeto integra a evolução e as correções pendentes da Sprint 1 com a arquitetura avançada exigida na Sprint 2:
 
1. **Classes Abstratas (`IntervencaoOperacional`)**: Implementação de uma abstração pura que serve como modelo de base para as ações de manutenção. Define o método abstrato `executarServico()`, obrigando as classes filhas (`RocadaMecanizada` e `Pulverizacao`) a fornecerem as suas próprias lógicas concretas de execução.
2. **Interfaces (`MonitoravelViaIoT`)**: Criação de um contrato de comportamento totalmente desacoplado da hierarquia de classes principal. Aplicado exclusivamente a trechos tecnológicos (`TrechoRodoviaInteligente`), permitindo a transmissão automática de dados de sensores sem a necessidade de inspeções visuais manuais.
3. **Encapsulamento e Regras de Negócio**: Atributos críticos como `nivelVegetacao` estão estritamente protegidos (privados). As validações bloqueiam valores inválidos (negativos) tanto na criação via construtor como durante o método `registrarCrescimento()`.
4. **Associação (Relação "TEM-UM")**: Correção da arquitetura de domínio onde cada `TrechoRodovia` possui e gere de forma associada a sua `EquipeManutencao` alocada, e não o inverso.
 
---
 
## 📁 Estrutura do Repositório
 
```text
sprint 2 poo/
├── .gitignore
├── README.md
└── src/
    ├── EquipeManutencao.java
    ├── GerenciadorDePrioridades.java
    ├── IntervencaoOperacional.java
    ├── Main.java
    ├── MonitoravelViaIoT.java
    ├── Pulverizacao.java
    ├── RocadaMecanizada.java
    ├── TrechoRodovia.java
    └── TrechoRodoviaInteligente.java
AI Tools Directory - dealsbe.com
Find useful AI tools for content, code, design, research, and automation.
 