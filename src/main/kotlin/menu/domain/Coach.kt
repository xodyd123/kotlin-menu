package menu.domain

data class Coach(
    val name: String,
    private val hateFoods: List<String>,
    val recommendMenu: MutableList<String>
) {


    fun recommend(food: Food) {

        val menu = food.menu

        if (!recommendMenu.contains(menu) && !hateFoods.contains(menu)) {
            recommendMenu.add(menu)

        }
    }
}

