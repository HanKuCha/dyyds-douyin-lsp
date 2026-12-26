package yyds;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲀᛸᛳ implements ᲁᛳᛷᛲ, ᛸᛱᛴᛱ {
    public final ᲁᛳᛷᛲ ᛶᛴᛵᲁ;
    public final byte ᲈᛵᲇᛶ;

    /* JADX WARN: Multi-variable type inference failed */
    public ᲀᲀᛸᛳ(ᲁᛳᛷᛲ r1, int i) {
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
        return i >= this.ᲈᛵᲇᛶ ? this : new ᲀᲀᛸᛳ(this.ᛶᛴᛵᲁ, i);
    }

    @Override // yyds.ᛸᛱᛴᛱ
    public final ᲁᛳᛷᛲ ᲈᛵᲇᛶ(int i) {
        byte b = this.ᲈᛵᲇᛶ;
        return i >= b ? ᲁᲀ.ᛶᛴᛵᲁ : new ᛲᛲᲁᲈ(this.ᛶᛴᛵᲁ, i, b);
    }
}
