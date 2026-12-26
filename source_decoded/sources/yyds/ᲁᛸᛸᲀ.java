package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᲁᛸᛸᲀ extends ᲇᛳᛸᛱ implements ᛵᲇᲀᛱ {
    public final ᛲᛲᛷ ᛸᛳᛱᛷ;

    public ᲁᛸᛸᲀ(ᛲᛲᛷ r2, ᲁᲇᛷᛱ r3) {
        super(r3, true);
        this.ᛸᛳᛱᛷ = r2;
    }

    @Override // yyds.ᛵᲇᲀᛱ
    public final ᛵᲇᲀᛱ ᛲᛲᛸᲈ() {
        ᛲᛲᛷ r1 = this.ᛸᛳᛱᛷ;
        if (r1 instanceof ᛵᲇᲀᛱ) {
            return (ᛵᲇᲀᛱ) r1;
        }
        return null;
    }

    @Override // yyds.ᛱᲈᲀᲈ
    public final boolean ᛶᛱᛸᛲ() {
        return true;
    }

    @Override // yyds.ᛱᲈᲀᲈ
    public void ᛸᛴᲈᛳ(Object obj) {
        this.ᛸᛳᛱᛷ.ᛷᲈᛸᲀ(ᛲᛸᛸᛲ.ᛸᛳᛶᲁ(obj));
    }

    @Override // yyds.ᛱᲈᲀᲈ
    public void ᲁᛵᲀᛵ(Object obj) {
        ᛴᛸᛳᛶ.ᛵᲇᛴᲇ(ᛲᛸᛸᛲ.ᛸᛳᛶᲁ(obj), ᛷᛴᛱᲀ.ᛸᛴᲈᛳ(this.ᛸᛳᛱᛷ));
    }
}
