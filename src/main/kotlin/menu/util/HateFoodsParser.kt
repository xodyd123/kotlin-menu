package menu.util

import menu.error.ErrorMessage

object HateFoodsParser {

    fun parse(inputs: String): List<String> {
        val foods: List<String> = inputs.split(",")
        require(foods.size in 0..2) { ErrorMessage.INVALID_FOOD_MENU }
        return foods
    }
}