# SAFLE-2026: Sistema de Análisis Forense y Litigio Estratégico

[![Platform](https://img.shields.io/badge/Platform-Android%20%7C%20Jetpack%20Compose-3DDC84.svg?style=flat&logo=android)](https://developer.android.com/)
[![Language](https://img.shields.io/badge/Language-Kotlin%202.0-7F52FF.svg?style=flat&logo=kotlin)](https://kotlinlang.org/)
[![Database](https://img.shields.io/badge/Persistence-Room%20Database%20%28Offline--First%29-4285F4.svg?style=flat&logo=sqlite)](https://developer.android.com/training/data-storage/room)
[![Design](https://img.shields.io/badge/Design%20System-Material%20Design%203%20%28M3%29-FFBA08.svg?style=flat&logo=materialdesign)](https://m3.material.io/)
[![Architecture](https://img.shields.io/badge/Architecture-Clean%20MVVM%20%2B%20StateFlow-00B4D8.svg?style=flat)](#arquitectura-técnica)
[![License](https://img.shields.io/badge/License-Proprietary%20%2F%20Libro%20de%20la%20Verdad-D90429.svg?style=flat)](#marco-institucional)

> **Plataforma Analítica Institucional, Motor Georreferenciado y Asistente Técnico-Jurídico sobre la totalidad de los datos, hallazgos periciales y evidencias documentadas en el *Libro de la Verdad (Empalme Anticorrupción 2026)***.

---

## 📌 Tabla de Contenidos
1. [Resumen Ejecutivo & Alcance](#-resumen-ejecutivo--alcance)
2. [Arquitectura Técnica & Stack Tecnológico](#-arquitectura-técnica--stack-tecnológico)
3. [Módulos del Sistema](#-módulos-del-sistema)
4. [Motor Geoespacial & Georreferenciación](#-motor-geoespacial--georreferenciación)
5. [Ofimática Forense & Analítica Cuantitativa](#-ofimática-forense--analítica-cuantitativa)
6. [Estrategia Jurídica & 6 Rutas de Accountability](#-estrategia-jurídica--6-rutas-de-accountability)
7. [Módulo de Comunicación Estratégica & Narrativa Pública](#-módulo-de-comunicación-estratégica--narrativa-pública)
8. [Estructura del Proyecto](#-estructura-del-proyecto)
9. [Guía de Compilación e Instalación](#-guía-de-compilación-e-instalación)
10. [Marco Jurídico & Referencias Normativas](#-marco-jurídico--referencias-normativas)

---

## 🎯 Resumen Ejecutivo & Alcance

El **SAFLE-2026** fue concebido y desarrollado para consolidar el mayor ejercicio de auditoría forense ciudadana e institucional en la historia reciente de Colombia. A través de **1.256 voluntarios y expertos sectoriales** (753 en mesa técnica nacional y 503 en comisiones territoriales), el aplicativo procesa:

- **$164,8 Billones de pesos** en riesgo y presunto detrimento patrimonial consolidado.
- **59 Hallazgos Forenses Críticos** clasificados en 9 patrones de conducta delictiva y administrativa (**C1 a C9**).
- **23 Casos Prioritarios para Litigio Élite** con radicación formal ante la Fiscalía General de la Nación (FGN), Contraloría General de la República (CGR) y Procuraduría General de la Nación (PGN).
- **20 Informes de Diagnóstico Ministerial**, con alertas presupuestales, cuellos de botella y planes de choque a 100 días.

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                             SAFLE-2026 NÚCLEO FORENSE                       │
├──────────────────────┬─────────────────────────────┬────────────────────────┤
│   $164,8 BILLONES    │     59 HALLAZGOS CAP. II    │   23 LITIGIOS ÉLITE    │
│  Detrimento Global   │   9 Patrones Conductuales   │  Judicialización FGN   │
├──────────────────────┼─────────────────────────────┼────────────────────────┤
│    20 MINISTERIOS    │    1.256 PROFESIONALES      │  32 DEPARTAMENTOS GEO  │
│  Diagnósticos & Shock│  Comisiones de Empalme      │  Cartografía Forense   │
└──────────────────────┴─────────────────────────────┴────────────────────────┘
```

---

## 🏗 Arquitectura Técnica & Stack Tecnológico

El proyecto está construido bajo los principios de **Clean Architecture**, **MVVM (Model-View-ViewModel)** y paradigma **Offline-First**, garantizando plena disponibilidad y rendimiento sin requerir conexión continua a internet.

### Stack Tecnológico:
- **Lenguaje:** Kotlin 2.0 (100% tipado estricto y corrutinas para concurrencia asíncrona).
- **UI Toolkit:** Jetpack Compose con directrices **Material 3 (M3)** y paleta cromática *Forensic Institutional* (Navy `#0A1128`, Gold `#DDA15E`, Blue `#1D3557`, Crimson Alert `#E63946`).
- **Persistencia Local:** Room Database (`SQLite` con índices optimizados en entidad forense y logs de sincronización transaccional).
- **Motor Cartográfico:** Renderizador vectorial nativo en Canvas Compose (`DrawScope`) con cálculo de proyección Mercator y vista OpenStreetMap con capas forenses oscuras.
- **Gestión de Estado:** `MutableStateFlow` y `StateFlow` reactivo conectado a ciclo de vida Android (`collectAsStateWithLifecycle`).

```
[ Capa de Presentación (Jetpack Compose M3) ]
      ▲                              │
      │ StateFlow                    │ UI Events
      │                              ▼
[ ViewModel (SafleViewModel) ]
      ▲
      │ Flow / Coroutines
      ▼
[ Capa de Datos / Repositorios ]
      ├── Room Database (SafleRoomDatabase, ForensicDao, SyncDao)
      ├── Repositorio Estático Pericial (SafleRepository, SafleGeoData)
      └── Generador de Minutas & Motor de Ofimática
```

---

## 📊 Módulos del Sistema

### 1. Tablero Ejecutivo (Executive Dashboard)
- **KPIs Macroeconómicos:** Cuantificación total del detrimento, conteo de litigios y desglose de horas hombre periciales.
- **Gráficos de Concentración:** Barras de distribución presupuestal por sector (Salud, Defensa, Transporte, UNGRD, etc.).
- **Top 10 Casos Críticos:** Tarjetas interactivas con nivel de severidad, cuantía y acceso inmediato al expediente forense.

### 2. Explorador Forense de 59 Casos (Capítulo II)
- Filtros multicriterio por sector institucional, departamento geográfico y patrón de conducta (**C1-C9**).
- Motor de búsqueda semántica y textual sobre hechos, entidades, montos y calificaciones jurídicas.
- Selector de litigio múltiple para exportación masiva y análisis cruzado.

### 3. Matriz de los 9 Comportamientos Críticos (C1 - C9)
1. **C1:** Contratación a dedo, urgencias manifiestas simuladas y elusión de pliegos tipo.
2. **C2:** Redireccionamiento de recursos mediante fiducias, convenios interadministrativos y fondos mixtos opacos.
3. **C3:** Sobrecostos sistemáticos, adiciones contractuales injustificadas y prórrogas lesivas.
4. **C4:** Obras fantasma, elefantes blancos y actas de recibo con avance físico 0%.
5. **C5:** Nóminas paralelas desbordadas, contratos de prestación de servicios (CPS) clientelares.
6. **C6:** Desvío de subsidios y transferencias monetarias a redes electorales.
7. **C7:** Captura corporativa de entidades reguladoras y conflicto de interés manifiesto.
8. **C8:** Desabastecimiento inducido, negligencia médica y bloqueo en medicamentos esenciales.
9. **C9:** Ocultamiento de información, destrucción de archivos y sabotaje al empalme.

### 4. Equipo Élite & Litigio Estratégico (23 Casos)
- Fichas individualizadas para los casos judicializables con:
  - **Autoridad Competente:** FGN (Fiscalía Delegada ante la Corte / Especializada), CGR (Unidad Anticorrupción), PGN (Sala Disciplinaria de Juzgamiento).
  - **Tipificación Penal & Disciplinaria:** Concurso material y heterogéneo de conductas punibles.
  - **Medidas Cautelares Sugeridas:** Embargo de cuentas, secuestro de activos y solicitudes de suspensión del cargo.

### 5. Monitor de 20 Carteras Ministeriales
- Matriz completa de los 20 ministerios con diagnóstico de empalme, cifras de presupuesto en riesgo, alertas rojas operativas y **planes de choque prioritarios para los primeros 100 días**.

---

## 🗺 Motor Geoespacial & Georreferenciación

El sistema cuenta con un motor geográfico dual para auditar la dispersión territorial del daño fiscal:

- **Mapa Vectorial Nativo de Colombia:**
  - Renderizado autónomo e instantáneo de los 32 departamentos y distrito capital en Canvas de Jetpack Compose.
  - Mapeo de calor (Choropleth) según la cuantía acumulada por departamento.
  - Marcadores interactivos (Pines de riesgo) con coordenadas precisas (latitud/longitud), detección de colisiones de pulsación y tarjeta flotante con datos del caso.
  - Soporte de gestos fluidos: Pan, Zoom y foco automático al filtrar por departamento.
- **Capa OpenStreetMap / CartoDB Dark:** Integración webview desacoplada para visualización satelital y urbana con pines personalizados.

---

## 📑 Ofimática Forense & Analítica Cuantitativa

El módulo de **Ofimática Forense (Spreadsheet Analítico)** recrea un entorno tipo hoja de cálculo con capacidades de auditoría avanzada:
- **Tabla Matricial Multicolumna:** Visualización de todos los registros con ordenamiento dinámico por ID, Cuantía, Sector o Departamento.
- **Barra de Fórmulas en Vivo:** Cálculo instantáneo en memoria de:
  - **SUMA TOTAL** ($\sum$ de cuantías filtradas en billones).
  - **PROMEDIO** ($\bar{x}$ de daño por caso).
  - **MÁXIMO / MÍNIMO** por selección.
  - **ÍNDICE HERFINDAHL-HIRSCHMAN (HHI)** para medir concentración de presunta corrupción por entidad contratante.
- **Exportación CSV / TSV:** Copia directa al portapapeles en formato estructurado para pegar en Excel, Google Sheets, Power BI o R.

---

## ⚖ Estrategia Jurídica & 6 Rutas de Accountability

Para cada hallazgo, SAFLE-2026 proyecta la ruta jurídica óptima:

| Ruta Procesal | Órgano Competente | Marco Normativo | Acciones Estratégicas |
| :--- | :--- | :--- | :--- |
| **1. Ruta Penal** | Fiscalía General de la Nación (FGN) | Ley 599 de 2000 (Código Penal) | Denuncia por Peculado, Contrato sin requisitos, Cohecho y Concierto para delinquir; Extinción de Dominio (Ley 1708/2014). |
| **2. Control Fiscal** | Contraloría General de la República (CGR) | Ley 610/2000 & D.L. 403/2020 | Proceso de Responsabilidad Fiscal (PRF), Medidas cautelares preventivas, Cobro coactivo y Siniestro de pólizas. |
| **3. Disciplinaria** | Procuraduría General de la Nación (PGN) | Ley 1952/2019 (CGD) | Queja disciplinaria por faltas gravísimas, Suspensión preventiva del cargo e Inhabilidad de 10 a 20 años. |
| **4. Contenciosa** | Jurisdicción de lo Contencioso Administrativo | Ley 1437/2011 (CPACA) & Ley 472/1998 | Acciones Populares por moralidad administrativa y Demandas de Nulidad Absoluta de contratos por objeto ilícito (Ley 80/1993). |
| **5. Constitucional** | Jueces de Tutela / Corte Constitucional | Art. 86 CP & D. 2591/1991 | Acción de Tutela con medidas cautelares de urgencia para proteger agua potable, salud, alimentación escolar (PAE) y vida digna. |
| **6. Control Político** | Congreso de la República / Sociedad Civil | Art. 135 Núm. 8 CP | Mociones de censura, debates de control político, triangulación con OCDE y organismos de veeduría internacional. |

---

## 📢 Módulo de Comunicación Estratégica & Narrativa Pública

El éxito del litigio estratégico depende no solo de la técnica jurídica, sino de la legitimidad pública y la transparencia ciudadana:

- **Estrategia de Comunicación por Caso:**
  - Titular periodístico de impacto.
  - Resumen ejecutivo de 30 segundos (Elevator Pitch ciudadano).
  - Guion para rueda de prensa con preguntas difíciles anticipadas.
- **Desactivación de Estrategias de Desinformación (*Gaslighting* Estatal):**
  - Contraste entre la retórica oficial ("ahorro", "inversión social") y la evidencia forense irrefutable (adiciones sin soporte, contratos fantasmas, sobrecostos).
- **Kit de Difusión Digital:** Puntos clave listos para infografías, hilos explicativos y material para veedurías ciudadanas.

---

## 📁 Estructura del Proyecto

```
app/src/main/java/com/example/
│
├── MainActivity.kt                  # Entry point, navegación M3 y Scaffold principal
│
├── data/                            # Repositorio de datos y persistencia
│   ├── SafleRepository.kt           # Repositorio centralizado con helpers y cálculos
│   ├── SafleBehaviors.kt            # Matriz C1 a C9
│   ├── SafleCasesPart1.kt           # Casos 1 a 20
│   ├── SafleCasesPart2.kt           # Casos 21 a 40
│   ├── SafleCasesPart3.kt           # Casos 41 a 59
│   ├── SafleEliteCases.kt           # 23 Fichas de Litigio Élite
│   ├── SafleMinisters.kt            # 20 Informes de Diagnóstico Ministerial
│   ├── SafleGeoData.kt              # Coordenadas geográficas y regiones de Colombia
│   ├── SafleCommunicationData.kt    # Narrativas y estrategias de comunicación pública
│   └── local/                       # Capa Room Database
│       ├── SafleRoomDatabase.kt
│       ├── ForensicCaseEntity.kt
│       ├── ForensicDao.kt
│       ├── SyncLogEntity.kt
│       └── RoomSafleRepository.kt
│
├── model/                           # Modelos de dominio inmutables
│   ├── Behavior.kt
│   ├── ForensicCase.kt
│   ├── EliteCase.kt
│   └── MinisterialReport.kt
│
├── ui/
│   ├── components/                  # Componentes reutilizables
│   │   ├── NativeColombiaGeoMap.kt  # Canvas nativo interactivo con siluetas y pines
│   │   ├── OpenStreetMapColombiaView.kt
│   │   ├── ForensicSpreadsheet.kt   # Tabla tipo Excel con fórmulas y exportación
│   │   ├── ForensicCaseZoomDialog.kt # Zoom forense, jurídico y comunicacional
│   │   ├── CaseDetailDialog.kt
│   │   ├── EliteDetailDialog.kt
│   │   ├── MinisterDetailDialog.kt
│   │   ├── ForensicCharts.kt
│   │   ├── SafleTopBar.kt
│   │   └── SafleBottomNav.kt
│   │
│   ├── screens/                     # Pantallas principales
│   │   ├── ExecutiveDashboardScreen.kt
│   │   ├── GeoForensicScreen.kt
│   │   ├── ForensicSpreadsheetScreen.kt # Ofimática forense interactiva
│   │   ├── EconomicAnalysisScreen.kt
│   │   ├── LegalAccountabilityScreen.kt
│   │   ├── BehaviorsMatrixScreen.kt
│   │   ├── ForensicCasesScreen.kt
│   │   ├── EliteLitigationScreen.kt
│   │   ├── MinisterialMonitorScreen.kt
│   │   ├── LitigationWorkbenchScreen.kt
│   │   └── MethodologyScreen.kt
│   │
│   └── theme/                       # Paleta Forensic M3
│       ├── Color.kt
│       ├── Theme.kt
│       └── Type.kt
│
└── viewmodel/
    └── SafleViewModel.kt            # Estado global reactivo y filtros de auditoría
```

---

## 🛠 Guía de Compilación e Instalación

### Requisitos Previos:
- JDK 17 o 21.
- Android SDK 34 o superior (`compileSdk = 36`).
- Gradle 8.x con soporte Kotlin DSL.

### Compilación y Ejecución:
```bash
# Compilar la aplicación en modo Debug
gradle :app:assembleDebug

# Ejecutar las pruebas unitarias y de arquitectura con Robolectric
gradle :app:testDebugUnitTest

# Validar linting y reglas de calidad
gradle :app:lintDebug
```

---

## 📖 Marco Jurídico & Referencias Normativas

- **Constitución Política de Colombia:** Artículos 209 (Principios de la función administrativa), 267 (Control fiscal), 277 (Vigilancia disciplinaria).
- **Ley 599 de 2000 (Código Penal):** Título XV (Delitos contra la administración pública - Peculado, Contratos sin cumplimiento de requisitos legales, Cohecho, Enriquecimiento ilícito).
- **Ley 610 de 2000 & Decreto Ley 403 de 2020:** Trámite de los Procesos de Responsabilidad Fiscal y medidas cautelares sobre bienes.
- **Ley 1952 de 2019 (Código General Disciplinario):** Régimen sancionatorio a servidores públicos y particulares que ejercen funciones públicas.
- **Ley 80 de 1993 & Ley 1150 de 2007:** Estatuto General de Contratación de la Administración Pública.
- **Ley 1708 de 2014:** Código de Extinción de Dominio.

---

*Desarrollado como asistente técnico y plataforma analítica para la defensa del patrimonio público y la rendición de cuentas (Accountability) en Colombia.*
