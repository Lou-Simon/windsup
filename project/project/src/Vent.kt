import androidx.compose.foundation.HorizontalScrollbar
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollbarAdapter
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.border
import androidx.compose.foundation.Canvas
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.ui.util.lerp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Navigation
import kotlin.math.abs

@Composable
fun EcranVent(
    lieuSelectionne: String,
    jourSelectionne: Int,
    onJourChange: (Int) -> Unit,
    uniteVent: String,
    uniteVague: String,
    uniteTemperature: String,
    colors: AppColors
) {
    val lieu = Database.getLieuById(lieuSelectionne)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.fondSombre)
            .verticalScroll(rememberScrollState())
    ) {
        EnTeteVent(lieuSelectionne, colors)

        lieu?.let { lieuActuel ->
            val lazyListState = rememberLazyListState()
            val max = 1.3f
            val min = 0.6f

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .padding(vertical = 16.dp),
                contentAlignment = Alignment.Center
            ) {
                LazyRow(
                    modifier = Modifier.fillMaxSize(),
                    state = lazyListState,
                    horizontalArrangement = Arrangement.spacedBy(40.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    contentPadding = PaddingValues(horizontal = 100.dp)
                ) {
                    items(lieuActuel.previsions.size) { index ->
                        val prevision = lieuActuel.previsions[index]
                        val info = lazyListState.layoutInfo.visibleItemsInfo.find { it.index == index }
                        val midScreen = lazyListState.layoutInfo.viewportEndOffset / 2f

                        if (info != null) {
                            val delta = abs(info.offset + info.size / 2f - midScreen)
                            val fraction = delta / midScreen
                            val scale = lerp(max, min, fraction).coerceIn(min, max)
                            val showBorder = fraction < 0.2f

                            LaunchedEffect(showBorder) {
                                if (showBorder && jourSelectionne != index) {
                                    onJourChange(index)
                                }
                            }

                            Box(
                                modifier = Modifier
                                    .graphicsLayer {
                                        scaleX = scale
                                        scaleY = scale
                                    }
                            ) {
                                CartePrevision(
                                    prevision = prevision,
                                    isSelected = showBorder,
                                    onClick = {
                                        onJourChange(index)
                                    },
                                    uniteVent = uniteVent,
                                    colors = colors
                                )
                            }
                        } else {
                            CartePrevision(
                                prevision = prevision,
                                isSelected = false,
                                onClick = {
                                    onJourChange(index)
                                },
                                uniteVent = uniteVent,
                                colors = colors
                            )
                        }
                    }
                }

                HorizontalScrollbar(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    adapter = rememberScrollbarAdapter(lazyListState)
                )
            }
        }

        lieu?.previsions?.getOrNull(jourSelectionne)?.let { previsionSelectionnee ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                if (previsionSelectionnee.previsionHoraire.isNotEmpty()) {
                    Text(
                        text = "Prévisions sur 9 heures",
                        color = colors.gris,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    GraphiquePrevisions(previsionSelectionnee.previsionHoraire, uniteVent, colors)
                }

                previsionSelectionnee.donneesMeteo?.let { donnees ->
                    SectionDonneesMeteo(donnees, uniteVent, uniteVague, uniteTemperature, colors)
                }
            }
        }
    }
}

@Composable
fun EnTeteVent(lieuSelectionne: String, colors: AppColors) {
    val lieu = Database.getLieuById(lieuSelectionne)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(colors.fondSombre)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = "Wind's up",
            color = colors.texte,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "${lieu?.nom ?: ""}, ${lieu?.region ?: ""}",
            color = colors.gris,
            fontSize = 14.sp
        )
        Text(
            text = "48.3904° N, 4.4861° W",
            color = colors.gris,
            fontSize = 12.sp
        )
    }
}

