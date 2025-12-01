package java6_3.Controller;

import java6_3.Model.PetModel;
import java6_3.View.PetView;

public class PetController {
    private PetView view;
    private PetModel model;

    public PetController(PetView view, PetModel model) {
        this.view = view;
        this.model = model;
    }

    public void handleMove(double x, double y, double width, double height) {
        model.move(x, y, width, height);
        view.redraw(getPetX(), getPetY());
    }
    public double getPetX() {
        return model.getX();
    }
    public double getPetY() {
        return model.getY();
    }
}