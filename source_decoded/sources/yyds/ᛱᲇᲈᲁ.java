package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲇᲈᲁ extends ᛸᛶᲁᛲ {
    public final Class ᛴᛱᛲᛵ;

    public ᛱᲇᲈᲁ(Class cls) {
        this.ᛴᛱᛲᛵ = cls;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ᛱᲇᲈᲁ) && this.ᛴᛱᛲᛵ.equals(((ᛱᲇᲈᲁ) obj).ᛴᛱᛲᛵ);
        }
        return true;
    }

    public final String toString() {
        return this.ᛴᛱᛲᛵ.getName();
    }

    @Override // yyds.ᛸᛶᲁᛲ
    public final Class ᲀᛵᛵᲁ(ᲈᛱᛶ r1) {
        return Class.class;
    }

    @Override // yyds.ᛸᛶᲁᛲ
    public final ᛱᲇᲈᲁ ᲈᛵᲇᛶ() {
        return this;
    }
}
