package org.example.sflayered.bo.custom;


import org.example.sflayered.bo.SuperBO;
import org.example.sflayered.bo.custom.impl.BeachLocationBoImpl;
import org.example.sflayered.bo.custom.impl.GuideBoImpl;


public class BOFactory {
    private static BOFactory boFactory;
    private BOFactory() {}
    public static BOFactory getInstance() {
        return ((boFactory) == null) ?new BOFactory():boFactory;
    }
    public enum BOTypes {
       BEACH_LOCATION,GUIDE




    }
    public SuperBO getBO(BOTypes boType) {
        switch(boType){
            case BEACH_LOCATION:
                return new BeachLocationBoImpl();
            case GUIDE:
                return new GuideBoImpl();
            default:
                return null;
        }


    }
}