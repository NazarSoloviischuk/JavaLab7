package workshop.task_3_1;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Created by olenasyrota on 6/28/16.
 */
public class BestPriceFinderTest {

    private final List<Shop> shops = Arrays.asList(new Shop("BestPrice"),
            new Shop("LetsSaveBig"),
            new Shop("MyFavoriteShop"),
            new Shop("BuyItAll"),
            new Shop("ShopEasy"));

    @Test
    public void findPricesSequential() {
        long start = System.nanoTime();
        List<ProductPrice> res = BestPriceFinder.findPricesSequential(shops, "myPhone27S");
        long duration = (System.nanoTime() - start) / 1_000_000;
        System.out.println("Sequential done in " + duration + " msecs");
        res.forEach(System.out::println);
    }

    @Test
    public void findPricesParallel() {
        long start = System.nanoTime();
        List<ProductPrice> res = BestPriceFinder.findPricesParallel(shops, "myPhone27S");
        long duration = (System.nanoTime() - start) / 1_000_000;
        System.out.println("Parallel done in " + duration + " msecs");
        res.forEach(System.out::println);
    }

    @Test
    public void findPricesFuture() {
        long start = System.nanoTime();
        List<ProductPrice> res = BestPriceFinder.findPricesFuture(shops, "myPhone27S");
        long duration = (System.nanoTime() - start) / 1_000_000;
        System.out.println("Future done in " + duration + " msecs");
        res.forEach(System.out::println);
    }

    @Test
    public void findPricesFutureAsync() {
        long start = System.nanoTime();
        List<ProductPrice> res = BestPriceFinder.findPricesFutureAsync(shops, "myPhone27S");
        long duration = (System.nanoTime() - start) / 1_000_000;
        System.out.println("FutureAsync done in " + duration + " msecs");
        res.forEach(System.out::println);
    }

    @Test
    public void findBestPrice() {
        List<ProductPrice> prices = BestPriceFinder.findPricesFuture(shops, "myPhone27S");
        ProductPrice best = BestPriceFinder.findBestPrice(prices);
        System.out.println("Best price: " + best);

        assertTrue(prices.contains(best));
        prices.forEach(price -> assertTrue(best.getFinalPrice() <= price.getFinalPrice()));
    }
}