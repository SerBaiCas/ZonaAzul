import java.time.LocalDateTime;

void main() {

    //Variables tanto para opcion como constantes para precios y tiempo
    int opcion, op2, op4, opSimulacion, contTickets = 0, contMultasAnuladas = 0, ticketValidar;
    double acumuladorIngresos = 0, acumuladorMultas = 0, importeMulta;
    String usuarioAdmin, claveTeclado, ticketsAnulados = "-";
    final String CLAVE_ADMIN = "1234", USUARIO = "admin";
    final int TRAMO1_SEGUNDOS = 900, TRAMO2_SEGUNDOS = 1790, TRAMO3_SEGUNDOS = 3571, TRAMO4_SEGUNDOS = 5352,
            TRAMO5_SEGUNDOS = 7200, IDENTIF = 5;
    final double TRAMO1_RESIDENTES = 0.10, TRAMO2_RESIDENTES = 0.20, TRAMO3_RESIDENTES = 0.40, TRAMO4_RESIDENTES = 0.60,
            TRAMO5_RESIDENTES = 0.80, MULTA_EXCEDIDO = 3.00, MULTA_NO_TICKET = 6.00;
    final double TRAMO1_NO_RESIDENTES = 0.25, TRAMO2_NO_RESIDENTES = 0.45, TRAMO3_NO_RESIDENTES = 0.85,
            TRAMO4_NO_RESIDENTES = 1.25, TRAMO5_NO_RESIDENTES = 1.70;
    boolean apagar = false;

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
        try {
            opcion = Integer.parseInt(IO.readln("Indique a qué menú quiere entrar: "));
        } catch (NumberFormatException e) {
            opcion = -1;
        }
        IO.println();
        //Aquí va el switch con el que nos movemos por el menú
        switch (opcion) {
            case 1 -> {
                //Variables del simulador junto a las variables de los precios y codificador.
                int residente, segundosTicket, diaSimulado = 0, mesSimulado = 0, horaSimulada = 0, minutoSimulado = 0,
                        numeroTicket, minutosEmision, diasMes;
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
                    try {
                        opSimulacion = Integer.parseInt(IO.readln("Elige una opción: "));
                    } catch (NumberFormatException e) {
                        opSimulacion = -1;
                    }
                    if (opSimulacion < 1 || opSimulacion > 2) {
                        IO.println("Opción no válida, vuelve a introducir");
                    }
                } while (opSimulacion != 1 && opSimulacion != 2);
                if (opSimulacion == 2) {
                    simulador = LocalDateTime.now(); //este es el "no"
                } else {
                    //Preguntamos mes a simular
                    do{
                        try {
                            mesSimulado = Integer.parseInt(IO.readln("Ingrese el mes que desea simular (entre 1 y 12): "));
                        } catch (NumberFormatException e) {
                            mesSimulado = -1;
                        }
                        if(mesSimulado > 12 || mesSimulado < 1){
                            IO.println("Mes inválido. Introduce un mes correcto.");
                        }
                    }while(mesSimulado > 12 || mesSimulado < 1);
                    //Preguntamos dias a simular
                    if(mesSimulado == 4 || mesSimulado == 6 || mesSimulado == 9 || mesSimulado == 11){
                        diasMes =30;
                    }else if(mesSimulado == 2){
                        diasMes = 28;
                    }else diasMes = 31;
                    do{
                        try {
                            diaSimulado = Integer.parseInt(IO.readln("Ingrese el dia a simular: "));
                        } catch (NumberFormatException e) {
                            diaSimulado = -1;
                        }
                        if(diaSimulado > diasMes || diaSimulado < 1){
                            IO.println("Día inválido. Introduce un dia correcto.");
                        }
                    }while (diaSimulado > diasMes || diaSimulado < 1);
                    //Preguntamos por hora a simular
                    do{
                        try{
                            horaSimulada = Integer.parseInt(IO.readln("Ingrese la hora a simular: "));
                        } catch (NumberFormatException e) {
                            horaSimulada = -1;
                        }
                        if(horaSimulada < 9 || (horaSimulada >= 14 && horaSimulada < 17) || horaSimulada >= 21) {
                            IO.println("Hora no válida.");
                        }
                    }while(horaSimulada < 9 || (horaSimulada >= 14 && horaSimulada < 17) || horaSimulada >= 21);
                    //Preguntamos minutos a simular
                    do{
                        try {
                            minutoSimulado = Integer.parseInt(IO.readln("Ingrese los minutos a simular: "));
                        } catch (NumberFormatException e) {
                            minutoSimulado = -1;
                        }
                        if(minutoSimulado > 59 || minutoSimulado < 0){
                            IO.println("Minutos no válidos.");
                        }
                    }while(minutoSimulado > 59 || minutoSimulado < 0);
                    simulador = LocalDateTime.of(LocalDateTime.now().getYear(), mesSimulado, diaSimulado, horaSimulada, minutoSimulado); //este es el "si"
                }
                IO.println("Fecha: %d/%d/%d %d:%02d".formatted(diaSimulado, mesSimulado, simulador.getYear(), horaSimulada, minutoSimulado));
                //Aquí preguntamos si es residente o no, para después con un ternario tener claro que precio dar
                do {
                    try {
                        residente = Integer.parseInt(IO.readln("""
                                ¿Es usted residente?
                                    1. Si, soy residente
                                    2. No, no soy residente
                                Escoja una opción para continuar:
                                """));
                    } catch (NumberFormatException e) {
                        residente = -1;
                    }
                    if (residente != 1 && residente != 2) {
                        IO.println("Opción no válida");
                    }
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
                    try {
                        importe = Double.parseDouble(IO.readln("Introduzca el importe: "));
                    } catch (NumberFormatException e) {
                        importe = -1.0;
                    }
                    IO.println("Usted ha introducido: %.2f €".formatted(importe));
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
                //Acumulamos el importe en una caja global
                acumuladorIngresos += importe;
                //Aquí calculamos la hora de fin
                LocalDateTime tiempoActual = simulador;
                int segundosRestantes = segundosTicket, hActual, mActual, minutosTotales, diaSemana;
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
                numeroTicket = (minutosEmision + simulador.getDayOfMonth() * 1440 + simulador.getMonthValue() * 1440 * 32 + IDENTIF * 600000 + 28) * 12;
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
                           Excmo. Ayuntamiento de Martos
                            Plaza de la Constitución, 1
                               23600 Martos (Jaén)
                                 CIF: P2306000D
                               Telf: 953 21 00 00
                                 www.martos.es
                        _______________________________________
                        """.formatted(simulador.getDayOfMonth(), simulador.getMonthValue(), simulador.getYear(),
                        simulador.getHour(), simulador.getMinute(), tiempoActual.getDayOfMonth(), tiempoActual.getMonthValue(),
                        tiempoActual.getHour(), tiempoActual.getMinute(), importe, numeroTicket));
                // Cuenta los tickets cada vez que se saca uno
                contTickets++;
                IO.readln("Pulse enter para continuar...");
                for (int i = 0; i < 100; i++) {
                    IO.println();
                }
            } //ESTO COMPRUEBA LAS HORAS PARA IMPRIMIR EL TICKET.
            case 2 -> {
                boolean multaAnulada = false;
                int numeroReferencia = 0;
                importeMulta = 0.0;

                do {
                    try {
                        op2 = Integer.parseInt(IO.readln("""
                                1. Por exceder el tiempo permitido
                                2. Por carecer de ticket
                                Introduce una opción:
                                """));
                    } catch (NumberFormatException e) {
                        op2 = -1;
                    }
                    if (op2 != 1 && op2 != 2) {
                        IO.println("Opción no válida.");
                    }
                } while (op2 != 1 && op2 != 2);

                try {
                    ticketValidar = Integer.parseInt(IO.readln("Introduzca el número de ticket de la multa: "));
                } catch (NumberFormatException e) {
                    ticketValidar = -1; // Valor no válido que fallará la validación matemática
                }// Valor no válido que fallará la validación matemática
                if (op2 == 1) {
                    int valorDescifrado = (ticketValidar / 12) - 28,
                            idLeido = valorDescifrado / 600000,
                            restoSinId = valorDescifrado % 600000,
                            mesLeido = restoSinId / 46080,
                            restoSinMes = restoSinId % 46080,
                            diaLeido = restoSinMes / 1440;

                    // Comprobamos si el ticket es múltiplo de 12 y positivo, además de comprobar el identificador
                    if (ticketValidar % 12 == 0 && ticketValidar > 0 && idLeido == IDENTIF && mesLeido >= 1 &&
                            mesLeido <= 12 && diaLeido >= 1) {
                        // Comprobamos si el ticket ya existe en nuestro String de bloqueados
                        if (ticketsAnulados.contains("-" + ticketValidar + "-")) {
                            IO.println("Error: Este ticket ya ha sido utilizado para anular una multa.");
                        } else {
                            importeMulta = MULTA_EXCEDIDO;
                            acumuladorMultas += importeMulta;
                            contMultasAnuladas++;
                            multaAnulada = true;
                            // Guardamos el ticket en el String para bloquearlo en el futuro
                            ticketsAnulados += ticketValidar + "-";
                            IO.println("¡Ticket validado correctamente!");
                            IO.println("Multa anulada con éxito. Importe abonado: %.2f €".formatted(importeMulta));
                        }
                    } else {
                        IO.println("Error: El número de ticket no es válido o no pertenece a este sistema.");
                    }
                } else {
                    int valorDescifrado = (ticketValidar / 12) - 28,
                            idLeido = valorDescifrado / 600000,
                            restoSinId = valorDescifrado % 600000,
                            mesLeido = restoSinId / 46080,
                            restoSinMes = restoSinId % 46080,
                            diaLeido = restoSinMes / 1440;
                    // Comprobamos si el ticket es múltiplo de 12 y positivo, además de comprobar el identificador
                    if (ticketValidar % 12 == 0 && ticketValidar > 0 && idLeido == IDENTIF && mesLeido >= 1 &&
                            mesLeido <= 12 && diaLeido >= 1) {
                        // Comprobamos si el ticket ya existe en nuestro String de bloqueados
                        if (ticketsAnulados.contains("-" + ticketValidar + "-")) {
                            IO.println("Error: Este ticket ya ha sido utilizado para anular una multa.");
                        } else {
                            importeMulta = MULTA_NO_TICKET;
                            acumuladorMultas += importeMulta;
                            contMultasAnuladas++;
                            multaAnulada = true;
                            // Guardamos el ticket en el String para bloquearlo en el futuro
                            ticketsAnulados += ticketValidar + "-";
                            LocalDateTime momentoMulta = LocalDateTime.now();
                            int minutosMulta = (momentoMulta.getHour() * 60) + momentoMulta.getMinute();
                            numeroReferencia = (contMultasAnuladas * 31 + minutosMulta) * 11;
                            IO.println("¡Ticket validado correctamente!");
                            IO.println("Multa anulada con éxito. Importe abonado: %.2f €".formatted(importeMulta));
                        }
                    } else {
                        IO.println("Error: El número de ticket no es válido o no pertenece a este sistema.");
                    }
                }

                // Generación del comprobante / número de referencia si la multa se anuló con éxito
                if (multaAnulada) {
                    LocalDateTime momentoMulta = LocalDateTime.now();

                    // Si se anuló por la opción 1, calculamos su referencia original
                    if (op2 == 1) {
                        int minutosMulta = (momentoMulta.getHour() * 60) + momentoMulta.getMinute();
                        numeroReferencia = (contMultasAnuladas + 1440 + minutosMulta) * 7 * 13;
                    }

                    IO.println("""
                            
                            ------- COMPROBANTE DE ANULACIÓN -------
                            Fecha: %02d/%02d/%d
                            Hora: %02d:%02d
                            Importe Abonado: %.2f €
                            Nº de Referencia: %d
                            ----------------------------------------
                            """.formatted(momentoMulta.getDayOfMonth(), momentoMulta.getMonthValue(), momentoMulta.getYear(),
                            momentoMulta.getHour(), momentoMulta.getMinute(), importeMulta, numeroReferencia));
                }

                IO.readln("Pulse enter para continuar...");
                for (int i = 0; i < 100; i++) {
                    IO.println();
                }
            }
            case 3 -> {
                // Información de fecha, hora, tarifas y horarios
                LocalDateTime ahoraCaso3 = LocalDateTime.now();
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
                        ahoraCaso3.getDayOfMonth(), ahoraCaso3.getMonthValue(), ahoraCaso3.getYear(),
                        ahoraCaso3.getHour(), ahoraCaso3.getMinute()));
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
                    if(!usuarioAdmin.equals(USUARIO) || !claveTeclado.equals(CLAVE_ADMIN)){
                        IO.println("Usuario o contraseña equivocado.");
                    }
                } while (!usuarioAdmin.equals(USUARIO) || !claveTeclado.equals(CLAVE_ADMIN));

                IO.println();
                // Submenú de opciones de admin
                do {
                    try {
                        op4 = Integer.parseInt(IO.readln("""
                         1. Dinero ingresado en tickets y tickets generados
                         2. Dinero ingresado por multas y multas anuladas
                         3. Apagar el software
                
                         Introduzca una opción:"""));

                        if (op4 < 1 || op4 > 3) {
                            IO.println("Opción no válida.");
                        }
                    } catch (NumberFormatException e) {
                        op4 = -1; // Forzamos un valor inválido para que repita el bucle si meten letras
                        IO.println("Por favor, introduzca un número válido.");
                    }
                } while (op4 < 1 || op4 > 3);
                // Dinero ingresado en tickets y tickets generados
                if (op4 == 1) {
                    IO.println("""
                            ----------------------
                            Dinero Ingresado: %.2f €
                            Tickets generados: %d
                            ----------------------
                            """.formatted(acumuladorIngresos, contTickets));
                    IO.readln("Pulse para continuar...");
                    for (int i = 0; i < 100; i++) {
                        IO.println();
                    }
                }
                // Dinero ingresado por multas y multas anuladas
                if (op4 == 2) {
                    IO.println("""
                            -----------------------------------
                            REPORTE DE MULTAS:
                            Dinero ingresado por multas: %.2f €
                            Multas anuladas: %d
                            -----------------------------------
                            """.formatted(acumuladorMultas, contMultasAnuladas));
                    IO.readln("Pulse para continuar...");
                    for (int i = 0; i < 100; i++) {
                        IO.println();
                    }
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