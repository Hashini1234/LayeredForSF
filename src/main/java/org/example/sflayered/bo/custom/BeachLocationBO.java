package org.example.sflayered.bo.custom;

import javafx.collections.ObservableList;
import org.example.sflayered.bo.SuperBO;
import org.example.sflayered.entity.BeachLocation;

import java.sql.SQLException;
import java.util.ArrayList;

public interface BeachLocationBO extends SuperBO {
    ObservableList<String> getAllMonth() throws SQLException, ClassNotFoundException;

    ObservableList<String> getAllSeson() throws SQLException, ClassNotFoundException;

    ArrayList<BeachLocation> getall() throws SQLException, ClassNotFoundException;

    boolean DeleteBeachLocation(String id) throws SQLException, ClassNotFoundException;

    boolean SaveBeachLocation(BeachLocation beachLocation) throws SQLException, ClassNotFoundException;

    boolean UpdateBeachLocation(BeachLocation beachLocation) throws SQLException, ClassNotFoundException;

    String getNextId() throws SQLException, ClassNotFoundException;
}
