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
