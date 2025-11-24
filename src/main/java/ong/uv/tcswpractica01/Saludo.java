package ong.uv.tcswpractica01;

import java.util.logging.Level;
import java.util.logging.Logger;

public class Saludo implements Mensaje{
    @Override
    public void msg() {
        Logger.getLogger(Saludo.class.getName()).log(Level.INFO, "Hola mundo...");

    }
}
