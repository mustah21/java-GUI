package java6_4.Model;

import java.util.ArrayList;
import java.util.List;

public class Notebook {
    private List<Note> notes = new ArrayList<>();

    public void addNote(String title, String content) {
        notes.add(new Note(title, content));
    }

}