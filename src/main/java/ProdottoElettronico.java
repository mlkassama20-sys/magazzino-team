public class ProdottoElettronico extends Prodotto {
    private int mesiGaranzia;

    public ProdottoElettronico(String nome, double prezzo, int quantita, int mesiGaranzia) {
        super(nome, prezzo, quantita);
        this.mesiGaranzia = mesiGaranzia;
    }

    public int getMesiGaranzia() {
        return mesiGaranzia;
    }

    @Override
    public String descrivi() {
        return "[Elettronico] " + super.descrivi() + " | Garanzia: " + mesiGaranzia + " mesi";
    }
}
