package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛵᲈᛲ implements ᛴᛴᲇᲈ {
    public final /* synthetic */ Class ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛲᲁᛵᲈ ᲁᲈᲁᛶ;

    public /* synthetic */ ᲇᛵᲈᛲ(Class cls, ᛲᲁᛵᲈ r2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = cls;
        this.ᲁᲈᲁᛶ = r2;
    }

    public final String toString() {
        byte b = this.ᛴᛱᛲᛵ;
        ᛲᲁᛵᲈ r2 = this.ᲁᲈᲁᛶ;
        Class cls = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return "Factory[type=" + cls.getName() + ",adapter=" + r2 + "]";
            default:
                return "Factory[typeHierarchy=" + cls.getName() + ",adapter=" + r2 + "]";
        }
    }

    @Override // yyds.ᛴᛴᲇᲈ
    public final ᛲᲁᛵᲈ ᛶᛴᛵᲁ(ᛷᛷᛶᛶ r3, ᛳᛶᲀᛲ r4) {
        byte b = this.ᛴᛱᛲᛵ;
        Class cls = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (r4.ᛶᛴᛵᲁ == cls) {
                    return this.ᲁᲈᲁᛶ;
                }
                return null;
            default:
                Class<?> cls2 = r4.ᛶᛴᛵᲁ;
                if (cls.isAssignableFrom(cls2)) {
                    return new ᛳᲇᛴᛷ(this, cls2);
                }
                return null;
        }
    }
}
