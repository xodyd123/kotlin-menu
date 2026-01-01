package menu.service

import menu.domain.CategoryRecommendGenerator
import menu.domain.Coach
import menu.domain.Food
import menu.domain.RecommendMenuResultDto

class MenuService(
    private val coaches: List<Coach>,
    private val categoryRecommendGenerator: CategoryRecommendGenerator
) {
    fun menuRecommend(): RecommendMenuResultDto {
        val categoryDto = mutableListOf<String>("카테고리")
        repeat(5) {
            val categories: Food = categoryRecommendGenerator.recommendCategories()
            coaches.forEach { coach -> coach.recommend(categories) }
            categoryDto.add(categories.category)
        }

        val coachMenus = mutableListOf<List<String>>()
        coaches.forEach { coach -> coachMenus.add(resultListDto(coach)) }
        return RecommendMenuResultDto(categoryDto, coachMenus)
    }

    private fun resultListDto(coach: Coach): List<String> {
        val list = mutableListOf<String>()
        list.add(coach.name)
        coach.recommendMenu.forEach { it -> list.add(it) }
        return list
    }

}