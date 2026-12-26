package yyds;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛶᲀ {
    public long[] ᛶᛴᛵᲁ;
    public int ᲈᛵᲇᛶ;

    public ᛳᛶᲀ(int i) {
        this.ᛶᛴᛵᲁ = i == 0 ? ᛶᲀᲁᲁ.ᛶᛴᛵᲁ : new long[i];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ᛳᛶᲀ) {
            ᛳᛶᲀ r8 = (ᛳᛶᲀ) obj;
            int i = r8.ᲈᛵᲇᛶ;
            int i2 = this.ᲈᛵᲇᛶ;
            if (i == i2) {
                long[] jArr = this.ᛶᛴᛵᲁ;
                long[] jArr2 = r8.ᛶᛴᛵᲁ;
                ᲁᛴᛲᲇ r0 = ᛲᛸᛸᛲ.ᛸᛴᲈᛳ(0, i2);
                int i3 = r0.ᛴᛱᛲᛵ;
                int i4 = r0.ᛲᛲᛸᲈ;
                if (i3 > i4) {
                    return true;
                }
                while (jArr[i3] == jArr2[i3]) {
                    if (i3 == i4) {
                        return true;
                    }
                    i3++;
                }
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        long[] jArr = this.ᛶᛴᛵᲁ;
        int i = this.ᲈᛵᲇᛶ;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode += Long.hashCode(jArr[i2]) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        long[] jArr = this.ᛶᛴᛵᲁ;
        int i = this.ᲈᛵᲇᛶ;
        for (int i2 = 0; i2 < i; i2++) {
            long j = jArr[i2];
            if (i2 == -1) {
                sb.append((CharSequence) "...");
                return sb.toString();
            }
            if (i2 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append(j);
        }
        sb.append((CharSequence) "]");
        return sb.toString();
    }

    public final void ᛶᛴᛵᲁ(long j) {
        int i = this.ᲈᛵᲇᛶ + 1;
        long[] jArrCopyOf = this.ᛶᛴᛵᲁ;
        if (jArrCopyOf.length < i) {
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, Math.max(i, (jArrCopyOf.length * 3) / 2));
            this.ᛶᛴᛵᲁ = jArrCopyOf;
        }
        int i2 = this.ᲈᛵᲇᛶ;
        jArrCopyOf[i2] = j;
        this.ᲈᛵᲇᛶ = i2 + 1;
    }

    public /* synthetic */ ᛳᛶᲀ() {
        this(16);
    }
}
