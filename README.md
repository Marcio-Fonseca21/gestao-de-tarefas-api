# Gestão de Tarefas (API REST)

Uma API REST desenvolvida para o gerenciamento eficiente de tarefas. O projeto foi estruturado seguindo rigorosamente os padrões de arquitetura de mercado, garantindo a separação de responsabilidades e a segurança dos dados trafegados.

##  Tecnologias Utilizadas
* **Java 21**
* **Spring Boot 4.x** (Spring WebMVC & Spring Data JPA)
* **MySQL** (Driver: `mysql-connector-j`)
* **Dozer Mapper 7.0** (Mapeamento automatizado de objetos)
* **Maven** (Gerenciador de dependências e build)

##  Estrutura e Padrões do Projeto
A arquitetura foi dividida de forma modular na infraestrutura `ao.com.fonseca`:

* **`controller`:** Exposição dos endpoints da API e definição das rotas HTTP.
* **`service`:** Camada isolada onde reside toda a regra de negócio do sistema.
* **`repository`:** Interface de comunicação e persistência com o banco de dados MySQL via JPA.
* **`entity`:** Representação fiel das tabelas e relacionamentos do banco de dados.
* **`tarefaDTO`:** Camada de segurança (Data Transfer Object) para evitar a exposição direta das entidades na rede.
* **`mapper`:** Utilização do **Dozer Core** para conversão limpa e performática entre Entidades e DTOs.
* **`exceptions`:** Centralização do tratamento global de erros para retornar respostas HTTP padronizadas.
* **`enumm`:** Padronização de constantes de negócio (como status ou prioridades da tarefa).

## Próximos Passos (Melhorias Futuras)
* [ ] Implementação de camada de segurança com controle de acesso e login de usuários (Spring Security + JWT).
* [ ] Adição de paginação e filtros dinâmicos na listagem de tarefas.
* [ ] Integração de documentação interativa com Swagger/OpenAPI.