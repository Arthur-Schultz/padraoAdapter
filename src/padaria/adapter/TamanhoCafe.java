package padaria.adapter;

public class TamanhoCafe implements ITamanhoCafe {

    private String tamanho;

    @Override
    public String getTamanho() {
        return this.tamanho;
    }

    @Override
    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }
}