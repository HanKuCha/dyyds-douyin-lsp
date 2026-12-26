package yyds;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛶᛵᲁ implements ᲁᛱᲈᛷ, ᲇᲁᛶᛱ {
    public final ᛴᛳᛷᛶ ᛶᛴᛵᲁ;
    public final ᛵᛳᛵ ᲈᛵᲇᛶ;

    public ᲇᛶᛵᲁ(ᛴᛳᛷᛶ r1, ᛵᛳᛵ r2) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲇᛶᛵᲁ)) {
            return false;
        }
        ᲇᛶᛵᲁ r3 = (ᲇᛶᛵᲁ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        return Float.hashCode(this.ᲈᛵᲇᛶ.ᛶᛴᛵᲁ) + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    public final String toString() {
        return "RowMeasurePolicy(horizontalArrangement=" + this.ᛶᛴᛵᲁ + ", verticalAlignment=" + this.ᲈᛵᲇᛶ + ')';
    }

    @Override // yyds.ᲁᛱᲈᛷ
    public final ᛸᛳᛸᛷ ᛴᛱᛲᛵ(ᛱ r11, List list, long j) {
        return ᛵᛳᲁᲈ.ᲁᛵᲀᛵ(this, ᛴᲁᛸᛵ.ᛸᛳᛱᛷ(j), ᛴᲁᛸᛵ.ᲁᲈᲁᛶ(j), ᛴᲁᛸᛵ.ᛲᛲᛸᲈ(j), ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(j), r11.ᛲᲀᛳᛶ(this.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ()), r11, list, new ᛳᛱ[list.size()], list.size());
    }

    @Override // yyds.ᲇᲁᛶᛱ
    public final int ᛶᛴᛵᲁ(ᛳᛱ r1) {
        return r1.ᛲᛲᛸᲈ;
    }

    @Override // yyds.ᲇᲁᛶᛱ
    public final void ᛸᛲᛵᲁ(int i, ᛱ r8, int[] iArr, int[] iArr2) {
        this.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ(r8, i, iArr, r8.getLayoutDirection(), iArr2);
    }

    @Override // yyds.ᲇᲁᛶᛱ
    public final long ᲇᛲᛲᛳ(int i, int i2, int i3, boolean z) {
        return !z ? ᛴᛸᛶᛶ.ᛶᛴᛵᲁ(i, i2, 0, i3) : ᛱᛶᲀᲁ.ᛲᛴᲁᛷ(i, i2, 0, i3);
    }

    @Override // yyds.ᲇᲁᛶᛱ
    public final int ᲇᛸᛵᛶ(ᛳᛱ r1) {
        return r1.ᛴᛱᛲᛵ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yyds.ᲇᲁᛶᛱ
    public final ᛸᛳᛸᛷ ᲈᛵᲇᛶ(ᛳᛱ[] r7, ᛱ r8, int[] iArr, int i, int i2) {
        return r8.ᲀᛱᛶ(i, i2, ᛶᲇᛵᲈ.ᛴᛱᛲᛵ, new ᲇᛱᛷᲈ((Serializable) r7, (Object) this, i2, (Serializable) iArr, (byte) 2));
    }
}
