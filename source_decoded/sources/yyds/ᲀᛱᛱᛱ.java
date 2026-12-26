package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛱᛱᛱ implements ᛱᲈᲇᛳ {
    public final String ᛶᛴᛵᲁ;
    public final String ᲈᛵᲇᛶ = "背景音乐";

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
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(new StringBuilder("Music(links="), this.ᛶᛴᛵᲁ, ')');
    }

    @Override // yyds.ᛱᲈᲇᛳ
    public final String ᛶᛴᛵᲁ() {
        return this.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛱᲈᲇᛳ
    public final String ᲈᛵᲇᛶ() {
        return this.ᲈᛵᲇᛶ;
    }

    public ᲀᛱᛱᛱ(String str) {
        this.ᛶᛴᛵᲁ = str;
    }
}
