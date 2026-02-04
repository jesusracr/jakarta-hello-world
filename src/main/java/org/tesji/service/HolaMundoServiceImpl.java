package org.tesji.service;

import org.tesji.dao.HolaMundoDAO;

public class HolaMundoServiceImpl implements HelloWorldService {

    private HolaMundoDAO dao = new HolaMundoDAO();

    @Override
    public String guardarSaludo(String name, String email) {
        
        boolean ok = dao.guardarSaludo(name, email);

        if (ok) {
            return "Guardado correctamente";
        } else {
            return "Error al guardar";
        }
    }
}
