package yyds;

import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛳᛸᲈ implements Iterable, ᛸᛱᛳᛸ {
    public static final ᛱᛳᛸᲈ ᛲᛲᛸᲈ = new ᛱᛳᛸᲈ(new String[0]);
    public final String[] ᛴᛱᛲᛵ;

    public ᛱᛳᛸᲈ(String[] strArr) {
        this.ᛴᛱᛲᛵ = strArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ᛱᛳᛸᲈ) {
            return Arrays.equals(this.ᛴᛱᛲᛵ, ((ᛱᛳᛸᲈ) obj).ᛴᛱᛲᛵ);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.ᛴᛱᛲᛵ);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int size = size();
        ᲇᲀᛶᛲ[] r1 = new ᲇᲀᛶᛲ[size];
        for (int i = 0; i < size; i++) {
            r1[i] = new ᲇᲀᛶᛲ(ᛸᲁᛴᛵ.ᛲᛲᛸᲈ(this, i), ᛸᲁᛴᛵ.ᛸᛳᛱᛷ(this, i));
        }
        return new ᲈᛴᛸᲀ(r1, (byte) 1);
    }

    public final int size() {
        return this.ᛴᛱᛲᛵ.length / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i = 0; i < size; i++) {
            String str = ᛸᲁᛴᛵ.ᛲᛲᛸᲈ(this, i);
            String str2 = ᛸᲁᛴᛵ.ᛸᛳᛱᛷ(this, i);
            sb.append(str);
            sb.append(": ");
            if (ᛷᲇᛱᛳ.ᲀᛵᛵᲁ(str)) {
                str2 = "██";
            }
            sb.append(str2);
            sb.append("\n");
        }
        return sb.toString();
    }

    public final String ᛶᛴᛵᲁ(String str) {
        String[] strArr = this.ᛴᛱᛲᛵ;
        int length = strArr.length - 2;
        int i = ᲀᛷᛷᛱ.ᲈᛴᛱᲇ(length, 0, -2);
        if (i > length) {
            return null;
        }
        while (!str.equalsIgnoreCase(strArr[length])) {
            if (length == i) {
                return null;
            }
            length -= 2;
        }
        return strArr[length + 1];
    }
}
