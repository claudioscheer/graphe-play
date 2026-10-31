# Design system do Graphe Play

Última atualização: 30 de outubro de 2026.
Status: conferido com `Theme.kt`, `QuizScreen.kt` e os vetores do troféu.

Escopo: `br.com.graphe.play`, o app Android de estudo bíblico com flashcards,
quiz e memorização de versículos.

Este documento é a fonte de verdade visual do app. A tela de resultado perfeito
foi escolhida a partir do estudo `docs/quiz-perfect-score-options.html`, opção
01 ("O troféu"), e implementada em Compose.

## 1. Direção

**Uma mesa de estudo à noite.** O app é escuro, calmo e editorial,
gratuito e sem anúncios. A tinta
`#10182C` é o fundo; o creme é a voz; Fraunces dá peso aos números e às
perguntas; Outfit mantém a interface simples. O único gesto de festa é o troféu
do resultado perfeito.

Princípios:

1. **O texto é a interface.** Perguntas, respostas e versículos usam Fraunces;
   a interface usa Outfit.
2. **Contraste alto, pouca cor.** Creme e mist sobre a tinta. Pêssego e menta
   aparecem só para estados de resposta.
3. **Uma coisa por tela.** Cada tela tem uma decisão principal: virar a carta,
   escolher a resposta, concluir o quiz, memorizar o versículo.
4. **Superfícies discretas.** Cartões usam `Navy` e `Sheet`; sombras curtas
   separam a carta do fundo, sem gradientes em texto ou bordas chamativas.
5. **Movimento com motivo.** O troféu flutua e ginga; o resto do app só anima
   para dar feedback de acerto, erro ou transição de carta.
6. **Celebrar sem quebrar o tom.** O resultado perfeito é o único momento de
   comemoração. Não usar confete, emoji ou fogos.

## 2. Cores

| Token | Hex | Uso |
| --- | --- | --- |
| `Ink` | `#10182C` | Fundo do app, texto principal. |
| `Navy` | `#1B2744` | Cartões, botões e superfícies de apoio. |
| `Sheet` | `#1A2340` | Bottom sheets e superfícies elevadas. |
| `Cream` | `#F4EFE4` | Texto principal, CTA, traços do troféu. |
| `Mist` | `#D5DCEA` | Texto secundário, referências, legendas. |
| `Peach` | `#F3C3B0` | Resposta errada, estrela do troféu, detalhes quentes. |
| `Mint` | `#B7EBD8` | Resposta certa, confirmações. |

Contraste:

- Creme `#F4EFE4` sobre tinta `#10182C`: **15.40:1**.
- Mist `#D5DCEA` sobre tinta: **12.83:1**.
- Pêssego `#F3C3B0` sobre tinta: **11.14:1**.
- Menta `#B7EBD8` sobre tinta: **13.36:1**.
- Tinta sobre creme: **15.40:1**.
- Tinta sobre pêssego: **11.14:1**.
- Tinta sobre menta: **13.36:1**.

Regras:

- Não usar preto puro nem branco puro.
- Não usar gradiente em texto, botão ou cartão. Os brilhos radiais atrás das
  cartas de estudo e de memorização são atmosfera, não cor de interface.
- Pêssego e menta são estados, não decoração. Fora de resposta certa/errada,
  eles aparecem apenas no troféu e em detalhes pequenos.
- O troféu usa creme para o desenho e pêssego para a estrela.

## 3. Tipografia

### Famílias

- **Fraunces** (serifa). Arquivos `fraunces_medium.ttf` (500) e
  `fraunces_semibold.ttf` (600). Usada em números grandes, títulos, perguntas,
  cartas, resultado e CTA.
- **Outfit** (sans). Arquivos `outfit_medium.ttf` (500) e
  `outfit_semibold.ttf` (600). Usada em corpo, labels, referências, botões e
  navegação.

### Escala do tema

Definida em `ui/theme/Theme.kt`:

| Estilo | Família | Tamanho | Entrelinha | Peso |
| --- | --- | --- | --- | --- |
| `headlineLarge` | Fraunces | 34sp | 42sp | 600 |
| `headlineMedium` | Fraunces | 28sp | 36sp | 500 |
| `titleLarge` | Outfit | 20sp | 26sp | 500 |
| `titleMedium` | Outfit | 16sp | 22sp | 600 |
| `labelLarge` | Outfit | 14sp | 18sp | 500 |
| `bodyLarge` | Outfit | 16sp | 22sp | 500 |

### Escala de tela

- **Resultado perfeito:** número 208sp, entrelinha 208sp, Fraunces 600,
  tracking `-0.04em`, `LineHeightStyle` centralizado com `Trim.Both`.
  Denominador "de N" 27sp/32sp, Outfit 500, Mist.
- **Título do resultado:** 38sp/44sp, Fraunces 600.
- **Subtítulo:** `bodyLarge` (16sp/22sp), Mist.
- **Linha de placar:** `labelLarge` (14sp/18sp), Mist a 76%.
- **Quiz:** pergunta 30sp/38sp, Fraunces 600; referência `titleMedium`; opções
  `bodyLarge`.
