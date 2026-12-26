package yyds;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲁᲇᲀ {
    public final String ᛶᛴᛵᲁ;
    public final Object[] ᛸᛲᛵᲁ;
    public final ᲈᛸᛴᛵ ᲇᛲᛲᛳ;
    public final String ᲈᛵᲇᛶ;

    public ᲁᲁᲇᲀ(String str, String str2, ᲈᛸᛴᛵ r3, Object... objArr) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = str2;
        this.ᲇᛲᛲᛳ = r3;
        this.ᛸᛲᛵᲁ = objArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ᲁᲁᲇᲀ)) {
            return false;
        }
        ᲁᲁᲇᲀ r3 = (ᲁᲁᲇᲀ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ) && this.ᲇᛲᛲᛳ.equals(r3.ᲇᛲᛲᛳ) && Arrays.equals(this.ᛸᛲᛵᲁ, r3.ᛸᛲᛵᲁ);
    }

    public final int hashCode() {
        return ((this.ᛶᛴᛵᲁ.hashCode() ^ Integer.rotateLeft(this.ᲈᛵᲇᛶ.hashCode(), 8)) ^ Integer.rotateLeft(this.ᲇᛲᛲᛳ.hashCode(), 16)) ^ Integer.rotateLeft(Arrays.hashCode(this.ᛸᛲᛵᲁ), 24);
    }

    public final String toString() {
        String string = Arrays.toString(this.ᛸᛲᛵᲁ);
        StringBuilder sb = new StringBuilder();
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(" : ");
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(" ");
        sb.append(this.ᲇᛲᛲᛳ);
        return ᲁᛸᛵᛴ.ᲀᛵᛵᲁ(sb, " ", string);
    }
}