@Composable
fun CartePrevision(
    prevision: Prevision,
    isSelected: Boolean,
    onClick: () -> Unit,
    uniteVent: String,
    colors: AppColors
) {
    val vitesseAffichee = when (uniteVent) {
        "nds" -> prevision.vitesse
        "km/h" -> (prevision.vitesse * 1.852).toInt()
        "m/s" -> (prevision.vitesse * 0.514).toInt()
        else -> prevision.vitesse
    }

    Column(
        modifier = Modifier
            .width(100.dp)
            .height(160.dp)
            .clickable { onClick() }
            .background(
                color = if (isSelected) colors.carteSelectionnee else colors.fondCarte,
                shape = RoundedCornerShape(16.dp)
            )
            .border(
                width = if (isSelected) 3.dp else 0.dp,
                color = if (isSelected) colors.bordureSelection else Color.Transparent,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = prevision.jour,
            color = colors.texte,
            fontSize = 14.sp,
            fontWeight = FontWeight.Normal
        )
        Text(
            text = "${prevision.numero} juil.",
            color = colors.gris,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "$vitesseAffichee",
            color = colors.texte,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = uniteVent,
            color = colors.gris,
            fontSize = 14.sp,
            fontWeight = FontWeight.Normal
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = prevision.direction,
            color = colors.texte,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun GraphiquePrevisions(previsions: List<PrevisionHoraire>, uniteVent: String, colors: AppColors) {
    val maxVitesse = when (uniteVent) {
        "nds" -> 20
        "km/h" -> 40
        "m/s" -> 12
        else -> 20
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(250.dp)
            .background(colors.fondInformation, RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val largeur = size.width - 80f
            val hauteur = size.height - 60f
            val espacement = largeur / (previsions.size - 1).coerceAtLeast(1)

            // Fonction pour convertir vitesse en position Y
            fun yPos(vitesse: Int) = 30f + hauteur * (1 - vitesse.toFloat() / maxVitesse)

            // Lignes de référence
            listOf(0, maxVitesse / 2, maxVitesse).forEach { vitesse ->
                val y = yPos(vitesse)
                drawLine(
                    color = colors.gris.copy(alpha = 0.3f),
                    start = Offset(40f, y),
                    end = Offset(size.width - 40f, y),
                    strokeWidth = 1f
                )
            }

            // Courbe bleue
            val points = previsions.mapIndexed { index, prev ->
                val vitesse = when (uniteVent) {
                    "nds" -> prev.vitesse
                    "km/h" -> (prev.vitesse * 1.852).toInt()
                    "m/s" -> (prev.vitesse * 0.514).toInt()
                    else -> prev.vitesse
                }
                Offset(40f + index * espacement, yPos(vitesse))
            }

            for (i in 0 until points.size - 1) {
                drawLine(
                    color = colors.bordureSelection,
                    start = points[i],
                    end = points[i + 1],
                    strokeWidth = 3f,
                    cap = StrokeCap.Round
                )
            }
        }


        Column(modifier = Modifier.fillMaxSize()) {
            // Labels de vitesse
            listOf(maxVitesse, maxVitesse / 2, 0).forEachIndexed { index, vitesse ->
                Text(
                    text = "$vitesse",
                    color = colors.gris,
                    fontSize = 10.sp,
                    modifier = Modifier.padding(start = 5.dp, top = if (index == 0) 22.dp else 0.dp)
                )
                if (index < 2) Spacer(modifier = Modifier.weight(1f))
            }
        }

        // Labels d'heures
        Row(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .fillMaxWidth()
                .padding(start = 35.dp, bottom = 5.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            previsions.forEach { prev ->
                Text(
                    text = "${prev.heure}h",
                    color = colors.gris,
                    fontSize = 10.sp
                )
            }
        }
    }
}

@Composable
fun SectionDonneesMeteo(
    donnees: DonneesMeteo,
    uniteVent: String,
    uniteVague: String,
    uniteTemperature: String,
    colors: AppColors
) {

    val temperatureAffichee = when (uniteTemperature) {
        "°C" -> donnees.temperatureEau
        "°F" -> (donnees.temperatureEau * 9 / 5) + 32
        else -> donnees.temperatureEau
    }

    val vaguesAffichees = when (uniteVague) {
        "m" -> String.format("%.1f", donnees.vagues)
        "ft" -> String.format("%.1f", donnees.vagues * 3.281)
        else -> String.format("%.1f", donnees.vagues)
    }

    val ventAffiche = when (uniteVent) {
        "nds" -> donnees.vent
        "km/h" -> (donnees.vent * 1.852).toInt()
        "m/s" -> (donnees.vent * 0.514).toInt()
        else -> donnees.vent
    }

    val rafalesAffichees = when (uniteVent) {
        "nds" -> donnees.rafales
        "km/h" -> (donnees.rafales * 1.852).toInt()
        "m/s" -> (donnees.rafales * 0.514).toInt()
        else -> donnees.rafales
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(colors.fondSombre, RoundedCornerShape(16.dp))
            .padding(24.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            DonneeMeteoItem(
                valeur = "${donnees.pression}",
                unite = "hPa",
                label = "Pression",
                modifier = Modifier.fillMaxWidth().height(110.dp),
                colors = colors
            )

            DonneeMeteoItem(
                valeur = "$temperatureAffichee",
                unite = uniteTemperature,
                label = "Eau",
                modifier = Modifier.fillMaxWidth().height(110.dp),
                colors = colors
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .background(colors.fondInformation, RoundedCornerShape(8.dp))
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Vent",
                    color = colors.gris,
                    fontSize = 12.sp
                )
                Text(
                    text = "$ventAffiche$uniteVent",
                    color = colors.texte,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            DonneeMeteoItem(
                valeur = vaguesAffichees,
                unite = uniteVague,
                label = "Vagues",
                modifier = Modifier.fillMaxWidth().height(110.dp),
                colors = colors
            )

            DonneeMeteoItem(
                valeur = "${donnees.direction}",
                unite = "°",
                label = "Direction",
                modifier = Modifier.fillMaxWidth().height(110.dp),
                colors = colors,
                rotation = donnees.direction.toFloat()
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .background(colors.fondInformation, RoundedCornerShape(8.dp))
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Rafales",
                    color = colors.gris,
                    fontSize = 12.sp
                )
                Text(
                    text = "$rafalesAffichees$uniteVent",
                    color = Color(0xFFFF6B6B),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun DonneeMeteoItem(
    valeur: String,
    unite: String,
    label: String,
    modifier: Modifier = Modifier,
    colors: AppColors,
    rotation: Float? = null
) {
    Column(
        modifier = modifier
            .background(colors.fondInformation, RoundedCornerShape(8.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.Center
        ) {
            if (rotation != null) {
                Icon(
                    imageVector = Icons.Outlined.Navigation,
                    contentDescription = "Direction",
                    tint = colors.bordureSelection,
                    modifier = Modifier
                        .size(36.dp)
                        .graphicsLayer {
                            rotationZ = rotation
                        }
                )
                Spacer(modifier = Modifier.width(8.dp))
            }

            Text(
                text = valeur,
                color = colors.texte,
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = unite,
                color = colors.texte,
                fontSize = 18.sp,
                modifier = Modifier.padding(bottom = 6.dp)
            )
        }
        Text(
            text = label,
            color = colors.gris,
            fontSize = 13.sp
        )
    }
}