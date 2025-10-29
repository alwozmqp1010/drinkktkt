import java.util.*

fun main() {
    val sc = Scanner(System.`in`)

    val Drinks = arrayOf<Drink>( //메뉴
        Drink("물", 500),
        Drink("콜라", 1500),
        Drink("주스", 2500)
    )

    val myVendingMachine = VendingMachine(Drinks, sc)
    myVendingMachine.startMachine()
}
internal class VendingMachine(private val Menu: Array<Drink>, private val scanner: Scanner) {
    //자판기
    private var currentMoney = 0
    private var isRunning = true

    init {
        println("======= 음료수 자판기=======")
    }

    fun startMachine() { //자판기에 돈 넣기!
        print("자판기에 돈을 넣어주세요! :")
        val Amount = scanner.nextInt()


        if (Amount > 0) {
            currentMoney += Amount
            println("투입하신 금액은 " + currentMoney + "원 입니다.")
        } else {
            println("올바른 금액이 아닙니다.")
        }

        while (isRunning) {
            displayCurrentStatus()
            displayMainMenu()

            print("[번호를 입력하세요:]")
            val choice = scanner.nextInt()


            when (choice) {
                1 -> addMoreMoney()
                2 -> selectDrink()
                3 -> returnMoney(false)
                4 -> returnMoney(true)
                else -> println("제대로 된 번호를 입력해주세요!")
            }
        }
    }

    private fun displayCurrentStatus() {
        println("\n--------------------")
        println("현재 투입 금액: " + currentMoney + "원")
        println("--------------------")
    }

    private fun displayMainMenu() {  //메뉴 고르기
        println("무엇을 하실건가요?")
        println("1. 자판기에 돈을 추가로 넣기 // 2. 메뉴 선택 // 3. 잔돈 반환 // 4. 자판기 종료")
    }

    private fun addMoreMoney() {
        print("추가로 투입할 금액을 알려주세요 :") //돈 추가
        val Amount = scanner.nextInt()


        if (Amount > 0) {
            currentMoney += Amount
            println("투입하신 금액은 " + Amount + "원, 총 금액은 " + currentMoney + "원 입니다.")
        } else {
            println("제대로 된 금액을 입력해주세요!")
        }
    }

    private fun selectDrink() {
        if (currentMoney == 0) {
            println("돈을 먼저 넣어주세요")
            return
        }

        println("\n=== 메뉴 ===")
        for (i in Menu.indices) {
            println((i + 1).toString() + ". " + Menu[i].name + " - " + Menu[i].price + "원")
        }

        print("음료 번호를 입력해 주세요: ")
        val menuChoice = scanner.nextInt()

        if (menuChoice >= 1 && menuChoice <= Menu.size) {
            val selectedDrink = Menu[menuChoice - 1]

            if (currentMoney >= selectedDrink.price) {
                println(selectedDrink.name + " 구매 완료! ")
                currentMoney -= selectedDrink.price
                println("남은 잔액은 " + currentMoney + "원 입니다.")
            } else {
                println("잔액이 부족합니다! " + (selectedDrink.price - currentMoney) + "원 더 필요해요.")
            }
        } else {
            println("잘못된 메뉴 번호입니다!")
        }
    }

    private fun returnMoney(exitMachine: Boolean) {
        if (currentMoney > 0) {
            println("총 " + currentMoney + "원이 반환 되었습니다.")
            currentMoney = 0
        } else {
            println("반환할 잔돈이 없습니다.")
        }

        if (exitMachine) {
            println("자판기 사용을 종료합니다!")
            isRunning = false
        }
    }
}

internal class Drink(var name: String?, var price: Int)