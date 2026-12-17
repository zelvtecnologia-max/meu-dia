# Meu Dia — Backend

API REST da plataforma Meu Dia, voltada à consulta de serviços de proteção e à gestão de informações por usuárias e equipes autorizadas. Este repositório contém somente o backend; não inclui interface web ou aplicativo frontend.

## 🚀 Tecnologias

| Camada | Tecnologia |
|---|---|
| Linguagem | Java 21 |
| Framework | Spring Boot 4.2.0 |
| API HTTP | Spring Web MVC |
| Persistência | Spring Data JPA e Hibernate |
| Banco local | H2 em memória |
| Banco para produção | MySQL Connector/J |
| Migrações de produção | Flyway |
| Segurança | Spring Security, sessão HTTP, BCrypt e proteção CSRF |
| Criptografia de dados sensíveis | AES-GCM e impressão HMAC |
| Build | Apache Maven |
| Testes | Spring Boot Test, JUnit e Mockito |

O projeto não contém JWT, Lombok, SpringDoc/Swagger ou Spring Actuator.

## 📁 Estrutura do projeto

```text
src/
├── main/
│   ├── java/com/example/meu_dia_brumado/
│   │   ├── MeuDiaApplication.java
│   │   ├── SecurityConfiguration.java
│   │   ├── controller/
│   │   │   ├── AdministracaoOperacaoController.java
│   │   │   ├── AuditoriaController.java
│   │   │   ├── CatalogoAdministracaoController.java
│   │   │   ├── ConfiguracaoPrivacidadeController.java
│   │   │   ├── ConteudoPublicoController.java
│   │   │   ├── CsrfController.java
│   │   │   ├── DiretorioController.java
│   │   │   ├── GestaoController.java
│   │   │   ├── InicioController.java
│   │   │   ├── OperacaoController.java
│   │   │   ├── PerfilApoioController.java
│   │   │   └── UsuarioAdministrativoController.java
│   │   ├── model/          # Entidades JPA e conversor de dados sensíveis
│   │   ├── repository/     # Repositórios Spring Data JPA
│   │   └── service/        # Regras de negócio, validações e auditoria
│   └── resources/
│       ├── META-INF/
│       │   └── additional-spring-configuration-metadata.json # Dicas de propriedades para a IDE
│       ├── application.properties       # Perfil local com H2
│       ├── application-prod.properties  # Configuração de produção com MySQL
│       ├── data.sql                     # Dados iniciais do perfil local
│       └── db/migration/                # Migrações Flyway V1 a V14
└── test/
    ├── java/com/example/meu_dia_brumado/
    └── resources/application.properties
```

### Domínio

As entidades implementadas incluem:

- **Apoio e conteúdo:** `Usuaria`, `PerfilApoio`, `ContatoConfianca`, `InformacaoSeguranca`, `ConteudoEducativo` e `Testemunho`.
- **Diretório:** `Instituicao`, `ServicoAtendimento` e `CanalOficial`.
- **Equipe e acesso:** `UsuarioAdministrativo`, `Administrador`, `ProfissionalAutorizado`, `PerfilAcesso` e `Permissao`.
- **Operação:** `Vitima`, `Agressor`, `Regiao`, `Agente`, `Supervisor`, `Ronda`, `Ocorrencia`, `MedidaProtetiva` e `AlertaMedida`.
- **Gestão:** `RelatorioEstatistico`, `RegistroAuditoria` e `ConfiguracaoPrivacidade`.

## ⚙️ Configuração e execução

### Requisitos

- JDK 21.
- Maven 3.9 ou superior instalado e disponível no terminal como `mvn`.
- Não é necessário instalar MySQL para executar o perfil local.

### Banco local

O perfil padrão configura H2 em memória em `src/main/resources/application.properties`. O Spring/Hibernate cria as tabelas ao iniciar. Os registros existem somente durante a execução e são apagados quando o processo para.

Inicie no Windows:

```powershell
mvn spring-boot:run
```

No Linux ou macOS:

```bash
mvn spring-boot:run
```

Por padrão, a API fica em `http://localhost:8080`. A rota `GET /` informa se o backend iniciou.

### Dados sensíveis e conta administrativa local

Para cadastrar usuárias, autenticar contas ou gravar dados protegidos, configure `SECURITY_ENCRYPTION_KEY` com uma chave Base64 que represente 32 bytes. Gere uma chave própria e mantenha-a segura; sem ela, operações que calculam impressões HMAC ou criptografam dados sensíveis falham. Não troque a chave depois de gravar dados sem planejar a recriptografia.

