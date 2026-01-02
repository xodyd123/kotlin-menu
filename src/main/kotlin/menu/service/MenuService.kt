package menu.service

import menu.domain.CategoryRecommendGenerator
import menu.domain.Coach
import menu.domain.dto.CoachMenus
import menu.domain.dto.RecommendMenuResultDto

class MenuService(
    private val coaches: List<Coach>,
    private val categoryRecommendGenerator: CategoryRecommendGenerator
) {
    companion object {
        private const val DAYS = 5
    }

    fun menuRecommend(): RecommendMenuResultDto {
        val categoryDto = mutableListOf<String>()
        repeat(DAYS) {
            val category = categoryRecommendGenerator.recommendCategories()
            coaches.forEach { coach -> coach.recommend(category) }
            categoryDto.add(category.displayName)
        }

        val coachMenus: List<CoachMenus> = coaches.map { coach -> CoachMenus(coach.name, coach.recommendMenu) }
        return RecommendMenuResultDto(categoryDto, coachMenus)
    }

}