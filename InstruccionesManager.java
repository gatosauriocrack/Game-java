import java.util.Scanner;

public class InstruccionesManager {
    private Scanner scanner;

    public InstruccionesManager(Scanner sharedScanner) {
        this.scanner = sharedScanner;
    }

    // --- Menú de Instrucciones (secundario) ---
    public void mostrarMenuInstrucciones() {
        boolean enMenuInstrucciones = true;
        while (enMenuInstrucciones) {
            System.out.println("\n--- Menú de Instrucciones ---");
            System.out.println("1. TresEnRaya");
            System.out.println("2. TirarDados");
            System.out.println("3. BatallaNaval");
            System.out.println("4. Memorama");
            System.out.println("5. Ahorcado");
            System.out.println("6. Ajedrez");
            System.out.println("7. Damas (Próximamente)");
            System.out.println("10. Volver al Menú Principal");
            
            // Usamos el método auxiliar del Main para obtener una entrada válida
            int opcionInstrucciones = Main.getValidIntInput("Entrada inválida. Por favor, ingresa un número.", "Elige una opción: ");

            switch (opcionInstrucciones) {
                case 1:
                    mostrarManualTresEnRaya();
                    mostrarHistoriaTresEnRaya();
                    pausarConsola();
                    break;
                case 2:
                    mostrarManualTirarDados();
                    mostrarHistoriaTirarDados();
                    pausarConsola();
                    break;
                case 3:
                    mostrarManualBatallaNaval();
                    mostrarHistoriaBatallaNaval();
                    pausarConsola();
                    break;
                case 4:
                    mostrarManualMemorama();
                    mostrarHistoriaMemorama();
                    pausarConsola();
                    break;
                case 5:
                    mostrarManualAhorcado();
                    mostrarHistoriaAhorcado();
                    pausarConsola();
                    break;
                case 6:
                    mostrarManualAjedrez();
                    mostrarHistoriaAjedrez();
                    pausarConsola();
                    break;
                case 7:
                    mostrarManualDamas();
                    mostrarHistoriaDamas();
                    pausarConsola();
                    break;
                case 10:
                    enMenuInstrucciones = false;
                    System.out.println("Volviendo al Menú Principal...");
                    break;
                default:
                    System.out.println("Opción no válida. Por favor, elige una opción del 1 al 7 o 10.");
            }
        }
    }

    // Método auxiliar para pausar la consola
    private void pausarConsola() {
        System.out.println("\nPresiona Enter para volver al Menú de Instrucciones...");
        scanner.nextLine();
    }

    // --- MANUAL DE JUEGOS ---

    private void mostrarManualTresEnRaya() {
        System.out.println("\n" + Main.ANSI_YELLOW + "--- MANUAL DE TRES EN RAYA ---" + Main.ANSI_RESET);
        System.out.println(Main.ANSI_CYAN + "Cómo Jugar (Reglas Generales):" + Main.ANSI_RESET);
        System.out.println(" * El objetivo es conseguir " + Main.ANSI_GREEN + "tres de tus símbolos ('X' o 'O')" + Main.ANSI_RESET + " en línea recta (horizontal, vertical o diagonal).");
        System.out.println(" * Se juega en un tablero de 3x3, donde cada casilla tiene un número del 1 al 9.");
        System.out.println(" * Los jugadores se turnan para colocar su símbolo en una casilla vacía.");
        System.out.println(" * " + Main.ANSI_RED + "'X' se imprime en color Rojo." + Main.ANSI_RESET);
        System.out.println(" * " + Main.ANSI_BLUE + "'O' se imprime en color Azul." + Main.ANSI_RESET);
        System.out.println(" * Si todas las casillas se llenan y nadie ha ganado, es un " + Main.ANSI_WHITE + "empate." + Main.ANSI_RESET);

        System.out.println("\n" + Main.ANSI_CYAN + "Modo: Jugador vs. Bot" + Main.ANSI_RESET);
        System.out.println(" * Puedes elegir tu símbolo y una de las tres dificultades del bot: " + Main.ANSI_GREEN + "Normal" + Main.ANSI_RESET + ", " + Main.ANSI_YELLOW + "Difícil" + Main.ANSI_RESET + " o " + Main.ANSI_RED + "Extremo" + Main.ANSI_RESET + ".");
        System.out.println(" * El bot " + Main.ANSI_GREEN + "Normal" + Main.ANSI_RESET + " es básico, el " + Main.ANSI_YELLOW + "Difícil" + Main.ANSI_RESET + " es más astuto y el " + Main.ANSI_RED + "Extremo" + Main.ANSI_RESET + " juega de forma óptima, haciendo que sea casi imposible ganar.");
        System.out.println(" * El bot te indicará su movimiento después de que realices el tuyo.");
    }

