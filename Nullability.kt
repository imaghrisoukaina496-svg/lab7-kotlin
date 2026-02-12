// Step 1
data class Student(val fullName: String, var id: Int, var grade: Double)

val students = listOf(
    Student("John", 223, 140.0),
    Student("Mark", 548, 120.0),
    Student("Natali", 342, 150.0),
    Student("Sara", 781, 130.0)
)

// Step 2 (utilise !! -> NPE si introuvable)
fun getStudentById(id: Int): Student {
    println("Searching by ID: $id ...")
    return students.find { it.id == id }!!   // <- garde le !! pour provoquer NPE si null
}

// Step 3 (retour nullable)
fun searchInStudents(name: String): Student? {
    val cleanName = name.trim()
    println("Searching by Name: \"$cleanName\" ...")
    return students.find { it.fullName.equals(cleanName, ignoreCase = true) }
}

// Step 4
fun main() {
    println("\nPlease, Enter the student's ID:")
    val id = readln().toInt()
    val studentById = getStudentById(id)
    println("Result (ID): $studentById")

    println("\nPlease, Enter the student's name:")
    val name = readln()
    val studentByName = searchInStudents(name) ?: "the student is not found"
    println("Result (Name): $studentByName")
    
}
