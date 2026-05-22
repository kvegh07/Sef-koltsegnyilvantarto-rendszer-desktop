package com.example;

public class koltseg {
    private int id;
    private String chefName;
    private String datum;
    private String kategoria;
    private int osszeg;
    private String megjegyzes;

    public koltseg(int id, String chefName, String datum, String kategoria, int osszeg, String megjegyzes) {
        this.id = id;
        this.chefName = chefName;
        this.datum = datum;
        this.kategoria = kategoria;
        this.osszeg = osszeg;
        this.megjegyzes = megjegyzes;
    }

    public int getId() { return id; }
    public String getChefName() { return chefName; }
    public String getDatum() { return datum; }
    public String getKategoria() { return kategoria; }
    public int getOsszeg() { return osszeg; }
    public String getMegjegyzes() { return megjegyzes; }
}