package app.kotoba

data class Kana(val symbol: String, val romaji: String)
data class KanjiLesson(
    val character: String,
    val keyword: String,
    val meaning: String,
    val onReadings: String,
    val kunReadings: String,
    val components: String,
    val mnemonic: String,
    val words: List<Pair<String, String>>,
    val sentence: String,
    val translation: String
)

object Curriculum {
    val hiragana = listOf(
        "あ:a","い:i","う:u","え:e","お:o","か:ka","き:ki","く:ku","け:ke","こ:ko",
        "さ:sa","し:shi","す:su","せ:se","そ:so","た:ta","ち:chi","つ:tsu","て:te","と:to",
        "な:na","に:ni","ぬ:nu","ね:ne","の:no","は:ha","ひ:hi","ふ:fu","へ:he","ほ:ho",
        "ま:ma","み:mi","む:mu","め:me","も:mo","や:ya","ゆ:yu","よ:yo",
        "ら:ra","り:ri","る:ru","れ:re","ろ:ro","わ:wa","を:wo","ん:n"
    ).map { it.split(":").let { p -> Kana(p[0], p[1]) } }

    val katakana = listOf(
        "ア:a","イ:i","ウ:u","エ:e","オ:o","カ:ka","キ:ki","ク:ku","ケ:ke","コ:ko",
        "サ:sa","シ:shi","ス:su","セ:se","ソ:so","タ:ta","チ:chi","ツ:tsu","テ:te","ト:to",
        "ナ:na","ニ:ni","ヌ:nu","ネ:ne","ノ:no","ハ:ha","ヒ:hi","フ:fu","ヘ:he","ホ:ho",
        "マ:ma","ミ:mi","ム:mu","メ:me","モ:mo","ヤ:ya","ユ:yu","ヨ:yo",
        "ラ:ra","リ:ri","ル:ru","レ:re","ロ:ro","ワ:wa","ヲ:wo","ン:n"
    ).map { it.split(":").let { p -> Kana(p[0], p[1]) } }

    // Introductory teaching sequence only; not a claim about corpus frequency.
    val starterKanji = listOf(
        KanjiLesson("人","person","person; human","ジン・ニン","ひと","A person-shaped character with two supporting strokes.","Picture two legs supporting a standing person.", listOf("人 (ひと)" to "person", "人口 (じんこう)" to "population"), "これは人です。", "This is a person."),
        KanjiLesson("日","sun / day","sun; day","ニチ・ジツ","ひ・か","A framed shape representing the sun.","Imagine the sun as a bright shape in the sky.", listOf("日本 (にほん)" to "Japan", "日曜日 (にちようび)" to "Sunday"), "日本です。", "It is Japan."),
        KanjiLesson("月","moon / month","moon; month","ゲツ・ガツ","つき","A curved shape associated with the moon.","Picture a crescent moon inside a simple outline.", listOf("月 (つき)" to "moon", "月曜日 (げつようび)" to "Monday"), "月です。", "It is the moon."),
        KanjiLesson("火","fire","fire","カ","ひ","The character depicts flickering flames.","Imagine two sparks rising from a central flame.", listOf("火 (ひ)" to "fire", "火山 (かざん)" to "volcano"), "これは火です。", "This is fire."),
        KanjiLesson("水","water","water","スイ","みず","A central stream with drops branching away.","Picture water flowing outward from a stream.", listOf("水 (みず)" to "water", "水曜日 (すいようび)" to "Wednesday"), "これは水です。", "This is water."),
        KanjiLesson("木","tree","tree; wood","モク・ボク","き・こ-","A trunk with branches and roots.","Picture a tree with a trunk, branches, and roots.", listOf("木 (き)" to "tree", "木曜日 (もくようび)" to "Thursday"), "これは木です。", "This is a tree."),
        KanjiLesson("金","metal / gold","gold; metal; money","キン・コン","かね・かな-","A metal-like form with a central structure.","Imagine a valuable metal ingot.", listOf("お金 (おかね)" to "money", "金曜日 (きんようび)" to "Friday"), "これは金です。", "This is gold / metal."),
        KanjiLesson("土","earth / soil","soil; ground","ド・ト","つち","A vertical mark rising from a ground line.","Picture a sprout or marker standing in soil.", listOf("土 (つち)" to "soil", "土曜日 (どようび)" to "Saturday"), "これは土です。", "This is soil."),
        KanjiLesson("山","mountain","mountain","サン","やま","Three peaks rising from a shared base.","Picture a mountain range with three peaks.", listOf("山 (やま)" to "mountain", "火山 (かざん)" to "volcano"), "日本の山です。", "It is a mountain in Japan."),
        KanjiLesson("川","river","river","セン","かわ","Three flowing vertical streams.","Picture three channels of a river.", listOf("川 (かわ)" to "river"), "これは川です。", "This is a river."),
        KanjiLesson("田","rice field","rice paddy; field","デン","た","A field divided into four plots.","Picture a paddy field seen from above.", listOf("田 (た)" to "rice field", "田んぼ (たんぼ)" to "rice paddy"), "これは田です。", "This is a rice field."),
        KanjiLesson("口","mouth / opening","mouth; opening","コウ・ク","くち","A square opening.","Picture an open mouth as a simple square.", listOf("口 (くち)" to "mouth", "入口 (いりぐち)" to "entrance"), "これは口です。", "This is a mouth.")
    )
}
