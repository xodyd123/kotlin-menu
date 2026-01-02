package menu.controller

import menu.domain.CategoryRecommendGenerator
import menu.domain.Coach
import menu.domain.RandomNumberGenerator
import menu.domain.dto.RecommendMenuResultDto
import menu.service.MenuService
import menu.util.CoachNamesParser
import menu.util.HateFoodsParser
import menu.view.input.InputView
import menu.view.output.OutputView


class MenuController(
    private val outputView: OutputView,
    private val inputView: InputView,
) {

    fun recommendStart() {
        outputView.printLunchMenuStart()

        outputView.printCoachNamePrompt()
        val coachNames: List<String> = validCoachName()
        val coaches: List<Coach> = coachNames.map { it ->
            outputView.printCoachHateMenuPrompt(it)
            val foods: List<String> = validHateFoods()
            Coach(it, foods)
        }

        val menuService: MenuService = MenuService(coaches, CategoryRecommendGenerator(RandomNumberGenerator))

        val menuRecommend: RecommendMenuResultDto = menuService.menuRecommend()
        outputView.printLunchMenuResult(menuRecommend)


    }

    private fun validCoachName(): List<String> {
        while (true) {
            try {
                val inputCoachNames: String = inputView.read()
                return CoachNamesParser.parse(inputCoachNames)
            } catch (e: IllegalArgumentException) {
                outputView.printErrorMessage(e.message.toString())
            }
        }
    }

    private fun validHateFoods(): List<String> {
        while (true) {
            try {
                val inputFoodNames: String = inputView.read()
                return HateFoodsParser.parse(inputFoodNames)
            } catch (e: IllegalArgumentException) {
                outputView.printErrorMessage(e.message.toString())
            }
        }
    }
}