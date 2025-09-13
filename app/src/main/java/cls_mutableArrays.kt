class cls_mutableArrays
{
    var Calificaciones= mutableListOf<Float>();

    fun Captura()
    {
        println("Captura las calificaciones...");
        Producto.add(cls_Producto)

        for(i in 1..7 )
        {
            println("Captura la calificacion ${i}");
            var X=readln().toFloat();
            Calificaciones.add(X );
            //Calificaciones.add(readLn().toFloat())

        }
    }

    fun imprimir()
    {
        println("Las calificaciones capturadas son");

        for(i in  1..Calificaciones.size)
        {
            println("La calificacion num${i} es ${Calificaciones[1-1]}");
        }
    }

}