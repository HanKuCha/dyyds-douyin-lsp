package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛸᲁᛱ extends ᲈᲇᲁᛴ {
    public int ᲁᲈᲁᛶ;

    @Override // yyds.ᲈᲇᲁᛴ, java.lang.Comparable
    public final int compareTo(Object obj) {
        ᲈᲇᲁᛴ r2 = (ᲈᲇᲁᛴ) obj;
        return r2 instanceof ᛷᛸᲁᛱ ? Integer.compare(((ᛷᛸᲁᛱ) r2).ᲁᲈᲁᛶ, this.ᲁᲈᲁᛶ) : super.compareTo(r2);
    }

    @Override // yyds.ᲈᲇᲁᛴ
    /* JADX INFO: renamed from: ᛶᛴᛵᲁ */
    public final int compareTo(ᲈᲇᲁᛴ r1) {
        throw null;
    }

    @Override // yyds.ᲈᲇᲁᛴ
    public final Object ᲈᛵᲇᛶ() {
        return Integer.valueOf(this.ᲁᲈᲁᛶ);
    }
}
