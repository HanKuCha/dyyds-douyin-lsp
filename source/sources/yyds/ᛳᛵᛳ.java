package yyds;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛳᛵᛳ implements Serializable {

    @ᛲᛱᲀᛲ("displayName")
    private final String ᛲᛲᛸᲈ;

    @ᛲᛱᲀᛲ("key")
    private final String ᛴᛱᛲᛵ;

    @ᛲᛱᲀᛲ("emojiJson")
    private final String ᛸᛳᛱᛷ;

    @ᛲᛱᲀᛲ("ownerUserId")
    private final String ᲀᛵᛵᲁ;

    @ᛲᛱᲀᛲ("previewUrl")
    private final String ᲁᲈᲁᛶ;

    public ᛳᛵᛳ(String str, String str2, String str3, String str4, String str5) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1396440441556992L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1396457621426176L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1396509161033728L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1396556405673984L);
        this.ᛴᛱᛲᛵ = str;
        this.ᛲᛲᛸᲈ = str2;
        this.ᲁᲈᲁᛶ = str3;
        this.ᛸᛳᛱᛷ = str4;
        this.ᲀᛵᛵᲁ = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛳᛵᛳ)) {
            return false;
        }
        ᛳᛵᛳ r5 = (ᛳᛵᛳ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, r5.ᛴᛱᛲᛵ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛲᛲᛸᲈ, r5.ᛲᛲᛸᲈ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲁᲈᲁᛶ, r5.ᲁᲈᲁᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛳᛱᛷ, r5.ᛸᛳᛱᛷ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲀᛵᛵᲁ, r5.ᲀᛵᛵᲁ);
    }

    public final int hashCode() {
        return ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᛸᛳᛱᛷ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲁᲈᲁᛶ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᛲᛲᛸᲈ, this.ᛴᛱᛲᛵ.hashCode() * 31, 31), 31), 31) + (this.ᲀᛵᛵᲁ == null ? 0 : this.ᲀᛵᛵᲁ.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1396775449006080L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛴᛱᛲᛵ, -1396869938286592L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛲᛲᛸᲈ, -1396934362796032L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲁᲈᲁᛶ, -1396994492338176L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛸᛳᛱᛷ, -1397050326913024L);
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(sb, this.ᲀᛵᛵᲁ, ')');
    }

    public final String ᛶᛴᛵᲁ() {
        return this.ᛲᛲᛸᲈ;
    }

    public final String ᛸᛲᛵᲁ() {
        return this.ᲀᛵᛵᲁ;
    }

    public final String ᲇᛲᛲᛳ() {
        return this.ᛴᛱᛲᛵ;
    }

    public final String ᲇᛸᛵᛶ() {
        return this.ᲁᲈᲁᛶ;
    }

    public final String ᲈᛵᲇᛶ() {
        return this.ᛸᛳᛱᛷ;
    }

    public ᛳᛵᛳ() {
        this(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1396599355346944L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1396603650314240L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1396607945281536L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1396612240248832L), null);
    }
}
