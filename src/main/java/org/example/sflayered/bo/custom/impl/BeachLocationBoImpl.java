package org.example.sflayered.bo.custom.impl;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.example.sflayered.bo.custom.BeachLocationBO;
import org.example.sflayered.dao.DAOFactory;
import org.example.sflayered.dao.SQLUtil;
import org.example.sflayered.dao.custom.BeachLocationDao;
import org.example.sflayered.entity.BeachLocation;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class BeachLocationBoImpl implements BeachLocationBO {
    BeachLocationDao beachLocationDao = (BeachLocationDao) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.BEACH_LOCATION);
    @Override
    public ObservableList<String> getAllMonth() throws SQLException, ClassNotFoundException {
        return FXCollections.observableArrayList(
                "January", "February"
        );    }

    @Override
    public ObservableList<String> getAllSeson() throws SQLException, ClassNotFoundException {
        return FXCollections.observableArrayList(
                "January", "February"
        );    }

    @Override
    public ArrayList<BeachLocation> getall() throws SQLException, ClassNotFoundException {
        ResultSet rs = SQLUtil.executeQuery("select beach_id from Beach_Location");
        ObservableList list = FXCollections.observableArrayList();

        while (rs.next()) {
            list.add(rs.getString("beach_id"));

        }
        return (ArrayList<BeachLocation>) list;    }

    @Override
    public boolean DeleteBeachLocation(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("DELETE FROM BeachLocation WHERE id=?", id);
    }

    @Override
    public boolean SaveBeachLocation(BeachLocation beachLocation) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("insert into Beach_Location values(?,?,?,?)", beachLocation.getBeachId(), beachLocation.getName(), beachLocation.getPeakSeason(), beachLocation.getMonth());

    }

    @Override
    public boolean UpdateBeachLocation(BeachLocation beachLocation) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate(
                "UPDATE Beach_Location SET name = ?, peak_season = ?, month = ? WHERE beach_id = ?",
                beachLocation.getName(),
                beachLocation.getPeakSeason(),
                beachLocation.getMonth(),
                beachLocation.getBeachId()
        );
}

    @Override
    public String getNextId() throws SQLException, ClassNotFoundException {
        ResultSet rs = SQLUtil.executeQuery("SELECT beach_id FROM Beach_Location ORDER BY beach_id DESC LIMIT 1");
        char tableCharactor = 'B';
        if (rs.next()) {
            String lastId = rs.getString(1);
            String lastIdNumberString = lastId.substring(1);
            int lastIdNumber = Integer.parseInt(lastIdNumberString);
            int nextIdNumber = lastIdNumber + 1;
            return String.format(tableCharactor + "%03d", nextIdNumber);
        }
        return tableCharactor + "001";
    }
    }

