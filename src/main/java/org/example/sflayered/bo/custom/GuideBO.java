package org.example.sflayered.bo.custom;

import org.example.sflayered.bo.SuperBO;
import org.example.sflayered.entity.Guide;

import java.sql.SQLException;
import java.util.ArrayList;

public interface GuideBO extends SuperBO {
    ArrayList<Guide> getall() throws SQLException, ClassNotFoundException;

    String getNextId() throws SQLException, ClassNotFoundException;

    boolean DeleteGuide(String id) throws SQLException, ClassNotFoundException;
}
