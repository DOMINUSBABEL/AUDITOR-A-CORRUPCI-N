package com.example.data

import com.example.model.ForensicCase

object SafleCasesPart3 {
    val cases = listOf(
        ForensicCase(
            id = 41,
            number = 41,
            title = "MinCultura: $84.509 millones en pagos pendientes a 4.238 ganadores de convocatorias",
            sector = "Cultura",
            entity = "Ministerio de Cultura",
            behaviorCode = "C6",
            amountFormatted = "$84.509 Millones",
            amountNumericBillions = 0.0845,
            facts = "De 7.245 ganadores con acto administrativo en 7 programas culturales, el 58,5% (4.238 artistas) tienen pago pendiente por $84.509 millones. En Jóvenes Por el Cambio el 100% de los 625 ganadores ($9.000M) y en Colombia en el Mundo Fase 2 el 100% de los 32 ganadores ($560,6M) están impagos.",
            details = listOf(
                "4.238 creadores y artistas con actos administrativos en firme sin recibir sus pagos.",
                "Riesgo de demandas masivas por intereses moratorios y derechos adquiridos violados.",
                "100% de impago en convocatorias insignia de juventud y artes internacionales."
            ),
            citizenImpact = "Artistas y gestores culturales endeudados tras haber ejecutado sus proyectos.",
            legalClassification = "Incumplimiento de actos administrativos debidamente ejecutoriados y daño patrimonial.",
            controlStatus = "Requerimiento de Pago y Provisión Fiscal"
        ),
        ForensicCase(
            id = 42,
            number = 42,
            title = "FFAA: déficit de $14 billones, flota aérea en tierra y grupos criminales duplicados",
            sector = "Defensa Nacional",
            entity = "Ministerio de Defensa / Fuerzas Militares / FAC",
            behaviorCode = "C7",
            amountFormatted = "$14 Billones en déficit",
            amountNumericBillions = 14.0,
            facts = "Déficit militar de $14 billones. Solo 8 de 19 helicópteros Mi-17 y 31 de 49 UH-60 operativos; en la FAC 131 de 386 aeronaves en tierra (solo 52% disponible). En paralelo, Clan del Golfo creció de 5.500 a 10.000, ELN a 6.800 y EMC a 4.500; reclutamiento infantil subió 155% y confinamiento 106%.",
            details = listOf(
                "Inmovilización del 58% de helicópteros Mi-17 y 48% de flota de la FAC por mantenimiento.",
                "Déficit en nómina de Policía Nacional por $1,7 billones para 2026.",
                "Clan del Golfo duplicó su tamaño (10.000 integrantes) y presencia en 310 municipios.",
                "Ataques contra infraestructura y bienes civiles pasaron de 70 a 160 casos."
            ),
            citizenImpact = "Poblaciones rurales indefensas ante el avance de grupos armados ilegales.",
            legalClassification = "Omisión en el deber constitucional de seguridad, defensa y soberanía nacional.",
            controlStatus = "Balance Estratégico de Defensa / Alertas Defensoría del Pueblo",
            isTop10 = true,
            top10Rank = 4
        ),
        ForensicCase(
            id = 43,
            number = 43,
            title = "Deforestación: más de 435.000 hectáreas de bosque arrasadas entre 2022 y 2025",
            sector = "Ambiente y Desarrollo Sostenible",
            entity = "Ministerio de Ambiente / IDEAM",
            behaviorCode = "C7",
            amountFormatted = "435.000 Hectáreas deforestadas",
            amountNumericBillions = 3.5,
            facts = "Colombia perdió más de 435.000 ha de bosque (60% en la Amazonía), equivalente a 3 veces Bogotá. En 2024 subió a 113.608 ha (+43,4%). Parques Nacionales perdió 2,5 veces más bosque. En paralelo, nómina paralela de MinAmbiente creció 744% en contratos y Fondo de Vida solo ejecutó 16,5% anual.",
            details = listOf(
                "435.000 hectáreas taladas en corredores estratégicos de Amazonía, Pacífico y Caribe.",
                "Grupos criminales cooptando el territorio para minería ilegal, coca y acaparamiento.",
                "48 líderes ambientales asesinados en 2024 (cifra más alta del mundo)."
            ),
            citizenImpact = "Destrucción de la biodiversidad, pérdida de fuentes de agua y amenazas de muerte a líderes comunitarios.",
            legalClassification = "Incumplimiento de sentencias de protección a la Amazonía y omisión ambiental.",
            controlStatus = "Reporte IDEAM / Alertas ONGs Internacionales"
        ),
        ForensicCase(
            id = 44,
            number = 44,
            title = "Bloqueos petroleros: 3 por día (6.273 acumulados, 2,6 veces más que cuatrienio anterior)",
            sector = "Minas y Energía",
            entity = "Ministerio de Minas / Ecopetrol / Campetrol",
            behaviorCode = "C7",
            amountFormatted = "6.273 Bloqueos acumulados",
            amountNumericBillions = 4.2,
            facts = "Los bloqueos a la industria de hidrocarburos llegaron a 6.273 entre 2022 y 2025 (2,6 veces los 2.373 del cuatrienio anterior), con un promedio de 3 bloqueos diarios (1.942 en 2024). Meta concentró el 59%, Magdalena Medio 11%, Arauca 9% y Casanare 7%, con esquemas de intermediación ilegal.",
            details = listOf(
                "6.273 bloqueos paralizando pozos y oleoductos.",
                "Intermediación coercitiva en transporte local y suministro de bienes.",
                "Caída drástica en ingresos de regalías para departamentos productores."
            ),
            citizenImpact = "Pérdida de miles de empleos regionales y desabastecimiento de combustibles.",
            legalClassification = "Afectación a la libre competencia, perturbación al servicio público esencial y extorsión.",
            controlStatus = "Informe CAMPETROL / Alertas SIC y Fiscalía"
        ),
        ForensicCase(
            id = 45,
            number = 45,
            title = "Licencias Express: cultivos de cannabis y coca autorizados sin pisar el territorio",
            sector = "Justicia y Derecho",
            entity = "Ministerio de Justicia y del Derecho",
            behaviorCode = "C7",
            amountFormatted = "Patrón masivo de autorizaciones en 24 meses",
            amountNumericBillions = 0.5,
            facts = "En los últimos 24 meses se expidieron masivamente licencias de cultivo de cannabis y derivados de hoja de coca mediante trámites de 'Licencias Express' sin visitas de inspección técnica en campo ni protocolos de seguridad física, facilitando el desvío a redes ilegales.",
            details = listOf(
                "Autorizaciones administrativas otorgadas desde escritorios sin verificación en terreno.",
                "Ausencia de trazabilidad y custodia sobre plantaciones y derivados.",
                "Riesgo de abastecimiento directo a circuitos del narcotráfico y microtráfico urbano."
            ),
            citizenImpact = "Fortalecimiento de economías criminales y aumento del microtráfico en ciudades.",
            legalClassification = "Prevaricato por omisión (Art. 414 CP) e incumplimiento de deberes de control de estupefacientes.",
            controlStatus = "Revisión Forense en Empalme / Traslado a FGN"
        ),
        ForensicCase(
            id = 46,
            number = 46,
            title = "Petróleo en mínimo de 5 años (712,8 KBPD) y reservas de gas cayeron a 5,9 años de vida",
            sector = "Minas y Energía",
            entity = "Ministerio de Minas y Energía / ANH",
            behaviorCode = "C8",
            amountFormatted = "Caída de US$660M/año en producción",
            amountNumericBillions = 2.7,
            facts = "En junio 2026 la producción de crudo cayó a 712,8 KBPD (mínimo en 60 meses) y gas fiscalizado cayó 14,1%. Reservas de gas cayeron 16,8% a 1.717 GPC (5,9 años de autosuficiencia). Taladros cayeron 48,3% (de 60 a 31) y no se adjudicó un solo contrato nuevo de E&P desde 2022.",
            details = listOf(
                "Cero nuevos contratos de Exploración y Producción (E&P) en cuatro años.",
                "Taladros de perforación se redujeron de 60 a 31 equipos activos.",
                "Colombia pasó de exportador a importar hasta el 30% del gas natural nacional.",
                "Pérdida de $2,7 billones de pesos en divisas y caída del 40% en regalías petroleras."
            ),
            citizenImpact = "Riesgo de apagones térmicos y tarifas de gas natural disparadas para 10 millones de hogares.",
            legalClassification = "Falta de planeación y afectación a la soberanía energética de la Nación.",
            controlStatus = "Informe de Recursos y Reservas ANH 2025"
        ),
        ForensicCase(
            id = 47,
            number = 47,
            title = "Air-e: patrimonio cayó a -$377.662M y pérdidas acumuladas de $2,59 billones",
            sector = "Minas y Energía",
            entity = "Superintendencia de Servicios Públicos / Air-e",
            behaviorCode = "C8",
            amountFormatted = "$2,59 Billones en pérdidas",
            amountNumericBillions = 2.59,
            facts = "Air-e, que atiende a 5,9 millones de personas en Atlántico, Magdalena y La Guajira, pasó de un patrimonio positivo de +$2,22 billones en 2023 a -$377.662 millones en 2025. Se registraron $2,69 billones en deterioros sin soporte y FGN investiga giros irregulares por $250.000 millones y $148.530M del agente especial.",
            details = listOf(
                "Patrimonio negativo de -$377.662M y pérdidas acumuladas de $2,59 billones.",
                "6 agentes especiales cambiados en solo 20 meses de intervención estatal.",
                "Fiscalía investiga $250.000 millones en giros a terceros por presunta falsificación contable.",
                "Subida de tarifas del 10,8% a usuarios de estratos 1 y 2 en la Costa Caribe."
            ),
            citizenImpact = "5,9 millones de usuarios de la Costa Caribe en riesgo de apagón y tarifas asfixiantes.",
            legalClassification = "Presunto abuso de confianza agravado por la cuantía y falsificación contable.",
            controlStatus = "Investigación Penal FGN / Intervención Liquidatoria SSPD",
            isTop10 = true,
            top10Rank = 8
        ),
        ForensicCase(
            id = 48,
            number = 48,
            title = "Páramo de Santurbán: delimitación fragmentada a última hora y >200 bocaminas de mercurio",
            sector = "Ambiente y Desarrollo Sostenible",
            entity = "Ministerio de Ambiente y Desarrollo Sostenible",
            behaviorCode = "C8",
            amountFormatted = "29.199 Hectáreas delimitadas parcialmente",
            amountNumericBillions = 0.5,
            facts = "Tras 9 años de desacato a la Sentencia T-361/2017, MinAmbiente expidió la Res. 863/2026 (delimitación progresiva) a 3 semanas de entregar el poder y la Res. 992/2026 un día antes, contradiciendo su propia postura de 2023. Dejó por fuera zonas críticas donde operan >200 bocaminas ilegales que vierten mercurio en río Suratá.",
            details = listOf(
                "Expedición de resoluciones a 24 horas del cambio de gobierno sin consenso social.",
                "Delimitación fragmentada que viola la indivisibilidad biótica del ecosistema.",
                ">200 bocaminas ilegales contaminando con mercurio el agua de 1,5M de personas en Bucaramanga y Cúcuta."
            ),
            citizenImpact = "Agua potable de 2,5 millones de habitantes de Santanderes amenazada por mercurio y arsénico.",
            legalClassification = "Fraude a resolución judicial (Art. 454 CP) e incumplimiento de orden de tutela.",
            controlStatus = "Investigación Disciplinaria PGN contra exministras / Seguimiento Tribunal de Santander"
        ),
        ForensicCase(
            id = 49,
            number = 49,
            title = "Fondo de Investigación en Salud: $109.000 millones con 0% de ejecución",
            sector = "Ciencia, Tecnología e Innovación",
            entity = "MinCiencias / MinSalud / Coljuegos",
            behaviorCode = "C8",
            amountFormatted = "$109.000 Millones",
            amountNumericBillions = 0.109,
            facts = "Recursos del 7% de monopolio de juegos de suerte y azar (Ley 643/2001) para investigar vacunas y enfermedades tropicales permanecieron con ejecución del 0% a 30 de junio de 2026 por desacuerdos burocráticos entre MinCiencias y MinSalud, abriendo convocatoria tardía el 15 de julio.",
            details = listOf(
                "$109.000 millones congelados en cuentas bancarias mientras corren plazos de vigencia.",
                "Falta de acuerdos interministeriales para producción nacional de medicamentos.",
                "Investigadores y universidades del país sin recursos para salud pública."
            ),
            citizenImpact = "Parálisis de estudios epidemiológicos para salvar vidas frente a brotes como fiebre amarilla.",
            legalClassification = "Mora administrativa injustificada e ineficiencia en el gasto de destinación específica.",
            controlStatus = "Revisión Sectorial de Empalme"
        ),
        ForensicCase(
            id = 50,
            number = 50,
            title = "iNNpulsa: comprometió 84,3% de $798.082M pero solo ejecutó el 22,8%; $122.000M vencidos",
            sector = "Comercio, Industria y Turismo",
            entity = "iNNpulsa Colombia / MinCIT",
            behaviorCode = "C8",
            amountFormatted = "$798.082 Millones",
            amountNumericBillions = 0.798,
            facts = "iNNpulsa comprometió el 84,3% pero solo ejecutó el 22,8% de su presupuesto. Cerca de $122.000 millones de reservas presupuestales 2023 se vencieron sin ejecutarse. CGR emitió concepto de incumplimiento material adverso, detectando anticipo irregular de $25.016M sin diagnósticos ni plan ambiental.",
            details = listOf(
                "$122.000 millones de reservas que expiraron sin apoyar a emprendedores.",
                "Anticipo de $25.016 millones desembolsado sin soporte de comité técnico.",
                "Concepto contable y fiscal adverso emitido por la Contraloría General."
            ),
            citizenImpact = "Microempresas y emprendedores colombianos quedaron sin los recursos de crédito y capital prometidos.",
            legalClassification = "Ineficacia en el control fiscal interno y detrimento por expiración de reservas.",
            controlStatus = "Proceso Sancionatorio Fiscal CGR"
        ),
        ForensicCase(
            id = 51,
            number = 51,
            title = "SEIP: nueva estructura fiscal expedida 6 días antes del cierre sin costeo financiero",
            sector = "Educación",
            entity = "Ministerio de Educación Nacional",
            behaviorCode = "C8",
            amountFormatted = "Impacto fiscal plurianual no cuantificado",
            amountNumericBillions = 2.0,
            facts = "El 31 de julio de 2026 (seis días antes del cambio de gobierno) se expidieron los Decretos 0932, 0933 y 0934 para el Sistema Educativo Indígena Propio (SEIP), creando una sección presupuestal con autonomía sin dejar cuantificado el costo total, trasladando una carga fiscal indeterminada.",
            details = listOf(
                "Decretos expedidos a última hora sin estudio de impacto fiscal agregado.",
                "Creación de sección presupuestal y unidades ejecutoras sin apropiación de caja.",
                "Riesgo de inviabilidad financiera para la educación propia de los pueblos indígenas."
            ),
            citizenImpact = "Incertidumbre en la sostenibilidad educativa y laboral para miles de dinamizadores indígenas.",
            legalClassification = "Falta al principio de planeación presupuestal y sostenibilidad fiscal (Ley 819/2003).",
            controlStatus = "Revisión Jurídica y Fiscal de Empalme"
        ),
        ForensicCase(
            id = 52,
            number = 52,
            title = "Ministro de Trabajo encargado de Supersubsidio durante 43 días e intervenciones de cajas",
            sector = "Trabajo",
            entity = "Ministerio del Trabajo / Superintendencia de Subsidio Familiar",
            behaviorCode = "C8",
            amountFormatted = "$1,2 Billones en recursos parafiscales",
            amountNumericBillions = 1.2,
            facts = "Mediante Dto 0649/2026 el Gobierno encargó al Ministro de Trabajo Antonio Sanguino como Superintendente del Subsidio Familiar por 43 días sin separarlo de su cargo. En ese periodo intervino Comfamiliar Atlántico (Res 0527) y modificó medidas en Comfaguajira y Comfenalco Antioquia con ministros ad hoc sucesivos.",
            details = listOf(
                "Superposición inconstitucional entre diseñador de política y regulador disciplinario.",
                "Intervención total de Comfamiliar Atlántico removiendo director y consejo.",
                "Levantamiento parcial de medidas en otras dos cajas en medio de recusaciones."
            ),
            citizenImpact = "Desconfianza en el manejo de $1,2 billones de parafiscales de subsidio y salud de los trabajadores.",
            legalClassification = "Conflicto de interés, vulneración del principio de imparcialidad y desviación de poder.",
            controlStatus = "Recusaciones y Demandas ante Consejo de Estado"
        ),
        ForensicCase(
            id = 53,
            number = 53,
            title = "Nóminas paralelas: hasta 900.000 contratistas de prestación de servicios y pasivo >$5B",
            sector = "Función Pública",
            entity = "Entidades del Orden Nacional y Territorial",
            behaviorCode = "C9",
            amountFormatted = ">$5 Billones en pasivo contingente",
            amountNumericBillions = 5.0,
            facts = "Uso desmedido de más de 900.000 Contratos de Prestación de Servicios (CPS) para cubrir funciones permanentes del Estado, generando un pasivo contingente superior a $5 billones por demandas de contrato realidad. CGR alertó que antes de la Ley de Garantías se firmaron 521.269 contratos por $32,88 billones.",
            details = listOf(
                "900.000 contratistas anuales precarizados y sin estabilidad laboral.",
                "521.269 contratos por $32,88 billones firmados en avalancha antes de Ley de Garantías.",
                "Pasivo contingente por demandas laborales que supera los $5 billones de pesos."
            ),
            citizenImpact = "Pérdida de la memoria técnica del Estado, clientelismo e interrupción de servicios al vencer contratos.",
            legalClassification = "Contratación indebida de personal para funciones permanentes (Sentencias C-614/09 y C-171/12).",
            controlStatus = "Alerta Especial CGR / Línea Base DAFP",
            isTop10 = true,
            top10Rank = 3
        ),
        ForensicCase(
            id = 54,
            number = 54,
            title = "Desfinanciación de Colombia Mayor: presupuesto agotado en julio para 3M de ancianos",
            sector = "Inclusión Social y Reconciliación",
            entity = "Departamento para la Prosperidad Social (DPS)",
            behaviorCode = "C9",
            amountFormatted = "$3,15 Billones ($630kM/mes)",
            amountNumericBillions = 3.15,
            facts = "El programa Colombia Mayor (3 millones de beneficiarios, 527.602 mayores de 80 años) agotó en julio de 2026 todo su presupuesto anual. La cobertura se amplió sobre una expectativa de cofinanciación CONPES de $3,2 billones que nunca se concretó, dejando 5 ciclos de pago (agosto-diciembre) sin respaldo ($630kM/mes).",
            details = listOf(
                "3 millones de adultos mayores en pobreza extrema sin recursos asegurados desde agosto.",
                "Déficit presupuestal de $3,15 billones para cubrir los pagos de fin de año.",
                "Ampliación populista de cobertura sin asegurar la fuente financiera real."
            ),
            citizenImpact = "3 millones de adultos mayores en riesgo de no recibir su subsidio de subsistencia alimentaria.",
            legalClassification = "Compromiso de gasto sin respaldo presupuestal (Estatuto Orgánico del Presupuesto D.L. 111/96).",
            controlStatus = "Alerta Presupuestal Inmediata de DPS",
            isTop10 = true,
            top10Rank = 5
        ),
        ForensicCase(
            id = 55,
            number = 55,
            title = "Deuda energética de $2,9 billones y subsidios atrasados hasta un año",
            sector = "Minas y Energía",
            entity = "Ministerio de Minas / MinHacienda / Generadores Térmicos",
            behaviorCode = "C9",
            amountFormatted = "$2,9 Billones",
            amountNumericBillions = 2.9,
            facts = "MinMinas no tramitó oportunamente con MinHacienda los subsidios de estratos 1, 2 y 3. Tras intervención de Air-e, la deuda con agentes llegó a $2,9 billones ($1,8 billones con generadores térmicos). Subsidios atrasados suman $1 billón en energía y $700.000 millones en gas; entidades oficiales deben otro billón.",
            details = listOf(
                "$2,9 billones adeudados a generadores térmicos y distribuidores.",
                "Subsidios de energía y gas para familias de estratos 1, 2 y 3 con 12 meses de atraso.",
                "Riesgo de quiebra en cadena de plantas térmicas que proveen el 55% de energía en El Niño."
            ),
            citizenImpact = "Hogares vulnerables expuestos a incrementos tarifarios de hasta 150% y cortes masivos.",
            legalClassification = "Omisión en apropiación presupuestal y ruptura de la cadena de pagos del sector eléctrico.",
            controlStatus = "Alerta Sectorial Andeg y Asocodis"
        ),
        ForensicCase(
            id = 56,
            number = 56,
            title = "FNA: $3,7 billones en riesgo de tasa de interés y deterioro de cartera creció 260,9%",
            sector = "Hacienda y Crédito Público",
            entity = "Fondo Nacional del Ahorro (FNA)",
            behaviorCode = "C9",
            amountFormatted = "$3,7 Billones en descalce",
            amountNumericBillions = 3.7,
            facts = "El FNA (1,7M de afiliados a cesantías) acumula un descalce estructural de $3,7 billones entre activos y pasivos a tasa fija y UVR. El deterioro de cartera creció 260,9% entre 2024 y 2025 ($613.853M acumulados), la utilidad neta cayó 48,9%, costos de personal subieron 434% y cuentas por pagar crecieron 734% en un año.",
            details = listOf(
                "Descalce de $3,7 billones que compromete la liquidez para retiro de cesantías.",
                "Cartera vencida se disparó 260,9% hasta $613.853 millones.",
                "Costos administrativos y de nómina aumentaron 434% de forma injustificada."
            ),
            citizenImpact = "Cesantías y ahorros para vivienda de 1,7 millones de trabajadores en riesgo financiero.",
            legalClassification = "Gestión financiera imprudente y vulneración de normas de solvencia patrimonial.",
            controlStatus = "Supervisión Especial Superfinanciera"
        ),
        ForensicCase(
            id = 57,
            number = 57,
            title = "Presupuesto MinCiencias 2027: $0 en inversión en el proyecto radicado al Congreso",
            sector = "Ciencia, Tecnología e Innovación",
            entity = "MinCiencias / MinHacienda / DNP",
            behaviorCode = "C9",
            amountFormatted = "$0 de inversión ($555.349M solicitados)",
            amountNumericBillions = 0.555,
            facts = "El proyecto de Presupuesto General 2027 radicado por el gobierno saliente el 30 de julio de 2026 asignó $30.000 millones para funcionamiento a MinCiencias y $0 en inversión frente a los $555.349 millones solicitados, comprometiendo vigencias futuras y dejando la ciencia sin becas ni convocatorias propias.",
            details = listOf(
                "Cero pesos ($0) para proyectos de investigación e innovación nacional en 2027.",
                "Vigencias futuras adquiridas previamente quedan sin respaldo de caja.",
                "MinCiencias se convierte en el ministerio más desfinanciado de toda la historia."
            ),
            citizenImpact = "Cancelación de becas de doctorado y programas científicos para jóvenes talentos.",
            legalClassification = "Violación de metas del Estatuto de Ciencia e incumplimiento presupuestal.",
            controlStatus = "Proyecto de Ley PGN 2027 radicado en Congreso"
        ),
        ForensicCase(
            id = 58,
            number = 58,
            title = "MinDeporte: deudas de $29.400 millones con atletas y recorte del 75% en techo 2027",
            sector = "Deporte",
            entity = "Ministerio del Deporte",
            behaviorCode = "C9",
            amountFormatted = "$29.400 Millones en deudas",
            amountNumericBillions = 0.0294,
            facts = "El gobierno saliente dejó deudas por $29.400 millones con deportistas y glorias del deporte ($21.000M en incentivos a medallistas). Los apoyos a atletas solo quedaron financiados hasta agosto 2026. Para 2027 el techo presupuestal sufrió un recorte de $637.035 millones (75% de las necesidades).",
            details = listOf(
                "$29.400 millones adeudados a medallistas olímpicos y paralímpicos.",
                "Apoyos del programa Atleta Excelencia desfinanciados desde septiembre 2026.",
                "20 escenarios deportivos inconclusos por $24.175 millones y 347 convenios solidarios sin reportar."
            ),
            citizenImpact = "Atletas olímpicos sin recursos para preparar los Juegos Panamericanos 2027 y Los Ángeles 2028.",
            legalClassification = "Mora en el cumplimiento de derechos adquiridos e incentivos legales de atletas.",
            controlStatus = "Informe Sectorial de Empalme"
        ),
        ForensicCase(
            id = 59,
            number = 59,
            title = "Regalías en caída: faltante de $2,8 billones deja en jaque a más de 900 municipios",
            sector = "Planeación",
            entity = "DNP / Sistema General de Regalías (SGR)",
            behaviorCode = "C9",
            amountFormatted = "$2,8 Billones de faltante",
            amountNumericBillions = 2.8,
            facts = "Al 31 de mayo de 2026, el recaudo acumulado del SGR llegó a $15,1 billones (59% del presupuesto de ingresos corrientes y 84% del Plan Bienal de Caja), con un faltante de $2,8 billones frente a lo programado, debido a la caída de la producción extractiva. Más de 900 municipios sin recursos de inversión.",
            details = listOf(
                "Faltante de $2,8 billones de pesos en las cuentas del Sistema General de Regalías.",
                "Caída del recaudo acumulado de regalías superior al 40% respecto a 2023.",
                "Más de 900 municipios y departamentos con obras de acueducto y vías paralizadas."
            ),
            citizenImpact = "Municipios más pobres del país sin recursos para construir acueductos, escuelas y puestos de salud.",
            legalClassification = "Déficit fiscal estructural y descalce en el Plan Bienal de Caja del SGR.",
            controlStatus = "Acta Comisión Rectora SGR de julio 2026"
        )
    )
}
