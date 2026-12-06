# BlackBattleship

> **Vídeo de Demonstração:** [Inserir Link do YouTube aqui]

## Engenharia de Software — Ficha Laboratorial 5
Testes de caixa-preta e aceitação de sistemas de software.

## Membros do grupo

| Número | Nome |
|--------|------|
| 129870 | Vasco Guedes |
| XXXXXX | Nome do Colega |
| XXXXXX | Nome do Colega |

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

## Automação com Selenide
*(Espaço reservado para documentação dos testes migrados para Selenide na Parte 2).*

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
