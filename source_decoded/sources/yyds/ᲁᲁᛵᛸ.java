package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲁᲁᛵᛸ implements ᛳᛵᲇᛳ {
    public final /* synthetic */ ᲁᛴᲇᲈ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᲁᲁᛵᛸ(ᲁᛴᲇᲈ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // yyds.ᛳᛵᲇᛳ
    public final double ᛶᛴᛵᲁ(double d) {
        byte b = this.ᛴᛱᛲᛵ;
        ᲁᛴᲇᲈ r8 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ᛲᛸᛸᛲ.ᲈᛵᲇᛶ(r8.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ(d), r8.ᲇᛸᛵᛶ, r8.ᛴᛱᛲᛵ);
            default:
                return r8.ᛶᛲᲁᲀ.ᛶᛴᛵᲁ(ᛲᛸᛸᛲ.ᲈᛵᲇᛶ(d, r8.ᲇᛸᛵᛶ, r8.ᛴᛱᛲᛵ));
        }
    }
}
