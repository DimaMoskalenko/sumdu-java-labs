package ua.edu.sumdu.j2se.pr4.gui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import ua.edu.sumdu.j2se.pr4.Book;
import ua.edu.sumdu.j2se.pr4.BookFormat;
import ua.edu.sumdu.j2se.pr4.BookGenre;
import ua.edu.sumdu.j2se.pr4.BookItem;
import ua.edu.sumdu.j2se.pr4.ConcreteBook;
import ua.edu.sumdu.j2se.pr4.EBook;
import ua.edu.sumdu.j2se.pr4.Library;
import ua.edu.sumdu.j2se.pr4.PaperBook;

import java.util.List;

/**
 * Простий JavaFX GUI для перегляду колекції, додавання книг та пошуку за UUID.
 */
public class MainApp extends Application {

    private final Library library = new Library("GUI Бібліотека СумДУ");
    private final ListView<String> shortListView = new ListView<>();
    private final TextArea detailsArea = new TextArea();
    private final Label statusLabel = new Label();

    @Override
    public void start(Stage stage) {
        ComboBox<String> typeBox = new ComboBox<>();
        typeBox.getItems().addAll("Book", "EBook", "PaperBook");
        typeBox.setValue("Book");

        TextField titleField = new TextField();
        titleField.setPromptText("Назва");

        TextField authorField = new TextField();
        authorField.setPromptText("Автор");

        TextField yearField = new TextField();
        yearField.setPromptText("Рік (напр. 2024)");

        TextField priceField = new TextField();
        priceField.setPromptText("Ціна (напр. 19.99)");

        Button addButton = new Button("Додати");
        addButton.setOnAction(event -> {
            try {
                String title = titleField.getText().trim();
                String author = authorField.getText().trim();
                int year = Integer.parseInt(yearField.getText().trim());
                double price = Double.parseDouble(priceField.getText().trim().replace(',', '.'));
                String type = typeBox.getValue();

                Book book;
                if ("EBook".equals(type)) {
                    book = new EBook(title, author, year, price, "978-0000000002",
                            "SumDU Press", BookGenre.PROGRAMMING, 5.0, "EPUB");
                } else if ("PaperBook".equals(type)) {
                    book = new PaperBook(title, author, year, price, "978-0000000003",
                            "SumDU Press", BookGenre.PROGRAMMING, BookFormat.PAPERBACK, 250, 400.0);
                } else {
                    book = new ConcreteBook(title, author, year, price, "978-0000000001",
                            "SumDU Press", BookGenre.PROGRAMMING, BookFormat.HARDCOVER);
                }

                library.addNewBook(book, 1);
                refreshShortList();
                titleField.clear();
                authorField.clear();
                yearField.clear();
                priceField.clear();
                statusLabel.setText("Додано. UUID: " + book.getUuid());
            } catch (Exception ex) {
                statusLabel.setText("Помилка введення: " + ex.getMessage());
            }
        });

        HBox addRow = new HBox(8, typeBox, titleField, authorField, yearField, priceField, addButton);

        TextField uuidSearchField = new TextField();
        uuidSearchField.setPrefWidth(340);
        uuidSearchField.setPromptText("Введіть UUID для пошуку");

        Button findButton = new Button("Знайти");
        findButton.setOnAction(event -> {
            String rawUuid = uuidSearchField.getText();
            try {
                BookItem found = library.findBookByUuid(rawUuid);
                if (found == null) {
                    detailsArea.setText("Об'єкт з таким UUID не знайдено.");
                    statusLabel.setText("Не знайдено.");
                } else {
                    detailsArea.setText(found.toString());
                    statusLabel.setText("Знайдено об'єкт.");
                }
            } catch (IllegalArgumentException ex) {
                detailsArea.setText("Некоректний формат UUID.");
                statusLabel.setText("Помилка UUID.");
            }
        });

        HBox searchRow = new HBox(8, uuidSearchField, findButton);

        shortListView.setOnMouseClicked(event -> {
            String selected = shortListView.getSelectionModel().getSelectedItem();
            if (selected != null && selected.contains("UUID: ")) {
                String uuid = selected.substring(selected.indexOf("UUID: ") + 6).trim();
                uuidSearchField.setText(uuid);
            }
        });

        detailsArea.setEditable(false);
        detailsArea.setPrefRowCount(6);

        VBox root = new VBox(10,
                new Label("Додати об'єкт:"),
                addRow,
                new Label("Колекція (коротко):"),
                shortListView,
                new Label("Пошук за UUID:"),
                searchRow,
                new Label("Повна інформація:"),
                detailsArea,
                statusLabel
        );
        root.setPadding(new Insets(12));

        stage.setTitle("ЛР16 — UUID + JavaFX GUI");
        stage.setScene(new Scene(root, 860, 560));
        stage.show();
    }

    private void refreshShortList() {
        shortListView.getItems().clear();
        List<BookItem> items = library.getItems();
        for (int i = 0; i < items.size(); i++) {
            shortListView.getItems().add(items.get(i).getBook().describeShort());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
