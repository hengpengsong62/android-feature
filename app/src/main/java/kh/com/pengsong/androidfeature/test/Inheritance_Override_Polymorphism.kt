package kh.com.pengsong.androidfeature.test


open class Employee(
    val id: Int,
    val name: String,
    val salary: Double
) {

    open fun calculateBonus(): Double {
        return salary * 0.05
    }

    open fun showRole() {
        println("$name is an employee")
    }
}

// Manager
class Manager(
    id: Int,
    name: String,
    salary: Double
) : Employee(id, name, salary) {

    override fun calculateBonus(): Double {
        return salary * 0.20
    }

    override fun showRole() {
        println("$name is managing a team")
    }
}

// Developer
class Developer(
    id: Int,
    name: String,
    salary: Double
) : Employee(id, name, salary) {

    override fun calculateBonus(): Double {
        return salary * 0.10
    }

    override fun showRole() {
        println("$name is writing code")
    }
}

fun main() {

    val employees: List<Employee> = listOf(
        Manager(1, "Dara", 1000.0),
        Developer(2, "John", 800.0)
    )

    for (employee in employees) {
        employee.showRole()
        println("Bonus: ${employee.calculateBonus()}")
        println("-------------")
    }
}
