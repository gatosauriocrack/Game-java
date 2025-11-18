import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

class Ahorcado {

    private Scanner scanner;
    private Random random;
    private Monedas monedas; // <-- NUEVA VARIABLE DE INSTANCIA

    private String palabraSecretaAhorcado;
    private StringBuilder palabraAdivinadaAhorcado;
    private int intentosRestantesAhorcado;
    private Set<Character> letrasIntentadasAhorcado;
    private HashMap<String, ArrayList<String>> diccionarioAhorcado;
    private Set<String> palabrasUsadasEnSesionAhorcado;
    
    // Se elimina la línea "public static Monedas monedas = new Monedas();"

    public Ahorcado(Scanner scanner, Random random, Monedas monedas) { // <-- CONSTRUCTOR MODIFICADO
        this.scanner = scanner;
        this.random = random;
        this.monedas = monedas; // <-- ASIGNACIÓN DE LA VARIABLE
        this.diccionarioAhorcado = new HashMap<>();
        this.palabrasUsadasEnSesionAhorcado = new HashSet<>();
        inicializarDiccionarioAhorcado();
    }

    public void mostrarMenuAhorcado() {
        System.out.println("\n--- Ahorcado ---");
        int opcion;
        do {
            System.out.println("1. Jugar (Un Jugador)");
            System.out.println("2. Jugar (Dos Jugadores)");
            System.out.println("3. Ver Saldo de Monedas");
            System.out.println("4. Volver al Menú Principal");

            opcion = getValidIntInput("Entrada inválida. Por favor, introduce un número.", "Ingresa una opción: ");

            switch (opcion) {
                case 1:
                    jugarAhorcadoUnJugador();
                    break;
                case 2:
                    jugarAhorcadoDosJugadores();
                    break;
                case 3:
                    System.out.println(Main.ANSI_BRIGHT_YELLOW + "Tu saldo actual es: " + monedas.getSaldo() + " monedas." + Main.ANSI_RESET);
                    break;
                case 4:
                    System.out.println("Volviendo al Menú Principal...");
                    break;
                default:
                    System.out.println("Opción no válida. Inténtalo de nuevo.");
            }
        } while (opcion != 4);
    }

