enum class Ecran {
    VENT, REGLAGES
}

data class Lieu(
    val id: String,
    val nom: String,
    val region: String,
    val previsions: List<Prevision>
)

data class Prevision(
    val jour: String,
    val numero: Int,
    val mois: String,
    val vitesse: Int,
    val direction: String,
    val previsionHoraire: List<PrevisionHoraire> = emptyList(),
    val donneesMeteo: DonneesMeteo? = null
)

data class PrevisionHoraire(
    val heure: Int,
    val vitesse: Int
)

//Valeurs de base des données météo
data class DonneesMeteo(
    val pression: Int,        // hPa
    val vagues: Float,        // m
    val temperatureEau: Int,  // °C
    val direction: Int,       // degrés
    val vent: Int,            // nœuds
    val rafales: Int          // nœuds
)

data class UniteVent(val id: String, val label: String)
data class UniteVague(val id: String, val label: String)
data class UniteTemperature(val id: String, val label: String)

data class AppState(
    val ecranActuel: Ecran = Ecran.VENT,
    val lieuSelectionne: String = "brest",
    val jourSelectionne: Int = 0,
    val themeSelectionne: String = "sombre",
    val uniteVentSelectionnee: String = "nds",
    val uniteVagueSelectionnee: String = "m",
    val uniteTemperatureSelectionnee: String = "°C"
)



