# NewsCompose - Learning Android Clean Architecture

A modern Android News Application built with **Jetpack Compose**, **Hilt**, **Retrofit**, and **Room**, following **Clean Architecture** and **MVVM** principles.

---

## 🏗 Project Architecture

The app is divided into three main layers to ensure a strict **Separation of Concerns**:

### 1. Presentation Layer (UI & State)
- **Composables**: Declarative UI components.
- **ViewModels**: Holds UI state using `StateFlow` and interacts with Use Cases.
- **UiState**: Data classes representing the current state of the screen (Loading, Success, Error).

### 2. Domain Layer (Business Logic)
- **Use Cases**: Single-purpose classes (e.g., `GetTopHeadlinesUseCase`) that encapsulate specific business rules.
- **Models**: Pure Kotlin data classes used by the UI.
- **Repository Interfaces**: Defines the "contract" for data operations.

### 3. Data Layer (Data Sources)
- **Remote**: Retrofit service for News API.
- **Local**: Room Database for offline caching.
- **Repositories**: Implementation of domain interfaces, managing the logic of when to fetch from Network vs. Database.

---

## 🔄 Data Flow Chart

This chart represents the flow of data when a user opens the app to see news:

```mermaid
sequenceDiagram
    participant UI as Compose UI (HomeScreen)
    participant VM as ViewModel (NewsListViewModel)
    participant UC as UseCase (GetTopHeadlines)
    participant REPO as Repository (NewsRepositoryImpl)
    participant API as Remote API (Retrofit)
    participant DB as Local DB (Room)

    UI->>VM: loadTopHeadlines()
    VM->>VM: Update State (isLoading = true)
    VM->>UC: invoke()
    UC->>REPO: getTopHeadlines()
    REPO->>API: Fetch Articles (Network)
    API-->>REPO: Return DTOs
    REPO->>DB: Save/Cache Articles
    REPO->>REPO: Map DTO -> Domain Model
    REPO-->>UC: Return Result<List<Domain>>
    UC-->>VM: Return Result
    VM->>VM: Update State (articles = list, isLoading = false)
    VM-->>UI: Recompose with new State
```

---

## 🛠 Tech Stack
- **UI**: Jetpack Compose
- **Async**: Kotlin Coroutines & Flow
- **Dependency Injection**: Hilt
- **Network**: Retrofit + OkHttp + Kotlinx Serialization
- **Database**: Room (with Offline Caching)
- **Image Loading**: Coil
- **Navigation**: Compose Navigation

---

## 🎓 Learning Points in this Code
1. **Unidirectional Data Flow (UDF)**: State flows down to UI, events flow up to ViewModel.
2. **Result Pattern**: Use of `Result<T>` to handle errors gracefully without crashes.
3. **Mappers**: Converting Data Transfer Objects (DTOs) to Domain Models to keep layers decoupled.
4. **Offline First**: The Repository caches API results in Room so the app works without internet.
