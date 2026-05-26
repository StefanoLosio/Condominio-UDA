package com.company.condominio;

import java.io.*;
import java.util.*;
import javafx.application.*;
import javafx.collections.*;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.stage.*;

public class GestionaleCondominio extends Application {
    private static ObservableList<Inquilino> inquilini = FXCollections.observableArrayList();
    private static final String FILE_INQUILINI = "inquilini.bin";
    private static Stage popupStage;
    private static ModificaInquilinoController popupController;

    public GestionaleCondominio() {
        leggiInquilini();
    }

    private void setStageScene(Stage stage, Scene scene, String titolo) {
        stage.setTitle(titolo);
        stage.setScene(scene);
    }

    @Override
    public void start(Stage primaryStage) throws IOException {
        popupStage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("view/modificaInquilino.fxml"));
        Parent popupRoot = fxmlLoader.load();
        popupController = fxmlLoader.getController();
        setStageScene(popupStage, new Scene(popupRoot), "Modifica Inquilino");
        popupStage.initModality(Modality.APPLICATION_MODAL);
        popupStage.initOwner(primaryStage);

        Parent root = FXMLLoader.load(getClass().getResource("view/tabellaInquilini.fxml"));
        setStageScene(primaryStage, new Scene(root), "Gestionale Condominio");
        primaryStage.show();
    }

    public static void mostraPopupModifica(Inquilino inquilino) {
        popupController.setInquilino(inquilino);
        popupStage.showAndWait();
    }

    public static ObservableList<Inquilino> getInquilini() {
        return inquilini;
    }

    public static void aggiungiInquilino(Inquilino inquilino) {
        inquilini.add(inquilino);
    }

    public static void rimuoviInquilino(Inquilino inquilino) {
        inquilini.remove(inquilino);
    }

    public static void modificaInquilino(Inquilino inquilinoAggiornato) {
        for (Inquilino inquilino : inquilini) {
            if (inquilino.getId() == inquilinoAggiornato.getId()) {
                inquilino.setNome(inquilinoAggiornato.getNome());
                inquilino.setCognome(inquilinoAggiornato.getCognome());
                inquilino.setAppartamento(inquilinoAggiornato.getAppartamento());
                inquilino.setContatoreAcqua(inquilinoAggiornato.getContatoreAcqua());
                inquilino.setContatoreGas(inquilinoAggiornato.getContatoreGas());
                inquilino.setContatoreElettricita(inquilinoAggiornato.getContatoreElettricita());
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }

    private void leggiInquilini() {
        try {
            FileInputStream fis = new FileInputStream(FILE_INQUILINI);
            ObjectInputStream ois = new ObjectInputStream(fis);
            List<Inquilino> list = (List<Inquilino>) ois.readObject();
            inquilini = FXCollections.observableList(list);
            ois.close();
            fis.close();
        } catch (FileNotFoundException ex) {
            System.err.println("File non trovato: " + FILE_INQUILINI);
        } catch (IOException ex) {
            System.err.println("Impossibile leggere da: " + FILE_INQUILINI);
            ex.printStackTrace();
        } catch (ClassNotFoundException ex) {
            System.err.println("Classe non trovata");
        }
    }


    public static void salvaInquilini() {
        try {
            FileOutputStream fos = new FileOutputStream(FILE_INQUILINI);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(new ArrayList<Inquilino>(inquilini));
            oos.close();
            fos.close();
            System.out.println("File salvato: " + FILE_INQUILINI);
        } catch (FileNotFoundException ex) {
            System.err.println("File non trovato: " + FILE_INQUILINI);
        } catch (IOException ex) {
            System.err.println("Impossibile scrivere in: " + FILE_INQUILINI);
            ex.printStackTrace();
        }
    }
}
