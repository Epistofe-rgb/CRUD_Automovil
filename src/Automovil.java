import java.awt.*;

public class Automovil {
    private int id;
    private String fabricante;
    private String modelo;
    private double cilindrada;
    private Color color = Color.GRAY;

    private TipoAutomovil tipo;

    private static Color colorPatente = Color.ORANGE;
    public static int capacidadEstanqueEstatico = 30;
    private static int ultimoId;

    public static final Integer VELOCIDAD_MAX_CARRETERA = 120;
    public static final int VELOCIDAD_MAX_CIUDAD = 60;

    public static final String COLOR_ROJO= "Rojo";
    public static final String COLOR_AMARILLO = "Amarillo";
    public static final String COLOR_AZUL= "Azul";
    public static final String COLOR_BLANCO = "Blanco";
    public static final String COLOR_GRIS= "Gris";

    public Automovil(){this.id = ++ultimoId;}

    public Automovil(String modelo, String fabricante) {
        this();
        this.fabricante = fabricante;
        this.modelo = modelo;
    }

    public Automovil(Color color, double cilindrada){
        this();
        this.color = color;
        this.cilindrada = cilindrada;
    }


    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(double cilindrada) {
        this.cilindrada = cilindrada;
    }

    public static int getCapacidadEstanqueEstatico() {
        return capacidadEstanqueEstatico;
    }

    public static void setCapacidadEstanqueEstatico(int capacidadEstanqueEstatico) {
        Automovil.capacidadEstanqueEstatico = capacidadEstanqueEstatico;
    }

    public TipoAutomovil getTipo() {
        return tipo;
    }

    public void setTipo(TipoAutomovil tipo) {
        this.tipo = tipo;
    }
    /*
    public ColorAutomovil getColor() {
        return color;
    }

    public void setColor(ColorAutomovil color) {
        this.color = color;
    }
    */
}
