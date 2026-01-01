package menu.domain

class CategoryRecommendGenerator(private val numberGenerator: NumberGenerator) {

    private val categories = mutableListOf<Food>()

    fun recommendCategories(): Food {
        while (true) {
            val number: Int = numberGenerator.generate()
            val food: Food = convert(number)
            val checkFoods: List<Food> = categories.filter { it.category == food.category }
            if (checkFoods.size < 2) {
                categories.add(food)
                return food
            }
        }
    }

    fun convert(number: Int): Food {
        return when (number) {
            1 -> Food.일식
            2 -> Food.한식
            3 -> Food.중식
            4 -> Food.아시안
            else -> Food.양식
        }
    }
}

