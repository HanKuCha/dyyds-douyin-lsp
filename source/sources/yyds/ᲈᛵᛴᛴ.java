package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲈᛵᛴᛴ {
    public final boolean ᛶᛴᛵᲁ;
    public final String ᲇᛲᛲᛳ;
    public final String ᲈᛵᲇᛶ;

    public ᲈᛵᛴᛴ(String str, String str2, boolean z) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-827812541370368L);
        this.ᛶᛴᛵᲁ = z;
        this.ᲈᛵᲇᛶ = str;
        this.ᲇᛲᛲᛳ = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲈᛵᛴᛴ)) {
            return false;
        }
        ᲈᛵᛴᛴ r3 = (ᲈᛵᛴᛴ) obj;
        return this.ᛶᛴᛵᲁ == r3.ᛶᛴᛵᲁ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r3.ᲈᛵᲇᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r3.ᲇᛲᛲᛳ);
    }

    public final int hashCode() {
        int i = ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲈᛵᲇᛶ, Boolean.hashCode(this.ᛶᛴᛵᲁ) * 31, 31);
        String str = this.ᲇᛲᛲᛳ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-827881260847104L));
        ᲁᛴᛸᛱ.ᛶᛱᛳᛸ(sb, this.ᛶᛴᛵᲁ, -828014404833280L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲈᛵᲇᛶ, -828061649473536L);
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(sb, this.ᲇᛲᛲᛳ, ')');
    }

    public /* synthetic */ ᲈᛵᛴᛴ(String str) {
        this(str, null, false);
    }
}
