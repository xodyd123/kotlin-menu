package menu.view.output

import menu.domain.dto.RecommendMenuResultDto

object OutputView {

    fun printLunchMenuStart() {
        println(OutputConstant.LUNCH_MENU_RECOMMEND_START)
    }

    private fun printLunchMenuRecommend() {
        println(OutputConstant.LUNCH_MENU_RECOMMEND_RESULT)
    }

    private fun row(cells: List<String>): String {
        return OutputConstant.PREFIX + cells.joinToString("|") { " $it " } + OutputConstant.POSTFIX
    }

    fun printLunchMenuResult(recommendMenuResultDto: RecommendMenuResultDto) {
        printLunchMenuRecommend()
        println(OutputConstant.DAYS_HEADER)

        val categoryRow = row(listOf("카테고리") + recommendMenuResultDto.categories)

        val coachRows = recommendMenuResultDto.coachMenus.joinToString("\n") { coach ->
            row(listOf(coach.coachName) + coach.menus)
        }

        println(categoryRow)
        println(coachRows)

        printLunchMenuCompleteMessage()
    }

    private fun printLunchMenuCompleteMessage() {
        println()
        println(OutputConstant.LUNCH_MENU_COMPLETE_)
    }

    fun printCoachNamePrompt() {
        println(OutputConstant.INPUT_COACH_NAME_PROMPT)
    }

    fun printCoachHateMenuPrompt(name: String) {
        println("$name${OutputConstant.COACH_HATE_MENU_PROMPT}")
    }

    fun printErrorMessage(message: String) {
        println(message)
    }


}