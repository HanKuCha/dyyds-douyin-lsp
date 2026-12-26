package yyds;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛶᛴᲁ implements ᲁᛳᛷᛲ {
    public final ᲁᛳᛷᛲ ᛶᛴᛵᲁ;
    public final ᲀᛸᲁᛱ ᲇᛲᛲᛳ;
    public final boolean ᲈᛵᲇᛶ;

    public ᲈᛶᛴᲁ(ᲁᛳᛷᛲ r1, boolean z, ᲀᛸᲁᛱ r3) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = z;
        this.ᲇᛲᛲᛳ = r3;
    }

    @Override // yyds.ᲁᛳᛷᛲ
    public final Iterator iterator() {
        return new ᛵᛱᲇᲇ(this);
    }
}
