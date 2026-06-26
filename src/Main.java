void main(String[] args) {
    //Creacion del escanner
    Scanner sc = new Scanner(System.in);
    //inicializacion del array estatico que contiene los objetos Producto
    Producto[] listaProducto = new Producto[3];
    //inicializacion del array dinamico que contiene los objetos Producto
    ArrayList<Producto> listaProductos = new ArrayList<>();
    //inicialiazcion de variables
    String buscar;
    int opc;
    boolean encontrado = false;
    //Inicializacion de productos para prueba
    Producto producto1 = new Producto("001", "a", 15);
    Producto producto2 = new Producto("002", "b", 25);
    Producto producto3 = new Producto("003", "c", 35);
    //Agregacion de los objetos inicializados al array dinamico
    listaProductos.add(producto1);
    listaProductos.add(producto2);
    listaProductos.add(producto3);
    //inicio del programa con do, para simular iteracion controlada por las opciones del menu
    do {
        //Muestra del menu de opciones principal
        System.out.println("----------------GESTOR--------------");
        System.out.println("1. Crear Producto");
        System.out.println("2. Listar Productos");
        System.out.println("3. Buscar producto");
        System.out.println("4. Eliminar producto");
        System.out.println("0. Salir");
        //lector de tipo String con conversion a tipo int para seleccionar opcion
        opc = Integer.parseInt(sc.nextLine());
        //toma de decicion con switch para ingresar a las diferentes opciones
        switch (opc) {
            //case 1 : Creacion y agregado de un nuevo producto al array dinamico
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
            //case 2: Listado de los productos dentro del array dinamico
            case 2:
                for (Producto p : listaProductos) {
                    StringBuffer sb = new StringBuffer( "---------------------------");
                    sb.append("\nCodigo : " + p.getCodigo() +"\nNombre del producto : " + p.getNombre());
                    sb.append("\n Precio : " + p.getPrecio());
                    System.out.println(sb);
                }
                break;
            //case 3 : Busqueda de producto dentro del array dinamico
            case 3:
                encontrado = false;
                //uso de metodo try-catch para evitar la busqueda en caso de que el array no sea inicializado
                try {
                    //lectura del codigo que se intenta buscar
                    System.out.println("Ingrese codigo de producto:");
                    buscar = sc.nextLine();
                    //busqueda con foreach dentro del array dinamico
                    for (Producto p : listaProductos) {
                        if (buscar.equalsIgnoreCase(p.getCodigo())) {
                            System.out.println("OBJETO ENCONTRADO!");
                            StringBuffer sb = new StringBuffer("Codigo: " + p.getCodigo());
                            sb.append("\nNombre: " + p.getNombre());
                            System.out.println(sb);
                            encontrado = true;
                        }
                    }
                    if(!encontrado){
                        System.out.println("Objeto de codigo : " + buscar + " no encontrado");
                    }
                } catch (Exception e) {
                    System.out.println("No hay objetos creados");
                }
                break;
            //case 4 : Busqueda y eliminacion de objeto
            case 4:
                try {
                    encontrado = false;
                    System.out.println("------------ELIMINACION POR OBJETO----------");
                    System.out.println("Ingrese codigo de producto:");
                    buscar = sc.nextLine();
                    for (Producto p : listaProductos) {
                        if (buscar.equalsIgnoreCase(p.getCodigo())) {
                            encontrado = true;
                            System.out.println("OBJETO ENCONTRADO!");
                            System.out.println("Seguro que desea eliminar el producto " + p.getNombre());
                            System.out.println("1) Si       2)No");
                            int aux = Integer.parseInt(sc.nextLine());
                            if (aux == 1) {
                                listaProductos.remove(p);
                                break;
                            } else {
                                break;
                            }
                        }
                    }
                    if(!encontrado){
                        System.out.println("Objeto de codigo : " + buscar + " no encontrado");
                    }
                } catch (Exception e) {
                    System.out.println("No hay objetos creados3");
                }
                break;
            /*case 5f : Eliminacion haciendo uso del foreach, y un contador que busque el indice de la posicion del objeto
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
                            //System.out.println("error" + buscar);
                        }
                        contador++;
                    }
                } catch (Exception e) {
                    System.out.println("No hay objetos creados3");
                }
                break;*/
            //opcion de default en caso el usuario ingrese otro valor diferente a los que el switch soporta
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


