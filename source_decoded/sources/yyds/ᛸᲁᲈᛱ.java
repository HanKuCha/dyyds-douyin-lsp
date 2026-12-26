package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲁᲈᛱ implements ᛵᲈᛵ {
    public final /* synthetic */ ᛸᛸᛶᲀ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛸᲁᲈᛱ(ᛸᛸᛶᲀ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // yyds.ᛵᲈᛵ
    public final void ᛳᲈᲁᛲ(float f) {
        byte b = this.ᛴᛱᛲᛵ;
        ᛸᛸᛶᲀ r1 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                r1.ᛷᲈᛸᲀ = f;
                r1.invalidate();
                break;
            default:
                r1.ᲁᲈᛳᛸ = f;
                break;
        }
    }
}
