public class Main {
    public static void main(String[] args) {
        System.out.println("BPR217 Ödev 1 | Mehmetcan Sütsatan | 250053429");

        Oda ciftKisilikOda = new Oda(101, "Çift", 2, 1000.0);
        Oda tekKisilikOda = new Oda(102, "Tek", 1, 500.0);
        Oda aileOdasi = new Oda(103, "Aile", 4, 1500.0);

        Misafir ahmetSaydam = new Misafir("Ahmet", "Saydam", "0541214563");
        Misafir ayseYilmaz = new Misafir("Ayse", "Yilmaz", "05321234567");

        Rezervasyon kisaKonaklama = new Rezervasyon(ahmetSaydam, ciftKisilikOda, 2, 3);
        Rezervasyon uzunKonaklama = new Rezervasyon(ayseYilmaz, ciftKisilikOda, 1, 7);
        Rezervasyon aileKonaklama = new Rezervasyon(ahmetSaydam, aileOdasi, 3, 5);

        System.out.println("Fiyat guncellemesinden once:");
        System.out.println(kisaKonaklama.toplamUcret());
        System.out.println(uzunKonaklama.toplamUcret());

        ciftKisilikOda.fiyatGuncelle(10);

        System.out.println("Fiyat guncellemesinden sonra:");
        System.out.println(kisaKonaklama.toplamUcret());
        System.out.println(uzunKonaklama.toplamUcret());

        ciftKisilikOda.bilgiYazdir();
        tekKisilikOda.bilgiYazdir();
        aileOdasi.bilgiYazdir();
        aileKonaklama.ozetYazdir();
//geçersiz girşi örnekleri :)
        // Bilerek gecersiz: telefon 12 haneli.
        // Misafir gecersizMisafir = new Misafir("Ali", "Veli", "123456789012");
        // Bilerek gecersiz: tek kisilik odanin kapasitesi asiliyor.
        // Rezervasyon kapasiteAsimi = new Rezervasyon(ahmetSaydam, tekKisilikOda, 2, 1);
    }
}
