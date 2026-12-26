package yyds;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲁᲇᲁᲈ extends ᛱᛶᲀᲁ {
    public static String ᛲᲁᛷᛶ(byte[] bArr, String str, ᲀᛸᲁᛱ r9) {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i = 0;
        for (byte b : bArr) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) str);
            }
            sb.append((CharSequence) r9.ᲁᲈᲁᛶ(Byte.valueOf(b)));
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static void ᛳᛱᲈᛳ(Object[] objArr) {
        Arrays.fill(objArr, 0, objArr.length, (Object) null);
    }

    public static void ᛳᲁᲇ(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = bArr.length;
        }
        System.arraycopy(bArr, i2, bArr2, i, i3 - i2);
    }

    public static void ᛴᛸᲁᛷ(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = objArr.length;
        }
        System.arraycopy(objArr, i, objArr2, 0, i2 - i);
    }

    public static void ᛵᛱᛲᛴ(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        System.arraycopy(iArr, i2, iArr2, i, i3 - i2);
    }

    public static byte[] ᛶᛱᛸᛲ(byte[] bArr, int i, int i2) {
        ᛱᛶᲀᲁ.ᛸᛳᛱᛷ(i2, bArr.length);
        return Arrays.copyOfRange(bArr, i, i2);
    }

    public static void ᛶᛲᲈᲈ(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        System.arraycopy(objArr, i2, objArr2, i, i3 - i2);
    }

    public static void ᛶᛵ(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = iArr.length;
        }
        System.arraycopy(iArr, 0, iArr2, i, i2);
    }

    public static void ᛶᛷᛷᛶ(long j, long[] jArr) {
        Arrays.fill(jArr, 0, jArr.length, j);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0011 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:9:0x000f A[RETURN] */
    public static boolean ᛷᲀᛴᛱ(char[] cArr, char c) {
        int length = cArr.length;
        int i = 0;
        while (i < length) {
            if (c == cArr[i]) {
                if (i >= 0) {
                    return true;
                }
                return false;
            }
            i++;
        }
        i = -1;
        if (i >= 0) {
            return true;
        }
        return false;
    }

    public static Object ᛷᲀᛸᛶ(Object[] objArr) {
        if (objArr.length == 0) {
            return null;
        }
        return objArr[0];
    }

    public static int ᛷᲇᛲᛷ(Object obj, Object[] objArr) {
        int i = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i < length) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i < length2) {
            if (obj.equals(objArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static Object ᛸᛲᛱᲀ(Object[] objArr) {
        if (objArr.length == 1) {
            return objArr[0];
        }
        return null;
    }

    public static Object[] ᛸᛲᲁᲀ(Object[] objArr, int i, int i2) {
        ᛱᛶᲀᲁ.ᛸᛳᛱᛷ(i2, objArr.length);
        return Arrays.copyOfRange(objArr, i, i2);
    }

    public static List ᛸᲀᲇᛲ(Object[] objArr) {
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? Arrays.asList(Arrays.copyOf(objArr, objArr.length)) : Collections.singletonList(objArr[0]);
        }
        return ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
    }

    public static byte[] ᛸᲁᲈᲀ(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int length2 = bArr2.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, length + length2);
        System.arraycopy(bArr2, 0, bArrCopyOf, length, length2);
        return bArrCopyOf;
    }

    public static void ᲀᛱᛶ(byte[] bArr, byte b) {
        Arrays.fill(bArr, 0, bArr.length, b);
    }

    public static String ᲀᛷᛲᲈ(Object[] objArr, ᲀᛸᲁᛱ r8, int i) {
        String str = (i & 1) != 0 ? ", " : "";
        String str2 = (i & 2) != 0 ? "" : "innermostOf(";
        String str3 = (i & 4) == 0 ? ")" : "";
        if ((i & 32) != 0) {
            r8 = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str2);
        int i2 = 0;
        for (Object obj : objArr) {
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) str);
            }
            ᛳᲁᛲᲁ.ᛴᛱᛲᛵ(sb, obj, r8);
        }
        sb.append((CharSequence) str3);
        return sb.toString();
    }

    public static ᲁᛳᛷᛲ ᲁᛱᲀᲈ(Object[] objArr) {
        return objArr.length == 0 ? ᲁᲀ.ᛶᛴᛵᲁ : new ᛵᛴᛲᛷ(objArr, (byte) 0);
    }

    public static void ᲁᛳᛵᲀ(long[] jArr, long[] jArr2, int i, int i2, int i3) {
        System.arraycopy(jArr, i2, jArr2, i, i3 - i2);
    }

    public static void ᲇᛱᲈᛵ(byte[] bArr, byte[] bArr2, int i, int i2, int i3) {
        System.arraycopy(bArr, i2, bArr2, i, i3 - i2);
    }

    public static Object ᲇᛳᛸᛱ(int i, Object[] objArr) {
        if (i < 0 || i >= objArr.length) {
            return null;
        }
        return objArr[i];
    }

    public static Object ᲈᛴᛸᲀ(Object[] objArr) {
        int length = objArr.length;
        if (length == 0) {
            ᛶᲀᲁᛲ.ᲁᛵᲀᛵ("Array is empty.");
            return null;
        }
        if (length == 1) {
            return objArr[0];
        }
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Array has more than one element.");
        return null;
    }
}
