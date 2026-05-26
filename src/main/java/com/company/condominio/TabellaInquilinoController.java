package com.company.condominio;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.event.Event;
import java.util.Date;
import java.util.Random;

public class TabellaInquilinoController {
    private StringProperty messaggioValidazione = new SimpleStringProperty();

    @FXML private TableView<Inquilino> tabellaInquilini;
    @FXML private TableColumn<Inquilino, String> colonnaNome;
    @FXML private TableColumn<Inquilino, String> colonnaCognome;
    @FXML private TableColumn<Inquilino, String> colonnaAppartamento;
    @FXML private TableColumn<Inquilino, String> colonnaContatoreAcqua;
    @FXML private TableColumn<Inquilino, String> colonnaContatoreGas;
    @FXML private TableColumn<Inquilino, String> colonnaContatoreElettricita;

    @FXML private TextField campoNome;
    @FXML private TextField campoCognome;
    @FXML private TextField campoAppartamento;
    @FXML private TextField campoContatoreAcqua;
    @FXML private TextField campoContatoreGas;
    @FXML private TextField campoContatoreElettricita;

    @FXML
    private void initialize() {
        tabellaInquilini.setItems(GestionaleCondominio.getInquilini());
        colonnaNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colonnaCognome.setCellValueFactory(new PropertyValueFactory<>("cognome"));
        colonnaAppartamento.setCellValueFactory(new PropertyValueFactory<>("appartamento"));
        colonnaContatoreAcqua.setCellValueFactory(new PropertyValueFactory<>("contatoreAcqua"));
        colonnaContatoreGas.setCellValueFactory(new PropertyValueFactory<>("contatoreGas"));
        colonnaContatoreElettricita.setCellValueFactory(new PropertyValueFactory<>("contatoreElettricita"));
    }

    public void handleNuovoInquilino(Event event) {
        String nome = campoNome.textProperty().get();
        String cognome = campoCognome.textProperty().get();
        String appartamento = campoAppartamento.textProperty().get();
        String acqua = campoContatoreAcqua.textProperty().get();
        String gas = campoContatoreGas.textProperty().get();
        String elettricita = campoContatoreElettricita.textProperty().get();

        if (validaDati(nome, cognome, appartamento, acqua, gas, elettricita)) {
            Random random = new Random(new Date().getTime());
            int idNuovoInquilino = Math.abs(random.nextInt());
            Inquilino inquilino = new Inquilino(idNuovoInquilino, nome, cognome, appartamento, acqua, gas, elettricita);
            GestionaleCondominio.aggiungiInquilino(inquilino);
            setMessaggioValidazione("Nuovo inquilino aggiunto con successo!");
            campoNome.clear();
            campoCognome.clear();
            campoAppartamento.clear();
            campoContatoreAcqua.clear();
            campoContatoreGas.clear();
            campoContatoreElettricita.clear();
        }
    }

    private boolean validaDati(String nome, String cognome, String appartamento,
                                String acqua, String gas, String elettricita) {
        boolean valido = true;
        String msg = "";
        if (nome == null || nome.isEmpty()) {
            msg += "Inserisci il nome\n";
            valido = false;
        }
        if (cognome == null || cognome.isEmpty()) {
            msg += "Inserisci il cognome\n";
            valido = false;
        }
        if (appartamento == null || appartamento.isEmpty()) {
            msg += "Inserisci il numero appartamento\n";
            valido = false;
        }
        if (acqua == null || acqua.isEmpty()) {
            msg += "Inserisci la lettura del contatore acqua\n";
            valido = false;
        }
        if (gas == null || gas.isEmpty()) {
            msg += "Inserisci la lettura del contatore gas\n";
            valido = false;
        }
        if (elettricita == null || elettricita.isEmpty()) {
            msg += "Inserisci la lettura del contatore elettricità\n";
            valido = false;
        }
        setMessaggioValidazione(msg);
        return valido;
    }

    public void handleModificaInquilino(Event event) {
        Inquilino inquilinoSelezionato = tabellaInquilini.getSelectionModel().getSelectedItem();
        if (inquilinoSelezionato == null) {
            setMessaggioValidazione("Seleziona un inquilino dalla tabella per modificarlo");
            return;
        }
        GestionaleCondominio.mostraPopupModifica(inquilinoSelezionato);
        setMessaggioValidazione("");
    }

    public void handleEliminaInquilino(Event event) {
        Inquilino inquilinoSelezionato = tabellaInquilini.getSelectionModel().getSelectedItem();
        if (inquilinoSelezionato == null) {
            setMessaggioValidazione("Seleziona un inquilino dalla tabella per eliminarlo");
            return;
        }
        GestionaleCondominio.rimuoviInquilino(inquilinoSelezionato);
        setMessaggioValidazione("Inquilino eliminato.");
    }

    public void handleSalvaInquilini(Event event) {
        GestionaleCondominio.salvaInquilini();
        setMessaggioValidazione("Dati salvati su file!");
    }

    public String getMessaggioValidazione() { return messaggioValidazione.get(); }
    public void setMessaggioValidazione(String msg) { this.messaggioValidazione.set(msg); }
    public StringProperty messaggioValidazioneProperty() { return messaggioValidazione; }
}
