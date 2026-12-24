package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛱᲀᛱᲇ extends ᛶᛱᛴᲈ {
    public final String ᛶᛴᛵᲁ;

    public ᛱᲀᛱᲇ(String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-825467489226752L);
        this.ᛶᛴᛵᲁ = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ᛱᲀᛱᲇ) && this.ᛶᛴᛵᲁ.equals(((ᛱᲀᛱᲇ) obj).ᛶᛴᛵᲁ);
        }
        return true;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }

    public final String toString() {
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-825519028834304L)), this.ᛶᛴᛵᲁ, ')');
    }
}
