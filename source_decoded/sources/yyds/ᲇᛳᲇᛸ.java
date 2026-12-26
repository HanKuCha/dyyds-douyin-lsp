package yyds;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᲇᛳᲇᛸ implements Iterable, ᛸᛱᛳᛸ {
    public final int ᛲᛲᛸᲈ;
    public final int ᛴᛱᛲᛵ;
    public final int ᲁᲈᲁᛶ;

    public ᲇᛳᲇᛸ(int i, int i2, int i3) {
        if (i3 == 0) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.ᛴᛱᛲᛵ = i;
        this.ᛲᛲᛸᲈ = ᲀᛷᛷᛱ.ᲈᛴᛱᲇ(i, i2, i3);
        this.ᲁᲈᲁᛶ = i3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ᲇᛳᲇᛸ)) {
            return false;
        }
        if (isEmpty() && ((ᲇᛳᲇᛸ) obj).isEmpty()) {
            return true;
        }
        ᲇᛳᲇᛸ r3 = (ᲇᛳᲇᛸ) obj;
        return this.ᛴᛱᛲᛵ == r3.ᛴᛱᛲᛵ && this.ᛲᛲᛸᲈ == r3.ᛲᛲᛸᲈ && this.ᲁᲈᲁᛶ == r3.ᲁᲈᲁᛶ;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.ᛴᛱᛲᛵ * 31) + this.ᛲᛲᛸᲈ) * 31) + this.ᲁᲈᲁᛶ;
    }

    public boolean isEmpty() {
        int i = this.ᛲᛲᛸᲈ;
        int i2 = this.ᲁᲈᲁᛶ;
        int i3 = this.ᛴᛱᛲᛵ;
        if (i2 > 0) {
            return i3 > i;
        }
        return i3 < i;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new ᲈᲈᛵᛱ(this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ);
    }

    public String toString() {
        StringBuilder sb;
        int i = this.ᛲᛲᛸᲈ;
        int i2 = this.ᲁᲈᲁᛶ;
        int i3 = this.ᛴᛱᛲᛵ;
        if (i2 > 0) {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append("..");
            sb.append(i);
            sb.append(" step ");
            sb.append(i2);
        } else {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append(" downTo ");
            sb.append(i);
            sb.append(" step ");
            sb.append(-i2);
        }
        return sb.toString();
    }
}
