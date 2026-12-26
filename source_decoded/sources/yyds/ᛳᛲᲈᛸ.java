package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public enum ᛳᛲᲈᛸ {
    ᛲᛲᛸᲈ("http/1.0"),
    ᲁᲈᲁᛶ("http/1.1"),
    ᛸᛳᛱᛷ("spdy/3.1"),
    ᲀᛵᛵᲁ("h2"),
    ᛷᲈᛸᲀ("h2_prior_knowledge"),
    ᲁᲈᛳᛸ("quic"),
    ᛶᛲᲁᲀ("h3");

    public final String ᛴᛱᛲᛵ;

    ᛳᛲᲈᛸ(String str) {
        this.ᛴᛱᛲᛵ = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.ᛴᛱᛲᛵ;
    }
}
