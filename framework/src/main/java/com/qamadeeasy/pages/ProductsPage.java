package com.qamadeeasy.pages;

/** The product list: search, sort, add to cart and open the cart or menu. */
public class ProductsPage extends BasePage {

    // #region top
    private static final String TITLE = "screen_title";
    private static final String SEARCH = "search_input";
    private static final String COUNT = "product_count";
    private static final String SORT = "sort_button";
    private static final String SORT_LABEL = "sort_label";
    private static final String CART = "cart_button";
    private static final String BADGE = "cart_badge";
    private static final String MENU = "menu_button";
    private static final String NO_RESULTS = "no_results";
    private static final String PRODUCT_NAME_PREFIX = "product_name_";
    private static final String PRODUCT_PRICE_PREFIX = "product_price_";
    private static final String ADD_TO_CART_PREFIX = "add_to_cart_";
    private static final String REMOVE_FROM_CART_PREFIX = "remove_from_cart_";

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
    // #endregion

    public String productName(int productId) {
        return text(PRODUCT_NAME_PREFIX + productId);
    }

    public String productPrice(int productId) {
        return text(PRODUCT_PRICE_PREFIX + productId);
    }

    /** Distance of a product's price from the top of the screen (to check sorting). */
    public int priceY(int productId) {
        return find(PRODUCT_PRICE_PREFIX + productId).getLocation().getY();
    }

    // #region cart
    public ProductsPage addToCart(int productId) {
        scrollTo(ADD_TO_CART_PREFIX + productId, 6);
        tap(ADD_TO_CART_PREFIX + productId);
        return this;
    }

    public ProductsPage removeFromList(int productId) {
        tap(REMOVE_FROM_CART_PREFIX + productId);
        return this;
    }

    public boolean isInCart(int productId) {
        return isVisible(REMOVE_FROM_CART_PREFIX + productId, 5);
    }

    public String cartBadge() {
        return text(BADGE);
    }

    public boolean cartBadgeShown() {
        return isVisible(BADGE, 2);
    }

    public ProductDetailsPage openProduct(int productId) {
        scrollTo(PRODUCT_NAME_PREFIX + productId, 6);
        tap(PRODUCT_NAME_PREFIX + productId);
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
    // #endregion
}