    private void mostrarHistoriaTresEnRaya() {
        System.out.println("\n" + Main.ANSI_BOLD + Main.ANSI_YELLOW + "--- HISTORIA DE TRES EN RAYA ---" + Main.ANSI_RESET);
        System.out.println("El Tres en Raya, también conocido como " + Main.ANSI_PURPLE + "Ceritos y Cruces o Gato" + Main.ANSI_RESET + ", es uno de los juegos más antiguos del mundo.");
        System.out.println("Se han encontrado versiones primitivas en el antiguo " + Main.ANSI_BLUE + "Egipto (1300 a.C.)" + Main.ANSI_RESET + " y en el " + Main.ANSI_PURPLE + "Imperio Romano" + Main.ANSI_RESET + ", donde se le llamaba " + Main.ANSI_PURPLE + "Terni Lapilli" + Main.ANSI_RESET + ".");
        System.out.println("El juego se popularizó en " + Main.ANSI_BLUE + "Europa" + Main.ANSI_RESET + " y en la era moderna fue uno de los primeros juegos en ser programados para ordenadores en las décadas de " + Main.ANSI_YELLOW + "1940 y 1960" + Main.ANSI_RESET + ", sirviendo para probar las primeras formas de " + Main.ANSI_GREEN + "inteligencia artificial" + Main.ANSI_RESET + ".");
    }

    private void mostrarManualTirarDados() {
        System.out.println("\n" + Main.ANSI_BOLD + Main.ANSI_PURPLE + "--- MANUAL DE TIRAR DADOS ---" + Main.ANSI_RESET);
        System.out.println("El objetivo de este juego es simular la tirada de uno o más dados.");
        System.out.println("Puedes elegir la cantidad de dados que quieres lanzar y el juego mostrará el resultado de cada uno y la suma total.");
        System.out.println("\n" + Main.ANSI_CYAN + "REGLAS BÁSICAS:" + Main.ANSI_RESET);
        System.out.println("- El juego te preguntará cuántos dados quieres lanzar. Debes elegir un número entre 1 y 6.");
        System.out.println("- Se te mostrará el resultado individual de cada dado (cada dado tiene 6 caras).");
        System.out.println("- Al final, verás la suma total de todos los dados.");
        System.out.println("- Es una herramienta simple para juegos de mesa, rol o para obtener números aleatorios.");
    }

    private void mostrarHistoriaTirarDados() {
        System.out.println("\n" + Main.ANSI_BOLD + Main.ANSI_PURPLE + "--- HISTORIA Y ORIGEN DE LOS DADOS ---" + Main.ANSI_RESET);
        System.out.println("Los dados son, sin duda, uno de los instrumentos de juego más antiguos conocidos por la humanidad.");
        System.out.println("Se han encontrado dados hechos de hueso, marfil y piedra en excavaciones que datan de " + Main.ANSI_YELLOW + "miles de años" + Main.ANSI_RESET + ".");
        System.out.println("Su origen se remonta a la antigua " + Main.ANSI_LIGHT_BLUE + "Mesopotamia y el valle del Indo" + Main.ANSI_RESET + " (actual Pakistán) alrededor del " + Main.ANSI_YELLOW + "3000 a.C." + Main.ANSI_RESET + ".");
        System.out.println("Se utilizaban tanto para juegos de azar como para propósitos adivinatorios o rituales.");
        System.out.println("Los " + Main.ANSI_PURPLE + "romanos" + Main.ANSI_RESET + " eran grandes aficionados a los juegos de dados y a menudo se les asociaba con la suerte.");
        System.out.println("Con el tiempo, la forma de los dados se estandarizó en el cubo de seis caras que conocemos hoy, pero las civilizaciones antiguas usaban dados con muchas formas diferentes.");
    }

