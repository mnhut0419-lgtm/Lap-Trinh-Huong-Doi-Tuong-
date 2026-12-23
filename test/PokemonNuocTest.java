import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PokemonNuocTest {
    private PokemonNuoc squirtle;

    @BeforeEach
    void setUp() {
        squirtle = new PokemonNuoc("Squirtle", 10, 200, 20, 60);
    }

    @Test
    @DisplayName("PokemonNuoc la lop con truc tiep cua Pokemon")
    void laLopConCuaPokemon() {
        assertEquals(Pokemon.class, PokemonNuoc.class.getSuperclass());
    }

    @Test
    @DisplayName("Getter ke thua va getter rieng deu dung")
    void getterKeThuaVaRieng() {
        assertEquals("Squirtle", squirtle.getTen());    // kế thừa
        assertEquals(200, squirtle.getMau());           // kế thừa
        assertEquals(60, squirtle.getApLucNuoc());      // riêng
    }

    @Test
    @DisplayName("Constructor chi co ten: ap luc nuoc mac dinh 30")
    void constructorNapChong() {
        PokemonNuoc psyduck = new PokemonNuoc("Psyduck");
        assertEquals(5, psyduck.getCapDo());
        assertEquals(30, psyduck.getApLucNuoc());
    }

    @Test
    @DisplayName("tinhSatThuong ghi de: (20 + 10) + 60/5 = 42")
    void tinhSatThuongGhiDe() {
        assertEquals(42, squirtle.tinhSatThuong());
    }

    @Test
    @DisplayName("He so: Lua 2.0, Nuoc 0.5, Dien 1.0")
    void tinhHeSoGhiDe() {
        assertEquals(2.0, squirtle.tinhHeSo(new PokemonLua("A")), 0.001);
        assertEquals(0.5, squirtle.tinhHeSo(new PokemonNuoc("B")), 0.001);
        assertEquals(1.0, squirtle.tinhHeSo(new PokemonDien("C")), 0.001);
    }

    @Test
    @DisplayName("Bien kieu lop cha van goi phuong thuc cua lop con")
    void goiQuaBienLopCha() {
        Pokemon p = squirtle;
        assertEquals(Pokemon.HE_NUOC, p.getHe());
        assertEquals(42, p.tinhSatThuong());
        PokemonLua charmander = new PokemonLua("Charmander", 10, 180, 26, 800);
        assertEquals(84, p.tanCong(charmander));        // 42 x 2.0
    }
}
