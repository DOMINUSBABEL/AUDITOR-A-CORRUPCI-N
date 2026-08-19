package com.example.data

import com.example.model.MinisterialReport

object SafleMinisters {
    val reports = listOf(
        MinisterialReport(
            id = 1,
            ministry = "Agricultura y Desarrollo Rural",
            ministerName = "Indalecio Dangond Baquero",
            diagnosisHeadline = "Del anuncio al título: la verdadera deuda del campo",
            keyBudgetFigure = "$979.003 Millones pagados en predios SAE con solo 3 titulados",
            criticalBottlenecks = listOf(
                "351.463 hectáreas con entregas provisionales; solo 98.148 ha tituladas plenamente (7% de la meta).",
                "Instituto Colombiano Agropecuario (ICA) con trámites represados y caída en vigilancia sanitaria.",
                "20 resoluciones de Áreas de Protección de Alimentos (998.576 ha) con hiperregulación y baja formalización."
            ),
            priorityShockPlans = listOf(
                "1. Medir el éxito agrario por títulos registrados ante Instrumentos Públicos y no por anuncios.",
                "2. Conciliar predio por predio los 537 inmuebles adquiridos a la SAE con titulación formal.",
                "3. Reestructurar el ICA para recuperar admisibilidades sanitarias de exportación cárnica y porcina."
            ),
            fullDiagnosis = "El país no discute si hubo entrega de tierras. Discute qué se entregó realmente: actas provisionales donde debía haber propiedad con seguridad jurídica."
        ),
        MinisterialReport(
            id = 2,
            ministry = "Ambiente y Desarrollo Sostenible",
            ministerName = "Fabio Alberto Arjona Hincapié",
            diagnosisHeadline = "Creció la nómina, cayó el bosque",
            keyBudgetFigure = "435.000 ha deforestadas y nómina de contratos creció 744%",
            criticalBottlenecks = listOf(
                "Pérdida de 435.000 hectáreas de bosque (60% en Amazonía); Parques Nacionales perdió 2,5 veces más.",
                "Fondo de Biodiversidad con apropiaciones de $1,8B ejecutó solo 16,5% anual (9% en 2024).",
                "Resoluciones 863 y 992 de 2026 de Santurbán expedidas a 24 horas del cierre dejando >200 bocaminas ilegales."
            ),
            priorityShockPlans = listOf(
                "1. Desbloquear y ejecutar recursos de conservación del Fondo de Biodiversidad con auditoría en terreno.",
                "2. Recuperar control territorial contra la deforestación y minería criminal con Fuerzas Militares.",
                "3. Revisar delimitación integral de Santurbán y destrabar plataforma VITAL de licenciamiento ambiental."
            ),
            fullDiagnosis = "Contratos de prestación de servicios pasaron de $2.121M a $83.583M (39 veces más) mientras se disparó la tala y la violencia contra defensores ambientales."
        ),
        MinisterialReport(
            id = 3,
            ministry = "Ciencia, Tecnología e Innovación",
            ministerName = "Claudia Benavides Salazar",
            diagnosisHeadline = "Ciencia congelada: la plata existe pero no se conectó",
            keyBudgetFigure = "$3,8 Billones en regalías CTeI con solo 1 proyecto aprobado",
            criticalBottlenecks = listOf(
                "De 407 proyectos de ciencia radicados en 2026 solo se aprobó 1 (Convocatoria 46 de IA con quejas PGN).",
                "Fondo de Investigación en Salud con $109.000 millones congelados al 0% por desacuerdos burocráticos.",
                "Proyecto de Presupuesto 2027 radicado por gobierno saliente con $0 de inversión para MinCiencias."
            ),
            priorityShockPlans = listOf(
                "1. Estabilizar secretaría técnica del OCAD de Ciencia y simplificar duplicidad de formularios con DNP.",
                "2. Pagar pasivos a pares evaluadores externos para reanudar evaluación de 406 proyectos represados.",
                "3. Defender en el Congreso la adición presupuestal para recuperar recursos de investigación en 2027."
            ),
            fullDiagnosis = "La ejecución de caja de regalías en ciencia cayó por debajo del 7% histórico. El Estado dejó vencer bienios mientras los investigadores de las regiones esperaban."
        ),
        MinisterialReport(
            id = 4,
            ministry = "Comercio, Industria y Turismo",
            ministerName = "Mauricio Gómez Amín",
            diagnosisHeadline = "Poner la casa en orden: $5,81 billones en contratos sin liquidar",
            keyBudgetFigure = "11.245 contratos sin liquidar por $5,81 Billones y 8.483 CPS sin ID",
            criticalBottlenecks = listOf(
                "11.245 contratos sin cierre formal ($4,05B en el ministerio) y 8.483 contratos con contratistas sin cédula.",
                "FONTUR: 83 embarcaderos fluviales abandonados sin instalar ($23.006M detrimento) y descalce de $238.000M.",
                "iNNpulsa: solo 22,8% ejecutado de $798.082M con $122.000M de reservas vencidas."
            ),
            priorityShockPlans = listOf(
                "1. Auditoría forense contrato por contrato e identificación de los 8.483 beneficiarios anónimos.",
                "2. Descongestión y rescate de los embarcaderos y programas turísticos en regiones.",
                "3. Reactivación del apoyo crediticio real a mipymes y superación del arancel 301 de EE.UU."
            ),
            fullDiagnosis = "Se encontraron entidades acéfalas con directores encargados y contratos que superaron el término legal de liquidación."
        ),
        MinisterialReport(
            id = 5,
            ministry = "Cultura",
            ministerName = "Paola Holguín",
            diagnosisHeadline = "Se compromete casi todo el presupuesto, pero no se paga ni liquida",
            keyBudgetFigure = "$84.509 Millones adeudados a 4.238 artistas ganadores",
            criticalBottlenecks = listOf(
                "4.238 ganadores de estímulos con acto administrativo en firme sin recibir el pago de sus premios.",
                "20 proveedores concentran el 48,5% ($998.594M) del presupuesto contractual del sector.",
                "107 contratos con universidades públicas por $353.878M adjudicados 93,4% a dedo sin entregables."
            ),
            priorityShockPlans = listOf(
                "1. Priorizar el pago inmediato de los recursos adeudados a los 4.238 artistas y jóvenes creadores.",
                "2. Auditoría a convenios con universidades públicas y Fondos Mixtos exigiendo actas de entrega física.",
                "3. Ordenar el mecanismo CoCrea para eliminar la sobredemanda de cupos comprometidos por adelantado."
            ),
            fullDiagnosis = "El ministerio aumentó contratistas de 500 a 934 (+86,8%) mientras los creadores culturales quedaron desamparados."
        ),
        MinisterialReport(
            id = 6,
            ministry = "Defensa Nacional",
            ministerName = "Mayor General (r) Jorge Eduardo Mora López",
            diagnosisHeadline = "Defensa: una Fuerza Pública con las alas cortadas",
            keyBudgetFigure = "Déficit militar de $14 Billones y 58% de flota de helicópteros parada",
            criticalBottlenecks = listOf(
                "Ejército: déficit de $14 billones; 11 de 19 Mi-17 y 18 de 49 UH-60 inmovilizados por falta de mantenimiento.",
                "FAC con 131 de 386 aeronaves en tierra (solo 52% vuela); Hércules C-130 accidentado sin seguro vigente.",
                "Expansión de grupos criminales: Clan del Golfo llegó a 10.000 hombres en 310 municipios."
            ),
            priorityShockPlans = listOf(
                "1. Plan de choque para recuperación técnica y mantenimiento de la flota de helicópteros y aviones.",
                "2. Revisión integral del proyecto Escudo Antidrones de $6,3B y blindaje contra corrupción.",
                "3. Ofensiva operacional contundente para recuperar el control territorial y proteger a la población civil."
            ),
            fullDiagnosis = "El reclutamiento de menores subió 155%, confinamientos 106% y ataques a civiles de 70 a 160 casos durante el debilitamiento militar."
        ),
        MinisterialReport(
            id = 7,
            ministry = "Deporte",
            ministerName = "Juliana Gutiérrez Zuluaga",
            diagnosisHeadline = "A los deportistas les deben plata",
            keyBudgetFigure = "$29.400 Millones adeudados a medallistas y glorias",
            criticalBottlenecks = listOf(
                "Apoyos a atletas financiados solo hasta agosto 2026; $21.000M en incentivos a medallistas sin pagar.",
                "20 escenarios deportivos inconclusos por $24.175M (Estadio Neiva, Buenaventura, Urabá).",
                "Techo presupuestal 2027 recortado en 75% ($637.035M de déficit)."
            ),
            priorityShockPlans = listOf(
                "1. Garantizar la continuidad de los pagos a deportistas del ciclo olímpico y paralímpico 2027-2028.",
                "2. Auditoría física a los 347 convenios con JAC y escenarios deportivos abandonados.",
                "3. Reestructurar la inspección y vigilancia a más de 1.350 ligas y federaciones deportivas."
            ),
            fullDiagnosis = "6 ministros en 4 años desmantelaron la memoria institucional mientras Colombia cayó 2 puestos en medallero juvenil."
        ),
        MinisterialReport(
            id = 8,
            ministry = "Educación Nacional",
            ministerName = "Viviane Aleyda Morales Hoyos",
            diagnosisHeadline = "Se recortó el presente y se comprometió el futuro",
            keyBudgetFigure = "$7B intentados amarrar en FFIE y $1,69B a 2036 en PTAFI",
            criticalBottlenecks = listOf(
                "FOMAG en colapso: 61 hallazgos CGR ($548.120M), 10 transacciones por $1,2B sin junta y mora pensional.",
                "PAE con 860.000 niños en riesgo de inicio de calendario y 17 brotes de intoxicación alimentaria.",
                "Decretos 0932-0934 de SEIP expedidos a 6 días de salir sin costeo presupuestal visible."
            ),
            priorityShockPlans = listOf(
                "1. Estabilizar el modelo de salud y trámite pensional oportuno para los 800.000 maestros del FOMAG.",
                "2. Garantizar operación transparente del PAE sin interrupciones nutricionales escolares.",
                "3. Revisar vigencias futuras de PTAFI a 2036 y costear de forma sostenible la transición del SEIP."
            ),
            fullDiagnosis = "Se aumentaron gastos contables pero se deterioró la calidad escolar, el crédito ICETEX y la atención digna al magisterio."
        ),
        MinisterialReport(
            id = 9,
            ministry = "Hacienda y Crédito Público",
            ministerName = "Miguel Gómez Martínez",
            diagnosisHeadline = "La caja en mínimos, la deuda en máximos",
            keyBudgetFigure = "Caja en $16B (vs $40B histórico) y déficit GNC en 6,4% del PIB",
            criticalBottlenecks = listOf(
                "Deuda TES colocada al 100% a tasas récord de 13%-15% con vencimientos concentrados en 2026-2030.",
                "$113 billones en encargos fiduciarios que sobreestiman la ejecución real del Estado.",
                "FNA con descalce de $3,7B y FINDETER con cartera improductiva de $367.256M tras quiebra de Air-e."
            ),
            priorityShockPlans = listOf(
                "1. Plan de caja verificado conciliando disponibilidad real, PAC y compromisos de deuda.",
                "2. Fortalecimiento del recaudo tributario y aduanero atacando el contrabando (1% del PIB).",
                "3. Ruta de consolidación fiscal para retornar a la Regla Fiscal en 2028."
            ),
            fullDiagnosis = "El país activó cláusula de escape de la regla fiscal y recibió una bomba de vencimientos de deuda costosa."
        ),
        MinisterialReport(
            id = 10,
            ministry = "Inclusión Social y Prosperidad Social",
            ministerName = "Sandra Suárez Pérez",
            diagnosisHeadline = "¡El presupuesto se acabó en julio; el año no!",
            keyBudgetFigure = "Déficit de $3,15 Billones en Colombia Mayor para 3M de adultos mayores",
            criticalBottlenecks = listOf(
                "Colombia Mayor sin respaldo para los 5 ciclos de pago (agosto-diciembre: $630kM/mes).",
                "Unidad de Víctimas ejecutó solo 3,28% en medidas de reparación y patrimonio negativo de -$5,79B.",
                "1.154 convenios de infraestructura social por $2,33B con advertencia de Contraloría."
            ),
            priorityShockPlans = listOf(
                "1. Asegurar la consecución presupuestal para que los 3 millones de abuelos sigan recibiendo el subsidio.",
                "2. Reactivar la ejecución efectiva de indemnizaciones en la Unidad para las Víctimas.",
                "3. Auditar convenios de asociación de régimen especial (como Shaquiñán y Laborando SAS)."
            ),
            fullDiagnosis = "El 98,1% del valor contratado por el DPS se realizó por modalidades directas no competitivas."
        ),
        MinisterialReport(
            id = 11,
            ministry = "Interior y Gobierno",
            ministerName = "Rodrigo Lara Restrepo",
            diagnosisHeadline = "Cuatro relojes corriendo y ningún margen para improvisar",
            keyBudgetFigure = "UNP agota 80% de presupuesto de escoltas en agosto-septiembre",
            criticalBottlenecks = listOf(
                "Contratos de protección de líderes y amenazados de la UNP con fondos agotados a septiembre.",
                "Contrato de pasaportes con Portugal (€255M) bajo investigación y decreto rector demandado.",
                "Corporación Nasa Kiwe con 610 contratos sin liquidar por $111.507M."
            ),
            priorityShockPlans = listOf(
                "1. Garantizar recursos inmediatos para la continuidad ininterrumpida de esquemas de protección UNP.",
                "2. Transición jurídica ordenada en expedición de pasaportes protegiendo datos biométricos.",
                "3. Depuración contractual en Nasa Kiwe y fortalecimiento de la Dirección de Bomberos."
            ),
            fullDiagnosis = "La gobernabilidad del país exige asegurar que ningún colombiano quede desprotegido ni sin pasaporte."
        ),
        MinisterialReport(
            id = 12,
            ministry = "Justicia y del Derecho",
            ministerName = "Iván Alfonso Cancino González",
            diagnosisHeadline = "Cárceles que no caben, notarías sin dueño",
            keyBudgetFigure = "41,4% de reclusos duerme en el piso y $78.493M en obras fantasma",
            criticalBottlenecks = listOf(
                "Hacinamiento carcelario en 95,5% (centros transitorios) y obras de ampliación cobradas pero inexistentes.",
                "Concurso notarial de 340 plazas suspendido por Consejo de Estado e indicios de sobornos.",
                "Litigiosidad contra el Estado en 284.351 procesos activos por $807,55 billones."
            ),
            priorityShockPlans = listOf(
                "1. Plan de choque penitenciario entregando cupos carcelarios reales y auditoría a USPEC/INPEC.",
                "2. Destrabar concurso de notarías con transparencia absoluta y meritocracia.",
                "3. Adoptar nueva política criminal y frenar la expedición de licencias express de coca/cannabis."
            ),
            fullDiagnosis = "Más del 90% de la meta de cupos penitenciarios del cuatrienio quedó sin entregar con $82.700M en detrimento."
        ),
        MinisterialReport(
            id = 13,
            ministry = "Minas y Energía",
            ministerName = "María Nohemí Arboleda Arango",
            diagnosisHeadline = "Minas y Energía: la verdad sobre lo que recibimos y lo que haremos",
            keyBudgetFigure = "Déficit de energía firme del 4,4% y $2,9B adeudados a generadores",
            criticalBottlenecks = listOf(
                "Reservas de gas natural cayeron a 5,9 años; importación cubre ya el 30% del consumo nacional.",
                "Air-e quebrada con patrimonio en -$377.662M y pérdidas de $2,59B afectando a 5,9M de costeños.",
                "Pasivo ambiental por minería ilegal de oro superó los $6,02 billones de pesos."
            ),
            priorityShockPlans = listOf(
                "1. Mesas de alto nivel para seguridad energética y garantía de flujo de caja a plantas térmicas.",
                "2. Solución estructural de fondo para la prestación eléctrica en los 7 departamentos del Caribe.",
                "3. Reactivación de la exploración de gas y petróleo offshore/onshore y trazabilidad del oro formal."
            ),
            fullDiagnosis = "Colombia pasó de superávit energético del 2% a déficit del 4,4% en solo cuatro años de mala planeación."
        ),
        MinisterialReport(
            id = 14,
            ministry = "Presidencia de la República (DAPRE)",
            ministerName = "Carlos Andrés Ríos Puerta",
            diagnosisHeadline = "$18,5 billones en el centro del poder, 15% ejecutado",
            keyBudgetFigure = "UNGRD ejecutó solo 4,3% de $15,3B en cuatro años",
            criticalBottlenecks = listOf(
                "UNGRD con $240.766M sin reintegrar y $856.289M girados por anticipado sin obras.",
                "Agencia de Renovación del Territorio (ART) con $1,71B en proyectos de paz sin contratar.",
                "Fondo Mujer Libre y Productiva con 0,3% ejecutado y 7 programas sin arrancar."
            ),
            priorityShockPlans = listOf(
                "1. Auditoría integral a contratos de la UNGRD y recuperación de anticipos no ejecutados.",
                "2. Destrabar los proyectos de desarrollo territorial PDET antes de que venzan las fuentes.",
                "3. Devolver la austeridad y el mérito a la Casa de Nariño y departamentos administrativos."
            ),
            fullDiagnosis = "El sector Presidencia cerró con $612.350 millones en vigencias expiradas por falta de aprobación de PAC."
        ),
        MinisterialReport(
            id = 15,
            ministry = "Relaciones Exteriores",
            ministerName = "Omar Nicolás Bula Escobar",
            diagnosisHeadline = "Más sedes afuera, menos servicio para los colombianos",
            keyBudgetFigure = "Déficit de $168.425M en Fondo Rotatorio y 764 contratistas paralelos",
            criticalBottlenecks = listOf(
                "Apertura de 11 embajadas y 10 consulados sin presupuesto para pagar arriendos desde agosto.",
                "Más de $8.500M gastados en Casas Colombia de 90 días mientras consulados colapsan.",
                "Convenio de pasaportes con Portugal (€255M) con litigios y riesgos de suspensión de libretas."
            ),
            priorityShockPlans = listOf(
                "1. Cerrar el déficit operativo del Fondo Rotatorio y priorizar la atención en consulados masivos.",
                "2. Restablecer el examen y requisito de segundo idioma para la carrera diplomática y consular.",
                "3. Auditar el modelo de pasaportes garantizando la custodia soberana de la base biométrica."
            ),
            fullDiagnosis = "Se abrieron sedes diplomáticas por cálculo político sin asegurar su sostenibilidad presupuestal."
        ),
        MinisterialReport(
            id = 16,
            ministry = "Salud y Protección Social",
            ministerName = "Ana María Vesga Gaviria",
            diagnosisHeadline = "Años de intervención y 27,8 millones de personas esperando",
            keyBudgetFigure = "Cartera con IPS subió 164% a $40,20 Billones",
            criticalBottlenecks = listOf(
                "8 EPS intervenidas sin mejora financiera y 645.794 quejas por medicamentos sin entregar.",
                "MinSalud asignó $2,2B a última hora para hospitales sin estudios ni diseños viabilizados.",
                "INVIMA con 12.009 trámites regulatorios represados por plataformas tecnológicas obsoletas."
            ),
            priorityShockPlans = listOf(
                "1. Plan de choque urgente para entrega de medicamentos y desatasco de cirugías represadas.",
                "2. Saneamiento financiero de cuentas EPS-IPS y ajuste técnico del valor de la UPC.",
                "3. Modernización tecnológica del INVIMA para destrabar el registro sanitario de medicinas."
            ),
            fullDiagnosis = "En salud, la improvisación administrativa y la falta de giro a prestadores costó vidas humanas."
        ),
        MinisterialReport(
            id = 17,
            ministry = "Tecnologías de la Información (TIC)",
            ministerName = "Alexandra Falla Zerrate",
            diagnosisHeadline = "Colombia no puede seguir perdiendo tiempo tecnológico",
            keyBudgetFigure = "63 Centros PotencIA planeados con solo 2,1% de avance físico",
            criticalBottlenecks = listOf(
                "Centros PotencIA de $234.399M paralizados desde 2025 por falta de licencias y predios.",
                "Licitación de Fibra Óptica Putumayo (FTIC-LP-001) subió 67% a $1,14B y debió cancelarse por riesgos.",
                "RTVC firmó 230 contratos por $11.665M en los últimos 6 días de mandato."
            ),
            priorityShockPlans = listOf(
                "1. Reactivar la conectividad regional con criterios técnicos de auditoría en terreno.",
                "2. Desplegar una agenda nacional de IA orientada a la productividad empresarial y pública.",
                "3. Fortalecer la ciberseguridad estatal y sanear administrativamente a 4-72 y RTVC."
            ),
            fullDiagnosis = "Colombia perdió posicionamiento en velocidad de banda ancha y gobierno digital en los últimos 4 años."
        ),
        MinisterialReport(
            id = 18,
            ministry = "Trabajo",
            ministerName = "Natalia Eugenia López Fuentes",
            diagnosisHeadline = "Se reglamentó por decreto lo que el Congreso no aprobó",
            keyBudgetFigure = "SENA con cuenta 2025 no fenecida e incorrecciones por $514.000M",
            criticalBottlenecks = listOf(
                "Decretos laborales 234, 720 y 581 de 2026 expedidos con exceso de potestad reglamentaria.",
                "SENA con opinión contable adversa de CGR y $219.859M en pérdida de apropiación de inversión.",
                "Colpensiones con fallas en provisiones por $7.665M y tercerización de personal por $146.449M."
            ),
            priorityShockPlans = listOf(
                "1. Devolver la certeza y seguridad jurídica a las relaciones laborales para fomentar el empleo formal.",
                "2. Saneamiento financiero, tecnológico e institucional en los 117 centros de formación del SENA.",
                "3. Blindar la administración de los recursos parafiscales en las Cajas de Compensación Familiar."
            ),
            fullDiagnosis = "Con 55,7% de informalidad laboral, la incertidumbre jurídica generada por decretos frenó la generación de empleo."
        ),
        MinisterialReport(
            id = 19,
            ministry = "Transporte e Infraestructura",
            ministerName = "Elsa Margarita Noguera",
            diagnosisHeadline = "Transporte: el presupuesto que dejó de convertirse en infraestructura",
            keyBudgetFigure = "Ejecución cayó a 37,3% en 2025 ($7,6B sin ejecutar)",
            criticalBottlenecks = listOf(
                "ANI: 48 tribunales de arbitramento activos por ~$20 billones debido a inseguridad contractual.",
                "Caminos Comunitarios: 2.354 convenios suscritos ($714.000M) con solo 12,35% ejecutado.",
                "8 de 14 aeródromos esenciales de la Amazonía y Pacífico sin contrato vigente."
            ),
            priorityShockPlans = listOf(
                "1. Recuperar la confianza contractual y resolver los 48 tribunales arbitrales de la ANI.",
                "2. Reactivar el mantenimiento y pavimentación de la red vial nacional y terciaria.",
                "3. Conectar al país mediante infraestructura multimodal: carreteras, puertos, trenes y aeródromos."
            ),
            fullDiagnosis = "La falta de ejecución y los congelamientos unilaterales de peajes generaron un riesgo fiscal histórico en el sector vial."
        ),
        MinisterialReport(
            id = 20,
            ministry = "Vivienda, Ciudad y Territorio",
            ministerName = "Jaime Andrés Beltrán Martínez",
            diagnosisHeadline = "Viviendas con agua potable: la prioridad que no da espera",
            keyBudgetFigure = "Fonvivienda dejó sin ejecutar $1,76 Billones en 2025 (solo obligó 33%)",
            criticalBottlenecks = listOf(
                "Caída del 52,6% en iniciaciones de Vivienda de Interés Social (VIS) y 29,5% en vivienda general.",
                "Fonvivienda con pagos exigibles de solo 15,11% sobre $1,438 billones comprometidos.",
                "Inconsistencias en subsidios de Mi Casa Ya y desvío de recursos de agua potable del SGP."
            ),
            priorityShockPlans = listOf(
                "1. Lanzamiento del programa Casa Milagro: vivienda integral con agua potable y saneamiento.",
                "2. Desbloqueo y agilización de la escrituración y desembolso de subsidios en Fonvivienda.",
                "3. Acompañamiento a prestadores y usuarios frente al nuevo marco tarifario de acueducto y aseo."
            ),
            fullDiagnosis = "No basta con entregar cuatro paredes: una vivienda solo transforma vidas cuando tiene agua potable continua y saneamiento digno."
        )
    )
}
