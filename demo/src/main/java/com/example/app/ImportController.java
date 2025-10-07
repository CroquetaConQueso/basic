package com.example.app;

import com.example.layout.dto.LayoutDTO;
import com.example.layout.dto.LayoutIO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import java.io.File;

public class ImportController {
  @FXML public void onImport(ActionEvent e) {
    FileChooser fc = new FileChooser();
    fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("JSON", "*.json"));
    File f = fc.showOpenDialog(((Stage)((javafx.scene.Node)e.getSource()).getScene().getWindow()));
    if (f == null) return;

    try {
      LayoutDTO dto = LayoutIO.load(f);

      FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/viewer.fxml"));
      Scene viewerScene = new Scene(loader.load(), 900, 600);
      ViewerController controller = loader.getController();
      controller.setLayout(dto);

      ((Stage)((javafx.scene.Node)e.getSource()).getScene().getWindow()).setScene(viewerScene);
    } catch (Exception ex) {
      ex.printStackTrace();
    }
  }
}
