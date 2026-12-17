# Meu Dia

Aplicação da ZELV Tecnologia para consulta de serviços de proteção à mulher e apoio à organização de informações por equipes autorizadas.

## Requisitos

- Java 21

## Banco de dados

No desenvolvimento, a aplicação usa H2 em memória por padrão. Não é necessário instalar ou configurar um banco para iniciar a API, mas os dados são apagados quando a aplicação reinicia. O Hibernate cria as tabelas automaticamente nesse modo.

Para produção, o perfil `prod` está preparado para MySQL, com credenciais fornecidas por variáveis de ambiente:

- `DB_URL`: URL JDBC do MySQL
- `DB_USERNAME`: usuário do banco
- `DB_PASSWORD`: senha do banco

Exemplo de URL: `jdbc:mysql://localhost:3306/meu_dia?createDatabaseIfNotExist=true&serverTimezone=UTC`.

Não use credenciais padrão em ambientes compartilhados ou de produção. As tabelas são criadas por migrações Flyway; o Hibernate valida o esquema sem alterá-lo automaticamente.

No perfil `prod`, as migrações versionadas do Flyway criam o esquema ao iniciar a aplicação. A migração inicial cria as tabelas do diretório e inclui os canais oficiais 190 e Ligue 180.

## API pública do diretório

- `GET /api/diretorio/instituicoes`: lista as instituições cadastradas.
- `GET /api/diretorio/instituicoes/{id}`: consulta uma instituição.
- `GET /api/diretorio/instituicoes/{id}/servicos`: lista os serviços da instituição.
- `GET /api/diretorio/canais-oficiais`: lista canais como o 190 e o Ligue 180, com suas finalidades.

## API pública de conteúdo

- `GET /api/conteudos/educativos`: lista materiais educativos publicados.
- `GET /api/conteudos/educativos/{id}`: consulta um material educativo publicado.
- `GET /api/conteudos/testemunhos`: lista somente testemunhos publicados com autorização de publicação confirmada.

## Estrutura do perfil de apoio

A migração V3 cria o perfil de apoio, contatos de confiança e informações de segurança vinculados a cada usuária. Ainda não há rotas HTTP para esses dados; elas serão adicionadas com autenticação e autorização por usuária.

## Autenticação administrativa

A aplicação usa login por formulário com sessão e proteção CSRF padrão do Spring Security. As consultas públicas existentes permanecem abertas por `GET`. Rotas futuras ficam preparadas para os grupos `/api/admin/**` (administrador), `/api/gestao/**` (supervisor e administrador) e `/api/operacao/**` (agente, supervisor e administrador).

Para criar o primeiro administrador, configure `BOOTSTRAP_ADMIN_EMAIL` e `BOOTSTRAP_ADMIN_PASSWORD` no ambiente antes de iniciar a aplicação. A senha deve ter pelo menos 12 caracteres e é armazenada usando BCrypt. Sem essas variáveis, nenhuma conta padrão é criada. A autenticação é feita por sessão: consulte `GET /api/csrf`, mantenha o cookie de sessão e envie o token CSRF no header indicado ao fazer `POST /api/login` com os campos `email` e `password`. O login responde `204`; credenciais inválidas respondem `401`. Use `POST /api/logout` para encerrar a sessão. Após 5 tentativas falhas o e-mail fica bloqueado por 15 minutos (`app.login.max-tentativas`, `app.login.bloqueio-minutos`); esse controle fica em memória e vale para uma única instância. Depois de autenticar, um administrador pode cadastrar contas enviando `nome`, `email`, `senha` e `perfil` por formulário para `POST /api/admin/usuarios`; `perfil` aceita `AGENTE`, `SUPERVISOR` ou `ADMINISTRADOR`.

## APIs implementadas

Consultas públicas:

- `GET /api/diretorio/instituicoes`, `/api/diretorio/instituicoes/{id}`, `/api/diretorio/instituicoes/{id}/servicos`
- `GET /api/diretorio/canais-oficiais`
- `GET /api/conteudos/educativos`, `/api/conteudos/educativos/{id}`, `/api/conteudos/testemunhos`
- `POST /api/apoio/cadastro` cria uma conta de usuária; os demais caminhos `/api/apoio/**` exigem login dessa usuária e só acessam o próprio perfil.

Rotas administrativas e operacionais:

