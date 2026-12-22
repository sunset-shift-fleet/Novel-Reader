package top.liuxunzhuo.books.common.utils;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class UtilsCharacterizationTest {

    @Test
    public void catUtilNumbers() {
        assertEquals(2, CatUtil.getCatNum("Life"));
        assertEquals(3, CatUtil.getCatNum("City"));
        assertEquals(4, CatUtil.getCatNum("History"));
        assertEquals(5, CatUtil.getCatNum("Scary"));
        assertEquals(6, CatUtil.getCatNum("Game"));
        assertEquals(7, CatUtil.getCatNum("Soft"));
        assertEquals(1, CatUtil.getCatNum("Fantasy"));
        assertEquals(1, CatUtil.getCatNum("unknown"));
    }

    @Test
    public void catUtilNames() {
        String[] names = {"Fantasy", "Life", "City", "History", "Scary", "Game", "Soft", "Adventure", "Funny"};
        for (int i = 0; i < names.length; i++) {
            assertEquals(names[i], CatUtil.getCatNameById(i + 1));
        }
        assertEquals("Other", CatUtil.getCatNameById(0));
        assertEquals("Other", CatUtil.getCatNameById(10));
    }

    @Test
    public void md5Encode() {
        assertEquals("900150983cd24fb0d6963f7d28e17f72", MD5Util.MD5Encode("abc", "UTF-8"));
        assertEquals("900150983cd24fb0d6963f7d28e17f72", MD5Util.MD5Encode("abc", null));
        assertEquals("900150983cd24fb0d6963f7d28e17f72", MD5Util.MD5Encode("abc", ""));
        assertEquals("d41d8cd98f00b204e9800998ecf8427e", MD5Util.MD5Encode("", "UTF-8"));
    }

    @Test
    public void md5BadCharsetSwallowedReturnsOriginal() {
        assertEquals("abc", MD5Util.MD5Encode("abc", "no-such-charset"));
    }

    @Test
    public void md5NullInputReturnsNull() {
        assertNull(MD5Util.MD5Encode(null, "UTF-8"));
    }

    @Test
    public void uuidFromString() {
        assertEquals("aaaaaaaa", UUIDUtils.getUUID8("00000000-0000-0000-0000-000000000000"));
        assertEquals("aaaaaaaaaaaaaaaa", UUIDUtils.getUUID16("00000000-0000-0000-0000-000000000000"));
    }

    @Test
    public void uuidFromBytesIsStable() {
        byte[] b = "abc".getBytes(java.nio.charset.StandardCharsets.UTF_8);
        assertEquals(UUIDUtils.getUUID8(b), UUIDUtils.getUUID8(b));
        assertEquals(8, UUIDUtils.getUUID8(b).length());
        assertEquals(16, UUIDUtils.getUUID16(b).length());
    }

    @Test
    public void uuidRandomLengths() {
        assertEquals(8, UUIDUtils.getUUID8().length());
        assertEquals(16, UUIDUtils.getUUID16().length());
        assertEquals(32, UUIDUtils.getUUID32().length());
        assertEquals(62, UUIDUtils.CHARS.length);
    }

    @Test
    public void numberParse() {
        assertEquals(578, NumberUtil.solve("五百七十八"));
        assertEquals(10, NumberUtil.solve("十"));
        assertEquals(15, NumberUtil.solve("十五"));
        assertEquals(3786, NumberUtil.solve("三千七百八十六"));
        assertEquals(10001, NumberUtil.solve("一万零一"));
        assertEquals(0, NumberUtil.solve("abc"));
        assertEquals(0, NumberUtil.solve(""));
    }

    @Test
    public void numberFormat() {
        assertEquals("", NumberUtil.solve(0));
        assertEquals("五", NumberUtil.solve(5));
        assertEquals("一十", NumberUtil.solve(10));
        assertEquals("二十三", NumberUtil.solve(23));
        assertEquals("五百零五", NumberUtil.solve(505));
        assertEquals("三千七百八十六", NumberUtil.solve(3786));
    }

    @Test
    public void randomValueShapes() {
        assertEquals(3, RandomValueUtil.getNum(3, 3));
        assertTrue(RandomValueUtil.getEmail(4, 4).matches("[0-9]{4}@[0-9a-z.]+"));
        assertTrue(RandomValueUtil.getTelephone().matches("[0-9]{11}"));
        assertTrue(RandomValueUtil.getLandline().matches("[0-9]{11}"));
        assertTrue(RandomValueUtil.getEmail().contains("@"));
        String name = RandomValueUtil.getChineseName();
        assertNotNull(name);
        assertTrue(name.length() >= 2 && name.length() <= 3);
    }
}
