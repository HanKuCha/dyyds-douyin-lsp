package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛴᛸᛷ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    public /* synthetic */ ᛴᛴᛸᛷ(Object obj, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
    }

    public final void ᛶᛴᛵᲁ() {
        byte b = this.ᛶᛴᛵᲁ;
        Object obj = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᛶᲁᲀᲁ) obj).ᛲᲀᛳᛶ--;
                break;
            default:
                ((ᲁᛳᛳᛵ) obj).ᛷᲈᛸᲀ--;
                break;
        }
    }

    public final void ᲈᛵᲇᛶ() {
        byte b = this.ᛶᛴᛵᲁ;
        Object obj = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᛶᲁᲀᲁ) obj).ᛲᲀᛳᛶ++;
                break;
            default:
                ((ᲁᛳᛳᛵ) obj).ᛷᲈᛸᲀ++;
                break;
        }
    }
}
