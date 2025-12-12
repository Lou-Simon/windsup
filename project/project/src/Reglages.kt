// Reglages.kt
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.outlined.Navigation
import androidx.compose.material3.Icon
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material.icons.filled.Bedtime
@Composable
fun EnTeteReglages(colors: AppColors) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(colors.fondSombre)
            .padding(16.dp)
    ) {
        Text(
            text = "Réglages",
            color = colors.texte,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun EcranReglages(
    lieuSelectionne: String,
    onLieuChange: (String) -> Unit,
    themeSelectionne: String = "sombre",
    onThemeChange: (String) -> Unit = {},
    uniteVentSelectionnee: String = "nds",
    onUniteVentChange: (String) -> Unit = {},
    uniteVagueSelectionnee: String = "m",
    onUniteVagueChange: (String) -> Unit = {},
    uniteTemperatureSelectionnee: String = "°C",
    onUniteTemperatureChange: (String) -> Unit = {},
    colors: AppColors
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.fondSombre)
            .padding(16.dp)
    ) {
        EnTeteReglages(colors)

        Spacer(Modifier.height(20.dp))

        Text(
            text = "Localisation favorite".uppercase(),
            color = colors.gris,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(12.dp))

        val lieux = Database.lieux
        lieux.forEachIndexed { index, lieu ->
            CarteSelectionLieu(
                lieu = lieu,
                isSelected = lieu.id == lieuSelectionne,
                onSelect = { onLieuChange(lieu.id) },
                topRounded = index == 0,
                bottomRounded = index == lieux.lastIndex,
                colors = colors
            )
        }

        Spacer(Modifier.height(30.dp))

        Text(
            text = "Apparence".uppercase(),
            color = colors.gris,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(12.dp))

        CarteApparence(
            themeSelectionne = themeSelectionne,
            onThemeChange = onThemeChange,
            topRounded = true,
            bottomRounded = true,
            colors = colors
        )

        Spacer(Modifier.height(12.dp))
        Spacer(Modifier.height(12.dp))


        Text(
            text = "Unités".uppercase(),
            color = colors.gris,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(12.dp))


        CarteUnite(
            titre = "Vent",
            uniteSelectionnee = uniteVentSelectionnee,
            onUniteChange = onUniteVentChange,
            options = listOf("nds", "km/h", "m/s"),
            topRounded = true,
            bottomRounded = false,
            colors = colors
        )

        CarteUnite(
            titre = "Vagues",
            uniteSelectionnee = uniteVagueSelectionnee,
            onUniteChange = onUniteVagueChange,
            options = listOf("m", "ft"),
            topRounded = false,
            bottomRounded = false,
            colors = colors
        )

        CarteUnite(
            titre = "Température",
            uniteSelectionnee = uniteTemperatureSelectionnee,
            onUniteChange = onUniteTemperatureChange,
            options = listOf("°C", "°F"),
            topRounded = false,
            bottomRounded = true,
            colors = colors
        )
    }
}

@Composable
fun CarteSelectionLieu(
    lieu: Lieu,
    isSelected: Boolean,
    onSelect: () -> Unit,
    topRounded: Boolean = false,
    bottomRounded: Boolean = false,
    colors: AppColors
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(
                RoundedCornerShape(
                    topStart = if (topRounded) 26.dp else 0.dp,
                    topEnd = if (topRounded) 26.dp else 0.dp,
                    bottomStart = if (bottomRounded) 26.dp else 0.dp,
                    bottomEnd = if (bottomRounded) 26.dp else 0.dp
                )
            )
            .clickable { onSelect() }
            .background(colors.fondCarte)
            .padding(horizontal = 18.dp, vertical = 16.dp)
        ,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = lieu.nom,
            color = colors.texte,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold
        )

        RadioButton(
            selected = isSelected,
            onClick = { onSelect() },
            colors = RadioButtonDefaults.colors(
                selectedColor = colors.bordureSelection,
                unselectedColor = colors.gris
            )
        )
    }
}

@Composable
fun CarteApparence(
    themeSelectionne: String,
    onThemeChange: (String) -> Unit,
    topRounded: Boolean = false,
    bottomRounded: Boolean = false,
    colors: AppColors
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(
                RoundedCornerShape(
                    topStart = if (topRounded) 26.dp else 0.dp,
                    topEnd = if (topRounded) 26.dp else 0.dp,
                    bottomStart = if (bottomRounded) 26.dp else 0.dp,
                    bottomEnd = if (bottomRounded) 26.dp else 0.dp
                )
            )
            .background(colors.fondCarte)
            .padding(horizontal = 18.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = "Thème",
            color = colors.texte,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold
        )

        SwitchTheme(
            themeSelectionne = themeSelectionne,
            onThemeChange = onThemeChange,
            colors = colors
        )
    }
}

