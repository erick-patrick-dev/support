# Trabalho 02 - Sistema de Gerenciamento de Chamados de Suporte Técnico (Support API)

## 🛠️ Tecnologias Utilizadas
- Java 21
- Spring Boot
- Maven
- Spring Data JPA / Hibernate
- PostgreSQL (`meu_projeto`)

---

## 🔬 1. Análise Técnica

### - Como o Spring Boot recebe e processa requisições HTTP?
O Spring Boot utiliza o ecossistema Spring MVC. Quando uma requisição HTTP chega ao servidor embutido (Tomcat), o `DispatcherServlet` intercepta a chamada, analisa a URL, os parâmetros/corpo e o método HTTP (`GET`, `POST`, `PUT`, `DELETE`) e direciona para o método correspondente mapeado em `ChamadoRestController` por meio de anotações como `@GetMapping`, `@PostMapping`, `@PutMapping` e `@DeleteMapping`.

### - Qual é a função do Controller na aplicação?
O `ChamadoRestController` atua como a camada de entrada e saída da API REST. Ele recebe as requisições HTTP, extrai variáveis de caminho (`@PathVariable`), parâmetros de consulta (`@RequestParam`) e o corpo da requisição (`@RequestBody`) no formato de DTOs de entrada, delega o processamento para o `ChamadoService` e devolve a resposta em DTOs de saída encapsulada em `ResponseEntity` com os códigos HTTP adequados (`200`, `201`, `204` e `404`).

### - Como ocorre a conversão entre objetos Java e JSON?
Essa serialização e desserialização é feita automaticamente pelo **Jackson**, biblioteca integrada ao Spring Boot. Quando um endpoint retorna um DTO ou coleção de DTOs em `ResponseEntity`, o Jackson converte esses objetos Java em JSON; quando chega uma requisição com corpo JSON (como em `POST /chamados` e `PUT /chamados/{id}`), o Jackson o converte para o DTO de entrada correspondente. Além disso, o uso de DTOs separa o contrato externo da API da entidade JPA `Chamado` persistida no banco.

### - Como o PostgreSQL e o Hibernate atuam na persistência dos chamados?
No Trabalho 02, o armazenamento em memória foi substituído pela persistência relacional no **PostgreSQL** (banco `meu_projeto`) por meio do **Spring Data JPA** e do **Hibernate**. A entidade `Chamado` mapeia os atributos (`id`, `titulo`, `solicitante`, `setor`, `prioridade` e `status`) para a tabela no banco, o `ChamadoRepository` (`JpaRepository`) executa as operações e consultas no banco, e o `ChamadoService` coordena as regras de negócio, atualizações e conversões entre entidade e DTOs. Como os registros ficam gravados no PostgreSQL, os chamados — incluindo os cadastros iniciais e as alterações via CRUD — permanecem armazenados mesmo após reiniciar a aplicação.


---

## 🧪 2. Evidências de Testes (Demonstração das 8 Requisições)

### Teste 1: Listar todos os chamados
* **Requisição:** `GET /chamados`
* **Resposta HTTP:** `200 OK`
<img width="1182" height="926" alt="image" src="https://github.com/user-attachments/assets/4514e39e-105d-41a5-a0f1-502ca0843f02" />
<img width="1194" height="932" alt="image" src="https://github.com/user-attachments/assets/50ddfcd6-d987-4b01-83c5-6b7a13a2910b" />

  
* **Explicação:** Retorna a lista completa contendo os chamados iniciais cadastrados em memória.

### Teste 2: Consultar chamado por ID (Sucesso)
* **Requisição:** `GET /chamados/10`
* **Resposta HTTP:** `200 OK`
<img width="1175" height="948" alt="image" src="https://github.com/user-attachments/assets/cd074361-a7cc-4ce5-ac38-ffb973a03a13" />

* **Explicação:** Busca e retorna o chamado específico cujo ID seja igual a 10.

### Teste 3: Consultar chamado por ID (Sem correspondência / Não encontrado)
* **Requisição:** `GET /chamados/45`
* **Resposta HTTP:** `404 Not Found`
<img width="1179" height="943" alt="image" src="https://github.com/user-attachments/assets/7765ebee-0427-4dff-90fc-3e3428d7b158" />

  
* **Explicação:** Demonstra o comportamento da API quando é buscado um ID que não existe na lista em memória.

### Teste 4: Filtrar chamados por setor
* **Requisição:** `GET /chamados/setor?nome=TI`
* **Resposta HTTP:** `200 OK`
<img width="1182" height="929" alt="image" src="https://github.com/user-attachments/assets/bea54367-8fd1-4e5e-bfe6-1dce29152bdb" />

  
* **Explicação:** Utiliza Streams do Java para filtrar e retornar apenas os chamados pertencentes ao setor financeiro (case-insensitive).

### Teste 5: Filtrar chamados por prioridade
* **Requisição:** `GET /chamados/prioridade?nivel=baiXa`
* **Resposta HTTP:** `200 OK`
<img width="1185" height="937" alt="image" src="https://github.com/user-attachments/assets/fa6459c5-65b7-4a9f-a4b8-a63c72ad5a31" />


* **Explicação:** Filtra os registros comparando o nível de prioridade informado na query string.

### Teste 6: Buscar chamados por termo no título
* **Requisição:** `GET /chamados/busca?texto=impRessora`
* **Resposta HTTP:** `200 OK`
<img width="1185" height="947" alt="image" src="https://github.com/user-attachments/assets/ba21ab3c-4358-41bc-8c5d-d7d90ab81eef" />

  
* **Explicação:** Realiza uma busca textual parcial e case-insensitive nos títulos dos chamados.

### Teste 7: Listar chamados críticos (Alta prioridade e não resolvidos)
* **Requisição:** `GET /chamados/criticos`
* **Resposta HTTP:** `200 OK`
<img width="1188" height="944" alt="image" src="https://github.com/user-attachments/assets/fd0ba90d-fa79-421d-a667-cd8a8042d1d6" />


* **Explicação:** Aplica uma regra de negócio combinada usando múltiplos filtros (prioridade ALTA + status diferente de RESOLVIDO).

### Teste 8: Cadastrar um novo chamado
* **Requisição:** `POST /chamados`
<img width="1180" height="931" alt="image" src="https://github.com/user-attachments/assets/61c7578b-5477-4448-a841-2eb522319478" />
<img width="1187" height="925" alt="image" src="https://github.com/user-attachments/assets/fa2d3e26-b07f-4326-a0c8-9926cf364062" />

### Teste 9: Atualizar um chamado existente
* **Requisição:** PUT /chamados/{id}
* **Resposta HTTP:** 200 OK (ou 404 Not Found caso o ID não exista)
<img width="1176" height="801" alt="image" src="https://github.com/user-attachments/assets/a36c7a34-3a04-4466-9311-b9d4f21e4ce4" />


### Teste 10: Excluir um chamado
* **Requisição:** DELETE /chamados/{id}
* **Resposta HTTP:** 204 No Content (ou 404 Not Found caso o ID não exista)
<img width="1186" height="834" alt="image" src="https://github.com/user-attachments/assets/8063d91a-7eb5-4e90-9b43-1b9b18489de3" />

