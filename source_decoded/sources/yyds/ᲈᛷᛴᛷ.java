package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛷᛴᛷ extends ᛸᲁᲈᲀ {
    public int ᛸᛳᛱᛷ;
    public final /* synthetic */ ᛳᛳᛴᛸ ᲀᛵᛵᲁ;
    public int ᲁᲈᲁᛶ;

    public ᲈᛷᛴᛷ(ᛳᛳᛴᛸ r2) {
        this.ᲀᛵᛵᲁ = r2;
        this.ᲁᲈᲁᛶ = r2.ᛸᛳᛱᛷ;
        this.ᛸᛳᛱᛷ = r2.ᲁᲈᲁᛶ;
    }

    @Override // yyds.ᛸᲁᲈᲀ
    public final void ᛶᛴᛵᲁ() {
        int i = this.ᲁᲈᲁᛶ;
        if (i == 0) {
            this.ᛴᛱᛲᛵ = (byte) 2;
            return;
        }
        ᛳᛳᛴᛸ r1 = this.ᲀᛵᛵᲁ;
        Object[] objArr = r1.ᛴᛱᛲᛵ;
        int i2 = this.ᛸᛳᛱᛷ;
        this.ᛲᛲᛸᲈ = objArr[i2];
        this.ᛴᛱᛲᛵ = (byte) 1;
        this.ᛸᛳᛱᛷ = (i2 + 1) % r1.ᛲᛲᛸᲈ;
        this.ᲁᲈᲁᛶ = i - 1;
    }
}
