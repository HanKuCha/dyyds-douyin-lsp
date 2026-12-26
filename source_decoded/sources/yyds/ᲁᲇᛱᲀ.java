package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲇᛱᲀ extends ᲁᛱᛵᲁ implements ᛶᲀᛲᛶ {
    public float ᲈᛶᛱᛳ;

    public final String toString() {
        return ᲁᛸᛵᛴ.ᛲᛲᛸᲈ(new StringBuilder("ZIndexModifier(zIndex="), this.ᲈᛶᛱᛳ, ')');
    }

    @Override // yyds.ᛶᲀᛲᛶ
    public final ᛸᛳᛸᛷ ᲇᛸᛵᛶ(ᛶᛷᛶᲁ r3, ᛲᲈᲀᲇ r4, long j) {
        ᛳᛱ r5 = r4.ᲇᛸᛵᛶ(j);
        return r3.ᲀᛱᛶ(r5.ᛴᛱᛲᛵ, r5.ᛲᛲᛸᲈ, ᛶᲇᛵᲈ.ᛴᛱᛲᛵ, new ᛳᛱᛴᛱ(r5, this, (byte) 5));
    }
}
