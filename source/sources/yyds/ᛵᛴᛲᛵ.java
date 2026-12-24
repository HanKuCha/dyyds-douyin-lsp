package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛵᛴᛲᛵ {
    public final boolean ᛶᛴᛵᲁ;
    public final String ᛸᛲᛵᲁ;
    public final String ᲇᛲᛲᛳ;
    public final boolean ᲈᛵᲇᛶ;

    public ᛵᛴᛲᛵ(boolean z, String str, String str2, int i) {
        boolean z2 = (i & 2) == 0;
        str2 = (i & 8) != 0 ? null : str2;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-736673335349248L);
        this.ᛶᛴᛵᲁ = z;
        this.ᲈᛵᲇᛶ = z2;
        this.ᲇᛲᛲᛳ = str;
        this.ᛸᛲᛵᲁ = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛵᛴᛲᛵ)) {
            return false;
        }
        ᛵᛴᛲᛵ r3 = (ᛵᛴᛲᛵ) obj;
        return this.ᛶᛴᛵᲁ == r3.ᛶᛴᛵᲁ && this.ᲈᛵᲇᛶ == r3.ᲈᛵᲇᛶ && this.ᲇᛲᛲᛳ.equals(r3.ᲇᛲᛲᛳ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ, r3.ᛸᛲᛵᲁ);
    }

    public final int hashCode() {
        int i = ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲇᛲᛲᛳ, ᲁᛲᲀᛸ.ᲇᛲᛲᛳ(Boolean.hashCode(this.ᛶᛴᛵᲁ) * 31, 31, this.ᲈᛵᲇᛶ), 31);
        String str = this.ᛸᛲᛵᲁ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-736742054825984L));
        ᲁᛴᛸᛱ.ᛶᛱᛳᛸ(sb, this.ᛶᛴᛵᲁ, -736845134041088L);
        ᲁᛴᛸᛱ.ᛶᛱᛳᛸ(sb, this.ᲈᛵᲇᛶ, -736900968615936L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲇᛲᛲᛳ, -736948213256192L);
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(sb, this.ᛸᛲᛵᲁ, ')');
    }
}
