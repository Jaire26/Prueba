class arrays {
    fun ejemplo() {
        var Calificaciones: List<Byte>;
        Calificaciones = listOf(18, 5, 9, 7, 8, 7, 9);
        println("La primera calificacion es:${Calificaciones[4]}")
        var i: Int = 1

        for (C in Calificaciones) {
            println("Calificaciones :${i}  es ; ${C}");
            i++
        }

        //Agregar elementos al arreglo
    }


    //ciclo for  (Int i=0;i.>10;i++)
}