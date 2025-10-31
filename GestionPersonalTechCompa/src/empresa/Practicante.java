package empresa;

public class Practicante  extends Empleado{
    private int horasDePractica;

    public Practicante(String nombre, int edad, double salarioBase) {
        super(nombre, edad, salarioBase);
        this.horasDePractica = horasDePractica;
    }
   public Practicante(String nombre){
        super(nombre);
        this.horasDePractica = 0;
   }
   public String describir() {return "Soy un practicante en formacion";}

    @Override
    public double calcularPago() {return horasDePractica *1500;}

    @Override
    public String toString() {
        return super.toString() + "\nSalario Base:" +calcularPago();
    }


}


