open class Person(var name: String, var address: String) {

    override fun toString(): String {
        return "$name($address)"
    }
}

class Student(name: String, address: String) : Person(name, address) {

    var numCourses: Int = 0
    val courses: MutableList<String> = mutableListOf()
    val grades: MutableList<Int> = mutableListOf()

    fun addCourseGrade(course: String, grade: Int) {
        courses.add(course)
        grades.add(grade)
        numCourses = numCourses + 1
    }

    fun printGrades() {
        for (i in courses.indices) {
            println("${courses[i]} : ${grades[i]}")
        }
    }

    fun getAverageGrades(): Double {
        if (grades.isEmpty()) {
            return 0.0
        }
        var sum = 0
        for (g in grades) {
            sum = sum + g
        }
        return sum.toDouble() / grades.size
    }

    override fun toString(): String {
        return "Student: $name($address)"
    }
}

class Teacher(name: String, address: String) : Person(name, address) {

    var numCourses: Int = 0
    val courses: MutableList<String> = mutableListOf()

    fun addCourse(course: String): Boolean {
        if (courses.contains(course)) {
            return false
        }
        courses.add(course)
        numCourses = numCourses + 1
        return true
    }

    fun removeCourse(course: String): Boolean {
        if (!courses.contains(course)) {
            return false
        }
        courses.remove(course)
        numCourses = numCourses - 1
        return true
    }

    override fun toString(): String {
        return "Teacher: $name($address)"
    }
}