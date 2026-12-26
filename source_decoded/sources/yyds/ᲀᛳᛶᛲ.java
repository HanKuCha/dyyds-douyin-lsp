package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛳᛶᛲ implements Comparable {
    public final int ᛲᛲᛸᲈ;
    public final int ᛴᛱᛲᛵ;
    public final String ᛸᛳᛱᛷ;
    public final String ᲁᲈᲁᛶ;

    public ᲀᛳᛶᛲ(int i, int i2, String str, String str2) {
        this.ᛴᛱᛲᛵ = i;
        this.ᛲᛲᛸᲈ = i2;
        this.ᲁᲈᲁᛶ = str;
        this.ᛸᛳᛱᛷ = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ᲀᛳᛶᛲ r3 = (ᲀᛳᛶᛲ) obj;
        int i = this.ᛴᛱᛲᛵ - r3.ᛴᛱᛲᛵ;
        return i == 0 ? this.ᛲᛲᛸᲈ - r3.ᛲᛲᛸᲈ : i;
    }
}
