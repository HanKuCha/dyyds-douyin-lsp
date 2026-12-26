package yyds;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛵᲀᛲ {
    public final ᛵᲇᛳᲀ ᛲᛲᛸᲈ;
    public final boolean ᛴᛱᛲᛵ;
    public final ᲇᛶᛷᛵ ᛶᛴᛵᲁ;
    public final int ᛸᛲᛵᲁ;
    public final ᲈᲁᛶ ᛸᛳᛱᛷ;
    public final long ᲀᛵᛵᲁ;
    public final ᲀᲈᲈᲁ ᲁᲈᲁᛶ;
    public final List ᲇᛲᛲᛳ;
    public final boolean ᲇᛸᛵᛶ;
    public final ᛵᛶᲀᛶ ᲈᛵᲇᛶ;

    /* JADX WARN: Multi-variable type inference failed */
    public ᛲᛵᲀᛲ(ᲇᛶᛷᛵ r1, ᛵᛶᲀᛶ r2, List list, int i, boolean z, int i2, ᛵᲇᛳᲀ r7, ᲀᲈᲈᲁ r8, ᲈᲁᛶ r9, long j) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = list;
        this.ᛸᛲᛵᲁ = i;
        this.ᲇᛸᛵᛶ = z;
        this.ᛴᛱᛲᛵ = i2;
        this.ᛲᛲᛸᲈ = r7;
        this.ᲁᲈᲁᛶ = r8;
        this.ᛸᛳᛱᛷ = r9;
        this.ᲀᛵᛵᲁ = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛲᛵᲀᛲ)) {
            return false;
        }
        ᛲᛵᲀᛲ r3 = (ᛲᛵᲀᛲ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r3.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r3.ᲈᛵᲇᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r3.ᲇᛲᛲᛳ) && this.ᛸᛲᛵᲁ == r3.ᛸᛲᛵᲁ && this.ᲇᛸᛵᛶ == r3.ᲇᛸᛵᛶ && this.ᛴᛱᛲᛵ == r3.ᛴᛱᛲᛵ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛲᛲᛸᲈ, r3.ᛲᛲᛸᲈ) && this.ᲁᲈᲁᛶ == r3.ᲁᲈᲁᛶ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛳᛱᛷ, r3.ᛸᛳᛱᛷ) && ᛴᲁᛸᛵ.ᛶᛴᛵᲁ(this.ᲀᛵᛵᲁ, r3.ᲀᛵᛵᲁ);
    }

    public final int hashCode() {
        return Long.hashCode(this.ᲀᛵᛵᲁ) + ((this.ᛸᛳᛱᛷ.hashCode() + ((this.ᲁᲈᲁᛶ.hashCode() + ((this.ᛲᛲᛸᲈ.hashCode() + ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᛴᛱᛲᛵ ? 1 : 0, ᲁᛲᲀᛸ.ᲇᛲᛲᛳ((((this.ᲇᛲᛲᛳ.hashCode() + ((this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31)) * 31)) * 31) + this.ᛸᛲᛵᲁ) * 31, 31, this.ᲇᛸᛵᛶ), 31)) * 31)) * 31)) * 31);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("TextLayoutInput(text=");
        sb.append((Object) this.ᛶᛴᛵᲁ);
        sb.append(", style=");
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(", placeholders=");
        sb.append(this.ᲇᛲᛲᛳ);
        sb.append(", maxLines=");
        sb.append(this.ᛸᛲᛵᲁ);
        sb.append(", softWrap=");
        sb.append(this.ᲇᛸᛵᛶ);
        sb.append(", overflow=");
        boolean z = this.ᛴᛱᛲᛵ;
        if (z == 1) {
            str = "Clip";
        } else if (z == 2) {
            str = "Ellipsis";
        } else if (z == 5) {
            str = "MiddleEllipsis";
        } else if (z == 3) {
            str = "Visible";
        } else {
            str = z == 4 ? "StartEllipsis" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", density=");
        sb.append(this.ᛲᛲᛸᲈ);
        sb.append(", layoutDirection=");
        sb.append(this.ᲁᲈᲁᛶ);
        sb.append(", fontFamilyResolver=");
        sb.append(this.ᛸᛳᛱᛷ);
        sb.append(", constraints=");
        sb.append((Object) ᛴᲁᛸᛵ.ᲀᛵᛵᲁ(this.ᲀᛵᛵᲁ));
        sb.append(')');
        return sb.toString();
    }
}
