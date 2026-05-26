package com.company.condominio;

import java.io.*;
import javafx.beans.property.SimpleObjectProperty;

public class PropertySerializzabile<T> extends SimpleObjectProperty<T> implements Serializable {
    //Costruttori che si rifanno a quelli della classe base
    public PropertySerializzabile() {
        super();
    }
    public PropertySerializzabile(T obj) {
        super(obj);
    }
    //Ridefinizione del metodo di serializzazione
    private void writeObject(ObjectOutputStream s) throws IOException {
        s.defaultWriteObject();
        s.writeObject(this.get());
    }
    //Ridefinizione del metodo di deserializzazione
    private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException {
        ois.defaultReadObject();
        set((T) ois.readObject());
    }
}
