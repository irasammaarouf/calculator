package com.samira.calculator;

public class Personnage {
    private Orientation orientation = Orientation.NORD;

    public Orientation tourner(int fois) {
        Orientation[] cycle = Orientation.values(); //cycle contient NORD, EST, SUD, OUEST
        int positionActuel = orientation.ordinal(); // Nord 0 Est 1 Sud 2 Ouest 3
        int nouveauPosition = (positionActuel + fois )%4 ;
        if(nouveauPosition < 0){
            nouveauPosition +=4 ; //si on a les valeurs négatives
        }
        orientation = cycle[nouveauPosition] ;
        return orientation;
    }
    public Orientation getOrientation() {
        return orientation;
    }
}
