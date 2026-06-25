void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Producto[] listaProducto = new Producto[3];
    ArrayList<Producto> listaProductos = new ArrayList<>();
    String buscar;
    int opc;
    Producto producto1 = new Producto("001", "a", 15);
    Producto producto2 = new Producto("002", "b", 25);
    Producto producto3 = new Producto("003", "c", 35);

    listaProductos.add(producto1);
    listaProductos.add(producto2);
    listaProductos.add(producto3);

    do {
        System.out.println("----------------GESTOR--------------");
        System.out.println("1. Crear Producto");
        System.out.println("2. Listar Productos");
        System.out.println("3. Buscar producto");
        System.out.println("4. Eliminar producto");
        System.out.println("0. Salir");
        opc = Integer.parseInt(sc.nextLine());

        switch (opc) {
            case 1:
                System.out.println("Ingrese codigo de producto:");
                String codigo = sc.nextLine();
                System.out.println("Ingrese nombre de producto:");
                String nombre = sc.nextLine();
                System.out.println("Ingrese precio de producto:");
                double precio = sc.nextDouble();

                sc.nextLine();

                Producto producto = new Producto(codigo, nombre, precio);
                listaProductos.add(producto);
                break;
            case 2:
                for (Producto p : listaProductos) {
                    System.out.println(p.getNombre());
                }
                break;
            case 3:
                try {
                    System.out.println("Ingrese codigo de producto:");
                    buscar = sc.nextLine();
                    for (Producto p : listaProductos) {
                        if (buscar.equalsIgnoreCase(p.getCodigo())) {
                            System.out.println("OBJETO ENCONTRADO!");
                            System.out.println("Codigo: " + p.getCodigo());
                            System.out.println(p.getNombre());
                        } else {
                            System.out.println("error" + buscar);
                        }
                    }
                } catch (Exception e) {
                    System.out.println("No hay objetos creados3");
                }
                break;
            case 4:
                try {
                    System.out.println("------------ELIMINACION POR OBJETO----------");
                    System.out.println("Ingrese codigo de producto:");
                    buscar = sc.nextLine();
                    for (Producto p : listaProductos) {
                        if (buscar.equalsIgnoreCase(p.getCodigo())) {
                            System.out.println("OBJETO ENCONTRADO!");
                            System.out.println("Seguro que desea eliminar el producto " + p.getNombre());
                            String aux = sc.nextLine();
                            if (aux.equalsIgnoreCase("si")) {
                                listaProductos.remove(p);
                            } else {
                                break;
                            }
                        } else {
                            System.out.println("error" + buscar);
                        }
                    }
                } catch (Exception e) {
                    System.out.println("No hay objetos creados3");
                }
                break;
            case 5 :
                try {
                    System.out.println("----------ELIMINACION X INDEX----------");
                    int contador = 0;
                    System.out.println("Ingrese codigo de producto:");
                    buscar = sc.nextLine();
                    for (Producto p : listaProductos) {
                        if (buscar.equalsIgnoreCase(p.getCodigo())) {
                            System.out.println("OBJETO ENCONTRADO!");
                            System.out.println("Seguro que desea eliminar el producto " + p.getNombre());
                            String aux = sc.nextLine();
                            if (aux.equalsIgnoreCase("si")) {
                                listaProductos.remove(contador);
                            } else {
                                break;
                            }
                        } else {
                            System.out.println("error" + buscar);
                        }
                        contador++;
                    }
                } catch (Exception e) {
                    System.out.println("No hay objetos creados3");
                }
                break;
            default:
                break;
        }
    } while (opc != 0);

        /*
        Automovil.setCapacidadEstanqueEstatico(45);

        Automovil subaru = new Automovil("Subaru","Impreza");
        subaru.setCilindrada(2.0);
        subaru.setColor(ColorAutomovil.BLANCO);
        subaru.setTipo(TipoAutomovil.HATCHBACK);

        Automovil mazda = new Automovil("Mazda","BT-50", Color.RED, 3.0);
        mazda.setTipo(TipoAutomovil.PICKUP);
        System.out.println("mazda.fabricante = "+mazda.getFabricante() );

        TipoAutomovil tipo = subaru.getTipo();
        tipo = mazda.getTipo();
        switch (tipo){
            case CONVERTIBLE -> System.out.println("EL automovil es eportivo y descapotable");
            case COUPE -> System.out.println("Es un automovil pequenio de dos puertas y tipicamente deportivo");
            case FURGON -> System.out.println("Es un automovil utilitario de transporte, de empresas");
            case HATCHBACK -> System.out.println("ES un automovil mediano compacto, aspecto deportivo");
            case PICKUP -> System.out.println("Es un automovil de doble cabina o camioneta");
            case SEDAN -> System.out.println("Es un automovil mediano");
            case STATION_WAGON -> System.out.println("Es un automovil mas grande, con maleta grande");
        }

        TipoAutomovil[] tipos = TipoAutomovil.values();
        for(TipoAutomovil t : tipos){
            System.out.println(t+" => "+t.name()+", "+
                    t.getNombre()+", "+
                    t.getDescripcion()+", "+
                    t.getNumeroPuerta());
            System.out.println();
        }
         */
}


