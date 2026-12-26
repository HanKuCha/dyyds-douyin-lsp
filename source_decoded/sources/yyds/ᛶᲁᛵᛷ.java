package yyds;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᲁᛵᛷ implements ᲁᛳᛷᛲ {
    public final ᲁᛳᛷᛲ ᛶᛴᛵᲁ;
    public final ᲀᛸᲁᛱ ᲈᛵᲇᛶ;

    public ᛶᲁᛵᛷ(ᲁᛳᛷᛲ r1, ᲀᛸᲁᛱ r2) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
    }

    @Override // yyds.ᲁᛳᛷᛲ
    public final Iterator iterator() {
        return new ᛱᛲᛴᛲ(this);
    }
}
