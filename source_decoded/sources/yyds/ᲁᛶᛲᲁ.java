package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛶᛲᲁ {

    @ᛲᛱᲀᛲ("phoneCode")
    private final String ᛴᛱᛲᛵ;

    @ᛲᛱᲀᛲ("englishName")
    private final String ᛶᛴᛵᲁ;

    @ᛲᛱᲀᛲ("numericCode")
    private final String ᛸᛲᛵᲁ;

    @ᛲᛱᲀᛲ("code3")
    private final String ᲇᛲᛲᛳ;

    @ᛲᛱᲀᛲ("chineseName")
    private final String ᲇᛸᛵᛶ;

    @ᛲᛱᲀᛲ("code2")
    private final String ᲈᛵᲇᛶ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲁᛶᛲᲁ)) {
            return false;
        }
        ᲁᛶᛲᲁ r5 = (ᲁᛶᛲᲁ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r5.ᲇᛲᛲᛳ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ, r5.ᛸᛲᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛸᛵᛶ, r5.ᲇᛸᛵᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, r5.ᛴᛱᛲᛵ);
    }

    public final int hashCode() {
        return this.ᛴᛱᛲᛵ.hashCode() + ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲇᛸᛵᛶ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᛸᛲᛵᲁ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲇᛲᛲᛳ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲈᛵᲇᛶ, this.ᛶᛴᛵᲁ.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Country(englishName=");
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -1396178448551936L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲈᛵᲇᛶ, -1396217103257600L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲇᛲᛲᛳ, -1396255757963264L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛸᛲᛵᲁ, -1396320182472704L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲇᛸᛵᛶ, -1396384606982144L);
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(sb, this.ᛴᛱᛲᛵ, ')');
    }

    public final String ᛶᛴᛵᲁ() {
        return this.ᲇᛸᛵᛶ;
    }

    public final String ᲇᛲᛲᛳ() {
        return this.ᲇᛲᛲᛳ;
    }

    public final String ᲈᛵᲇᛶ() {
        return this.ᲈᛵᲇᛶ;
    }
}
