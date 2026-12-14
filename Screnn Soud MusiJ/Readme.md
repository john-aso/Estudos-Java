# 🎵 ScreenSound MusiJ

Aplicação backend desenvolvida em **Java** com **Spring Boot** e **Spring Data JPA** para gerenciamento de artistas, músicas e playlists, integrando múltiplas **APIs REST** externas e **Inteligência Artificial Generativa** com persistência em banco de dados relacional **PostgreSQL**.

---

## 🚀 Funcionalidades

- **Cadastro de Artistas:** Busca metadados oficiais de artistas (gravadora, ano de formação/nascimento, estilo musical) via **TheAudioDB API** e persiste no PostgreSQL.
- **Cadastro de Músicas com Validação de Unicidade:** Consulta faixas na **iTunes Search API**, converte a duração e bloqueia duplicidades no banco de dados (`@Column(unique = true)` + verificação via Spring Data JPA).
- **Listagem e Playlist Ordenada (A–Z):** Consulta customizada utilizando **JPQL (`@Query`)** para retornar as músicas cadastradas em ordem alfabética, formatando a duração de milissegundos para `mm:ss`.
- **Busca de Músicas por Artista:** Integração com o endpoint de catálogo da iTunes Search API utilizando **Java Streams** para ordenação e filtragem dos resultados no console.
- **Biografia de Artistas com IA:** Integração com a **OpenAI API** (`gpt-4o-mini`) para gerar resumos enciclopédicos objetivos sobre qualquer artista pesquisado, com controle de tokens e quebra de linha automática para leitura no terminal.

---

## 🛠️ Tecnologias e Ferramentas Utilizadas

- **Linguagem:** Java 25
- **Framework:** Spring Boot 4 / Spring Data JPA
- **Banco de Dados:** PostgreSQL
- **Consultas & Persistência:** Hibernate ORM, JPQL (`@Query`), Derived Queries
- **Consumo de APIs & JSON:** `java.net.http.HttpClient`, Jackson (`ObjectMapper`, `@JsonAlias`, `Records` / DTOs)
- **Integrações Externas:**
    - [TheAudioDB API](https://www.theaudiodb.com/) (dados de artistas)
    - [iTunes Search API](https://developer.apple.com/library/archive/documentation/AudioVideo/Conceptual/iTuneSearchAPI/) (catálogo e duração de faixas)
    - [OpenAI Java SDK](https://github.com/openai/openai-java) (resumos biográficos com `gpt-4o-mini`)
- **Gerenciador de Dependências:** Maven

---

## ⚙️ Pré-requisitos e Configuração

1. **Java JDK 21+** (desenvolvido com JDK 25) e **Maven** instalados.
2. **PostgreSQL** rodando localmente com um banco de dados criado (ex: `alura_musicas`).
3. Configure o arquivo `src/main/resources/application.properties` com as credenciais do seu banco:

```properties
spring.datasource.url=jdbc:postgresql://${DB_HOST}/${DB_NAME}
spring.datasource.username=${DB_USER}
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true