public class Misafir {
    private String ad;
    private String soyad;
    private String telefon;

    public Misafir(String ad, String soyad, String telefon) {
        if (ad == null || ad.isBlank()) {
            throw new IllegalArgumentException("Ad bos veya null olamaz.");
        }
        if (soyad == null || soyad.isBlank()) {
            throw new IllegalArgumentException("Soyad bos veya null olamaz.");
        }

        if (telefon == null || (telefon.length() != 10 && telefon.length() != 11)) {
            throw new IllegalArgumentException("Telefon 10 veya 11 haneli olmalidir.");
        }
        for (int indeks = 0; indeks < telefon.length(); indeks++) {
            char karakter = telefon.charAt(indeks);
            if (karakter < '0' || karakter > '9') {
                throw new IllegalArgumentException("Telefon yalnizca rakamlardan olusmalidir.");
            }
        }

        this.ad = ad;
        this.soyad = soyad;
        this.telefon = telefon;
    }

    public String getAd() {
        return ad;
    }

    public String getSoyad() {
        return soyad;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        if (telefon == null || (telefon.length() != 10 && telefon.length() != 11)) {
            throw new IllegalArgumentException("Telefon 10 veya 11 haneli olmalidir.");
        }
        for (int indeks = 0; indeks < telefon.length(); indeks++) {
            char karakter = telefon.charAt(indeks);
            if (karakter < '0' || karakter > '9') {
                throw new IllegalArgumentException("Telefon yalnizca rakamlardan olusmalidir.");
            }
        }
        this.telefon = telefon;
    }

    public String tamAd() {
        return ad + " " + soyad;
    }

}
