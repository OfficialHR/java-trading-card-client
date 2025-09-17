import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class CardInputStream extends InputStream {
    private BufferedReader dataFromServer;

    public CardInputStream(InputStream input) {
        this.dataFromServer = new BufferedReader(new InputStreamReader(input));
    }

    public Card readCard() throws IOException {
        // If there are no issues from the server,
        // create a Card object and return it with the given values
        String response = dataFromServer.readLine().trim();
        if (response.equals("OK")) {
            return null;
        }

        Long id = Long.parseLong(dataFromServer.readLine().trim());
        String name = dataFromServer.readLine().trim();
        Rank rank = Rank.valueOf(dataFromServer.readLine().trim());
        Long price = Long.parseLong(dataFromServer.readLine().trim());

        return new Card(id, name, rank, price);
    }

    @Override
    public void close() throws IOException {
        dataFromServer.close();
    }

    public String readResponse() throws IOException {
        return dataFromServer.readLine().trim();
    }

    @Override
    public int read() throws IOException {
        // Assignment does not require this method but because the class inherits InputStream, the method HAS to be defined
        // throwing an UnsupportedOperationException to show that this method is not really part of this class
        throw new UnsupportedOperationException("use readCard() to get the Card object or readResponse() to get the server response");
    }
}
