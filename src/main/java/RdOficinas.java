import java.util.Scanner;


public class RdOficinas {
    String usuario = "admin";
    String contrasena = "oficinas123";
    int intentos = 0;
    boolean bloqueado = false;
    boolean yaModifico = false;


    String[] ipsAdmin = new String[10];
    String[] ipsContabilidad = new String[15];
    String[] ipsInvitados = new String[8];


    String[] usoAdmin = new String[10];
    String[] usoContabilidad = new String[15];
    String[] usoInvitados = new String[8];


    boolean login(String user, String pass) {
        if (bloqueado) {
            System.out.println("Sistema bloqueado.");
            return false;
        }


        if (usuario.equalsIgnoreCase(user) && contrasena.equals(pass)) {
            intentos = 0;
            System.out.println("Bienvenido, " + usuario);
            return true;
        } else {
            intentos = intentos + 1;
            System.out.println("Datos incorrectos. Intento " + intentos + " de 3.");


            if (intentos >= 3) {
                bloqueado = true;
                System.out.println("Se acabaron los intentos. Sistema bloqueado.");
            }
            return false;
        }
    }


    boolean cambiarDatos(String nuevoUser, String nuevaPass) {
        if (bloqueado) {
            System.out.println("No puedes cambiar datos porque está bloqueado.");
            return false;
        }


        if (yaModifico) {
            System.out.println("Solo se permite cambiar usuario y contraseña una vez.");
            return false;
        }


        usuario = nuevoUser;
        contrasena = nuevaPass;
        yaModifico = true;
        System.out.println("Usuario y contraseña cambiados.");
        mostrarComprobante("CAMBIO DE CREDENCIALES", "Nuevo usuario: " + nuevoUser);
        return true;
    }


    void inicializarVlans() {
        for (int i = 0; i < 10; i++) {
            ipsAdmin[i] = "192.168.10." + (i + 1);
            usoAdmin[i] = null;
        }
        for (int i = 0; i < 15; i++) {
            ipsContabilidad[i] = "192.168.20." + (i + 1);
            usoContabilidad[i] = null;
        }
        for (int i = 0; i < 8; i++) {
            ipsInvitados[i] = "192.168.30." + (i + 1);
            usoInvitados[i] = null;
        }
    }


    void verVlan(int opcionVlan) {
        switch (opcionVlan) {
            case 1:
                mostrarListaVlan("Admin", ipsAdmin, usoAdmin);
                break;
            case 2:
                mostrarListaVlan("Contabilidad", ipsContabilidad, usoContabilidad);
                break;
            case 3:
                mostrarListaVlan("Invitados / Visitas", ipsInvitados, usoInvitados);
                break;
            default:
                System.out.println("VLAN no válida.");
                break;
        }
    }


    void mostrarListaVlan(String nombreVlan, String[] ips, String[] dispositivos) {
        System.out.println("\n--- VLAN " + nombreVlan + " ---");
        for (int i = 0; i < ips.length; i++) {
            if (dispositivos[i] == null) {
                System.out.println((i + 1) + ". " + ips[i] + " - [LIBRE]");
            } else {
                System.out.println((i + 1) + ". " + ips[i] + " - Ocupada por: " + dispositivos[i]);
            }
        }
    }


