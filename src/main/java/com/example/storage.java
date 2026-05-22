package com.example;

import java.io.*;
import java.util.*;

public class storage {
    private static final String FILE_NAME = "koltsegek.csv";


    public static List<koltseg> readAll() {
        List<koltseg> lista = new ArrayList<>();
        try (Scanner sc = new Scanner(new File(FILE_NAME))) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                if (line.isEmpty()) continue;
                String[] p = line.split(",");
                lista.add(new koltseg(Integer.parseInt(p[0]), p[1], p[2], p[3], Integer.parseInt(p[4]), p[5]));
            }
        } catch (Exception e) {
            System.err.println("Hiba a beolvasásnál: " + e.getMessage());
        }
        return lista;
    }

    public static void save(koltseg k) {
        try (FileWriter fw = new FileWriter(FILE_NAME, true);
             PrintWriter pw = new PrintWriter(fw)) {
            pw.println(k.getId() + "," + k.getChefName() + "," + k.getDatum() + "," + 
                       k.getKategoria() + "," + k.getOsszeg() + "," + k.getMegjegyzes());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}