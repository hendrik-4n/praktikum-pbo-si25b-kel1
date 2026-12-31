package model;

public class JenisLayanan {
    private int idJenis;
    private String namaLayanan;
    private String syarat;
    private String deskripsi;

    public JenisLayanan() {
    }

    public JenisLayanan(int idJenis, String namaLayanan, String syarat, String deskripsi) {
        this.idJenis = idJenis;
        this.namaLayanan = namaLayanan;
        this.syarat = syarat;
        this.deskripsi = deskripsi;
    }

    public int getIdJenis() {
        return idJenis;
    }

    public void setIdJenis(int idJenis) {
        this.idJenis = idJenis;
    }

    public String getNamaLayanan() {
        return namaLayanan;
    }

    public void setNamaLayanan(String namaLayanan) {
        this.namaLayanan = namaLayanan;
    }

    public String getSyarat() {
        return syarat;
    }

    public void setSyarat(String syarat) {
        this.syarat = syarat;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    @Override
    public String toString() {
        return namaLayanan;
    }
}
