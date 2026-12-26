package yyds;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛸᲁᛸ implements ᛱᛷᛵᛱ, ᲁᛴᲀᛳ {
    public static final ᛶᲀᲇᛶ ᛲᛲᛸᲈ = new ᛶᲀᲇᛶ(24);
    public final ᛶᲁᲀᲁ ᛴᛱᛲᛵ;

    public ᛸᛸᲁᛸ(ᛶᲁᲀᲁ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }

    @Override // yyds.ᲁᛴᲀᛳ
    public final ᛱᛶᛸᲀ getKey() {
        return ᛲᛲᛸᲈ;
    }

    @Override // yyds.ᛱᛷᛵᛱ
    public final List ᛲᛲᛸᲈ(Integer num) {
        return this.ᛴᛱᛲᛵ.ᲇᛵᲀᛷ();
    }

    @Override // yyds.ᲁᲇᛷᛱ
    public final /* bridge */ ᲁᛴᲀᛳ ᛳᲈᲁᛲ(ᛱᛶᛸᲀ r1) {
        return ᛷᛴᛱᲀ.ᲁᛱᲇᛳ(this, r1);
    }

    @Override // yyds.ᲁᲇᛷᛱ
    public final /* bridge */ ᲁᲇᛷᛱ ᲁᛱᲇᛳ(ᛱᛶᛸᲀ r1) {
        return ᛷᛴᛱᲀ.ᲇᲈᛷᲈ(this, r1);
    }

    @Override // yyds.ᛱᛷᛵᛱ
    public final boolean ᲁᲈᲁᛶ() {
        return this.ᛴᛱᛲᛵ.ᲇᲀᛴᛸ;
    }

    @Override // yyds.ᲁᲇᛷᛱ
    public final Object ᲇᛸᛵᛶ(Object obj, ᛶᲀᲇᲁ r2) {
        return r2.ᛴᛱᛲᛵ(obj, this);
    }

    @Override // yyds.ᲁᲇᛷᛱ
    public final ᲁᲇᛷᛱ ᲇᲀᛴᛸ(ᲁᲇᛷᛱ r1) {
        return ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(this, r1);
    }
}
