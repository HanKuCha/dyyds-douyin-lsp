package yyds;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛶᛲᛵ {
    public final ᲀᛸᲁᛱ ᛲᛲᛸᲈ;
    public final ᲀᛸᲁᛱ ᛴᛱᛲᛵ;
    public final String ᛶᛴᛵᲁ;
    public final HashMap ᛷᲈᛸᲀ = new HashMap();
    public final boolean ᛸᛲᛵᲁ;
    public final ᲀᛸᲁᛱ ᛸᛳᛱᛷ;
    public final ᛵᲈᲁᛷ ᲀᛵᛵᲁ;
    public final ᲀᛸᲁᛱ ᲁᲈᲁᛶ;
    public final ᲀᛸᲁᛱ ᲇᛲᛲᛳ;
    public final ᲀᛸᲁᛱ ᲇᛸᛵᛶ;
    public final ᲀᛸᲁᛱ ᲈᛵᲇᛶ;

    public ᛵᛶᛲᛵ(String str, ᲀᛸᲁᛱ r2, ᲀᛸᲁᛱ r3, boolean z, ᲀᛸᲁᛱ r5, ᲀᛸᲁᛱ r6, ᲀᛸᲁᛱ r7, ᲀᛸᲁᛱ r8, ᲀᛸᲁᛱ r9, ᛵᲈᲁᛷ r10) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = r3;
        this.ᛸᛲᛵᲁ = z;
        this.ᲇᛸᛵᛶ = r5;
        this.ᛴᛱᛲᛵ = r6;
        this.ᛲᛲᛸᲈ = r7;
        this.ᲁᲈᲁᛶ = r8;
        this.ᛸᛳᛱᛷ = r9;
        this.ᲀᛵᛵᲁ = r10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛵᛶᛲᛵ)) {
            return false;
        }
        ᛵᛶᛲᛵ r3 = (ᛵᛶᛲᛵ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r3.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r3.ᲈᛵᲇᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r3.ᲇᛲᛲᛳ) && this.ᛸᛲᛵᲁ == r3.ᛸᛲᛵᲁ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛸᛵᛶ, r3.ᲇᛸᛵᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, r3.ᛴᛱᛲᛵ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛲᛲᛸᲈ, r3.ᛲᛲᛸᲈ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲁᲈᲁᛶ, r3.ᲁᲈᲁᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛳᛱᛷ, r3.ᛸᛳᛱᛷ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲀᛵᛵᲁ, r3.ᲀᛵᛵᲁ);
    }

    public final int hashCode() {
        int i = ᲁᛲᲀᛸ.ᲇᛲᛲᛳ((this.ᲇᛲᛲᛳ.hashCode() + ((this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31)) * 31)) * 31, 31, this.ᛸᛲᛵᲁ);
        ᲀᛸᲁᛱ r3 = this.ᲇᛸᛵᛶ;
        int iHashCode = (i + (r3 == null ? 0 : r3.hashCode())) * 31;
        ᲀᛸᲁᛱ r4 = this.ᛴᛱᛲᛵ;
        int iHashCode2 = (iHashCode + (r4 == null ? 0 : r4.hashCode())) * 31;
        ᲀᛸᲁᛱ r5 = this.ᛲᛲᛸᲈ;
        int iHashCode3 = (iHashCode2 + (r5 == null ? 0 : r5.hashCode())) * 31;
        ᲀᛸᲁᛱ r6 = this.ᲁᲈᲁᛶ;
        int iHashCode4 = (iHashCode3 + (r6 == null ? 0 : r6.hashCode())) * 31;
        ᲀᛸᲁᛱ r7 = this.ᛸᛳᛱᛷ;
        int iHashCode5 = (iHashCode4 + (r7 == null ? 0 : r7.hashCode())) * 31;
        ᛵᲈᲁᛷ r8 = this.ᲀᛵᛵᲁ;
        return iHashCode5 + (r8 != null ? r8.hashCode() : 0);
    }

    public final String toString() {
        return "DynamicColor(name=" + this.ᛶᛴᛵᲁ + ", palette=" + this.ᲈᛵᲇᛶ + ", tone=" + this.ᲇᛲᛲᛳ + ", isBackground=" + this.ᛸᛲᛵᲁ + ", chromaMultiplier=" + this.ᲇᛸᛵᛶ + ", background=" + this.ᛴᛱᛲᛵ + ", secondBackground=" + this.ᛲᛲᛸᲈ + ", contrastCurve=" + this.ᲁᲈᲁᛶ + ", toneDeltaPair=" + this.ᛸᛳᛱᛷ + ", opacity=" + this.ᲀᛵᛵᲁ + ")";
    }

    public final double ᛶᛴᛵᲁ(ᲇᲇᛵᲁ r3) {
        return (r3.ᛷᲈᛸᲀ == 2 ? ᲈᛳᛷᛷ.ᲈᛵᲇᛶ : ᲈᛳᛷᛷ.ᛶᛴᛵᲁ).ᛷᲈᛸᲀ(r3, this);
    }

    public final ᛸᲀᲁᛳ ᲈᛵᲇᛶ() {
        ᛸᲀᲁᛳ r0 = new ᛸᲀᲁᛳ();
        r0.ᲈᛵᲇᛶ = this.ᛶᛴᛵᲁ;
        r0.ᲇᛲᛲᛳ = this.ᲈᛵᲇᛶ;
        r0.ᛸᛲᛵᲁ = this.ᲇᛲᛲᛳ;
        r0.ᛶᛴᛵᲁ = this.ᛸᛲᛵᲁ;
        r0.ᲇᛸᛵᛶ = this.ᲇᛸᛵᛶ;
        r0.ᛴᛱᛲᛵ = this.ᛴᛱᛲᛵ;
        r0.ᛲᛲᛸᲈ = this.ᛲᛲᛸᲈ;
        r0.ᲁᲈᲁᛶ = this.ᲁᲈᲁᛶ;
        r0.ᛸᛳᛱᛷ = this.ᛸᛳᛱᛷ;
        r0.ᲀᛵᛵᲁ = this.ᲀᛵᛵᲁ;
        return r0;
    }
}
