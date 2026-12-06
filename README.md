# BlackBattleship

> **Vídeo de Demonstração:** [Inserir Link do YouTube aqui]

## Engenharia de Software — Ficha Laboratorial 5
Testes de caixa-preta e aceitação de sistemas de software.

## Membros do grupo

| Número | Nome |
|--------|------|
| 129870 | Vasco Guedes |
| 129849 | Duarte Pereira |
| 129829 | Rodrigo Miguel Marques da Cruz |
| 129841 | Manuel Lopes |

## Scrum Product Backlog

| ID | User Story | Critérios de aceitação |
|----|------------|------------------------|
| US1 | Como **visitante**, quero aceder à página da Batalha Naval sem criar conta, para poder jogar de imediato. | A página `/en/battleship` abre e mostra as opções de jogo. |
| US2 | Como **jogador**, quero definir o meu nickname, para ser identificado pelos adversários. | O nickname escolhido aparece no cabeçalho do jogo. |
| US3 | Como **jogador**, quero jogar contra o robô, para poder jogar a qualquer hora sem adversário humano. | Ao clicar em "Play vs robot" inicia-se um jogo contra "Paper Man". |
| US4 | Como **jogador**, quero criar um link de jogo para um amigo, para jogarmos juntos sem registo. | É gerado um link partilhável `/en/r/...`. |
| US5 | Como **jogador**, quero ser emparelhado com um adversário aleatório online, para jogar contra outras pessoas. | "Play online" coloca o jogador em espera/emparelhamento. |
| US6 | Como **jogador**, quero que os meus 5 navios (5, 4, 3, 3 e 2 quadrículas) sejam colocados automaticamente numa grelha 10x10, para começar a jogar rapidamente. | O tabuleiro "Your boats" mostra 5 navios. |
| US7 | Como **jogador**, quero disparar sobre a grelha do adversário, alternando a vez, e voltar a jogar quando acerto. | Um disparo mostra fogo (acerto) ou água (falha); após acerto mantém-se a vez. |
| US8 | Como **jogador**, quero usar armas especiais (míssil grande, chuva de mísseis, míssil nuclear), para atingir várias quadrículas de uma vez. | As armas aparecem com contador de utilizações e diminuem ao serem usadas. |
| US9 | Como **jogador**, quero apanhar presentes que surgem no tabuleiro, para ganhar armas extra. | Acertar num presente incrementa o contador da arma correspondente. |
| US10 | Como **jogador**, quero ver um temporizador para cada jogador, para saber quanto tempo me resta. | Ambos os jogadores têm relógio visível; o ativo está destacado. |
| US11 | Como **jogador**, quero poder desistir do jogo ("Resign"), para terminar uma partida a qualquer momento. | Ao desistir, o jogo termina e é mostrado o ecrã final. |
| US12 | Como **jogador**, quero, no fim do jogo, ver o meu nível, a experiência e a recompensa em moedas, e escolher "Play again" ou "Leave room". | O ecrã final mostra nível, recompensa e os dois botões. |
| US13 | Como **jogador**, quero conversar com o adversário através do chat, para comunicar durante o jogo. | É possível enviar mensagens visíveis na sala. |
| US14 | Como **organizador**, quero criar um torneio de Batalha Naval privado e partilhar o link, para organizar um campeonato entre amigos. | `create-tournament?game=Battleships` permite criar torneio e obter link. |
| US15 | Como **jogador**, quero ver a lista de torneios disponíveis e os meus torneios, para poder participar. | "See all" e "My tournaments" listam torneios. |
| US16 | Como **jogador**, quero consultar o leaderboard diário e o ranking RANKA, para comparar o meu desempenho. | É mostrada a contagem decrescente até 00:00:00 e o ranking dos últimos 30 dias. |
| US17 | Como **jogador**, quero consultar o meu histórico de partidas de Batalha Naval, para rever os meus resultados. | `match-history?gameType=Battleships` lista partidas anteriores. |
| US18 | Como **jogador**, quero aceder à loja (avatares, emojis, moedas), para personalizar o meu perfil. | A página `/en/shop` mostra as categorias. |
## Testes de aceitação com Selenium
*(Espaço reservado para documentação dos testes desenvolvidos com Selenium WebDriver na Parte 1 e Parte B).*

### Suite de Batalha Naval do aluno 129829

**Parte 1 – Selenium IDE e Selenium WebDriver**

Os cenários `UserStoryTest7`, `UserStoryTest10`, `UserStoryTest12` e `UserStoryTest18` estão gravados em `TestSuite_129829.side`, com a descrição dos passos de execução. Para os executar no Selenium IDE, basta abrir o ficheiro e iniciar a execução da suite.

