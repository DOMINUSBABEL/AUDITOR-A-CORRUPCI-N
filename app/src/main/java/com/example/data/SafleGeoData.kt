package com.example.data

import com.example.model.ForensicCase

data class DepartmentGeo(
    val name: String,
    val region: String,
    val latitude: Double,
    val longitude: Double,
    // Normalized 0.0..1.0 coordinates relative to Colombia bounding box
    // Lat: -4.3 to 12.5 (Span ~16.8 deg), Lon: -79.0 to -66.8 (Span ~12.2 deg)
    val mapNormX: Float,
    val mapNormY: Float
)

object SafleGeoData {

    // Center coordinates for Colombian departments & major zones
    val departments = listOf(
        DepartmentGeo("La Guajira", "Caribe", 11.5444, -72.9072, 0.50f, 0.07f),
        DepartmentGeo("Magdalena", "Caribe", 10.4500, -74.4000, 0.38f, 0.13f),
        DepartmentGeo("Atlántico", "Caribe", 10.9685, -74.7813, 0.35f, 0.10f),
        DepartmentGeo("Cesar", "Caribe", 10.4631, -73.2532, 0.47f, 0.13f),
        DepartmentGeo("Bolívar", "Caribe", 9.2422, -74.3400, 0.38f, 0.20f),
        DepartmentGeo("Córdoba", "Caribe", 8.7479, -75.8814, 0.26f, 0.23f),
        DepartmentGeo("Sucre", "Caribe", 9.3047, -75.3978, 0.30f, 0.19f),
        DepartmentGeo("Antioquia", "Andina", 6.2442, -75.5812, 0.28f, 0.37f),
        DepartmentGeo("Santander", "Andina", 7.1254, -73.1198, 0.48f, 0.32f),
        DepartmentGeo("Norte de Santander", "Andina", 7.8939, -72.5078, 0.53f, 0.27f),
        DepartmentGeo("Boyacá", "Andina", 5.5353, -73.3678, 0.46f, 0.42f),
        DepartmentGeo("Cundinamarca", "Andina", 4.8500, -74.0500, 0.40f, 0.46f),
        DepartmentGeo("Bogotá D.C.", "Andina", 4.7110, -74.0721, 0.41f, 0.47f),
        DepartmentGeo("Tolima", "Andina", 4.4389, -75.2322, 0.31f, 0.48f),
        DepartmentGeo("Huila", "Andina", 2.9273, -75.2819, 0.31f, 0.57f),
        DepartmentGeo("Caldas", "Andina", 5.0689, -75.5174, 0.29f, 0.44f),
        DepartmentGeo("Risaralda", "Andina", 4.8133, -75.6961, 0.27f, 0.46f),
        DepartmentGeo("Quindío", "Andina", 4.5339, -75.6811, 0.27f, 0.48f),
        DepartmentGeo("Valle del Cauca", "Pacífica", 3.4516, -76.5320, 0.20f, 0.54f),
        DepartmentGeo("Cauca", "Pacífica", 2.4448, -76.6147, 0.20f, 0.60f),
        DepartmentGeo("Nariño", "Pacífica", 1.2136, -77.2811, 0.14f, 0.67f),
        DepartmentGeo("Chocó", "Pacífica", 5.6919, -76.6583, 0.19f, 0.41f),
        DepartmentGeo("Meta", "Orinoquía", 4.1420, -73.6266, 0.44f, 0.51f),
        DepartmentGeo("Arauca", "Orinoquía", 7.0847, -70.7591, 0.67f, 0.32f),
        DepartmentGeo("Casanare", "Orinoquía", 5.3378, -72.3959, 0.54f, 0.43f),
        DepartmentGeo("Vichada", "Orinoquía", 4.4233, -69.7397, 0.76f, 0.49f),
        DepartmentGeo("Caquetá", "Amazonía", 1.6144, -75.6062, 0.28f, 0.65f),
        DepartmentGeo("Putumayo", "Amazonía", 0.5144, -76.5019, 0.21f, 0.72f),
        DepartmentGeo("Guaviare", "Amazonía", 2.5729, -72.6459, 0.52f, 0.60f),
        DepartmentGeo("Guainía", "Amazonía", 2.5858, -68.5869, 0.85f, 0.60f),
        DepartmentGeo("Vaupés", "Amazonía", 1.2500, -70.2333, 0.72f, 0.67f),
        DepartmentGeo("Amazonas", "Amazonía", -1.4429, -71.5724, 0.61f, 0.84f),
        DepartmentGeo("San Andrés y Providencia", "Insular", 12.5847, -81.7006, 0.10f, 0.02f),
        DepartmentGeo("Nacional", "Nivel Central", 4.7110, -74.0721, 0.41f, 0.47f)
    )

