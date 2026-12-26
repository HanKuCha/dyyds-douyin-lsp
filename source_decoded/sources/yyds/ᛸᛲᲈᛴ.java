package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛲᲈᛴ implements ᲀᛴᲁᛴ {
    public final String ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛸᛲᲈᛴ(String str, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = str;
    }

    public final String toString() {
        switch (this.ᛴᛱᛲᛵ) {
            case 1:
                return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(new StringBuilder("<"), this.ᛲᛲᛸᲈ, '>');
            default:
                return super.toString();
        }
    }

    @Override // yyds.ᲀᛴᲁᛴ
    public final Object ᲈᛵᲇᛶ() {
        throw new ᲁᛶᲇᛲ(this.ᛲᛲᛸᲈ);
    }
}
