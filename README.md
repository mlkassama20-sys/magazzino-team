# Caccia ai bug – Magazzino

Questo programma ha **6 bug nascosti**. Il tuo compito è trovarli con il **debugger di IntelliJ** e correggerli.

## Come iniziare

1. In IntelliJ: **File → New → Project from Version Control** e incolla il link di questo repository.
2. Apri `src/main/java/Magazzino.java` e premi la freccia verde accanto a `main`.
3. Il programma si blocca subito: leggi l'errore rosso e inizia la caccia!

## Le regole

- Correggi **un bug alla volta**, poi riavvia il programma.
- Dopo ogni bug corretto: **commit** con un messaggio chiaro, per esempio `fix: lista non inizializzata`.
- Usa i **breakpoint** (clic a sinistra del numero di riga) e **Debug** (Shift + F9) per guardare le variabili.

## I bug

| # | Livello | Indizio |
|---|---------|---------|
| 1 | BASE | Il programma si blocca appena parte. |
| 2 | BASE | Si blocca dopo aver stampato i prodotti. |
| 3 | BASE | Il valore totale è troppo basso. |
| 4 | BASE | La media non ha decimali. |
| 5 | BASE | Il prodotto "più caro" non è il più caro. |
| 6 | SFIDA | Il latte non mostra la scadenza. Il bug non è in `Magazzino.java`! |

## Output corretto

Quando hai corretto tutto, la console deve mostrare:

```
=== MAGAZZINO ===
Quaderno - 3.0 euro (x40)
[Alimentare] Latte - 1.8 euro (x20) | Scadenza: 15/12/2026
[Elettronico] Cuffie BT - 49.9 euro (x5) | Garanzia: 24 mesi
Valore totale: 405.5 euro
Media pezzi per prodotto: 21.666666666666668
Prodotto piu' caro: Cuffie BT
```

Bloccato? Scrivi su Slack in **#domande** e incolla il codice tra tre apici inversi.
