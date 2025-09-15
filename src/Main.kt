fun main(){
    println("Please enter a number to check if its even: ")
    val x = readln()
    val inputtoIntegrer = x .toIntOrNull()



    if (inputtoIntegrer !== null){
        val isEven = inputtoIntegrer%2 ==0

        if(isEven){
            println("The number is even!!")
        }else{
            println("The number is odd!!")
        }

    }else{
        println("Please enter a valid number!!")
    }





}