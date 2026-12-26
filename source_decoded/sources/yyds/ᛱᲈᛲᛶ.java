package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲈᛲᛶ implements ᛶᲈᛷᛴ {
    public final ᛲᛶᛴᲇ ᛶᛴᛵᲁ;

    public ᛱᲈᛲᛶ(ᛲᛶᛴᲇ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public final String toString() {
        String string = this.ᛶᛴᛵᲁ.toString();
        return string.startsWith("(") ? ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("[?", string, "]") : ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("[?(", string, ")]");
    }

    @Override // yyds.ᛶᲈᛷᛴ
    public final boolean ᛶᛴᛵᲁ(ᲈᛱᛶ r1) {
        return this.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(r1);
    }
}