    /*
    Integrante 3: Dispositivos, Asignación Sin Duplicados y Cambio de Responsable (Luis)
    Responsabilidad: Hacer cumplir el límite máximo de 10 dispositivos, asignar IPs libres bloqueando las ya usadas para evitar repetidas, y permitir cambiar el responsable de un dispositivo.
    Entregables: Lógica de registro de dispositivos, asignación/liberación de IP y actualización de responsable.
    */
    //Registra un maximo de 10 despositivos
    void registrarDispositivo(int vlan, String responsable) {


        //Con dision limitante de 10 dsipositivos
        if (contarDispositivos() >= 10) {
            System.out.println("Se alcanzó el límite de 10 dispositivos.");
            return;
        }


        String[] ips;
        String[] usos;
        String nombreVlan;


        switch (vlan) {
            case 1:
                ips = ipsAdmin;
                usos = usoAdmin;
                nombreVlan = "Admin";
                break;


            case 2:
                ips = ipsContabilidad;
                usos = usoContabilidad;
                nombreVlan = "Contabilidad";
                break;


            case 3:
                ips = ipsInvitados;
                usos = usoInvitados;
                nombreVlan = "Invitados";
                break;


            default:
                System.out.println("VLAN no válida.");
                return;
        }


        for (int i = 0; i < ips.length; i++) {


            if (usos[i] == null) {
                usos[i] = responsable;


                System.out.println("Dispositivo registrado correctamente.");
                System.out.println("Responsable: " + responsable);
                System.out.println("IP asignada: " + ips[i]);
                mostrarComprobante("REGISTRO DE DISPOSITIVO", "VLAN: " + nombreVlan + "\nResponsable: " + responsable + "\nIP asignada: " + ips[i]);
                return;
            }
        }
        System.out.println("No hay direcciones IP disponibles en esta VLAN.");
    }


    //Mantiene el registro de los dispositivos ya registrados
    int contarDispositivos() {


        int total = 0;


        for (int i = 0; i < usoAdmin.length; i++) {
            if (usoAdmin[i] != null) {
                total++;
            }
        }


        for (int i = 0; i < usoContabilidad.length; i++) {
            if (usoContabilidad[i] != null) {
                total++;
            }
        }


        for (int i = 0; i < usoInvitados.length; i++) {
            if (usoInvitados[i] != null) {
                total++;
            }
        }


        return total;
    }


    //Eliminas las ip cuando ya no ocupan los dispositivos
    void liberarIP(int vlan, String ip) {


        String[] ips;
        String[] usos;


        switch (vlan) {
            case 1:
                ips = ipsAdmin;
                usos = usoAdmin;
                break;


            case 2:
                ips = ipsContabilidad;
                usos = usoContabilidad;
                break;


            case 3:
                ips = ipsInvitados;
                usos = usoInvitados;
                break;


            default:
                System.out.println("VLAN no válida.");
                return;
        }


        for (int i = 0; i < ips.length; i++) {


            if (ips[i].equals(ip)) {


                if (usos[i] == null) {
                    System.out.println("Esta IP ya está libre.");
                    return;
                }


                String respAnterior = usos[i];
                usos[i] = null;


                System.out.println("IP liberada correctamente: " + ip);
                mostrarComprobante("LIBERACION DE IP", "IP liberada: " + ip + "\nResponsable anterior: " + respAnterior);
                return;
            }
        }
        System.out.println("La IP no pertenece a esta VLAN.");
    }


    //Cambia de responsable sin modificar la ip
    void cambiarResponsable(int vlan, String ip, String nuevoResponsable) {


        String[] ips;
        String[] usos;


        switch (vlan) {
            case 1:
                ips = ipsAdmin;
                usos = usoAdmin;
                break;


            case 2:
                ips = ipsContabilidad;
                usos = usoContabilidad;
                break;


            case 3:
                ips = ipsInvitados;
                usos = usoInvitados;
                break;


            default:
                System.out.println("VLAN no válida.");
                return;
        }


        for (int i = 0; i < ips.length; i++) {


            if (ips[i].equals(ip)) {


                if (usos[i] == null) {
                    System.out.println("No hay ningún dispositivo registrado en esta IP.");
                    return;
                }


                String anterior = usos[i];
                usos[i] = nuevoResponsable;
                System.out.println("Responsable actualizado correctamente.");
                System.out.println("Nuevo responsable: " + nuevoResponsable);
                mostrarComprobante("CAMBIO DE RESPONSABLE", "IP: " + ip + "\nResponsable anterior: " + anterior + "\nNuevo responsable: " + nuevoResponsable);
                return;
            }
        }
        System.out.println("Dirección IP no encontrada.");
    }


