void main() {
    //Variables tanto para opcion como constantes para precios y tiempo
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
            case 1 ->{
                IO.println("Ha elegido obtener un ticket");
                //Variables para dar un valor a los tramos y compararlos en switch para dar tramo de tiempo
                int residente;
                double importe, precioTramo1, precioTramo2, precioTramo3, precioTramo4, precioTramo5;
                //Aquí preguntamos si es residente o no, para despues con un ternario tener claro que precio dar
                residente = Integer.parseInt(IO.readln("""
                        ¿Es usted residente?
                            1. Si, soy residente
                            2. No, no soy residente 
                        Escoja una opción para continuar:  """));
                importe = Double.parseDouble(IO.readln("Introduzca el importe: "));
                //Ternarios que comparan para darle valor a precioTramo para usar en el if
                precioTramo1 = (1 == residente ? TRAMO1_RESIDENTES : TRAMO1_NORESIDENTES );
                precioTramo2 = (1 == residente ? TRAMO2_RESIDENTES : TRAMO2_NORESIDENTES );
                precioTramo3 = (1 == residente ? TRAMO3_RESIDENTES : TRAMO3_NORESIDENTES );
                precioTramo4 = (1 == residente ? TRAMO4_RESIDENTES : TRAMO4_NORESIDENTES );
                precioTramo5 = (1 == residente ? TRAMO5_RESIDENTES : TRAMO5_NORESIDENTES );
                IO.println("Usted ha introducido: %.2f €".formatted(importe));
                // if/else-if/else para eleccion de tramos de tiempo basados en el importe introducido
                //broder que lio xd
                if (importe >= precioTramo5) {
                    IO.println("Su tramo de tiempo es el número 5");
                } else if (importe >= precioTramo4) {
                    IO.println("Su tramo de tiempo es el número 4");
                } else if (importe >= precioTramo3) {
                    IO.println("Su tramo de tiempo es el número 3");
                } else if (importe >= precioTramo2) {
                    IO.println("Su tramo de tiempo es el número 2");
                } else if (importe >= precioTramo1) {
                    IO.println("Su tramo de tiempo es el número 1");
                } else IO.println("Importe insuficiente");
            }
            case 2 -> IO.println("Has elegido anular una multa");
            case 3 -> IO.println("Has elegido consultar fecha y hora actual, tarifa y horarios");
            case 4 -> IO.println("Has elegido entrar en el menú del administrador");
            default -> IO.println("Opcion no permitida");
        }


    }while(opcion!=0);
}