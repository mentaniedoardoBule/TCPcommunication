package AG;

public class MainClientMultiClient {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("AVVIO MULTICLIENT");

        String[] nomi = {"Alice", "Bob", "Carlo"};
        String[] colori = {"rosso", "blu", "verde"};

        for (int i = 0; i < nomi.length; i++) {
            System.out.println("\n Client: " + nomi[i] + " ");

            Client client = new Client(nomi[i], colori[i]);

            int esito = client.connetti("localhost", 3000);
            if (esito != 0) {
                System.err.println("[" + nomi[i] + "] connessione fallita. Salto al prossimo client.");
                continue;
            }

            client.scrivi("Ciao, sono " + nomi[i] + " [colore: " + colori[i] + "]");
            client.leggi();
            client.chiudi();
            Thread.sleep(500);
        }

        System.out.println("\n Client finale: invio comando exit ");
        Client clientExit = new Client("Admin");
        if (clientExit.connetti("localhost", 3000) == 0) {
            clientExit.scrivi("exit");
            clientExit.leggi();
            clientExit.chiudi();
        }

        System.out.println("\n=== FINE MULTICLIENT ===");
    }
}