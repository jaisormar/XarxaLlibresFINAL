package org.example.appxarxaacabada;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.example.appxarxaacabada.models.Asignatura;
import org.example.appxarxaacabada.models.Book;
import org.example.appxarxaacabada.models.Curso;
import org.example.appxarxaacabada.supabase.SupabaseClient;

public class BookController {

    @FXML private TextField isbnField;
    @FXML private TextField titleField;
    @FXML private TextField editorialField;
    @FXML private TextField anyoField;
    @FXML private TextField searchField;

    @FXML private ComboBox<Asignatura> subjectCombo;
    @FXML private ComboBox<Curso> courseCombo;

    @FXML private TableView<Book> bookTable;
    @FXML private TableColumn<Book, String> isbnCol;
    @FXML private TableColumn<Book, String> titleCol;
    @FXML private TableColumn<Book, String> subjectCol;
    @FXML private TableColumn<Book, String> courseCol;
    @FXML private TableColumn<Book, String> editorialCol;
    @FXML private TableColumn<Book, String> anyoCol;

    private final ObservableList<Book> observableBooks = FXCollections.observableArrayList();
    private final SupabaseClient supabase = new SupabaseClient();

    @FXML
    public void initialize() {

        // 1️⃣ Configuración de TableView
        isbnCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getIsbn()));
        titleCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTitle()));
        subjectCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getAsignaturaNombre()));
        courseCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCursoNombre()));
        editorialCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getEditorial()));
        anyoCol.setCellValueFactory(data -> new SimpleStringProperty(
                data.getValue().getAnyoPublicacion() != null ?
                        data.getValue().getAnyoPublicacion().toString() : ""));

        // 2️⃣ Cargar cursos y asignaturas desde Supabase
        courseCombo.setItems(FXCollections.observableArrayList(supabase.getCursos()));
        subjectCombo.setItems(FXCollections.observableArrayList(supabase.getAsignaturas()));

        // 3️⃣ Cargar libros desde Supabase
        recargarLibros(); // ✅ Cambiado para reutilizar
    }

    @FXML
    private void addBook() {

        if (isbnField.getText().isEmpty()
                || titleField.getText().isEmpty()
                || subjectCombo.getValue() == null
                || courseCombo.getValue() == null) {

            new Alert(Alert.AlertType.WARNING,
                    "ISBN, título, asignatura y curso son obligatorios",
                    ButtonType.OK).showAndWait();
            return;
        }

        Curso curso = courseCombo.getValue();
        Asignatura asignatura = subjectCombo.getValue();

        // Parsear año (puede estar vacío)
        Integer anyo = null;
        if (!anyoField.getText().isEmpty()) {
            try {
                anyo = Integer.parseInt(anyoField.getText());
            } catch (NumberFormatException e) {
                new Alert(Alert.AlertType.WARNING,
                        "El año debe ser un número válido",
                        ButtonType.OK).showAndWait();
                return;
            }
        }

        // Crear libro con todos los campos
        Book book = new Book(
                isbnField.getText(),
                titleField.getText(),
                asignatura.getId(),
                asignatura.getNombre(),
                curso.getId(),
                curso.getNombre(),
                editorialField.getText(),
                anyo
        );

        // Insertar en Supabase
        boolean ok = supabase.insertBook(book);
        if (ok) {
            // ✅ Recargar todos los libros desde la BD
            recargarLibros();
            clearFields();
            new Alert(Alert.AlertType.INFORMATION,
                    "✅ Libro insertado correctamente",
                    ButtonType.OK).showAndWait();
        } else {
            // Verificar si es ISBN duplicado
            new Alert(Alert.AlertType.ERROR,
                    "❌ Error al insertar libro.\n\n" +
                            "Posibles causas:\n" +
                            "• El ISBN ya existe en la base de datos\n" +
                            "• Revisa la consola para más detalles",
                    ButtonType.OK).showAndWait();
        }
    }

    private void clearFields() {
        isbnField.clear();
        titleField.clear();
        editorialField.clear();
        anyoField.clear();
        courseCombo.getSelectionModel().clearSelection();
        subjectCombo.getSelectionModel().clearSelection();
    }

    @FXML
    private void searchBook() {
        String query = searchField.getText().toLowerCase();
        ObservableList<Book> filtered = FXCollections.observableArrayList();

        for (Book book : observableBooks) {
            if (book.getIsbn().toLowerCase().contains(query)
                    || book.getTitle().toLowerCase().contains(query)
                    || book.getCursoNombre().toLowerCase().contains(query)
                    || book.getAsignaturaNombre().toLowerCase().contains(query)
                    || book.getEditorial().toLowerCase().contains(query)
                    || (book.getAnyoPublicacion() != null &&
                    book.getAnyoPublicacion().toString().contains(query))) {
                filtered.add(book);
            }
        }
        bookTable.setItems(filtered);
    }

    @FXML
    private void showAllBooks() {
        recargarLibros(); // ✅ Recargar desde BD
    }

    @FXML
    private void deleteBook() {
        // Obtener el libro seleccionado
        Book selectedBook = bookTable.getSelectionModel().getSelectedItem();

        if (selectedBook == null) {
            new Alert(Alert.AlertType.WARNING,
                    "⚠️ Selecciona un libro de la tabla para eliminar",
                    ButtonType.OK).showAndWait();
            return;
        }

        // Confirmar eliminación
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION,
                "¿Estás seguro de eliminar este libro?\n\n" +
                        "ISBN: " + selectedBook.getIsbn() + "\n" +
                        "Título: " + selectedBook.getTitle(),
                ButtonType.YES, ButtonType.NO);

        confirmacion.setHeaderText("Confirmar eliminación");

        if (confirmacion.showAndWait().orElse(ButtonType.NO) == ButtonType.YES) {
            // Eliminar de Supabase
            boolean ok = supabase.deleteBook(selectedBook.getIsbn());

            if (ok) {
                recargarLibros(); // Recargar la tabla
                new Alert(Alert.AlertType.INFORMATION,
                        "✅ Libro eliminado correctamente",
                        ButtonType.OK).showAndWait();
            } else {
                new Alert(Alert.AlertType.ERROR,
                        "❌ Error al eliminar el libro. Revisa la consola.",
                        ButtonType.OK).showAndWait();
            }
        }
    }

    // ✅ NUEVO: Método para recargar libros desde Supabase
    private void recargarLibros() {
        observableBooks.clear();
        observableBooks.addAll(supabase.getAllBooks());
        bookTable.setItems(observableBooks);
    }
}