public class PokemonNuoc extends Pokemon {
    private int apLucNuoc;

    public PokemonNuoc(String ten, int capDo, int mauToiDa, int sucTanCong) {
        super(ten, capDo, mauToiDa, sucTanCong);
        this.apLucNuoc = 30;
    }
    public int getApLucNuoc() {
        return apLucNuoc;
    }
    @Override
    public String getHe() {
        return HE_NUOC;
    }

    @Override
    public String getTenChieu() {
        return "Súng nước";
    }

    @Override
    public String layChiSoRieng() {
        return "Áp lực nước: " + apLucNuoc;
    }

    // Sát thương chung của lớp cha + phần thưởng từ áp lực nước
    @Override
    public int tinhSatThuong() {
        return super.tinhSatThuong() + apLucNuoc / 5;
    }

    @Override
    public double tinhHeSo(Pokemon doiThu) {
        if (doiThu.getHe().equals(HE_LUA)) {
            return 2.0;                      // nước dập lửa
        }
        if (doiThu.getHe().equals(HE_NUOC)) {
            return 0.5;
        }
        return super.tinhHeSo(doiThu);
    }
}
