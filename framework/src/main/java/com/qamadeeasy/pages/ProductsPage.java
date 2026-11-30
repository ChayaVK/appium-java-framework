package com.qamadeeasy.pages;

/** The product list: search, sort, add to cart and open the cart or menu. */
public class ProductsPage extends BasePage {

    private static final String TITLE = "screen_title";
    private static final String SEARCH = "search_input";
    private static final String COUNT = "product_count";
    private static final String SORT = "sort_button";
    private static final String SORT_LABEL = "sort_label";
    private static final String CART = "cart_button";
    private static final String BADGE = "cart_badge";
    private static final String MENU = "menu_button";
    private static final String NO_RESULTS = "no_results";

    public boolean isOpen() {
        return isVisible(SEARCH, 20) && "Products".equals(text(TITLE));
    }

    public ProductsPage search(String query) {
        type(SEARCH, query);
        return this;
    }

    public String productCountText() {
        return text(COUNT);
    }

    public boolean noResultsShown() {
        return isVisible(NO_RESULTS, 5);
    }

    /** Taps Sort once; each tap moves to the next sort order. */
    public ProductsPage tapSort() {
        tap(SORT);
        return this;
    }

    public String sortLabel() {
        return text(SORT_LABEL);
    }

    public String productName(int productId) {
        return text("product_name_" + productId);
    }

    public String productPrice(int productId) {
        return text("product_price_" + productId);
    }

    /** Distance of a product's price from the top of the screen. Used to check the sort order. */
    public int priceY(int productId) {
        return find("product_price_" + productId).getLocation().getY();
    }

    public ProductsPage addToCart(int productId) {
        scrollTo("add_to_cart_" + productId, 6);
        tap("add_to_cart_" + productId);
        return this;
    }

    public ProductsPage removeFromList(int productId) {
        tap("remove_from_cart_" + productId);
        return this;
    }

    public boolean isInCart(int productId) {
        return isVisible("remove_from_cart_" + productId, 5);
    }

    public String cartBadge() {
        return text(BADGE);
    }

    public boolean cartBadgeShown() {
        return isVisible(BADGE, 2);
    }

    public ProductDetailsPage openProduct(int productId) {
        scrollTo("product_name_" + productId, 6);
        tap("product_name_" + productId);
        return new ProductDetailsPage();
    }

    public CartPage openCart() {
        tap(CART);
        return new CartPage();
    }

    public MenuPage openMenu() {
        tap(MENU);
        return new MenuPage();
    }
}
