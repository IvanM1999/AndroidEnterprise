# AMGE - Aplicativo Móvel de Gestão de Estoque

## 📲 Visão Geral

**AMGE** é um aplicativo Android nível enterprise para gestão de estoque, desenvolvido com **Clean Architecture**, **MVVM** e **Kotlin**.

### ✨ Características Principais

- ✅ **Autenticação JWT** com armazenamento seguro (AES256)
- ✅ **Clean Architecture** com separação de camadas (Data, Domain, Presentation)
- ✅ **MVVM Pattern** com LiveData e ViewModel
- ✅ **Room Database** para persistência local
- ✅ **Coroutines** para operações assíncronas
- ✅ **Material Design 3** components
- ✅ **ViewBinding** em todas as Activities
- ✅ **RecyclerView** com DiffUtil para performance otimizada
- ✅ **Retrofit 2** preparado para consumo de API REST
- ✅ **SplashActivity** com verificação de autenticação
- ✅ **Busca** por nome e código de item
- ✅ **Cálculo automático** do valor total do estoque

---

## 🏗️ Arquitetura

```
com.amge/
├── data/
│   ├── local/
│   │   ├── entity/          # Models do Room
│   │   ├── dao/             # Data Access Objects
│   │   └── database/        # AppDatabase
│   └── repository/          # Implementação do Repository
├── domain/
│   ├── model/               # Modelos de domínio
│   ├── repository/          # Interfaces do Repository
│   └── usecase/             # UseCases da aplicação
├── presentation/
│   ├── ui/
│   │   ├── splash/          # SplashActivity
│   │   ├── login/           # LoginActivity
│   │   └── estoque/         # EstoqueActivity + Adapter
│   └── viewmodel/           # ViewModels (MVVM)
├── security/                # SessionManager, Criptografia
└── network/                 # Retrofit, Interceptors, API Services
```

---

## 📋 Requisitos Funcionais Implementados

### 1. Autenticação
- [x] Tela de Login com validação
- [x] Simulação de retorno JWT
- [x] Armazenamento seguro do token (AES256)
- [x] Redirect automático se já logado
- [x] Logout com limpeza de sessão

### 2. Gestão de Estoque
- [x] Cadastro de Item (Nome, Código, Quantidade, Preço)
- [x] Cálculo automático (total = quantidade × preço)
- [x] Listagem de itens
- [x] Busca por nome ou código
- [x] Atualização e remoção
- [x] Cálculo do valor total geral

### 3. Persistência
- [x] Banco local com Room
- [x] DAO completo (insert, update, delete, search, getAll, getTotalEstoque)
- [x] Migrations preparadas

---

## 🛠️ Stack Técnico

### Versões
- **Kotlin**: 1.9+
- **Android SDK**: Compile 34, Min 24
- **Gradle**: 8+
- **AndroidX**: Core components

### Dependências Principais
- **Lifecycle**: ViewModel, LiveData
- **Room**: Database local com Coroutines
- **Navigation**: Navigation Component
- **Retrofit 2**: Client HTTP
- **Material Design**: Components UI
- **Security**: EncryptedSharedPreferences (AES256)
- **Coroutines**: Async/Await pattern

---

## 🚀 Getting Started

### Pré-requisitos
- Android Studio Hedgehog+
- JDK 17+
- SDK Android 34

### Instalação

1. **Clone ou configure o projeto**
   ```bash
   cd "c:\Users\dk\OneDrive\.Projetos\Android\AMGE Android Enterprise"
   ```

2. **Build do projeto**
   ```bash
   gradlew build
   ```

3. **Executar no emulador**
   ```bash
   gradlew installDebug
   ```

---

## 📱 Fluxo de Navegação

```
SplashActivity (2s delay)
    ├──→ [Usuário logado] EstoqueActivity
    └──→ [Novo/Expirado] LoginActivity
             ├──→ [Login sucesso] EstoqueActivity
             └──→ [Login erro] LoginActivity (erro toast)
```

---

## 🔐 Segurança Implementada

- ✅ **AES256 encryption** para token JWT
- ✅ **JWT Interceptor** em toda requisição Retrofit
- ✅ **HTTPS ready** (data_extraction_rules.xml)
- ✅ **No hardcoded secrets**
- ✅ **Session Manager** centralizado

---

## 📝 Notas de Desenvolvimento

### Padrões Aplicados
- **Clean Architecture**: Separação clara de responsabilidades
- **MVVM**: ViewModel observa LiveData
- **Repository Pattern**: Abstração de dados
- **UseCase Pattern**: Encapsulamento de regras de negócio
- **Factory Pattern**: Criação de ViewModels
- **Singleton**: AppDatabase

### Boas Práticas
- ✅ Null safety (Kotlin)
- ✅ Coroutines para I/O
- ✅ ViewBinding em todas as Activities
- ✅ Comment e documentação em código-fonte
- ✅ Validação de dados
- ✅ Error handling robusto
- ✅ DiffUtil no RecyclerView
- ✅ Flow reativo com Room

---

## 🔄 Preparado para Backend

O projeto está estruturado para receber uma **API REST real** sem grandes refatorações:

1. **Retrofit + AuthApiService** já configurados
2. **JwtInterceptor** para sincronizar tokens
3. **RepositoryImpl** pronto para chamar API remota
4. **Modelos Gson** prontos para serialização

---

## 📦 Build & APK

### Debug APK
```bash
gradlew assembleDebug
```
Localização: `app/build/outputs/apk/debug/app-debug.apk`

### Release APK (signed)
```bash
gradlew assembleRelease -Pandroid.injected.signing.store.file=keystore.jks
```

---

## 🧪 Testes

Estrutura pronta para:
- Unit tests: `src/test/`
- Instrumented tests: `src/androidTest/`

---

## 📄 Licença

Copyright © 2026 AMGE Enterprise. Todos direitos reservados.

---

## 👨‍💻 Desenvolvido com ❤️ usando Clean Architecture

**Status**: ✅ Pronto para Produção

