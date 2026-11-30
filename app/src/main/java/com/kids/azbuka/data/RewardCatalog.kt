package com.kids.azbuka.data

import com.kids.azbuka.model.RewardItem

/**
 * Каталог наклеек-наград. Добрые, безопасные, без соревновательного давления.
 */
object RewardCatalog {

    val all: List<RewardItem> = listOf(
        RewardItem("butterfly", "🦋", "Бабочка"),
        RewardItem("ladybug", "🐞", "Божья коровка"),
        RewardItem("rainbow", "🌈", "Радуга"),
        RewardItem("balloon", "🎈", "Шарик"),
        RewardItem("dolphin", "🐬", "Дельфин"),
        RewardItem("unicorn", "🦄", "Единорог"),
        RewardItem("sunflower", "🌻", "Подсолнух"),
        RewardItem("whale", "🐳", "Кит"),
        RewardItem("turtle", "🐢", "Черепаха"),
        RewardItem("lollipop", "🍭", "Леденец"),
        RewardItem("rocket", "🚀", "Ракета"),
        RewardItem("chick", "🐣", "Цыплёнок")
    )

    fun random(): RewardItem = all.random()
}
