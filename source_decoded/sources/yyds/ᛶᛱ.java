package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛱ implements ᛴᛴᲇᲈ {
    public final /* synthetic */ Class ᛲᛲᛸᲈ;
    public final /* synthetic */ Class ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛲᲁᛵᲈ ᲁᲈᲁᛶ;

    public ᛶᛱ(Class cls, Class cls2, ᛲᲁᛵᲈ r3) {
        this.ᛴᛱᛲᛵ = cls;
        this.ᛲᛲᛸᲈ = cls2;
        this.ᲁᲈᲁᛶ = r3;
    }

    public final String toString() {
        return "Factory[type=" + this.ᛲᛲᛸᲈ.getName() + "+" + this.ᛴᛱᛲᛵ.getName() + ",adapter=" + this.ᲁᲈᲁᛶ + "]";
    }

    @Override // yyds.ᛴᛴᲇᲈ
    public final ᛲᲁᛵᲈ ᛶᛴᛵᲁ(ᛷᛷᛶᛶ r1, ᛳᛶᲀᛲ r2) {
        Class cls = r2.ᛶᛴᛵᲁ;
        if (cls == this.ᛴᛱᛲᛵ || cls == this.ᛲᛲᛸᲈ) {
            return this.ᲁᲈᲁᛶ;
        }
        return null;
    }
}
