package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛲᲈᛲ {
    public final String ᛶᛴᛵᲁ;
    public final int ᲈᛵᲇᛶ;

    public ᛱᛲᲈᛲ(String str, int i) {
        String str2 = ᛸᛶᲈᛳ.ᲈᛵᲇᛶ(str);
        if (str2 == null) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("unexpected hostname: ".concat(str));
            throw null;
        }
        this.ᛶᛴᛵᲁ = str2;
        if (i == -1) {
            i = 443;
        } else if (1 > i || i >= 65536) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i, "unexpected port: "));
            throw null;
        }
        this.ᲈᛵᲇᛶ = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ᛱᛲᲈᛲ)) {
            return false;
        }
        ᛱᛲᲈᛲ r3 = (ᛱᛲᲈᛲ) obj;
        return r3.ᛶᛴᛵᲁ.equals(this.ᛶᛴᛵᲁ) && r3.ᲈᛵᲇᛶ == this.ᲈᛵᲇᛶ;
    }

    public final int hashCode() {
        return (this.ᛶᛴᛵᲁ.hashCode() * 31) + this.ᲈᛵᲇᛶ;
    }

    public final String toString() {
        int i = this.ᲈᛵᲇᛶ;
        String str = this.ᛶᛴᛵᲁ;
        if (i == 443) {
            return str;
        }
        return str + ':' + i;
    }
}
