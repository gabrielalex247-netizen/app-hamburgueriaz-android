# app-hamburgueriaz-android
Aplicativo Android nativo desenvolvido em Java e XML para gestão de pedidos de hamburgueria com cálculo dinâmico e integração via Intent.
# HamburgueriaZ - Aplicacao Android

Projeto pratico desenvolvido na disciplina de Desenvolvimento Mobile (Analise e Desenvolvimento de Sistemas), com foco na criacao de interface, estilizacao, logica de pedidos e integracao com aplicacoes externas no Android Studio.

---

## Funcionalidades e Estrutura do Projeto

O projeto HamburgueriaZ contempla:

* Interface e layout: tela de pedidos em activity_main.xml com campo para nome do cliente, selecao de adicionais, botoes de quantidade (sem permitir valores negativos), exibicao do resumo/valor total e botao de envio.
* Estilo e identidade visual: definicao de estilos em themes.xml, cores em colors.xml, textos em strings.xml e banner grafico em app/src/main/res/drawable/banner_portifolho.png.
* Logica e interacao: implementacao das regras de negocio e eventos em app/src/main/java/com/example/hamburgueriaz/MainActivity.java, incluindo calculo do valor e chamada de Intent para envio de pedido por e-mail.
* Configuracao e build: estrutura Gradle (build.gradle, settings.gradle e Gradle Wrapper) e manifesto da aplicacao (AndroidManifest.xml).

---

## Telas da Aplicacao

### Tela principal e logica de calculo no Android Studio
![Tela principal do HamburgueriaZ e codigo MainActivity](<Captura de tela 2026-12-09 072934.png>)

### Envio do resumo do pedido via Intent de e-mail
![Tela de envio de e-mail gerada pelo Intent](<Captura de tela 2026-12-09 073842.png>)

---

## Como Abrir e Executar no Android Studio

1. Abra o Android Studio e clique em Open.
2. Selecione a pasta raiz do projeto HamburgueriaZ e aguarde a sincronizacao do Gradle.
3. Execute a aplicacao em um emulador Android ou dispositivo fisico configurado para depuracao.

---

## Tecnologias Utilizadas

* Android Studio
* Java
* XML (Layouts, temas e recursos Android)
* Gradle
