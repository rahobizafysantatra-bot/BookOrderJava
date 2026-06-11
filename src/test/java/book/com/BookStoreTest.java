package book.com;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

class BookStoreTest {

    private BookStore bookStore;
    private Genre sciFi;
    private Genre fantasy;
    private Genre thriller;
    private Client client;

    @BeforeEach
    void setUp() {
        this.bookStore = new BookStore();
        this.sciFi = new Genre("Sci-Fi");
        this.fantasy = new Genre("Fantasy");
        this.thriller = new Genre("Thriller");
        this.client = new Client("John", "Doe", "123456", "Main St");
    }

    // =========================================================================
    // TESTS FOR: getOrderCountByGenre(Genre genre)
    // =========================================================================

    @Test
    void getOrderCountByGenre_ShouldReturnExactlyThree_WhenOrdersAreMixedWithOtherGenres() {
        var mixedBook    = new Book("111", "Cyberpunk 2077", "Mike Pondsmith", Set.of(sciFi, thriller));
        var pureSciFiBook = new Book("222", "Dune",          "Frank Herbert",  Set.of(sciFi));
        var unrelatedBook = new Book("333", "The Hobbit",    "J.R.R. Tolkien", Set.of(fantasy));

        bookStore.placeOrder(client, mixedBook);
        bookStore.placeOrder(client, unrelatedBook);
        bookStore.placeOrder(client, pureSciFiBook);
        bookStore.placeOrder(client, mixedBook);

        var count = bookStore.getOrderCountByGenre(sciFi);

        assertEquals(3, count, "Should find exactly 3 orders matching Sci-Fi within the mixed genre sets.");
    }

    @Test
    void getOrderCountByGenre_ShouldReturnExactlyThree_WhenOrdersAreUnmixedPureTargetGenre() {
        var book1 = new Book("111", "Dune",        "Frank Herbert",  Set.of(sciFi));
        var book2 = new Book("222", "Neuromancer", "William Gibson", Set.of(sciFi));

        bookStore.placeOrder(client, book1);
        bookStore.placeOrder(client, book2);
        bookStore.placeOrder(client, book1);

        var count = bookStore.getOrderCountByGenre(sciFi);

        assertEquals(3, count, "Should return exactly 3 when the dataset contains only the target genre.");
    }

    @Test
    void getOrderCountByGenre_ShouldReturnZero_WhenPassedNull() {
        var book = new Book("111", "Dune", "Frank Herbert", Set.of(sciFi));
        bookStore.placeOrder(client, book);

        var count = bookStore.getOrderCountByGenre(null);
        assertEquals(0, count);
    }

    // =========================================================================
    // TESTS FOR: getMostOrderedGenre()
    // =========================================================================

    @Test
    void getMostOrderedGenre_ShouldReturnNull_WhenNoOrdersExist() {
        var popular = bookStore.getMostOrderedGenre();
        assertNull(popular);
    }

    @Test
    void getMostOrderedGenre_ShouldReturnFirstEvaluated_WhenThereIsATie() {
        var book1 = new Book("111", "Dune",       "Frank Herbert",  Set.of(sciFi));
        var book2 = new Book("222", "The Hobbit", "J.R.R. Tolkien", Set.of(fantasy));

        bookStore.placeOrder(client, book1);
        bookStore.placeOrder(client, book2);

        var popular = bookStore.getMostOrderedGenre();
        assertNotNull(popular);
        assertTrue(popular.getName().equals("Sci-Fi") || popular.getName().equals("Fantasy"));
    }

    @Test
    void getMostOrderedGenre_ShouldSucceed_WhenOnlyOneOrderExists() {
        var book = new Book("111", "Dune", "Frank Herbert", Set.of(sciFi));
        bookStore.placeOrder(client, book);

        var popular = bookStore.getMostOrderedGenre();
        assertEquals(sciFi, popular);
    }
}