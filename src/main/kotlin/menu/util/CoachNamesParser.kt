package menu.util

import menu.error.ErrorMessage

object CoachNamesParser {

    fun parse(inputs: String): List<String> {
        val splitNames: List<String> = inputs.split(",")
        require(splitNames.size in 2..4) { ErrorMessage.INVALID_COACH_COUNT.formatted }
        require(splitNames.all { it.length in 2..4 }) { ErrorMessage.INVALID_COACH_NAME.formatted }
        return splitNames
    }
}