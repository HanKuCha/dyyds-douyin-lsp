package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛴᲈᲇ implements ᛲᛲᛷ, ᛵᲇᲀᛱ {
    public final ᲁᲇᛷᛱ ᛲᛲᛸᲈ;
    public final ᛲᛲᛷ ᛴᛱᛲᛵ;

    public ᛱᛴᲈᲇ(ᛲᛲᛷ r1, ᲁᲇᛷᛱ r2) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = r2;
    }

    @Override // yyds.ᛵᲇᲀᛱ
    public final ᛵᲇᲀᛱ ᛲᛲᛸᲈ() {
        ᛲᛲᛷ r1 = this.ᛴᛱᛲᛵ;
        if (r1 instanceof ᛵᲇᲀᛱ) {
            return (ᛵᲇᲀᛱ) r1;
        }
        return null;
    }

    @Override // yyds.ᛲᛲᛷ
    public final ᲁᲇᛷᛱ ᛶᛴᛵᲁ() {
        return this.ᛲᛲᛸᲈ;
    }

    @Override // yyds.ᛲᛲᛷ
    public final void ᛷᲈᛸᲀ(Object obj) {
        this.ᛴᛱᛲᛵ.ᛷᲈᛸᲀ(obj);
    }
}
