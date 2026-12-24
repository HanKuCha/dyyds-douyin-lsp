package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛱᛵᛸᛶ {
    public final String ᛶᛴᛵᲁ;
    public final String ᲈᛵᲇᛶ;

    public ᛱᛵᛸᛶ(String str, String str2) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-655549993062400L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-655562877964288L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛱᛵᛸᛶ)) {
            return false;
        }
        ᛱᛵᛸᛶ r3 = (ᛱᛵᛸᛶ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        return this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-655696021950464L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -655747561558016L);
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(sb, this.ᲈᛵᲇᛶ, ')');
    }
}
