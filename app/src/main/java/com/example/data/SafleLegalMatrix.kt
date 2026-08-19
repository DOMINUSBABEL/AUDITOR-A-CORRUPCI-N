package com.example.data

import com.example.model.GeneratedMinuta
import com.example.model.JurisdictionType
import com.example.model.LegalNorm

object SafleLegalMatrix {
    val norms = listOf(
        LegalNorm(
            articleOrLaw = "Art. 397 Código Penal (Ley 599/2000)",
            jurisdiction = JurisdictionType.PENAL,
            description = "Peculado por apropiación y uso: El servidor público que se apropie en provecho suyo o de un tercero de bienes del Estado o de empresas en que este tenga parte.",
            applicableCases = listOf(1, 8, 14, 15, 21, 27)
        ),
        LegalNorm(
            articleOrLaw = "Art. 408 Código Penal (Ley 599/2000)",
            jurisdiction = JurisdictionType.PENAL,
            description = "Contrato sin cumplimiento de requisitos legales: Servidor público que en ejercicio de sus funciones tramite, celebre o liquide contratos sin observancia de los requisitos legales esenciales.",
            applicableCases = listOf(2, 5, 6, 8, 10, 12, 14, 16, 26, 28, 34)
        ),
        LegalNorm(
            articleOrLaw = "Art. 409 Código Penal (Ley 599/2000)",
            jurisdiction = JurisdictionType.PENAL,
            description = "Interés indebido en la celebración de contratos: Servidor público que se interese en provecho propio o de un tercero en cualquier clase de contrato u operación estatal.",
            applicableCases = listOf(4, 6, 12, 14, 26, 32)
        ),
        LegalNorm(
            articleOrLaw = "Art. 410 Código Penal (Ley 599/2000)",
            jurisdiction = JurisdictionType.PENAL,
            description = "Tráfico de influencias de servidor público: Servidor que utilice indebidamente en provecho propio o de un tercero influencias derivadas del ejercicio del cargo.",
            applicableCases = listOf(1, 4, 27, 31)
        ),
        LegalNorm(
            articleOrLaw = "Art. 413 Código Penal (Ley 599/2000)",
            jurisdiction = JurisdictionType.PENAL,
            description = "Prevaricato por acción: Servidor público que profiera resolución, dictamen o concepto manifiestamente contrario a la ley.",
            applicableCases = listOf(23, 32, 40, 48, 51)
        ),
        LegalNorm(
            articleOrLaw = "Art. 414 Código Penal (Ley 599/2000)",
            jurisdiction = JurisdictionType.PENAL,
            description = "Prevaricato por omisión: Servidor público que omita, retarde, rehúse o deniegue un acto propio de sus funciones.",
            applicableCases = listOf(7, 10, 41, 45, 55)
        ),
        LegalNorm(
            articleOrLaw = "Art. 286 Código Penal (Ley 599/2000)",
            jurisdiction = JurisdictionType.PENAL,
            description = "Falsedad ideológica en documento público: Servidor público que consigne una falsedad o calle total o parcialmente la verdad en ejercicio de sus funciones.",
            applicableCases = listOf(8, 10, 18, 21)
        ),
        LegalNorm(
            articleOrLaw = "Art. 323 Código Penal (Ley 599/2000)",
            jurisdiction = JurisdictionType.PENAL,
            description = "Lavado de activos: Quien adquiera, resguarde, invierta, transporte o administre bienes que tengan su origen mediato o inmediato en actividades ilícitas.",
            applicableCases = listOf(15, 21)
        ),
        LegalNorm(
            articleOrLaw = "Ley 610 de 2000 / D.L. 403 de 2020",
            jurisdiction = JurisdictionType.FISCAL,
            description = "Configuración de daño patrimonial al erario público, nexo de causalidad en la ordenación del gasto, control fiscal preventivo y medidas cautelares de embargo coactivo.",
            applicableCases = listOf(5, 8, 9, 10, 14, 15, 16, 21, 27, 36, 39, 50, 56)
        ),
        LegalNorm(
            articleOrLaw = "Ley 1952 de 2019 (CGD) Arts. 54 y 55",
            jurisdiction = JurisdictionType.DISCIPLINARIA,
            description = "Faltas gravísimas contra la contratación pública, desviación de poder, incumplimiento de deberes funcionales y causal de suspensión provisional de servidores públicos.",
            applicableCases = listOf(1, 3, 5, 6, 7, 11, 13, 17, 18, 20, 22, 26, 40, 52)
        ),
        LegalNorm(
            articleOrLaw = "Ley 1437 de 2011 (CPACA) Arts. 137, 138, 229",
            jurisdiction = JurisdictionType.CONTENCIOSO,
            description = "Medio de control de nulidad simple por infracción de normas superiores, falsa motivación, controversias contractuales y medidas cautelares de suspensión provisional de actos administrativos.",
            applicableCases = listOf(2, 3, 14, 38, 40, 51, 52)
        ),
        LegalNorm(
            articleOrLaw = "Art. 86 Constitución Política / D. 2591/91",
            jurisdiction = JurisdictionType.CONSTITUCIONAL,
            description = "Acción de tutela e incidentes de desacato por vulneración masiva de derechos fundamentales (salud, vida, debido proceso, mínimo vital de adultos mayores y niñez Wayúu; Sentencias T-302/17, T-361/17, Auto 007/25).",
            applicableCases = listOf(11, 19, 26, 48, 54)
        )
    )

