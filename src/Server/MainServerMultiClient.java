package Server;

public class MainServerMultiClient {
    public static void main(String[] args) {
        System.out.println("AVVIO SERVER MULTICLIENT");

        Server server = new Server(3000);

        if (!server.avvia()) {
            System.err.println("Impossibile avviare il server. Terminazione.");
            return;
        }

        while (true) {
            System.out.println("[Server] pronto per un nuovo client ");

            if (server.attendi() == null) {
                System.err.println("[Server] errore nell'accettare il client. Riprovo ");
                continue;
            }

            String richiesta = server.leggi();

            if (richiesta == null) {
                server.chiudi();
                continue;
            }

            if (richiesta.equalsIgnoreCase("exit")) {
                System.out.println("[Server] ricevuto comando di spegnimento.");
                server.scrivi("Server in spegnimento. Arrivederci.");
                server.chiudi();
                break;
            }

            server.scrivi("Ho ricevuto: \"" + richiesta + "\"");

            server.chiudi();
        }

        server.termina();
        System.out.println("FINE SERVER MULTICLIENT");
    }
}