package menu.domain

data class Coach(
    val name: String,
    private val hateFoods: List<String>
) {
    private val recommended = mutableListOf<String>()
    val recommendMenu: List<String> get() = recommended

    fun recommend(category: Category) {

        while (true) {
            val menu = category.pickMenu()
            if (menu !in recommended && menu !in hateFoods) {
                recommended.add(menu)
                return
            }

        }


    }
}