    private void inicializarDiccionarioAhorcado() {
        ArrayList<String> animales = new ArrayList<>(Arrays.asList(
                "PERRO", "GATO", "ELEFANTE", "LEON", "TIGRE", "JIRAFA", "MONO", "CEBRA", "DELFIN",
                "BALLENA", "OSO", "ZORRO", "LOBO", "CONEJO", "PANDA", "KOALA", "PINGUINO", "CANGURO",
                "MURCIELAGO", "RINOCERONTE", "HIPOPOTAMO", "GORILA", "CHIMPANCE", "COCODRILO",
                "SERPIENTE", "ARANA", "MARIPOSA", "ABEJA", "PEZ", "PAJARO", "CABALLO", "VACA",
                "CERDO", "OVEJA", "GALLINA", "PATO", "RATA", "RATON", "ARDILLA", "MAPACHE", "COMADREJA",
                "CASTOR", "NUTRIA", "CAMALEON", "GECO", "IGUANA", "TORTUGA", "SAPO", "RANA",
                "SALAMANDRA", "FLAMENCO", "AGUILA", "HALCON", "BUHO", "COLIBRI", "CONDOR",
                "JAGUAR", "BUFALO", "CAMELLO", "LEOPARDO", "PULPO", "CALAMAR", "CANGREJO",
                "HAMSTER", "LORO", "GOLONDRINA", "PAVO", "CISNE", "PUMA", "COYOTE", "VICUÑA", "LLAMA"
        ));
        diccionarioAhorcado.put("ANIMALES", animales);

        ArrayList<String> frutas = new ArrayList<>(Arrays.asList(
                "MANZANA", "PLATANO", "NARANJA", "UVA", "FRESA", "SANDIA", "MELON", "KIWI",
                "PIÑA", "MANGO", "CEREZA", "LIMON", "LIMA", "PERA", "DURAZNO", "CIRUELA",
                "AGUACATE", "COCO", "GUAYABA", "PAPAYA", "GRANADA", "HIGO", "DATIL", "CAQUI",
                "MORA", "FRAMBUESA", "ARANDANO", "GROSELLA", "NISPERO", "CHIRIMOYA", "MARACUYA",
                "TAMARINDO", "RAMBUTAN", "LICHI", "CARAMBOLA", "PITAHAYA",
                "MELOCOTON", "ALBARICOQUE", "MANDARINA", "POMELO", "ANANAS"
        ));
        diccionarioAhorcado.put("FRUTAS", frutas);

        ArrayList<String> paises = new ArrayList<>(Arrays.asList(
                "MEXICO", "CANADA", "ESTADOSUNIDOS", "BRASIL", "ARGENTINA", "COLOMBIA",
                "PERU", "CHILE", "ESPAÑA", "FRANCIA", "ALEMANIA", "ITALIA", "REINOUNIDO",
                "PORTUGAL", "RUSIA", "CHINA", "INDIA", "JAPON", "AUSTRALIA", "EGIPTO",
                "SUDAFRICA", "NIGERIA", "KENIA", "MARRUECOS", "GRECIA", "TURQUIA", "SUECIA",
                "NORUEGA", "DINAMARCA", "FINLANDIA", "HOLANDA", "BELGICA", "SUIZA", "AUSTRIA",
                "POLONIA", "UCRANIA", "IRLANDA", "FILIPINAS", "INDONESIA", "TAILANDIA",
                "VIETNAM", "COREADELNORT", "COREADELSU", "NUEVAZELANDA", "CUBA", "VENEZUELA",
                "ECUADOR", "BOLIVIA", "PARAGUAY", "URUGUAY", "HONDURAS", "GUATEMALA", "ELSALVADOR",
                "NICARAGUA", "COSTARICA", "PANAMA",
                "COREA", "JAMAICA"
        ));
        diccionarioAhorcado.put("PAISES", paises);

        ArrayList<String> profesiones = new ArrayList<>(Arrays.asList(
                "MEDICO", "INGENIERO", "PROFESOR", "ARQUITECTO", "ABOGADO", "CONTADOR",
                "ENFERMERO", "POLICIA", "BOMBERO", "ARTISTA", "ESCRITOR", "PERIODISTA",
                "PROGRAMADOR", "DISEÑADOR", "COCINERO", "CAMARERO", "ELECTRICISTA",
                "PLOMERO", "CARPINTERO", "ALBAÑIL", "FOTOGRAFO", "MUSICO", "ACTOR",
                "DEPORTISTA", "CIENTIFICO", "INVESTIGADOR", "PILOTO", "AZAFATA",
                "PANADERO", "PELUQUERO", "MECANICO", "VETERINARIO", "FARMACEUTICO",
                "DENTISTA", "PSICOLOGO", "TERAPEUTA", "BIBLIOTECARIO", "GEOLOGO",
                "ASTRONOMO", "METEOROLOGO", "HISTORIADOR", "ARQUEOLOGO", "ANTROPOLOGO",
                "SOCIOLOGO", "ECONOMISTA", "ESTADISTICO", "FILOSOFO", "TRADUCTOR",
                "DIRECTOR", "BIOLOGO", "QUIMICO", "FISICO", "MATEMATICO",
                "TOPOGRAFO", "ARTESANO", "INTERPRETE", "CHEF", "CARNICERO", "ESTILISTA"
        ));
        diccionarioAhorcado.put("PROFESIONES", profesiones);

        ArrayList<String> objetos = new ArrayList<>(Arrays.asList(
                "TELEFONO", "COMPUTADORA", "SILLA", "MESA", "LIBRO", "LAPIZ", "RELOJ",
                "PUERTA", "VENTANA", "COCHE", "BICICLETA", "TELEVISION", "RADIO",
                "CAMARA", "ZAPATO", "GORRA", "GUANTES", "BUFANDA", "MALETA", "PARAGUAS",
                "MOCHILA", "GATO", "PERRO", "MESA", "SILLA", "REFRIGERADOR", "HORNO",
                "MICROONDAS", "LAVADORA", "SECADORA", "ASPIRADORA", "TELEFONO", "AURICULARES",
                "TECLADO", "RATON", "IMPRESORA", "PANTALLA", "ALTAVOCES", "PROYECTOR",
                "DISCODURO", "MEMORIAUSB", "ROUTER", "MODEM", "DRON", "TABLETA",
                "SMARTWATCH", "BOTELLA", "TAZA", "PLATO", "CUCHILLO", "TENEDOR", "CUCHARA",
                "VASO", "TOALLA", "CEPILLO", "JABON", "CHAMPÚ", "PASTADENTAL", "ESPEJO",
                "ORDENADOR", "CELULAR", "REVISTA", "PERIODICO", "CUADERNO", "AGENDA",
                "BOTAS", "GORRO", "SOMBRERO", "CINTURON", "GAFAS", "ANILLO", "COLLAR",
                "PULSERA", "PENDIENTES", "PEINE", "ALMOHADA", "MANTA", "COJIN", "ARMARIO",
                "CAJONERA", "LAMPARA", "CANDELABRO", "ESCRITORIO"
        ));
        diccionarioAhorcado.put("OBJETOS", objetos);
    }

