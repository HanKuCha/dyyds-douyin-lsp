package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛸᲀᛱᛶ {
    public final String ᛶᛴᛵᲁ;
    public final String ᲈᛵᲇᛶ;

    public ᛸᲀᛱᛶ(String str, String str2) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-401399598288896L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-401421073125376L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛸᲀᛱᛶ)) {
            return false;
        }
        ᛸᲀᛱᛶ r5 = (ᛸᲀᛱᛶ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        return this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-401601461751808L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -401708835934208L);
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(sb, this.ᲈᛵᲇᛶ, ')');
    }

    public /* synthetic */ ᛸᲀᛱᛶ() {
        this(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-401446842929152L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-401476907700224L));
    }
}
