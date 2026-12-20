package com.mapfungautsi.javacrud;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dependency.StyleSheet;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

import java.math.BigDecimal;
import java.util.List;

@Route("")
@StyleSheet("styles.css")
public class MainView extends VerticalLayout {

    private final ProductService productService;
    private final ExternalProductService externalProductService;

    private final TextField nameField =
            new TextField("Product Name");

    private final TextField descriptionField =
            new TextField("Description");

    private final NumberField priceField =
            new NumberField("Price");

    private final TextField categoryField =
            new TextField("Category");

    private final Div productContainer = new Div();
    private final Div externalContainer = new Div();

    private Product selectedProduct;

    public MainView(
            ProductService productService,
            ExternalProductService externalProductService) {

        this.productService = productService;
        this.externalProductService = externalProductService;

        setWidthFull();
        setPadding(false);
        setSpacing(false);

        getStyle().set("background", "#fff8fc");
        getStyle().set("min-height", "100vh");

        // HEADER
        Div header = new Div();
        header.addClassName("beauty-header");

        H1 title = new H1("Glow Beauty Boutique");

        Paragraph subtitle = new Paragraph(
                "Discover your glow, embrace your beauty"
        );

        Paragraph student = new Paragraph(
                "Cross-Application REST API Integration | Student ID: 73414"
        );

        header.add(title, subtitle, student);
        add(header);

        // MAIN CONTENT
        VerticalLayout content = new VerticalLayout();

        content.addClassName("beauty-content");
        content.setWidthFull();
        content.setPadding(true);
        content.setSpacing(true);

        // WELCOME SECTION
        Div welcome = new Div();
        welcome.addClassName("welcome-section");

        H2 welcomeTitle = new H2(
                "Welcome to Your Beauty Destination"
        );

        Paragraph welcomeText = new Paragraph(
                "Explore skincare, fragrances, makeup and beauty essentials."
        );

        welcome.add(welcomeTitle, welcomeText);
        content.add(welcome);

        // PRODUCT FORM
        Div formCard = new Div();
        formCard.addClassName("beauty-form-card");

        H2 formTitle = new H2("Manage Beauty Products");

        nameField.setRequired(true);

        priceField.setRequiredIndicatorVisible(true);
        priceField.setMin(0);
        priceField.setStep(0.01);

        HorizontalLayout firstRow = new HorizontalLayout(
                nameField,
                categoryField
        );

        firstRow.setWidthFull();
        firstRow.getStyle().set("flex-wrap", "wrap");

        HorizontalLayout secondRow = new HorizontalLayout(
                descriptionField,
                priceField
        );

        secondRow.setWidthFull();
        secondRow.getStyle().set("flex-wrap", "wrap");

        Button addButton = new Button(
                "Add Product",
                event -> addProduct()
        );

        Button updateButton = new Button(
                "Update Product",
                event -> updateProduct()
        );

        Button clearButton = new Button(
                "Clear",
                event -> clearForm()
        );

        HorizontalLayout buttons = new HorizontalLayout(
                addButton,
                updateButton,
                clearButton
        );

        buttons.getStyle().set("flex-wrap", "wrap");

        formCard.add(
                formTitle,
                firstRow,
                secondRow,
                buttons
        );

        content.add(formCard);

        // LOCAL PRODUCTS SECTION
        Div collection = new Div();
        collection.addClassName("beauty-collection");

        H2 collectionTitle = new H2(
                "Our Beauty Collection"
        );

        Paragraph collectionText = new Paragraph(
                "Products stored in our own Glow Beauty Boutique database."
        );

        productContainer.addClassName("product-container");

        collection.add(
                collectionTitle,
                collectionText,
                productContainer
        );

        content.add(collection);

        // EXTERNAL MARKETPLACE SECTION
        Div externalSection = new Div();
        externalSection.addClassName("beauty-collection");

        H2 externalTitle = new H2(
                "Marketplace A Products"
        );

        Paragraph externalDescription = new Paragraph(
                "Products retrieved from our partner's REST API."
        );

        Paragraph sourceLabel = new Paragraph(
                "External Supplier: Marketplace A | Student 73198"
        );

        Button refreshExternalButton = new Button(
                "Refresh External Products",
                event -> refreshExternalProducts()
        );

        externalContainer.addClassName("product-container");

        externalSection.add(
                externalTitle,
                externalDescription,
                sourceLabel,
                refreshExternalButton,
                externalContainer
        );

        content.add(externalSection);

        // FOOTER
        Div footer = new Div();
        footer.addClassName("beauty-footer");

        footer.setText(
                "Glow Beauty Boutique | Student 73414 | Partner 73198"
        );

        content.add(footer);

        add(content);

        refreshProducts();
        refreshExternalProducts();
    }

