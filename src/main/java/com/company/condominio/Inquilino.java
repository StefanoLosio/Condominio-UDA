package com.company.condominio;

import java.io.Serializable;

public class Inquilino implements Serializable {
    private final int id;
    private final PropertySerializzabile<String> nome;
    private final PropertySerializzabile<String> cognome;
    private final PropertySerializzabile<String> appartamento;
    private final PropertySerializzabile<String> contatoreAcqua;
    private final PropertySerializzabile<String> contatoreGas;
    private final PropertySerializzabile<String> contatoreElettricita;

    public Inquilino(int id, String nome, String cognome, String appartamento,
                     String contatoreAcqua, String contatoreGas, String contatoreElettricita) {
        this.id = id;
        this.nome = new PropertySerializzabile<>(nome);
        this.cognome = new PropertySerializzabile<>(cognome);
        this.appartamento = new PropertySerializzabile<>(appartamento);
        this.contatoreAcqua = new PropertySerializzabile<>(contatoreAcqua);
        this.contatoreGas = new PropertySerializzabile<>(contatoreGas);
        this.contatoreElettricita = new PropertySerializzabile<>(contatoreElettricita);
    }

    public Inquilino(Inquilino inquilino) {
        this.id = inquilino.getId();
        this.nome = inquilino.nomeProperty();
        this.cognome = inquilino.cognomeProperty();
        this.appartamento = inquilino.appartamentoProperty();
        this.contatoreAcqua = inquilino.contatoreAcquaProperty();
        this.contatoreGas = inquilino.contatoreGasProperty();
        this.contatoreElettricita = inquilino.contatoreElettricita_Property();
    }

    public int getId() { return id; }

    public String getNome() { return nome.get(); }
    public PropertySerializzabile<String> nomeProperty() { return nome; }
    public void setNome(String nome) { this.nome.set(nome); }

    public String getCognome() { return cognome.get(); }
    public PropertySerializzabile<String> cognomeProperty() { return cognome; }
    public void setCognome(String cognome) { this.cognome.set(cognome); }

    public String getAppartamento() { return appartamento.get(); }
    public PropertySerializzabile<String> appartamentoProperty() { return appartamento; }
    public void setAppartamento(String appartamento) { this.appartamento.set(appartamento); }

    public String getContatoreAcqua() { return contatoreAcqua.get(); }
    public PropertySerializzabile<String> contatoreAcquaProperty() { return contatoreAcqua; }
    public void setContatoreAcqua(String contatoreAcqua) { this.contatoreAcqua.set(contatoreAcqua); }

    public String getContatoreGas() { return contatoreGas.get(); }
    public PropertySerializzabile<String> contatoreGasProperty() { return contatoreGas; }
    public void setContatoreGas(String contatoreGas) { this.contatoreGas.set(contatoreGas); }

    public String getContatoreElettricita() { return contatoreElettricita.get(); }
    public PropertySerializzabile<String> contatoreElettricita_Property() { return contatoreElettricita; }
    public void setContatoreElettricita(String contatoreElettricita) { this.contatoreElettricita.set(contatoreElettricita); }

    @Override
    public boolean equals(Object altro) {
        if (altro == null) return false;
        if (altro == this) return true;
        if (!(altro instanceof Inquilino)) return false;
        Inquilino altroInquilino = (Inquilino) altro;
        return altroInquilino.getId() == this.getId();
    }

    @Override
    public String toString() {
        return "Inquilino{" +
                "id=" + id +
                ", nome='" + getNome() + '\'' +
                ", cognome='" + getCognome() + '\'' +
                ", appartamento='" + getAppartamento() + '\'' +
                '}';
    }
}
