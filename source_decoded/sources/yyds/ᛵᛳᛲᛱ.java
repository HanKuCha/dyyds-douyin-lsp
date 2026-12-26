package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛳᛲᛱ {
    public final ᛸᛵᛶᛳ ᛶᛴᛵᲁ;
    public final int ᛸᛲᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final ᛷᛲᲀᛸ ᲈᛵᲇᛶ;

    public ᛵᛳᛲᛱ(ᛸᛵᛶᛳ r1, ᛷᛲᲀᛸ r2, int i, int i2) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = i;
        this.ᛸᛲᛵᲁ = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛵᛳᛲᛱ)) {
            return false;
        }
        ᛵᛳᛲᛱ r3 = (ᛵᛳᛲᛱ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r3.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r3.ᲈᛵᲇᛶ) && this.ᲇᛲᛲᛳ == r3.ᲇᛲᛲᛳ && this.ᛸᛲᛵᲁ == r3.ᛸᛲᛵᲁ;
    }

    public final int hashCode() {
        ᛸᛵᛶᛳ r0 = this.ᛶᛴᛵᲁ;
        return ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᛸᛲᛵᲁ, ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲇᛲᛲᛳ, (((r0 == null ? 0 : r0.hashCode()) * 31) + this.ᲈᛵᲇᛶ.ᛴᛱᛲᛵ) * 31, 31), 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("TypefaceRequest(fontFamily=");
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(", fontWeight=");
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(", fontStyle=");
        String str2 = "Invalid";
        int i = this.ᲇᛲᛲᛳ;
        if (i == 0) {
            str = "Normal";
        } else {
            str = i == 1 ? "Italic" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", fontSynthesis=");
        int i2 = this.ᛸᛲᛵᲁ;
        if (i2 == 0) {
            str2 = "None";
        } else if (i2 == 1) {
            str2 = "Weight";
        } else if (i2 == 2) {
            str2 = "Style";
        } else if (i2 == 65535) {
            str2 = "All";
        }
        sb.append((Object) str2);
        sb.append(", resourceLoaderCacheKey=null)");
        return sb.toString();
    }
}
