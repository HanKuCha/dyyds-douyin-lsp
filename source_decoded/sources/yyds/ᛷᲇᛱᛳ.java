package yyds;

import java.io.Closeable;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛷᲇᛱᛳ {
    public static final byte[] ᛶᛴᛵᲁ = new byte[0];
    public static final ᛶᲈᛳ ᲈᛵᲇᛶ;

    static {
        ᲈᲇᛱᲈ[] r1 = {ᛱᲈᛳᛲ.ᲁᲈᲁᛶ("efbbbf"), ᛱᲈᛳᛲ.ᲁᲈᲁᛶ("feff"), ᛱᲈᛳᛲ.ᲁᲈᲁᛶ("fffe0000"), ᛱᲈᛳᛲ.ᲁᲈᲁᛶ("fffe"), ᛱᲈᛳᛲ.ᲁᲈᲁᛶ("0000feff")};
        ArrayList arrayList = new ArrayList(new ᛳᛵᛲᛱ(r1, false));
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList2.add(-1);
        }
        int i2 = 0;
        int i3 = 0;
        while (i2 < 5) {
            arrayList2.set(ᛸᲁᛴᛵ.ᲇᛲᛲᛳ(arrayList, r1[i2]), Integer.valueOf(i3));
            i2++;
            i3++;
        }
        if (((ᲈᲇᛱᲈ) arrayList.get(0)).ᲈᛵᲇᛶ() <= 0) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("the empty byte string is not a supported option");
            return;
        }
        int i4 = 0;
        while (i4 < arrayList.size()) {
            ᲈᲇᛱᲈ r3 = (ᲈᲇᛱᲈ) arrayList.get(i4);
            int i5 = i4 + 1;
            int i6 = i5;
            while (i6 < arrayList.size()) {
                ᲈᲇᛱᲈ r7 = (ᲈᲇᛱᲈ) arrayList.get(i6);
                r7.getClass();
                if (!r7.ᛲᛲᛸᲈ(r3, r3.ᲈᛵᲇᛶ())) {
                    break;
                }
                if (r7.ᲈᛵᲇᛶ() == r3.ᲈᛵᲇᛶ()) {
                    throw new IllegalArgumentException(("duplicate option: " + r7).toString());
                }
                if (((Number) arrayList2.get(i6)).intValue() > ((Number) arrayList2.get(i4)).intValue()) {
                    arrayList.remove(i6);
                    ((Number) arrayList2.remove(i6)).intValue();
                } else {
                    i6++;
                }
            }
            i4 = i5;
        }
        ᲀᛷᛴᛴ r4 = new ᲀᛷᛴᛴ();
        ᛲᛸᛸᛲ.ᛶᛴᛵᲁ(0L, r4, 0, arrayList, 0, arrayList.size(), arrayList2);
        int i7 = (int) (r4.ᛲᛲᛸᲈ / 4);
        int[] iArr = new int[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            iArr[i8] = r4.ᛲᛴᲁᛷ();
        }
        ᲈᛵᲇᛶ = new ᛶᲈᛳ((ᲈᲇᛱᲈ[]) Arrays.copyOf(r1, 5), iArr);
    }

    public static final int ᛲᛲᛸᲈ(String str, int i, int i2) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int ᛴᛱᛲᛵ(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (ᛸᲁᛴᛵ.ᲀᛵᛵᲁ(cCharAt, 31) <= 0 || ᛸᲁᛴᛵ.ᲀᛵᛵᲁ(cCharAt, 127) >= 0) {
                return i;
            }
        }
        return -1;
    }

    public static final int ᛶᛲᲁᲀ(ᲀᛷᛴᛴ r3) throws EOFException {
        int i = 0;
        while (!r3.ᲈᛵᲇᛶ() && r3.ᲇᛲᛲᛳ(0L) == 61) {
            i++;
            r3.ᲇᛸᛵᛶ();
        }
        return i;
    }

    public static final void ᛶᛴᛵᲁ(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException("length=" + j + ", offset=" + j2 + ", count=" + j2);
        }
    }

    public static final int ᛷᲈᛸᲀ(char c) {
        if ('0' <= c && c < ':') {
            return c - '0';
        }
        if ('a' <= c && c < 'g') {
            return c - 'W';
        }
        if ('A' > c || c >= 'G') {
            return -1;
        }
        return c - '7';
    }

    public static final int ᛸᛲᛵᲁ(String str, char c, int i, int i2) {
        while (i < i2) {
            if (str.charAt(i) == c) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final String[] ᛸᛳᛱᛷ(String[] strArr, String[] strArr2, Comparator comparator) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : strArr2) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean ᲀᛵᛵᲁ(String str) {
        return str.equalsIgnoreCase("Authorization") || str.equalsIgnoreCase("Cookie") || str.equalsIgnoreCase("Proxy-Authorization") || str.equalsIgnoreCase("Set-Cookie");
    }

    public static final int ᲁᛱᲇᛳ(int i, String str) {
        if (str == null) {
            return i;
        }
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static final int ᲁᲈᛳᛸ(ᲁᛴᛸᛳ r2) {
        return ((r2.ᛸᛲᛵᲁ() & 255) << 16) | ((r2.ᛸᛲᛵᲁ() & 255) << 8) | (r2.ᛸᛲᛵᲁ() & 255);
    }

    public static final int ᲁᲈᲁᛶ(String str, int i, int i2) {
        int i3 = i2 - 1;
        if (i <= i3) {
            while (true) {
                char cCharAt = str.charAt(i3);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i3 + 1;
                }
                if (i3 == i) {
                    break;
                }
                i3--;
            }
        }
        return i;
    }

    public static final int ᲇᛲᛲᛳ(int i, int i2, String str, String str2) {
        while (i < i2) {
            if (ᛷᛶᲈᛳ.ᛳᲁᲇ(str2, str.charAt(i))) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final boolean ᲇᛸᛵᛶ(String[] strArr, String[] strArr2, Comparator comparator) {
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                for (String str2 : strArr2) {
                    if (comparator.compare(str, str2) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final void ᲈᛵᲇᛶ(Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception unused) {
        }
    }
}
