package menu

import menu.controller.MenuController
import menu.view.input.InputView
import menu.view.output.OutputView

fun main() {
    // TODO: 프로그램 구현
    MenuController(OutputView, InputView).recommendStart()
}