    //Estadistica
    void mostrarEstadisticas() {
        int ocupadasAdmin = 0;
        for (int i = 0; i < usoAdmin.length; i++) {
            if (usoAdmin[i] != null) {
                ocupadasAdmin++;
            }
        }


        int ocupadasContabilidad = 0;
        for (int i = 0; i < usoContabilidad.length; i++) {
            if (usoContabilidad[i] != null) {
                ocupadasContabilidad++;
            }
        }


        int ocupadasInvitados = 0;
        for (int i = 0; i < usoInvitados.length; i++) {
            if (usoInvitados[i] != null) {
                ocupadasInvitados++;
            }
        }


        int totalIPs = ipsAdmin.length + ipsContabilidad.length + ipsInvitados.length;
        int totalOcupadas = ocupadasAdmin + ocupadasContabilidad + ocupadasInvitados;
        int totalLibres = totalIPs - totalOcupadas;


        System.out.println("\n     ESTADÍSTICAS DE RED Y DIRECCIONES   ");
        System.out.println("-----------------------------------------");
        System.out.println("VLAN Admin        : " + ocupadasAdmin + " ocupadas | " + (ipsAdmin.length - ocupadasAdmin) + " libres");
        System.out.println("VLAN Contabilidad : " + ocupadasContabilidad + " ocupadas | " + (ipsContabilidad.length - ocupadasContabilidad) + " libres");
        System.out.println("VLAN Invitados    : " + ocupadasInvitados + " ocupadas | " + (ipsInvitados.length - ocupadasInvitados) + " libres");
        System.out.println("-----------------------------------------");
        System.out.println("Total IPs ocupadas: " + totalOcupadas + " de " + totalIPs + " (Límite disp: 10)");
        System.out.println("Total IPs libres  : " + totalLibres);
        System.out.println("-----------------------------------------");
        System.out.println("Direcciones designadas actualmente:");


        boolean hayDesignadas = false;
        for (int i = 0; i < ipsAdmin.length; i++) {
            if (usoAdmin[i] != null) {
                System.out.println(" - [Admin] " + ipsAdmin[i] + " -> " + usoAdmin[i]);
                hayDesignadas = true;
            }
        }
        for (int i = 0; i < ipsContabilidad.length; i++) {
            if (usoContabilidad[i] != null) {
                System.out.println(" - [Contabilidad] " + ipsContabilidad[i] + " -> " + usoContabilidad[i]);
                hayDesignadas = true;
            }
        }
        for (int i = 0; i < ipsInvitados.length; i++) {
            if (usoInvitados[i] != null) {
                System.out.println(" - [Invitados] " + ipsInvitados[i] + " -> " + usoInvitados[i]);
                hayDesignadas = true;
            }
        }


        if (!hayDesignadas) {
            System.out.println(" (Ninguna dirección IP designada)");
        }
    }


    //Limpieza de direcciones y reinicio de arreglos al cerrar
    void limpiarEstadisticas() {
        for (int i = 0; i < usoAdmin.length; i++) {
            usoAdmin[i] = null;
        }
        for (int i = 0; i < usoContabilidad.length; i++) {
            usoContabilidad[i] = null;
        }
        for (int i = 0; i < usoInvitados.length; i++) {
            usoInvitados[i] = null;
        }
        System.out.println("Todas las IPs han sido liberadas y las estadísticas se han reiniciado.");
    }


    //confirmación de salida (Sí/No)
    boolean confirmarSalida(String respuesta) {
        if (respuesta.equalsIgnoreCase("Si") || respuesta.equalsIgnoreCase("Sí")) {
            System.out.println("\nGenerando reporte final antes de cerrar sesión...");
            mostrarEstadisticas();
            limpiarEstadisticas();
            System.out.println("Sesión cerrada. Hasta luego, " + usuario + ".");
            return true;
        } else if (respuesta.equalsIgnoreCase("No")) {
            System.out.println("Salida cancelada. Regresando al menú principal...");
            return false;
        } else {
            System.out.println("Respuesta no válida (ingrese 'Sí' o 'No'). Regresando al menú principal...");
            return false;
        }
    }


