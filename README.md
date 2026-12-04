# Hands-on PAM - Kelas RB

Nama: Divania Rosanti Carviogriffa Munthe
NIM: 124140027

## P1 - Introduction to Kotlin
- handson1: Variabel, Fungsi & String Template
- handson2: Control Flow dengan when Expression
- handson3: Loops, Ranges & Null Safety

## P2 - Object-Oriented Programming
- handson1: Class & Inheritance
- handson2: Interface & Data Class
- handson3: Sealed Class untuk State

## P3 - Generics
- handson1: Generic Class (Box<T>)
- handson2: Bounded Type Parameter
- handson3: Variance (out)

## P4 - Collections and co.
- handson1: Transformasi Collection
- handson2: Grouping & Aggregation
- handson3: Sequence vs List

## P5 - Functional Programming
- handson1: Higher-Order Function
- handson2: Lambda vs Function Reference
- handson3: Closure (Counter Factory)

## P6 - Parallel and Concurrent Programming
- handson1: Race Condition
- handson2: ExecutorService & Future
- handson3: Producer-Consumer dengan BlockingQueue

## P7 - Asynchronous Programming in Kotlin
- handson1: Suspend Function Dasar
- handson2: launch vs async
- handson3: Structured Concurrency & Cancellation

## P8 - Exceptions
- handson1: Try-Catch-Finally Dasar
- handson2: Custom Exception & Exception Hierarchy
- handson3: Kotlin Sugar (try expression, require, error, multi-catch)

## P9 - Testing
- handson1: Unit Test Dasar (Pola AAA)
- handson2: Testing Exception
- handson3: Test Lifecycle & Setup

## P10 - Build Systems
- handson1: Resource & Packaging
- handson2: Custom Gradle Task
- handson3: Dependency Declaration

## P11 - The Java Virtual Machine and the Kotlin Compiler
- handson1: Inline Function & Reified Generics
- handson2: Tailrec Optimization
- handson3: companion object & @JvmStatic

## P12 - Reflection (JVM)
- handson1: Inspeksi Kelas dengan KClass
- handson2: Baca Nilai Property Dinamis
- handson3: Custom Annotation + Reflection Validator

## P13 - Backend Development Basics
- handson1: HTTP Server Sederhana
- handson2: Routing & JSON Sederhana
- handson3: Request Handling & Status Code

## P2-Coroutines-Flow - Advanced Kotlin Coroutines Flow
- handson1
- handson2
- handson3

## P5-Navigasi-Antar-Layar - Navigasi Antar Layar
- Handson 1: NavHost & NavController dasar
- Handson 2: Passing data (rute bertipe dengan toRoute)
- Handson 3: Bottom Navigation (bug back stack diperbaiki)

## P6-Networking-REST-API - Networking REST API dengan Ktor
- Handson 1: Ktor Client dasar & GET request
- Handson 2: Repository & UiState (sealed interface + pesanUntuk)
- Handson 3: Loading/Error UI dengan tombol Coba Lagi

## P7-Local-Data-Storage - Penyimpanan Lokal dengan SQLDelight
- Handson 1: Preferensi key-value persisten (jumlah aplikasi dibuka)
- Handson 2: CatatanRepository (getAll sebagai Flow, tambah, hapus)
- Handson 3: Catatan offline-first dengan LazyColumn, form tambah, dan hapus

## P8-Platform-Specific-Features - Fitur Khusus Platform dan Koin
- Handson 1: Getar perangkat lewat expect/actual (Android bergetar, desktop hanya log)
- Handson 2: Cek izin kamera (cek asli di Android, stub di desktop) dengan tombol Cek ulang
- Handson 3: Mengambil GreetingRepository dengan koinInject()

## P9-Integrasi-AI-API - Integrasi AI dengan Gemini
- Handson 1: RealAiRepository memanggil generateContent lewat Ktor, hasilnya Result
- Handson 2: buildPrompt dengan system instruction di depan pertanyaan
- Handson 3: Layar chat dengan bubble, indikator memuat, dan auto-scroll

## P10-Testing-dan-DI - Testing dan Dependency Injection
- CounterTest: unit test Arrange-Act-Assert (increment, decrement minimum 0, reset)
- SessionLoggerTest: FakeClockProvider dengan TestTimeSource, durasi sesi deterministik
- KoinModuleTest: appModule di-resolve lewat KoinTest dan inject(), stopKoin di AfterTest
- Jalankan: ./gradlew :composeApp:desktopTest
