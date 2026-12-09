public class ProdottoAbbigliamento extends Prodotto{
    private int taglia;

    public ProdottoAbbigliamento(String nome, double prezzo, int quantita, int taglia) {
        super(nome, prezzo, quantita);
        this.taglia = taglia;
    }

    public int getTaglia() {
        return taglia;
    }

    @Override
    public String descrivi() {
        return "[Abbigliamento] " + super.descrivi() + " | Taglia: " + taglia;
    }

}


