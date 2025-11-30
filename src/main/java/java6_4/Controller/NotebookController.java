package java6_4.Controller;

import java6_4.Model.Note;
import java6_4.Model.Notebook;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.Locale;

public class NotebookController {
    private Notebook notebook;

    @FXML
    private TextArea textArea;

    @FXML
    private TextField textField;

    @FXML
    private Button addButton;

    @FXML
    private ListView<Note> listView;

    @FXML
    private void storeNotes() {
        notebook = new Notebook();
    }

    @FXML
    private void addNote() {
        String title = textField.getText();
        String noteText = textArea.getText();

        if (!title.isEmpty() && !noteText.isEmpty()) {

            Note newNote = new Note(title, noteText);
            notebook.addNote(newNote);

            listView.getItems().add(newNote);

            textField.clear();
            textArea.clear();
        }
    }


}