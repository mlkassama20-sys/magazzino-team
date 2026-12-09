public class Prodotto {
    protected String nome;
    protected double prezzo;
    protected int quantita;

    public Prodotto(String nome, double prezzo, int quantita) {
        this.nome = nome;
        this.quantita = quantita;
        setPrezzo(prezzo);
    }

    public void setPrezzo(double prezzo) {
        if (prezzo >= 0) {
            this.prezzo = prezzo;
        } else {
            System.out.println("Prezzo non valido!");
        }
    }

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

    public String getNome() { return nome; }
    public double getPrezzo() { return prezzo; }
    public int getQuantita() { return quantita; }

    public double valore() { return prezzo * quantita; }

    public String descrivi() {
        return nome + " - " + prezzo + " euro (x" + quantita + ")";
    }

    @Override
    public String toString() {
        return descrivi();
    }
}
