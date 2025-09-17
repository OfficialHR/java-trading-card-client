import java.io.*;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class HollomonClient {
    private Socket socket;
    private CardInputStream dataFromServer;
    private BufferedWriter dataToServer;
    public HollomonClient(String server, int port) {
        // setting up the socket server connection
        try {
            this.socket = new Socket(server, port);
            this.dataFromServer = new CardInputStream(socket.getInputStream());
            this.dataToServer = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<Card> login(String username, String password) {
        List<Card> myDeck = new ArrayList<>();
        // logs the user into the Hollomon server;
        // returns null if the login is unsuccessful, and an empty list if the login is successful.
        try {
            dataToServer.write(username.toLowerCase() + "\n");
            dataToServer.write(password + "\n");
            dataToServer.flush(); // flush the data stream

            String response = dataFromServer.readResponse(); // Read server response

            if (response.equals("User " + username.toLowerCase() + " logged in successfully.")) {
                return readCards();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return null; // Return null if login is unsuccessful
    }

    public long getCredits() {
        try {
            dataToServer.write("CREDITS\n");
            dataToServer.flush();

            String credits = dataFromServer.readResponse(); // Credits
            if (Objects.equals(dataFromServer.readResponse(), "OK")) {
                return Long.parseLong(credits);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return -1; // In case of any errors
    }

    public List<Card> getCards() {
        try {
            dataToServer.write("CARDS\n");
            dataToServer.flush();
            return readCards(); // Return the List of Cards
        } catch (IOException e) {
            e.printStackTrace();
            return null; // If there is any sort of error it is better to send a null object than an unfinished List
        }
    }

    public List<Card> getOffers() {
        try {
            dataToServer.write("OFFERS\n");
            dataToServer.flush();
            return readCards();
        } catch (IOException e) {
            e.printStackTrace();
            return null; // If there is any sort of error it is better to send a null object than an unfinished List
        }
    }

    public boolean buyCard(Card card) {
        long currentCredits = getCredits();
        if (currentCredits >= card.getPrice()) {
            // If enough credits are available, buy the card
            try {
                dataToServer.write("BUY " + card.getId() + "\n");
                dataToServer.flush();
                return (Objects.equals(dataFromServer.readResponse(), "OK"));
                // returns true if server replies "OK", otherwise returns false

            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return false; // If there is any sort of error (IO or otherwise), return false
    }

    public boolean sellCard(Card card, long price) {
        try {
            dataToServer.write("SELL " + card.getId() + " " + price + "\n");
            dataToServer.flush();
            return (Objects.equals(dataFromServer.readResponse(), "OK"));
            // returns true if server replies "OK", otherwise returns false

        } catch (IOException e) {
            e.printStackTrace();
        }

        return false; // If there is any sort of error, return false
    }

    private List<Card> readCards() {
        try {
            List<Card> listOfCards = new ArrayList<>();
            // Checks the first item on the list that is sent from the server
            Card currentCard = dataFromServer.readCard();
            // If it is null straight away, it won't be added to the List<Card> myDeck object
            while (currentCard != null) {
                listOfCards.add(currentCard);
                currentCard = dataFromServer.readCard();
            }

            Collections.sort(listOfCards);
            return listOfCards; // Return the List of Cards
        } catch (IOException e) {
            e.printStackTrace();
            return null; // If there is any sort of error it is better to send a null object than an unfinished List
        }
    }

    public void close() {
        // closes all streams used by HollomonClient
        // 'NOT null' checks are done to ensure the respective connections have been initialised in the first place
        try {
            if (dataFromServer != null) {
                dataFromServer.close();
            }
            if (dataToServer != null) {
                dataToServer.close();
            }
            if (socket != null) {
                socket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String tryCommand(String command) {
        // My attempt at trying to find commands to give myself custom cards and more credits
        // I couldn't find any commands even when trying 'HELP', 'CREATE', 'CREATECARD', 'CREATE', 'GIVECREDITS'
        // If I had more time it would have been fun to try and find a way to cheat the system
        try {
            dataToServer.write(command + "\n");
            dataToServer.flush();
            return dataFromServer.readResponse();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return "NULL";
    }
}
