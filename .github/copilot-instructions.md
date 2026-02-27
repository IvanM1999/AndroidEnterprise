# AMGE Enterprise - Guia de Desenvolvimento

## Contexto do Projeto

**AMGE** é um aplicativo Android de **Gestão de Estoque** desenvolvido em nível enterprise usando:
- **Arquitetura**: Clean Architecture (Data, Domain, Presentation)
- **Padrão UI**: MVVM com LiveData e ViewModel
- **Banco de Dados**: Room com Coroutines
- **Autenticação**: JWT com AES256 encryption
- **UI Framework**: Material Design 3

## Estrutura de Pacotes

```
com.amge/
├── data/         # Acesso a dados (Local Room, Remote API)
├── domain/       # Lógica de negócio pura
├── presentation/ # UI e ViewModels
├── security/     # Segurança (JWT, Criptografia)
└── network/      # Retrofit, Interceptors
```

## Padrões e Convenções

### 1. Clean Architecture
- **Data Layer**: Repository implementation, DAOs, Entities
- **Domain Layer**: Models, Repository interfaces, UseCases
- **Presentation Layer**: Activities, ViewModels, Adapters

### 2. MVVM Pattern
- **View**: Activity/Fragment observa LiveData
- **ViewModel**: Contém lógica, usa UseCases
- **Model**: Data classes mapeadas para LiveData

### 3. UseCases
- Cada UseCase = 1 ação de negócio
- Implementa operador `invoke` (operator fun invoke())
- Exemplo: `SalvarItemUseCase`, `CalcularTotalEstoqueUseCase`

### 4. Naming Conventions
- Entidades (Room): `ItemEstoqueEntity`
- Modelos (Domain): `ItemEstoque`
- ViewModels: `EstoqueViewModel`
- Activities: `EstoqueActivity`
- Use Cases: `SalvarItemUseCase`
- DAOs: `ItemEstoqueDAO`

## Fluxo de Desenvolvimento

### Adicionar Nova Funcionalidade

1. **Crie o UseCase** em `domain/usecase/`
   ```kotlin
   class MinhaAcaoUseCase(private val repository: EstoqueRepository) {
       suspend operator fun invoke(param: String) { ... }
   }
   ```

2. **Estenda o ViewModel** em `presentation/viewmodel/`
   ```kotlin
   val meuUseCase = MinhaAcaoUseCase(repository)
   ```

3. **Atualize a UI** em `presentation/ui/`
   ```kotlin
   viewModel.data.observe(this) { ... }
   ```

### Modificar Banco de Dados

1. Edite `data/local/entity/`
2. Atualize `data/local/dao/ItemEstoqueDAO.kt`
3. Incremente versão em `AppDatabase`
4. Implemente migration se necessário

## Segurança

### Token JWT
- Armazenado com **AES256** via EncryptedSharedPreferences
- Recuperado automaticamente via `JwtInterceptor` no Retrofit
- Limpo ao fazer logout

### Validação de Dados
- Sempre validar entrada em ViewModel antes de salvar
- Use `ItemEstoque.ehValido()`

## Dependências Principais

```kotlin
// ViewModel & LiveData
implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0")
implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.7.0")

// Room Database
implementation("androidx.room:room-runtime:2.6.1")
kapt("androidx.room:room-compiler:2.6.1")

// Retrofit
implementation("com.squareup.retrofit2:retrofit:2.10.0")

// Coroutines
implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")

// Security
implementation("androidx.security:security-crypto:1.1.0-alpha06")
```

## Build & Deploy

### Compilar
```bash
gradlew build
```

### Debug APK
```bash
gradlew assembleDebug
```

### Release APK
```bash
gradlew assembleRelease
```

## Testes

Estrutura pronta em:
- `src/test/` → Unit tests
- `src/androidTest/` → Instrumented tests

## Próximas Melhorias

- [ ] Implementar Hilt para injeção de dependência
- [ ] Adicionar testes unitários
- [ ] Integrar com API REST real
- [ ] Implementar sincronização offline-first
- [ ] Adicionar paginação na listagem
- [ ] Implementar filtros avançados
- [ ] Dark mode suporte completo

## Referências

- [Clean Architecture by Uncle Bob](https://blog.cleancoder.com/uncle-bob/2012/08/13/the-clean-architecture.html)
- [Android MVVM Pattern](https://developer.android.com/topic/architecture/ui-layer/viewmodel)
- [Room Persistence Library](https://developer.android.com/training/data-storage/room)
- [Retrofit Documentation](https://square.github.io/retrofit/)

## Contato & Support

Para dúvidas ou melhorias, consulte a documentação em `README.md`.
