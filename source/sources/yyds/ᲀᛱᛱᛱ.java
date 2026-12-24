package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲀᛱᛱᛱ implements ᛱᲈᲇᛳ {
    public final String ᛶᛴᛵᲁ;
    public final String ᲈᛵᲇᛶ;

    public ᲀᛱᛱᛱ(String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-729139962712064L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-729165732515840L);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ᲀᛱᛱᛱ) && this.ᛶᛴᛵᲁ.equals(((ᲀᛱᛱᛱ) obj).ᛶᛴᛵᲁ);
        }
        return true;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }

    public final String toString() {
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-729212977156096L)), this.ᛶᛴᛵᲁ, ')');
    }

    @Override // yyds.ᛱᲈᲇᛳ
    public final String ᛶᛴᛵᲁ() {
        return this.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛱᲈᲇᛳ
    public final String ᲈᛵᲇᛶ() {
        return this.ᲈᛵᲇᛶ;
    }
}
