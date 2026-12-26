package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲇᲁᛳ extends ᛳᛴᛱᛸ {
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛱᲇᲁᛳ(byte b) {
        this.ᛴᛱᛲᛵ = b;
    }

    @Override // yyds.ᛳᛴᛱᛸ
    public final boolean ᲇᛲᛲᛳ(Object obj, Object obj2) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᛱᛴᛱᛱ) obj).ᛶᛴᛵᲁ().equals(((ᛱᛴᛱᛱ) obj2).ᛶᛴᛵᲁ());
            case 1:
                return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((ᲀᛷᛶᛳ) obj).ᲀᛵᛵᲁ(), ((ᲀᛷᛶᛳ) obj2).ᲀᛵᛵᲁ());
            default:
                return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((ᲈᛶᛶᛱ) obj).ᛴᛱᛲᛵ(), ((ᲈᛶᛶᛱ) obj2).ᛴᛱᛲᛵ());
        }
    }

    @Override // yyds.ᛳᛴᛱᛸ
    public final boolean ᲈᛵᲇᛶ(Object obj, Object obj2) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᛱᛴᛱᛱ) obj).equals((ᛱᛴᛱᛱ) obj2);
            case 1:
                return ((ᲀᛷᛶᛳ) obj).equals((ᲀᛷᛶᛳ) obj2);
            default:
                return ((ᲈᛶᛶᛱ) obj).equals((ᲈᛶᛶᛱ) obj2);
        }
    }
}
