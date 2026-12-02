package gestion;

import modelo.*;

public class SistemaConstructora {
    private Empleado[] empleados = new Empleado[50];
    private int numEmpleados = 0;

    private Proyecto[] proyectos = new Proyecto[20];
    private int numProyectos = 0;

    private Cliente[] clientes = new Cliente[100];
    private int numClientes = 0;

    private Adicional[] adicionales = new Adicional[50];
    private int numAdicionales = 0;

    private PaquetePromocional[] paquetes = new PaquetePromocional[20];
    private int numPaquetes = 0;

    private Venta[] ventas = new Venta[200];
    private int numVentas = 0;

    private Empleado usuarioLogueado;

    public SistemaConstructora() {
        cargarDatosPrueba();
    }

    private void cargarDatosPrueba() {
        registrarEmpleado(new Administrador("70111222", "Carlos", "Mendoza", "admin", "123"));
        registrarEmpleado(new AsesorInmobiliario("70333444", "Valeria", "Rojas", "asesor", "123"));
        registrarEmpleado(new IngenieroResidente("70555666", "Jorge", "Paredes", "ing", "123", "CIP-184920", "PRJ-01"));

        Proyecto p1 = new Proyecto("PRJ-01", "Residencial Los Álamos", "Av. El Polo 450", "Surco", 2, 8, "2027-06-30");
        p1.agregarUnidad(new Flat("T1-101", 1, 1, 78.5, 0, 2, "Exterior", 6200));
        p1.agregarUnidad(new Flat("T1-502", 1, 5, 85.0, 0, 3, "Interior", 6200));
        p1.agregarUnidad(new Duplex("T1-701", 1, 7, 120.0, 25.0, 3, "Exterior", 6200));
        p1.agregarUnidad(new Penthouse("T1-801", 1, 8, 150.0, 45.0, 4, "Exterior", 6200));
        proyectos[numProyectos++] = p1;

        Adicional est = new Adicional("ADD-01", "Estacionamiento Sótano 1", 45000, 15, "PRJ-01");
        Adicional dep = new Adicional("ADD-02", "Depósito", 15000, 10, "PRJ-01");
        Adicional coc = new Adicional("ADD-03", "Cocina Equipada", 18000, 20, "PRJ-01");
        adicionales[numAdicionales++] = est;
        adicionales[numAdicionales++] = dep;
        adicionales[numAdicionales++] = coc;

        PaquetePromocional pack = new PaquetePromocional("PCK-01", "Pack Full Equipado", 68000);
        pack.agregarAdicional(est);
        pack.agregarAdicional(dep);
        pack.agregarAdicional(coc);
        paquetes[numPaquetes++] = pack;

        registrarCliente(new ClienteHipotecario("45889911", "Andrea", "Salazar", "Soltera", "", "999888777", "andrea@mail.com", 12000));
        registrarCliente(new ClienteMivivienda("46771122", "Luis", "Torres", "Casado", "María Gómez (DNI 46771199)", "988777666", "luis@mail.com", 7500));
    }

    public boolean login(String user, String pass) {
        for (int i = 0; i < numEmpleados; i++) {
            if (empleados[i].getUsuario().equals(user) && empleados[i].getPassword().equals(pass)) {
                usuarioLogueado = empleados[i];
                return true;
            }
        }
        return false;
    }

    public String registrarEmpleado(Empleado e) {
        for (int i = 0; i < numEmpleados; i++) {
            if (empleados[i].getDni().equals(e.getDni())) return "Error: Ya existe un empleado con DNI " + e.getDni();
            if (empleados[i].getUsuario().equalsIgnoreCase(e.getUsuario())) return "Error: El usuario ya está en uso.";
        }
        empleados[numEmpleados++] = e;
        return "OK";
    }

    public String registrarCliente(Cliente c) {
        for (int i = 0; i < numClientes; i++) {
            if (clientes[i].getDni().equals(c.getDni())) return "Error: Ya existe un cliente con DNI " + c.getDni();
        }
        clientes[numClientes++] = c;
        return "OK";
    }

    public String registrarVenta(Proyecto p, UnidadInmobiliaria u, Cliente c, String copropietarios,
                                 double cuotaInicial, int numCuotas, Adicional[] adicSel, int cantAdic,
                                 PaquetePromocional pack) {
        if (!u.getEstado().equals("Disponible")) {
            return "El departamento " + u.getCodigo() + " de la Torre " + u.getTorre() +
                   " no está disponible (Estado actual: " + u.getEstado() + ").";
        }
        for (int i = 0; i < cantAdic; i++) {
            if (adicSel[i].getStockDisponible() <= 0) {
                return "No hay stock disponible para el adicional: " + adicSel[i].getNombre();
            }
        }

        Venta v = new Venta(p, u, c, (AsesorInmobiliario) usuarioLogueado, copropietarios, cuotaInicial, numCuotas, pack);
        for (int i = 0; i < cantAdic; i++) v.agregarAdicional(adicSel[i]);
        v.calcularTotalesYCronograma();

        double minInicial = v.getPrecioTotalVenta() * c.getPorcentajeCuotaInicialMinima();
        if (cuotaInicial < minInicial) {
            u.setEstado("Disponible");
            return String.format("Cuota inicial insuficiente. Mínimo requerido para %s: S/ %.2f", c.getModalidad(), minInicial);
        }

        double cuotaMensual = v.getCronograma()[0].getMonto();
        if (cuotaMensual > c.getIngresoMensualFamiliar() * 0.30) {
            u.setEstado("Disponible");
            return String.format("Capacidad de pago excedida: Cuota (S/ %.2f) supera el 30%% del ingreso familiar (S/ %.2f).",
                    cuotaMensual, c.getIngresoMensualFamiliar() * 0.30);
        }

        for (int i = 0; i < cantAdic; i++) adicSel[i].descontarStock(1);
        ventas[numVentas++] = v;
        return "OK:" + v.getNumeroContrato();
    }

    public Empleado getUsuarioLogueado() { return usuarioLogueado; }
    public Empleado[] getEmpleados() { return empleados; }
    public int getNumEmpleados() { return numEmpleados; }
    public Proyecto[] getProyectos() { return proyectos; }
    public int getNumProyectos() { return numProyectos; }
    public Cliente[] getClientes() { return clientes; }
    public int getNumClientes() { return numClientes; }
    public Adicional[] getAdicionales() { return adicionales; }
    public int getNumAdicionales() { return numAdicionales; }
    public PaquetePromocional[] getPaquetes() { return paquetes; }
    public int getNumPaquetes() { return numPaquetes; }
    public Venta[] getVentas() { return ventas; }
    public int getNumVentas() { return numVentas; }
}
