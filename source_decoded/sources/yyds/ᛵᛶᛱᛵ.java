package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛵᛶᛱᛵ extends ᲈᲇᛱᛵ {
    public int ᛶᛲᲁᲀ;

    public ᛵᛶᛱᛵ(ᛵᲇᛷᲀ r1) {
        super(r1);
        if (r1 instanceof ᛴᛵᲀᛵ) {
            this.ᲇᛸᛵᛶ = 2;
        } else {
            this.ᲇᛸᛵᛶ = 3;
        }
    }

    @Override // yyds.ᲈᲇᛱᛵ
    public final void ᛸᛲᛵᲁ(int i) {
        if (this.ᲀᛵᛵᲁ) {
            return;
        }
        this.ᲀᛵᛵᲁ = true;
        this.ᛲᛲᛸᲈ = i;
        for (ᛸᲈᛵᛷ r2 : this.ᛷᲈᛸᲀ) {
            r2.ᛶᛴᛵᲁ(r2);
        }
    }
}
