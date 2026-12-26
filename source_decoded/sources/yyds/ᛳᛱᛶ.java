package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛱᛶ {
    public long ᛶᛲᲁᲀ;
    public ᛵᛳᛴᛳ ᛶᛴᛵᲁ;
    public ᛸᲈᛸᛷ ᛷᲈᛸᲀ;
    public String ᛸᛲᛵᲁ;
    public ᛸᲈᛸᛷ ᛸᛳᛱᛷ;
    public ᛸᲈᛸᛷ ᲀᛵᛵᲁ;
    public ᲀᲇᲈ ᲁᛱᲇᛳ;
    public long ᲁᲈᛳᛸ;
    public ᛸᛴᲇ ᲁᲈᲁᛶ;
    public ᛶᛴᛵᛸ ᲇᛸᛵᛶ;
    public ᛳᛲᲈᛸ ᲈᛵᲇᛶ;
    public int ᲇᛲᛲᛳ = -1;
    public ᛵᲀᛵᲈ ᛲᛲᛸᲈ = ᛵᲀᛵᲈ.ᛴᛱᛲᛵ;
    public ᛷᲇᛷᲈ ᛲᛴᲁᛷ = ᛷᲇᛷᲈ.ᲇᛸᛵᛶ;
    public ᲇᛳᛵᛶ ᛴᛱᛲᛵ = new ᲇᛳᛵᛶ((byte) 3);

    public static void ᲈᛵᲇᛶ(String str, ᛸᲈᛸᛷ r2) {
        if (r2 != null) {
            if (r2.ᲁᛱᲇᛳ != null) {
                ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(str.concat(".networkResponse != null"));
            } else if (r2.ᛲᛴᲁᛷ != null) {
                ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(str.concat(".cacheResponse != null"));
            } else if (r2.ᲇᲈᛱᛵ != null) {
                ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(str.concat(".priorResponse != null"));
            }
        }
    }

    public final ᛸᲈᛸᛷ ᛶᛴᛵᲁ() {
        int i = this.ᲇᛲᛲᛳ;
        if (i < 0) {
            ᛶᲀᲁᛲ.ᛸᛲᛵᲁ(this.ᲇᛲᛲᛳ, "code < 0: ");
            return null;
        }
        ᛵᛳᛴᛳ r1 = this.ᛶᛴᛵᲁ;
        if (r1 == null) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("request == null");
            return null;
        }
        ᛳᛲᲈᛸ r2 = this.ᲈᛵᲇᛶ;
        if (r2 == null) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("protocol == null");
            return null;
        }
        String str = this.ᛸᛲᛵᲁ;
        if (str == null) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("message == null");
            return null;
        }
        ᛶᛴᛵᛸ r5 = this.ᲇᛸᛵᛶ;
        ᲇᛳᛵᛶ r6 = this.ᛴᛱᛲᛵ;
        r6.getClass();
        return new ᛸᲈᛸᛷ(r1, r2, str, i, r5, ᛸᲁᛴᛵ.ᛴᛱᛲᛵ(r6), this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ, this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ);
    }
}
