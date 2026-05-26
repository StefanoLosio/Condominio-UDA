module com.company.condominio {
    requires javafx.controls;
    requires javafx.fxml;
    opens com.company.condominio to javafx.fxml;
    exports com.company.condominio;
}
