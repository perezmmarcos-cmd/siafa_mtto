/**
 * Str.java  1.0	05/09/2005
 *
 * Copyright 2004 Sigtao Software S.A. de C.V. Todos los derechos reservados.
 */
package finanmadrid.comun.dominio;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;


/**
 * <p>
 * Title: Str
 * </p>
 * 
 * <p>
 * Description: A robust string processing class. The Java String and
 * StringBuffer classes are final.  So it is not possible to inherit all of
 * the functionality of one of those classes and enhance it with a few more
 * methods.
 * </p>
 * 
 * <p></p>
 * 
 * <p>
 * This class attempts to provide all of the functionality found in both
 * String and StringBuffer, plus provide a wide collection of additional
 * functionality.
 * </p>
 * 
 * <p>
 * This class internally functions more like StringBuffer than String.  If a
 * Str object is appended and needs to grow beyond its current size, it will
 * do so without programmer intervention.  It also keeps a little extra
 * buffer of size to accomodate small amounts of growth without needing
 * memory re-allocation. You are welcome to do whatever you want to with this
 * source file provided that you maintain this comment fragment (between the
 * dashed lines). Modify it, change the package name, change the class name
 * ... personal or business use ...  sell it, share it ... add a copyright
 * for the portions you add ...
 * </p>
 * 
 * <p>
 * My goal in giving this away and maintaining the copyright is to hopefully
 * direct developers back to JavaRanch.
 * </p>
 * 
 * <p>
 * The original source can be found at <a
 * href=http://www.javaranch.com>JavaRanch</a>
 * </p>
 * 
 * <p></p>
 * 
 * <p>
 * Copyright: Copyright (c) 1998-2000
 * </p>
 * 
 * <p>
 * Company:
 * </p>
 *
 * @author Paul Wheaton
 * @version 1.0
 */
public class Str {
    /**
     * the string characters
     */
    private char[] buffy;

    /**
     * how much extra to grow when growth is needed
     */
    private int extra = 50;

    /**
     * current length of the string
     */
    private int len = 0;

    /**
     * Caracteres blancos
     */
    private static final String whitespace = " \n\r\t";

    /**
     * Numeros en cadena ingles
     */
    private static String[] numStr = {
        "zero", "one", "two", "three", "four", "five", "six", "seven", "eight",
        "nine", "ten", "eleven", "twelve", "thirteen", "fourteen", "fifteen",
        "sixteen", "seventeen", "eighteen", "nineteen"
    };

    /**
     * tee
     */
    private static String[] tee = {
        "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty",
        "ninety"
    };

    /**
     * Set the object to have an initial capacity.
     * 
     * <p></p>
     *
     * @param initialSize How many characters the object can initially
     *        hold.<p>
     */
    public Str(int initialSize) {
        buffy = new char[initialSize];
    }

    /**
     * Create an object with a specific initial capacity and to be able to
     * grow by a specific increment.
     * 
     * <p></p>
     *
     * @param initialSize How many characters the object can initially hold.
     *        <p>
     * @param initialExtra How many characters the object will grow by when
     *        more memory is needed. <p>
     */
    public Str(int initialSize, int initialExtra) {
        buffy = new char[initialSize];
        extra = initialExtra;
    }

    /**
     * The object has memory allocated to store an average size string.
     * 
     * <p></p>
     */
    public Str() {
        buffy = new char[extra];
    }

    /**
     * The object is inititialized to have an exact copy of the character
     * array.  Enough memory is allocated for some growth.
     * 
     * <p></p>
     *
     * @param c the character array to copy. <p>
     */
    public Str(char[] c) {
        len = c.length;
        buffy = new char[len + extra];

        int i;

        for (i = 0; i < len; i++) {
            buffy[i] = c[i];
        }
    }

    /**
     * A new object is created that is an exact copy of the provided Str
     * object.
     * 
     * <p>
     * Enough memory is allocated for some growth.
     * </p>
     * 
     * <p></p>
     *
     * @param s The Str object to copy. <p>
     */
    public Str(Str s) {
        set(s);
    }

    /**
     * A new object is created that contains a copy of the provided String
     * object.  Enough memory is allocated for some growth.
     * 
     * <p></p>
     *
     * @param s The String object to copy. <p>
     */
    public Str(String s) {
        if (s == null) {
            buffy = new char[extra];
        } else {
            set(s);
        }
    }

    /**
     * Force this object to be able to hold a specific number of characters
     * without reallocation.
     * 
     * <p>
     * Any attempt to make the string grow bigger than this size will succeed.
     * </p>
     * 
     * <p>
     * Setting the capacity to be smaller than the current string size will
     * result in trailing characters being clipped.
     * </p>
     * 
     * <p></p>
     *
     * @param howMuch How many characters will be the new capacity. <p>
     */
    public void setCapacity(int howMuch) {
        char[] newBuffy = new char[howMuch];

        if (howMuch < len) {
            len = howMuch;
        }

        int i;

        for (i = 0; i < len; i++) {
            newBuffy[i] = buffy[i];
        }

        buffy = newBuffy;
    }

    /**
     * Get the number of characters this object can hold without doing a
     * reallocation.
     * 
     * <p></p>
     *
     * @return The number of characters this object can currently hold without
     *         reallocation. <p>
     */
    public int getCapacity() {
        return buffy.length;
    }

    /**
     * Provided for compatibility with StringBuffer.
     * 
     * <p></p>
     *
     * @param index
     * @param c
     */
    public void setCharAt(int index, char c) {
        set(index, c);
    }

    /**
     * Set how much extra to grow when growth is needed.
     * 
     * <p>
     * Smaller values will usually save memory, but frequent reallocation may
     * take a lot of time.
     * </p>
     * 
     * <p></p>
     *
     * @param howMuch The number of extra characters to allocate when memory
     *        reallocation is required.  Values must be greater than zero.
     *        <p>
     */
    public void setExtra(int howMuch) {
        if (howMuch > 0) {
            extra = howMuch;
        }
    }

    /**
     * Retrieve a copy of the last character.
     * 
     * <p></p>
     *
     * @return The retrieved character.  Returns a null character if the
     *         string is empty. <p>
     */
    public char getLast() {
        return get(len - 1);
    }

    /**
     * Force the length of your string.
     * 
     * <p>
     * If you want to empty your string, use setLength(0);
     * </p>
     * 
     * <p>
     * If you specify a number that is longer than the current string length,
     * the new characters will be null characters.
     * </p>
     * 
     * <p></p>
     *
     * @param newLen what you want the new length of your string to be. <p>
     */
    public void setLength(int newLen) {
        if (newLen > buffy.length) {
            setCapacity(newLen + extra);
        }

        if (newLen > len) {
            // fill new chars with zero
            while (len < newLen) {
                buffy[len] = 0;
                len++;
            }
        } else {
            len = newLen;
        }
    }

    /**
     * Get all of the substring that occurs after a particular character.
     * 
     * <p></p>
     *
     * @param index The character that marks the beginning of the substring.
     *        This character is not included in the substring. <p>
     *
     * @return A Str object containing the substring. <p>
     */
    public Str after(int index) {
        return get(index + 1, (len - index) - 1);
    }

    /**
     * Get all of the substring that occurs after a particular character.
     * 
     * <p></p>
     *
     * @param s The String object to extract the substring from. <p>
     * @param index The character that marks the beginning of the substring.
     *        This character is not included in the substring. <p>
     *
     * @return A String object containing the substring. <p>
     */
    public static String after(String s, int index) {
        return subString(s, index + 1, (s.length() - index) - 1);
    }

    /**
     * Add one character to the end of the string.
     * 
     * <p></p>
     *
     * @param c The character to append to the end of the string. <p>
     */
    public void append(char c) {
        testBuffyLen(len + 1);
        buffy[len] = c;
        len++;
    }

    /**
     * Append a string on to the end of your string.
     * 
     * <p></p>
     *
     * @param s The Str object to be appended. <p>
     */
    public void append(Str s) {
        int newLen = len + s.len;
        testBuffyLen(newLen);

        int i;

        for (i = 0; i < s.len; i++) {
            buffy[len + i] = s.buffy[i];
        }

        len = newLen;
    }