    // DISPLAY LOCAL PRODUCT CARDS
    private void refreshProducts() {

        productContainer.removeAll();

        List<Product> products =
                productService.getAllProducts();

        if (products.isEmpty()) {

            productContainer.add(
                    new Paragraph(
                            "No beauty products available yet."
                    )
            );

            return;
        }

        for (Product product : products) {

            Div card = new Div();
            card.addClassName("beauty-product-card");

            H3 name = new H3(product.getName());

            Paragraph description = new Paragraph(
                    product.getDescription() == null
                            ? ""
                            : product.getDescription()
            );

            Paragraph price = new Paragraph(
                    "Price: " + product.getPrice()
            );

            Paragraph category = new Paragraph(
                    "Category: " +
                            (product.getCategory() == null
                                    ? ""
                                    : product.getCategory())
            );

            Paragraph source = new Paragraph(
                    "Source: Glow Beauty Boutique"
            );

            Button editButton = new Button(
                    "Edit",
                    event -> selectProduct(product)
            );

            Button deleteButton = new Button(
                    "Delete",
                    event -> deleteProduct(product)
            );

            HorizontalLayout actions = new HorizontalLayout(
                    editButton,
                    deleteButton
            );

            actions.getStyle().set("flex-wrap", "wrap");

            card.add(
                    name,
                    description,
                    price,
                    category,
                    source,
                    actions
            );

            productContainer.add(card);
        }
    }

    // DISPLAY EXTERNAL PRODUCTS
    private void refreshExternalProducts() {

        externalContainer.removeAll();

        externalContainer.add(
                new Paragraph("Loading Marketplace A products...")
        );

        List<ExternalProductService.ExternalProduct> products =
                externalProductService.getExternalProducts();

        externalContainer.removeAll();

        if (products.isEmpty()) {

            externalContainer.add(
                    new Paragraph(
                            "No external products available. " +
                                    "Marketplace A may be temporarily unavailable."
                    )
            );

            return;
        }

        for (ExternalProductService.ExternalProduct product : products) {

            Div card = new Div();
            card.addClassName("beauty-product-card");

            H3 name = new H3(
                    product.getName() == null
                            ? "Unnamed Product"
                            : product.getName()
            );

            Paragraph description = new Paragraph(
                    product.getDescription() == null
                            ? ""
                            : product.getDescription()
            );

            Paragraph price = new Paragraph(
                    "Price: " + product.getPrice()
            );

            Paragraph source = new Paragraph(
                    "Source: Marketplace A | Student 73198"
            );

            card.add(
                    name,
                    description,
                    price,
                    source
            );

            externalContainer.add(card);
        }
    }

    // SELECT PRODUCT FOR EDITING
    private void selectProduct(Product product) {

        selectedProduct = product;

        nameField.setValue(product.getName());

        descriptionField.setValue(
                product.getDescription() == null
                        ? ""
                        : product.getDescription()
        );

        priceField.setValue(
                product.getPrice() == null
                        ? null
                        : product.getPrice().doubleValue()
        );

        categoryField.setValue(
                product.getCategory() == null
                        ? ""
                        : product.getCategory()
        );

        Notification.show(
                "Product selected. Update the details above."
        );
    }

    // ADD PRODUCT
    private void addProduct() {

        if (!validForm()) {
            return;
        }

        Product product = new Product(
                nameField.getValue().trim(),
                descriptionField.getValue().trim(),
                BigDecimal.valueOf(priceField.getValue()),
                categoryField.getValue().trim()
        );

        productService.addProduct(product);

        clearForm();
        refreshProducts();

        Notification.show(
                "Beauty product added successfully!"
        );
    }

    // UPDATE PRODUCT
    private void updateProduct() {

        if (selectedProduct == null) {

            Notification.show(
                    "Please select a product to edit."
            );

            return;
        }

        if (!validForm()) {
            return;
        }

        Product updated = new Product(
                nameField.getValue().trim(),
                descriptionField.getValue().trim(),
                BigDecimal.valueOf(priceField.getValue()),
                categoryField.getValue().trim()
        );

        Product result = productService.updateProduct(
                selectedProduct.getId(),
                updated
        );

        if (result == null) {
            Notification.show("Product not found.");
            return;
        }

        clearForm();
        refreshProducts();

        Notification.show(
                "Product updated successfully!"
        );
    }

    // DELETE PRODUCT
    private void deleteProduct(Product product) {

        boolean deleted = productService.deleteProduct(
                product.getId()
        );

        if (!deleted) {
            Notification.show("Product not found.");
            return;
        }

        clearForm();
        refreshProducts();

        Notification.show(
                "Product deleted successfully!"
        );
    }

    // VALIDATE FORM
    private boolean validForm() {

        Double price = priceField.getValue();

        if (nameField.getValue().isBlank()
                || price == null
                || !Double.isFinite(price)
                || price < 0) {

            Notification.show(
                    "Please enter a valid product name and price."
            );

            return false;
        }

        return true;
    }

    // CLEAR FORM
    private void clearForm() {

        selectedProduct = null;

        nameField.clear();
        descriptionField.clear();
        priceField.clear();
        categoryField.clear();
    }
}