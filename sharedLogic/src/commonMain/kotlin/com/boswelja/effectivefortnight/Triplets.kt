package com.boswelja.effectivefortnight

val KANA_TRIPLETS = setOf(
    // W..
    Triplet("wa", "わ", "ワ"),
    Triplet("wo", "を", "ヲ"),
    Triplet("n", "ん", "ン"),
    // R..
    Triplet("ra", "ら", "ラ"),
    Triplet("ri", "り", "リ"),
    Triplet("ru", "る", "ル"),
    Triplet("re", "れ", "レ"),
    Triplet("ro", "ろ", "ロ"),
    // Y..
    Triplet("ya", "や", "ヤ"),
    Triplet("yu", "ゆ", "ユ"),
    Triplet("yo", "よ", "ヨ"),
    // M..
    Triplet("ma", "ま", "マ"),
    Triplet("mi", "み", "ミ"),
    Triplet("mu", "む", "ム"),
    Triplet("me", "め", "メ"),
    Triplet("mo", "も", "モ"),
    // H..
    Triplet("ha", "は", "ハ"),
    Triplet("hi", "ひ", "ヒ"),
    Triplet("fu", "ふ", "フ"),
    Triplet("he", "へ", "ヘ"),
    Triplet("ho", "ほ", "ホ"),
    // N..
    Triplet("na", "な", "ナ"),
    Triplet("ni", "に", "ニ"),
    Triplet("nu", "ぬ", "ヌ"),
    Triplet("ne", "ね", "ネ"),
    Triplet("no", "の", "ノ"),
    // T..
    Triplet("ta", "た", "タ"),
    Triplet("chi", "ち", "チ"),
    Triplet("tsu", "つ", "ツ"),
    Triplet("te", "て", "テ"),
    Triplet("to", "と", "ト"),
    // S..
    Triplet("sa", "さ", "サ"),
    Triplet("shi", "し", "シ"),
    Triplet("su", "す", "ス"),
    Triplet("se", "せ", "セ"),
    Triplet("so", "そ", "ソ"),
    // K..
    Triplet("ka", "か", "カ"),
    Triplet("ki", "き", "キ"),
    Triplet("ku", "く", "ク"),
    Triplet("ke", "け", "ケ"),
    Triplet("ko", "こ", "コ"),
    // etc
    Triplet("a", "あ", "ア"),
    Triplet("i", "い", "イ"),
    Triplet("u", "う", "ウ"),
    Triplet("e", "え", "エ"),
    Triplet("o", "お", "オ"),
)
val DAKUTEN_TRIPLETS = setOf(
    // G..
    Triplet("ga", "が", "ガ"),
    Triplet("gi", "ぎ", "ギ"),
    Triplet("gu", "ぐ", "グ"),
    Triplet("ge", "げ", "ゲ"),
    Triplet("go", "ご", "ゴ"),
    // Z..
    Triplet("za", "ざ", "ザ"),
    Triplet("ji", "じ", "ジ"),
    Triplet("zu", "ず", "ズ"),
    Triplet("ze", "ぜ", "ゼ"),
    Triplet("zo", "ぞ", "ゾ"),
    // D..
    Triplet("da", "だ", "ダ"),
    Triplet("ji", "ぢ", "ヂ"), // Often romanized as "di" or "dji" for 1-to-1 mapping
    Triplet("zu", "づ", "ヅ"), // Often romanized as "du" or "dzu" for 1-to-1 mapping
    Triplet("de", "で", "デ"),
    Triplet("do", "ど", "ド"),
    // B..
    Triplet("ba", "ば", "バ"),
    Triplet("bi", "び", "ビ"),
    Triplet("bu", "ぶ", "ブ"),
    Triplet("be", "べ", "ベ"),
    Triplet("bo", "ぼ", "ボ"),
    // P..
    Triplet("pa", "ぱ", "パ"),
    Triplet("pi", "ぴ", "ピ"),
    Triplet("pu", "ぷ", "プ"),
    Triplet("pe", "ぺ", "ペ"),
    Triplet("po", "ぽ", "ポ"),
)

val YOON_TRIPLETS = setOf(
    // KY..
    Triplet("kya", "きゃ", "キャ"),
    Triplet("kyu", "きゅ", "キュ"),
    Triplet("kyo", "きょ", "キョ"),
    // SH..
    Triplet("sha", "しゃ", "シャ"),
    Triplet("shu", "しゅ", "シュ"),
    Triplet("sho", "しょ", "ショ"),
    // CH..
    Triplet("cha", "ちゃ", "チャ"),
    Triplet("chu", "ちゅ", "チュ"),
    Triplet("cho", "ちょ", "チョ"),
    // NY..
    Triplet("nya", "にゃ", "ニャ"),
    Triplet("nyu", "にゅ", "ニュ"),
    Triplet("nyo", "にょ", "ニョ"),
    // HY..
    Triplet("hya", "ひゃ", "ヒャ"),
    Triplet("hyu", "ひゅ", "ヒュ"),
    Triplet("hyo", "ひょ", "ヒョ"),
    // MY..
    Triplet("mya", "みゃ", "ミャ"),
    Triplet("myu", "みゅ", "ミュ"),
    Triplet("myo", "みょ", "ミョ"),
    // RY..
    Triplet("rya", "りゃ", "リャ"),
    Triplet("ryu", "りゅ", "リュ"),
    Triplet("ryo", "りょ", "リョ"),
    // GY..
    Triplet("gya", "ぎゃ", "ギャ"),
    Triplet("gyu", "ぎゅ", "ギュ"),
    Triplet("gyo", "ぎょ", "ギョ"),
    // J..
    Triplet("ja", "じゃ", "ジャ"),
    Triplet("ju", "じゅ", "ジュ"),
    Triplet("jo", "じょ", "ジョ"),
    // BY..
    Triplet("bya", "びゃ", "ビャ"),
    Triplet("byu", "びゅ", "ビュ"),
    Triplet("byo", "びょ", "ビョ"),
    // PY..
    Triplet("pya", "ぴゃ", "ピャ"),
    Triplet("pyu", "ぴゅ", "ピュ"),
    Triplet("pyo", "ぴょ", "ピョ"),
)

data class Triplet(
    val romaji: String,
    val hiragana: String,
    val katakana: String,
)
