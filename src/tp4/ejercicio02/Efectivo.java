package tp4.ejercicio02;

class Efectivo extends MedioPago{

    private String tipoCambio;

    public Efectivo(String titular, String tipoCambio){
        super(titular);
        this.tipoCambio = tipoCambio;
    }

    public String getTipoCambio(){
        return tipoCambio;
    }

    public void setTipoCambio(String tipoCambio){
        this.tipoCambio = tipoCambio;

    }
    

    @Override
    public void procesarPago(double monto) {
        System.out.println("Pagando con tarjeta");
        super.procesarPago(monto);
    }

}