import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

void main() {

    //Variables tanto para opcion como constantes para precios y tiempo
    int opcion, op2, op4, opSimulacion, h, contTickets = 0;
    double acumuladorIngresos = 0;
    String usuarioAdmin, claveTeclado;
    final String CLAVE_ADMIN = "1234", USUARIO = "admin";
    final int TRAMO1_SEGUNDOS = 900, TRAMO2_SEGUNDOS = 1790, TRAMO3_SEGUNDOS = 3571, TRAMO4_SEGUNDOS = 5352,
            TRAMO5_SEGUNDOS = 7200;
    final double TRAMO1_RESIDENTES = 0.10, TRAMO2_RESIDENTES = 0.20, TRAMO3_RESIDENTES = 0.40, TRAMO4_RESIDENTES = 0.60,
            TRAMO5_RESIDENTES = 0.80;
    final double TRAMO1_NO_RESIDENTES = 0.25, TRAMO2_NO_RESIDENTES = 0.45, TRAMO3_NO_RESIDENTES = 0.85,
            TRAMO4_NO_RESIDENTES = 1.25, TRAMO5_NO_RESIDENTES = 1.70;
    boolean apagar = false;

    /*
     TODO. IGNORAR DE MOMENTO A NO SER Q VAYAS A TOCARLO, CAMBIA LO QUE QUIERAS DE AQUÍ, ES LO QUE TIENE CARLOS EN LA PAGINA
     */
    LocalDateTime ahora = LocalDateTime.now();
    LocalTime horaActual = LocalTime.now().truncatedTo(ChronoUnit.SECONDS);
    LocalDateTime fin = ahora.plusMinutes(89).plusSeconds(12);   // tramo de 01:29:12
    int hora = ahora.getHour();
    int diaSemana = ahora.getDayOfWeek().getValue();   // 1 = lunes … 7 = domingo
    long minutosQueQuedan = ChronoUnit.MINUTES.between(ahora, fin);

    IO.println("""
             ________  _   _    _         _     ______   _ _    \s
            |__  / _ \\| \\ | |  / \\       / \\   |__  / | | | |   \s
              / / | | |  \\| | / _ \\     / _ \\    / /| | | | |   \s
             / /| |_| | |\\  |/ ___ \\   / ___ \\  / /_| |_| | |___\s
            /____\\___/|_|_\\_/_/_  \\_\\_/_/___\\_\\/____|\\___/|_____|
                    |  \\/  |  / \\  |  _ \\_   _/ _ \\/ ___|       \s
                    | |\\/| | / _ \\ | |_) || || | | \\___ \\       \s
                    | |  | |/ ___ \\|  _ < | || |_| |___) |      \s
                    |_|  |_/_/   \\_\\_| \\_\\|_| \\___/|____/       \s
            """);
    IO.readln("Pulse enter para continuar...");

    for (int i = 0; i < 100; i++) {
        IO.println();
    }

    do {
        //Esto muestra el menú y cada una de sus opciones
        IO.println("""
                1. Obtener un ticket
                2. Anular una multa
                3. Consultar fecha y hora actual, tarifas y horarios
                4. Menú de administrador""");
        opcion = Integer.parseInt(IO.readln("Indique a qué menú quiere entrar: "));
        IO.println();
        //Aquí va el switch con el que nos movemos por el menú
        switch (opcion) {
            case 1 -> {
                //Variables para dar un valor a los tramos y compararlos en switch para dar tramo de tiempo
                int residente, segundosTicket, diaSimulado = 0, mesSimulado = 0, horaSimulada = 0, minutoSimulado = 0,
                        numeroTicket, minutosEmision;
                double importe, precioTramo1, precioTramo2, precioTramo3, precioTramo4, precioTramo5;
                LocalDateTime simulador;
                //Aquí preguntamos si el usuario desea simular una fecha y hora, o en su defecto, quedarse con la actual
                do {
                    // Simulacion de un ticket
                    IO.println("""
                            Simulación de ticket y horarios
                            -------------------------------
                            1. Sí
                            2. No
                            """);
                    opSimulacion = Integer.parseInt(IO.readln("Elige una opción: "));
                    if (opSimulacion < 1 || opSimulacion > 2) {
                        IO.println("Opción no válida, vuelve a introducir");
                    }
                } while (opSimulacion != 1 && opSimulacion != 2);
                if (opSimulacion == 2) {
                    simulador = LocalDateTime.now(); //este es el "no"
                } else {
                    mesSimulado = Integer.parseInt(IO.readln("Ingrese el mes que desea simular (entre 1 y 12): "));
                    diaSimulado = Integer.parseInt(IO.readln("Ingrese el dia que desea simular (entre 1 y 31): "));
                    horaSimulada = Integer.parseInt(IO.readln("Ingrese la hora que desea simular (entre 1 y 24): "));
                    minutoSimulado = Integer.parseInt(IO.readln("Ingrese el minuto que desea simular (entre 1 y 59): "));
                    simulador = LocalDateTime.of(ahora.getYear(), mesSimulado, diaSimulado, horaSimulada, minutoSimulado); //este es el "si"
                }
                IO.println("Fecha: %d/%d/%d %d:%02d".formatted(diaSimulado, mesSimulado, simulador.getYear(), horaSimulada, minutoSimulado));
                //Aquí preguntamos si es residente o no, para después con un ternario tener claro que precio dar
                do {
                    residente = Integer.parseInt(IO.readln("""
                            ¿Es usted residente?
                                1. Si, soy residente
                                2. No, no soy residente
                            Escoja una opción para continuar:
                            """));
                } while (residente != 1 && residente != 2);

                //Ternarios que comparan para darle valor a precioTramo para usar en el if
                precioTramo1 = (residente == 1) ? TRAMO1_RESIDENTES : TRAMO1_NO_RESIDENTES;
                precioTramo2 = (residente == 1) ? TRAMO2_RESIDENTES : TRAMO2_NO_RESIDENTES;
                precioTramo3 = (residente == 1) ? TRAMO3_RESIDENTES : TRAMO3_NO_RESIDENTES;
                precioTramo4 = (residente == 1) ? TRAMO4_RESIDENTES : TRAMO4_NO_RESIDENTES;
                precioTramo5 = (residente == 1) ? TRAMO5_RESIDENTES : TRAMO5_NO_RESIDENTES;
                // if/else-if/else para elección de tramos de tiempo basados en el importe introducido
                // Bucle por si son 0 segundos y ha introducido menos de lo permitido que vuelva a preguntar
                do {
                    importe = Double.parseDouble(IO.readln("Introduzca el importe: "));
                    IO.println("Usted ha introducido: %.2f €".formatted(importe));
                    acumuladorIngresos += importe;
                    if (importe >= precioTramo5) {
                        IO.println("Su tramo de tiempo es el número 5");
                        segundosTicket = TRAMO5_SEGUNDOS;
                    } else if (importe >= precioTramo4) {
                        IO.println("Su tramo de tiempo es el número 4");
                        segundosTicket = TRAMO4_SEGUNDOS;
                    } else if (importe >= precioTramo3) {
                        IO.println("Su tramo de tiempo es el número 3");
                        segundosTicket = TRAMO3_SEGUNDOS;
                    } else if (importe >= precioTramo2) {
                        IO.println("Su tramo de tiempo es el número 2");
                        segundosTicket = TRAMO2_SEGUNDOS;
                    } else if (importe >= precioTramo1) {
                        IO.println("Su tramo de tiempo es el número 1");
                        segundosTicket = TRAMO1_SEGUNDOS;
                    } else {
                        IO.println("Importe insuficiente");
                        segundosTicket = 0;
                        IO.println();
                    }
                } while (segundosTicket == 0);
                //ESTO COMPRUEBA LAS HORAS PARA IMPRIMIR EL TICKET. PENDIENTE DE REVISION
                //Aquí calculamos la hora de fin
                LocalDateTime tiempoActual = simulador;
                int segundosRestantes = segundosTicket, hActual, mActual, minutosTotales;
                boolean estaAbierto;

                while (segundosRestantes > 0) {

                    diaSemana = tiempoActual.getDayOfWeek().getValue();
                    hActual = tiempoActual.getHour();
                    mActual = tiempoActual.getMinute();

                    //Calcular minutos totales de cada vuelta del bucle
                    minutosTotales = hActual * 60 + mActual;
                    estaAbierto = false;

                    if (diaSemana >= 1 && diaSemana <= 5) {
                        //Mañana (9:00-14:00) -> 540 a 840 | Tarde (17:00-21:00) -> 1020 a 1260
                        if ((minutosTotales >= 540 && minutosTotales < 840) || (minutosTotales >= 1020 && minutosTotales < 1260)) {
                            estaAbierto = true;
                        }
                    } else if (diaSemana == 6) {
                        //Sábado (9:00-14:00) -> 540 a 840
                        if (minutosTotales >= 540 && minutosTotales < 840) {
                            estaAbierto = true;
                        }
                    }
                    if (estaAbierto) {
                        segundosRestantes--;
                    }
                    tiempoActual = tiempoActual.plusSeconds(1);
                }
                //Codificador y número del ticket
                minutosEmision = (simulador.getHour()) * 60 + (simulador.getMinute());
                numeroTicket = (minutosEmision + 28) * 12;
                //Aquí mostramos el ticket
                IO.println("""
                        ------Ticket de estacionamiento--------
                                Ayuntamiento de Martos
                        Estacionamiento regulado - Zona Azul
                                    Martos (Jaén)
                        _______________________________________
                        Emitido: %d/%d/%d
                        Hora: %02d:%02d
                        Día y mes de vencimiento: %d/%d
                        Hora de vencimiento: %02d:%02d
                        Importe: %.2f €
                        Número de ticket: %d
                        _______________________________________
                        """.formatted(simulador.getDayOfMonth(), simulador.getMonthValue(), simulador.getYear(),
                        simulador.getHour(), simulador.getMinute(), tiempoActual.getDayOfMonth(), tiempoActual.getMonthValue(),
                        tiempoActual.getHour(), tiempoActual.getMinute(), importe, numeroTicket));
                contTickets++;
                IO.readln("Pulse enter para continuar...");
                for (int i = 0; i < 100; i++) {
                    IO.println();
                }
            } //ESTO COMPRUEBA LAS HORAS PARA IMPRIMIR EL TICKET. PENDIENTE DE REVISION
            case 2 -> {
                IO.println("""
                        1. Por exceder el tiempo permitido
                        2. Por carecer de ticket
                        """);
                op2 = Integer.parseInt(IO.readln("Introduzca una opción: "));
            }
            case 3 -> {
                IO.println("""
                        ==================================================
                        Fecha actual: %02d/%02d/%d   |   Hora actual: %02d:%02d
                        ==================================================
                        
                        TARIFAS ZONA AZUL
                        --------------------------------------------------
                        Duración      No residentes      Residentes
                        --------------------------------------------------
                        00:15:00          0,25 €           0,10 €
                        00:29:50          0,45 €           0,20 €
                        00:59:31          0,85 €           0,40 €
                        01:29:12          1,25 €           0,60 €
                        02:00:00          1,70 €           0,80 €
                        --------------------------------------------------
                        
                        HORARIO REGULADO
                        --------------------------------------------------
                        Lunes a viernes:  09:00 – 14:00  y  17:00 – 21:00
                        Sábado:           09:00 – 14:00
                        ==================================================
                        """.formatted(
                        ahora.getDayOfMonth(), ahora.getMonthValue(), ahora.getYear(),
                        horaActual.getHour(), horaActual.getMinute()));
                IO.readln("Pulse para continuar...");
                for (int i = 0; i < 100; i++) {
                    IO.println();
                }
            }
            case 4 -> {
                // Menú de admin
                IO.println();
                do {
                    // Pedimos usuario y contraseña
                    usuarioAdmin = IO.readln("Introduzca el usuario: ");
                    claveTeclado = IO.readln("Introduzca la contraseña: ");
                } while (!usuarioAdmin.equals(USUARIO) || !claveTeclado.equals(CLAVE_ADMIN));

                IO.println();
                // Submenú de opciones de admin
                IO.println("""
                        1. Dinero ingresado en tickets y tickets generados
                        2. Dinero ingresado por multas y multas anuladas
                        3. Apagar el software
                        """);
                op4 = Integer.parseInt(IO.readln("Introduzca una opción: "));
                // Dinero ingresado en tickets y tickets generados
                if (op4 == 1) {
                    IO.println("Dinero ingresado: %.2f".formatted(acumuladorIngresos));
                    IO.println("Tickets generados: %d".formatted(contTickets));
                    IO.readln("Pulse para continuar...");
                    for (int i = 0; i < 100; i++) {
                        IO.println();
                    }
                }
                // Dinero ingresado por multas y multas anuladas
                if (op4 == 2) {
                }
                // Salir del programa
                if (op4 == 3) {
                    IO.println("Apagando el sistema...");
                    apagar = true;
                }
            }
            default -> IO.println("Opción no permitida");
        }


    } while (!apagar);
}