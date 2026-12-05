package org.example;

import java.math.BigDecimal;
import java.time.Clock;
import java.util.List;
import java.util.Scanner;

import org.example.cli.*;
import org.example.model.Category;
import org.example.model.CategoryId;
import org.example.model.Product;
import org.example.model.ProductId;
import org.example.model.Review;
import org.example.model.ShoppingCart;
import org.example.model.UserId;
import org.example.service.*;

/** Composition root: wires concrete classes together (DIP) and seeds demo data. */
public class Main {
    public static void main(String[] args) {
        Clock clock = Clock.systemDefaultZone();

        // infrastructure
        UserRepository userRepo = new InMemoryUserRepository();
        CategoryRepository categoryRepo = new InMemoryCategoryRepository();
        ProductRepository productRepo = new InMemoryProductRepository();
        CartRepository cartRepo = new InMemoryCartRepository(ShoppingCart::new);
        ResetTokenStore tokenStore = new InMemoryResetTokenStore();
        PasswordHasher hasher = new Sha256PasswordHasher();
        PasswordPolicy policy = new DefaultPasswordPolicy();
        ProductSearchEngine engine = new ProductSearchEngine(List.of(
                new ActiveOnlyFilter(), new KeywordFilter(), new CategoryFilter(), new PriceRangeFilter()));

        // services
        AuthService auth = new AuthService(userRepo, hasher);
        RegistrationService registration = new RegistrationService(userRepo, hasher, policy, clock);
        PasswordResetService reset = new PasswordResetService(userRepo, tokenStore, hasher, policy, clock);
        ProfileService profile = new ProfileService(auth);
        AddressService addresses = new AddressService(auth);
        CatalogService catalog = new CatalogService(categoryRepo, productRepo, engine);
        CartService cart = new CartService(auth, catalog, cartRepo);

        seed(registration, catalog);

        // user interface
        ConsoleIO io = new ConsoleIO(new Scanner(System.in), System.out);
        ProductPrinter printer = new ProductPrinter(io);
        List<ConsoleCommand> commands = List.of(
                new RegisterCommand(io, registration),
                new LoginCommand(io, auth),
                new LogoutCommand(io, auth),
                new ForgotPasswordCommand(io, reset),
                new ProfileCommand(io, profile),
                new AddressesCommand(io, addresses),
                new SearchCommand(io, catalog, printer),
                new CategoriesCommand(io, catalog, printer),
                new ProductDetailsCommand(io, catalog, cart),
                new CartCommand(io, cart));
        new ConsoleApp(io, auth, commands).run();
    }

    private static void seed(RegistrationService registration, CatalogService catalog) {
        registration.registerAdmin("Store Admin", "admin@shop.com", "09120000000", "Admin1234");
        catalog.saveCategory(new Category(new CategoryId("books"), "Books", "Printed and e-books"));
        catalog.saveCategory(new Category(new CategoryId("electronics"), "Electronics", "Gadgets and devices"));
        catalog.saveCategory(new Category(new CategoryId("clothing"), "Clothing", "Apparel"));
        add(catalog, "b1", "Clean Code", "A handbook of agile software craftsmanship", "35.50", "books", 10);
        add(catalog, "b2", "Effective Java", "Best practices for the Java platform", "42.00", "books", 5);
        add(catalog, "e1", "Wireless Mouse", "Ergonomic 2.4GHz mouse", "19.99", "electronics", 25);
        add(catalog, "e2", "Mechanical Keyboard", "Blue switches, USB", "89.90", "electronics", 0);
        add(catalog, "c1", "Cotton T-Shirt", "Soft unisex t-shirt", "12.00", "clothing", 40);
        Product p = catalog.productDetails(new ProductId("b2"))
                .withReview(new Review(new UserId("seed"), 5, "A must read"))
                .withReview(new Review(new UserId("seed2"), 4, "Very useful"));
        catalog.saveProduct(p);
    }

    private static void add(CatalogManagement c, String id, String name, String desc, String price, String cat, int stock) {
        c.saveProduct(Product.create(new ProductId(id), name, desc, new BigDecimal(price), new CategoryId(cat), stock));
    }
}
