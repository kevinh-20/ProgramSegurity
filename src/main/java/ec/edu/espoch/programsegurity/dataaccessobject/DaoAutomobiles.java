package ec.edu.espoch.programsegurity.dataaccessobject;

public interface DaoAutomobiles {

    public void accelerate(int incremento);

    public void decelerate(int decremento);

    public void curb();

    public double CalculateTime(int distancia);

    public void imprimir();

}
