package com.company.condominio;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

public class ModificaInquilinoController {
    private Inquilino inquilino;
    private StringProperty messaggioValidazione = new SimpleStringProperty();

    @FXML private TextField campoNome;
    @FXML private TextField campoCognome;
    @FXML private TextField campoAppartamento;
    @FXML private TextField campoContatoreAcqua;
    @FXML private TextField campoContatoreGas;
    @FXML private TextField campoContatoreElettricita;

    @FXML
    public void initialize() {
    }

    public void handleSalvaModifiche(MouseEvent mouseEvent) {
        String nome = campoNome.textProperty().get();
        String cognome = campoCognome.textProperty().get();
        String appartamento = campoAppartamento.textProperty().get();
        String acqua = campoContatoreAcqua.textProperty().get();
        String gas = campoContatoreGas.textProperty().get();
        String elettricita = campoContatoreElettricita.textProperty().get();

        if (validaForm(nome, cognome, appartamento, acqua, gas, elettricita)) {
            inquilino.setNome(nome);
            inquilino.setCognome(cognome);
            inquilino.setAppartamento(appartamento);
            inquilino.setContatoreAcqua(acqua);
            inquilino.setContatoreGas(gas);
            inquilino.setContatoreElettricita(elettricita);
            GestionaleCondominio.modificaInquilino(inquilino);
            setMessaggioValidazione("Modifiche salvate con successo!");
        }
    }

    private boolean validaForm(String nome, String cognome, String appartamento,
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

    public void setInquilino(Inquilino inquilino) {
        this.inquilino = inquilino;
        campoNome.textProperty().setValue(inquilino.getNome());
        campoCognome.textProperty().set(inquilino.getCognome());
        campoAppartamento.textProperty().set(inquilino.getAppartamento());
        campoContatoreAcqua.textProperty().set(inquilino.getContatoreAcqua());
        campoContatoreGas.textProperty().set(inquilino.getContatoreGas());
        campoContatoreElettricita.textProperty().set(inquilino.getContatoreElettricita());
        setMessaggioValidazione("");
    }

    public String getMessaggioValidazione() { return messaggioValidazione.get(); }
    public StringProperty messaggioValidazioneProperty() { return messaggioValidazione; }
    public void setMessaggioValidazione(String messaggioValidazione) {
        this.messaggioValidazione.set(messaggioValidazione);
    }
}
