package java6_4.Controller;

import java6_4.Model.Note;
import java6_4.Model.Notebook;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class NotebookController {
    @FXML private TextField titleField;
    @FXML private TextArea contentArea;
    @FXML private ListView<String> notesListView;
    private Notebook notebook= new Notebook();

    @FXML
    private void handleAddButton() {
        String title = titleField.getText();
        String content = contentArea.getText();
        if (!title.isEmpty() && !content.isEmpty()) {
            notebook.addNote(title, content);
            notesListView.getItems().add("Title: " + title + "\n" + content);
            titleField.clear();
            contentArea.clear();
        }
    }
}