package menu.view.output

import menu.domain.RecommendMenuResultDto
import menu.view.OutputConstant

object OutputView {

    fun printLunchMenuStart() {
        println(OutputConstant.LUNCH_MENU_RECOMMEND_START)
    }

    fun printLunchMenuRecommend() {
        println(OutputConstant.LUNCH_MENU_RECOMMEND_RESULT)
    }

    fun printLunchMenuResult(recommendMenuResultDto: RecommendMenuResultDto) {
        printLunchMenuRecommend()
        println(OutputConstant.DAYS_DIVISION)
        var categories: String =
            OutputConstant.PREFIX + recommendMenuResultDto.categories.joinToString("|") { " $it " } + OutputConstant.POSTFIX
        val joinToString: String = recommendMenuResultDto.coaches.joinToString("\n") { it ->
            OutputConstant.PREFIX + it.joinToString(separator = "|") { " $it " } + OutputConstant.POSTFIX
        }
        println(categories)
        println(joinToString)

        printLunchMenuCompleteMessage()
    }

    fun printLunchMenuCompleteMessage() {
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