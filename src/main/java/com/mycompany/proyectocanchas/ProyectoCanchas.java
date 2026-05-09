/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyectocanchas;

/**
 *
 * @author samue
 */

import controlador.ControladorCancha;
import modelo.CanchaDAO;
import vista.VistaCancha;

public class ProyectoCanchas {

    public static void main(String[] args) {

        VistaCancha vista =
                new VistaCancha();

        CanchaDAO dao =
                new CanchaDAO();

        ControladorCancha controlador =
                new ControladorCancha(
                        vista,
                        dao
                );

        controlador.iniciar();
    }
}