- **Cartas:** pergunta/resposta em Fraunces 600; referência e instruções em
  Outfit.
- **CTA:** 22sp, Fraunces 600.
- **Números de histórico:** Fraunces 600.

Regras:

- Não usar Fraunces em parágrafos longos. Ela é display e leitura curta.
- Não usar Outfit em títulos de cartão ou resultado.
- O número do placar é a única coisa acima de 100sp.
- Tracking negativo só em display; nunca no corpo.
- Não usar caixa alta em frases; labels de seção podem usar Outfit 600 com
  tracking leve.

## 4. Espaço e forma

- Margem lateral das telas: `24dp`.
- Resultado perfeito: `8dp` no topo, `8dp` entre número e "Tudo certo.",
  `8dp` entre título e subtítulo, troféu no espaço restante, linha de placar
  `16dp` acima e `18dp` abaixo.
- Cartões e botões: raio `16dp` a `18dp`; cartas de flashcard `28dp`.
- CTA: texto Fraunces 22sp/600, fundo creme, texto `Navy`, padding vertical de
  `18dp`, margem horizontal de `16dp`, raio `18dp`; altura resultante de cerca de
  `64dp`; respeita `navigationBarsPadding`.
- Bottom sheet: raio alto do Material 3, `Sheet` como fundo.
- Barra superior: `22dp` no topo, `18dp` embaixo, ícone de voltar de 24dp.
- Não usar cards aninhados. Uma superfície por bloco.
- As cartas usam elevação curta (`8dp` a `18dp`) para se separar do fundo. Não
  usar sombras difusas grandes; o resto do relevo vem de `Ink`/`Navy`/`Sheet`.

## 5. Componentes

### Cabeçalho de tela

- Seta de voltar à esquerda, título centralizado em Outfit 20sp/500.
- `statusBarsPadding()`.
- Título do quiz: "Quiz"; da memorização: contexto selecionado com seta para
  abrir o seletor.

### Botão de ação inferior

- Texto centralizado, Fraunces 22sp/600, fundo creme, texto `Navy`.
- Raio `18dp`, largura total menos `24dp` de margem, `navigationBarsPadding`.
- Desabilitado: creme a 35%, texto Navy a 45%.
- Rótulos: "Concluir", "Continuar", "Começar".

### Opções do quiz

- Fundo `Navy`, texto creme, borda de 1dp creme a 25%, raio `16dp`,
  padding `16dp`.
- Revelado e correto: fundo `Mint`, texto `Navy`.
- Revelado e escolhido errado: fundo `Peach`, texto `Navy`.
- Depois de revelar, as opções não respondem mais.

### Cartões de estudo

- Fundo `Navy` com raio `28dp`.
- Pergunta/resposta em Fraunces 600; referência em Outfit.
- Botões circulares de erro/acerto: pêssego e menta.
- A carta pode inclinar/arrastar; o gesto é parte da interação.

### Histórico do quiz

- Linha com data/contexto e placar; swipe revela "Excluir".
- Raio `16dp`, fundo `Navy`; exclusão em `Peach`.
- O placar é a informação principal, alinhado à direita.

### Troféu do resultado perfeito

- Desenhado em vetor: `res/drawable/ic_trophy.xml`, viewport 160×184,
  exibido a 156×180dp.
- Traço creme de 1.8; aro interno a 55% de creme; brilho a 60%; estrela
  pêssego; sombra de chão em creme a 9%.
- Cluster de 220×230dp com quatro faíscas de quatro pontas
  (`ic_spark.xml`), em pêssego, menta e creme.
- O cluster encolhe proporcionalmente quando a tela é baixa
  (`min(maxWidth/220, maxHeight/230, 1)`).
- O troféu é decorativo: `contentDescription = null`. O texto "Tudo certo."
  carrega o significado.

## 6. Resultado perfeito

Estrutura, de cima para baixo:

1. Barra "Quiz" com voltar.
2. Número do acerto em 208sp e "de N" em 27sp, alinhados pela base.
3. "Tudo certo." em Fraunces 38sp.
4. "Você acertou todas." em Outfit 16sp, Mist.
5. Troféu centralizado no espaço restante.
6. Linha de 1dp creme a 16%.
7. "N acertos" e "0 para rever" em 14sp, Mist a 76%.
8. "Concluir" no botão creme.

Regras:

- O placar aparece em qualquer quiz perfeito, não só 5/5. Os textos são
  dinâmicos: "20 de 20", "20 acertos", "0 para rever".
- O troféu só existe quando todas as respostas estão certas.
- Resultados imperfeitos continuam na tela de revisão, com a lista de erros.
- Não duplicar o troféu em outras telas.

## 7. Movimento

- **Entrada do resultado:** fade + subida de 20dp em 700ms, `FastOutSlowIn`.
  Com movimento reduzido, o conteúdo já entra visível.
- **Troféu:** flutua 6s em loop (0 → -7dp em 42% → -2dp em 62% → 0).
- **Ginga:** a cada 9s, o troféu inclina -3°, +3°, -1.2°, +0.4° e volta a 0.
  O repouso ocupa 82% do ciclo.