    fun generateMinutaDocument(
        actionType: JurisdictionType,
        complainantName: String,
        selectedCases: List<com.example.model.ForensicCase>,
        additionalNotes: String = ""
    ): GeneratedMinuta {
        val dest = when (actionType) {
            JurisdictionType.PENAL -> "SEÑORES FISCALÍA GENERAL DE LA NACIÓN - UNIDAD DE DELITOS CONTRA LA ADMINISTRACIÓN PÚBLICA"
            JurisdictionType.FISCAL -> "SEÑOR CONTRALOR GENERAL DE LA REPÚBLICA - UNIDAD DE INVESTIGACIONES ESPECIALES CONTRA LA CORRUPCIÓN"
            JurisdictionType.DISCIPLINARIA -> "SEÑORA PROCURADORA GENERAL DE LA NACIÓN - SALA DISCIPLINARIA DE JUZGAMIENTO Y CONTROL PREVENTIVO"
            JurisdictionType.CONTENCIOSO -> "HONORABLE CONSEJO DE ESTADO / TRIBUNAL ADMINISTRATIVO - SALA DE LO CONTENCIOSO ADMINISTRATIVO"
            JurisdictionType.CONSTITUCIONAL -> "SEÑOR JUEZ CONSTITUCIONAL / CORTE CONSTITUCIONAL - SALA ESPECIAL DE SEGUIMIENTO"
        }

        val title = when (actionType) {
            JurisdictionType.PENAL -> "DENUNCIA PENAL POR PRESUNTAS CONDUCTAS PUNIBLES CONTRA LA ADMINISTRACIÓN PÚBLICA"
            JurisdictionType.FISCAL -> "SOLICITUD DE APERTURA DE PROCESO DE RESPONSABILIDAD FISCAL Y MEDIDAS CAUTELARES DE EMBARGO"
            JurisdictionType.DISCIPLINARIA -> "QUEJA DISCIPLINARIA POR FALTAS GRAVÍSIMAS EN EL EJERCICIO DE LA FUNCIÓN PÚBLICA Y SOLICITUD DE SUSPENSIÓN PROVISIONAL"
            JurisdictionType.CONTENCIOSO -> "DEMANDA EN EJERCICIO DEL MEDIO DE CONTROL DE NULIDAD SIMPLE CON SOLICITUD DE MEDIDA CAUTELAR DE URGENCIA"
            JurisdictionType.CONSTITUCIONAL -> "ACCIÓN DE TUTELA / INCIDENTE DE DESACATO POR VULNERACIÓN SISTEMÁTICA DE DERECHOS FUNDAMENTALES"
        }

        val factsBuilder = StringBuilder()
        factsBuilder.append("I. HECHOS Y ANTECEDENTES FORENSES DOCUMENTADOS\n\n")
        factsBuilder.append("En el marco de las evidencias consolidadas en el 'Libro de la Verdad' (Empalme Anticorrupción 2026), se ponen en conocimiento de la autoridad los siguientes hechos constitutivos de irregularidad:\n\n")
        
        selectedCases.forEachIndexed { index, c ->
            factsBuilder.append("PRIMERO.${index + 1}: RESPECTO AL CASO ${c.number} - ${c.entity.uppercase()} (${c.sector})\n")
            factsBuilder.append("Cuantía documentada: ${c.amountFormatted}\n")
            factsBuilder.append("Hechos: ${c.facts}\n")
            factsBuilder.append("Hallazgos específicos:\n")
            c.details.forEach { d -> factsBuilder.append("  • $d\n") }
            factsBuilder.append("Impacto lesivo: ${c.citizenImpact}\n\n")
        }

        if (additionalNotes.isNotBlank()) {
            factsBuilder.append("CONSIDERACIONES PERICIALES ADICIONALES DEL QUEJOSO:\n")
            factsBuilder.append(additionalNotes).append("\n\n")
        }

        val legalFoundation = when (actionType) {
            JurisdictionType.PENAL -> """
II. FUNDAMENTO JURÍDICO Y TIPIFICACIÓN PENAL
Los hechos expuestos configuran presuntamente los delitos consagrados en la Ley 599 de 2000 (Código Penal Colombiano):
• Art. 397 (Peculado por apropiación y uso)
• Art. 408 (Contrato sin cumplimiento de requisitos legales)
• Art. 409 (Interés indebido en la celebración de contratos)
• Art. 413 / 414 (Prevaricato por acción y omisión)
• Art. 286 (Falsedad ideológica en documento público)
• Art. 323 (Lavado de activos)

Lo anterior teniendo en cuenta la concurrencia de dolo, el desvío comprobado de recursos públicos del erario nacional y la ausencia de contraprestación real para el Estado.
            """.trimIndent()
            JurisdictionType.FISCAL -> """
II. FUNDAMENTOS DE LA RESPONSABILIDAD FISCAL (LEY 610 DE 2000 / D.L. 403 DE 2020)
Se encuentran acreditados los tres elementos de la responsabilidad patrimonial:
1. Daño Patrimonial Cierto: Cuantificado fehacientemente en los balances del empalme nacional.
2. Conducta Dolosa o Gravemente Culposa: En la ordenación del gasto, suscripción y liquidación indebida.
3. Nexo Causal: Entre la omisión deliberada de control y la pérdida efectiva de recursos públicos.
            """.trimIndent()
            JurisdictionType.DISCIPLINARIA -> """
II. FUNDAMENTO DISCIPLINARIO (LEY 1952 DE 2019 - CÓDIGO GENERAL DISCIPLINARIO)
Las conductas descritas constituyen FALTAS GRAVÍSIMAS al tenor de los Artículos 54 y 55 del CGD:
• Incumplimiento de los deberes de imparcialidad, moralidad y transparencia.
• Celebración de contratos estatales con desviación de poder y elusión de procesos licitatorios.
• Desacato a órdenes de entes de control y tribunales judiciales.
            """.trimIndent()
            JurisdictionType.CONTENCIOSO -> """
II. FUNDAMENTO CONTENCIOSO ADMINISTRATIVO (LEY 1437 DE 2011 - CPACA)
Se solicita la declaratoria de Nulidad Simple con base en los Artículos 137 y 138 del CPACA por configurarse:
• Infracción de las normas en que debían fundarse (Violación de la Constitución y la Ley 80 de 1993).
• Falsa motivación y desviación de las atribuciones propias del cargo.
• Expedición con exceso de potestad reglamentaria.
            """.trimIndent()
            JurisdictionType.CONSTITUCIONAL -> """
II. FUNDAMENTO CONSTITUCIONAL (ART. 86 C.P. / D. 2591 DE 1991)
Vulneración directa e inminente de los derechos fundamentales al Mínimo Vital, a la Salud (Ley 1751/2015), al Debido Proceso y a la Vida Digna de poblaciones sujetas de especial protección constitucional (Adultos mayores, menores Wayúu y pacientes crónicos).
            """.trimIndent()
        }

        val claims = when (actionType) {
            JurisdictionType.PENAL -> """
III. PETICIÓN Y PRETENSIONES
1. Iniciar formalmente la correspondiente indagación e investigación penal en contra de los ordenadores del gasto e interventores individualizados.
2. Decretar las medidas cautelares de carácter real sobre los bienes de los presuntos partícipes para garantizar la indemnización integral al erario.
3. Realizar inspecciones judiciales y peritajes contables a los contratos y transferencias señalados.
            """.trimIndent()
            JurisdictionType.FISCAL -> """
III. PETICIÓN Y MEDIDAS CAUTELARES
1. Abrir Proceso Ordinario de Responsabilidad Fiscal por el monto total del detrimento patrimonial.
2. Decretar de manera PREVENTIVA Y URGENTE el embargo y secuestro de cuentas bancarias y bienes de los presuntos responsables fiscales.
3. Vincular a las compañías aseguradoras en calidad de terceros civilmente responsables.
            """.trimIndent()
            JurisdictionType.DISCIPLINARIA -> """
III. PETICIÓN Y MEDIDA DE SUSPENSIÓN PROVISIONAL
1. Abrir investigación disciplinaria formal contra los funcionarios vinculados.
2. Decretar la SUSPENSIÓN PROVISIONAL INMEDIATA del cargo de los directivos que continúen en ejercicio de funciones para evitar la reiteración de la falta o la alteración probatoria (Art. 217 CGD).
3. Sancionar con destitución e inhabilidad general para el ejercicio de funciones públicas.
            """.trimIndent()
            JurisdictionType.CONTENCIOSO -> """
III. PRETENSIONES Y MEDIDA CAUTELAR DE URGENCIA
1. Decretar la SUSPENSIÓN PROVISIONAL INMEDIATA de los efectos de los actos administrativos demandados (Art. 229 y 230 CPACA).
2. Declarar la NULIDAD de los actos administrativos y cláusulas contractuales por manifiesta ilegalidad.
3. Restablecer el ordenamiento jurídico y prevenir perjuicios irremediables para el patrimonio público.
            """.trimIndent()
            JurisdictionType.CONSTITUCIONAL -> """
III. PETICIÓN Y MEDIDAS DE PROTECCIÓN
1. Tutelar de manera inmediata y preferente los derechos fundamentales invocados.
2. Ordenar al Gobierno y a las entidades demandadas la adopción de planes de choque perentorios e inaplazables.
3. Abrir incidente de desacato por incumplimiento de sentencias estructurales.
            """.trimIndent()
        }

        val probation = """
IV. ANEXOS Y MEDIOS PROBATORIOS
1. Expediente técnico del 'Libro de la Verdad - Empalme Anticorrupción 2026'.
2. Cruces de bases de datos de SECOP I y II, SIIF Nación II y reportes de la Contraloría General de la República.
3. Actas e informes forenses de las 22 mesas sectoriales de empalme.
4. Resoluciones, decretos y contratos allegados en la línea base documental.

Atentamente,

${complainantName.ifBlank { "EQUIPO DE LITIGIO ESTRATÉGICO FORENSE - SAFLE 2026" }}
C.C. / T.P. / Registro Institucional
Sistema de Análisis Forense y Litigio Estratégico
Gobierno de Colombia - 2026
        """.trimIndent()

        return GeneratedMinuta(
            id = "MIN-${System.currentTimeMillis() % 100000}",
            title = title,
            date = "18 de agosto de 2026",
            destinationEntity = dest,
            complainant = complainantName.ifBlank { "Comité Forense SAFLE-2026" },
            actionType = actionType,
            caseIds = selectedCases.map { it.id },
            legalArticles = listOf("Ley 599/2000", "Ley 610/2000", "Ley 1952/2019", "Ley 1437/2011", "Art. 86 C.P."),
            factsDraft = factsBuilder.toString(),
            legalFoundation = legalFoundation,
            claimsAndPetitions = claims,
            probationaryInventory = probation
        )
    }
}
