package kh.com.pengsong.androidfeature.test

data class Student(
    val id: Int,
    val name: String,
    val age: Int,
    val major: String,
)

interface StudentRepository {
    fun getStudents(): List<Student>
    fun getStudentById(id: Int): Student?
}

class StudentRepositoryImpl: StudentRepository{

    private val students = listOf(
        Student(1, "Pengsong", 20, "ITE"),
        Student(2, "Dara", 21, "IT"),
        Student(3, "Lina", 22, "Computer Science")
    )

    override fun getStudents(): List<Student> {
        return students
    }
    override fun getStudentById(id: Int): Student? {
        return students.find { student->
            student.id == id
        }
    }


}

fun main(){
    val repository: StudentRepository = StudentRepositoryImpl()

    val students = repository.getStudents()
    println("===== STUDENT LIST =====")

    students.forEach { student->
        println("ID: ${student.id}")
        println("Name: ${student.name}")
        println("Age: ${student.age}")
        println("Major: ${student.major}")
        println("--------------------")
    }

    val student = repository.getStudentById(1)

    println("===== STUDENT DETAIL =====")
    println(student?.name ?: "Student not found")
}