    // Muestra el comprobante de la operacion
    void mostrarComprobante(String titulo, String detalle) {
        // Encabezado del comprobante
        System.out.println("\n===== COMPROBANTE =====");
        // Que operacion se hizo
        System.out.println("Operación: " + titulo);
        // Detalle de la operacion
        System.out.println(detalle);
        System.out.println("Usuario: " + usuario);
        // Cierre del comprobante
        System.out.println("=======================");
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RdOficinas red = new RdOficinas();
        red.inicializarVlans();


        System.out.println("=== SISTEMA RED DE OFICINAS ===");
        boolean logueado = false;
        for (int i = 0; i < 3; i++) {
            System.out.print("Usuario: ");
            String u = sc.nextLine();
            System.out.print("Contraseña: ");
            String p = sc.nextLine();
            if (red.login(u, p)) { logueado = true; break; }
            if (red.bloqueado) { sc.close(); return; }
        }
        if (!logueado) { sc.close(); return; }


        boolean salir = false;
        while (!salir) {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1. Ver VLAN");
            System.out.println("2. Registrar dispositivo");
            System.out.println("3. Liberar IP");
            System.out.println("4. Cambiar responsable");
            System.out.println("5. Cambiar usuario y contraseña");
            System.out.println("6. Ver estadísticas");
            System.out.println("7. Salir");
            System.out.print("Opción: ");
            String opStr = sc.nextLine();
            int op;
            try { op = Integer.parseInt(opStr); } catch (Exception e) { System.out.println("Opción no válida."); continue; }


            switch (op) {
                case 1:
                    System.out.print("VLAN (1=Admin, 2=Contabilidad, 3=Invitados): ");
                    try { int v = Integer.parseInt(sc.nextLine()); red.verVlan(v); } catch (Exception e) { System.out.println("VLAN no válida."); }
                    break;
                case 2:
                    try {
                        System.out.print("VLAN (1,2,3): ");
                        int vlanR = Integer.parseInt(sc.nextLine());
                        System.out.print("Responsable: ");
                        String resp = sc.nextLine();
                        red.registrarDispositivo(vlanR, resp);
                    } catch (Exception e) { System.out.println("Dato no válido."); }
                    break;
                case 3:
                    try {
                        System.out.print("VLAN (1,2,3): ");
                        int vlanL = Integer.parseInt(sc.nextLine());
                        System.out.print("IP a liberar (ej. 192.168.10.1): ");
                        String ipL = sc.nextLine();
                        red.liberarIP(vlanL, ipL);
                    } catch (Exception e) { System.out.println("Dato no válido."); }
                    break;
                case 4:
                    try {
                        System.out.print("VLAN (1,2,3): ");
                        int vlanC = Integer.parseInt(sc.nextLine());
                        System.out.print("IP: ");
                        String ipC = sc.nextLine();
                        System.out.print("Nuevo responsable: ");
                        String nuevo = sc.nextLine();
                        red.cambiarResponsable(vlanC, ipC, nuevo);
                    } catch (Exception e) { System.out.println("Dato no válido."); }
                    break;
                case 5:
                    System.out.print("Nuevo usuario: ");
                    String nu = sc.nextLine();
                    System.out.print("Nueva contraseña: ");
                    String np = sc.nextLine();
                    red.cambiarDatos(nu, np);
                    break;
                case 6:
                    red.mostrarEstadisticas();
                    break;
                case 7:
                    System.out.print("¿Seguro que quieres salir? (Sí/No): ");
                    String r = sc.nextLine();
                    salir = red.confirmarSalida(r);
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }
        }
        sc.close();
    }


}

