package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛴᛷᛷ {
    public boolean ᛲᛲᛸᲈ;
    public int ᛴᛱᛲᛵ;
    public int ᛶᛴᛵᲁ;
    public int ᛸᛲᛵᲁ;
    public boolean ᲁᲈᲁᛶ;
    public int ᲇᛲᛲᛳ;
    public int ᲇᛸᛵᛶ;
    public int ᲈᛵᲇᛶ;

    public final void ᛶᛴᛵᲁ(int i, int i2) {
        this.ᲇᛲᛲᛳ = i;
        this.ᛸᛲᛵᲁ = i2;
        this.ᲁᲈᲁᛶ = true;
        if (this.ᛲᛲᛸᲈ) {
            if (i2 != Integer.MIN_VALUE) {
                this.ᛶᛴᛵᲁ = i2;
            }
            if (i != Integer.MIN_VALUE) {
                this.ᲈᛵᲇᛶ = i;
                return;
            }
            return;
        }
        if (i != Integer.MIN_VALUE) {
            this.ᛶᛴᛵᲁ = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.ᲈᛵᲇᛶ = i2;
        }
    }
}
