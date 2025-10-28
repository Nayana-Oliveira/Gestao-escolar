# Sistema de Gestão Escolar (MVC em Java)

Um sistema de console para gestão escolar, desenvolvido 100% em Java puro, sem frameworks. O projeto é focado em demonstrar a implementação da arquitetura **MVC (Model-View-Controller)** e a **separação de responsabilidades**.

O sistema permite cadastrar alunos, turmas, lançar notas e gerar relatórios de desempenho, persistindo todos os dados em um arquivo binário local.

## Funcionalidades

* **Gestão de Alunos:** Cadastrar novos alunos e lançar notas por disciplina.
* **Gestão de Turmas:** Cadastrar novas turmas e associar alunos a elas.
* **Relatórios:**
    * **Boletim do Aluno:** Exibe todas as notas, a média final e a situação (Aprovado/Reprovado).
    * **Relatório de Turma:** Lista todos os alunos de uma turma, suas médias e situação.
* **Persistência de Dados:** Todos os dados (alunos, turmas, notas) são salvos automaticamente em um arquivo binário (`school.dat`) ao sair e carregados ao iniciar.

## Arquitetura Aplicada (MVC)

O projeto é dividido em três camadas principais para garantir a separação de responsabilidades:

### 1. Model
Responsável pela lógica de negócios, entidades de dados e persistência.
* **`model/entities/`**: Contém as classes de dados (`Student`, `SchoolClass`, `Grade`). Elas implementam `Serializable` para permitir a persistência.
* **`model/persistence/`**:
    * `SchoolDatabase.java`: Um objeto contêiner que armazena todas as listas (alunos, turmas) e é o objeto principal a ser serializado.
    * `PersistenceService.java`: Classe responsável pela lógica de serialização e desserialização (salvar e carregar) do `SchoolDatabase` em um arquivo binário.

### 2. View
Responsável exclusivamente pela interação com o usuário (UI de console).
* **`view/ConsoleView.java`**: Imprime os menus, solicita dados ao usuário (`Scanner`) e formata a exibição de relatórios. Não contém nenhuma lógica de negócios.

### 3. Controller
A camada central que orquestra o fluxo da aplicação.
* **`controller/SchoolController.java`**: Atua como o "cérebro". Ele recebe as entradas da `View`, processa-as, solicita dados ao `Model` (banco de dados), atualiza o `Model` e envia os dados de volta para a `View` exibir.

## Tecnologias

* **Java 17**
* **Java Serialization:** Utilizada para persistência de objetos em arquivo binário.
* **Maven:** Para gerenciamento do projeto e criação do build executável.

## Como Executar

Você precisará ter o JDK 17 (ou superior) e o Maven instalados.

1.  Clone o repositório:
    ```bash
    git clone <url-do-repositorio>
    ```

2.  Navegue até a pasta raiz do projeto:
    ```bash
    cd GestaoEscolar
    ```

3.  Compile e empacote o projeto usando o Maven:
    ```bash
    mvn clean package
    ```

4.  Execute o arquivo `.jar` gerado (que estará na pasta `target/`):
    ```bash
    java -jar target/GestaoEscolar-1.0.0.jar
    ```

Ao executar pela primeira vez, o sistema criará um arquivo `school.dat` na pasta raiz para armazenar os dados.