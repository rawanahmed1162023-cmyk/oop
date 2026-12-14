import shapes.Rectangle as ShapeRectangle
import shapes.Triangle as ShapeTriangle

fun main() {
    val account = BankAccount("ACC-101", 1000.0)
    account.deposit(500.0)
    account.withdraw(400.0)
    account.withdraw(2000.0)

    val triangle = Triangle(3.0, 4.0, 5.0)
    println(triangle.toString())
    println(triangle.getArea())
    println(triangle.getPerimeter())

    val rectangle = Rectangle(4.0, 5.0, "red", true)
    println(rectangle.toString())
    println(rectangle.getArea())
    println(rectangle.getPerimeter())

    val student = Student("Ali", "Cairo")
    student.addCourseGrade("Math", 90)
    student.addCourseGrade("Physics", 80)
    println(student.toString())
    student.printGrades()
    println(student.getAverageGrades())

    val teacher = Teacher("Mona", "Giza")
    println(teacher.toString())
    println(teacher.addCourse("Math"))
    println(teacher.addCourse("Math"))
    println(teacher.removeCourse("Physics"))

    val shapeRectangle = ShapeRectangle("red", 4, 5)
    val shapeTriangle = ShapeTriangle("blue", 6, 4)
    val shapes = listOf(shapeRectangle, shapeTriangle)
    for (s in shapes) {
        println(s.toString())
        println(s.getArea())
    }
}