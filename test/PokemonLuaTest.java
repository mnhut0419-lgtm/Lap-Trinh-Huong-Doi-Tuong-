import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PokemonLuaTest {
    private PokemonLua charmander;

    @BeforeEach
    void setUp() {
        charmander = new PokemonLua("Charmander", 10, 180, 26, 800);
    }

    @Test
    @DisplayName("PokemonLua la lop con truc tiep cua Pokemon")
    void laLopConCuaPokemon() {
        assertEquals(Pokemon.class, PokemonLua.class.getSuperclass());
        assertEquals(Pokemon.HE_LUA, charmander.getHe());
    }

    @Test
    @DisplayName("Du mau: (26 + 10) + 800/50 = 52")
    void satThuongKhiDuMau() {
        assertEquals(52, charmander.tinhSatThuong());
    }

    @Test
    @DisplayName("Noi gian khi con duoi mot nua mau")
    void satThuongKhiNoiGian() {
        charmander.nhanSatThuong(90);
        assertEquals(52, charmander.tinhSatThuong());
        charmander.nhanSatThuong(1);
        assertEquals(78, charmander.tinhSatThuong());
    }

    @Test
    @DisplayName("He so: Nuoc 0.5, Lua 0.5, Dien 1.0")
    void tinhHeSoGhiDe() {
        assertEquals(0.5, charmander.tinhHeSo(new PokemonNuoc("A")), 0.001);
        assertEquals(0.5, charmander.tinhHeSo(new PokemonLua("B")), 0.001);
        assertEquals(1.0, charmander.tinhHeSo(new PokemonDien("C")), 0.001);
    }
}