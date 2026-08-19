package com.example.data

data class CaseCommunicationStrategy(
    val caseNumber: Int,
    val headline: String,
    val elevatorPitch30s: String,
    val governmentGaslightingNarrative: String,
    val forensicEvidenceCounter: String,
    val keyPressBulletPoints: List<String>,
    val socialMediaCallout: String,
    val citizenHarmQuote: String
)

object SafleCommunicationData {

    private val customStrategies = mapOf(
        1 to CaseCommunicationStrategy(
            caseNumber = 1,
            headline = "Fondo Mujer: $55.000 Millones Adicionados y Menos del 0,3% de Ejecución Real",
            elevatorPitch30s = "Se prometió empoderamiento a miles de mujeres vulnerables mediante $55.000 millones adicionales, pero al final del mandato solo se ejecutaron $172 millones (0,3%) mientras 4 licitaciones se cayeron y se paralizaron proyectos productivos.",
            governmentGaslightingNarrative = "\"El gobierno avanzó en la democratización del crédito para mujeres y la estructuración de proyectos de base popular.\"",
            forensicEvidenceCounter = "Las actas de liquidación y el SECOP demuestran que los programas 'Hiladoras' y 'Vicheros' quedaron en 0% de ejecución real y las licitaciones fueron canceladas tras denuncias de direccionamiento.",
            keyPressBulletPoints = listOf(
                "Solo el 0,3% de $55.142 millones ejecutados en 2 años.",
                "4 procesos licitatorios declarados desiertos o cancelados tras alertas de favorecimiento.",
                "422 mujeres emprendedoras en Chocó, Cauca y Nariño se quedaron sin capital semilla prometido."
            ),
            socialMediaCallout = "🔴 #EscándaloFondoMujer: De $55.142 millones para mujeres emprendedoras, ¡solo ejecutaron el 0.3%! Los programas insignia quedaron en 0% mientras cancelaban licitaciones. #LibroDeLaVerdad",
            citizenHarmQuote = "\"Nos pidieron llenar formularios y hacer marchas prometiendo hornos y telares, pero nunca llegó un solo peso a las veredas.\""
        ),
        8 to CaseCommunicationStrategy(
            caseNumber = 8,
            headline = "Tierras Sin Escrituras: $979.003 Millones Pagados a la SAE y Solo 3 Títulos Entregados",
            elevatorPitch30s = "El gobierno anunció la mayor reforma agraria de la historia, pero la auditoría forense reveló que de 537 predios comprados a la SAE por casi $1 billón de pesos, solo 3 tienen escrituras registradas a favor de la Nación. Todo lo demás fueron actas provisionales.",
            governmentGaslightingNarrative = "\"Entregamos más de 350.000 hectáreas al campesinado colombiano cumpliendo con el Acuerdo de Paz.\"",
            forensicEvidenceCounter = "Supernotariado e Instrumentos Públicos certifican que solo 98.148 ha (el 7% de la meta) tienen título de propiedad real. Las restantes 253.000 ha son 'entregas provisionales' que no permiten pedir créditos ni garantizan tenencia jurídica.",
            keyPressBulletPoints = listOf(
                "$979.003 Millones girados del erario público a la SAE.",
                "537 predios adquiridos: solo 3 inscritos formalmente ante Oficinas de Registro.",
                "Campesinos en riesgo de desalojo por reclamantes de tierras o demandas de restitución."
            ),
            socialMediaCallout = "🚜 #ElEngañoAgrario: Pagaron $979.000 Millones por 537 haciendas a la SAE y solo 3 están escrituradas. Entregaron papeles provisionales sin títulos reales. #AuditoríaForense2026",
            citizenHarmQuote = "\"Nos dieron una bandera y una foto en tarima, pero en el banco nos dijeron que ese papel provisional no vale nada para un crédito.\""
        ),
        11 to CaseCommunicationStrategy(
            caseNumber = 11,
            headline = "Carrotanques de La Guajira: Sobreprecio del 400% y Ruina del Agua Potable",
            elevatorPitch30s = "En medio de la emergencia humanitaria de La Guajira, la UNGRD pagó más de $46.800 millones por 40 carrotanques con sobreprecios de más de $1.100 millones por camión, los cuales terminaron varados en batallones militares sin llevar una gota de agua a las rancherías.",
            governmentGaslightingNarrative = "\"Llevamos agua al pueblo Wayúu y rompimos las mafias tradicionales de la contratación en La Guajira.\"",
            forensicEvidenceCounter = "Confesiones judiciales ante la Corte Suprema y peritajes de la CGR confirmaron una red de sobornos del 10% a directivos y congresistas, falsificación de cotizaciones y sobrecosto comprobado de $1.170 millones por unidad.",
            keyPressBulletPoints = listOf(
                "Sobreprecio superior al 400% en cotizaciones amarradas.",
                "40 camiones varados en batallones militares por falta de pólizas, mantenimiento y dimensiones no aptas para trochas.",
                "Muerte de niños por desnutrición y sed continuó en Manaure y Uribia durante el período."
            ),
            socialMediaCallout = "🚨 #CarrotanquesLaGuajira: $46.800 Millones desviados con sobrecosto del 400% mientras niños Wayúu morían de sed. El mayor saqueo a la emergencia humanitaria. #SAFLE2026",
            citizenHarmQuote = "\"Los carrotanques se oxidaron en el batallón de Uribia mientras en las rancherías seguimos tomando agua de pozos salobres.\""
        )
    )

    fun getStrategyForCase(forensicCase: com.example.model.ForensicCase): CaseCommunicationStrategy {
        val existing = customStrategies[forensicCase.number]
        if (existing != null) return existing

        // Synthesize structured forensic communication strategy for any case
        return CaseCommunicationStrategy(
            caseNumber = forensicCase.number,
            headline = "Auditoría Forense: ${forensicCase.title}",
            elevatorPitch30s = "En el sector de ${forensicCase.sector}, la entidad ${forensicCase.entity} comprometió ${forensicCase.amountFormatted} bajo el patrón ${forensicCase.behaviorCode}. ${forensicCase.facts.take(180)}...",
            governmentGaslightingNarrative = "\"Los recursos fueron comprometidos para cumplir con las metas del Plan Nacional de Desarrollo en beneficio de las comunidades.\"",
            forensicEvidenceCounter = "La evidencia documental pericial demuestra graves inconsistencias técnicas, falta de soportes de ejecución y presunta transgresión del régimen de contratación pública por ${forensicCase.amountFormatted}.",
            keyPressBulletPoints = listOf(
                "Cuantía estimada en riesgo: ${forensicCase.amountFormatted}.",
                "Entidad responsable: ${forensicCase.entity} (${forensicCase.sector}).",
                "Calificación jurídica: ${forensicCase.legalClassification}.",
                "Impacto ciudadano directo: ${forensicCase.citizenImpact}"
            ),
            socialMediaCallout = "🔎 #HallazgoForense ${forensicCase.number}: En ${forensicCase.entity} se detectó presunto detrimento por ${forensicCase.amountFormatted} (${forensicCase.behaviorCode}). Conoce el expediente completo en #SAFLE2026.",
            citizenHarmQuote = "\"Los recursos públicos debieron llegar a obras y servicios reales, no a contratos sin planeación ni resultados.\""
        )
    }
}
