package menu.domain

data class RecommendMenuResultDto(
    val categories: List<String>,
    val coaches: List<List<String>>
)
