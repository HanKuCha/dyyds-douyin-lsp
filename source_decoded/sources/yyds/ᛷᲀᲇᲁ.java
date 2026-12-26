package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲀᲇᲁ implements ᛴᲁᛵᛱ {
    public final ᛴᲈᲀᛳ ᛶᛴᛵᲁ;

    public ᛷᲀᲇᲁ(ᛴᲈᲀᛳ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    @Override // yyds.ᛴᲁᛵᛱ
    public final void cancel() {
        throw new IllegalStateException("unexpected cancel");
    }

    @Override // yyds.ᛴᲁᛵᛱ
    public final ᛴᲀ ᛲᛲᛸᲈ() {
        throw new IllegalStateException("already connected");
    }

    @Override // yyds.ᛴᲁᛵᛱ
    public final ᛴᲁᛵᛱ ᛶᛴᛵᲁ() {
        throw new IllegalStateException("unexpected retry");
    }

    @Override // yyds.ᛴᲁᛵᛱ
    public final ᛴᲈᲀᛳ ᲇᛲᛲᛳ() {
        return this.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛴᲁᛵᛱ
    public final boolean ᲇᛸᛵᛶ() {
        return true;
    }

    @Override // yyds.ᛴᲁᛵᛱ
    public final ᛴᲀ ᲈᛵᲇᛶ() {
        throw new IllegalStateException("already connected");
    }
}
