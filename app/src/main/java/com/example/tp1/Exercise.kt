package com.example.tp1

class Exercise {
    // Answers to the MCQ

                // 1️⃣ B
                // 2️⃣ B
                // 3️⃣ B
                // 4️⃣ B
                // 5️⃣ A
                // 6️⃣ C
                // 7️⃣ B
                // 8️⃣ B
                // 9️⃣ B
                // 🔟 B



    // Conditionals and Loops
    fun getCategory(age: Int): String {
        return when {
            age < 13 -> "Child"
            age in 13..19 -> "Teen"
            else -> "Adult"
        }
    }

    // Functions and Classes Exercise
    class Person(val name: String, val age: Int) {
        fun introduce() {
            println("Hi! My name is $name and I am $age years old.")
        }
    }


    fun main() {
        //Kotlin Basics: Variables and Types
        val name: String = "Bassel"
        var age: Int = 22
        var height: Double = 1.75
        println("Name: $name")
        println("Age: $age")
        println("Height: $height")
        age = 23
        height = 1.78
        println("\nAfter change:")
        println("Age: $age")
        println("Height: $height")

        // Conditionals and Loops
        println(getCategory(8))
        println(getCategory(15))
        println(getCategory(25))
        println("\nNumbers from 1 to 10:")
        for (i in 1..10) {
            println(i)
        }

        // Functions and Classes Exercise
        val person1 = Person("Bassel", 23)
        val person2 = Person("Aleg", 23)
        person1.introduce()
        person2.introduce()


        // Null Safety and Delegates
        var nickname: String? = "Bass"
        println("Nickname: ${nickname?.uppercase()}")
        nickname = null
        println("Nickname: ${nickname?.uppercase() ?: "No nickname provided"}")
        val expensiveCalculation: Int by lazy {
            println("Performing expensive calculation...")
            val result = (1..1_000_000).sum()
            result
        }
        println("\nAccessing lazy property the first time:")
        println("Result = $expensiveCalculation")
        println("\nAccessing lazy property again:")
        println("Result = $expensiveCalculation")


        // --- Mini Project: Personal Info Card ---
        // This will run a small interactive prompt when Exercise.main() is executed
        // It collects name, age and an optional nickname, validates input, and prints a summary.
        personalInfoCardInteractive()
    }



}

    // Interactive mini-project implementation
    fun personalInfoCardInteractive() {
        println("\n=== Personal Info Card ===")

        print("Enter name: ")
        val nameInput = readLine()?.trim() ?: ""
        if (nameInput.isEmpty()) {
            println("Error: name cannot be empty. Aborting personal info card.")
            return
        }

        print("Enter age: ")
        val ageRaw = readLine()?.trim() ?: ""
        val age = ageRaw.toIntOrNull()
        if (age == null || age <= 0) {
            println("Error: please enter a valid positive integer for age. Aborting personal info card.")
            return
        }

        print("Enter nickname (optional): ")
        val nickRaw = readLine()?.trim()
        val nickname = if (nickRaw.isNullOrEmpty()) null else nickRaw

        // Lazy computed value: estimated birth year (computed only when accessed)
        val estimatedBirthYear: Int by lazy {
            java.time.Year.now().value - age
        }

        // Use string templates to build the summary
        val summary = """
            |Personal Info Summary:
            |Name: $nameInput
            |Age: $age
            |Nickname: ${nickname ?: "(none)"}
            |Category: ${getCategory(age)}
            |Estimated birth year: ${estimatedBirthYear}
        """.trimMargin()

        println("\n$summary")
    }