package com.example.kekas;

import java.util.ArrayList;

public class Arraysito {
    ArrayList<Clasesita> kekas = new ArrayList<Clasesita>();

    public void agregar (Clasesita objetito){
        kekas.add(objetito);
    }

    public ArrayList<Clasesita> regresar() {
        return kekas;
    }

}
