package top.liuxunzhuo.books.Entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.util.Arrays;
import java.util.List;
import org.junit.Test;

public class EntityCharacterizationTest {

    @Test
    public void bookSettersTrimStrings() {
        Book b = new Book();
        b.setBookName("  name ");
        b.setAuthor(" a ");
        b.setPicUrl(" p ");
        b.setBookDesc(" d ");
        b.setBookStatus(" s ");
        assertEquals("name", b.getBookName());
        assertEquals("a", b.getAuthor());
        assertEquals("p", b.getPicUrl());
        assertEquals("d", b.getBookDesc());
        assertEquals("s", b.getBookStatus());
        b.setBookName(null);
        assertNull(b.getBookName());
    }

    @Test
    public void bookPlainProperties() {
        Book b = new Book();
        b.setId(1L);
        b.setCatid(2);
        b.setScore(3.5f);
        b.setVisitCount(9L);
        b.setSoftCat(4);
        b.setSoftTag("t");
        assertEquals(Long.valueOf(1), b.getId());
        assertEquals(Integer.valueOf(2), b.getCatid());
        assertEquals(Float.valueOf(3.5f), b.getScore());
        assertEquals(Long.valueOf(9), b.getVisitCount());
        assertEquals(Integer.valueOf(4), b.getSoftCat());
        assertEquals("t", b.getSoftTag());
    }

    @Test
    public void bookUpdateTimeParsedFromString() {
        Book b = new Book();
        assertNull(b.getUpdateTime());
        b.setUpdateTimeStr("1970-01-01 00:00:00");
        // same default zone is used for parse and format, so the round trip is stable
        assertEquals("1970-01-01 00:00:00",
                new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(b.getUpdateTime()));
    }

    @Test
    public void bookUpdateTimeInvalidStringKeepsPreviousValue() {
        Book b = new Book();
        java.util.Date d = new java.util.Date(0L);
        b.setUpdateTime(d);
        b.setUpdateTimeStr("garbage");
        assertSame(d, b.getUpdateTime());
    }

    @Test
    public void categoryTrimsStrings() {
        Category c = new Category();
        c.setName(" n ");
        c.setGetUrl(" g ");
        c.setReqUrl(" r ");
        c.setId(1);
        c.setSort((byte) 2);
        assertEquals("n", c.getName());
        assertEquals("g", c.getGetUrl());
        assertEquals("r", c.getReqUrl());
        assertEquals(Integer.valueOf(1), c.getId());
        assertEquals(Byte.valueOf((byte) 2), c.getSort());
    }

    @Test
    public void bookExampleBasics() {
        BookExample e = new BookExample();
        assertTrue(e.getOredCriteria().isEmpty());
        assertFalse(e.isDistinct());
        e.setDistinct(true);
        e.setOrderByClause("id desc");
        assertTrue(e.isDistinct());
        assertEquals("id desc", e.getOrderByClause());

        BookExample.Criteria c1 = e.createCriteria();
        BookExample.Criteria c2 = e.createCriteria();
        assertEquals(1, e.getOredCriteria().size());
        assertFalse(c1.isValid());
        assertFalse(c1 == c2);
        e.or();
        assertEquals(2, e.getOredCriteria().size());
        e.clear();
        assertTrue(e.getOredCriteria().isEmpty());
        assertFalse(e.isDistinct());
        assertNull(e.getOrderByClause());
    }

    @Test
    public void bookExampleCriterionKinds() {
        BookExample.Criteria c = new BookExample().createCriteria();
        c.andIdIsNull()
                .andIdEqualTo(5L)
                .andBookNameLike("%x%")
                .andAuthorIn(Arrays.asList("a", "b"))
                .andScoreBetween(1f, 2f);
        List<BookExample.Criterion> list = c.getAllCriteria();
        assertEquals(5, list.size());
        assertTrue(c.isValid());

        assertEquals("id is null", list.get(0).getCondition());
        assertTrue(list.get(0).isNoValue());

        assertEquals("id =", list.get(1).getCondition());
        assertTrue(list.get(1).isSingleValue());
        assertEquals((Object) 5L, list.get(1).getValue());

        assertEquals("%x%", list.get(2).getValue());

        assertTrue(list.get(3).isListValue());
        assertFalse(list.get(3).isSingleValue());

        assertTrue(list.get(4).isBetweenValue());
        assertEquals((Object) 1f, list.get(4).getValue());
        assertEquals((Object) 2f, list.get(4).getSecondValue());
        assertNull(list.get(4).getTypeHandler());
    }

    @Test
    public void bookExampleNullValuesRejected() {
        BookExample.Criteria c = new BookExample().createCriteria();
        try {
            c.andIdEqualTo(null);
            fail();
        } catch (RuntimeException ex) {
            assertEquals("Value for id cannot be null", ex.getMessage());
        }
        try {
            c.andScoreBetween(1f, null);
            fail();
        } catch (RuntimeException ex) {
            assertEquals("Between values for score cannot be null", ex.getMessage());
        }
    }
}
