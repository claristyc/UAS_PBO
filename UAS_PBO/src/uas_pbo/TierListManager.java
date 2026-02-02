package uas_pbo;

import java.util.ArrayList;
import java.io.*;
import java.util.Comparator;

public class TierListManager {

    private ArrayList<Character> charList;
    private String namaTierList;
    private Integer totalData; 

    public TierListManager(String namaTierList) {
        this.namaTierList = namaTierList;
        this.charList = new ArrayList<>();
        this.totalData = 0;
    }

    // MENAMBAHKAN DATA
    public void charAdd(Character chara) {
        charList.add(chara);
        totalData++;
    }

    // MENAMPILKAN SEMUA DATA
    public void showAll() {
        if (charList.isEmpty()) {
            System.out.println("Tier list masih kosong.");
            return;
        }

        // Sort dari tier tertinggi (T0) ke terendah (T5)
        charList.sort(Comparator.comparingInt(c -> c.getTier().ordinal()));

        System.out.println("=== " + namaTierList + " ===");

        int index = 1;
        for (Character c : charList) {
            System.out.println(index + ". " + c.basicInfo());
            index++;
        }
    }


    // MENCARI DATA BERDASARKAN NAMA
    public Character charSearch(String nama) {
        for (Character c : charList) {
            if (c.getName().equalsIgnoreCase(nama)) {
                return c;
            }
        }
        return null;
    }

    // UPDATE TIER KARAKTER
    public boolean tierUpdate(String name, Tier newTier) {
        Character c = charSearch(name);
        if (c != null) {
            c.updateTier(newTier); // polymorphism via interface
            return true;
        }
        return false;
    }

    // CEK STATUS META SEBUAH KARAKTER
    public void checkCharStatus(String name) {
        Character c = charSearch(name);
        if (c == null) {
            System.out.println("Karakter tidak ditemukan.");
            return;
        }

        System.out.println("Nama  : " + c.getName());
        System.out.println("Role  : " + c.getRole());
        System.out.println("Tier  : " + c.getTier());
        System.out.println("Meta? : " + (c.isMeta() ? "YA" : "TIDAK"));
        System.out.println("Status: " + c.checkMetaStatus());
    }

    // GETTER
    public Integer getTotalData() {
        return totalData;
    }
    
    // FILE HANDLER
    public void saveToFile(String filename) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (Character c : charList) {
                bw.write(c.toDataString());
                bw.newLine();
            }
            System.out.println("Data berhasil disimpan.");
        } catch (IOException e) {
            System.out.println("Gagal menyimpan data.");
        }
    }
    
    public void loadFromFile(String filename) {
        charList.clear();
        totalData = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(";");

                String tipe = data[0];
                String nama = data[1];
                PathType path = PathType.valueOf(data[3]);
                ElementType element = ElementType.valueOf(data[4]);
                Tier tier = Tier.valueOf(data[5]);
                Integer rarity = Integer.valueOf(data[6]);

                Character c = null;

                switch (tipe) {
                    case "DPSChar":
                        c = new DPSChar(nama, path, element, tier, rarity);
                        break;
                    case "SupportDPSChar":
                        c = new SupDPSChar(nama, path, element, tier, rarity);
                        break;
                    case "AmplifierChar":
                        c = new AmplifierChar(nama, path, element, tier, rarity);
                        break;
                    case "SustainChar":
                        c = new SustainChar(nama, path, element, tier, rarity);
                        break;
                }

                if (c != null) {
                    charList.add(c);
                    totalData++;
                }
            }

            System.out.println("Data berhasil dimuat.");

        } catch (IOException e) {
            System.out.println("File tidak ditemukan atau gagal dibaca.");
        }
    }


}