@Composable
fun SwitchTheme(
    themeSelectionne: String,
    onThemeChange: (String) -> Unit,
    colors: AppColors
) {
    val offsetX = if (themeSelectionne == "clair") 4.dp else 94.dp

    Box(
        modifier = Modifier
            .width(190.dp)
            .height(44.dp)
            .clip(RoundedCornerShape(7.dp))
            .background(colors.fondSombre)
            .padding(4.dp)
    ) {
        Box(
            modifier = Modifier
                .offset(x = offsetX)
                .width(92.dp)
                .height(36.dp)
                .clip(RoundedCornerShape(7.dp))
                .background(colors.switchActive)
        )

        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clickable { onThemeChange("clair") },
                contentAlignment = Alignment.Center
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.WbSunny,
                        contentDescription = "Clair",
                        tint = if (themeSelectionne == "clair") Color.White else colors.gris,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "Clair",
                        color = if (themeSelectionne == "clair") Color.White else colors.gris,
                        fontSize = 15.sp,
                    )
                }
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clickable { onThemeChange("sombre") },
                contentAlignment = Alignment.Center
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.Bedtime,
                        contentDescription = "Clair",
                        tint = if (themeSelectionne == "clair") colors.gris else Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "Sombre",
                        color = if (themeSelectionne == "sombre") Color.White else colors.texte.copy(alpha = 0.6f),
                        fontSize = 15.sp,
                    )
                }
            }
        }
    }
}

@Composable
fun CarteUnite(
    titre: String,
    uniteSelectionnee: String,
    onUniteChange: (String) -> Unit,
    options: List<String>,
    topRounded: Boolean = false,
    bottomRounded: Boolean = false,
    colors: AppColors
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(
                RoundedCornerShape(
                    topStart = if (topRounded) 26.dp else 0.dp,
                    topEnd = if (topRounded) 26.dp else 0.dp,
                    bottomStart = if (bottomRounded) 26.dp else 0.dp,
                    bottomEnd = if (bottomRounded) 26.dp else 0.dp
                )
            )
            .background(colors.fondCarte)
            .padding(horizontal = 18.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = titre,
            color = colors.texte,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold
        )

        when (options.size) {
            2 -> SwitchUnite2Options(
                uniteSelectionnee = uniteSelectionnee,
                onUniteChange = onUniteChange,
                option1 = options[0],
                option2 = options[1],
                colors = colors
            )
            3 -> SwitchUnite3Options(
                uniteSelectionnee = uniteSelectionnee,
                onUniteChange = onUniteChange,
                option1 = options[0],
                option2 = options[1],
                option3 = options[2],
                colors = colors
            )
        }
    }
}@Composable
fun SwitchUnite2Options(
    uniteSelectionnee: String,
    onUniteChange: (String) -> Unit,
    option1: String,
    option2: String,
    colors: AppColors
) {
    val offsetX = if (uniteSelectionnee == option1) 4.dp else 75.dp
    val largeurTotale = 150.dp
    val largeurOption = 71.dp

    Box(
        modifier = Modifier
            .width(largeurTotale)
            .height(44.dp)
            .clip(RoundedCornerShape(7.dp))
            .background(colors.fondSombre)
            .padding(4.dp)
    ) {
        Box(
            modifier = Modifier
                .offset(x = offsetX)
                .width(largeurOption)
                .height(36.dp)
                .clip(RoundedCornerShape(7.dp))
                .background(colors.switchActive)
        )

        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clickable { onUniteChange(option1) },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = option1,
                    color = if (uniteSelectionnee == option1) Color.White else colors.gris,
                    fontSize = 15.sp,
                    fontWeight = if (uniteSelectionnee == option1) FontWeight.SemiBold else FontWeight.Normal
                )
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clickable { onUniteChange(option2) },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = option2,
                    color = if (uniteSelectionnee == option2) Color.White else colors.gris,
                    fontSize = 15.sp,
                    fontWeight = if (uniteSelectionnee == option2) FontWeight.SemiBold else FontWeight.Normal
                )
            }
        }
    }
}

@Composable
fun SwitchUnite3Options(
    uniteSelectionnee: String,
    onUniteChange: (String) -> Unit,
    option1: String,
    option2: String,
    option3: String,
    colors: AppColors
) {
    val offsetX = when (uniteSelectionnee) {
        option1 -> 4.dp
        option2 -> 70.dp
        option3 -> 136.dp
        else -> 4.dp
    }
    val largeurTotale = 202.dp
    val largeurOption = 62.dp

    Box(
        modifier = Modifier
            .width(largeurTotale)
            .height(44.dp)
            .clip(RoundedCornerShape(7.dp))
            .background(colors.fondSombre)
            .padding(4.dp)
    ) {
        Box(
            modifier = Modifier
                .offset(x = offsetX)
                .width(largeurOption)
                .height(36.dp)
                .clip(RoundedCornerShape(7.dp))
                .background(colors.switchActive)
        )

        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clickable { onUniteChange(option1) },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = option1,
                    color = if (uniteSelectionnee == option1) Color.White else colors.gris,
                    fontSize = 15.sp,
                    fontWeight = if (uniteSelectionnee == option1) FontWeight.SemiBold else FontWeight.Normal
                )
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clickable { onUniteChange(option2) },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = option2,
                    color = if (uniteSelectionnee == option2) Color.White else colors.gris,
                    fontSize = 15.sp,
                    fontWeight = if (uniteSelectionnee == option2) FontWeight.SemiBold else FontWeight.Normal
                )
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clickable { onUniteChange(option3) },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = option3,
                    color = if (uniteSelectionnee == option3) Color.White else colors.gris,
                    fontSize = 15.sp,
                    fontWeight = if (uniteSelectionnee == option3) FontWeight.SemiBold else FontWeight.Normal
                )
            }
        }
    }
}