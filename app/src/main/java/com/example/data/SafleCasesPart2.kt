package com.example.data

import com.example.model.ForensicCase

object SafleCasesPart2 {
    val cases = listOf(
        ForensicCase(
            id = 21,
            number = 21,
            title = "Obras fantasma en cárceles: $78.493 millones pagados por obras inexistentes",
            sector = "Justicia y Derecho",
            entity = "USPEC / INPEC",
            behaviorCode = "C4",
            amountFormatted = "$78.493 Millones",
            amountNumericBillions = 0.078,
            facts = "Auditoría detectó 119 hallazgos por $78.493 millones en USPEC e INPEC, con interventores que autorizaron desembolsos por obras que no existían físicamente (Itagüí $39.385M, Barranquilla $8.923M, Ipiales $6.988M, Buga $6.233M). Solo se entregaron 378 de 7.227 cupos mientras el 41,4% de reclusos duerme en el suelo.",
            details = listOf(
                "Interventores avalaron pagos por infraestructura carcelaria inexistente.",
                "Hacinamiento del 95,5% en centros transitorios y 28% en penales.",
                "Equipos de cocina por $1.164 millones almacenados sin uso en El Barne."
            ),
            citizenImpact = "Crisis humanitaria en prisiones y estaciones de policía convertidas en focos de inseguridad.",
            legalClassification = "Peculado por apropiación (Art. 397 CP), Falsedad en documento público (Art. 287 CP).",
            controlStatus = "Hallazgos Penales y Fiscales CGR / Traslado a FGN"
        ),
        ForensicCase(
            id = 22,
            number = 22,
            title = "Canal del Dique: retraso de 3 años en obras mayores por error de estructuración",
            sector = "Ambiente y Desarrollo Sostenible",
            entity = "Ministerio de Ambiente / ANI / Sacyr",
            behaviorCode = "C4",
            amountFormatted = "$3,2 Billones ($63.767M nuevo EIA)",
            amountNumericBillions = 3.263,
            facts = "Contrato de $3,2 billones suscrito con Sacyr en 2023 no exigió licencia ambiental sino Plan Hidrosedimentológico. ANLA ordenó elaborar nuevo EIA que cuesta $63.767 millones adicionales, corriendo el inicio de obras de diciembre 2024 a marzo 2027 (4 años perdidos).",
            details = listOf(
                "Omisión inicial de exigencia de Licencia Ambiental en megaproyecto fluvial.",
                "Sobrecosto de $63.767 millones en nuevo estudio ambiental.",
                "Obras aplazadas a 2027 exponiendo a inundaciones a más de 1,5 millones de habitantes."
            ),
            citizenImpact = "Riesgo crítico de inundación y pérdida de vidas en la depresión momposina y Canal del Dique.",
            legalClassification = "Falta al deber de planeación contractual y presunto detrimento patrimonial.",
            controlStatus = "Cuestionamiento Preventivo PGN / Seguimiento ANI"
        ),
        ForensicCase(
            id = 23,
            number = 23,
            title = "Fonvivienda: dejó sin ejecutar 2 de cada 3 pesos; solo obligó el 33,31% en 2025",
            sector = "Vivienda, Ciudad y Territorio",
            entity = "Fondo Nacional de Vivienda (Fonvivienda)",
            behaviorCode = "C4",
            amountFormatted = "$2,65 Billones apropiados",
            amountNumericBillions = 1.77,
            facts = "De $2,65 billones apropiados para vivienda en 2025, Fonvivienda solo obligó el 33,31% ($882.000M), dejando más de $1,76 billones sin desembolsar efectivamente a los hogares vulnerables, constituyéndose en reservas presupuestales pasivas.",
            details = listOf(
                "66,69% del presupuesto de subsidios de vivienda sin obligar ni pagar.",
                "Deficiencias en administración de patrimonios autónomos fiduciarios.",
                "Caída de más del 50% en iniciaciones de Vivienda de Interés Social (VIS)."
            ),
            citizenImpact = "Miles de familias pobres vieron frustrado el sueño de recibir subsidio para vivienda propia.",
            legalClassification = "Incumplimiento de metas del Plan de Desarrollo e ineficiencia fiscal.",
            controlStatus = "Hallazgo Administrativo CGR con presunta incidencia disciplinaria"
        ),
        ForensicCase(
            id = 24,
            number = 24,
            title = "Déficit proyectado de energía firme del 4,4% y 60% de líneas de transmisión atrasadas",
            sector = "Minas y Energía",
            entity = "Ministerio de Minas y Energía / XM",
            behaviorCode = "C4",
            amountFormatted = "$3 Billones/mes riesgo de costo económico",
            amountNumericBillions = 36.0,
            facts = "Según XM, Colombia enfrenta un déficit de energía firme del 4,4% ante El Niño. De los 4.475 MW esperados para 2026 solo entró el 15,5%, el 60% de proyectos de transmisión está atrasado y se registraron 216 desconexiones por sobrecarga entre abril y julio. Riesgo de apagón con costo del 2% del PIB anual.",
            details = listOf(
                "Déficit del 4,4% en balance de energía firme nacional.",
                "Solo 15,5% de nueva capacidad de generación instalada entró en operación.",
                "Plantas térmicas en riesgo de iliquidez por subsidios y deudas impagas de $2,9 billones."
            ),
            citizenImpact = "Amenaza de racionamientos eléctricos nacionales e incremento del 150% en tarifas.",
            legalClassification = "Omisión en la garantía de la seguridad y soberanía energética nacional.",
            controlStatus = "Alerta de XM y Consejo Nacional de Operación"
        ),
        ForensicCase(
            id = 25,
            number = 25,
            title = "Centros PotencIA: 63 prometidos por $234.399 millones; solo 1 instalado y obras frenadas",
            sector = "Tecnologías de la Información (TIC)",
            entity = "Ministerio de las TIC / Findeter",
            behaviorCode = "C4",
            amountFormatted = "$234.399 Millones",
            amountNumericBillions = 0.234,
            facts = "MinTIC suscribió convenio interadministrativo No. 1872 por $234.399 millones para 63 centros de IA. A abril de 2026 solo se instaló 1 centro y el avance físico real de los demás fue de solo 2,1%, encontrándose paralizadas las obras desde noviembre 2025 por predios no viabilizados ni licencias.",
            details = listOf(
                "62 de 63 centros de IA no construidos y obras totalmente paralizadas.",
                "Avance físico del 2,1% reportado como 17,7% en papel (solo estudios).",
                "$4.000 millones desembolsados en estudios sin obras tangibles."
            ),
            citizenImpact = "Jóvenes y estudiantes de regiones apartadas quedaron sin centros de tecnología e inteligencia artificial.",
            legalClassification = "Falta de planeación, estudios previos deficientes e inejecución contractual.",
            controlStatus = "Seguimiento Permanente CGR desde enero 2026"
        ),
        ForensicCase(
            id = 26,
            number = 26,
            title = "Sentencia T-302 de La Guajira usada para contratar $1,78 billones en 1.085 contratos",
            sector = "Inclusión Social y Reconciliación",
            entity = "ICBF Regional La Guajira",
            behaviorCode = "C5",
            amountFormatted = "$1,78 Billones (1.085 contratos)",
            amountNumericBillions = 1.78,
            facts = "La Sentencia T-302/2017 para proteger a la niñez Wayúu fue usada como sombrilla para pasar de 6 contratos por $463M en 2022 a 332 contratos por $557.000M en 2026 (total $1,78B). PGN advirtió invitaciones cerradas, falta de censo confiable y 102.000 niños en riesgo.",
            details = listOf(
                "1.085 contratos por $1,78 billones con concentración del 94,3% en ICBF Regional.",
                "Ausencia de censo real de beneficiarios y uso de invitaciones cerradas.",
                "Reiteradas alertas de la PGN ignoradas mientras la desnutrición infantil persiste."
            ),
            citizenImpact = "Niños Wayúu siguen sufriendo sed y desnutrición mientras los contratos billonarios no se reflejan.",
            legalClassification = "Contratación sin requisitos legales, direccionamiento e interés indebido (Arts 408 y 409 CP).",
            controlStatus = "Alertas Disciplinarias PGN / Seguimiento Sala Especial Corte Constitucional",
            isTop10 = true,
            top10Rank = 2
        ),
        ForensicCase(
            id = 27,
            number = 27,
            title = "FonIgualdad pagó $140.910 millones a temporal LABORANDO SAS en Estado Crítico CGR",
            sector = "Inclusión Social y Reconciliación",
            entity = "FonIgualdad / MinIgualdad",
            behaviorCode = "C5",
            amountFormatted = "$140.910 Millones",
            amountNumericBillions = 0.141,
            facts = "Contratos EGA-001-2025, 002-2025, 003-2025 y FSB-035-2026 por $140.910M con empresa de servicios temporales LABORANDO SAS sin soportes de que el personal cumpliera la finalidad del fondo. CGR emitió advertencia ordinaria y calificó el caso como 'Estado Crítico'.",
            details = listOf(
                "$140.910 millones en nóminas temporales sin entregables ni relación con el objeto misional.",
                "Denuncias de presunto uso clientelista en temporada electoral.",
                "Calificación oficial de la CGR en rango máximo de gravedad: 'Estado Crítico'."
            ),
            citizenImpact = "Recursos de equidad social desviados a estructuras de personal temporal sin impacto comunitario.",
            legalClassification = "Peculado por apropiación y celebración indebida de contratos.",
            controlStatus = "Advertencia de Estado Crítico CGR / Indagación PGN",
            isTop10 = true,
            top10Rank = 6
        ),
        ForensicCase(
            id = 28,
            number = 28,
            title = "Flores, sahumerios y frutas: 1% de contrapartida en convenio DPS Shaquiñán de $33.000M",
            sector = "Inclusión Social y Reconciliación",
            entity = "Departamento para la Prosperidad Social (DPS)",
            behaviorCode = "C5",
            amountFormatted = "$33.000 Millones",
            amountNumericBillions = 0.033,
            facts = "Convenio Interadministrativo 350 de 2025 con Asociación Shaquiñán por $33.000 millones donde la contrapartida en especie fue de solo $336 millones (0,99%): $90M en armonizaciones, $108,9M en insumos rituales (frutas, sahumerios), sin avalúo técnico. 4.080 hogares indígenas esperando semillas.",
            details = listOf(
                "Entrega directa de $33.000 millones eludiendo licitación pública.",
                "Contrapartida irrisoria del 1% valorada en frutas y sahumerios sin respaldo técnico.",
                "4.080 familias de Vichada, Guaviare, Putumayo y Chocó sin insumos desde 2025."
            ),
            citizenImpact = "Comunidades indígenas desatendidas perdiendo ciclos agrícolas por falta de semillas prometidas.",
            legalClassification = "Contrato sin cumplimiento de requisitos legales (Art. 408 CP) y desviación de recursos.",
            controlStatus = "Denuncia en Empalme / Traslado a Entes de Control"
        ),
        ForensicCase(
            id = 29,
            number = 29,
            title = "FFIE: intento de comprometer cerca de $7 billones sin proceso competitivo",
            sector = "Educación",
            entity = "Ministerio de Educación / PA-FFIE",
            behaviorCode = "C5",
            amountFormatted = "Cerca de $7 Billones",
            amountNumericBillions = 7.0,
            facts = "El MinEducación adelantó actuaciones para comprometer cerca de $7 billones antes de finalizar el gobierno para la operación del Patrimonio Autónomo del FFIE bajo un esquema no competitivo. El proceso fue reportado y suspendido por intervención de la CGR.",
            details = listOf(
                "Intento de amarrar $7 billones de infraestructura escolar a última hora.",
                "Esquema sin pluralidad de oferentes ni licitación pública reglada.",
                "Suspensión lograda oportunamente durante el proceso de empalme."
            ),
            citizenImpact = "Se evitó el amarre de billones que hubieran bloqueado la construcción transparente de colegios.",
            legalClassification = "Infracción a principios de contratación estatal y selección objetiva.",
            controlStatus = "Proceso Suspendido tras reporte a CGR"
        ),
        ForensicCase(
            id = 30,
            number = 30,
            title = "$1,69 billones comprometidos hasta 2036 en programa PTAFI 3.0 sin soporte técnico",
            sector = "Educación",
            entity = "Ministerio de Educación Nacional",
            behaviorCode = "C5",
            amountFormatted = "$1,69 Billones (hasta 2036)",
            amountNumericBillions = 1.69,
            facts = "Estructuración de contratación por $1,69 billones en 5 lotes para el Plan Nacional de Formación Integral y PTAFI 3.0 con vigencias futuras por más de una década (hasta 2036), atando presupuestos de gobiernos venideros con modelos de cobertura y costos sin validación sólida.",
            details = listOf(
                "Compromiso de vigencias futuras durante 10,5 años que compromete 1,16M de alumnos.",
                "Falta de sustentación de pluralidad real de oferentes y sostenibilidad.",
                "Reducción del margen de maniobra educativa del Estado por 10 años."
            ),
            citizenImpact = "Presupuestos escolares hipotecados a 10 años limitando reformas de calidad.",
            legalClassification = "Compromiso irregular de vigencias futuras excepcionales sin suficiente justificación.",
            controlStatus = "Revisión Sectorial / Alerta Fiscal"
        ),
        ForensicCase(
            id = 31,
            number = 31,
            title = "OCAD Paz: Sesión 92 aprobó $2,1 billones y concentró 40% en 8 empresas mixtas",
            sector = "Planeación",
            entity = "DNP / OCAD Paz",
            behaviorCode = "C5",
            amountFormatted = "$2,1 Billones",
            amountNumericBillions = 2.1,
            facts = "El 17 de julio de 2026, la sesión No. 92 del OCAD Paz aprobó 98 proyectos por $1,7 billones (Asignación Paz) y 57 por $404 mil millones (Incentivo Producción). El 40% de los proyectos se concentró en 8 empresas públicas y sociedades de economía mixta recurrentes.",
            details = listOf(
                "Aprobación 'express' de 155 proyectos por $2,1 billones en una sola jornada.",
                "40% de ejecución concentrada en 8 entidades mixtas seleccionadas a dedo.",
                "Riesgo de desvío de recursos destinados a víctimas y municipios PDET."
            ),
            citizenImpact = "Recursos para la paz y reparación de víctimas capturados por intermediarios corporativos.",
            legalClassification = "Desviación de recursos de inversión y direccionamiento de ejecutores.",
            controlStatus = "Revisión Forense en Empalme"
        ),
        ForensicCase(
            id = 32,
            number = 32,
            title = "MinAmbiente: $474.129M en regalías entregados saltando el orden de puntaje; $43.435M a AREMCA",
            sector = "Ambiente y Desarrollo Sostenible",
            entity = "Ministerio de Ambiente y Desarrollo Sostenible",
            behaviorCode = "C5",
            amountFormatted = "$474.129 Millones",
            amountNumericBillions = 0.474,
            facts = "MinAmbiente comprometió $474.129M del SGR en 25 proyectos ambientales en 2025 violando el orden descendente de calificación en 3 convocatorias. Se asignaron $43.435 millones a AREMCA (empresa con investigación penal activa) mediante resoluciones firmadas por viceministra y ministra encargada.",
            details = listOf(
                "Ignoraron proyectos de comunidades indígenas y alcaldías con puntajes máximos.",
                "Financiaron proyectos de menor calificación violando el reglamento de elegibles.",
                "$43.435 millones asignados a AREMCA con proceso penal abierto en la Fiscalía."
            ),
            citizenImpact = "Pérdida de recursos para protección de fuentes hídricas y páramos en el Cesar.",
            legalClassification = "Prevaricato por acción (Art. 413 CP) y contrato sin requisitos legales.",
            controlStatus = "Denuncia y Queja Disciplinaria PGN contra exministras"
        ),
        ForensicCase(
            id = 33,
            number = 33,
            title = "MinCultura: 20 proveedores (0,7% del total) concentran 48,5% del valor contratado ($998.594M)",
            sector = "Cultura",
            entity = "Ministerio de Cultura",
            behaviorCode = "C5",
            amountFormatted = "$998.594 Millones",
            amountNumericBillions = 0.998,
            facts = "Entre 2022 y 2026 se contrataron 2.747 proveedores en MinCultura por $2,05 billones. Apenas 20 contratistas acapararon el 48,5% ($998.594M). Los 3 mayores (Consorcio H.M.I., Fondo Mixto Boyacá y Corpoelite) suman más de $348.000 millones.",
            details = listOf(
                "Concentración atípica del gasto en un club cerrado del 0,7% de proveedores.",
                "Dependencia de operadores únicos para Museo Nacional, Biblioteca y Música.",
                "Falta de auditoría a entregables de contratos de alta cuantía."
            ),
            citizenImpact = "Artistas independientes y gestores de base excluidos del presupuesto cultural.",
            legalClassification = "Restricción a la competencia y concentración indebida del erario.",
            controlStatus = "Propuesta de Auditoría de Desempeño CGR"
        ),
        ForensicCase(
            id = 34,
            number = 34,
            title = "MinCultura: $353.878 millones en 107 contratos con universidades, 93,4% a dedo sin entregables",
            sector = "Cultura",
            entity = "Ministerio de Cultura / Universidades Públicas",
            behaviorCode = "C5",
            amountFormatted = "$353.878 Millones",
            amountNumericBillions = 0.354,
            facts = "107 contratos suscritos con universidades públicas regionales (U. de Antioquia, UPTC, Unicauca, U. de Caldas, UIS) para formación artística en zonas PDET. El 93,4% fue contratación directa interadministrativa sin comparación de ofertas y con 62% ya pagado sin informes de supervisión disponibles.",
            details = listOf(
                "101 de 107 contratos (94,4%) adjudicados a dedo sin concurso.",
                "Sin evidencia de entregables, productos artísticos ni supervisión verificable.",
                "U. de Antioquia: 2 contratos por $45.206 millones bajo un único supervisor."
            ),
            citizenImpact = "Recursos de paz para formación cultural de jóvenes sin trazabilidad ni impacto demostrado.",
            legalClassification = "Falta a los principios de concurrencia, transparencia y control contractual.",
            controlStatus = "Hallazgo Forense de Empalme / Auditoría CGR requerida"
        ),
        ForensicCase(
            id = 35,
            number = 35,
            title = "Fondos Mixtos de Boyacá, Nariño y Valle canalizan $168.827M en contratación 100% directa",
            sector = "Cultura",
            entity = "Ministerio de Cultura / Fondos Mixtos",
            behaviorCode = "C5",
            amountFormatted = "$168.827 Millones",
            amountNumericBillions = 0.168,
            facts = "29 contratos por $168.827 millones otorgados de forma 100% directa a 3 Fondos Mixtos (Boyacá $101.822M, Nariño $43.304M, Valle $23.701M) para administrar convocatorias y estímulos nacionales, eludiendo la ley de contratación pública.",
            details = listOf(
                "Triangulación de recursos nacionales mediante entidades mixtas departamentales.",
                "Desnaturalización del sistema de estímulos con baja trazabilidad.",
                "Presuntos fines de dispersión de gasto en época preelectoral."
            ),
            citizenImpact = "Opacidad en la asignación de becas y estímulos a gestores culturales del país.",
            legalClassification = "Intermediación indebida y elusión de procesos licitatorios ordinarios.",
            controlStatus = "Revisión Transversal en Empalme"
        ),
        ForensicCase(
            id = 36,
            number = 36,
            title = "FONTUR demandado por $257.561M y solo provisiona $19.228M; 83 embarcaderos botados",
            sector = "Comercio, Industria y Turismo",
            entity = "Fondo Nacional del Turismo (FONTUR)",
            behaviorCode = "C6",
            amountFormatted = "$257.561 Millones demandados",
            amountNumericBillions = 0.257,
            facts = "FONTUR opera sin gerente en propiedad, con 354 negocios sin liquidar (solo 13% liquidados). Enfrenta 93 demandas por $257.561 millones pero solo provisionó $19.228 millones (descalce de $238.000M). Se contrataron y pagaron 88 embarcaderos y 83 quedaron guardados y botados sin instalar ($23.006M detrimento).",
            details = listOf(
                "Descalce de provisiones de más de $238.000 millones ante 93 demandas activas.",
                "83 embarcaderos fluviales pagados al 100% y jamás instalados.",
                "Contratación de infraestructura turística cayó 94% mientras se pagaba $54 en promoción por cada peso de obra."
            ),
            citizenImpact = "Municipios ribereños sin muelles fluviales y erario expuesto a condenas millonarias.",
            legalClassification = "Detrimento patrimonial ($23.006M) y omisión en gestión del riesgo legal.",
            controlStatus = "Incidencia Fiscal CGR / Queja Disciplinaria PGN"
        ),
        ForensicCase(
            id = 37,
            number = 37,
            title = "Inseguridad jurídica en ANI: tribunales arbitrales subieron de 17 a 48 y reclamos a ~$20 billones",
            sector = "Transporte e Infraestructura",
            entity = "Agencia Nacional de Infraestructura (ANI)",
            behaviorCode = "C6",
            amountFormatted = "Reclamaciones por ~$20 Billones",
            amountNumericBillions = 20.0,
            facts = "Entre 2022 y 2026 los tribunales de arbitramento contra la ANI aumentaron 182% (de 17 a 48 tribunales) y las pretensiones saltaron de $9 billones a cerca de $20 billones. Provocado por decisiones unilaterales como congelamiento de peajes e impago de vigencias futuras.",
            details = listOf(
                "48 litigios arbitrales activos por cerca de $20 billones contra el Estado.",
                "Congelamiento de peajes sin sustento fiscal que alteró el equilibrio contractual.",
                "Pérdida de confianza inversionista y encarecimiento de proyectos viales."
            ),
            citizenImpact = "El Estado tendrá que pagar billones en indemnizaciones en lugar de construir nuevas carreteras.",
            legalClassification = "Ruptura del equilibrio económico de contratos y generación de daño antijurídico.",
            controlStatus = "Seguimiento ANDJE / Litigios Arbitrales Nacionales e Internacionales"
        ),
        ForensicCase(
            id = 38,
            number = 38,
            title = "Contrato de pasaportes con Portugal (€255M) en el limbo: investigación y demanda de nulidad",
            sector = "Interior y Gobierno",
            entity = "Imprenta Nacional / Cancillería / INCM Portugal",
            behaviorCode = "C6",
            amountFormatted = "€255 Millones a 10 años",
            amountNumericBillions = 1.15,
            facts = "Convenio interadministrativo directo por €255 millones a 10 años suscrito por Imprenta Nacional con la Casa de la Moneda de Portugal a €17/libreta. Decreto 1099/2025 que creó el monopolio está demandado ante Consejo de Estado e investigado por PGN por presunto ingreso de libretas de origen no pactado.",
            details = listOf(
                "Contrato a 10 años amarrado mediante decreto demandado por nulidad simple.",
                "Riesgo de anulación judicial sin esquema de contingencia para emisión de pasaportes.",
                "Falta de garantías sobre custodia de datos biométricos ciudadanos."
            ),
            citizenImpact = "Millones de colombianos expuestos a suspensión en expedición de pasaportes y cédulas.",
            legalClassification = "Abuso de contratación directa y extralimitación de funciones reglamentarias.",
            controlStatus = "Investigación Disciplinaria PGN / Demanda en Consejo de Estado"
        ),
        ForensicCase(
            id = 39,
            number = 39,
            title = "FINDETER prestó $328.000M a AIR-E en quiebra y cartera improductiva saltó a $367.256M",
            sector = "Hacienda y Crédito Público",
            entity = "FINDETER / AIR-E S.A.S. E.S.P.",
            behaviorCode = "C6",
            amountFormatted = "$328.000 Millones",
            amountNumericBillions = 0.328,
            facts = "FINDETER otorgó créditos directos a AIR-E por $328.000 millones (nov-2023 $280.000M y abr-2024 $48.000M) con garantías deficientes (cobertura de solo $150.000M compartida). AIR-E entró en intervención y liquidación en 2026. La cartera improductiva de Findeter saltó de $2.119M a $367.256M.",
            details = listOf(
                "Préstamo multimillonario a empresa con causal de insolvencia inminente.",
                "Cobertura de garantías de solo 0,84x: alta probabilidad de pérdida total.",
                "La cartera comercial improductiva de Findeter se multiplicó por 173 en un año."
            ),
            citizenImpact = "Pérdida de recursos de banca pública que terminarán pagando los contribuyentes.",
            legalClassification = "Operación de crédito riesgosa, presunto favorecimiento y detrimento patrimonial.",
            controlStatus = "Alerta de Riesgo Crediticio / Intervención SSPD"
        ),
        ForensicCase(
            id = 40,
            number = 40,
            title = "MinTrabajo reglamentó por decreto lo que el Congreso negó en la reforma laboral",
            sector = "Trabajo",
            entity = "Ministerio del Trabajo",
            behaviorCode = "C6",
            amountFormatted = "3 Decretos demandables (234, 720 y 581 de 2026)",
            amountNumericBillions = 0.5,
            facts = "MinTrabajo expidió Decretos 234, 720 y 581 de 2026 regulando negociación colectiva por niveles, medidas preventivas y tercerización laboral, materias expresamente descartadas por el Congreso en la Ley 2466 de 2025, incurriendo en exceso de potestad reglamentaria y alta litigiosidad contenciosa.",
            details = listOf(
                "Suplantación de facultades legislativas exclusivas del Congreso de la República.",
                "Decretos vulnerables a demandas de nulidad y suspensiones provisionales.",
                "Inseguridad jurídica para el empleo formal en un país con 55,7% de informalidad."
            ),
            citizenImpact = "Incertidumbre laboral que frena la contratación formal y genera litigios colectivos.",
            legalClassification = "Exceso de potestad reglamentaria y violación a la reserva legal (Art. 189 num 11 CP).",
            controlStatus = "Demandas ante Jurisdicción Contencioso Administrativa"
        )
    )
}
