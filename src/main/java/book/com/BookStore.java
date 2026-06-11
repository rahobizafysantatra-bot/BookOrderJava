package book.com;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class BookStore {
    private final List<Order> orders;

    public BookStore() {
        this.orders = new ArrayList<>();
    }

    public BookStore(List<Order> orders) {
        this.orders = orders != null ? orders : new ArrayList<>();
    }

    public void placeOrder(Client client, Book book) {
        var newOrder = new Order(client, book);
        this.orders.add(newOrder);
    }

    /**
     * Method 1: Genre -> combien de commande on a reçu
     * Counts an order if the book contains the target genre within its set.
     */
    public int getOrderCountByGenre(Genre genre) {
        if (genre == null || genre.getName() == null) {
            return 0;
        }
        var count = 0;
        for (var order : this.orders) {
            var currentBook = order.getBook();
            if (currentBook != null && currentBook.getGenre() != null) {
                for (var bookGenre : currentBook.getGenre()) {
                    if (bookGenre != null && genre.getName().equalsIgnoreCase(bookGenre.getName())) {
                        count++;
                        break;
                    }
                }
            }
        }
        return count;
    }

    /**
     * Quel genre de commandes sont plus commandés
     */
    public Genre getMostOrderedGenre() {
        if (this.orders.isEmpty()) {
            return null;
        }
        var genreCounts = new HashMap<String, Integer>();
        var genreObjects = new HashMap<String, Genre>();
        for (var order : this.orders) {
            var book = order.getBook();
            if (book != null && book.getGenre() != null) {
                for (var genre : book.getGenre()) {
                    if (genre != null) {
                        genreCounts.put(genre.getName(), genreCounts.getOrDefault(genre.getName(), 0) + 1);
                        genreObjects.put(genre.getName(), genre);
                    }
                }
            }
        }
        String mostPopularGenreName = null;
        var maxOrders = -1;
        for (var entry : genreCounts.entrySet()) {
            if (entry.getValue() > maxOrders) {
                maxOrders = entry.getValue();
                mostPopularGenreName = entry.getKey();
            }
        }
        return mostPopularGenreName != null ? genreObjects.get(mostPopularGenreName) : null;
    }
}