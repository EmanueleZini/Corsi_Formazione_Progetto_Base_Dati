package service;


import java.sql.*;
import java.util.*;

import corsiFormazioneDAO.AziendaFruitriceDAO;

public class AziendaFruitriceService {

    private AziendaFruitriceDAO aziendaFruitriceDAO;

    public AziendaFruitriceService() {
        this.aziendaFruitriceDAO = new AziendaFruitriceDAO();
    }

    //Stampa una classifica delle aziende fruitrici sulla base del numero di servizi che ha richiesto
    public List<Map<String, Object>> getClassificaAziende() {
        List<Map<String, Object>> classifica = new ArrayList<>();
        try {
            classifica = aziendaFruitriceDAO.getClassificaAziende();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return classifica;
    }
}