    private void mostrarManualBatallaNaval() {
        System.out.println("\n" + Main.ANSI_BOLD + Main.ANSI_LIGHT_BLUE + "--- MANUAL DE BATALLA NAVAL ---" + Main.ANSI_RESET);
        System.out.println("El objetivo es ser el primero en hundir todos los barcos del oponente.");
        System.out.println("El juego se juega en una cuadrícula de 8x8 con letras de la 'A' a la 'H' y números del '1' al '8'.");
        System.out.println("\n" + Main.ANSI_CYAN + "REGLAS BÁSICAS:" + Main.ANSI_RESET);
        System.out.println("- Cada jugador tiene un conjunto de barcos que debe colocar en su tablero de forma secreta. Los tamaños de los barcos son: 4, 3, 3, 2, 2.");
        System.out.println("- Se te pedirá que ingreses la fila (1-8), la columna (A-H) y la orientación (H para horizontal, V para vertical) para cada barco.");
        System.out.println("- Los barcos no pueden superponerse ni salirse del tablero.");
        System.out.println("- Los jugadores se turnan para 'disparar' a una casilla del oponente.");
        System.out.println("- Un disparo puede ser un 'impacto' (le diste a un barco) o 'agua' (fallaste).");
        System.out.println("- El juego te indicará si tu disparo fue un impacto o agua.");
        System.out.println("- Cuando todas las partes de un barco han sido impactadas, el barco es 'hundido'.");
        System.out.println("- El primer jugador en hundir todos los barcos de su oponente gana la partida.");
    }

    private void mostrarHistoriaBatallaNaval() {
        System.out.println("\n" + Main.ANSI_BOLD + Main.ANSI_LIGHT_BLUE + "--- HISTORIA Y ORIGEN DE BATALLA NAVAL ---" + Main.ANSI_RESET);
        System.out.println("La Batalla Naval, también conocido como 'Hundir la Flota', es un juego de estrategia por turnos para dos jugadores.");
        System.out.println("Aunque su origen exacto no está claro, una versión temprana del juego llamada 'Salvo' se jugó por primera vez en la " + Main.ANSI_YELLOW + "Primera Guerra Mundial" + Main.ANSI_RESET + ".");
        System.out.println("El juego fue popularizado en 1931 por la compañía " + Main.ANSI_PURPLE + "Starex" + Main.ANSI_RESET + " con el nombre de 'Broadsides'.");
        System.out.println("La versión moderna y más conocida fue lanzada como un juego de mesa de plástico por la compañía " + Main.ANSI_GREEN + "Milton Bradley" + Main.ANSI_RESET + " en " + Main.ANSI_YELLOW + "1967" + Main.ANSI_RESET + ", y desde entonces se ha convertido en un clásico en todo el mundo.");
    }

    private void mostrarManualMemorama() {
        System.out.println("\n" + Main.ANSI_BOLD + Main.ANSI_GREEN + "--- MANUAL DEL MEMORAMA ---" + Main.ANSI_RESET);
        System.out.println("El Memorama, o juego de la memoria, es un juego de cartas para uno o más jugadores.");
        System.out.println("El objetivo es encontrar todos los pares de cartas iguales en el tablero.");
        System.out.println("\n" + Main.ANSI_CYAN + "REGLAS BÁSICAS:" + Main.ANSI_RESET);
        System.out.println("- El tablero es de 6 filas por 5 columnas. Las cartas son pares de útiles escolares.");
        System.out.println("- Cada turno, puedes voltear dos cartas.");
        System.out.println("- Si las dos cartas son iguales, se quedarán boca arriba. Continúas tu turno.");
        System.out.println("- Si las dos cartas son diferentes, se voltearán de nuevo y tu turno terminará.");
        System.out.println("- El juego te mostrará el tablero, tu puntuación y el número de intentos que llevas.");
        System.out.println("- La partida termina cuando todas las parejas han sido encontradas. Puedes escribir 'salir' para terminar la partida en cualquier momento.");
    }

