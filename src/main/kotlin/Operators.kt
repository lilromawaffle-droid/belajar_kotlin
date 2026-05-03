fun vid6(){
// nu didalam ${} ngikut mun aya float dsb
// increment++ delay hela
// ++increment langsung
    val x = 10
    val y = 3

    val a = 10
    val b = 3.0

    val m = 10
    val n = 3f

    val z = x + y
    var result = x + y

    //same shit
    result += 2
    result = result +2

    //increment
    var incrementX = 1
    var incrementY = 1
    val incrementXPlus = incrementX++
    val plusIncrementY = ++incrementY

    println ("========= Other ==========")
    println ("$z")
    println ("${(3+4)*4}")
    println ("\n")

    println ("========= Increment ==========")
    println ("incrementX =$incrementX")
    println ("incrementX++ =$incrementXPlus")
    println ("incrementX++ =${incrementX++}")
    println ("\n")

    println ("incrementY =   $incrementY")
    println ("++incrementY = $plusIncrementY")
    println ("++incrementY = ${++incrementY}")
    println ("\n")

    println ("========= INT ==========")
    println ("tambah ${x + y}")
    println ("kurang ${x - y}")
    println ("kali ${x * y}")
    println ("bagi ${x / y}")
    println ("modulo ${x % y}")
    println ("\n")

    println ("========= Double ==========")
    println ("tambah ${a + b}")
    println ("kurang ${a - b}")
    println ("kali ${a * b}")
    println ("bagi ${a / b}")
    println ("modulo ${a % b}")
    println ("\n")

    println ("========= Float ==========")
    println ("tambah ${m + n}")
    println ("kurang ${m - n}")
    println ("kali ${m * n}")
    println ("bagi ${m / n}")
    println ("modulo ${m % n}")
    println ("\n")
}