    private void jugarAhorcadoUnJugador() {
        System.out.println("\n--- Ahorcado (Un Jugador) ---");
        System.out.println("Selecciona una categoría:");
        ArrayList<String> categorias = new ArrayList<>(diccionarioAhorcado.keySet());
        for (int i = 0; i < categorias.size(); i++) {
            System.out.println((i + 1) + ". " + categorias.get(i));
        }
        System.out.println("6. Volver al menú de Ahorcado");

        int opcionCategoria;
        String categoriaElegida = "";
        do {
            opcionCategoria = getValidIntInput("Entrada inválida. Por favor, introduce un número.", "Ingresa una opción: ");
            if (opcionCategoria == 6) {
                return; // Regresar al menú principal de Ahorcado
            }
            if (opcionCategoria >= 1 && opcionCategoria <= categorias.size()) {
                categoriaElegida = categorias.get(opcionCategoria - 1);
            } else {
                System.out.println("Categoría no válida.");
            }
        } while (categoriaElegida.isEmpty());

        ArrayList<String> palabrasDisponibles = new ArrayList<>(diccionarioAhorcado.get(categoriaElegida));
        palabrasDisponibles.removeAll(palabrasUsadasEnSesionAhorcado);

        if (palabrasDisponibles.isEmpty()) {
            System.out.println("¡Has agotado todas las palabras en la categoría '" + categoriaElegida + "'!");
            System.out.println("Reiniciando palabras usadas para esta categoría...");
            palabrasUsadasEnSesionAhorcado.clear();
            palabrasDisponibles.addAll(diccionarioAhorcado.get(categoriaElegida));
        }

        palabraSecretaAhorcado = palabrasDisponibles.get(random.nextInt(palabrasDisponibles.size()));
        palabrasUsadasEnSesionAhorcado.add(palabraSecretaAhorcado);

        prepararJuegoAhorcado(palabraSecretaAhorcado, 1);
        ejecutarBucleJuegoAhorcado(1);
    }

    private void jugarAhorcadoDosJugadores() {
        System.out.println("\n--- Ahorcado (Dos Jugadores) ---");
        System.out.print("Jugador 1: Introduce la palabra secreta (solo letras, sin espacios): ");
        String palabraInput = scanner.nextLine().trim().toUpperCase();

        while (!palabraInput.matches("[A-ZÑ]+")) {
            System.out.println("Palabra inválida. Por favor, introduce solo letras (A-Z, Ñ).");
            System.out.print("Jugador 1: Introduce la palabra secreta: ");
            palabraInput = scanner.nextLine().trim().toUpperCase();
        }
        palabraSecretaAhorcado = palabraInput;

        for (int i = 0; i < 50; ++i) System.out.println();
        System.out.println("¡Consola limpiada! Jugador 2, es tu turno.");

        prepararJuegoAhorcado(palabraSecretaAhorcado, 2);
        ejecutarBucleJuegoAhorcado(2);
    }

    private void prepararJuegoAhorcado(String palabra, int modoJuego) {
        palabraAdivinadaAhorcado = new StringBuilder(palabra.length());
        for (int i = 0; i < palabra.length(); i++) {
            palabraAdivinadaAhorcado.append('_');
        }
        intentosRestantesAhorcado = 6;
        letrasIntentadasAhorcado = new HashSet<>();
    }

