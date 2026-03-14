package modelo;


public class Pago {
    private int id;
    private String metodo;
    private double monto;
    private String fecha;

    public Pago() {
    }

    public Pago(String metodo, double monto, String fecha) {
        this.metodo = metodo;
        this.monto = monto;
        this.fecha = fecha;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getMetodo() { return metodo; }
    public void setMetodo(String metodo) { this.metodo = metodo; }
    public double getMonto() { return monto; }
    public void setMonto(double monto) { this.monto = monto; }
    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    @Override
    public String toString() {
        return "Pago{" + "id=" + id + ", metodo='" + metodo + '\'' + ", monto=" + monto + ", fecha='" + fecha + '\'' + '}';
    }
}
