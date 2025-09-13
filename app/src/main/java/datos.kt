

class datos {

    /*
        *tipos de datos
        *datos entero byte, short, int , long
        * *datos numericos decimales float*/

    //variables inmutables val"lo mismo que una constante en c#"
    //variables mutables var

    fun ejemplo1()
    {

        var score:Int
        var calificacion:Byte

        val name:String = "Garnol..."
        score=0
        println("Hola: ${name}");
        //incrementamos score
        score+=50;
        println("Nuevo Score: ${score}");


    }
    fun entradasSalidas()
    {
        println("Ingresa un valor entero: ");
        var numero:Int=0;
        numero = readln().toInt();
        println("El valor ingresado es: ${numero}");
    }

    fun suma (num1:Int, num2:Int):Int
    {
        var res:Int=0;

        res= num1 + num2;
        return res;
    }
}