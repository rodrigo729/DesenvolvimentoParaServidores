# Sistema Hospital - P1 e P2

Projeto desenvolvido para a **P1 e P2** da disciplina de **Desenvolvimento para Servidores I** do 4º semestre do curso de **Sistemas para internet** na **FATEC**.

## Sobre o Projeto

Sistema hospitalar em Java que modela a estrutura de uma instituição de saúde, demonstrando na prática os principais conceitos de **Programação Orientada a Objetos (POO)**:

- **Encapsulamento** — atributos privados com acesso via getters e setters
- **Herança** — hierarquia de classes (`Pessoa` → `Paciente`, `Medico` → `Diretor`)
- **Reescrita de método (Override)** — sobrescrita do método `mostraDados()` nas subclasses
- **Sobrecarga de método (Overloading)** — método `calcularBonus()` com diferentes assinaturas em `Medico`

## Estrutura de Classes

```
Pessoa (superclasse)
├── Paciente
├── Medico
│   └── Diretor
└── Especialidade (classe independente)
```

| Classe | Descrição |
|---|---|
| `Pessoa` | Superclasse com atributos `nome` e `cpf` |
| `Paciente` | Herda de `Pessoa`. Possui `prontuario`, `setor` e `indice_saude`. Calcula situação (alta possível/internado) |
| `Medico` | Herda de `Pessoa`. Possui `crm`, `salario` e `especialidade`. Calcula bônus com sobrecarga |
| `Diretor` | Herda de `Medico`. Possui `departamento` e reescrita do cálculo de bônus (60% + R$500) |
| `Especialidade` | Classe independente com informações de especialidades médicas |
| `Main` | Classe principal (`main`) que instancia e testa todas as classes |

## Pré-requisitos

- **Java JDK** 8 ou superior
- **Apache NetBeans** (ou qualquer IDE com suporte a projetos Ant)
- **MySQL** com banco de dados criado a partir do script `hospital.sql`

## Como Executar

1. Execute o script `hospital.sql` no MySQL para criar o banco de dados
2. Clone o repositório ou abra a pasta do projeto no NetBeans
3. Execute a classe `Main.java` (contém o método `main`)

Ou via terminal:

```bash
cd src
javac packageHospital/*.java
java packageHospital.Main
```

## Dados de Teste

- **Usuário**: `admin`
- **Senha**: `123456`
