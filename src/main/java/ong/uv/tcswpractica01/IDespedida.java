package ong.uv.tcswpractica01;

import java.util.logging.Level;
import java.util.logging.Logger;

public class IDespedida implements IMensaje{

    @Override
    public void imprimir() {
       Logger.getLogger(IDespedida.class.getName()).log(Level.INFO, "Adios mundo....");
    } 
}