    // Map each case number to its primary geographical epicenter
    val caseGeolocations: Map<Int, Pair<String, String>> = mapOf(
        1 to Pair("La Guajira", "Uribia y Manaure"),
        2 to Pair("Nacional", "Nivel Central / Sedes Consulares"),
        3 to Pair("Nacional", "Red Hospitalaria Nacional"),
        4 to Pair("Chocó", "Quibdó y Cuenca del Río San Juan"),
        5 to Pair("Santander", "Bucaramanga y Barrancabermeja"),
        6 to Pair("Córdoba", "Montería y Alto Sinú"),
        7 to Pair("Nacional", "Sede Central MinHacienda"),
        8 to Pair("Atlántico", "Barranquilla y Soledad"),
        9 to Pair("Valle del Cauca", "Cali y Buenaventura"),
        10 to Pair("Nacional", "Nivel Central / Presidencia"),
        11 to Pair("La Guajira", "Riohacha y Maicao"),
        12 to Pair("Antioquia", "Medellín y Urabá"),
        13 to Pair("Huila", "Neiva y Represa de Betania"),
        14 to Pair("Amazonas", "Leticia y Puerto Nariño"),
        15 to Pair("Norte de Santander", "Cúcuta y Zona de Frontera"),
        16 to Pair("Magdalena", "Santa Marta y Ciénaga"),
        17 to Pair("Meta", "Villavicencio y Puerto López"),
        18 to Pair("Cauca", "Popayán y Guapi"),
        19 to Pair("Nariño", "Pasto y Tumaco"),
        20 to Pair("Boyacá", "Tunja y Duitama"),
        21 to Pair("Cundinamarca", "Soacha y Sabana Centro"),
        22 to Pair("Tolima", "Ibagué y Espinal"),
        23 to Pair("Bolívar", "Cartagena y Montes de María"),
        24 to Pair("Cesar", "Valledupar y Aguachica"),
        25 to Pair("Arauca", "Arauca y Saravena"),
        26 to Pair("Casanare", "Yopal y Tauramena"),
        27 to Pair("Putumayo", "Mocoa y Puerto Asís"),
        28 to Pair("Caquetá", "Florencia y San Vicente del Caguán"),
        29 to Pair("Guaviare", "San José del Guaviare"),
        30 to Pair("Vichada", "Puerto Carreño"),
        31 to Pair("Sucre", "Sincelejo y La Mojana"),
        32 to Pair("Risaralda", "Pereira y Dosquebradas"),
        33 to Pair("Caldas", "Manizales y La Dorada"),
        34 to Pair("Quindío", "Armenia y Calarcá"),
        35 to Pair("San Andrés y Providencia", "San Andrés Isla"),
        36 to Pair("Vaupés", "Mitú"),
        37 to Pair("Guainía", "Inírida"),
        38 to Pair("La Guajira", "Albania y Fonseca"),
        39 to Pair("Magdalena", "Fundación y El Banco"),
        40 to Pair("Antioquia", "Bajo Cauca Antioqueño"),
        41 to Pair("Córdoba", "Lorica y Sahagún"),
        42 to Pair("Santander", "San Gil y Socorro"),
        43 to Pair("Valle del Cauca", "Palmira y Tuluá"),
        44 to Pair("Chocó", "Istmina y Tadó"),
        45 to Pair("Cauca", "Santander de Quilichao"),
        46 to Pair("Nariño", "Ipiales"),
        47 to Pair("Huila", "Pitalito y Garzón"),
        48 to Pair("Meta", "Granada y Acacías"),
        49 to Pair("Tolima", "Melgar y Honda"),
        50 to Pair("Bolívar", "Magangué y El Carmen de Bolívar"),
        51 to Pair("Atlántico", "Malambo y Sabanalarga"),
        52 to Pair("Cesar", "Codazzi y Bosconia"),
        53 to Pair("Boyacá", "Sogamoso y Chiquinquirá"),
        54 to Pair("Cundinamarca", "Girardot y Facatativá"),
        55 to Pair("Norte de Santander", "Ocaña y Pamplona"),
        56 to Pair("Casanare", "Aguazul y Villanueva"),
        57 to Pair("Arauca", "Tame y Fortul"),
        58 to Pair("Putumayo", "Orito y Valle del Guamuez"),
        59 to Pair("Nacional", "Nivel Central / MinIgualdad")
    )

    fun getGeoForDepartment(deptName: String): DepartmentGeo {
        return departments.find { it.name.equals(deptName, ignoreCase = true) }
            ?: departments.first { it.name == "Nacional" }
    }
}
