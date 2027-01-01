package com.example.hotsdraftadviser_kmp.dataclasses

import com.example.hotsdraftadviser_kmp.enums.Difficulty
import com.example.hotsdraftadviser_kmp.enums.GameOrigin
import com.example.hotsdraftadviser_kmp.enums.RoleEnum
import com.example.hotsdraftadviser_kmp.enums.TeamSide
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ChampRoleICVData(
    @SerialName("Role")
    val Role: String = "",
    @SerialName("Tier")
    val Tier: String = ""
)

@Serializable
data class ChampData(
    var key: Int = nextKey(),
    @SerialName("ChampName")
    val ChampName: String,
    @SerialName("ChampRole")
    val ChampRole: List<String>,
    @SerialName("ChampRoleAlt")
    val ChampRoleAlt: List<RoleEnum>,
    @SerialName("StrongAgainst")
    val StrongAgainst: List<StrongAgainstData>,
    @SerialName("WeakAgainst")
    val WeakAgainst: List<WeakAgainstData>,
    @SerialName("GoodTeamWith")
    val GoodTeamWith: List<GoodTeamWith>,
    @SerialName("MapScore")
    val MapScore: List<MapScoreData>,
    val mapFloat: Float = 0f,
    val fitTeam: Int = 0,
    val goodAgainstTeam: Int = 0,
    var scoreOwn: Int = 0,
    var scoreTheir: Int = 0,
    var isPicked: Boolean = false,
    var pickedBy: TeamSide = TeamSide.NONE,
    var isAFavoriteChamp: Boolean = false,
    var difficulty: Difficulty = Difficulty.EASY,
    var origin: GameOrigin? = null,
    var localName: String = ChampName,
    @SerialName("ChampRoleICV")
    val ChampRoleICV: List<ChampRoleICVData> = emptyList(),
    val current_winrate: String = "52.0%",
    val pickPos: Int = 0
) {
    companion object {
        private var keyCounter = 0
        private fun nextKey(): Int {
            keyCounter += 1
            return keyCounter
        }
    }

}

// Beispielhafte Instanz Ihrer ChampData-Klasse
val exampleChampDataSgtHammer = ChampData(
    key = 1,
    ChampName = "SgtHammer",
    ChampRole = listOf("assassine"),
    ChampRoleAlt = listOf(RoleEnum.ranged),
    StrongAgainst = listOf(
        StrongAgainstData("Illidan", 123),
        StrongAgainstData("Arthas", 423)
    ),
    WeakAgainst = listOf(
        WeakAgainstData("Genji", 42),
        WeakAgainstData("Tracer", 43)
    ),
    GoodTeamWith = listOf(
        GoodTeamWith("Johanna", 23),
        GoodTeamWith("Lt. Morales", 43)
    ),
    MapScore = listOf(
        MapScoreData("Türme des Unheils", 80),
        MapScoreData("Endstation Braxis", 75),
        MapScoreData("Verfluchtes Tal", 70)
    ),
    scoreOwn = 120,
    scoreTheir = 75,
    isPicked = false,
    pickedBy = TeamSide.NONE,
    isAFavoriteChamp = true,
    origin = GameOrigin.STARCRAFT,
    localName = "Seargent Hammer",
    difficulty = Difficulty.MEDIUM
)

val exampleChampDataAbathur = ChampData(
    key = 2,
    ChampName = "Abathur",
    ChampRole = listOf("support"),
    ChampRoleAlt = listOf(RoleEnum.support),
    StrongAgainst = listOf(
        StrongAgainstData("Hanzo", 123),
        StrongAgainstData("SgtHammer", 423)
    ),
    WeakAgainst = listOf(
        WeakAgainstData("Genji", 42),
        WeakAgainstData("Tyrande", 43)
    ),
    GoodTeamWith = listOf(
        GoodTeamWith("Illidan", 23),
        GoodTeamWith("Tyrael", 43)
    ),
    MapScore = listOf(
        MapScoreData("Verfluchtes Tal", 80),
        MapScoreData("Türme des Unheils", 75),
        MapScoreData("Schlachtfeld der Ewigkeit", 70)
    ),
    scoreOwn = 55,
    scoreTheir = 135,
    isPicked = false,
    pickedBy = TeamSide.NONE,
    isAFavoriteChamp = true,
    origin = GameOrigin.STARCRAFT,
    localName = "Abathur",
    difficulty = Difficulty.EXTREME
)

val exampleChampDataAuriel = ChampData(
    key = 3,
    ChampName = "Auriel",
    ChampRole = listOf("heal"),
    ChampRoleAlt = listOf(RoleEnum.heal),
    StrongAgainst = listOf(
        StrongAgainstData("Lunara", 123),
        StrongAgainstData("SgtHammer", 423)
    ),
    WeakAgainst = listOf(
        WeakAgainstData("Tyrael", 64),
        WeakAgainstData("Tyrande", 43)
    ),
    GoodTeamWith = listOf(
        GoodTeamWith("Illidan", 23),
        GoodTeamWith("Tyrael", 43)
    ),
    MapScore = listOf(
        MapScoreData("Verfluchtes Tal", 80),
        MapScoreData("Türme des Unheils", 75),
        MapScoreData("Schlachtfeld der Ewigkeit", 70)
    ),
    scoreOwn = 75,
    scoreTheir = 123,
    isPicked = false,
    pickedBy = TeamSide.NONE,
    isAFavoriteChamp = true,
    origin = GameOrigin.DIABLO,
    localName = "Auriel",
    difficulty = Difficulty.HARD
)