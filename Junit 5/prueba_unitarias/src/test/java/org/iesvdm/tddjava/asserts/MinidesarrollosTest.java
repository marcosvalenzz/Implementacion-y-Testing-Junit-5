package org.iesvdm.tddjava.asserts;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.asserts.Minidesarrollos;

public class MinidesarrollosTest {

    @Test
    void shouldCountMultipleOccurrences() {
        assertEquals(3, Minidesarrollos.countDigitOccurrences(1223342, 2));
    }

    @Test
    void shouldCountAllDigitsSame() {
        assertEquals(5, Minidesarrollos.countDigitOccurrences(55555, 5));
    }

    @Test
    void shouldReturnZeroWhenDigitNotPresent() {
        assertEquals(0, Minidesarrollos.countDigitOccurrences(9876, 1));
    }

    @Test
    void singleDigitMatch() {
        assertEquals(1, Minidesarrollos.countDigitOccurrences(7, 7));
    }

    @Test
    void singleDigitNoMatch() {
        assertEquals(0, Minidesarrollos.countDigitOccurrences(7, 3));
    }

    @Test
    void shouldWorkWithNegativeNumbers() {
        assertEquals(2, Minidesarrollos.countDigitOccurrences(-1222, 2));
    }

    @Test
    void shouldHandleZeroNumber() {
        assertEquals(1, Minidesarrollos.countDigitOccurrences(0, 0));
    }

    @Test
    void shouldThrowExceptionForInvalidDigit() {
        assertThrows(IllegalArgumentException.class, () ->
                Minidesarrollos.countDigitOccurrences(1234, 12));
    }

    @Test
    void firstIndexOfTTest() {
        int index=-1;

        index=Minidesarrollos.firstIndexOf(new int[]{1,2,3,4}, 1);
        assertEquals(0, index); 
        index=Minidesarrollos.firstIndexOf(new int[]{1,2,3,4}, 3);
        assertEquals(2, index);
        index=Minidesarrollos.firstIndexOf(new int[]{1,2,3,4}, 2);
        assertEquals(1, index);
        
        //array vacio
        index=Minidesarrollos.firstIndexOf(new int[]{}, 1);
        assertEquals(-1, index);

        //valor no presente
        index=Minidesarrollos.firstIndexOf(new int[]{1,2,3,4}, 5);
        assertEquals(-1, index);
        
    }

     @Test
    void lastIndexOfTest() {
        int index = -1;

        index = Minidesarrollos.lastIndexOf(new int[]{4,7,9,7}, 7);
        assertEquals(3, index);

        index = Minidesarrollos.lastIndexOf(new int[]{1,2,3}, 8);
        assertEquals(-1, index);

        index = Minidesarrollos.lastIndexOf(new int[]{5}, 5);
        assertEquals(0, index);

        // valor repetido
        index = Minidesarrollos.lastIndexOf(new int[]{1,2,2,2}, 2);
        assertEquals(3, index);

        // array vacío
        index = Minidesarrollos.lastIndexOf(new int[]{}, 1);
        assertEquals(-1, index);
    }

    @Test
    void reverseCopyTest() {
        int[] result;

        result = Minidesarrollos.reverseCopy(new int[]{1,2,3,4});
        assertArrayEquals(new int[]{4,3,2,1}, result);

        result = Minidesarrollos.reverseCopy(new int[]{7});
        assertArrayEquals(new int[]{7}, result);

        result = Minidesarrollos.reverseCopy(new int[]{});
        assertArrayEquals(new int[]{}, result);

        int[] original = {1,2,3};
        result = Minidesarrollos.reverseCopy(original);
        assertArrayEquals(new int[]{1,2,3}, original);
    }

    @Test
    void sumGreaterThanTest() {
        int sum;

        sum = Minidesarrollos.sumGreaterThan(new int[]{1,5,3,8}, 4);
        assertEquals(13, sum);

        sum = Minidesarrollos.sumGreaterThan(new int[]{1,2,3}, 10);
        assertEquals(0, sum);

        sum = Minidesarrollos.sumGreaterThan(new int[]{}, 3);
        assertEquals(0, sum);

        sum = Minidesarrollos.sumGreaterThan(new int[]{5,6,7}, 1);
        assertEquals(18, sum);
    }

    @Test
    void countEvenNumbersTest() {
        int count;

        count = Minidesarrollos.countEvenNumbers(new int[]{1,2,3,4,6});
        assertEquals(3, count);

        count = Minidesarrollos.countEvenNumbers(new int[]{1,3,5});
        assertEquals(0, count);

        count = Minidesarrollos.countEvenNumbers(new int[]{});
        assertEquals(0, count);

        count = Minidesarrollos.countEvenNumbers(new int[]{2,4,6});
        assertEquals(3, count);
    }

    @Test
    void duplicateCharsTest() {
        String result;

        result = Minidesarrollos.duplicateChars("abc");
        assertEquals("aabbcc", result);

        result = Minidesarrollos.duplicateChars("Hola");
        assertEquals("HHoollaa", result);

        result = Minidesarrollos.duplicateChars("");
        assertEquals("", result);

        result = Minidesarrollos.duplicateChars("a");
        assertEquals("aa", result);
    }

    @Test
    void removeCharTest() {
        String result;

        result = Minidesarrollos.removeChar("banana", 'a');
        assertEquals("bnn", result);

        result = Minidesarrollos.removeChar("Holamundo", 'o');
        assertEquals("Hlamund", result);

        result = Minidesarrollos.removeChar("test", 'z');
        assertEquals("test", result);

        result = Minidesarrollos.removeChar("", 'a');
        assertEquals("", result);

        // eliminar todos
        result = Minidesarrollos.removeChar("aaa", 'a');
        assertEquals("", result);
    }

