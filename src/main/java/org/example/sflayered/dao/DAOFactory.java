package org.example.sflayered.dao;


import org.example.sflayered.dao.custom.impl.BeachLocationDaoImpl;
import org.example.sflayered.dao.custom.impl.GuideDaoImpl;

public class DAOFactory {
    private static DAOFactory daoFactory;
    private DAOFactory() {}
    public static DAOFactory getInstance() {
        return (daoFactory==null)?new DAOFactory():daoFactory;
    }
    public enum DAOTypes {
        BEACH_LOCATION,GUIDE

    }
    public SuperDAO getDAO(DAOTypes daoType) {
        switch(daoType){
case BEACH_LOCATION:
            return new BeachLocationDaoImpl();
            case GUIDE:
                return new GuideDaoImpl();
            default:
                return null;
        }
    }
}
