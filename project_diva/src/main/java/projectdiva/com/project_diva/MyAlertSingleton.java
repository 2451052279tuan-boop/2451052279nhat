/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projectdiva.com.project_diva;

import javafx.scene.control.Alert;

/**
 *
 * @author admin
 */
public class MyAlertSingleton {
    private static MyAlertSingleton instance;
    private Alert alert;
    
    private MyAlertSingleton() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("QuizApp");
        alert.setHeaderText("QuizApp");
    }
    
    public static MyAlertSingleton getInstance() {
        if (instance == null)
            instance = new MyAlertSingleton();
        return instance;
    }
}
