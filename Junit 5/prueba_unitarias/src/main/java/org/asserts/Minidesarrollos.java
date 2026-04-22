package org.asserts;

public class Minidesarrollos {
     public static int countDigitOccurrences(int number, int digit) {
        if (digit < 0 || digit > 9) {
            throw new IllegalArgumentException("El dígito debe estar entre 0 y 9");
        }

        int n = Math.abs(number);

        if (n == 0) {
            return digit == 0 ? 1 : 0;
        }

        int count = 0;
        while (n > 0) {
            if (n % 10 == digit) {
                count++;
            }
            n /= 10;
        }
        return count;
    }


public static int firstIndexOf(int array [], int value) {

    //refinamiento top down
    //primero hago un for para recorrer el array y luego dentro del for hago un if para comparar el valor con el valor del array

    for (int i = 0; i < array.length; i++) {
        if (array[i] == value) {
            return i;
        }
    }
    return -1;
}

public static int lastIndexOf(int[] array, int value) {
    for (int i = array.length - 1; i >= 0; i--) {
        if (array[i] == value) {
            return i;
        }
    }
    return -1;
}

public static int[] reverseCopy(int[] array) {
    int[] result = new int[array.length];
    
    for (int i = 0; i < array.length; i++) {
        result[i] = array[array.length - 1 - i];
    }
    
    return result;
}

public static int sumGreaterThan(int[] array, int limit) {
    int sum = 0;
    
    for (int num : array) {
        if (num > limit) {
            sum += num;
        }
    }
    
    return sum;
}

public static int countEvenNumbers(int[] array) {
    int count = 0;
    
    for (int num : array) {
        if (num % 2 == 0) {
            count++;
        }
    }
    
    return count;
}

public static String duplicateChars(String str) {
    String result = "";
    
    for (int i = 0; i < str.length(); i++) {
        result += str.charAt(i);
        result += str.charAt(i);
    }
    
    return result;
}

public static String removeChar(String str, char letter) {
    String result = "";
    
    for (int i = 0; i < str.length(); i++) {
        if (str.charAt(i) != letter) {
            result += str.charAt(i);
        }
    }
    
    return result;
}

public static int countWords(String str) {
    str = str.trim();
    
    if (str.isEmpty()) {
        return 0;
    }
    
    String[] words = str.split("\\s+");
    return words.length;
}

public static boolean isPalindrome(String str) {
    int left = 0;
    int right = str.length() - 1;
    
    while (left < right) {
        if (str.charAt(left) != str.charAt(right)) {
            return false;
        }
        left++;
        right--;
    }
    
    return true;
}

public static boolean startsAndEndsWithSameChar(String str) {
    if (str.isEmpty()) return true;
    return str.charAt(0) == str.charAt(str.length() - 1);
}

public static String[] splitInHalf(String str) {
    int mid = str.length() / 2;

    if (str.length() % 2 != 0) {
        return new String[] {
            str.substring(0, mid),
            str.substring(mid)
        };
    } else {
        return new String[] {
            str.substring(0, mid),
            str.substring(mid)
        };
    }
}

public static int replaceDigit(int number, int oldDigit, int newDigit) {
    if (oldDigit < 0 || oldDigit > 9 || newDigit < 0 || newDigit > 9) {
        throw new IllegalArgumentException("Dígitos inválidos");
    }

    boolean negative = number < 0;
    int n = Math.abs(number);

    if (n == 0) {
        return (oldDigit == 0) ? newDigit : 0;
    }

    int result = 0;
    int multiplier = 1;

    while (n > 0) {
        int digit = n % 10;
        if (digit == oldDigit) {
            digit = newDigit;
        }
        result += digit * multiplier;
        multiplier *= 10;
        n /= 10;
    }

    return negative ? -result : result;
}

public static String mergeAlternating(String str1, String str2) {
    String result = "";
    int i = 0;

    while (i < str1.length() || i < str2.length()) {
        if (i < str1.length()) {
            result += str1.charAt(i);
        }
        if (i < str2.length()) {
            result += str2.charAt(i);
        }
        i++;
    }

    return result;
}

public static int commonPrefixLength(String str1, String str2) {
    int minLength = Math.min(str1.length(), str2.length());
    int count = 0;

    for (int i = 0; i < minLength; i++) {
        if (str1.charAt(i) == str2.charAt(i)) {
            count++;
        } else {
            break;
        }
    }

    return count;
}

public static int maxInArray(int[] array) {
    if (array.length == 0) {
        throw new IllegalArgumentException("Array vacío");
    }

    int max = array[0];

    for (int num : array) {
        if (num > max) {
            max = num;
        }
    }

    return max;
}

public static int minPosition(int[] array) {
    if (array.length == 0) return -1;

    int minIndex = 0;

    for (int i = 1; i < array.length; i++) {
        if (array[i] < array[minIndex]) {
            minIndex = i;
        }
    }

    return minIndex;
}

public static boolean containsOnlyLetters(String str) {
    for (int i = 0; i < str.length(); i++) {
        if (!Character.isLetter(str.charAt(i))) {
            return false;
        }
    }
    return true;
}

public static int scalarProductOfArrays(int[] array1, int[] array2) {
    if (array1.length != array2.length) {
        throw new IllegalArgumentException("Distinta longitud");
    }

    int sum = 0;

    for (int i = 0; i < array1.length; i++) {
        sum += array1[i] * array2[i];
    }

    return sum;
}

public static int countCharBlocks(String str, char c) {
    int count = 0;
    boolean inBlock = false;

    for (int i = 0; i < str.length(); i++) {
        if (str.charAt(i) == c) {
            if (!inBlock) {
                count++;
                inBlock = true;
            }
        } else {
            inBlock = false;
        }
    }

    return count;
}
}
