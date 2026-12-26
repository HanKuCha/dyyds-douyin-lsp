package yyds;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛵᛳᛴᛸ {
    public static final TimeZone ᛶᛴᛵᲁ = TimeZone.getTimeZone("UTC");

    public static boolean ᛶᛴᛵᲁ(String str, int i, char c) {
        return i < str.length() && str.charAt(i) == c;
    }

    public static int ᲇᛲᛲᛳ(String str, int i, int i2) {
        int i3;
        int i4;
        if (i < 0 || i2 > str.length() || i > i2) {
            throw new NumberFormatException(str);
        }
        if (i < i2) {
            i4 = i + 1;
            int iDigit = Character.digit(str.charAt(i), 10);
            if (iDigit < 0) {
                throw new NumberFormatException("Invalid number: ".concat(str.substring(i, i2)));
            }
            i3 = -iDigit;
        } else {
            i3 = 0;
            i4 = i;
        }
        while (i4 < i2) {
            int i5 = i4 + 1;
            int iDigit2 = Character.digit(str.charAt(i4), 10);
            if (iDigit2 < 0) {
                throw new NumberFormatException("Invalid number: ".concat(str.substring(i, i2)));
            }
            i3 = (i3 * 10) - iDigit2;
            i4 = i5;
        }
        return -i3;
    }

    public static Date ᲈᛵᲇᛶ(String str, ParsePosition parsePosition) throws ParseException {
        String str2;
        int i;
        int i2;
        int i3;
        char cCharAt;
        int length;
        int length2;
        try {
            int index = parsePosition.getIndex();
            int i4 = index + 4;
            int i5 = ᲇᛲᛲᛳ(str, index, i4);
            if (ᛶᛴᛵᲁ(str, i4, '-')) {
                i4 = index + 5;
            }
            int i6 = i4 + 2;
            int i7 = ᲇᛲᛲᛳ(str, i4, i6);
            if (ᛶᛴᛵᲁ(str, i6, '-')) {
                i6 = i4 + 3;
            }
            int i8 = i6 + 2;
            int i9 = ᲇᛲᛲᛳ(str, i6, i8);
            int i10 = 0;
            if (ᛶᛴᛵᲁ(str, i8, 'T')) {
                int i11 = i6 + 5;
                i10 = ᲇᛲᛲᛳ(str, i6 + 3, i11);
                if (ᛶᛴᛵᲁ(str, i11, ':')) {
                    i11 = i6 + 6;
                }
                int i12 = i11 + 2;
                int i13 = ᲇᛲᛲᛳ(str, i11, i12);
                if (ᛶᛴᛵᲁ(str, i12, ':')) {
                    i12 = i11 + 3;
                }
                if (str.length() <= i12 || (cCharAt = str.charAt(i12)) == 'Z' || cCharAt == '+' || cCharAt == '-') {
                    i = 0;
                    i2 = 0;
                    i8 = i12;
                } else {
                    int i14 = i12 + 2;
                    i2 = ᲇᛲᛲᛳ(str, i12, i14);
                    if (i2 > 59 && i2 < 63) {
                        i2 = 59;
                    }
                    if (ᛶᛴᛵᲁ(str, i14, '.')) {
                        int i15 = i12 + 3;
                        int i16 = i12 + 4;
                        while (true) {
                            if (i16 >= str.length()) {
                                length = str.length();
                                break;
                            }
                            char cCharAt2 = str.charAt(i16);
                            if (cCharAt2 < '0' || cCharAt2 > '9') {
                                length = i16;
                                break;
                            }
                            i16++;
                        }
                        int iMin = Math.min(length, i12 + 6);
                        i = ᲇᛲᛲᛳ(str, i15, iMin);
                        int i17 = iMin - i15;
                        if (i17 == 1) {
                            i *= 100;
                        } else if (i17 == 2) {
                            i *= 10;
                        }
                        i8 = length;
                    } else {
                        i10 = i10;
                        i8 = i14;
                        i3 = i13;
                        i = 0;
                    }
                }
                i3 = i13;
            } else {
                if (str.length() <= i8) {
                    GregorianCalendar gregorianCalendar = new GregorianCalendar(i5, i7 - 1, i9);
                    gregorianCalendar.setLenient(false);
                    parsePosition.setIndex(i8);
                    return gregorianCalendar.getTime();
                }
                i3 = 0;
                i = 0;
                i2 = 0;
            }
            if (str.length() <= i8) {
                throw new IllegalArgumentException("No time zone indicator");
            }
            char cCharAt3 = str.charAt(i8);
            TimeZone timeZone = ᛶᛴᛵᲁ;
            if (cCharAt3 == 'Z') {
                length2 = i8 + 1;
            } else {
                if (cCharAt3 != '+' && cCharAt3 != '-') {
                    throw new IndexOutOfBoundsException("Invalid time zone indicator '" + cCharAt3 + "'");
                }
                String strSubstring = str.substring(i8);
                if (strSubstring.length() < 5) {
                    strSubstring = strSubstring + "00";
                }
                length2 = i8 + strSubstring.length();
                if (!strSubstring.equals("+0000") && !strSubstring.equals("+00:00")) {
                    String str3 = "GMT" + strSubstring;
                    timeZone = TimeZone.getTimeZone(str3);
                    String id = timeZone.getID();
                    if (!id.equals(str3) && !id.replace(":", "").equals(str3)) {
                        throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + str3 + " given, resolves to " + timeZone.getID());
                    }
                }
            }
            GregorianCalendar gregorianCalendar2 = new GregorianCalendar(timeZone);
            gregorianCalendar2.setLenient(false);
            gregorianCalendar2.set(1, i5);
            gregorianCalendar2.set(2, i7 - 1);
            gregorianCalendar2.set(5, i9);
            gregorianCalendar2.set(11, i10);
            gregorianCalendar2.set(12, i3);
            gregorianCalendar2.set(13, i2);
            gregorianCalendar2.set(14, i);
            parsePosition.setIndex(length2);
            return gregorianCalendar2.getTime();
        } catch (IllegalArgumentException | IndexOutOfBoundsException e) {
            if (str == null) {
                str2 = null;
            } else {
                str2 = "\"" + str + '\"';
            }
            String message = e.getMessage();
            if (message == null || message.isEmpty()) {
                message = "(" + e.getClass().getName() + ")";
            }
            ParseException parseException = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException.initCause(e);
            throw parseException;
        }
    }
}
