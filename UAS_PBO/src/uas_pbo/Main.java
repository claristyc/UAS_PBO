package uas_pbo;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {
            TierListManager manager = new TierListManager("Honkai Star Rail Tier List");
            
            // Load data saat program mulai
            manager.loadFromFile("tierlist.txt");
            
            int pilihan;
            
            do {
                System.out.println("\n===== MENU TIERLIST HSR =====");
                System.out.println("1. Tambah Data");
                System.out.println("2. Tampilkan Data");
                System.out.println("3. Cari Data");
                System.out.println("4. Ubah Tier Data");
                System.out.println("5. Cek Status Meta");
                System.out.println("6. Keluar");
                System.out.print("Pilih menu: ");
                
                pilihan = input.nextInt();
                input.nextLine(); // clear buffer
                
                switch (pilihan) {
                    
                    case 1:
                        tambahData(input, manager);
                        break;
                        
                    case 2:
                        manager.showAll();
                        break;
                        
                    case 3:
                        System.out.print("Masukkan nama karakter: ");
                        String cari = input.nextLine();
                        Character c = manager.charSearch(cari);
                        if (c != null) {
                            System.out.println(c.basicInfo());
                        } else {
                            System.out.println("Karakter tidak ditemukan.");
                        }
                        break;
                        
                    case 4:
                        System.out.print("Nama karakter: ");
                        String name = input.nextLine();
                        System.out.print("Tier baru (T0, T0_5, T1, T2, T3, T4, T5): ");
                        Tier newTier = Tier.valueOf(input.nextLine());
                        if (manager.tierUpdate(name, newTier)) {
                            System.out.println("Tier berhasil diubah.");
                        } else {
                            System.out.println("Karakter tidak ditemukan.");
                        }
                        break;
                        
                    case 5:
                        System.out.print("Masukkan nama karakter: ");
                        manager.checkCharStatus(input.nextLine());
                        break;
                        
                    case 6:
                        manager.saveToFile("tierlist.txt");
                        System.out.println("Data disimpan. Keluar dari program.");
                        break;
                        
                    default:
                        System.out.println("Pilihan tidak valid.");
                }               
            } while (pilihan != 6);
        }
    }

    // TAMBAH DATA 
    private static void tambahData(Scanner input, TierListManager manager) {

        System.out.print("Nama karakter: ");
        String nama = input.nextLine();

        System.out.print("Role (DPS / SUPPORT_DPS / AMPLIFIER / SUSTAIN): ");
        RoleType role = RoleType.valueOf(input.nextLine().trim().toUpperCase());

        System.out.print("Path: ");
        PathType path = PathType.valueOf(input.nextLine().trim().toUpperCase());

        System.out.print("Element: ");
        ElementType element = ElementType.valueOf(input.nextLine().trim().toUpperCase());

        System.out.print("Tier: ");
        Tier tier = Tier.valueOf(input.nextLine().trim().toUpperCase());

        System.out.print("Rarity: ");
        Integer rarity = Integer.valueOf(input.nextLine());

        Character chara = null;

        // Objek ditentukan saat runtime
        switch (role) {
            case DPS:
                chara = new DPSChar(nama, path, element, tier, rarity);
                break;

            case SUPPORT_DPS:
                chara = new SupDPSChar(nama, path, element, tier, rarity);
                break;

            case AMPLIFIER:
                chara = new AmplifierChar(nama, path, element, tier, rarity);
                break;

            case SUSTAIN:
                chara = new SustainChar(nama, path, element, tier, rarity);
                break;
        }

        if (chara != null) {
            manager.charAdd(chara);
            System.out.println("Data berhasil ditambahkan.");
        }
    }
}
