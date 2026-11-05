void main() {
    //Variables para opción
    int opcion = 0;
    final int TRAMO1_SEGUNDOS = 900, TRAMO2_SEGUNDOS = 1790, TRAMO3_SEGUNDOS = 3571, TRAMO4_SEGUNDOS = 5352,
    TRAMO5_SEGUNDOS = 7200;
    final double TRAMO1_RESIDENTES = 0.10, TRAMO2_RESIDENTES = 0.20, TRAMO3_RESIDENTES = 0.40, TRAMO4_RESIDENTES = 0.60,
    TRAMO5_RESIDENTES = 0.80;
    final double TRAMO1_NORESIDENTES = 0.25, TRAMO2_NORESIDENTES = 0.45, TRAMO3_NORESIDENTES = 0.85,
    TRAMO4_NORESIDENTES = 1.25, TRAMO5_NORESIDENTES = 1.70;

    do {
        //Esto muestra el menú y cada una de sus opciones
        IO.println("""
                1. Obtener un ticket
                2. Anular una multa
                     2.1. Por exceder el tiempo permitido
                     2.2. Por carecer de ticket
                3. Consultar fecha y hora actual, tarifas y horarios
                4. Menú de administrador
                     4.1. Dinero ingresado en tickets y tickets generados
                     4.2. Dinero ingresado por multas y multas anuladas
                     4.3. Apagar el software""");
        opcion = Integer.parseInt(IO.readln("Indique a qué menú quiere entrar: "));
        //Aquí va el switch con el que nos movemos por el menú
        switch (opcion) {
            case 0 -> IO.println("Saliendo...");
            case 1 -> IO.println("Has elegido obtener un ticket");
            case 2 -> IO.println("Has elegido anular una multa");
            case 3 -> IO.println("Has elegido consultar fecha y hora actual, tarifa y horarios");
            case 4 -> IO.println("Has elegido entrar en el menú del administrador");
            default -> IO.println("Opcion no permitida");
        }


    }while(opcion!=0);
}