package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛸᛱᛳᛱ {
    public final String ᛶᛴᛵᲁ;
    public final String ᲈᛵᲇᛶ;

    public ᛸᛱᛳᛱ(String str, String str2) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-633362192011264L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-633400846716928L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = str2;
    }

    public static ᛸᛱᛳᛱ ᛶᛴᛵᲁ(ᛸᛱᛳᛱ r2, String str, String str2, int i) {
        if ((i & 1) != 0) {
            str = r2.ᛶᛴᛵᲁ;
        }
        if ((i & 2) != 0) {
            str2 = r2.ᲈᛵᲇᛶ;
        }
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-633456681291776L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-633495335997440L);
        return new ᛸᛱᛳᛱ(str, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛸᛱᛳᛱ)) {
            return false;
        }
        ᛸᛱᛳᛱ r5 = (ᛸᛱᛳᛱ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        return this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-633542580637696L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -633624185016320L);
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(sb, this.ᲈᛵᲇᛶ, ')');
    }

    public final boolean ᲈᛵᲇᛶ() {
        return ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(this.ᛶᛴᛵᲁ) && ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(this.ᲈᛵᲇᛶ);
    }

    public /* synthetic */ ᛸᛱᛳᛱ() {
        this(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-633448091357184L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-633452386324480L));
    }
}
