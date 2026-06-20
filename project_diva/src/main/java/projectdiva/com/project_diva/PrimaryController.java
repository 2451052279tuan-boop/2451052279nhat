package projectdiva.com.project_diva;

import javafx.event.ActionEvent;
import javafx.scene.control.Alert;

public class PrimaryController {
    public void manageQuestion(ActionEvent e) {
        //Alert alert = new Alert(Alert.AlertType.INFORMATION);
        //alert.setTitle("QuizApp");
        //alert.setHeaderText("QuizApp");
        //alert.setContentText("Coming Soon...");
        //alert.show();
        
        MyAlertSingleton.getInstance().showMsg("Coming Soon...");
    }
    
    public void practice(ActionEvent e) {
        MyAlertSingleton.getInstance().showMsg("Coming Soon...");
    }
    
    public void exam(ActionEvent e) {
        MyAlertSingleton.getInstance().showMsg("Coming Soon...");
    }
}
