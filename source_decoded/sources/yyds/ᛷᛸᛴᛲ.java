package yyds;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛸᛴᛲ implements ᲁᛳᛷᛲ, ᛸᛱᛴᛱ {
    public final ᲁᛳᛷᛲ ᛶᛴᛵᲁ;
    public final int ᲈᛵᲇᛶ;

    public ᛷᛸᛴᛲ(ᲁᛳᛷᛲ r1, int i) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = i;
        if (i >= 0) {
            return;
        }
        ᛱᛶᲁᛸ.ᲇᛸᛵᛶ(i, "count must be non-negative, but was ");
        throw null;
    }

    @Override // yyds.ᲁᛳᛷᛲ
    public final Iterator iterator() {
        return new ᛱᛷᲀᛵ(this);
    }

    @Override // yyds.ᛸᛱᛴᛱ
    public final ᲁᛳᛷᛲ ᛶᛴᛵᲁ(int i) {
        int i2 = this.ᲈᛵᲇᛶ;
        int i3 = i2 + i;
        return i3 < 0 ? new ᲀᲀᛸᛳ(this, i) : new ᛲᛲᲁᲈ(this.ᛶᛴᛵᲁ, i2, i3);
    }

    @Override // yyds.ᛸᛱᛴᛱ
    public final ᲁᛳᛷᛲ ᲈᛵᲇᛶ(int i) {
        int i2 = this.ᲈᛵᲇᛶ + i;
        return i2 < 0 ? new ᛷᛸᛴᛲ(this, i) : new ᛷᛸᛴᛲ(this.ᛶᛴᛵᲁ, i2);
    }
}
