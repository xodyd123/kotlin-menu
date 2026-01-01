package menu.error


enum class ErrorMessage(private val message: String) {

    INVALID_COACH_COUNT("코치는 최소 2명 이상 5명 이하로 입력해야 합니다."),
    INVALID_COACH_NAME("코치의 이름은 최소 2글자 최대 4글자로 입력해야 합니다."),
    INVALID_FOOD_MENU("먹지못하는 메뉴는 최대 2개까지 입력가능합니다");

    companion object {
        private const val PREFIX = "[ERROR]"

    }

    val formatted: String
        get() = "$PREFIX $message"

}