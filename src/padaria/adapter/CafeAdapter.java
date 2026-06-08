package padaria.adapter;

public class CafeAdapter extends CafeML {

    private ITamanhoCafe tamanhoCafe;

    public CafeAdapter(ITamanhoCafe tamanhoCafe) {
        this.tamanhoCafe = tamanhoCafe;
    }

    public String recuperarTamanho() {

        if (this.getMl() >= 300)
            tamanhoCafe.setTamanho("Grande");
        else if (this.getMl() >= 200)
            tamanhoCafe.setTamanho("Médio");
        else
            tamanhoCafe.setTamanho("Pequeno");

        return tamanhoCafe.getTamanho();
    }

    public void salvarTamanho() {

        if (tamanhoCafe.getTamanho().equals("Grande"))
            this.setMl(300);
        else if (tamanhoCafe.getTamanho().equals("Médio"))
            this.setMl(200);
        else
            this.setMl(100);
    }
}