A versão Selenium WebDriver segue a arquitetura *Page Object Model* (POM). As *Page Object Classes* (`ShopPage`, etc.) encontram-se no pacote `iscteiul.ista.blackbattleship.testsuite_129829.pages` e as *Page Test Classes* (`UserStoryTest7`, `UserStoryTest10`, `UserStoryTest12` e `UserStoryTest18`) no pacote `iscteiul.ista.blackbattleship.testsuite_129829.tests`.

| User story | Cenário verificado |
|------------|--------------------|
| US7 | Permite disparar sobre a grelha do adversário, alternando a vez de jogo e mantendo a jogada após acerto. |
| US10 | Exibe e valida o temporizador de cada jogador durante a partida, destacando o jogador ativo. |
| US12 | Apresenta o ecrã final do jogo com o nível, a experiência e a recompensa em moedas, disponibilizando os botões "Play again" e "Leave room". |
| US18 | Permite aceder à loja (`/en/shop`) e valida o carregamento das diferentes categorias de itens (avatares, emojis, moedas). |

**Parte 2 – Selenide e Allure Report**

A suite Selenide está implementada no pacote `testsuite_129829`. Os testes utilizam a classe base `PapergamesSelenide`, garantindo a gestão automática do ciclo de vida do *WebDriver* e o fecho de avisos de consentimento/cookies.

Para executar a suite completa de testes no terminal na raiz do projeto:

```bash
./mvnw '-Dtest=testsuite_129829/**/*Test' test

### Suite de Batalha Naval do aluno 129841

Os cenários `UserStoryTest14` a `UserStoryTest17` estão em `TestSuite_129841.side`. Para os executar no Selenium IDE, abre o ficheiro, inicia sessão no Papergames no mesmo navegador e fecha o aviso de consentimento, se aparecer. A US14 cria um torneio privado de teste. A US15 no Selenium IDE pressupõe que a conta tem um torneio pessoal, por exemplo o que foi criado pela US14.

O ficheiro SIDE usa como base a gravação manual feita no Selenium IDE para Firefox. O projeto e os quatro testes conservam os identificadores da gravação. Os passos foram ajustados para usar localizadores estáveis e manter as verificações de aceitação da versão anterior. Na US14, `assert` compara a variável `openedUrl` com o endereço de partilha guardado em `shareUrl`. A suite executa os cenários em série, com uma sessão WebDriver por cenário e o mesmo perfil Chrome autenticado. [Documentação do comando assert](https://www.selenium.dev/selenium-ide/docs/en/api/commands#assert)

A execução do ficheiro final no Chrome com `selenium-side-runner` 4.0.13 registou quatro cenários aprovados, zero falhas e zero ignorados.

Para a suite WebDriver, abre o PowerShell na raiz do projeto e usa um perfil de Chrome dedicado a estes testes.

```powershell
$perfilPapergames = Join-Path (Get-Location) 'target\papergames-chrome-profile'
.\mvnw.cmd '-Dtest=UserStory14Test,UserStory15Test,UserStory16Test,UserStory17Test' "-Dpapergames.chrome.profile=$perfilPapergames" '-Dpapergames.login.seconds=180' test
```

Inicia sessão na janela do Chrome que os testes abrem. Usa o nickname `LEI-129841` na conta de teste. A US17 confirma a navegação até ao histórico e o filtro de Batalha Naval no URL. A conta utilizada apresentou o estado de histórico vazio. Esta validação não verifica o conteúdo de linhas de partidas anteriores, como o adversário, o resultado ou a data. Consulta os totais em `target/surefire-reports`, já que o POM permite que o Maven termine com sucesso mesmo quando um teste falha.

### Suite de Batalha Naval do aluno 129849

**Parte 1 – Selenium IDE e Selenium WebDriver**

Os cenários `UserStoryTest1`, `UserStoryTest3`, `UserStoryTest4` e `UserStoryTest11` estão gravados em `TestSuite_129849.side`, com uma descrição em cada passo. Para os executar no Selenium IDE, abre o ficheiro e corre a suite. Os testes usam localizadores estáveis (texto dos botões, `alt` das imagens) e esperas explícitas (`wait for element visible`) antes das verificações.

A versão Selenium WebDriver segue o padrão *Page Object Model*. As *Page Object Classes* (`UserStory1`, `UserStory3`, `UserStory4` e `UserStory11`) estão em `src/main/java/iscteiul/ista/blackbattleship`, e as *Page Test Classes* (`UserStory1Test`, `UserStory3Test`, `UserStory4Test` e `UserStory11Test`) estão em `src/test/java/iscteiul/ista/blackbattleship`.

| User story | Cenário verificado |
|------------|--------------------|
| US1 | A página da Batalha Naval abre a partir da página inicial e mostra o título e os botões "Play with a friend", "Play vs robot" e "Play online". |
| US3 | "Play vs robot" abre uma sala de jogo (`/r/...`) contra o "Paper Man", com o tabuleiro "Your boats". |
| US4 | "Play with a friend" gera um link de convite e mostra "Share this link with a friend". |
| US11 | Depois do primeiro disparo, "Resign" pede confirmação e, ao confirmar, o jogo termina e volta à página da Batalha Naval. |

**Parte 2 – Selenide e Allure Report**

A suite Selenide está no pacote `testsuite_129849`. As páginas-objeto estão em `testsuite_129849.pages`: a classe base `PapergamesPage` e as classes `UserStory1`, `UserStory3`, `UserStory4` e `UserStory11`, com *Page Factory* (`@FindBy`). As classes de teste estão em `testsuite_129849.tests`.

Os testes correm num Chrome sem sessão iniciada (convidado). A classe base fecha a janela de consentimento de cookies, se aparecer, e preenche o nickname pedido a convidados ("Who are you?"). Por isso, não é preciso iniciar sessão nem preparar um perfil de Chrome.

Para executar a suite, abre o terminal na raiz do projeto:

```bash
./mvnw '-Dtest=testsuite_129849/**/*Test' test
```

Para gerar o relatório Allure a partir dos resultados em `target/allure-results`:

```bash
.allure/allure-2.30.0/bin/allure generate target/allure-results -o target/allure-report --clean
```

O relatório da execução entregue (4 testes, 100% aprovados) está em `reports/129849-selenide-20261206-1426`.

### Suite de Batalha Naval do aluno 129870

Os cenários `UserStory2Test`, `UserStory6Test`, `UserStory8Test` e `UserStory9Test` estão implementados no pacote `testsuite_129870` (com os respetivos *Page Objects* em `testsuite_129870.pages` e as classes de teste em `testsuite_129870.tests`). Para os executar no Selenium IDE (Parte 1), abre o ficheiro `.side` correspondente, inicia sessão no Papergames no mesmo navegador e fecha o aviso de consentimento, se aparecer.

Os testes foram estruturados seguindo o padrão *Page Object Model* com Selenide e JUnit 5, utilizando localizadores estáveis e esperas explícitas para validar os fluxos de aceitação definidos nas respetivas histórias de utilizador. A suíte executa os cenários em série, recorrendo a um perfil de Chrome autenticado para manter a sessão ativa entre execuções.

Para executar a suíte Selenide/WebDriver (Parte 2), abre o PowerShell na raiz do projeto e utiliza um perfil de Chrome dedicado a estes testes:

```powershell
$perfilPapergames = Join-Path (Get-Location) 'target\papergames-chrome-profile'
.\mvnw.cmd '-Dtest=UserStory2Test,UserStory6Test,UserStory8Test,UserStory9Test' "-Dpapergames.chrome.profile=$perfilPapergames" test
Inicia sessão na janela do Chrome que os testes abrem utilizando o nickname LEI-129870 na conta de teste. Para gerar e consultar os relatórios detalhados da execução com o Allure Report, executa:

