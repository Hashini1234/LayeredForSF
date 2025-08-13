package org.example.sflayered.bo.custom.impl;

import org.example.sflayered.bo.custom.GuideBO;
import org.example.sflayered.dao.DAOFactory;
import org.example.sflayered.dao.SQLUtil;
import org.example.sflayered.dao.custom.BeachLocationDao;
import org.example.sflayered.dao.custom.GuideDAO;
import org.example.sflayered.entity.Guide;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class GuideBoImpl implements GuideBO {
    GuideDAO guideDAO = (GuideDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.GUIDE);    @Override
    public ArrayList<Guide> getall() throws SQLException, ClassNotFoundException {
        return (ArrayList<Guide>) SQLUtil.executeQuery("SELECT * FROM Guide");
    }

    @Override
    public String getNextId() throws SQLException, ClassNotFoundException {
        ResultSet rs = SQLUtil.executeQuery("select guide_id from Guide order by guide_id DESC limit 1");
        char tableCharactor ='G';
        if(rs.next()){
            String lastId =rs.getString(1);
            String lastIdNumberString = lastId.substring(1);
            int lastIdNumber = Integer.parseInt(lastIdNumberString);
            int nextIdNumber = lastIdNumber + 1;
            String nextIdString =String.format("G%03d", nextIdNumber);
            return nextIdString;
        }
        return tableCharactor+"001";
    }

    @Override
    public boolean DeleteGuide(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("delete from Guide where guide_id= ? ",id);
    }

}
