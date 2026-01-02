package menu.domain

class CategoryRecommendGenerator(private val numberGenerator: NumberGenerator) {

    private val counts = mutableMapOf<Category, Int>()

    fun recommendCategories(): Category {
        while (true) {
            val number: Int = numberGenerator.generate()
            val category = categoryFrom(number)

            val current = counts.getOrDefault(category, 0)

            if (current < 2) {
                counts[category] = current + 1
                return category
            }
        }
    }


    fun categoryFrom(number: Int): Category = when (number) {
        1 -> Category.일식
        2 -> Category.한식
        3 -> Category.중식
        4 -> Category.아시안
        5 -> Category.양식
        else -> error("unreachable category number: $number")
    }
}