    private void mostrarHistoriaMemorama() {
        System.out.println("\n" + Main.ANSI_BOLD + Main.ANSI_GREEN + "--- HISTORIA Y ORIGEN DEL MEMORAMA ---" + Main.ANSI_RESET);
        System.out.println("El Memorama es un juego clásico que se ha utilizado durante generaciones para mejorar la memoria visual y a corto plazo.");
        System.out.println("Aunque su origen exacto es incierto, juegos de cartas similares han existido en varias culturas durante " + Main.ANSI_YELLOW + "siglos" + Main.ANSI_RESET + ".");
        System.out.println("La versión moderna y comercial fue popularizada en la década de " + Main.ANSI_PURPLE + "1950" + Main.ANSI_RESET + " bajo el nombre de 'Concentration' en Estados Unidos y 'Memorama' en otros lugares.");
        System.out.println("Es un juego muy popular en el ámbito " + Main.ANSI_CYAN + "educativo" + Main.ANSI_RESET + " y para todas las edades por su simplicidad y sus beneficios cognitivos.");
    }

    private void mostrarManualAhorcado() {
        System.out.println("\n" + Main.ANSI_BOLD + Main.ANSI_LIGHT_CYAN + "--- MANUAL DE AHORCADO ---" + Main.ANSI_RESET);
        System.out.println("El Ahorcado es un juego de adivinanzas en el que tienes que adivinar una palabra secreta.");
        System.out.println("Tienes un número limitado de intentos para adivinar las letras correctas.");
        System.out.println("\n" + Main.ANSI_CYAN + "MODOS DE JUEGO:" + Main.ANSI_RESET);
        System.out.println("- " + Main.ANSI_PURPLE + "1. Jugar (Un Jugador):" + Main.ANSI_RESET + " El juego seleccionará una palabra al azar de una categoría que elijas. Las categorías disponibles son: ANIMALES, FRUTAS, PAISES, PROFESIONES, OBJETOS.");
        System.out.println("- " + Main.ANSI_PURPLE + "2. Jugar (Dos Jugadores):" + Main.ANSI_RESET + " Un jugador introduce una palabra secreta para que el otro la adivine.");
        System.out.println("\n" + Main.ANSI_CYAN + "REGLAS BÁSICAS:" + Main.ANSI_RESET);
        System.out.println("- La palabra se muestra como una serie de guiones bajos ('_').");
        System.out.println("- Tienes 6 intentos (vidas). Cada vez que adivinas una letra que no está en la palabra, pierdes un intento.");
        System.out.println("- Si adivinas una letra correcta, todas las apariciones de esa letra en la palabra se revelan.");
        System.out.println("- Ganas si adivinas todas las letras de la palabra antes de perder todos tus intentos.");
        System.out.println("- Pierdes si te quedas sin intentos antes de adivinar la palabra.");
        System.out.println("- Puedes escribir 'salir' en cualquier momento para terminar la partida actual.");
    }

    private void mostrarHistoriaAhorcado() {
        System.out.println("\n" + Main.ANSI_BOLD + Main.ANSI_LIGHT_CYAN + "--- HISTORIA Y ORIGEN DE AHORCADO ---" + Main.ANSI_RESET);
        System.out.println("El origen del juego del Ahorcado es " + Main.ANSI_PURPLE + "incierto" + Main.ANSI_RESET + ", pero se cree que se popularizó en la " + Main.ANSI_YELLOW + "época victoriana" + Main.ANSI_RESET + " en Inglaterra.");
        System.out.println("Aunque se desconoce su creador, el juego ha sido un pasatiempo popular durante más de " + Main.ANSI_YELLOW + "un siglo" + Main.ANSI_RESET + ".");
        System.out.println("Una de sus primeras menciones escritas fue en el libro 'The Oxford Dictionary of Nursery Rhymes' en " + Main.ANSI_YELLOW + "1894" + Main.ANSI_RESET + ", donde se le describe como un juego de palabras.");
        System.out.println("A lo largo del tiempo, se ha adaptado a diferentes formatos, incluyendo versiones digitales y de televisión, pero su mecánica de juego ha permanecido prácticamente intacta.");
    }

