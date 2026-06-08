package padaria.adapter;

public class Cliente {

    ITamanhoCafe tamanhoCafe;
    CafeAdapter maquinaCafe;

    public Cliente() {
        tamanhoCafe = new TamanhoCafe();
        maquinaCafe = new CafeAdapter(tamanhoCafe);
    }

    public void setTamanhoCafe(String tamanho) {
        tamanhoCafe.setTamanho(tamanho);
        maquinaCafe.salvarTamanho();
    }

    public String getTamanhoCafe() {
        return maquinaCafe.recuperarTamanho();
    }

    public int getMl() {
        return maquinaCafe.getMl();
    }
}