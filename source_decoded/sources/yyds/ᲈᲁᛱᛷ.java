package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲁᛱᛷ {

    @ᛲᛱᲀᛲ("province")
    private final String ᛶᛴᛵᲁ;

    @ᛲᛱᲀᛲ("cityCode")
    private final String ᛸᛲᛵᲁ;

    @ᛲᛱᲀᛲ("adminCode")
    private final String ᲇᛲᛲᛳ;

    @ᛲᛱᲀᛲ("city")
    private final String ᲈᛵᲇᛶ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲈᲁᛱᛷ)) {
            return false;
        }
        ᲈᲁᛱᛷ r5 = (ᲈᲁᛱᛷ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r5.ᲇᛲᛲᛳ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ, r5.ᛸᛲᛵᲁ);
    }

    public final int hashCode() {
        return this.ᛸᛲᛵᲁ.hashCode() + ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲇᛲᛲᛳ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲈᛵᲇᛶ, this.ᛶᛴᛵᲁ.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CityCode(province=");
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -1392480481710080L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲈᛵᲇᛶ, -1392514841448448L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲇᛲᛲᛳ, -1392570676023296L);
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(sb, this.ᛸᛲᛵᲁ, ')');
    }

    public final String ᛶᛴᛵᲁ() {
        return this.ᲇᛲᛲᛳ;
    }

    public final String ᲇᛲᛲᛳ() {
        return this.ᛶᛴᛵᲁ;
    }

    public final String ᲈᛵᲇᛶ() {
        return this.ᲈᛵᲇᛶ;
    }
}
