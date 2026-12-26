package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛷᲇᛲᛷ implements ᲁᛴᲀᛳ {
    public final ᛱᛶᛸᲀ ᛴᛱᛲᛵ;

    public ᛷᲇᛲᛷ(ᛱᛶᛸᲀ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }

    @Override // yyds.ᲁᛴᲀᛳ
    public final ᛱᛶᛸᲀ getKey() {
        return this.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᲁᲇᛷᛱ
    public /* bridge */ ᲁᛴᲀᛳ ᛳᲈᲁᛲ(ᛱᛶᛸᲀ r1) {
        return ᛷᛴᛱᲀ.ᲁᛱᲇᛳ(this, r1);
    }

    @Override // yyds.ᲁᲇᛷᛱ
    public /* bridge */ ᲁᲇᛷᛱ ᲁᛱᲇᛳ(ᛱᛶᛸᲀ r1) {
        return ᛷᛴᛱᲀ.ᲇᲈᛷᲈ(this, r1);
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
