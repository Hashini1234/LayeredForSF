package org.example.sflayered.dao.custom.impl;

import org.example.sflayered.dao.SQLUtil;
import org.example.sflayered.dao.custom.GuideDAO;
import org.example.sflayered.entity.Guide;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class GuideDaoImpl implements GuideDAO {
    @Override
    public ArrayList<Guide> getAll() throws SQLException, ClassNotFoundException {
        ResultSet rs = SQLUtil.executeQuery("select * from Guide");
        ArrayList<Guide> guides = new ArrayList<>();
        while (rs.next()) {
            Guide guide = new Guide(
                    rs.getString(1),
                    rs.getString(2),
                    rs.getString(3),
                    rs.getString(4),
                    rs.getDouble(5),
                    rs.getString(6)

            );
            guides.add(guide);
        }
        return guides;
    }

    @Override
    public boolean save(Guide guide) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("insert into Guide (guide_id,name,contact_details,experience_level,pay_for) values(?,?,?,?,?)", guide.getGuideId(),guide.getName(),guide.getContactDetails(),guide.getExperienceLevel(),guide.getPayFor());

    }

    @Override
    public boolean update(Guide guide) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("insert into Guide (guide_id,name,contact_details,experience_level,pay_for) values(?,?,?,?,?)", guide.getGuideId(),guide.getName(),guide.getContactDetails(),guide.getExperienceLevel(),guide.getPayFor());

    }

    @Override
    public boolean exist(String id) throws SQLException, ClassNotFoundException {
        return false;
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("delete from Guide where guide_id= ? ",id);

    }

    @Override
    public String generateNewId() throws SQLException, ClassNotFoundException {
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
    public Guide search(String id) throws SQLException, ClassNotFoundException {
        return null;
    }
}
