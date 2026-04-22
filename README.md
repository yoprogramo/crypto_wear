# Crypto Wear - Wear OS App

Aplicación nativa para Wear OS (Android Watch) que muestra precios de criptomonedas en tiempo real.

## Características

- **Pantalla principal**: Lista de criptomonedas con precio y cambio 24h
- **Pantalla de detalle**: Información detallada de cada cripto
- **Navegación**: Swipe para volver atrás (patrón Wear OS)
- **Actualización**: Manual con botón o automática cada 15 minutos
- **Optimización**: WorkManager para actualizaciones en background con restricciones de batería

## Estructura del Proyecto

```
crypto_wear/
├── app/
│   ├── src/main/java/com/example/cryptowear/
│   │   ├── data/
│   │   │   ├── CryptoPrice.kt           # Modelo de datos
│   │   │   ├── BinanceApiService.kt     # API interface
│   │   │   ├── RetrofitClient.kt        # Configuración Retrofit
│   │   │   ├── CryptoRepository.kt      # Lógica de negocio
│   │   │   └── CryptoPreferences.kt     # Preferencias locales
│   │   ├── presentation/
│   │   │   ├── MainActivity.kt          # Actividad principal
│   │   │   ├── CryptoListScreen.kt      # Lista de cryptos
│   │   │   ├── CryptoDetailScreen.kt    # Detalle de crypto
│   │   │   ├── CryptoViewModel.kt       # ViewModel
│   │   │   └── theme/                   # Temas y colores
│   │   ├── worker/
│   │   │   └── CryptoRefreshWorker.kt   # Worker para background
│   │   └── CryptoWearApplication.kt     # Application class
│   └── src/main/res/                    # Recursos
├── build.gradle.kts                     # Build config
└── gradle/libs.versions.toml            # Versiones de dependencias
```

## Tecnologías

- **Kotlin** - Lenguaje principal
- **Jetpack Compose for Wear OS** - UI declarativa
- **Retrofit + Gson** - Llamadas API
- **Coroutines** - Programación asíncrona
- **WorkManager** - Tareas en background
- **ViewModel + StateFlow** - Arquitectura MVVM

## Criptomonedas Soportadas

BTC, ETH, SOL, BNB, XRP, ADA, DOGE, DOT, AVAX, TRX, LINK, MATIC, LTC, UNI, ATOM

## API

Datos obtenidos de Binance API:
- Precio actual: `/api/v3/ticker/price`
- Cambio 24h: `/api/v3/ticker/24hr`

## Diferencias con la app Flutter

| Aspecto | Flutter | Wear OS Nativo |
|---------|---------|----------------|
| UI | Material Design | Wear OS Components (Chips, Cards) |
| Navegación | Standard | SwipeDismissableNavHost |
| Actualización | 15 segundos | 15 minutos (optimizado batería) |
| Arquitectura | StatefulWidget | MVVM + ViewModel |
| Background | Timer | WorkManager |
| Tamaño | Completo | Minimalista para pantalla pequeña |

## Instalación

1. Abrir en Android Studio
2. Conectar un emulador de Wear OS o dispositivo físico
3. Ejecutar `Run 'app'`

## Requisitos

- Wear OS 3.0+ (API 30+)
- Conexión a internet
- Google Play Services