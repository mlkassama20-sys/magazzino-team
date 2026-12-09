import java.util.ArrayList;

public class Magazzino {
    public static void main(String[] args) {
        System.out.println("=== MAGAZZINO ===");

        ArrayList<Prodotto> prodotti = new ArrayList<>();
        prodotti.add(new Prodotto("Quaderno", 3.00, 40));
        prodotti.add(new ProdottoAlimentare("Latte", 1.80, 20, "15/12/2026"));
        prodotti.add(new ProdottoElettronico("Cuffie BT", 49.90, 5, 24));

        // 1. Stampa tutti i prodotti
        for (int i = 0; i < prodotti.size(); i++) {
            System.out.println(prodotti.get(i));
        }

        // 2. Valore totale del magazzino
        double totale = 0;
        for (Prodotto p : prodotti) {
            totale += p.valore();
        }
        System.out.println("Valore totale: " + totale + " euro");

        // 3. Media dei pezzi per prodotto
        int pezzi = 0;
        for (Prodotto p : prodotti) {
            pezzi += p.getQuantita();
        }
        double media = (double) pezzi / prodotti.size();
        System.out.println("Media pezzi per prodotto: " + media);

        // 4. Prodotto piu' caro
        Prodotto piuCaro = prodotti.get(0);
        for (Prodotto p : prodotti) {
            if (p.getPrezzo() > piuCaro.getPrezzo()) {
                piuCaro = p;
            }
        }
        System.out.println("Prodotto piu' caro: " + piuCaro.getNome());
    }
}
