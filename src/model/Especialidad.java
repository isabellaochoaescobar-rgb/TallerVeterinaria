package model;

public class Especialidad {
    public int MEDICINA_INTERNA = 0;
    public int CIRUGIA = 1;
    public int DERMATOLOGIA = 2;

    public Especialidad(int MEDICINA_INTERNA, int CIRUGIA, int DERMATOLOGIA){

        this.CIRUGIA = CIRUGIA;
        this.DERMATOLOGIA = DERMATOLOGIA;
        this.MEDICINA_INTERNA = MEDICINA_INTERNA;
    }

    public int getMEDICINA_INTERNA() {
        return MEDICINA_INTERNA;
    }

    public void setMEDICINA_INTERNA(int MEDICINA_INTERNA) {
        this.MEDICINA_INTERNA = MEDICINA_INTERNA;
    }

    public int getCIRUGIA() {
        return CIRUGIA;
    }

    public void setCIRUGIA(int CIRUGIA) {
        this.CIRUGIA = CIRUGIA;
    }

    public int getDERMATOLOGIA() {
        return DERMATOLOGIA;
    }

    public void setDERMATOLOGIA(int DERMATOLOGIA) {
        this.DERMATOLOGIA = DERMATOLOGIA;
    }
}