    /**
     * Append a string on to the end of your string.
     * 
     * <p></p>
     *
     * @param s The String object to be appended. <p>
     */
    public void append(String s) {
        int newLen = len + s.length();
        testBuffyLen(newLen);

        int i;

        for (i = 0; i < s.length(); i++) {
            buffy[len + i] = s.charAt(i);
        }

        len = newLen;
    }

    /**
     * Convertir una cadena separada por , en los valores correspondientes
     * ejemplo si valor="65,66"   retorna "AB"
     *
     * @param valor de la cadena aconvertir
     *
     * @return cadena convertida
     */
    public static final String arrayStr2str(String valor) {
        if (valor == null) {
            return null;
        }

        String[] strBytes = valor.split(",");
        byte[] bytes = new byte[strBytes.length];

        for (int i = 0; i < strBytes.length; i++) {
            bytes[i] = Byte.parseByte(strBytes[i]);
        }

        return new String(bytes);
    }

    /**
     * Like the ANSI c function atod().
     * 
     * <p></p>
     *
     * @param s The string that begins with a number. <p>
     *
     * @return The double that was extracted or 0.0 if any problems were
     *         encountered. <p>
     */
    public static double atod(String s) // ascii to double
     {
        double d = 0.0;

        try {
            d = Double.parseDouble(s);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return d;
    }

    /**
     * Like the ANSI c function atoi().
     * 
     * <p></p>
     *
     * @param s The string that begins with a number. <p>
     *
     * @return The integer that was extracted or 0 if any problems were
     *         encountered. <p>
     */
    public static int atoi(String s) {
        int i = 0;

        try {
            i = Integer.valueOf(s).intValue();
        } catch (NumberFormatException e) {
            //No se utiliza el error
        }

        return i;
    }

    /**
     * Sort of like the ANSI c function atoi().
     * 
     * <p>
     * Instead of passing in a string, pass in a character.
     * </p>
     * 
     * <p></p>
     *
     * @param c The string that begins with a number. <p>
     *
     * @return int The integer that was extracted ( 0 through 9 ) or 0 if any
     *         problems were encountered. <p>
     */
    public static int atoi(char c) {
        int returnVal = 0;
        int charVal = c;
        final int zeroVal = '0';
        final int nineVal = '9';

        if ((charVal > zeroVal) && (charVal <= nineVal)) {
            returnVal = charVal - zeroVal;
        }

        return returnVal;
    }

    /**
     * Get all of the substring that occurs before a particular character.
     * 
     * <p></p>
     *
     * @param index The character that marks the end of the substring.  This
     *        character is not included in the substring. <p>
     *
     * @return A Str object containing the substring. <p>
     */
    public Str before(int index) {
        return get(0, index);
    }

    /**
     * Get all of the substring that occurs before a particular character.
     * 
     * <p></p>
     *
     * @param s The String object to extract the substring from. <p>
     * @param index The character that marks the end of the substring.  This
     *        character is not included in the substring. <p>
     *
     * @return A String object containing the substring. <p>
     */
    public static String before(String s, int index) {
        return subString(s, 0, index);
    }

    /**
     * Try to center the text in a pad of spaces.
     * 
     * <p>
     * First, all leading and trailing spaces are removed.
     * </p>
     * 
     * <p>
     * If the new length is longer, spaces will be added to the left and
     * right.
     * </p>
     * 
     * <p>
     * If the new length is shorter, the string is unchanged.  In this case,
     * the resulting string is longer than the new length!
     * </p>
     * 
     * <p>
     * Useful for formatting text to be centered.
     * </p>
     * 
     * <p></p>
     *
     * @param newLen The desired new length. <p>
     */
    public void center(int newLen) {
        trim();

        if (newLen > len) {
            int TotalSpaces = newLen - len;
            int LeftSpaces = TotalSpaces / 2;
            int RightSpaces = TotalSpaces - LeftSpaces;
            right(len + RightSpaces);
            left(len + LeftSpaces);
        }
    }

    /**
     * Try to center the text in a pad of spaces.
     * 
     * <p>
     * First, all leading and trailing spaces are removed.
     * </p>
     * 
     * <p>
     * If the new length is longer, spaces will be added to the left and
     * right.
     * </p>
     * 
     * <p>
     * If the new length is shorter, the string is unchanged.  In this case,
     * the resulting string is longer than the new length!
     * </p>
     * 
     * <p>
     * Useful for formatting text to be centered.
     * </p>
     * 
     * <p></p>
     *
     * @param s The String object to process. <p>
     * @param newLen The desired new length. <p>
     *
     * @return The new string object. <p>
     */
    public static String center(String s, int newLen) {
        Str temp = new Str(s);
        temp.center(newLen);

        return temp.toString();
    }

    /**
     * Used for compatibility with String and StringBuffer.
     * 
     * <p>
     * see get().
     * </p>
     * 
     * <p></p>
     *
     * @param Index index position to look for. <p>
     *
     * @return character releated with de index param. <p>
     */
    public char charAt(int Index) {
        return get(Index);
    }

    /**
     * Count how many times a particular character occurs within your string.
     * 
     * <p>
     * As dumb as this sounds, the method does end up getting used a lot.
     * </p>
     * 
     * <p></p>
     *
     * @param c The character to look for. <p>
     *
     * @return The number of times the character occured in this string. <p>
     */
    public int charCount(char c)
    // how many times does c appear in this Str
     {
        int count = 0;
        int i;

        for (i = 0; i < len; i++) {
            if (buffy[i] == c) {
                count++;
            }
        }

        return count;
    }

    /**
     * Converts a double to a string with commas inserted for thousands,
     * millions, etc.
     * 
     * <p>
     * Fractional values are ignored.
     * </p>
     * 
     * <p></p>
     *
     * @param val The double value. <p>
     *
     * @return A String object with the formated number. <p>
     */
    public static String commaStr(double val) {
        DecimalFormat f = new DecimalFormat("###,###,###,##0");

        return f.format(val).trim();
    }

    /**
     * A string comparison method that returns a numeric result.
     * 
     * <p>
     * A lot like the ANSI strcmp() function.
     * </p>
     * 
     * <p></p>
     *
     * @param s The Str object to compare to. <p>
     *
     * @return 0 If this is equal to s, a negative value if this is less than
     *         s, a positive value if this is greater than s. <p>
     */
    public int compareTo(Str s) {
        int returnVal = 0;
        int minComp = Math.min(len, s.len);
        int i = 0;

        while ((i < minComp) && (buffy[i] == s.buffy[i])) {
            i++;
        }

        if (i == minComp) {
            // both strings are equal up to the length of the shortest string.
            // therefore, the longer string is greater
            returnVal = len - s.len;

            // if the two strings have equal length, zero is returned
        } else {
            // the character being examined at i is the first different character
            returnVal = buffy[i] - s.buffy[i];
        }

        return returnVal;
    }

    /**
     * A string comparison method that returns a numeric result.
     * 
     * <p>
     * A lot like the ANSI strcmp() function.
     * </p>
     * 
     * <p></p>
     *
     * @param s the String object to compare to. <p>
     *
     * @return 0 if this is equal to s, a negative value if this is less than
     *         s, a positive value if this is greater than s. <p>
     */
    public int compareTo(String s) {
        int returnVal = 0;
        int minComp = Math.min(len, s.length());
        int i = 0;

        while ((i < minComp) && (buffy[i] == s.charAt(i))) {
            i++;
        }

        if (i == minComp) {
            // both strings are equal up to the length of the shortest string.
            // therefore, the longer string is greater
            returnVal = len - s.length();

            // if the two strings have equal length, zero is returned
        } else {
            // the character being examined at i is the first different character
            returnVal = buffy[i] - s.charAt(i);
        }

        return returnVal;
    }

    /**
     * Remove characters from your string.
     * 
     * <p></p>
     *
     * @param index Referencing the first character to be removed. <p>
     * @param howMany The number of characters to remove. <p>
     */
    public void delete(int index, int howMany) {
        if (len > 0) {
            if (index < len) {
                if ((index + howMany) > len) {
                    howMany = len - index;
                }

                int newLen = len - howMany;
                int i;

                for (i = index; i < newLen; i++) {
                    buffy[i] = buffy[i + howMany];
                }

                len = newLen;
            }
        }
    }

    /**
     * Remove characters from the beginning of your string.
     * 
     * <p></p>
     *
     * @param howMany The number of characters to remove. <p>
     */
    public void deleteFirst(int howMany) {
        delete(0, howMany);
    }

    /**
     * Remove characters from the end of your string.
     * 
     * <p></p>
     *
     * @param howMany The number of characters to remove. <p>
     */
    public void deleteLast(int howMany) {
        delete(len - howMany, howMany);
    }

    /**
     * Remove the last character from the end of your string.
     * 
     * <p></p>
     */
    public void deleteLast() {
        deleteLast(1);
    }

    /**
     * Does the string object end with this bit of text.
     * 
     * <p></p>
     *
     * @param s the suffix you are looking for. <p>
     *
     * @return boolean
     */
    public boolean endsWith(String s) {
        boolean returnVal = true;

        if (s.length() > len) {
            returnVal = false;
        } else {
            int buffyPos = len - s.length();

            for (int i = 0; i < s.length(); i++) {
                if (buffy[buffyPos + i] != s.charAt(i)) {
                    returnVal = false;
                }
            }
        }

        return returnVal;
    }

    /**
     * Test for equality between your string and the string in s.
     * 
     * <p>
     * This method is case sensitive.
     * </p>
     * 
     * <p></p>
     *
     * @param s The Str object to compare to. <p>
     *
     * @return True if s is identical. <p>
     */
    public boolean eq(Str s) {
        return (compareTo(s) == 0);
    }

    /**
     * Test for equality between your string and the string in s.
     * 
     * <p>
     * This method is case sensitive.
     * </p>
     * 
     * <p></p>
     *
     * @param s The String object to compare to. <p>
     *
     * @return True if s is identical. <p>
     */
    public boolean eq(String s) {
        return (compareTo(s) == 0);
    }

    /**
     * Regresa true si la cadena  es nula o vacia
     *
     * @param valor dato a validar
     *
     * @return boolean
     */
    public static boolean esVacio(String valor) {
        return ((valor == null) || (valor.length() == 0));
    }

    /**
     * Convertir statck trace en string
     *
     * @param th Excepcion
     *
     * @return Cadena formateada
     */
    public static String exceptionToString(Throwable th) {
        String stTrace = null;

        try {
            StringWriter sout = new StringWriter();
            PrintWriter out = new PrintWriter(sout);
            th.printStackTrace(out);
            out.close();
            sout.close();
            stTrace = sout.toString();
            sout = null;
            out = null;
        } catch (Exception _ex) {
            //          No se utiliza el error
        }

        return stTrace;
    }

    /**
     * Extract and return the first word.
     * 
     * <p>
     * Space delimited (all double spaces are removed).
     * </p>
     * 
     * <p></p>
     *
     * @return A Str object representing the first word found in the string.
     *         No spaces are returned.  If there are no words left, an empty
     *         Str object is returned. <p>
     */
    public Str extractWord() {
        Str s = new Str();

        if (len > 0) {
            removeDoubleSpaces();
            trim();

            int pos = indexOf(' ');

            if (pos == -1) {
                s.set(this);
                len = 0;
            } else {
                s.init(buffy, 0, pos);
                deleteFirst(pos + 1);
            }
        }

        return s;
    }

    /**
     * Returns the index of the first digit, or returns -1 if there are no
     * digits.
     * 
     * <p></p>
     *
     * @return int
     */
    public int firstDigit() {
        int returnVal = -1;
        int pos = 0;
        boolean done = false;

        while (!done) {
            if (pos >= len) {
                done = true;
            } else {
                char c = buffy[pos];

                if (Numbers.inRange(c, '0', '9')) {
                    returnVal = pos;
                    done = true;
                } else {
                    pos++;
                }
            }
        }

        return returnVal;
    }

    /**
     * Force string to be the first number found.
     * 
     * <p>
     * Everything that is not a number, period or hyphen is converted to a
     * space.  The resulting string is the first word extracted.
     * </p>
     * 
     * <p></p>
     */
    public void forceNumeric() {
        int i;

        for (i = 0; i < len; i++) {
            char c = buffy[i];

            if (!Numbers.inRange(c, '0', '9')) {
                if ((c != '.') && (c != '-')) {
                    buffy[i] = ' ';
                }
            }
        }

        set(extractWord());
    }

    /**
     * Converts a double to a string with a specified number of decimal
     * places.
     * 
     * <p></p>
     *
     * @param d The double value. <p>
     * @param decimalPlaces The number of decimal places needed. <p>
     *
     * @return A String object with the formated number. <p>
     */
    public static String formatDouble(double d, int decimalPlaces) {
        String format = "###################0." + stringOf(decimalPlaces, '0');
        DecimalFormat f = new DecimalFormat(format);

        return f.format(d).trim();
    }

    /**
     * Get all of the substring that occurs from a particular character to the
     * end of the string.
     * 
     * <p></p>
     *
     * @param index The character that marks the beginning of the substring.
     *        This character is included in the substring. <p>
     *
     * @return A Str object containing the substring. <p>
     */
    public Str from(int index) {
        return get(index, len - index);
    }

    /**
     * Get all of the substring that occurs from a particular character to the
     * end of the string.
     * 
     * <p></p>
     *
     * @param s The String object to extract the substring from. <p>
     * @param index The character that marks the beginning of the substring.
     *        This character is included in the substring. <p>
     *
     * @return A String object containing the substring. <p>
     */
    public static String from(String s, int index) {
        return subString(s, index, s.length() - index);
    }

    /**
     * Test for "greater than or equal to" between your string and the string
     * in s.
     * 
     * <p>
     * This method is case sensitive.
     * </p>
     * 
     * <p></p>
     *
     * @param s The Str object to compare to. <p>
     *
     * @return True if your string is "greater than or equal to" s. <p>
     */
    public boolean ge(Str s) {
        return (compareTo(s) >= 0);
    }

    /**
     * Test for "greater than or equal to" between your string and the string
     * in s.
     * 
     * <p>
     * This method is case sensitive.
     * </p>
     * 
     * <p></p>
     *
     * @param s The String object to compare to. <p>
     *
     * @return True if your string is "greater than or equal to" s. <p>
     */
    public boolean ge(String s) {
        return (compareTo(s) >= 0);
    }

    /**
     * Retrieve a copy of one character.
     * 
     * <p></p>
     *
     * @param Index Which character (0 is the first character). <p>
     *
     * @return The retrieved character.  Returns a null character if Index is
     *         outside of 0..length. <p>
     */
    public char get(int Index) {
        char returnValue = 0;

        if (Numbers.inRange(Index, 0, len - 1)) {
            returnValue = buffy[Index];
        }

        return returnValue;
    }

    /**
     * Retrieve a copy of a substring.
     * 
     * <p></p>
     *
     * @param index The character of the substring. <p>
     * @param length The length of the substring.  Specifying a substring
     *        beyond the end of the string will return as much of the string
     *        as possible. <p>
     *
     * @return A Str object containing the substring. <p>
     */
    public Str get(int index, int length) {
        Str s = new Str(length + extra);

        if (index < 0) {
            index = 0;
        }

        if (index < len) {
            if ((index + length) > len) {
                length = len - index;
            }

            int i;

            for (i = 0; i < length; i++) {
                s.buffy[i] = get(index + i);
            }

            s.len = length;
        }

        return s;
    }

    /**
     * Test for "greater than" between your string and the string in s.
     * 
     * <p>
     * This method is case sensitive.
     * </p>
     * 
     * <p></p>
     *
     * @param s The Str object to compare to. <p>
     *
     * @return True if your string is "greater than" s. <p>
     */
    public boolean gt(Str s) {
        return (compareTo(s) > 0);
    }

    /**
     * Test for "greater than" between your string and the string in s.
     * 
     * <p>
     * This method is case sensitive.
     * </p>
     * 
     * <p></p>
     *
     * @param s The String object to compare to. <p>
     *
     * @return True if your string is "greater than" s. <p>
     */
    public boolean gt(String s) {
        return (compareTo(s) > 0);
    }

    /**
     * Find the position within your string of a particular character.
     * 
     * <p>
     * This method is case sensitive.
     * </p>
     * 
     * <p></p>
     *
     * @param c The character to search for. <p>
     * @param startPos The character position in your string to start looking
     *        for c. <p>
     *
     * @return The position of the character that matches c where 0 is the
     *         first character of the string.  -1 is returned if a matching
     *         character could not be found. <p>
     */
    public int indexOf(char c, int startPos) {
        boolean done = false;

        while (!done) {
            if (startPos >= len) {
                startPos = -1;
                done = true;
            } else {
                if (buffy[startPos] == c) {
                    done = true;
                } else {
                    startPos++;
                }
            }
        }

        return startPos;
    }

    /**
     * Find the position within your string of a particular sequence of
     * characters.
     * 
     * <p>
     * This method is case sensitive.
     * </p>
     * 
     * <p></p>
     *
     * @param s A String object representing the character sequence to search
     *        for. <p>
     * @param startPos The character position in your string to start looking
     *        for s. <p>
     *
     * @return -1 is returned if a match could not be found.  Otherwise the
     *         position of the first character of the match is returned. <p>
     */
    public int indexOf(String s, int startPos) {
        if (s.length() > 0) {
            boolean done = false;

            while (!done) {
                startPos = indexOf(s.charAt(0), startPos);

                if (startPos == -1) {
                    done = true;
                } else {
                    if ((startPos + s.length()) > len) {
                        startPos = -1;
                        done = true;
                    } else {
                        boolean match = true;
                        int i;

                        for (i = 1; i < s.length(); i++) {
                            if (s.charAt(i) != buffy[startPos + i]) {
                                match = false;
                            }
                        }

                        if (match) {
                            done = true;
                        } else {
                            startPos++;
                        }
                    }
                }
            }
        } else {
            startPos = -1;
        }

        return startPos;
    }

    /**
     * Find the position within your string of a particular character.
     * 
     * <p>
     * This method is case sensitive.  Searching begins with the first
     * character in your string.
     * </p>
     * 
     * <p></p>
     *
     * @param c The character to search for. <p>
     *
     * @return The position of the character that matches c.  -1 is returned
     *         if a matching character could not be found. <p>
     */
    public int indexOf(char c) {
        return indexOf(c, 0);
    }

    /**
     * Find the position within your string of a particular sequence of
     * characters.
     * 
     * <p>
     * This method is case sensitive.  Searching begins with the first
     * character in your string.
     * </p>
     * 
     * <p></p>
     *
     * @param s A String object representing the character sequence to search
     *        for. <p>
     *
     * @return -1 is returned if a match could not be found.  Otherwise the
     *         position of the first character of the match is returned. <p>
     */
    public int indexOf(String s) {
        return indexOf(s, 0);
    }

    /**
     * Find the position within your string of a particular character,
     * ignoring case.
     * 
     * <p>
     * This method is not case sensitive.
     * </p>
     * 
     * <p></p>
     *
     * @param c The character to search for. <p>
     * @param startPos The character position in your string to start looking
     *        for c. <p>
     *
     * @return The position of the character that matches c where 0 is the
     *         first character of the string.  -1 is returned if a matching
     *         character could not be found. <p>
     */
    public int indexOfIgnoreCase(char c, int startPos) {
        char lowerC = Character.toLowerCase(c);
        boolean done = false;

        while (!done) {
            if (startPos >= len) {
                startPos = -1;
                done = true;
            } else {
                if (Character.toLowerCase(buffy[startPos]) == lowerC) {
                    done = true;
                } else {
                    startPos++;
                }
            }
        }

        return startPos;
    }

    /**
     * Find the position within your string of a particular sequence of
     * characters, ignoring the case.
     * 
     * <p>
     * This method is not case sensitive.
     * </p>
     * 
     * <p></p>
     *
     * @param s A String object representing the character sequence to search
     *        for. <p>
     * @param startPos The character position in your string to start looking
     *        for s. <p>
     *
     * @return -1 is returned if a match could not be found.  Otherwise the
     *         position of the first character of the match is returned. <p>
     */
    public int indexOfIgnoreCase(String s, int startPos) {
        String lowerS = s.toLowerCase();

        if (lowerS.length() > 0) {
            boolean done = false;

            while (!done) {
                startPos = indexOfIgnoreCase(lowerS.charAt(0), startPos);

                if (startPos == -1) {
                    done = true;
                } else {
                    if ((startPos + lowerS.length()) > len) {
                        startPos = -1;
                        done = true;
                    } else {
                        boolean match = true;
                        int i;

                        for (i = 1; i < lowerS.length(); i++) {
                            if (
                                lowerS.charAt(i) != Character.toLowerCase(
                                        buffy[startPos + i])) {
                                match = false;
                            }
                        }

                        if (match) {
                            done = true;
                        } else {
                            startPos++;
                        }
                    }
                }
            }
        } else {
            startPos = -1;
        }

        return startPos;
    }

    /**
     * Find the position within your string of a particular character,
     * ignoring case.
     * 
     * <p>
     * This method is not case sensitive.  Searching begins with the first
     * character in your string.
     * </p>
     * 
     * <p></p>
     *
     * @param c The character to search for. <p>
     *
     * @return The position of the character that matches c.  -1 is returned
     *         if a matching character could not be found. <p>
     */
    public int indexOfIgnoreCase(char c) {
        return indexOfIgnoreCase(c, 0);
    }

    /**
     * Find the position within your string of a particular sequence of
     * characters, ignoring case.
     * 
     * <p>
     * This method is not case sensitive.  Searching begins with the first
     * character in your string.
     * </p>
     * 
     * <p></p>
     *
     * @param s A String object representing the character sequence to search
     *        for. <p>
     *
     * @return -1 is returned if a match could not be found.  Otherwise the
     *         position of the first character of the match is returned. <p>
     */
    public int indexOfIgnoreCase(String s) {
        return indexOfIgnoreCase(s, 0);
    }

    /**
     * Insert a character immediately before a particular character.
     * 
     * <p></p>
     *
     * @param c The character to be inserted. <p>
     * @param index Where to insert c.  The character currently at index will
     *        me moved to the right. <p>
     */
    public void insert(char c, int index) {
        testBuffyLen(len + 1);

        // move chars from index on one to the right
        int i;

        for (i = len - 1; i >= index; i--) {
            buffy[i + 1] = buffy[i];
        }

        buffy[index] = c;
        len++;
    }

    /**
     * Insert a Str object immediately before a particular character.
     * 
     * <p></p>
     *
     * @param s The Str object to be inserted. <p>
     * @param index Where to insert s.  The character currently at index will
     *        me moved to the right. <p>
     */
    public void insert(Str s, int index) {
        insertJunk(s.len, index);

        int i;

        for (i = 0; i < s.len; i++) {
            buffy[index + i] = s.buffy[i];
        }
    }

    /**
     * Insert a String object immediately before a particular character.
     * 
     * <p></p>
     *
     * @param s The String object to be inserted. <p>
     * @param index Where to insert s.  The character currently at index will
     *        me moved to the right. <p>
     */
    public void insert(String s, int index) {
        insertJunk(s.length(), index);

        int i;

        for (i = 0; i < s.length(); i++) {
            buffy[index + i] = s.charAt(i);
        }
    }

    /**
     * Get thge last value of c
     *
     * @param c char to find
     *
     * @return position found
     */
    public int lastIndexOf(char c) {
        int returnVal = -1;

        if (len > 0) {
            int pos = len - 1;
            boolean done = false;

            while (!done) {
                if (pos < 0) {
                    done = true;
                } else {
                    if (buffy[pos] == c) {
                        returnVal = pos;
                        done = true;
                    } else {
                        pos--;
                    }
                }
            }
        }

        return returnVal;
    }

    /**
     * Test for "less than or equal to" between your string and the string in
     * s.
     * 
     * <p>
     * This method is case sensitive.
     * </p>
     * 
     * <p></p>
     *
     * @param s The Str object to compare to. <p>
     *
     * @return True if your string is "less than or equal to" s. <p>
     */
    public boolean le(Str s) {
        return (compareTo(s) <= 0);
    }

    /**
     * Test for "less than or equal to" between your string and the string in
     * s.
     * 
     * <p>
     * This method is case sensitive.
     * </p>
     * 
     * <p></p>
     *
     * @param s The String object to compare to. <p>
     *
     * @return True if your string is "less than or equal to" s. <p>
     */
    public boolean le(String s) {
        return (compareTo(s) <= 0);
    }

    /**
     * Force the length of the string and keep text to the left.
     * 
     * <p>
     * If the new length is longer, spaces will be added to the right.
     * </p>
     * 
     * <p>
     * If the new length is shorter, characters are chopped off from the
     * right.
     * </p>
     * 
     * <p>
     * Useful for formatting text to be left justified.
     * </p>
     * 
     * <p></p>
     *
     * @param newLen The desired new length. <p>
     */
    public void left(int newLen) {
        if (len < newLen) {
            testBuffyLen(newLen);

            int i;

            for (i = len; i < newLen; i++) {
                buffy[i] = ' ';
            }
        }

        len = newLen;
    }

    /**
     * Force the length of the string and keep text to the left.
     * 
     * <p>
     * If the new length is longer, spaces will be added to the right.
     * </p>
     * 
     * <p>
     * If the new length is shorter, characters are chopped off from the
     * right.
     * </p>
     * 
     * <p>
     * Useful for formatting text to be left justified.
     * </p>
     * 
     * <p></p>
     *
     * @param s The String object to process. <p>
     * @param newLen The desired new length. <p>
     *
     * @return The new string object. <p>
     */
    public static String left(String s, int newLen) {
        Str temp = new Str(s);
        temp.left(newLen);

        return temp.toString();
    }

    /**
     * Report how many leading spaces there are.
     * 
     * <p></p>
     *
     * @return the number of leading spaces in your string.<p>
     */
    public int leftSpaceCount() {
        int i = 0;

        while ((i < len) && (buffy[i] == ' ')) {
            i++;
        }

        return i;
    }

    /**
     * Get the current length of your string - not the same as the amount of
     * memory allocated.
     * 
     * <p>
     * Works just like the length() methods in String and StringBuffer.
     * </p>
     * 
     * <p></p>
     *
     * @return The current string length. <p>
     */
    public int length() {
        return len;
    }

    /**
     * Test for "less than" between your string and the string in s.
     * 
     * <p>
     * This method is case sensitive.
     * </p>
     * 
     * <p></p>
     *
     * @param s The Str object to compare to. <p>
     *
     * @return True if your string is "less than" s. <p>
     */
    public boolean lt(Str s) {
        return (compareTo(s) < 0);
    }

    /**
     * Test for "less than" between your string and the string in s.
     * 
     * <p>
     * This method is case sensitive.
     * </p>
     * 
     * <p></p>
     *
     * @param s The String object to compare to. <p>
     *
     * @return True if your string is "less than" s. <p>
     */
    public boolean lt(String s) {
        return (compareTo(s) < 0);
    }

    /**
     * Convertir un valor de moneda a numero eliminando el simbolo $ y ,
     *
     * @param valor Cantidad a convertir
     *
     * @return Valor convertido
     */
    public static String moneda2Number(String valor) {
        return Str.tieneValor(valor)
        ? valor.replaceAll("\\$", "").replaceAll(",", "") : valor;
    }

    /**
     * Verificar si el valor proporcionado es un avlor tipo moneda valido
     *
     * @param valor Campo a evaluar
     *
     * @return false si el valor es un valor moneda correcto
     */
    public static boolean monedaInvalida(String valor) {
        boolean invalido = true;
        String valorTmp = valor;

        if (valorTmp.indexOf("$") < 1) {
            valorTmp = valorTmp.replaceAll("\\$", "");

            if (
                valorTmp.matches(
                        "^([0-9]+|[0-9]{1,3}(,[0-9]{3})*)(\\.[0-9]{1,2})?$")) {
                try {
                    Double.parseDouble(valorTmp.replaceAll(",", ""));
                    invalido = false;
                } catch (Exception e) {
                    //no utilizado
                }
            }
        }

        return invalido;
    }

    /////////////////////////////// static methods

    /**
     * Converts a double to a string with two decimal places.
     * 
     * <p>
     * <pre>
     *   Examples:   In       Out
     * 
     *               0.0      "0.00"
     *               1.9999   "2.00"
     *               222.2222 "222.22"
     *   </pre>
     * </p>
     *
     * @param d The double value. <p>
     *
     * @return A String object with the formated number. <p>
     */
    public static String moneyStr(double d)
    // uses the format ############0.00 and then trims spaces
     {
        DecimalFormat f = new DecimalFormat("############0.00");

        return f.format(d).trim();
    }

    /**
     * Test for "not equal" between your string and the string in s.
     * 
     * <p>
     * This method is case sensitive.
     * </p>
     * 
     * <p></p>
     *
     * @param s The Str object to compare to. <p>
     *
     * @return False if s is identical. <p>
     */
    public boolean ne(Str s) {
        return !(compareTo(s) == 0);
    }

    /**
     * Test for "not equal" between your string and the string in s.
     * 
     * <p>
     * This method is case sensitive.
     * </p>
     * 
     * <p></p>
     *
     * @param s The String object to compare to. <p>
     *
     * @return False if s is identical. <p>
     */
    public boolean ne(String s) {
        return !(compareTo(s) == 0);
    }

    /**
     * Get the current local date and time.
     * 
     * <p></p>
     *
     * @return A String object with the current local date and time. <p>
     */
    public static String nowStr() {
        SimpleDateFormat f = new SimpleDateFormat("yyyy.MM.dd EEE hh:mm:ss");

        return f.format(new Date());
    }

    /**
     * Convertir un BigDecimal Nulo al valor 0 Si nulo-> 0 en otro caso el
     * valor
     *
     * @param valor dato a convertir
     *
     * @return cadena convertida
     */
    public static BigDecimal nuloToCero(BigDecimal valor) {
        return ((valor == null) ? new BigDecimal(0) : valor);
    }

    /**
     * Convertir una cadena con nulo a cadena vacia Ej. Si cadena=null Regresa
     * '' Si cadena='HOLA' Regresa 'HOLA'
     *
     * @param valor dato a convertir
     *
     * @return cadena convertida
     */
    public static String nuloToVacio(String valor) {
        return ((valor == null) ? "" : valor);
    }

    /**
     * Obtener la fecha actual
     *
     * @param formatoFecha
     *
     * @return fecha actual
     */
    public static final String obtenFechaActual(String formatoFecha) {
        Date dateActual = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat(formatoFecha);

        return formatter.format(dateActual);
    }

    /**
     * Método que regresa el mes que es
     *
     * @param mes Mes en número
     *
     * @return Mes en string
     */
    public static String obtenMesStr(String mes) {
        int valorMes = Integer.parseInt(mes);

        switch (valorMes) {
        case 0:
            return "Diciembre Anterior";

        case 1:
            return "Enero";

        case 2:
            return "Febrero";

        case 3:
            return "Marzo";

        case 4:
            return "Abril";

        case 5:
            return "Mayo";

        case 6:
            return "Junio";

        case 7:
            return "Julio";

        case 8:
            return "Agosto";

        case 9:
            return "Septiembre";

        case 10:
            return "Octubre";

        case 11:
            return "Noviembre";

        case 12:
            return "Diciembre";

        default:
            return null;
        }
    }

    /**
     * If you wish to treat your string like a stack, you can push and pop
     * characters.
     * 
     * <p>
     * Remember the old assembly programming pearl:  May all your pushes be
     * popped.
     * </p>
     * 
     * <p></p>
     *
     * @return The last character in your string.  If there are no more
     *         characters in the string, a null character is returned. <p>
     */
    public char pop() {
        char returnVal = 0;

        if (len > 0) {
            len--;
            returnVal = buffy[len];
        }

        return returnVal;
    }

    /**
     * If you wish to treat your string like a stack, you can push and pop
     * characters.
     * 
     * <p></p>
     *
     * @param c The character that will be appended to the end of your string.
     *        <p>
     */
    public void push(char c) {
        append(c);
    }

    /**
     * Eliminate all occurances of two more space in a row.
     * 
     * <p>
     * When this method is done, there will not be an occurance of two spaces
     * in a row.   Anywhere that there was two or more spaces, there is now
     * only one space.
     * </p>
     * 
     * <p></p>
     */
    public void removeDoubleSpaces() {
        boolean prevCharIsSpace = false;
        int newI = 0;
        int i;

        for (i = 0; i < len; i++) {
            if (buffy[i] == ' ') {
                if (!prevCharIsSpace) {
                    prevCharIsSpace = true;
                    buffy[newI] = buffy[i];
                    newI++;
                }
            } else {
                prevCharIsSpace = false;
                buffy[newI] = buffy[i];
                newI++;
            }
        }

        len = newI;
    }

    /**
     * Replace all instances of one character with another character.
     * 
     * <p>
     * All occurances are replaced.
     * </p>
     * 
     * <p>
     * Searching for the "next instance" of character will begin immediately
     * after the last replacement so that there is no chance of an infinite
     * loop.
     * </p>
     * 
     * <p></p>
     *
     * @param c1 The character to search for. <p>
     * @param c2 The character that is to replace c1. <p>
     */
    public void replace(char c1, char c2) {
        int i;

        for (i = 0; i < len; i++) {
            if (buffy[i] == c1) {
                buffy[i] = c2;
            }
        }
    }

    /**
     * Replace all instances of one character with a String object.
     * 
     * <p>
     * All occurances are replaced.
     * </p>
     * 
     * <p>
     * Searching for the "next instance" of character will begin immediately
     * after the last replacement so that there is no chance of an infinite
     * loop.
     * </p>
     * 
     * <p></p>
     *
     * @param c The character to search for. <p>
     * @param s The String object that is to replace c. <p>
     */
    public void replace(char c, String s) {
        int pos = 0;

        if (s == null) {
            s = "";
        }

        while (pos != -1) {
            pos = indexOf(c, pos);

            if (pos != -1) {
                if (s.length() > 1) {
                    insertJunk(s.length() - 1, pos);
                } else if (s.length() == 0) {
                    delete(pos, 1);
                }

                copyStringTo(s, pos);
                pos += s.length();
            }
        }
    }

    /**
     * Search for a particular character sequence and replace it with one
     * character.
     * 
     * <p>
     * All occurances are replaced.
     * </p>
     * 
     * <p>
     * Searching for the "next instance" of a character sequence will begin
     * immediately after the last replacement so that there is no chance of
     * an infinite loop.
     * </p>
     * 
     * <p></p>
     *
     * @param s A String object representing a character sequence to search
     *        for. <p>
     * @param c The character that is to replace s. <p>
     */
    public void replace(String s, char c) {
        int pos = 0;

        while (pos != -1) {
            pos = indexOf(s, pos);

            if (pos != -1) {
                if (s.length() > 1) {
                    delete(pos, s.length() - 1);
                }

                buffy[pos] = c;
                pos++;
            }
        }
    }

    /**
     * Search for a particular character sequence and replace it with a
     * different character sequence.
     * 
     * <p>
     * All occurances are replaced.
     * </p>
     * 
     * <p>
     * Searching for the "next instance" of a character sequence will begin
     * immediately after the last replacement so that there is no chance of
     * an infinite loop.
     * </p>
     * 
     * <p></p>
     *
     * @param s1 A String object representing a character sequence to search
     *        for. <p>
     * @param s2 A String object representing a character sequence that is to
     *        replace s1. <p>
     */
    public void replace(String s1, String s2) {
        if (s2 == null) {
            s2 = "";
        }

        int pos = 0;

        while (pos != -1) {
            pos = indexOf(s1, pos);

            if (pos != -1) {
                if (s1.length() < s2.length()) {
                    insertJunk(s2.length() - s1.length(), pos);
                } else if (s1.length() > s2.length()) {
                    delete(pos, s1.length() - s2.length());
                }

                copyStringTo(s2, pos);
                pos += s2.length();
            }
        }
    }

    /**
     * Reverse the order of all the characters.
     * 
     * <p>
     * Designed to behave the same way as StringBuffer.reverse().
     * </p>
     * 
     * <p></p>
     */
    public void reverse() {
        int halfway = len / 2;
        int lastChar = len - 1;

        // swap the the last chars for the first
        for (int i = 0; i < halfway; i++) {
            char temp = buffy[i];
            int swapIndex = lastChar - i;
            buffy[i] = buffy[swapIndex];
            buffy[swapIndex] = temp;
        }
    }

    /**
     * Force the length of the string and keep text to the right.
     * 
     * <p>
     * If the new length is longer, spaces will be added to the left.
     * </p>
     * 
     * <p>
     * If the new length is shorter, characters are chopped off from the right
     * (not the left).
     * </p>
     * 
     * <p>
     * Useful for formatting text to be right justified.
     * </p>
     * 
     * <p></p>
     *
     * @param newLen The desired new length. <p>
     */
    public void right(int newLen) {
        if (len < newLen) {
            int howMany = newLen - len;
            insertJunk(newLen - len, 0);

            int i;

            for (i = 0; i < howMany; i++) {
                buffy[i] = ' ';
            }
        } else {
            len = newLen;
        }
    }

    /**
     * Force the length of the string and keep text to the right.
     * 
     * <p>
     * If the new length is longer, spaces will be added to the left.
     * </p>
     * 
     * <p>
     * If the new length is shorter, characters are chopped off from the right
     * (not the left).
     * </p>
     * 
     * <p>
     * Useful for formatting text to be right justified.
     * </p>
     * 
     * <p></p>
     *
     * @param s The String object to process. <p>
     * @param newLen The desired new length. <p>
     *
     * @return The new string object. <p>
     */
    public static String right(String s, int newLen) {
        Str temp = new Str(s);
        temp.right(newLen);

        return temp.toString();
    }

    /**
     * Report how many trailing spaces there are.
     * 
     * <p></p>
     *
     * @return the number of trailing spaces in your string. <p>
     */
    public int rightSpaceCount() {
        int i = len - 1;

        while ((i > 0) && (buffy[i] == ' ')) {
            i--;
        }

        return ((len - i) - 1);
    }

    /**
     * Force the contents of this object to be the same as another Str object.
     * 
     * <p></p>
     *
     * @param s The Str object to copy. <p>
     */
    public void set(Str s) {
        len = s.len;
        extra = s.extra;
        buffy = new char[s.buffy.length];

        int i;

        for (i = 0; i < len; i++) {
            buffy[i] = s.buffy[i];
        }
    }

    /**
     * Force the contents of this object to be the same as a String object.
     * 
     * <p></p>
     *
     * @param s The String object to copy. <p>
     */
    public void set(String s) {
        len = s.length();
        buffy = new char[len + extra];

        int i;

        for (i = 0; i < len; i++) {
            buffy[i] = s.charAt(i);
        }
    }

    /**
     * Set one character in the string.
     * 
     * <p></p>
     *
     * @param index Which character to set.  If index references a character
     *        beyond the last character of the string, the string will be
     *        lengthened and the last character will be set appropriately
     *        (undefined characters will be set to a null character). <p>
     * @param c The character to be placed at index. <p>
     */
    public void set(int index, char c) {
        if (index >= 0) {
            if (index >= len) {
                setLength(index + 1);
            }

            buffy[index] = c;
        }
    }

    /**
     * Create a Str object containing nothing but a quantity of spaces.
     * 
     * <p></p>
     *
     * @param quan The number of spaces desired. <p>
     *
     * @return Str
     */
    public static Str spaces(int quan) {
        return stringOf(quan, ' ');
    }

    /*public static void unitTest( TestLog log )
    {
        log.test( trailingDigits( "abcd12" ) , 2 );
        log.test( trailingDigits( "abcd12 " ) , 0 );
        log.test( trailingDigits( "abcd" ) , 0 );
        log.test( trailingDigits( "" ) , 0 );

        Str s = new Str( "spooooon!" );
        log.test( s.endsWith( "on!" ) );
        log.test( ! s.endsWith( "on" ) );
        log.test( s.endsWith( "spooooon!" ) );
    }*/

    /**
     * Convertir una string al valor correspondiente pare efectuar la
     * insercion Ej. Si valor=null; Regresa "null" en otro caso si valor
     * ="ALFA"; Regresa "'ALFA'"
     *
     * @param valor dato a convertir
     *
     * @return cadena convertida
     */
    public static String sqlChar(String valor) {
        return ((valor != null) ? ("'" + valor + "'") : "null");
    }

    /**
     * Convertir una fecha al formato sql de oracle
     *
     * @param fecha en formato dd-mm-yyyy
     *
     * @return fecha formateada
     */
    public static String sqlOracleFecha(String fecha) {
        return sqlOracleFecha(fecha, "DD-MM-YYYY");
    }

    /**
     * Convertir una fecha al formato sql de oracle
     *
     * @param fecha La fecha que debera esta formateada
     * @param formato formato de la fecha ejemplo DD-MM-YYYY HH24:MI
     *
     * @return fecha formateada
     */
    public static String sqlOracleFecha(String fecha, String formato) {
        if (fecha == null) {
            return fecha;
        }

        return "to_date('" + fecha + "','" + formato + "')";
    }

    /**
     * Elabora el trim una cadena cuando esta no es nula Si la cadena es null
     * regresa null
     *
     * @param valor dato a trimar
     *
     * @return Valor
     */
    public static String sqlTrim(String valor) {
        return ((valor != null) ? valor.trim() : null);
    }

    /**
     * Test to see if your string begins with a specific sequence of
     * characters.
     * 
     * <p>
     * This test is much faster than the equivalent in the regular expression
     * library.  And is also much faster than doing a substring comparison.
     * </p>
     * 
     * <p>
     * This test is case sensitive.
     * </p>
     * 
     * <p></p>
     *
     * @param s A String object representing the first few characters being
     *        tested for. <p>
     *
     * @return True if s matches the beginning of your string exactly. <p>
     */
    public boolean startsWith(String s) {
        boolean returnValue = false;

        if (len > s.length()) {
            boolean match = true;
            int i;

            for (i = 0; i < s.length(); i++) {
                if (buffy[i] != s.charAt(i)) {
                    match = false;
                }
            }

            returnValue = match;
        }

        return returnValue;
    }

    /**
     * Convertir una cadena en un arreglo de bytes horizontales ejemplo si
     * valor="AB"   retorna "65,66"
     *
     * @param valor de la cadena aconvertir
     *
     * @return cadena convertida
     */
    public static final String str2ArrayStr(String valor) {
        if (valor == null) {
            return null;
        }

        String strValor = "";
        byte[] bytes = valor.getBytes();

        for (int i = 0; i < (bytes.length - 1); i++) {
            strValor += (bytes[i] + ",");
        }

        strValor += bytes[bytes.length - 1];

        return strValor;
    }

    /**
     * Convertir una cadena vacia a null Ej. Si cadena='' Regresa null Si
     * cadena='HOLa ' Regresa 'HOLA'
     *
     * @param valor dato a convertir
     *
     * @return cadena convertida
     */
    public static String strToNuloTrimUppercase(String valor) {
        return ((valor == null) || (valor.trim().length() == 0)) ? null
                                                                 : valor.trim()
                                                                        .toUpperCase();
    }

    /**
     * Create a Str object containing nothing but a quantity of one character.
     * 
     * <p>
     * Example:  calling stringOf( 20 , '-' ) returns a string of 20 hyphens.
     * </p>
     * 
     * <p></p>
     *
     * @param quan The desired string length. <p>
     * @param c The desired character. <p>
     *
     * @return The new Str object. <p>
     */
    public static Str stringOf(int quan, char c) {
        Str returnVal = new Str(quan);

        if (quan > 0) {
            int i;

            for (i = 0; i < quan; i++) {
                returnVal.buffy[i] = c;
            }

            returnVal.len = quan;
        }

        return returnVal;
    }

    /**
     * A static sub-string method that works the way you expect it to work.
     * 
     * <p>
     * The Java substring thing is, IMO, twisted.  This is the normal way to
     * do substrings.  Plus, this object makes the best of awkward requests
     * without throwing an exception.
     * </p>
     * 
     * <p></p>
     *
     * @param s A String object that you want to extract a sub-string from.
     *        <p>
     * @param index Where the sub-string begins. <p>
     * @param length How long you want your sub-string to be. <p>
     *
     * @return String
     */
    public static String subString(String s, int index, int length) {
        String returnVal = "";

        if (index < s.length()) {
            int RightIndex = index + length;

            if (RightIndex >= s.length()) {
                returnVal = s.substring(index);
            } else {
                returnVal = s.substring(index, RightIndex);
            }
        }

        return returnVal;
    }

    /**
     * Provided for compatibility with String and StringBuffer and the case
     * mixing Sun provides.
     * 
     * <p></p>
     *
     * @param index
     * @param length
     *
     * @return Str
     */
    public Str substring(int index, int length) {
        return get(index, length);
    }

    /**
     * Same as subString, but allows all lower case.
     * 
     * <p></p>
     *
     * @param s
     * @param index
     * @param length
     *
     * @return String
     */
    public static String substring(String s, int index, int length) {
        return subString(s, index, length);
    }

    /**
     * Get all of the substring that occurs through a particular character.
     * 
     * <p></p>
     *
     * @param index The character that marks the end of the substring.  This
     *        character is included in the substring. <p>
     *
     * @return A Str object containing the substring. <p>
     */
    public Str through(int index) {
        return get(0, index);
    }

    /**
     * Get all of the substring that occurs through a particular character.
     * 
     * <p></p>
     *
     * @param s The String object to extract the substring from. <p>
     * @param index The character that marks the end of the substring.  This
     *        character is included in the substring. <p>
     *
     * @return A String object containing the substring. <p>
     */
    public static String through(String s, int index) {
        return subString(s, 0, index);
    }

    /**
     * Regresa true si la cadena no es nula o  no esta vacia
     *
     * @param valor dato a validar
     *
     * @return boolean
     */
    public static boolean tieneValor(String valor) {
        return !((valor == null) || (valor.trim().length() == 0));
    }

    /**
     * Generate a character array that contains a copy of the string.
     * 
     * <p></p>
     *
     * @return A new char array. <p>
     */
    public char[] toCharArray() {
        char[] b = new char[len];
        int i;

        for (i = 0; i < len; i++) {
            b[i] = buffy[i];
        }

        return b;
    }

    /**
     * Try to convert this string to a double value.
     * 
     * <p></p>
     *
     * @return Zero if the value is supposed to be zero or if there were any
     *         problems. <p>
     */
    public double toDouble() {
        double d = 0.0;

        try {
            d = Double.valueOf(toString()).doubleValue();
        } catch (NumberFormatException e) {
            //          No se utiliza el error
        }

        return d;
    }

    /**
     * Try to convert this string to an integer value.
     * 
     * <p></p>
     *
     * @return Zero if the value is supposed to be zero or if there were any
     *         problems. <p>
     */
    public int toInt() {
        int i = 0;

        try {
            i = Integer.valueOf(toString()).intValue();
        } catch (NumberFormatException e) {
            //          No se utiliza el error
        }

        return i;
    }

    /**
     * All characters are forced to lower case.
     * 
     * <p></p>
     */
    public void toLower() {
        int i;

        for (i = 0; i < len; i++) {
            char c = buffy[i];

            if ((c <= 'Z') && (c >= 'A')) {
                buffy[i] = (char) (c + 32);
            }
        }
    }

    /**
     * Convertir un valor a moneda
     *
     * @param valor Cantidad a convertir
     *
     * @return Valor convertido
     */
    public static String toMoneda(double valor) 
    {
        NumberFormat mxFormat = NumberFormat.getCurrencyInstance(new Locale("es", "MX"));
        return mxFormat.format(valor);
    }

    /**
     * Convertir un valor a moneda
     *
     * @param valor Cantidad a convertir
     *
     * @return Valor convertido
     */
    public static String toMoneda(String valor) {
        String ret = valor;

        try {
            ret = tieneValor(valor) ? toMoneda(Double.parseDouble(valor)) : "$ 0.00";
        } catch (Exception e) {
        	return "$ 0.00";
        }

        return ret;
    }

    /**
     * Convert this Str object to a String object.
     * 
     * <p></p>
     *
     * @return A String object with an exact copy of your string. <p>
     */
    public String toString() {
        return new String(buffy, 0, len);
    }

    /**
     * All characters are forced to upper case.
     * 
     * <p></p>
     */
    public void toUpper() {
        int i;

        for (i = 0; i < len; i++) {
            char c = buffy[i];

            if ((c >= 'a') && (c <= 'z')) {
                buffy[i] = (char) (c - 32);
            }
        }
    }

    /**
     * Count the number of trailing digits.
     * 
     * <p>
     * only values '0' through '9' are considered.
     * </p>
     * 
     * <p></p>
     *
     * @return int
     */
    public int trailingDigits() {
        int count = 0;
        int index = length() - 1;
        boolean done = false;

        while (!done) {
            if (index < 0) {
                done = true;
            } else {
                char c = get(index);

                if (Numbers.inRange(c, '0', '9')) {
                    count++;
                    index--;
                } else {
                    done = true;
                }
            }
        }

        return count;
    }

    /**
     * Count the number of trailing digits.
     * 
     * <p>
     * Only values '0' through '9' are considered.
     * </p>
     * 
     * <p></p>
     *
     * @param s
     *
     * @return int
     */
    public static int trailingDigits(String s) {
        int count = 0;
        int index = s.length() - 1;
        boolean done = false;

        while (!done) {
            if (index < 0) {
                done = true;
            } else {
                char c = s.charAt(index);

                if (Numbers.inRange(c, '0', '9')) {
                    count++;
                    index--;
                } else {
                    done = true;
                }
            }
        }

        return count;
    }

    /**
     * Trims all leading spaces and all trailing spaces.
     * 
     * <p></p>
     */
    public void trim() {
        trimLead();
        trimTrail();
    }

    /**
     * Trims all leading spaces, no trailing spaces.
     * 
     * <p></p>
     */
    public void trimLead() {
        if (len > 0) {
            int i = 0;

            while ((i < len) && (buffy[i] == ' ')) {
                i++;
            }

            if (i > 0) {
                deleteFirst(i);
            }
        }
    }

    /**
     * Trims all leading spaces, newlines, returns and tabs.
     * 
     * <p></p>
     */
    public void trimLeadWhitespace() {
        if (len > 0) {
            int i = 0;

            while ((i < len) && (whitespace.indexOf(buffy[i]) != -1)) {
                i++;
            }

            if (i > 0) {
                deleteFirst(i);
            }
        }
    }

    /**
     * Trims all trailing spaces, no leading spaces.
     * 
     * <p></p>
     */
    public void trimTrail() {
        if (len > 0) {
            len--;

            while ((len >= 0) && (buffy[len] == ' ')) {
                len--;
            }

            len++;
        }
    }

    /**
     * Trims all characters from end of the string until a particular
     * character is encountered.
     * 
     * <p>
     * The character being searched for is also trimmed.
     * </p>
     * 
     * <p></p>
     *
     * @param c The character to search for. <p>
     */
    public void trimTrailTo(char c) {
        if (len > 0) {
            len--;

            while ((len > 0) && (buffy[len] != c)) {
                len--;
            }
        }
    }

    /**
     * Trims all trailing spaces, newlines, returns and tabs.
     * 
     * <p></p>
     */
    public void trimTrailWhitespace() {
        if (len > 0) {
            len--;

            while ((len >= 0) && (whitespace.indexOf(buffy[len]) != -1)) {
                len--;
            }

            len++;
        }
    }

    /**
     * Trims all leading spaces, newlines, returns and tabs and all trailing
     * spaces, newlines, returns and tabs.
     * 
     * <p></p>
     */
    public void trimWhitespace() {
        trimLeadWhitespace();
        trimTrailWhitespace();
    }

    /**
     * Convertir una cadena vacia a null Ej. Si cadena='' Regresa null Si
     * cadena='HOLA' Regresa 'HOLA'
     *
     * @param valor dato a convertir
     *
     * @return cadena convertida
     */
    public static String vacioToNulo(String valor) {
        return ((valor == null) || (valor.length() == 0)) ? null : valor;
    }

    /**
     * Convert a double to English ( 12.01 -> "twelve and 01/100" ).
     * 
     * <p>
     * <pre>
     *   Examples:   In          Out
     * 
     *               0.0         "zero and 00/100"
     *               23.23       "twenty-three and 23/100"
     *               12345678.90 "twelve million three hundred forty-five thousand six hundred seventy-eight and 90/100"
     *   </pre>
     * </p>
     *
     * @param x The double to convert. <p>
     *
     * @return The Str object containing the results. <p>
     */
    public static Str verboseMoney(double x) {
        Str n = new Str(moneyStr(x));
        int decimalPos = n.length() - 3;
        Str cents = n.after(decimalPos);
        n = n.before(decimalPos);

        Str returnVal = new Str();

        if (n.length() > 6) {
            int millionLen = n.length() - 6;
            returnVal.append(littleMoney(n.before(millionLen)));
            returnVal.append(" million ");
            n = n.from(millionLen);
        }

        if (n.length() > 3) {
            int thousandLen = n.length() - 3;
            returnVal.append(littleMoney(n.before(thousandLen)));
            returnVal.append(" thousand ");
            n = n.from(thousandLen);
        }

        returnVal.append(littleMoney(n));
        returnVal.append(" and " + cents + "/100");

        return returnVal;
    }

    /**
     * used by the replace stuff
     *
     * @param s
     * @param index
     */
    private void copyStringTo(String s, int index) {
        int i;

        for (i = 0; i < s.length(); i++) {
            buffy[index + i] = s.charAt(i);
        }
    }

    /**
     * DOCUMENT ME!
     *
     * @param c
     * @param index
     * @param length
     */
    private void init(char[] c, int index, int length) {
        len = 0;

        if (index < c.length) {
            if ((index + length) > c.length) {
                length = c.length - index;
            }

            testBuffyLen(length);

            int i;

            for (i = 0; i < length; i++) {
                buffy[i] = c[i + index];
            }

            len = length;
        }
    }

    /**
     * used by several other methods to make room for an insertion
     *
     * @param howMany
     * @param index
     */
    private void insertJunk(int howMany, int index) {
        int newLen = len + howMany;
        testBuffyLen(newLen);

        // move chars from index on to the right
        int i;

        for (i = len - 1; i >= index; i--) {
            buffy[i + howMany] = buffy[i];
        }

        len = newLen;
    }

    /**
     * used by the verboseMoney() method
     *
     * @param n
     *
     * @return str
     */
    private static Str littleMoney(Str n) {
        // pass in a number that is one to three digits
        Str s = new Str(); // return value

        if (n.length() == 3) {
            char c = n.get(0);

            if (c != '0') {
                s.append(numStr[atoi(c)]);
                s.append(" hundred ");
            }

            n.deleteFirst(1);
        }

        if (n.length() == 2) {
            char c = n.get(0);

            if (c == '0') {
                n.deleteFirst(1);
            } else {
                if (c == '1') {
                    s.append(numStr[n.toInt()]);
                } else {
                    s.append(tee[atoi(c) - 2]);

                    if (n.get(1) != '0') {
                        s.append('-');
                        n.deleteFirst(1);
                    }
                }
            }
        }

        if (n.length() == 1) {
            int i = atoi(n.get(0));

            if (i > 0) {
                s.append(numStr[i]);
            }
        }

        return s;
    }

    /**
     * if buffy is not big enough to hold len, buffy is grown
     *
     * @param newLen
     */
    private void testBuffyLen(int newLen) {
        if (newLen > buffy.length) {
            setCapacity(newLen + extra);
        }
    }
    
    public static boolean Valida_Alfanumerico(String str){
    	
		//boolean isValid = true;
		for (int i = 0; i < str.length(); i++) {
			// Alphanumeric must be between "0"-"9", "A"-"Z", or "a"-"z"
			if (!(((str.charAt(i) >= 48) && (str.charAt(i) <= 57)) || (str.charAt(i) == 32) || ((str.charAt(i) >= 65) && (str.charAt(i) <= 90)) || ((str.charAt(i) >= 97) && (str.charAt(i) <= 122)))) {
				return( false );
			} 
		} // END for 
		return ( true );
	}

}
