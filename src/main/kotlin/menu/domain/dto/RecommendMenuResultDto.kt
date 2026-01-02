package menu.domain.dto

data class RecommendMenuResultDto(
    val categories: List<String>,
    val coachMenus: List<CoachMenus>
)