Os testes da pasta `testsuite_129870` requerem uma sessão iniciada num perfil Chrome dedicado (as versões recentes do Chrome não permitem ao Selenium controlar diretamente o perfil normal). Abra esse perfil uma vez, aceite os cookies e inicie sessão no Papergames:

```powershell
$profile = "$env:USERPROFILE\ChromeProfiles\papergames-129870"
& "$env:ProgramFiles\Google\Chrome\Application\chrome.exe" "--user-data-dir=$profile" "https://papergames.io/pt-br/"
# Aceite os cookies e inicie sessão no site; feche essa janela antes de correr os testes.
./mvnw.cmd "-Dpapergames.chrome.profile=$profile" "-Dtest=UserStoryTest2,UserStoryTest6,UserStoryTest8,UserStoryTest9" test
```

No IntelliJ, depois de configurar o perfil uma vez, pode clicar com o botão direito na pasta `testsuite_129870` e escolher **Run 'All Tests'**. Os testes detetam automaticamente o perfil em `~/ChromeProfiles/papergames-129870`; se o guardar noutro local, configure `-Dpapergames.chrome.profile=<caminho>` na configuração de execução. Feche a janela Chrome desse perfil antes de correr os testes. Uma legenda no topo da janela indica o teste e a ação em curso; entre ações importantes há uma pausa de 2 segundos para ser possível acompanhar. Para alterar esse intervalo, configure `-Dpapergames.step.delay.ms=<milissegundos>` na execução. Se surgir novamente o diálogo de cookies ou de início de sessão, o teste aguarda até 120 segundos por uma ação manual. Sem um perfil configurado, estes testes são ignorados.

O relatório Allure atualizado dos quatro testes Selenide encontra-se em `reports/129870-selenide`. O US9 atual verifica a seleção de uma arma especial; não confirma a recolha de presentes, pois esse comportamento ainda não está coberto pelo teste.

## Relatórios Allure
*(Espaço reservado para evidências e links dos relatórios gerados com o Allure Framework).*
