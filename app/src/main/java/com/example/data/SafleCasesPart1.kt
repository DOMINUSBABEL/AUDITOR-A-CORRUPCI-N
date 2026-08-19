package com.example.data

import com.example.model.ForensicCase

object SafleCasesPart1 {
    val cases = listOf(
        ForensicCase(
            id = 1,
            number = 1,
            title = "Fondo Mujer: siete programas sin iniciar y solo 0,3% ejecutado de $55.142 millones",
            sector = "Presidencia de la República",
            entity = "Fondo Mujer Libre y Productiva",
            behaviorCode = "C1",
            amountFormatted = "$55.142 Millones",
            amountNumericBillions = 0.055,
            facts = "Al 1º de julio de 2026, el Fondo Mujer Libre y Productiva había ejecutado cerca de $172 millones de los $55.142 millones adicionados mediante otrosíes 7 y 8 (aprox. 0,3%). Cuatro procesos licitatorios se cancelaron o declararon desiertos e intervinieron procesos de mérito con 422 postulaciones.",
            details = listOf(
                "Incapacidad contractual sistémica: 4 procesos de selección cancelados o desiertos.",
                "Intervención del despacho vicepresidencial sobre selección de personal técnico.",
                "Programas emblemáticos 'Hiladoras de autonomía' y 'Territorios vicheros' en 0% de ejecución."
            ),
            citizenImpact = "Mujeres emprendedoras afrodescendientes e indígenas quedaron sin apoyos productivos.",
            legalClassification = "Falta a los principios de eficacia, planeación y transparencia administrativa.",
            controlStatus = "Reporte en Empalme / Traslado a Organismos de Control"
        ),
        ForensicCase(
            id = 2,
            number = 2,
            title = "$2,2 billones sin rigor técnico: compromiso con infraestructura hospitalaria",
            sector = "Salud y Protección Social",
            entity = "Ministerio de Salud y Protección Social",
            behaviorCode = "C1",
            amountFormatted = "$2,2 Billones",
            amountNumericBillions = 2.2,
            facts = "El 29 de diciembre de 2025, a tres días de cerrar la vigencia, MinSalud viabilizó y asignó más de $2,2 billones para 60 proyectos hospitalarios sin estudios de conveniencia, diseños definitivos ni presupuestos. Solo 28 presentaron soportes a junio 2026, dejando $1,3 billones en alto riesgo.",
            details = listOf(
                "Asignaciones de última hora sin diseños ni licencias.",
                "Legalización precaria de giros: solo 28,3% legalizado en sistema de información.",
                "Más de $1,3 billones comprometidos sin garantía de ejecución u operación."
            ),
            citizenImpact = "Hospitales sin construir ni operar mientras persisten deudas con EPS e IPS y escasez de medicamentos.",
            legalClassification = "Presunto detrimento patrimonial e infracción a normas de contratación pública (Ley 80/93).",
            controlStatus = "Observación de Control / Auditoría Especial CGR"
        ),
        ForensicCase(
            id = 3,
            number = 3,
            title = "Rebaja de requisitos de formación y experiencia para cargos de alta dirección",
            sector = "Función Pública",
            entity = "DAFP / Cancillería / UNP / Superintendencias",
            behaviorCode = "C1",
            amountFormatted = "$83.742 Millones en contratos",
            amountNumericBillions = 0.084,
            facts = "Modificaciones normativas flexibilizaron requisitos eliminando idiomas para servicio exterior (Res. 10142/2025) y rebajando perfil para Superintendentes (Dto 0226/2026) y Oficiales de Protección UNP (Dto 0670/2026 que afectó a 6.310 cargos).",
            details = listOf(
                "Cancillería: 785 contratos suscritos antes de Ley de Garantías con requisitos flexibilizados.",
                "Anulación por Consejo de Estado de nombramiento de embajador sin título universitario.",
                "6.310 cargos de protección en UNP sin acreditación técnica rigurosa."
            ),
            citizenImpact = "Improvisación en puestos clave de seguridad, relaciones exteriores y control financiero.",
            legalClassification = "Violación al régimen de mérito y carrera administrativa (Ley 909/2004, D.L. 274/2000).",
            controlStatus = "Sentencia Consejo de Estado / Actuaciones PGN"
        ),
        ForensicCase(
            id = 4,
            number = 4,
            title = "UPME aplazó la planeación de la expansión eléctrica del país",
            sector = "Minas y Energía",
            entity = "Unidad de Planeación Minero Energética (UPME)",
            behaviorCode = "C1",
            amountFormatted = "8.000 MW en proyectos estancados",
            amountNumericBillions = 1.5,
            facts = "La UPME retrasó la planeación estructural de expansión de generación y transmisión eléctrica, dedicando capacidad a procesos de asignación de capacidad de conexión con 8.000 MW que no se materializaron, elevando controversias jurídicas.",
            details = listOf(
                "8.000 MW asignados sin entrada efectiva al Sistema Interconectado Nacional.",
                "Dos años de demora en asignaciones por limitaciones de red no resueltas.",
                "Falta de nueva infraestructura de transmisión ante demanda creciente (8,8% anual)."
            ),
            citizenImpact = "Riesgo inminente de racionamiento y sobrecostos energéticos para la industria y hogares.",
            legalClassification = "Falla del deber funcional y negligencia en planeación estratégica sectorial.",
            controlStatus = "Alerta Sectorial / Informe Forense"
        ),
        ForensicCase(
            id = 5,
            number = 5,
            title = "DIAN paralizada: $310 mil millones en contratos tecnológicos fallidos hasta 2028",
            sector = "Hacienda y Crédito Público",
            entity = "Fondo DIAN / DIAN",
            behaviorCode = "C2",
            amountFormatted = "$310.000 Millones",
            amountNumericBillions = 0.31,
            facts = "Suscripción de contratos por software aduanero (USD 29M) y software tributario (USD 45M) con graves falencias desde su estructuración. Se sumó el Plan de Modernización Tecnológica con $333.853 millones ejecutados al 95% en papel sin modernizar los sistemas misionales.",
            details = listOf(
                "Contratos tecnológicos atados hasta 2028 sin operatividad.",
                "Caídas en sistemas de recaudación y trabas en comercio exterior.",
                "Contrato de arrendamiento de 3.064 puestos de trabajo con daño patrimonial de $17.287M."
            ),
            citizenImpact = "Trabas en trámites tributarios, retrasos en devoluciones y desprotección contra evasores.",
            legalClassification = "Contrato sin cumplimiento de requisitos legales (Art. 408 CP), detrimento fiscal (Ley 610/2000).",
            controlStatus = "Auditoría CGR / Indagación PGN",
            isTop10 = true,
            top10Rank = 10
        ),
        ForensicCase(
            id = 6,
            number = 6,
            title = "Escudo Antidrones: compra de $6,3 billones con alertas de estructuración",
            sector = "Defensa Nacional",
            entity = "Ministerio de Defensa / CODALTEC",
            behaviorCode = "C2",
            amountFormatted = "$6,3 Billones",
            amountNumericBillions = 6.3,
            facts = "Proyecto de más de $6,3 billones para el Escudo Nacional Antidrones avanzó con cuestionamientos por reducción de oferentes, conflictos de interés y pruebas de campo donde equipos detectaban drones solo a 300-430m cuando el requisito era mínimo 2 km.",
            details = listOf(
                "9.000 intentos de ataques con drones de GAO en 2025 y 382 ataques registrados.",
                "Fallas graves de detección, georreferenciación e inhibición en pruebas periciales.",
                "Riesgo operacional crítico para tropas e instalaciones militares."
            ),
            citizenImpact = "Soldados y comunidades expuestos a ataques de drones artillados sin protección efectiva.",
            legalClassification = "Falta gravísima en contratación pública, presunto interés indebido (Art. 409 CP).",
            controlStatus = "Control de Advertencia CGR / Denuncia Penal FGN",
            isTop10 = true,
            top10Rank = 4
        ),
        ForensicCase(
            id = 7,
            number = 7,
            title = "Riesgo de apagón digital en el Estado: SIGEP II, FURAG y SUIT al borde del colapso",
            sector = "Función Pública",
            entity = "Departamento Administrativo de la Función Pública (DAFP)",
            behaviorCode = "C2",
            amountFormatted = "1,3M de hojas de vida y 71.000 trámites en riesgo",
            amountNumericBillions = 0.25,
            facts = "Plataformas transversales del Estado sufren caídas recurrentes. El SIGEP II (1,3M de servidores) colapsa, FURAG opera con datos autorreportados sin contrastar en 305 entidades nacionales y 6.099 territoriales, y el SUIT tiene 71.000 trámites frenados.",
            details = listOf(
                "Fallas de estabilidad e interoperabilidad en plataformas del empleo público.",
                "Opacidad en control patrimonial y declaraciones de bienes de altos funcionarios.",
                "Dependencia crítica de proveedores externos sin plan de contingencia."
            ),
            citizenImpact = "Imposibilidad ciudadana de fiscalizar nóminas públicas y parálisis de trámites públicos.",
            legalClassification = "Incumplimiento de deberes de custodia y administración de sistemas estatales.",
            controlStatus = "Reporte Metodológico de Empalme"
        ),
        ForensicCase(
            id = 8,
            number = 8,
            title = "El engaño de la reforma agraria: tierras sin títulos y $979.003 millones pagados",
            sector = "Agricultura y Desarrollo Rural",
            entity = "Agencia Nacional de Tierras (ANT) / SAE",
            behaviorCode = "C3",
            amountFormatted = "$979.003 Millones",
            amountNumericBillions = 0.979,
            facts = "De 351.463 ha entregadas por el Fondo de Tierras, solo 98.148 (7% de la meta) tienen título registrado ante Instrumentos Públicos; 206.273 ha fueron entregadas provisionalmente. La ANT pagó $979.003M por 537 predios SAE, pero al 22 de junio de 2026 solo 3 tenían escritura a favor de la Nación.",
            details = listOf(
                "351.463 hectáreas con entregas provisionales y sin seguridad jurídica.",
                "537 predios pagados a SAE con solo 3 escriturados a la Nación.",
                "Riesgo masivo de demandas de restitución y despojo de campesinos."
            ),
            citizenImpact = "Campesinos con actas provisionales sin poder heredar, vender ni acceder a créditos bancarios.",
            legalClassification = "Peculado por apropiación (Art. 397 CP), Falsedad ideológica (Art. 286 CP).",
            controlStatus = "Denuncia Penal FGN / Hallazgo Fiscal CGR",
            isTop10 = true,
            top10Rank = 7
        ),
        ForensicCase(
            id = 9,
            number = 9,
            title = "Bomba de tiempo fiscal: deuda TES al 100% y $113 billones en fiducias",
            sector = "Hacienda y Crédito Público",
            entity = "Ministerio de Hacienda / Dirección de Crédito Público",
            behaviorCode = "C3",
            amountFormatted = "$113 Billones en encargos fiduciarios",
            amountNumericBillions = 113.0,
            facts = "El MinHacienda elevó el límite de adjudicación por emisión de TES del 50% al 100%, concentrando deuda pública a tasas históricas del 13% al 15% con vencimientos acumulados en 2026, 2029 y 2030. Además, $113 billones en encargos fiduciarios sobreestiman la ejecución presupuestal frente a caja real.",
            details = listOf(
                "Adjudicación de TES al 100% concentrada en pocos agentes financieros.",
                "Tasas récord de colocación (13%-15%) duplicando el costo de servicio de la deuda.",
                "$113 billones en fiducias aparentando ejecución presupuestal sin gasto real de caja."
            ),
            citizenImpact = "Mayor carga tributaria para los colombianos y recortes en inversión social futura.",
            legalClassification = "Detrimento patrimonial, falta al principio de sostenibilidad fiscal y transparencia contable.",
            controlStatus = "Auditoría CGR remitida a PGN",
            isTop10 = true,
            top10Rank = 10
        ),
        ForensicCase(
            id = 10,
            number = 10,
            title = "$5,8 billones en 11.245 contratos sin liquidar en MinCIT y 8.483 CPS sin ID",
            sector = "Comercio, Industria y Turismo",
            entity = "Ministerio de Comercio, Industria y Turismo",
            behaviorCode = "C3",
            amountFormatted = "$5,81 Billones",
            amountNumericBillions = 5.81,
            facts = "11.245 contratos suscritos entre 2022 y 2026 suman $5,81 billones sin liquidar ($4,05 billones en el Ministerio). En 8.483 contratos de prestación de servicios por $766.813M el registro público de SECOP no incorporó la identificación del contratista. Cuentas no fenecidas por CGR.",
            details = listOf(
                "11.245 contratos sin liquidación con riesgo de pérdida de competencia legal.",
                "8.483 contratos por $766.813M con contratistas anónimos sin cédula en SECOP.",
                "8 hallazgos fiscales por $119.725M en el sector MinCIT."
            ),
            citizenImpact = "Opacidad absoluta que impide verificar inhabilidades, conflictos de interés y desvío de recursos.",
            legalClassification = "Falsedad documental, celebración indebida de contratos y falta gravísima de transparencia.",
            controlStatus = "8 Hallazgos Fiscales CGR / Revisión Forense"
        ),
        ForensicCase(
            id = 11,
            number = 11,
            title = "$6,8 billones a ciegas: Equipos Básicos en Salud sin evaluación de resultados",
            sector = "Salud y Protección Social",
            entity = "Ministerio de Salud y Protección Social / ESEs",
            behaviorCode = "C3",
            amountFormatted = "$6,8 Billones",
            amountNumericBillions = 6.8,
            facts = "Entre 2022 y junio de 2026 se asignaron más de $6,8 billones a Equipos Básicos de Salud en todo el país sin que la Superintendencia Nacional de Salud se haya pronunciado sobre su ejecución y con nula evaluación de impacto epidemiológico.",
            details = listOf(
                "$6,8 billones girados sin indicadores de impacto clínico verificables.",
                "Ejecución a junio 2026 de solo el 29% con baja legalización contable.",
                "Persistencia de crisis en mortalidad materna, infantil y acceso a medicamentos."
            ),
            citizenImpact = "El Estado gastó miles de millones sin mejorar el acceso efectivo de salud de las comunidades rurales.",
            legalClassification = "Desviación de recursos de la salud, ineficiencia en el gasto y falta de control administrativo.",
            controlStatus = "Informe de Control de Advertencia CGR"
        ),
        ForensicCase(
            id = 12,
            number = 12,
            title = "Contratos de MinVivienda sin informes de ejecución, supervisión ni pagos en SECOP",
            sector = "Vivienda, Ciudad y Territorio",
            entity = "Ministerio de Vivienda, Ciudad y Territorio",
            behaviorCode = "C3",
            amountFormatted = "Muestra de contratos vigencia 2025",
            amountNumericBillions = 0.45,
            facts = "Auditoría financiera de la CGR a la vigencia 2025 evidenció contratos del Ministerio de Vivienda que carecían de informes de ejecución, informes de supervisión y soportes de pago en el SECOP, vulnerando principios de publicidad y transparencia.",
            details = listOf(
                "Omisión sistemática de publicación de soportes contractuales obligatorios.",
                "Vulneración del derecho al control social sobre fondos de agua y vivienda.",
                "Configuración de hallazgo administrativo con presunta incidencia disciplinaria."
            ),
            citizenImpact = "Comunidades no pueden fiscalizar el destino de los recursos para acueductos y vivienda.",
            legalClassification = "Falta disciplinaria gravísima por infracción del principio de publicidad (Ley 1952/2019).",
            controlStatus = "Hallazgo Disciplinario CGR"
        ),
        ForensicCase(
            id = 13,
            number = 13,
            title = "RTVC duplicó contratos: adiciones de hasta 119% y 230 contratos de última hora",
            sector = "Tecnologías de la Información (TIC)",
            entity = "Radio Televisión Nacional de Colombia (RTVC)",
            behaviorCode = "C3",
            amountFormatted = "$11.665 Millones en 6 días",
            amountNumericBillions = 0.085,
            facts = "Observación Administrativa No. 12 de CGR detectó adiciones que superaron ampliamente el 50% del valor inicial (caso extremo: interventoría que subió 119,73% de $2.342M a $5.146M). Además, entre el 1 y 6 de agosto de 2026 se firmaron 230 contratos nuevos por $11.665M.",
            details = listOf(
                "Adiciones superiores al 100% pactadas semanas después de la adjudicación inicial.",
                "Discrepancia contable de $5.839 millones entre SECOP y la matriz interna de RTVC.",
                "230 contratos firmados a personas naturales en los últimos 6 días de mandato."
            ),
            citizenImpact = "Uso de la radio y televisión pública para contrataciones de última hora sin concurrencia.",
            legalClassification = "Presunto fraccionamiento, elusión de licitación y falta disciplinaria.",
            controlStatus = "Observación No. 12 CGR con incidencia disciplinaria"
        ),
        ForensicCase(
            id = 14,
            number = 14,
            title = "UNGRD: solo 4,3% ejecutado de $15,3 billones y $240.766M sin reintegrar",
            sector = "Presidencia de la República",
            entity = "Unidad Nacional para la Gestión del Riesgo de Desastres (UNGRD)",
            behaviorCode = "C4",
            amountFormatted = "$15,3 Billones",
            amountNumericBillions = 15.3,
            facts = "La UNGRD acumuló una ejecución de apenas 4,3% de su apropiación ($15,3 billones, 82,8% del sector Presidencia). A junio de 2026 su ejecución anual fue de solo 0,2%. Mantiene $240.766 millones pendientes de reintegro de convenios vencidos y $223.988 millones en hallazgos en el Caribe.",
            details = listOf(
                "Ejecución mínima histórica: 0,2% en primer semestre de 2026.",
                "$240.766 millones de convenios vencidos con IGAC y MinVivienda sin reintegrar.",
                "La Mojana: ejecutado solo 0,82% de $568.453 millones asignados para mitigación.",
                "Decreto de $4 billones suspendido por el Consejo de Estado el 29 de julio de 2026."
            ),
            citizenImpact = "Millones de familias vulnerables inundadas en La Mojana y sin agua en La Guajira ante El Niño.",
            legalClassification = "Peculado por apropiación, celebración indebida de contratos y prevaricato.",
            controlStatus = "Cuentas no fenecidas por CGR / Decreto suspendido por Consejo de Estado",
            isTop10 = true,
            top10Rank = 1
        ),
        ForensicCase(
            id = 15,
            number = 15,
            title = "FOMAG: 61 hallazgos por $548.120 millones y pensiones con 7 años de demora",
            sector = "Educación",
            entity = "Fondo Nacional de Prestaciones Sociales del Magisterio (FOMAG)",
            behaviorCode = "C4",
            amountFormatted = "$548.120 Millones",
            amountNumericBillions = 1.748,
            facts = "La CGR estructuró 61 hallazgos (23 fiscales por $548.120M, 54 disciplinarios, 4 penales). 10 contratos de transacción por $1,2 billones suscritos sin aprobación del Consejo Directivo. El 75% de pensiones de jubilación se pagaron tarde (hasta 7 años) y el nuevo modelo de salud de 800.000 docentes colapsó.",
            details = listOf(
                "61 hallazgos de Contraloría: $548.120M en daño fiscal comprobado.",
                "10 transacciones por $1,2 billones sin aval del Consejo Directivo.",
                "7.271 solicitudes pensionales represadas con mora de hasta 7 años.",
                "Crisis en entrega de medicamentos y asignación de citas a maestros."
            ),
            citizenImpact = "Más de 800.000 maestros y familiares desatendidos en salud y pensiones.",
            legalClassification = "Prevaricato, contrato sin requisitos legales y daño fiscal con sanciones moratorias.",
            controlStatus = "Hallazgos Penales y Fiscales CGR / Vigilancia PGN",
            isTop10 = true,
            top10Rank = 9
        ),
        ForensicCase(
            id = 16,
            number = 16,
            title = "Transporte: ejecución de inversión cayó del 76,5% al 37,3% y rezago vial de 29.000 km",
            sector = "Transporte e Infraestructura",
            entity = "Ministerio de Transporte / INVÍAS / Aerocivil",
            behaviorCode = "C4",
            amountFormatted = "$7,6 Billones sin ejecutar",
            amountNumericBillions = 7.6,
            facts = "La ejecución de inversión cayó del 76,5% en 2023 al 37,3% en 2025 (9,8% a mayo 2026), dejando más de $7,6 billones sin traducir en obras. Caminos Comunitarios para la Paz ejecutó solo 12,35% de la meta (4.087 km de 33.102 km) y aeródromos ASAES tuvieron avance físico menor al 2%.",
            details = listOf(
                "$7,6 billones sin ejecutar en 2025 en carreteras e infraestructura.",
                "Caminos Comunitarios: 2.354 convenios suscritos ($714.000M) con solo 12,35% construido.",
                "8 de 14 aeródromos priorizados sin contrato activo en el Pacífico y Amazonía."
            ),
            citizenImpact = "Campesinos incomunicados sin vías para sacar cosechas y regiones aisladas sin vuelos.",
            legalClassification = "Ineficacia en la gestión del gasto y mora en obligaciones contractuales.",
            controlStatus = "Auditoría de Desempeño CGR"
        ),
        ForensicCase(
            id = 17,
            number = 17,
            title = "MinCiencias: $3,8 billones de regalías congelados; 1 proyecto aprobado de 407",
            sector = "Ciencia, Tecnología e Innovación",
            entity = "Ministerio de Ciencia, Tecnología e Innovación",
            behaviorCode = "C4",
            amountFormatted = "$3,8 Billones",
            amountNumericBillions = 3.8,
            facts = "En 2026 se radicaron 407 proyectos de CTeI de las regiones por $3,8 billones y se aprobó solo 1 (Convocatoria 46 por $630.000M con hallazgos de PGN). El OCAD rotó de secretaría técnica 9 veces en el cuatrienio y se acumularon deudas con pares evaluadores.",
            details = listOf(
                "406 de 407 proyectos regionales de ciencia represados o en riesgo de vencimiento.",
                "Convocatoria de IA por $630.000M con términos exprés e irregularidades.",
                "Presupuesto de inversión 2027 radicado en $0 para MinCiencias."
            ),
            citizenImpact = "Universidades y científicos de las regiones sin financiación para proyectos productivos.",
            legalClassification = "Falta de planeación y bloqueo administrativo del Sistema General de Regalías.",
            controlStatus = "Inspección Especial PGN"
        ),
        ForensicCase(
            id = 18,
            number = 18,
            title = "FonIgualdad: $1,77 billones comprometidos en 3 años con cero pagos y traslados sin acto",
            sector = "Inclusión Social y Reconciliación",
            entity = "Ministerio de Igualdad y Equidad / FonIgualdad",
            behaviorCode = "C4",
            amountFormatted = "$1,77 Billones",
            amountNumericBillions = 1.77,
            facts = "Durante 2023-2025 FonIgualdad comprometió $1,77 billones (87,8% de $2,01 billones) sin registrar una sola obligación ni pago en SIIF. En 2025 se trasladaron $669.053M sin acto administrativo identificado. La entidad entró en liquidación con $653.133M en salvedades contables.",
            details = listOf(
                "$1,77 billones en compromisos contables de papel con 0% de giro real.",
                "Traslado masivo de $669.000 millones sin soporte de acto administrativo.",
                "$641.828 millones pendientes de aplicación en plena extinción de la entidad."
            ),
            citizenImpact = "Poblaciones diferenciales, afro e indígenas no recibieron los programas sociales prometidos.",
            legalClassification = "Presunta falsedad contable, desviación de recursos públicos y falta gravísima.",
            controlStatus = "Liquidación con Salvedades / Alerta Crítica CGR"
        ),
        ForensicCase(
            id = 19,
            number = 19,
            title = "8 EPS intervenidas con 27,8M usuarios y deuda IPS disparada a $40,20 billones",
            sector = "Salud y Protección Social",
            entity = "Superintendencia Nacional de Salud / EPS Intervenidas",
            behaviorCode = "C4",
            amountFormatted = "$40,20 Billones en deudas IPS",
            amountNumericBillions = 40.2,
            facts = "8 EPS intervenidas concentran 27,8 millones de usuarios (más del 50% del país). Tras 3 años, CGR emitió control de advertencia por ausencia de mejoras operativas o financieras. La cartera neta con IPS creció 164% hasta $40,20 billones y 1,5M de quejas acumuladas (645.794 por medicamentos no entregados).",
            details = listOf(
                "27,8 millones de afiliados atrapados en EPS intervenidas sin plan de salvamento.",
                "Deuda con IPS públicas creció 312% (de $2,02B a $8,31B con EPS intervenidas).",
                "645.794 reclamaciones por medicamentos represados.",
                "Auto 007/2025 de Corte Constitucional por insuficiencia de la UPC."
            ),
            citizenImpact = "Incremento de mortalidad evitable, cancelación de quimioterapias y cirugías vitales.",
            legalClassification = "Vulneración sistemática del derecho fundamental a la salud (Ley 1751/2015).",
            controlStatus = "Control de Advertencia CGR / Auto 007 Corte Constitucional"
        ),
        ForensicCase(
            id = 20,
            number = 20,
            title = "Casas Colombia: >$8.500 millones para sedes fugaces de 90 días mientras consulados colapsan",
            sector = "Relaciones Exteriores",
            entity = "Ministerio de Relaciones Exteriores / Fondo Rotatorio",
            behaviorCode = "C4",
            amountFormatted = ">$8.500 Millones",
            amountNumericBillions = 0.0085,
            facts = "La Cancillería giró más de $8.500 millones a cuentas consulares bajo 'Proyectos de Inversión Social' para arrendar Casas Colombia temporales (90-120 días) en NY (USD 400k), Santiago (USD 400k), Montreal (USD 380k), Miami (USD 300k), Berlín (EUR 216k) sin procesos competitivos.",
            details = listOf(
                "Gastos efímeros en eventos, catering y personal temporal sin licitación.",
                "Consulados permanentes con citas colapsadas y déficit de $168.425 millones.",
                "Millones de colombianos en el exterior esperando meses para trámites consulares."
            ),
            citizenImpact = "Connacionales en el exterior sin pasaportes oportunos ni citas consulares básicas.",
            legalClassification = "Desviación de recursos de inversión y elusión del régimen contractual.",
            controlStatus = "Investigación PGN / Auditoría CGR"
        )
    )
}
