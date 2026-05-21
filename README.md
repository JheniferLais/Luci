# Luci — Arquitetura MVP

## Estrutura de pacotes gerada

```
br.com.jlais.luci/
├── MainActivity.kt                    ← Host dos Fragments + BottomNavigation
│
├── model/
│   └── Word.kt                        ← (sem alterações)
│
├── repository/
│   ├── WordRepository.kt              ← Fonte de dados das palavras (object)
│   ├── FavoritesRepository.kt         ← Favoritos em memória (object)
│   └── AppInfoRepository.kt           ← Versão/build do app (class com Context)
│
└── ui/
    ├── home/
    │   ├── HomeContract.kt            ← Interface View + Presenter
    │   ├── HomePresenter.kt           ← Lógica de negócio
    │   └── HomeFragment.kt            ← View (implementa HomeContract.View)
    │
    ├── words/
    │   ├── WordsContract.kt
    │   ├── WordsPresenter.kt
    │   ├── WordsFragment.kt
    │   └── WordsAdapter.kt            ← RecyclerView com DiffUtil
    │
    └── settings/
        ├── SettingsContract.kt
        ├── SettingsPresenter.kt
        └── SettingsFragment.kt

res/
├── layout/
│   ├── activity_main.xml              ← FrameLayout + BottomNavigationView
│   ├── fragment_home.xml              ← Tela principal (migrada do activity_main original)
│   ├── fragment_words.xml             ← Lista + busca
│   ├── fragment_settings.xml          ← Versão, build, sobre, links
│   └── item_word.xml                  ← Item do RecyclerView
│
├── menu/
│   └── bottom_nav_menu.xml            ← 3 itens: Home, Palavras, Configurações
│
├── color/
│   └── nav_item_color.xml             ← Selector para ícones da nav bar
│
└── values/
    └── strings.xml                    ← Todas as strings do app
```

## Passos de integração

### 1. Ícones (drawables vetoriais necessários)
Crie no Android Studio via **File → New → Vector Asset**:
- `ic_home` — ícone de casa (Material: `home`)
- `ic_words` — ícone de livro (Material: `menu_book`)
- `ic_settings` — ícone de engrenagem (Material: `settings`)
- `ic_search` — ícone de lupa (Material: `search`)
- `ic_favorite_outline` — coração vazio (Material: `favorite_border`)
- `ic_favorite_filled` — coração cheio (Material: `favorite`)

### 2. Cor de link
Adicione em `res/values/colors.xml`:
```xml
<color name="link_color">#5C7AEA</color>
```
Ou use qualquer cor de destaque que combine com seu tema.

### 3. WordRepository
O arquivo `WordRepository.kt` gerado tem a lista resumida com comentário.
**Mantenha sua lista completa original** — copie o conteúdo de `words` do seu arquivo original.

### 4. Dependências no build.gradle (app)
Verifique que você tem:
```kotlin
implementation("com.google.android.material:material:1.12.0")
implementation("androidx.cardview:cardview:1.0.0")
implementation("androidx.recyclerview:recyclerview:1.3.2")
```

### 5. FavoritesRepository — persistência futura
Atualmente os favoritos são mantidos em memória (se perdem ao fechar o app).
Para persistir com SharedPreferences, basta mudar apenas o `FavoritesRepository.kt`:
```kotlin
class FavoritesRepository(private val prefs: SharedPreferences) {
    fun isFavorite(word: Word) = prefs.getBoolean(word.title, false)
    fun toggleFavorite(word: Word) {
        prefs.edit().putBoolean(word.title, !isFavorite(word)).apply()
    }
}
```
Nenhum Presenter ou Fragment precisa mudar — esse é o poder do MVP.

## Padrão MVP aplicado

```
Fragment (View)  ──────────►  Presenter  ──────────►  Repository
      │                           │                        │
  mostra dados               lógica pura              dados brutos
  eventos de UI          sem referência              sem Android
  sem lógica             a Android SDK               framework
```

- **View** (Fragment): só exibe dados e repassa eventos ao Presenter
- **Presenter**: toda lógica de negócio; recebe interface View, nunca o Fragment diretamente
- **Repository**: fonte de dados isolada; Presenter nunca acessa Android SDK diretamente
- **Contract**: interface que define o contrato entre View e Presenter (facilita testes)
