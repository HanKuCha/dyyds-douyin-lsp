package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛶᲀᛶ extends ᲁᛱᛵᲁ implements ᛳᲇᛵᛲ {
    public boolean ᛵᲇᛴᲇ;
    public float ᲈᛶᛱᛳ;

    @Override // yyds.ᛳᲇᛵᛲ
    public final Object ᛶᛱᛸᛲ(Object obj) {
        ᛶᛸᛱᛸ r2 = obj instanceof ᛶᛸᛱᛸ ? (ᛶᛸᛱᛸ) obj : null;
        if (r2 == null) {
            r2 = new ᛶᛸᛱᛸ();
            r2.ᛶᛴᛵᲁ = 0.0f;
            r2.ᲈᛵᲇᛶ = true;
        }
        r2.ᛶᛴᛵᲁ = this.ᲈᛶᛱᛳ;
        r2.ᲈᛵᲇᛶ = this.ᛵᲇᛴᲇ;
        return r2;
    }
}
