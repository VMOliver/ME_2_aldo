package ME2_TDD;

public class Exemplar {

    private char status = '0';
    private int qtdeEmprestimos = 0;

    public Exemplar() {

    }

   public int requalificarExemplar(int qtde){
        if(this.status == '2'){
            this.qtdeEmprestimos = qtde;
            return qtde;
        }
        return -1;
   }

    public boolean alterarStatus(char status){
        if (this.status == '5'){
            if (status == '1' || status == '2'){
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

    public int getQtdeEmprestimos() {
        return qtdeEmprestimos;
    }

    public void setQtdeEmprestimos(int qtdeEmprestimos) {
        this.qtdeEmprestimos = qtdeEmprestimos;
    }
}
