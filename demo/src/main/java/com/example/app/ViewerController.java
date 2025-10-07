package com.example.app;

import com.example.layout.dto.ElementDTO;
import com.example.layout.dto.LayoutDTO;
import javafx.fxml.FXML;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import javafx.scene.control.Tooltip;

public class ViewerController {
  @FXML private StackPane root;
  private final Pane overlay = new Pane();
  private LayoutDTO layout;

  public void setLayout(LayoutDTO dto) {
    this.layout = dto;
    if (!root.getChildren().contains(overlay)) root.getChildren().add(overlay);
    render();
    // redibujar si cambia el tamaño
    root.widthProperty().addListener((obs, a, b) -> render());
    root.heightProperty().addListener((obs, a, b) -> render());
  }

  private void render() {
    if (layout == null || root.getWidth() == 0 || root.getHeight() == 0) return;
    overlay.getChildren().clear();
    double W = root.getWidth(), H = root.getHeight();

    for (ElementDTO el : layout.elements) {
      if (!"rect".equalsIgnoreCase(el.type) || el.points == null || el.points.size() < 2) continue;
      double x1 = el.points.get(0).get(0) * W, y1 = el.points.get(0).get(1) * H;
      double x2 = el.points.get(1).get(0) * W, y2 = el.points.get(1).get(1) * H;
      Rectangle r = new Rectangle(Math.min(x1,x2), Math.min(y1,y2), Math.abs(x2-x1), Math.abs(y2-y1));
      r.setStyle("-fx-fill: rgba(0,150,255,0.20); -fx-stroke: #0096ff; -fx-stroke-width: 2;");
      Tooltip.install(r, new Tooltip(el.label != null ? el.label : el.id));
      overlay.getChildren().add(r);
    }
  }
}