object Database {
    val lieux = listOf(
        Lieu(
            id = "brest",
            nom = "Brest",
            region = "Bretagne",
            previsions = listOf(
                // Mercredi 17
                Prevision("Mercredi", 17, "juil.", 8, "SO",
                    previsionHoraire = listOf(
                        PrevisionHoraire(9, 7),
                        PrevisionHoraire(10, 7),
                        PrevisionHoraire(11, 8),
                        PrevisionHoraire(12, 9),
                        PrevisionHoraire(13, 10),
                        PrevisionHoraire(14, 9),
                        PrevisionHoraire(15, 8),
                        PrevisionHoraire(16, 7)
                    ),
                    donneesMeteo = DonneesMeteo(
                        pression = 1012,
                        vagues = 1.2f,
                        temperatureEau = 18,
                        direction = 270,
                        vent = 10,
                        rafales = 19
                    )
                ),
                // Jeudi 18
                Prevision("Jeudi", 18, "juil.", 14, "NNE",
                    previsionHoraire = listOf(
                        PrevisionHoraire(9, 12),
                        PrevisionHoraire(10, 13),
                        PrevisionHoraire(11, 14),
                        PrevisionHoraire(12, 15),
                        PrevisionHoraire(13, 15),
                        PrevisionHoraire(14, 14),
                        PrevisionHoraire(15, 13),
                        PrevisionHoraire(16, 12)
                    ),
                    donneesMeteo = DonneesMeteo(
                        pression = 1015,
                        vagues = 1.8f,
                        temperatureEau = 17,
                        direction = 25,
                        vent = 14,
                        rafales = 22
                    )
                ),
                // Vendredi 19
                Prevision("Vendredi", 19, "juil.", 16, "NE",
                    previsionHoraire = listOf(
                        PrevisionHoraire(9, 14),
                        PrevisionHoraire(10, 15),
                        PrevisionHoraire(11, 16),
                        PrevisionHoraire(12, 17),
                        PrevisionHoraire(13, 17),
                        PrevisionHoraire(14, 16),
                        PrevisionHoraire(15, 15),
                        PrevisionHoraire(16, 14)
                    ),
                    donneesMeteo = DonneesMeteo(
                        pression = 1018,
                        vagues = 2.1f,
                        temperatureEau = 17,
                        direction = 45,
                        vent = 16,
                        rafales = 25
                    )
                ),
                // Samedi 20
                Prevision("Samedi", 20, "juil.", 12, "E",
                    previsionHoraire = listOf(
                        PrevisionHoraire(9, 11),
                        PrevisionHoraire(10, 11),
                        PrevisionHoraire(11, 12),
                        PrevisionHoraire(12, 13),
                        PrevisionHoraire(13, 13),
                        PrevisionHoraire(14, 12),
                        PrevisionHoraire(15, 11),
                        PrevisionHoraire(16, 10)
                    ),
                    donneesMeteo = DonneesMeteo(
                        pression = 1020,
                        vagues = 1.5f,
                        temperatureEau = 18,
                        direction = 90,
                        vent = 12,
                        rafales = 18
                    )
                ),
                // Dimanche 21
                Prevision("Dimanche", 21, "juil.", 6, "SE",
                    previsionHoraire = listOf(
                        PrevisionHoraire(9, 5),
                        PrevisionHoraire(10, 5),
                        PrevisionHoraire(11, 6),
                        PrevisionHoraire(12, 7),
                        PrevisionHoraire(13, 7),
                        PrevisionHoraire(14, 6),
                        PrevisionHoraire(15, 6),
                        PrevisionHoraire(16, 5)
                    ),
                    donneesMeteo = DonneesMeteo(
                        pression = 1022,
                        vagues = 0.8f,
                        temperatureEau = 19,
                        direction = 135,
                        vent = 6,
                        rafales = 10
                    )
                ),
                // Lundi 22
                Prevision("Lundi", 22, "juil.", 10, "S",
                    previsionHoraire = listOf(
                        PrevisionHoraire(9, 9),
                        PrevisionHoraire(10, 9),
                        PrevisionHoraire(11, 10),
                        PrevisionHoraire(12, 11),
                        PrevisionHoraire(13, 11),
                        PrevisionHoraire(14, 10),
                        PrevisionHoraire(15, 10),
                        PrevisionHoraire(16, 9)
                    ),
                    donneesMeteo = DonneesMeteo(
                        pression = 1019,
                        vagues = 1.0f,
                        temperatureEau = 19,
                        direction = 180,
                        vent = 10,
                        rafales = 15
                    )
                ),
                // Mardi 23
                Prevision("Mardi", 23, "juil.", 15, "SO",
                    previsionHoraire = listOf(
                        PrevisionHoraire(9, 13),
                        PrevisionHoraire(10, 14),
                        PrevisionHoraire(11, 15),
                        PrevisionHoraire(12, 16),
                        PrevisionHoraire(13, 16),
                        PrevisionHoraire(14, 15),
                        PrevisionHoraire(15, 14),
                        PrevisionHoraire(16, 13)
                    ),
                    donneesMeteo = DonneesMeteo(
                        pression = 1016,
                        vagues = 1.6f,
                        temperatureEau = 18,
                        direction = 225,
                        vent = 15,
                        rafales = 23
                    )
                )
            )
        ),
        Lieu(
            id = "crozon",
            nom = "Crozon",
            region = "Bretagne",
            previsions = listOf(
                Prevision("Mercredi", 17, "juil.", 12, "O",
                    previsionHoraire = listOf(
                        PrevisionHoraire(9, 11),
                        PrevisionHoraire(10, 11),
                        PrevisionHoraire(11, 12),
                        PrevisionHoraire(12, 13),
                        PrevisionHoraire(13, 13),
                        PrevisionHoraire(14, 12),
                        PrevisionHoraire(15, 12),
                        PrevisionHoraire(16, 11)
                    ),
                    donneesMeteo = DonneesMeteo(
                        pression = 1013,
                        vagues = 1.5f,
                        temperatureEau = 17,
                        direction = 270,
                        vent = 12,
                        rafales = 20
                    )
                ),
                Prevision("Jeudi", 18, "juil.", 18, "NO",
                    previsionHoraire = listOf(
                        PrevisionHoraire(9, 16),
                        PrevisionHoraire(10, 17),
                        PrevisionHoraire(11, 18),
                        PrevisionHoraire(12, 19),
                        PrevisionHoraire(13, 19),
                        PrevisionHoraire(14, 18),
                        PrevisionHoraire(15, 17),
                        PrevisionHoraire(16, 16)
                    ),
                    donneesMeteo = DonneesMeteo(
                        pression = 1016,
                        vagues = 2.3f,
                        temperatureEau = 16,
                        direction = 315,
                        vent = 18,
                        rafales = 28
                    )
                ),
                Prevision("Vendredi", 19, "juil.", 20, "N",
                    previsionHoraire = listOf(
                        PrevisionHoraire(9, 18),
                        PrevisionHoraire(10, 19),
                        PrevisionHoraire(11, 20),
                        PrevisionHoraire(12, 21),
                        PrevisionHoraire(13, 21),
                        PrevisionHoraire(14, 20),
                        PrevisionHoraire(15, 19),
                        PrevisionHoraire(16, 18)
                    ),
                    donneesMeteo = DonneesMeteo(
                        pression = 1019,
                        vagues = 2.8f,
                        temperatureEau = 16,
                        direction = 360,
                        vent = 20,
                        rafales = 32
                    )
                ),
                Prevision("Samedi", 20, "juil.", 15, "NE",
                    previsionHoraire = listOf(
                        PrevisionHoraire(9, 14),
                        PrevisionHoraire(10, 14),
                        PrevisionHoraire(11, 15),
                        PrevisionHoraire(12, 16),
                        PrevisionHoraire(13, 16),
                        PrevisionHoraire(14, 15),
                        PrevisionHoraire(15, 14),
                        PrevisionHoraire(16, 13)
                    ),
                    donneesMeteo = DonneesMeteo(
                        pression = 1021,
                        vagues = 2.0f,
                        temperatureEau = 17,
                        direction = 45,
                        vent = 15,
                        rafales = 24
                    )
                ),
                Prevision("Dimanche", 21, "juil.", 8, "E",
                    previsionHoraire = listOf(
                        PrevisionHoraire(9, 7),
                        PrevisionHoraire(10, 7),
                        PrevisionHoraire(11, 8),
                        PrevisionHoraire(12, 9),
                        PrevisionHoraire(13, 9),
                        PrevisionHoraire(14, 8),
                        PrevisionHoraire(15, 8),
                        PrevisionHoraire(16, 7)
                    ),
                    donneesMeteo = DonneesMeteo(
                        pression = 1023,
                        vagues = 1.0f,
                        temperatureEau = 18,
                        direction = 90,
                        vent = 8,
                        rafales = 12
                    )
                ),
                Prevision("Lundi", 22, "juil.", 11, "SE",
                    previsionHoraire = listOf(
                        PrevisionHoraire(9, 10),
                        PrevisionHoraire(10, 10),
                        PrevisionHoraire(11, 11),
                        PrevisionHoraire(12, 12),
                        PrevisionHoraire(13, 12),
                        PrevisionHoraire(14, 11),
                        PrevisionHoraire(15, 11),
                        PrevisionHoraire(16, 10)
                    ),
                    donneesMeteo = DonneesMeteo(
                        pression = 1020,
                        vagues = 1.3f,
                        temperatureEau = 18,
                        direction = 135,
                        vent = 11,
                        rafales = 17
                    )
                ),
                Prevision("Mardi", 23, "juil.", 17, "O",
                    previsionHoraire = listOf(
                        PrevisionHoraire(9, 15),
                        PrevisionHoraire(10, 16),
                        PrevisionHoraire(11, 17),
                        PrevisionHoraire(12, 18),
                        PrevisionHoraire(13, 18),
                        PrevisionHoraire(14, 17),
                        PrevisionHoraire(15, 16),
                        PrevisionHoraire(16, 15)
                    ),
                    donneesMeteo = DonneesMeteo(
                        pression = 1017,
                        vagues = 2.1f,
                        temperatureEau = 17,
                        direction = 270,
                        vent = 17,
                        rafales = 26
                    )
                )
            )
        ),
        Lieu(
            id = "port_la_foret",
            nom = "Port-La-Forêt",
            region = "Bretagne",
            previsions = listOf(
                Prevision("Mercredi", 17, "juil.", 6, "S",
                    previsionHoraire = listOf(
                        PrevisionHoraire(9, 5),
                        PrevisionHoraire(10, 5),
                        PrevisionHoraire(11, 6),
                        PrevisionHoraire(12, 7),
                        PrevisionHoraire(13, 7),
                        PrevisionHoraire(14, 6),
                        PrevisionHoraire(15, 6),
                        PrevisionHoraire(16, 5)
                    ),
                    donneesMeteo = DonneesMeteo(
                        pression = 1014,
                        vagues = 0.6f,
                        temperatureEau = 19,
                        direction = 180,
                        vent = 6,
                        rafales = 11
                    )
                ),
                Prevision("Jeudi", 18, "juil.", 10, "SO",
                    previsionHoraire = listOf(
                        PrevisionHoraire(9, 9),
                        PrevisionHoraire(10, 9),
                        PrevisionHoraire(11, 10),
                        PrevisionHoraire(12, 11),
                        PrevisionHoraire(13, 11),
                        PrevisionHoraire(14, 10),
                        PrevisionHoraire(15, 10),
                        PrevisionHoraire(16, 9)
                    ),
                    donneesMeteo = DonneesMeteo(
                        pression = 1016,
                        vagues = 1.0f,
                        temperatureEau = 18,
                        direction = 225,
                        vent = 10,
                        rafales = 16
                    )
                ),
                Prevision("Vendredi", 19, "juil.", 12, "O",
                    previsionHoraire = listOf(
                        PrevisionHoraire(9, 11),
                        PrevisionHoraire(10, 11),
                        PrevisionHoraire(11, 12),
                        PrevisionHoraire(12, 13),
                        PrevisionHoraire(13, 13),
                        PrevisionHoraire(14, 12),
                        PrevisionHoraire(15, 12),
                        PrevisionHoraire(16, 11)
                    ),
                    donneesMeteo = DonneesMeteo(
                        pression = 1019,
                        vagues = 1.3f,
                        temperatureEau = 18,
                        direction = 270,
                        vent = 12,
                        rafales = 19
                    )
                ),
                Prevision("Samedi", 20, "juil.", 9, "NO",
                    previsionHoraire = listOf(
                        PrevisionHoraire(9, 8),
                        PrevisionHoraire(10, 8),
                        PrevisionHoraire(11, 9),
                        PrevisionHoraire(12, 10),
                        PrevisionHoraire(13, 10),
                        PrevisionHoraire(14, 9),
                        PrevisionHoraire(15, 9),
                        PrevisionHoraire(16, 8)
                    ),
                    donneesMeteo = DonneesMeteo(
                        pression = 1021,
                        vagues = 0.9f,
                        temperatureEau = 18,
                        direction = 315,
                        vent = 9,
                        rafales = 14
                    )
                ),
                Prevision("Dimanche", 21, "juil.", 4, "N",
                    previsionHoraire = listOf(
                        PrevisionHoraire(9, 3),
                        PrevisionHoraire(10, 4),
                        PrevisionHoraire(11, 4),
                        PrevisionHoraire(12, 5),
                        PrevisionHoraire(13, 5),
                        PrevisionHoraire(14, 4),
                        PrevisionHoraire(15, 4),
                        PrevisionHoraire(16, 3)
                    ),
                    donneesMeteo = DonneesMeteo(
                        pression = 1023,
                        vagues = 0.4f,
                        temperatureEau = 19,
                        direction = 360,
                        vent = 4,
                        rafales = 7
                    )
                ),
                Prevision("Lundi", 22, "juil.", 8, "NE",
                    previsionHoraire = listOf(
                        PrevisionHoraire(9, 7),
                        PrevisionHoraire(10, 7),
                        PrevisionHoraire(11, 8),
                        PrevisionHoraire(12, 9),
                        PrevisionHoraire(13, 9),
                        PrevisionHoraire(14, 8),
                        PrevisionHoraire(15, 8),
                        PrevisionHoraire(16, 7)
                    ),
                    donneesMeteo = DonneesMeteo(
                        pression = 1020,
                        vagues = 0.7f,
                        temperatureEau = 19,
                        direction = 45,
                        vent = 8,
                        rafales = 12
                    )
                ),
                Prevision("Mardi", 23, "juil.", 11, "S",
                    previsionHoraire = listOf(
                        PrevisionHoraire(9, 10),
                        PrevisionHoraire(10, 10),
                        PrevisionHoraire(11, 11),
                        PrevisionHoraire(12, 12),
                        PrevisionHoraire(13, 12),
                        PrevisionHoraire(14, 11),
                        PrevisionHoraire(15, 11),
                        PrevisionHoraire(16, 10)
                    ),
                    donneesMeteo = DonneesMeteo(
                        pression = 1017,
                        vagues = 1.1f,
                        temperatureEau = 19,
                        direction = 180,
                        vent = 11,
                        rafales = 17
                    )
                )
            )
        )
    )

    fun getLieuById(id: String): Lieu? = lieux.find { it.id == id }
}