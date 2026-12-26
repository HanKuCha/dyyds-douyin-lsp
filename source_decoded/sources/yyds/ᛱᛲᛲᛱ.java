package yyds;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛲᛲᛱ {
    public int[] ᛶᛴᛵᲁ;
    public int ᲈᛵᲇᛶ;

    public ᛱᛲᛲᛱ(int i) {
        this.ᛶᛴᛵᲁ = i == 0 ? ᲈᲀᛶᛸ.ᛶᛴᛵᲁ : new int[i];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ᛱᛲᛲᛱ) {
            ᛱᛲᛲᛱ r6 = (ᛱᛲᛲᛱ) obj;
            int i = r6.ᲈᛵᲇᛶ;
            int i2 = this.ᲈᛵᲇᛶ;
            if (i == i2) {
                int[] iArr = this.ᛶᛴᛵᲁ;
                int[] iArr2 = r6.ᛶᛴᛵᲁ;
                ᲁᛴᛲᲇ r0 = ᛲᛸᛸᛲ.ᛸᛴᲈᛳ(0, i2);
                int i3 = r0.ᛴᛱᛲᛵ;
                int i4 = r0.ᛲᛲᛸᲈ;
                if (i3 > i4) {
                    return true;
                }
                while (iArr[i3] == iArr2[i3]) {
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
        int[] iArr = this.ᛶᛴᛵᲁ;
        int i = this.ᲈᛵᲇᛶ;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode += Integer.hashCode(iArr[i2]) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        int[] iArr = this.ᛶᛴᛵᲁ;
        int i = this.ᲈᛵᲇᛶ;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            if (i2 == -1) {
                sb.append((CharSequence) "...");
                return sb.toString();
            }
            if (i2 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append(i3);
        }
        sb.append((CharSequence) "]");
        return sb.toString();
    }

    public final void ᛶᛴᛵᲁ(int i) {
        int i2 = this.ᲈᛵᲇᛶ + 1;
        int[] iArrCopyOf = this.ᛶᛴᛵᲁ;
        if (iArrCopyOf.length < i2) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, Math.max(i2, (iArrCopyOf.length * 3) / 2));
            this.ᛶᛴᛵᲁ = iArrCopyOf;
        }
        int i3 = this.ᲈᛵᲇᛶ;
        iArrCopyOf[i3] = i;
        this.ᲈᛵᲇᛶ = i3 + 1;
    }

    public final void ᛸᛲᛵᲁ(int i, int i2) {
        if (i < 0 || i >= this.ᲈᛵᲇᛶ) {
            ᲀᛵᛴᛶ.ᛶᲈᛸ("Index must be between 0 and size");
            throw null;
        }
        int[] iArr = this.ᛶᛴᛵᲁ;
        int i3 = iArr[i];
        iArr[i] = i2;
    }

    public final void ᲇᛲᛲᛳ(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.ᲈᛵᲇᛶ)) {
            ᲀᛵᛴᛶ.ᛶᲈᛸ("Index must be between 0 and size");
            throw null;
        }
        int[] iArr = this.ᛶᛴᛵᲁ;
        int i3 = iArr[i];
        if (i != i2 - 1) {
            ᲁᲇᲁᲈ.ᛵᛱᛲᛴ(i, i + 1, i2, iArr, iArr);
        }
        this.ᲈᛵᲇᛶ--;
    }

    public final int ᲈᛵᲇᛶ(int i) {
        if (i >= 0 && i < this.ᲈᛵᲇᛶ) {
            return this.ᛶᛴᛵᲁ[i];
        }
        ᲀᛵᛴᛶ.ᛶᲈᛸ("Index must be between 0 and size");
        throw null;
    }

    public /* synthetic */ ᛱᛲᛲᛱ() {
        this(16);
    }
}
