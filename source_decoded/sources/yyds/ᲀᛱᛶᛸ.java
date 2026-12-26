package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛱᛶᛸ implements ᛳᛱᛱᲈ {
    public final boolean ᛴᛱᛲᛵ;

    public ᲀᛱᛶᛸ(boolean z) {
        this.ᛴᛱᛲᛵ = z;
    }

    public final String toString() {
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(new StringBuilder("Empty{"), this.ᛴᛱᛲᛵ ? "Active" : "New", '}');
    }

    @Override // yyds.ᛳᛱᛱᲈ
    public final ᛱᛸᛶᛶ ᛸᛲᛵᲁ() {
        return null;
    }

    @Override // yyds.ᛳᛱᛱᲈ
    public final boolean ᲈᛵᲇᛶ() {
        return this.ᛴᛱᛲᛵ;
    }
}
