// Screen.kt
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.Settings

data class AppColors(
    val fondSombre: Color,
    val fondCarte: Color,
    val carteSelectionnee: Color,
    val bordureSelection: Color,
    val fondInformation: Color,
    val gris: Color,
    val texte: Color,
    val switchActive: Color
)

fun getThemeColors(theme: String): AppColors {
    if (theme == "clair") {
        return AppColors(
            fondSombre = Color(0xFFF5F5F5),
            fondCarte = Color(0xFFFFFFFF),
            carteSelectionnee = Color(0xFFE3F2FD),
            bordureSelection = Color(0xFF3B82F6),
            fondInformation = Color(0xFFFAFAFA),
            gris = Color(0xFF64748B),
            texte = Color(0xFF1E293B),
            switchActive = Color(0xFF64748B)
        )
    } else {
        return AppColors(
            fondSombre = Color(0xFF0D1C30),
            fondCarte = Color(0xFF183050),
            carteSelectionnee = Color(0xFF25517A),
            bordureSelection = Color(0xFF3B82F6),
            fondInformation = Color(0xFF0B192C),
            gris = Color(0xFF94A3B8),
            texte = Color.White,
            switchActive = Color(0xFF3B82F6)
        )
    }
}

@Composable
fun IconeVent(isSelected: Boolean, colors: AppColors) {
    Icon(
        imageVector = Icons.Default.Air,
        contentDescription = "Vent",
        tint = if (isSelected) colors.bordureSelection else colors.gris,
        modifier = Modifier.size(24.dp)
    )
}

@Composable
fun IconeReglages(isSelected: Boolean, colors: AppColors) {
    Icon(
        imageVector = Icons.Default.Settings,
        contentDescription = "Réglages",
        tint = if (isSelected) colors.bordureSelection else colors.gris,
        modifier = Modifier.size(24.dp)
    )
}

@Composable
fun BarreNavigation(
    ecranActuel: Ecran,
    onEcranChange: (Ecran) -> Unit,
    colors:AppColors
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(colors.fondSombre)
            .padding(vertical = 12.dp, horizontal = 40.dp),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier
                .clickable { onEcranChange(Ecran.VENT) }
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            IconeVent(isSelected = ecranActuel == Ecran.VENT, colors = colors)
            Text(
                text = "Vent",
                color = if (ecranActuel == Ecran.VENT) colors.bordureSelection else colors.gris,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )
        }

        Column(
            modifier = Modifier
                .clickable { onEcranChange(Ecran.REGLAGES) }
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            IconeReglages(isSelected = ecranActuel == Ecran.REGLAGES, colors = colors)
            Text(
                text = "Réglages",
                color = if (ecranActuel == Ecran.REGLAGES) colors.bordureSelection else colors.gris,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun Screen() {
    var appState by remember { mutableStateOf(AppState()) }

    val colors = getThemeColors(appState.themeSelectionne)

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(colors.fondSombre)
        ) {
            Box(modifier = Modifier.weight(1f)) {
                when (appState.ecranActuel) {
                    Ecran.VENT -> EcranVent(
                        lieuSelectionne = appState.lieuSelectionne,
                        jourSelectionne = appState.jourSelectionne,
                        onJourChange = { index ->
                            appState = appState.copy(jourSelectionne = index)
                        },
                        uniteVent = appState.uniteVentSelectionnee,
                        uniteVague = appState.uniteVagueSelectionnee,
                        uniteTemperature = appState.uniteTemperatureSelectionnee,
                        colors = colors
                    )
                    Ecran.REGLAGES -> EcranReglages(
                        lieuSelectionne = appState.lieuSelectionne,
                        onLieuChange = { newId ->
                            appState = appState.copy(lieuSelectionne = newId)
                        },
                        themeSelectionne = appState.themeSelectionne,
                        onThemeChange = { nouveauTheme ->
                            appState = appState.copy(themeSelectionne = nouveauTheme)
                        },
                        uniteVentSelectionnee = appState.uniteVentSelectionnee,
                        onUniteVentChange = { nouvelleUnite ->
                            appState = appState.copy(uniteVentSelectionnee = nouvelleUnite)
                        },
                        uniteVagueSelectionnee = appState.uniteVagueSelectionnee,
                        onUniteVagueChange = { nouvelleUnite ->
                            appState = appState.copy(uniteVagueSelectionnee = nouvelleUnite)
                        },
                        uniteTemperatureSelectionnee = appState.uniteTemperatureSelectionnee,
                        onUniteTemperatureChange = { nouvelleUnite ->
                            appState = appState.copy(uniteTemperatureSelectionnee = nouvelleUnite)
                        },
                        colors = colors
                    )
                }
            }

            Divider(
                modifier = Modifier.fillMaxWidth(),
                thickness = 1.dp,
                color = colors.gris.copy(alpha = 0.2f)
            )

            BarreNavigation(
                ecranActuel = appState.ecranActuel,
                onEcranChange = { nouvelEcran ->
                    appState = appState.copy(ecranActuel = nouvelEcran)
                },
                colors = colors

            )
        }
    }
}