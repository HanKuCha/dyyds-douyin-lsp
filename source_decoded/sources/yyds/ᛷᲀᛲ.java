package yyds;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲀᛲ {
    public final byte ᛶᛴᛵᲁ;
    public final int ᛸᛲᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final String ᲈᛵᲇᛶ;
    public static final ᛷᲀᛲ ᲇᛸᛵᛶ = new ᛷᲀᛲ(0, 0, 1, "VZCBSIFJD");
    public static final ᛷᲀᛲ ᛴᛱᛲᛵ = new ᛷᲀᛲ(1, 1, 2, "VZCBSIFJD");
    public static final ᛷᲀᛲ ᛲᛲᛸᲈ = new ᛷᲀᛲ(2, 2, 3, "VZCBSIFJD");
    public static final ᛷᲀᛲ ᲁᲈᲁᛶ = new ᛷᲀᛲ(3, 3, 4, "VZCBSIFJD");
    public static final ᛷᲀᛲ ᛸᛳᛱᛷ = new ᛷᲀᛲ(4, 4, 5, "VZCBSIFJD");
    public static final ᛷᲀᛲ ᲀᛵᛵᲁ = new ᛷᲀᛲ(5, 5, 6, "VZCBSIFJD");
    public static final ᛷᲀᛲ ᛷᲈᛸᲀ = new ᛷᲀᛲ(6, 6, 7, "VZCBSIFJD");
    public static final ᛷᲀᛲ ᲁᲈᛳᛸ = new ᛷᲀᛲ(7, 7, 8, "VZCBSIFJD");
    public static final ᛷᲀᛲ ᛶᛲᲁᲀ = new ᛷᲀᛲ(8, 8, 9, "VZCBSIFJD");

    /* JADX WARN: Multi-variable type inference failed */
    public ᛷᲀᛲ(int i, int i2, int i3, String str) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = str;
        this.ᲇᛲᛲᛳ = i2;
        this.ᛸᛲᛵᲁ = i3;
    }

    public static ᛷᲀᛲ ᛲᛲᛸᲈ(Class cls) {
        if (!cls.isPrimitive()) {
            StringBuilder sb = new StringBuilder();
            ᛶᛴᛵᲁ(cls, sb);
            String string = sb.toString();
            return ᲁᲈᲁᛶ(string, 0, string.length());
        }
        if (cls == Integer.TYPE) {
            return ᲀᛵᛵᲁ;
        }
        if (cls == Void.TYPE) {
            return ᲇᛸᛵᛶ;
        }
        if (cls == Boolean.TYPE) {
            return ᛴᛱᛲᛵ;
        }
        if (cls == Byte.TYPE) {
            return ᲁᲈᲁᛶ;
        }
        if (cls == Character.TYPE) {
            return ᛲᛲᛸᲈ;
        }
        if (cls == Short.TYPE) {
            return ᛸᛳᛱᛷ;
        }
        if (cls == Double.TYPE) {
            return ᛶᛲᲁᲀ;
        }
        if (cls == Float.TYPE) {
            return ᛷᲈᛸᲀ;
        }
        if (cls == Long.TYPE) {
            return ᲁᲈᛳᛸ;
        }
        throw new AssertionError();
    }

    public static String ᛴᛱᛲᛵ(Method method) {
        StringBuilder sb = new StringBuilder();
        sb.append('(');
        for (Class<?> cls : method.getParameterTypes()) {
            ᛶᛴᛵᲁ(cls, sb);
        }
        sb.append(')');
        ᛶᛴᛵᲁ(method.getReturnType(), sb);
        return sb.toString();
    }

    public static void ᛶᛴᛵᲁ(Class cls, StringBuilder sb) {
        char c;
        while (cls.isArray()) {
            sb.append('[');
            cls = cls.getComponentType();
        }
        if (!cls.isPrimitive()) {
            sb.append('L');
            sb.append(ᲇᛸᛵᛶ(cls));
            sb.append(';');
            return;
        }
        if (cls == Integer.TYPE) {
            c = 'I';
        } else if (cls == Void.TYPE) {
            c = 'V';
        } else if (cls == Boolean.TYPE) {
            c = 'Z';
        } else if (cls == Byte.TYPE) {
            c = 'B';
        } else if (cls == Character.TYPE) {
            c = 'C';
        } else if (cls == Short.TYPE) {
            c = 'S';
        } else if (cls == Double.TYPE) {
            c = 'D';
        } else if (cls == Float.TYPE) {
            c = 'F';
        } else {
            if (cls != Long.TYPE) {
                throw new AssertionError();
            }
            c = 'J';
        }
        sb.append(c);
    }

    public static ᛷᲀᛲ ᲁᲈᲁᛶ(String str, int i, int i2) {
        char cCharAt = str.charAt(i);
        if (cCharAt == '(') {
            return new ᛷᲀᛲ(11, i, i2, str);
        }
        if (cCharAt == 'F') {
            return ᛷᲈᛸᲀ;
        }
        if (cCharAt == 'L') {
            return new ᛷᲀᛲ(10, i + 1, i2 - 1, str);
        }
        if (cCharAt == 'S') {
            return ᛸᛳᛱᛷ;
        }
        if (cCharAt == 'V') {
            return ᲇᛸᛵᛶ;
        }
        if (cCharAt == 'I') {
            return ᲀᛵᛵᲁ;
        }
        if (cCharAt == 'J') {
            return ᲁᲈᛳᛸ;
        }
        if (cCharAt == 'Z') {
            return ᛴᛱᛲᛵ;
        }
        if (cCharAt == '[') {
            return new ᛷᲀᛲ(9, i, i2, str);
        }
        switch (cCharAt) {
            case 'B':
                return ᲁᲈᲁᛶ;
            case 'C':
                return ᛲᛲᛸᲈ;
            case 'D':
                return ᛶᛲᲁᲀ;
            default:
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Invalid descriptor: ".concat(str));
                return null;
        }
    }

    public static int ᲇᛲᛲᛳ(String str) {
        char cCharAt = str.charAt(1);
        int i = 1;
        int i2 = 1;
        while (cCharAt != ')') {
            if (cCharAt == 'J' || cCharAt == 'D') {
                i++;
                i2 += 2;
            } else {
                while (str.charAt(i) == '[') {
                    i++;
                }
                int iMax = i + 1;
                if (str.charAt(i) == 'L') {
                    iMax = Math.max(iMax, str.indexOf(59, iMax) + 1);
                }
                i2++;
                i = iMax;
            }
            cCharAt = str.charAt(i);
        }
        char cCharAt2 = str.charAt(i + 1);
        if (cCharAt2 == 'V') {
            return i2 << 2;
        }
        return (i2 << 2) | ((cCharAt2 == 'J' || cCharAt2 == 'D') ? 2 : 1);
    }

    public static String ᲇᛸᛵᛶ(Class cls) {
        return cls.getName().replace('.', '/');
    }

    public static int ᲈᛵᲇᛶ(String str) {
        int i = 0;
        int iMax = 1;
        while (str.charAt(iMax) != ')') {
            while (str.charAt(iMax) == '[') {
                iMax++;
            }
            int i2 = iMax + 1;
            iMax = str.charAt(iMax) == 'L' ? Math.max(i2, str.indexOf(59, i2) + 1) : i2;
            i++;
        }
        return i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛷᲀᛲ)) {
            return false;
        }
        ᛷᲀᛲ r6 = (ᛷᲀᛲ) obj;
        byte b = this.ᛶᛴᛵᲁ;
        if (b == 12) {
            b = 10;
        }
        byte b2 = r6.ᛶᛴᛵᲁ;
        if (b != (b2 != 12 ? b2 : (byte) 10)) {
            return false;
        }
        int i = r6.ᲇᛲᛲᛳ;
        int i2 = r6.ᛸᛲᛵᲁ;
        int i3 = this.ᛸᛲᛵᲁ;
        int i4 = this.ᲇᛲᛲᛳ;
        if (i3 - i4 != i2 - i) {
            return false;
        }
        while (i4 < i3) {
            if (this.ᲈᛵᲇᛶ.charAt(i4) != r6.ᲈᛵᲇᛶ.charAt(i)) {
                return false;
            }
            i4++;
            i++;
        }
        return true;
    }

    public final int hashCode() {
        byte b = this.ᛶᛴᛵᲁ;
        int iCharAt = (b == 12 ? (byte) 10 : b) * 13;
        if (b >= 9) {
            for (int i = this.ᲇᛲᛲᛳ; i < this.ᛸᛲᛵᲁ; i++) {
                iCharAt = (this.ᲈᛵᲇᛶ.charAt(i) + iCharAt) * 17;
            }
        }
        return iCharAt;
    }

    public final String toString() {
        return ᛸᛲᛵᲁ();
    }

    public final String ᛸᛲᛵᲁ() {
        String str = this.ᲈᛵᲇᛶ;
        int i = this.ᛸᛲᛵᲁ;
        int i2 = this.ᲇᛲᛲᛳ;
        byte b = this.ᛶᛴᛵᲁ;
        if (b == 10) {
            return str.substring(i2 - 1, i + 1);
        }
        return b == 12 ? ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("L", str.substring(i2, i), ";") : str.substring(i2, i);
    }
}