- **Faíscas:** brilho em 4.6s, com fases 0.05, 0.38, 0.63 e 0.82. Escala
  0.65→1.1 e opacidade 0.18→1.
- **Movimento reduzido:** `reduceMotion()` lê
  `Settings.Global.ANIMATOR_DURATION_SCALE`; com 0, o troféu fica parado e a
  entrada não anima.
- Não adicionar confete, partículas contínuas ou animação de fundo.

## 8. Voz

- Português do Brasil, tratamento por "você".
- Frases curtas, sem exclamação, sem hype.
- Resultado perfeito: "Tudo certo.", "Você acertou todas.", "N acertos",
  "0 para rever", "Concluir".
- Resultado imperfeito: "Respostas para rever.", "Você: ...", "Certa: ...".
- Referências bíblicas no formato curto: "Jo 1:14", "1Co 11:24".
- Não usar "Parabéns!" nem "Você é demais!". A comemoração é visual, não
  verbal.
- O troféu não tem texto próprio; a estrela não é um emoji.
- A promessa comercial principal é "grátis e sem anúncios"; "sem conta" é
  secundária.

## 9. Acessibilidade

- Contraste alto em todos os pares; ver tabela.
- O troféu e as faíscas são decorativos; o texto do resultado é acessível.
- O botão "Concluir" tem área de toque de no mínimo 48dp.
- A linha de placar usa texto, não apenas cor.
- O quiz revela certo/errado com cor e com o texto da resposta certa.
- O movimento do troféu respeita a escala de animação do sistema.
- O histórico usa swipe para excluir. Ainda falta um equivalente acessível por
  teclado ou por botão; é uma pendência conhecida, não uma decisão de design.
- Não depender de ícones sem rótulo para ações destrutivas.

## 10. Implementação

- Tema: `app/src/main/java/app/graphe/cartoes/ui/theme/Theme.kt`.
- Resultado e troféu: `app/src/main/java/app/graphe/cartoes/ui/QuizScreen.kt`.
- Vetores: `app/src/main/res/drawable/ic_trophy.xml`,
  `app/src/main/res/drawable/ic_spark.xml`.
- Fontes: `app/src/main/res/font/fraunces_medium.ttf`,
  `fraunces_semibold.ttf`, `outfit_medium.ttf`, `outfit_semibold.ttf`.
- O helper `reduceMotion()` fica em `StudyScreen.kt` e é usado pelo resultado
  perfeito.
- Novas superfícies devem reutilizar `Ink`, `Navy`, `Cream`, `Mist`, `Peach` e
  `Mint`; não criar cores novas sem atualizar este documento.

## 11. Decisões

- **Opção 01, o troféu:** o número já era a informação principal. O troféu
  preenche o vazio sem transformar a tela em um mascote.
- **Troféu em linha, não ilustração:** mantém o vocabulário editorial do app e
  evita um asset raster que envelhece.
- **208sp:** o placar precisa dominar a tela; 48sp era o peso de um título de
  seção.
- **Movimento lento:** flutuação de 6s e ginga de 9s. A tela é de leitura, não
  de jogo.
- **Uma estrela pêssego:** o único ponto quente do desenho; o resto é creme.
- **Sem confete:** a comemoração é o troféu e o silêncio ao redor.
- **Texto dinâmico:** o mesmo resultado serve para 5, 10 ou 20 perguntas.
- **Movimento reduzido:** a comemoração não pode impedir quem prefere menos
  animação.

## 12. Superfícies irmãs

O site `graphe.com.br` tem seu próprio `DESIGN.md`. As duas superfícies
compartilham Fraunces, Outfit, tinta e creme. O site usa papel e latão; o app
usa tinta, pêssego e menta. O troféu é exclusivo do app.

| Papel | Site | App |
| --- | --- | --- |
| Display | Fraunces 600, `4.5rem`–`12rem`, tracking `-0.04em` | Fraunces 600, `208sp` no placar perfeito |
| Título de página | Fraunces 600, `3.25rem`–`5.5rem` | Fraunces 600, `34sp` (`headlineLarge`) |
| Corpo | Outfit 500, `18px`/`1.65` | Outfit 500, `16sp`/`22sp` |
| Labels | Outfit 600, `11px`, tracking `0.16em`, caixa alta | Outfit 500, `14sp`/`18sp` |
| Fundo | Papel `#EFE8DA` | Tinta `#10182C` |
| Acento | Latão `#85551F` | Pêssego `#F3C3B0` e menta `#B7EBD8` |
| Superfície | Papel com molduras de `1px` | `Navy`/`Sheet` com raios `16dp`–`28dp` |
| Movimento | Feedback de `160ms`–`200ms` | Troféu em loops de `6s`, `9s` e `4.6s` |

A diferença de escala é intencional: a web lê à distância e precisa de títulos
maiores; o app cabe na mão e usa `16sp` para a UI. As famílias, o peso de leitura
e a hierarquia são os mesmos.
