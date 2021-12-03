package fp

fun main() {

    // mapping ------------------------------------------------------------------------------------

    //    map - map elements and create result collections
    val names = persons.map { "${it.firstName} ${it.lastName}" }
    println("names = $names")

    //    mapTo - map elements and add them to mutable collection
    val ages = mutableListOf<Int>()
    women.mapTo(ages){ it.age }
    men.mapTo(ages){it.age}
    ages.sort()
    println("ages = $ages")

    //    mapIndexed - map together with position
    val ordered = persons.sortedByDescending { it.age }
                         .mapIndexed { index, person ->  "${index + 1}: ${person.lastName}"}
    println("ordered = $ordered")

    //    zip - combine elements of two collections to collection of Pairs
    val pairs = women.zip(men)
    println("pairs = $pairs")

    //    associate - creates a map from collection of keys and value
    val map1 = persons.associateBy { it.lastName }
    println("map1 = $map1")

    val map2 = persons.associateBy({it.lastName}, {it.age})
    println("map2 = $map2")

    val map3: Map<String, Person> = persons.associate { Pair(it.lastName, it) }
    println("map3 = $map3")

    val map4 = persons.associateWith { it.age  }
    println("map4 = $map4")

    //    joinToString - join elements of collection to a string
    println("joined = ${persons.joinToString(separator = "; ", prefix = "{", postfix = "}") { "${it.lastName} ${it.firstName}" } }")

    //    flatMap - maps each element to collection and then flattens then resulting collections
    println("flatMap = ${persons.flatMap { 1..it.age }.toSet().sorted()}")

    //    flatten - flatten a collection of collections
    println("flatten = ${persons.map { 1..it.age } .flatten() }")


    // filtering ----------------------------------------------------------------------------------

    // filter, filterNot - filter elements fulfilling predicate
    val adults = persons.filterNot { it.age < 18 }
    println("adults = $adults")

    // filterIndexed - filter elements based on value and index
    val filteredIndex = persons.filterIndexed { index, person -> index % 2 == 0 }
    println("filteredIndex = $filteredIndex")

    // Quantifiers --------------------------------------------------------------------------------

    // all - check if all fulfill predicate
    val allAdults = persons.all {it.age >= 18}
    println("allAdults = $allAdults")

    // any - check if any element fulfills predicate
    val anyMinor = persons.any {it.age < 18}
    println("anyMinor = $anyMinor")

    // none - check if none of the elements fulfills predicate
    val noneMinor = persons.none {it.age < 18}
    println("noneMinor = $noneMinor")

    // Find an element ----------------------------------------------------------------------------

    // first, last - first, last element fulfilling criteria, throw exception if none found
    val anna = persons.find { it.firstName == "Anna" }
    println("anna = $anna")

    // firstOrNull, lastOrNull	- first, last element fulfilling criteria, returns null if none found
    val lastSenior = persons.lastOrNull { it.age >= 60 }
    println("lastSenior = ${lastSenior?.lastName?:"NN"}")

    // indexOfFirst, indexOfLast - position of first, last element fulfilling criteria, -1 if none found
    val lastSeniorIdx = persons.indexOfLast { it.age >= 60 }
    println("lastSeniorIdx = $lastSeniorIdx")

    // Sorting ------------------------------------------------------------------------------------

    // sortedBy, sortedByDescening - sort elements and returns sorted collection based on Comparator
    val sortedPersons = persons.sortedByDescending { it.age }
    println("sortedPersons = $sortedPersons")
    // compareBy - use compareBy for creating Comparator based on property

    // sort, sortDescening - sort elements in mutable collection based on Comparator
    val mPersons = persons.toMutableList()
    mPersons.sortWith(
        compareBy<Person> { person -> person.age}
            .thenComparing { person -> person.lastName }
            .thenComparing{person -> person.firstName}
    )
    println("mutable sorted = $mPersons")

    // Reductions ---------------------------------------------------------------------------------

    // fold - computes a result from the elements starting with a initial value and an accumulator function
    val agesSum = persons.fold(0) { a, p -> a + p.age }
    println("agesSum = $agesSum")

    // reduce - computes a result from the elements starting with a first element and an accumulator function
    val agesSum2 = persons.map{ it.age } .reduce {a1, a2 -> a1 + a2}
    println("agesSum2 = $agesSum2")

    // Grouping -----------------------------------------------------------------------------------

    // groupBy	Group elements based on criteria
    val ageGroups = persons.groupBy { it.age } .toSortedMap()
    println("agesGroups = $ageGroups")

    // groupingBy - creates Grouping which allow further with processing elements in each group
    // eachCount	counts the elements in group
    val ageCounts = persons.groupingBy { it.age }. eachCount()
    println("agesCounts = $ageCounts")

    // fold and reduce - compute result
    val ageSums = persons.groupingBy { it.age }.fold(0, { a, p -> a + p.age })
    println("ageSums = $ageSums")

    // aggregate - allows flexible processing of groups
    val ageGroupsNames = persons.groupingBy { it.age }
                                .aggregate { age: Int, names: String?, person: Person, first: Boolean ->
                                                if (first) "${person.firstName} " else "$names ${person.firstName}"
                                           }
    println("ageGroupsNames = $ageGroupsNames")

    // partition - partitions the elements based on predicate
    val juniorSeniorPart = persons.partition { it.age <= 25 }
    println("juniorSeniorPart = $juniorSeniorPart")

}