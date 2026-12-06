# Ficha 5 — Selenium e Selenide · LEI-129841

As duas implementações cobrem as US14–US17. São cinco testes, porque a US15 verifica separadamente o torneio diário público e a lista pessoal. As classes Selenium estão no [PR #8](https://github.com/LEI-129841/BlackBattleship/pull/8). As classes Selenide usam os packages `selenide.pages` e `selenide.tests`.

| Aspeto | Selenium WebDriver | Selenide |
|---|---|---|
| Page Objects | `PageFactory.initElements` prepara os campos `WebElement` declarados com `@FindBy`. | `browser.page(...)` usa a fábrica do Selenide para preparar os campos `SelenideElement` com os mesmos tipos de localizadores. |
| Esperas | `WebDriverWait` e `ExpectedConditions` tornam explícitas as esperas pelo elemento, pela navegação e pelo conteúdo. | `shouldBe`, `shouldHave` e as ações aguardam pelas condições do elemento. A espera pelo caminho do URL da US14 continua explícita. |
| Asserções | O teste usa JUnit para verificar os valores devolvidos pelo Page Object. | O Page Object verifica as condições da interface com Selenide. O JUnit verifica os valores de domínio, como o URL de partilha e o filtro do histórico. |
| Relatório | O Surefire fornece o resultado de cada teste JUnit. | O adaptador Allure JUnit e o listener `AllureSelenide` acrescentam os passos da interface ao relatório. |

## Executar e verificar

Usa o mesmo perfil dedicado e autenticado no Chrome para ambas as versões. Fecha a janela desse perfil antes de lançar o WebDriver. O caminho aponta para uma pasta local ignorada pelo Git.

```powershell
$perfilPapergames = Join-Path (Get-Location) 'target\papergames-auth-profile'
.\mvnw.cmd '-Dtest=*SelenideTest' "-Dpapergames.chrome.profile=$perfilPapergames" '-Dpapergames.login.seconds=180' test
.\mvnw.cmd allure:report
```

Consulta os XML em `target/surefire-reports` para ler os totais. O POM partilhado permite que o Maven termine com sucesso mesmo quando o Surefire regista falhas. O Allure lê os resultados brutos em `target/allure-results` e gera o relatório completo em `target/site/allure-maven-plugin`. Para uma nova execução isolada, arquiva localmente os resultados anteriores antes de correr a suite.

As duas execuções finais em Chrome registaram cinco testes aprovados, zero falhas, zero erros e zero ignorados. A US17 confirma a navegação até ao histórico e a aplicação do filtro de Batalha Naval no URL. A conta de teste apresentou o estado de histórico vazio. Esta validação não verifica o conteúdo de linhas de partidas anteriores, como o adversário, o resultado ou a data.

O [relatório Allure de 6 de dezembro de 2026](reports/129841-selenide-20261206-001700/index.html) inclui a interface HTML, os recursos e os cinco casos de teste com os passos Selenide. Para o consultar localmente, serve a pasta do relatório por HTTP, por exemplo com `python -m http.server 8000 --bind 127.0.0.1 --directory reports/129841-selenide-20261206-001700`, e abre `http://127.0.0.1:8000/`.
