package org.example.sflayered.dao.custom.impl;

import javafx.collections.FXCollections;
import org.example.sflayered.dao.SQLUtil;
import org.example.sflayered.dao.custom.BeachLocationDao;
import org.example.sflayered.entity.BeachLocation;
import org.example.sflayered.entity.Guide;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class BeachLocationDaoImpl implements BeachLocationDao {
    @Override
    public ArrayList<Guide> getAll() throws SQLException, ClassNotFoundException {
        return FXCollections.observableArrayList(
                "January", "February"
        );
    }

    @Override
    public boolean save(BeachLocation beachLocation) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("insert into Beach_Location values(?,?,?,?)", beachLocation.getBeachId(), beachLocation.getName(), beachLocation.getPeakSeason(), beachLocation.getMonth());
    }

    @Override
    public boolean update(BeachLocation beachLocation) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate(
                "UPDATE Beach_Location SET name = ?, peak_season = ?, month = ? WHERE beach_id = ?",
                beachLocation.getName(),
                beachLocation.getPeakSeason(),
                beachLocation.getMonth(),
                beachLocation.getBeachId()
        );
    }

    @Override
    public boolean exist(String id) throws SQLException, ClassNotFoundException {
        return false;
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("delete from Beach_Location where beach_id= ? ", id);
    }

    @Override
    public String generateNewId() throws SQLException, ClassNotFoundException {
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


    @Override
    public BeachLocation search(String id) throws SQLException, ClassNotFoundException {
        return null;
    }
}
