public class Elevador {
    private byte andarAtual;
    private byte totalAndares;
    private byte capacidade;
    private byte pessoasElevador;

    public Elevador(byte capacidade, byte totalAndares){
        this.capacidade=capacidade;
        this.totalAndares=totalAndares;
        this.andarAtual=0;
        this.pessoasElevador=0;
    }

    public void setAndarAtual(byte andarAtual){
        this.andarAtual= andarAtual;
    }

    public byte getAndarAtual(){
        return andarAtual;
    }

    public void setTotalAndares(byte totalAndares){
        this.totalAndares= totalAndares;
    }

    public byte getTotalAndares(){
        return totalAndares;
    }

    public void setCapacidade(byte capacidade){
        this.capacidade=capacidade;
    }

    public byte getCapacidade(){
        return capacidade;
    }

    public void setPessoasElevador(byte pessoasElevador){
        this.pessoasElevador = pessoasElevador;
    }

    public byte getPessoasElevador(){
        return pessoasElevador;
    }

    public void entra(){
        if (pessoasElevador<capacidade){
            pessoasElevador++;
        }
    }
    public void sai(){
        if (pessoasElevador>0){
            pessoasElevador--;
        }
    }

    public void subir(){
        if (andarAtual<totalAndares){
            andarAtual++;
        }
    }
    public void desce(){
        if (andarAtual>0){
            andarAtual--;
        }
    }

    public String toString(){
        return "O elevador está no " + andarAtual + " andar com " + pessoasElevador + " pessoas";
    }


}
