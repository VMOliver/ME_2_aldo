package ME2_TDD;

public class Exemplar {

    private char status = '0';

    public Exemplar() {

    }

    public boolean alterarStatus(char status){
        if (this.status == '5'){
            if (status == '1' || status == '9'){
                this.status = status;
                return true;
            }
        }
        return false;
    }

    public char getStatus() {
        return status;
    }

    public void setStatus(char status) {
        this.status = status;
    }
}