    @Test
    void countWordsTest() {
        int count;

        count = Minidesarrollos.countWords("hola mundo");
        assertEquals(2, count);

        count = Minidesarrollos.countWords(" uno dos tres ");
        assertEquals(3, count);

        count = Minidesarrollos.countWords("");
        assertEquals(0, count);

        count = Minidesarrollos.countWords("uno   dos    tres");
        assertEquals(3, count);

        count = Minidesarrollos.countWords("hola");
        assertEquals(1, count);
    }

    @Test
    void isPalindromeTest() {
        boolean result;

        result = Minidesarrollos.isPalindrome("radar");
        assertTrue(result);

        result = Minidesarrollos.isPalindrome("oso");
        assertTrue(result);

        result = Minidesarrollos.isPalindrome("casa");
        assertFalse(result);

        result = Minidesarrollos.isPalindrome("");
        assertTrue(result);

        // un solo carácter
        result = Minidesarrollos.isPalindrome("a");
        assertTrue(result);

        result = Minidesarrollos.isPalindrome("abba");
        assertTrue(result);
    }

    @Test
void startsAndEndsWithSameCharTest() {
    assertTrue(Minidesarrollos.startsAndEndsWithSameChar("radar"));
    assertFalse(Minidesarrollos.startsAndEndsWithSameChar("casa"));
    assertTrue(Minidesarrollos.startsAndEndsWithSameChar("a"));
    assertTrue(Minidesarrollos.startsAndEndsWithSameChar(""));
}

@Test
void splitInHalfTest() {
    assertArrayEquals(new String[]{"ab", "cd"}, 
        Minidesarrollos.splitInHalf("abcd"));

    assertArrayEquals(new String[]{"ab", "cde"}, 
        Minidesarrollos.splitInHalf("abcde"));

    assertArrayEquals(new String[]{"", ""}, 
        Minidesarrollos.splitInHalf(""));

    assertArrayEquals(new String[]{"", "a"}, 
        Minidesarrollos.splitInHalf("a"));
}

@Test
void replaceDigitTest() {
    assertEquals(129491, Minidesarrollos.replaceDigit(123431, 3, 9));
    assertEquals(111, Minidesarrollos.replaceDigit(555, 5, 1));
    assertEquals(2468, Minidesarrollos.replaceDigit(2468, 7, 0));
    assertEquals(7, Minidesarrollos.replaceDigit(7, 3, 9));
}

@Test
void mergeAlternatingTest() {
    assertEquals("aXbYcZ", Minidesarrollos.mergeAlternating("abc", "XYZ"));
    assertEquals("h1o2la", Minidesarrollos.mergeAlternating("hola", "12"));
    assertEquals("abc", Minidesarrollos.mergeAlternating("", "abc"));
    assertEquals("", Minidesarrollos.mergeAlternating("", ""));
}

@Test
void commonPrefixLengthTest() {
    assertEquals(3, Minidesarrollos.commonPrefixLength("programa", "proceso"));
    assertEquals(4, Minidesarrollos.commonPrefixLength("java", "javascript"));
    assertEquals(0, Minidesarrollos.commonPrefixLength("sol", "luna"));
    assertEquals(5, Minidesarrollos.commonPrefixLength("hola", "hola"));
}

@Test
void maxInArrayTest() {
    assertEquals(9, Minidesarrollos.maxInArray(new int[]{4,8,2,9,1}));
    assertEquals(-1, Minidesarrollos.maxInArray(new int[]{-3,-8,-1}));
    assertEquals(5, Minidesarrollos.maxInArray(new int[]{5}));

    assertThrows(IllegalArgumentException.class, () ->
        Minidesarrollos.maxInArray(new int[]{}));
}

@Test
void minPositionTest() {
    assertEquals(1, Minidesarrollos.minPosition(new int[]{4,2,7,2}));
    assertEquals(0, Minidesarrollos.minPosition(new int[]{9}));
    assertEquals(-1, Minidesarrollos.minPosition(new int[]{}));
}

@Test
void containsOnlyLettersTest() {
    assertTrue(Minidesarrollos.containsOnlyLetters("Hola"));
    assertFalse(Minidesarrollos.containsOnlyLetters("Hola123"));
    assertTrue(Minidesarrollos.containsOnlyLetters("abcDEF"));
    assertTrue(Minidesarrollos.containsOnlyLetters(""));
}

@Test
void scalarProductOfArraysTest() {
    assertEquals(32, Minidesarrollos.scalarProductOfArrays(
        new int[]{1,2,3}, new int[]{4,5,6}));

    assertEquals(14, Minidesarrollos.scalarProductOfArrays(
        new int[]{2,0}, new int[]{7,8}));

    assertEquals(0, Minidesarrollos.scalarProductOfArrays(
        new int[]{}, new int[]{}));

    assertThrows(IllegalArgumentException.class, () ->
        Minidesarrollos.scalarProductOfArrays(
            new int[]{1,2}, new int[]{1}));
}

@Test
void countCharBlocksTest() {
    assertEquals(2, Minidesarrollos.countCharBlocks("aaabbbaaac", 'a'));
    assertEquals(0, Minidesarrollos.countCharBlocks("bbbb", 'a'));
    assertEquals(3, Minidesarrollos.countCharBlocks("aXaXa", 'a'));
    assertEquals(1, Minidesarrollos.countCharBlocks("aaa", 'a'));
}
}