Para criar a conta administrativa inicial no início da aplicação, configure também:

- `BOOTSTRAP_ADMIN_EMAIL`
- `BOOTSTRAP_ADMIN_PASSWORD` — entre 12 e 72 bytes UTF-8.
- `BOOTSTRAP_ADMIN_NAME` — opcional; o padrão é `Administrador inicial`.

Sem e-mail e senha inicial, nenhuma conta administrativa padrão é criada. Não há credenciais padrão embutidas no projeto.

### MySQL em produção

O perfil `prod` usa MySQL, Hibernate em modo `validate` e Flyway para aplicar as migrações. Ele também exige configuração de TLS do servidor. Defina as variáveis abaixo no ambiente antes de iniciar:

| Variável | Uso |
|---|---|
| `DB_URL` | URL JDBC, por exemplo `jdbc:mysql://localhost:3306/meu_dia?sslMode=VERIFY_IDENTITY&serverTimezone=UTC` |
| `DB_USERNAME` | Usuário do MySQL |
| `DB_PASSWORD` | Senha do MySQL |
| `SECURITY_ENCRYPTION_KEY` | Chave Base64 de 32 bytes para dados sensíveis |
| `SERVER_SSL_KEY_STORE` | Caminho para o keystore TLS |
| `SERVER_SSL_KEY_STORE_PASSWORD` | Senha do keystore |
| `SERVER_SSL_KEY_STORE_TYPE` | Tipo do keystore; padrão `PKCS12` |
| `SERVER_SSL_KEY_ALIAS` | Alias do certificado |
| `APP_CORS_ALLOWED_ORIGINS` | Origens permitidas para o frontend, separadas por vírgula |

Ative o perfil com `SPRING_PROFILES_ACTIVE=prod`. O servidor passa a usar a porta `8443` e HTTPS. Os segredos e certificados devem ser fornecidos pelo ambiente de implantação, nunca commitados no repositório.

## 📚 API REST

Base local: `http://localhost:8080`.

### Consultas públicas

| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/` | Status e algumas rotas úteis |
| GET | `/api/csrf` | Token CSRF para chamadas de escrita e login |
| GET | `/api/diretorio/instituicoes` | Lista instituições |
| GET | `/api/diretorio/instituicoes/{id}` | Consulta uma instituição |
| GET | `/api/diretorio/instituicoes/{id}/servicos` | Lista serviços de uma instituição |
| GET | `/api/diretorio/canais-oficiais` | Lista canais oficiais |
| GET | `/api/conteudos/educativos` | Lista conteúdos publicados |
| GET | `/api/conteudos/educativos/{id}` | Consulta conteúdo publicado |
| GET | `/api/conteudos/testemunhos` | Lista testemunhos liberados para publicação |

### Autenticação e sessão

A autenticação usa sessão do Spring Security, não JWT. Primeiro obtenha o token em `GET /api/csrf`; depois envie o cookie de sessão e o token no cabeçalho `X-CSRF-TOKEN`.

| Método | Endpoint | Campos de formulário |
|---|---|---|
| POST | `/api/login` | `email`, `password` |
| POST | `/api/logout` | Sem campos |

O login retorna `204` quando aceito e `401` para credenciais inválidas. O Postman deve manter os cookies entre requisições. Requisições de escrita precisam do token CSRF.

### Perfil de apoio

O cadastro é público. Os demais endpoints exigem sessão da própria usuária.

| Método | Endpoint | Campos de formulário |
|---|---|---|
| POST | `/api/apoio/cadastro` | `email`, `senha` |
| DELETE | `/api/apoio/conta` | — |
| GET | `/api/apoio/contatos` | — |
| POST | `/api/apoio/contatos` | `nome`, `telefone` |
| PUT | `/api/apoio/contatos/{id}` | `nome`, `telefone` |
| DELETE | `/api/apoio/contatos/{id}` | — |
| GET | `/api/apoio/informacoes` | — |
| POST | `/api/apoio/informacoes` | `titulo`, `descricao` |
| PUT | `/api/apoio/informacoes/{id}` | `titulo`, `descricao` |
| DELETE | `/api/apoio/informacoes/{id}` | — |

### Administração

As rotas administrativas exigem uma conta autenticada com a permissão correspondente.

| Método | Endpoint | Descrição / campos |
|---|---|---|
| GET | `/api/admin/usuarios` | Lista contas administrativas |
| POST | `/api/admin/usuarios` | Cria conta; `nome`, `email`, `senha`, `perfil` |
| PUT | `/api/admin/usuarios/{id}` | Atualiza; `nome`, `perfil`, `ativo` |
| PUT | `/api/admin/usuarios/{id}/senha` | Redefine; `novaSenha` |
| GET | `/api/admin/instituicoes` | Lista instituições para administração |
| POST | `/api/admin/instituicoes` | Cria; `nome`, `endereco`; opcionais `telefone`, `horarioAtendimento` |
| PUT | `/api/admin/instituicoes/{id}` | Atualiza instituição |
| DELETE | `/api/admin/instituicoes/{id}` | Exclui instituição |
| GET | `/api/admin/instituicoes/{instituicaoId}/servicos` | Lista serviços da instituição |
| POST | `/api/admin/instituicoes/{instituicaoId}/servicos` | Cria serviço; `nome`; opcionais `descricao`, `formaAtendimento`, `contato` |
| PUT | `/api/admin/instituicoes/{instituicaoId}/servicos/{id}` | Atualiza serviço |
| DELETE | `/api/admin/instituicoes/{instituicaoId}/servicos/{id}` | Exclui serviço |
| GET | `/api/admin/conteudos/educativos` | Lista conteúdos, incluindo não publicados |
| POST | `/api/admin/conteudos/educativos` | Cria; `titulo`, `texto`, `categoria`, `fonte`; opcionais `dataRevisao`, `publicado` |
| PUT | `/api/admin/conteudos/educativos/{id}` | Atualiza conteúdo |
| DELETE | `/api/admin/conteudos/educativos/{id}` | Exclui conteúdo |
| GET | `/api/admin/conteudos/testemunhos` | Lista todos os testemunhos |
| POST | `/api/admin/conteudos/testemunhos` | Cria; `texto`, `status`; opcionais `autorizadoPublicacao`, `dataAutorizacao` |
| PUT | `/api/admin/conteudos/testemunhos/{id}` | Atualiza testemunho |
| DELETE | `/api/admin/conteudos/testemunhos/{id}` | Exclui testemunho |
| GET | `/api/admin/regioes` | Lista regiões |
| POST | `/api/admin/regioes` | Cria; `nome`, `municipio` |
| PUT | `/api/admin/regioes/{id}` | Atualiza; `nome`, `municipio` |
| GET | `/api/admin/agentes` | Lista agentes |
| POST | `/api/admin/agentes` | Cria; `usuarioId`, `matricula`; opcionais `posto`, `contato` |
| GET | `/api/admin/supervisores` | Lista supervisores |
| POST | `/api/admin/supervisores` | Cria; `usuarioId`, `matricula`; opcional `setor` |
| GET | `/api/admin/configuracoes-privacidade` | Lista configurações |
| POST | `/api/admin/configuracoes-privacidade` | Cria; `nome`, `valor`; opcionais `notificacoesDiscretas`, `preferenciasNotificacao` |
| PUT | `/api/admin/configuracoes-privacidade/{id}` | Atualiza configuração |
| GET | `/api/admin/auditoria` | Consulta os registros de auditoria mais recentes |

Os perfis aceitos ao cadastrar usuário são `AGENTE`, `SUPERVISOR` e `ADMINISTRADOR`. Para datas, use `AAAA-MM-DD`. As escritas usam `application/x-www-form-urlencoded`.

### Operação

As rotas `/api/operacao/**` exigem login e a permissão `OPERAR_ATENDIMENTOS`.

| Método | Endpoint | Descrição / campos |
|---|---|---|
| GET | `/api/operacao/regioes` | Lista regiões |
| GET | `/api/operacao/agentes` | Lista agentes |
| GET | `/api/operacao/vitimas` | Lista vítimas com CPF mascarado |
| GET | `/api/operacao/vitimas/{id}` | Consulta vítima |
| POST | `/api/operacao/vitimas` | Cria; `nome`, `cpf`, `endereco`, `telefone` |
| PUT | `/api/operacao/vitimas/{id}` | Atualiza vítima |
| GET | `/api/operacao/vitimas/{id}/historico` | Histórico de ocorrências |
| GET | `/api/operacao/vitimas/{id}/medidas` | Medidas protetivas da vítima |
| GET | `/api/operacao/agressores` | Lista agressores com dados limitados |
| GET | `/api/operacao/agressores/{id}` | Consulta agressor |
| POST | `/api/operacao/agressores` | Cria; `nome`; opcionais `cpf`, `endereco`, `telefone` |
| PUT | `/api/operacao/agressores/{id}` | Atualiza agressor |
| GET | `/api/operacao/agressores/{id}/historico` | Histórico de ocorrências |
| GET | `/api/operacao/rondas` | Lista rondas |
| GET | `/api/operacao/rondas/{id}/ocorrencias` | Ocorrências de uma ronda |
| POST | `/api/operacao/rondas` | Cria; `dataHora`, `local`, `situacao`, `regiaoId`, `agentesIds`; opcional `observacoes` |
| PUT | `/api/operacao/rondas/{id}` | Atualiza ronda |
| GET | `/api/operacao/ocorrencias` | Lista ocorrências |
| POST | `/api/operacao/ocorrencias` | Cria; `descricao`, `dataHora`, `local`, `situacao`, `vitimaId`, `regiaoId`; opcionais `observacoes`, `agressorId`, `medidaProtetivaId`, `rondaId`, `descumprimentoMedida` |
| PUT | `/api/operacao/ocorrencias/{id}` | Atualiza; `descricao`, `situacao`; opcional `observacoes` |
| GET | `/api/operacao/medidas-protetivas` | Lista medidas |
| POST | `/api/operacao/medidas-protetivas` | Cria; `identificacao`, `tipo`, `dataInicio`, `status`, `vitimaId`; opcionais `dataFim`, `agressorId` |
| PUT | `/api/operacao/medidas-protetivas/{id}` | Atualiza; `status`; opcional `dataFim` |

`dataHora` usa `AAAA-MM-DDTHH:mm:ss`; campos de data usam `AAAA-MM-DD`. Para enviar vários `agentesIds` no Postman, repita essa chave no formulário.

### Gestão

As rotas `/api/gestao/**` exigem a permissão `CONSULTAR_RELATORIOS`.

| Método | Endpoint | Descrição / campos |
|---|---|---|
| GET | `/api/gestao/alertas` | Lista alertas ativos |
| PUT | `/api/gestao/alertas/{id}/tratar` | Marca alerta como tratado |
| POST | `/api/gestao/relatorios` | Gera e salva relatório; `inicio` e `fim` opcionais (`AAAA-MM-DD`) |
| GET | `/api/gestao/relatorios/{id}` | Consulta relatório salvo |

### Formato de requisição e respostas

- Requisições de escrita recebem campos como formulário `application/x-www-form-urlencoded`; os controllers atuais não recebem payload JSON nesses endpoints.
- Mantenha o cookie de sessão e envie `X-CSRF-TOKEN` nas requisições de escrita.
- Respostas comuns: `200` em consultas/atualizações, `201` em criações, `204` em operações sem corpo, `400` em validação, `401` sem autenticação, `403` sem permissão ou CSRF válido, `404` para recurso inexistente e `409` em conflito.
- Para integração com frontend local, CORS permite por padrão `http://localhost:3000` e `http://localhost:5173`. Configure `APP_CORS_ALLOWED_ORIGINS` com origens exatas separadas por vírgula em outros ambientes. O frontend deve enviar cookies de sessão (`credentials: "include"`) e o token CSRF.

## 🧪 Build e testes

No Windows:

```powershell
mvn test
mvn verify
```

No Linux ou macOS:

```bash
mvn test
mvn verify
```

O perfil de teste usa H2 em memória. Para gerar o JAR:

```powershell
mvn package
```

## 🔐 Proteção de dados

Senhas são armazenadas com BCrypt. Campos pessoais definidos no modelo são convertidos usando AES-GCM, e impressões HMAC são usadas para localizar alguns identificadores sem armazená-los em texto puro. A chave `SECURITY_ENCRYPTION_KEY` deve ser mantida fora do código e dos commits. Os endpoints de operação retornam dados conforme as regras de acesso e algumas listagens mascaram CPF.

## 📌 Escopo atual

- Backend REST, sem páginas HTML nem frontend incluído.
- H2 temporário para desenvolvimento local e testes; MySQL com migrações Flyway na configuração de produção.
- A API usa sessão e CSRF; não há autenticação JWT implementada.
- Não há documentação Swagger/OpenAPI nem endpoints Actuator configurados neste projeto.