- `/api/admin/**`: cadastro e manutenção de usuários, instituições, serviços, conteúdos, testemunhos, regiões e agentes. Acesso de administrador.
- `/api/operacao/**`: vítimas, agressores, histórico, rondas, ocorrências e medidas protetivas. Acesso de agente, supervisor ou administrador.
- `/api/gestao/**`: alertas e relatórios estatísticos. Acesso de supervisor ou administrador. Gere um relatório com `POST /api/gestao/relatorios` (opcionalmente com `inicio` e `fim`) e consulte-o com `GET /api/gestao/relatorios/{id}`.
- `GET /api/admin/auditoria`: consulta os 500 registros mais recentes; sem rota de alteração ou exclusão.

O perfil pode ser alterado entre agente e supervisor. A troca entre administrador e perfil profissional exige uma nova conta, pois esses tipos correspondem a subclasses distintas do modelo.

As rotas de escrita recebem formulário `application/x-www-form-urlencoded`. A proteção CSRF do Spring Security continua ativa. Endpoints `/api/**` sem autenticação respondem `401`; usuários autenticados sem a permissão necessária recebem `403`.

Para integrar um frontend em outra origem, o desenvolvimento permite por padrão `http://localhost:3000` e `http://localhost:5173`. Configure `APP_CORS_ALLOWED_ORIGINS` com as origens exatas separadas por vírgula ao usar outras portas ou publicar o frontend. Requisições autenticadas devem manter os cookies de sessão (`credentials: "include"` no `fetch`) e enviar o token obtido em `GET /api/csrf` no cabeçalho `X-CSRF-TOKEN`. Requisições de escrita devem enviar os campos como `application/x-www-form-urlencoded`.

## Atualizações desta revisão

- Dependência `spring-boot-starter-flyway` adicionada ao `pom.xml` (no Spring Boot 4 apenas `flyway-core` não executa as migrações).
- Migração `V12`: vínculo ocorrência–ronda e medida–agressor, tabelas `supervisores` e `configuracoes_privacidade`, e alertas de medida por fato gerador (`referencia`), permitindo novos alertas após tratamento ou renovação.
- Novas rotas: `GET/PUT /api/admin/usuarios`, `PUT /api/admin/usuarios/{id}/senha`, `POST /api/admin/supervisores`, `PUT /api/admin/regioes/{id}`, `/api/admin/configuracoes-privacidade`, `GET /api/operacao/eu`, `PUT /api/operacao/ocorrencias/{id}`, e `DELETE /api/apoio/conta` (exclusão da conta e dos dados da usuária, LGPD).
- Validação de CPF (dígitos verificadores) e de tamanhos de campos; erros da API retornam JSON `{"mensagem": "..."}`.
- Listagens mascaram o CPF; o depoimento público não expõe dados de autorização.
- Auditoria registra apenas ações da equipe (rotas administrativas, de gestão e operação) e logins, nunca atividade das usuárias.
- O modelo de acesso inclui as entidades `PerfilAcesso` e `Permissao`, e as classes `UsuarioAdministrativo`, `ProfissionalAutorizado` e `Administrador` seguem a hierarquia do diagrama.
- Relatórios estatísticos são persistidos com indicadores agregados e podem ser consultados por `GET /api/gestao/relatorios/{id}`. As migrações V13 e V14 criam perfis/permissões e relatórios.
- O projeto expõe somente a API REST; não inclui páginas HTML, JavaScript ou CSS.
- Testes: `mvn test` (H2 em memória, configuração em `src/test/resources`).

## Proteção e implantação

`SECURITY_ENCRYPTION_KEY` é obrigatório. Gere 32 bytes aleatórios e armazene o resultado Base64 em um gerenciador de segredos; não troque ou descarte essa chave sem um plano de recriptografia, pois os campos protegidos não poderão ser lidos sem ela. CPF é armazenado criptografado e comparado por uma impressão HMAC separada. Os demais campos operacionais sensíveis usam AES-GCM.

Para produção, ative `SPRING_PROFILES_ACTIVE=prod` e configure `SERVER_SSL_KEY_STORE`, `SERVER_SSL_KEY_STORE_PASSWORD`, `SERVER_SSL_KEY_STORE_TYPE` e `SERVER_SSL_KEY_ALIAS`. O MySQL também deve usar TLS; configure `DB_URL` com `sslMode=VERIFY_IDENTITY` e certificado confiável. Armazene backups em volume criptografado e guarde a chave de criptografia separadamente, com acesso controlado. Para backup e recuperação, use `mysqldump --single-transaction` e teste periodicamente a restauração em uma instância isolada.

## Executar

No Windows, para iniciar a API local com o H2 em memória:

```powershell
./mvnw.cmd spring-boot:run
```