    private void ejecutarBucleJuegoAhorcado(int modoJuego) {
        while (intentosRestantesAhorcado > 0 && palabraAdivinadaAhorcado.indexOf("_") != -1) {
            imprimirEstadoAhorcado();
            System.out.println("Palabra: " + palabraAdivinadaAhorcado);
            System.out.println("Letras intentadas: " + letrasIntentadasAhorcado);
            System.out.println("Intentos restantes: " + intentosRestantesAhorcado);

            System.out.print("Introduce una letra o 'salir': ");
            String input = scanner.nextLine().trim().toUpperCase();

            if (input.equalsIgnoreCase("salir")) {
                System.out.println("Saliendo de la partida actual.");
                return;
            }

            if (input.length() != 1 || !Character.isLetter(input.charAt(0))) {
                System.out.println("Entrada inválida. Por favor, introduce una sola letra.");
                continue;
            }

            char letra = input.charAt(0);

            if (letrasIntentadasAhorcado.contains(letra)) {
                System.out.println("Ya has intentado la letra '" + letra + "'. Intenta otra.");
                continue;
            }

            letrasIntentadasAhorcado.add(letra);

            if (palabraSecretaAhorcado.contains(String.valueOf(letra))) {
                System.out.println("¡Correcto! La letra está en la palabra.");
                for (int i = 0; i < palabraSecretaAhorcado.length(); i++) {
                    if (palabraSecretaAhorcado.charAt(i) == letra) {
                        palabraAdivinadaAhorcado.setCharAt(i, letra);
                    }
                }
            } else {
                System.out.println("Incorrecto. La letra '" + letra + "' no está en la palabra.");
                intentosRestantesAhorcado--;
            }
        }

        if (palabraAdivinadaAhorcado.indexOf("_") == -1) {
            System.out.println(Main.ANSI_GREEN + "\n¡FELICIDADES! ¡Has adivinado la palabra!" + Main.ANSI_RESET);
            System.out.println("La palabra era: " + palabraSecretaAhorcado);
            if (modoJuego == 1) { // Solo dar monedas en modo un jugador
                monedas.agregarMonedas(15);
                System.out.println("Has ganado " + Main.ANSI_BRIGHT_YELLOW + "15 monedas" + Main.ANSI_RESET + " por tu victoria. Tu saldo actual es: " + Main.ANSI_BRIGHT_YELLOW + monedas.getSaldo() + " monedas." + Main.ANSI_RESET);
            }
        } else {
            imprimirEstadoAhorcado();
            System.out.println(Main.ANSI_RED + "\n¡OH NO! Te has quedado sin intentos. ¡El ahorcado está completo!" + Main.ANSI_RESET);
            System.out.println("La palabra secreta era: " + palabraSecretaAhorcado);
        }

        while (true) {
            System.out.print("\n¿Quieres jugar de nuevo? (sí/no): ");
            String respuesta = scanner.nextLine().trim().toLowerCase();
            if (respuesta.equals("no") || respuesta.equals("n")) {
                break;
            } else if (respuesta.equals("si") || respuesta.equals("sí") || respuesta.equals("s")) {
                if (modoJuego == 1) {
                    System.out.println("\nPreparando nueva partida con palabra aleatoria...");
                    jugarAhorcadoUnJugador();
                } else {
                    System.out.println("\nPreparando nueva partida para dos jugadores...");
                    jugarAhorcadoDosJugadores();
                }
                break;
            } else {
                System.out.println("Respuesta no válida. Por favor, introduce 'sí' o 'no'.");
            }
        }
    }

    private void imprimirEstadoAhorcado() {
        System.out.println(" +---+");
        System.out.println(" |   |");
        switch (intentosRestantesAhorcado) {
            case 6:
                System.out.println("     |");
                System.out.println("     |");
                System.out.println("     |");
                System.out.println("     |");
                break;
            case 5:
                System.out.println(" O   |");
                System.out.println("     |");
                System.out.println("     |");
                System.out.println("     |");
                break;
            case 4:
                System.out.println(" O   |");
                System.out.println(" |   |");
                System.out.println("     |");
                System.out.println("     |");
                break;
            case 3:
                System.out.println(" O   |");
                System.out.println("/|   |");
                System.out.println("     |");
                System.out.println("     |");
                break;
            case 2:
                System.out.println(" O   |");
                System.out.println("/|\\  |");
                System.out.println("     |");
                System.out.println("     |");
                break;
            case 1:
                System.out.println(" O   |");
                System.out.println("/|\\  |");
                System.out.println("/    |");
                System.out.println("     |");
                break;
            case 0:
                System.out.println(" O   |");
                System.out.println("/|\\  |");
                System.out.println("/ \\  |");
                System.out.println("     |");
                break;
        }
        System.out.println("=========");
    }

    private int getValidIntInput(String invalidMsg, String promptMsg) {
        while (true) {
            System.out.print(promptMsg);
            String inputLine = scanner.nextLine();
            try {
                return Integer.parseInt(inputLine);
            } catch (NumberFormatException e) {
                System.out.println(invalidMsg);
            }
        }
    }
}
