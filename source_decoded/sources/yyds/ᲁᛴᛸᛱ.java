package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract /* synthetic */ class ᲁᛴᛸᛱ {
    public static /* synthetic */ byte ᛲᛲᛸᲈ(int i) {
        if (i == 1) {
            return (byte) 0;
        }
        if (i == 2) {
            return (byte) 1;
        }
        if (i == 3) {
            return (byte) 2;
        }
        if (i == 4) {
            return (byte) 3;
        }
        throw null;
    }

    public static String ᛲᛴᲁᛷ(StringBuilder sb, String str, char c) {
        sb.append(str);
        sb.append(c);
        return sb.toString();
    }

    public static /* synthetic */ String ᛲᲀᛳᛶ(int i) {
        if (i == 1) {
            return "Measuring";
        }
        if (i == 2) {
            return "LookaheadMeasuring";
        }
        if (i == 3) {
            return "LayingOut";
        }
        if (i != 4) {
            return i != 5 ? "null" : "Idle";
        }
        return "LookaheadLayingOut";
    }

    public static /* synthetic */ String ᛳᲈᲁᛲ(int i) {
        switch (i) {
            case 1:
                return "BEGIN_ARRAY";
            case 2:
                return "END_ARRAY";
            case 3:
                return "BEGIN_OBJECT";
            case 4:
                return "END_OBJECT";
            case 5:
                return "NAME";
            case 6:
                return "STRING";
            case 7:
                return "NUMBER";
            case 8:
                return "BOOLEAN";
            case 9:
                return "NULL";
            case 10:
                return "END_DOCUMENT";
            default:
                return "null";
        }
    }

    public static /* synthetic */ byte ᛴᛱᛲᛵ(int i) {
        switch (i) {
            case 1:
                return (byte) 0;
            case 2:
                return (byte) 1;
            case 3:
                return (byte) 2;
            case 4:
                return (byte) 3;
            case 5:
                return (byte) 4;
            case 6:
                return (byte) 5;
            case 7:
                return (byte) 6;
            case 8:
                return (byte) 7;
            case 9:
                return (byte) 8;
            case 10:
                return (byte) 9;
            case 11:
                return (byte) 10;
            case 12:
                return (byte) 11;
            case 13:
                return (byte) 12;
            case 14:
                return (byte) 13;
            default:
                throw null;
        }
    }

    public static StringBuilder ᛵᛷᛶ(String str, int i, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    public static void ᛵᲇᛴᲇ(StringBuilder sb, int i, long j) {
        sb.append(i);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j));
    }

    public static void ᛶᛱᛳᛸ(StringBuilder sb, boolean z, long j) {
        sb.append(z);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j));
    }

    public static String ᛶᛲᲁᲀ(long j, StringBuilder sb) {
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j));
        return sb.toString();
    }

    public static int ᛶᛴᛵᲁ(char[] cArr) {
        short s;
        int i = 0;
        for (char c : cArr) {
            int[] iArr = ᲁᛸᛵᛴ.ᛳᲈᲁᛲ(7);
            int length = iArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    s = 0;
                    break;
                }
                int i3 = iArr[i2];
                if (ᲇᛸᛵᛶ(i3) == c) {
                    s = ᛸᛲᛵᲁ(i3);
                    break;
                }
                i2++;
            }
            i |= s;
        }
        return i;
    }

    public static String ᛷᲈᛸᲀ(int i, int i2, String str, String str2) {
        return str + i + str2 + i2;
    }

    public static /* synthetic */ short ᛸᛲᛵᲁ(int i) {
        switch (i) {
            case 1:
                return (short) 1;
            case 2:
                return (short) 2;
            case 3:
                return (short) 4;
            case 4:
                return (short) 8;
            case 5:
                return (short) 32;
            case 6:
                return (short) 64;
            case 7:
                return (short) 256;
            default:
                throw null;
        }
    }

    public static int ᛸᛳᛱᛷ(int i, int i2, long j) {
        return (Long.hashCode(j) + i) * i2;
    }

    public static void ᛸᛳᛶᲁ(int i, int i2, int i3, int i4, int i5) {
        ᛴᛵᲈᛷ.ᛶᛴᛵᲁ(i);
        ᛴᛵᲈᛷ.ᛶᛴᛵᲁ(i2);
        ᛴᛵᲈᛷ.ᛶᛴᛵᲁ(i3);
        ᛴᛵᲈᛷ.ᛶᛴᛵᲁ(i4);
        ᛴᛵᲈᛷ.ᛶᛴᛵᲁ(i5);
    }

    public static void ᛸᛴᲈᛳ(StringBuilder sb, long j, long j2) {
        sb.append(j);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2));
    }

    public static int ᲀᛵᛵᲁ(String str, int i, int i2) {
        return (str.hashCode() + i) * i2;
    }

    public static String ᲁᛱᲇᛳ(String str, int i, String str2) {
        return str + i + str2;
    }

    public static void ᲁᛵᲀᛵ(long j, Object obj, ArrayList arrayList, String str) {
        ᲁᛵᛵᲈ.ᲀᲈᛳᲁ(arrayList, str, ᲁᛵᛵᲈ.ᛸᛲᲁᲀ(obj, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j)));
    }

    public static String ᲁᲈᛳᛸ(int i, String str) {
        return str + i;
    }

    public static int ᲁᲈᲁᛶ(int i, int i2, int i3) {
        return (Integer.hashCode(i) + i2) * i3;
    }

    public static String ᲇᛲᛲᛳ(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isLetter(cCharAt)) {
                if (Character.isUpperCase(cCharAt)) {
                    break;
                }
                char upperCase = Character.toUpperCase(cCharAt);
                if (i == 0) {
                    return upperCase + str.substring(1);
                }
                return str.substring(0, i) + upperCase + str.substring(i + 1);
            }
        }
        return str;
    }

    public static /* synthetic */ char ᲇᛸᛵᛶ(int i) {
        switch (i) {
            case 1:
                return 'd';
            case 2:
                return 'i';
            case 3:
                return 'x';
            case 4:
                return 'm';
            case 5:
                return 's';
            case 6:
                return 'u';
            case 7:
                return 'U';
            default:
                throw null;
        }
    }

    public static String ᲇᲈᛱᛵ(StringBuilder sb, String str, long j) {
        sb.append(str);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j));
        return sb.toString();
    }

    public static void ᲇᲈᛷᲈ(ᲇᛴᲀᲁ r0, long j, long j2) {
        r0.getClass();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
    }

    public static void ᲈᛴᛱᲇ(StringBuilder sb, String str, long j) {
        sb.append(str);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j));
    }

    public static String ᲈᛵᲇᛶ(String str, char c) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isUpperCase(cCharAt) && sb.length() != 0) {
                sb.append(c);
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    public static void ᲈᛶᛱᛳ(StringBuilder sb, float f, long j) {
        sb.append(f);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j));
    }
}
