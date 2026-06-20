module projectdiva.com.project_diva {
    requires javafx.controls;
    requires javafx.fxml;

    opens projectdiva.com.project_diva to javafx.fxml;
    exports projectdiva.com.project_diva;
}