    private void mostrarManualAjedrez() {
        System.out.println("\n" + Main.ANSI_BOLD + Main.ANSI_ORANGE + "--- MANUAL DE AJEDREZ ---" + Main.ANSI_RESET);
        System.out.println("Este es un juego de ajedrez básico por consola con 2 opciones: Con Amigos y/o con un bot (que sige en programación).");
        System.out.println("\n" + Main.ANSI_YELLOW + "COMANDOS:" + Main.ANSI_RESET);
        System.out.println("- Para mover una pieza, usa el formato: " + Main.ANSI_CYAN + "[Tipo],[CasillaDestino]" + Main.ANSI_RESET);
        System.out.println("  Ejemplos:");
        System.out.println("  - Para mover un peón a e4: " + Main.ANSI_LIGHT_BLUE + "P,e4" + Main.ANSI_RESET);
        System.out.println("  - Para mover un caballo a g1: " + Main.ANSI_LIGHT_BLUE + "C,g1" + Main.ANSI_RESET);
        System.out.println("  - Para mover la reina a d5: " + Main.ANSI_LIGHT_BLUE + "Q,d5" + Main.ANSI_RESET);
        System.out.println("  Los tipos de pieza son: " + Main.ANSI_WHITE + "P (Peón), T (Torre), C (Caballo), A (Alfil), Q (Reina), R (Rey)." + Main.ANSI_RESET);
        System.out.println("  Las casillas se nombran como en el ajedrez estándar (ej. a1, h8).");
        System.out.println("- Para salir de una partida y volver al menú principal: escribir '" + Main.ANSI_RED + "salir" + Main.ANSI_RESET + "'.");
        System.out.println("\n" + Main.ANSI_YELLOW + "REGLAS BÁSICAS (¡Aún sin validaciones avanzadas!):" + Main.ANSI_RESET);
        System.out.println("- El juego sigue las reglas básicas de movimiento de cada pieza.");
        System.out.println("- Las piezas no pueden saltar sobre otras, excepto el " + Main.ANSI_PURPLE + "Caballo." + Main.ANSI_RESET);
        System.out.println("- No se valida " + Main.ANSI_LIGHT_RED + "Jaque, Jaque Mate ni Ahogado" + Main.ANSI_RESET + " automáticamente.");
        System.out.println("- No hay movimientos especiales como Enroque o Captura al paso.");
        System.out.println("- La IA utiliza el algoritmo " + Main.ANSI_GREEN + "Minimax con Poda Alpha-Beta." + Main.ANSI_RESET);
    }

    private void mostrarHistoriaAjedrez() {
        System.out.println("\n" + Main.ANSI_BOLD + Main.ANSI_ORANGE + "--- HISTORIA Y ORIGEN DEL AJEDREZ ---" + Main.ANSI_RESET);
        System.out.println("El " + Main.ANSI_WHITE + "ajedrez" + Main.ANSI_RESET + " es un juego de estrategia de tablero para dos jugadores.");
        System.out.println("Se considera derivado del juego indio " + Main.ANSI_PURPLE + "Chaturanga" + Main.ANSI_RESET + ", que surgió en el " + Main.ANSI_YELLOW + "siglo VI" + Main.ANSI_RESET + ".");
        System.out.println("A lo largo de los siglos, se extendió por " + Main.ANSI_LIGHT_BLUE + "Persia, el mundo árabe y Europa" + Main.ANSI_RESET + ",");
        System.out.println("evolucionando hasta el juego moderno que conocemos hoy.");
        System.out.println("Su diseño refleja estructuras sociales y militares antiguas.");
        System.out.println("Es conocido por su " + Main.ANSI_CYAN + "complejidad" + Main.ANSI_RESET + ", lo que lo convierte en un símbolo de agudeza mental.");
        System.out.println("Ha influido en la " + Main.ANSI_GREEN + "cultura, las matemáticas y la inteligencia artificial" + Main.ANSI_RESET + ".");
    }
    
    // --- MÉTODOS PENDIENTES ---
    
    private void mostrarManualDamas() {
        // TODO: Implementar instrucciones para Damas aquí
        System.out.println("\n" + Main.ANSI_BOLD + Main.ANSI_RED + "--- MANUAL DE DAMAS ---" + Main.ANSI_RESET);
        System.out.println("Instrucciones del juego de Damas (pendiente de implementación).");
    }

    private void mostrarHistoriaDamas() {
        // TODO: Implementar historia para Damas aquí
        System.out.println("\n" + Main.ANSI_BOLD + Main.ANSI_RED + "--- HISTORIA Y ORIGEN DE LAS DAMAS ---" + Main.ANSI_RESET);
        System.out.println("Historia del juego de Damas (pendiente de implementación).");
    }
}
