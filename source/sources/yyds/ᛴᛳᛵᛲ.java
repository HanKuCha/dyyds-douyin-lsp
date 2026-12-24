package yyds;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛴᛳᛵᛲ {
    public final boolean ᛲᛲᛸᲈ;
    public final ᛷᲇᛴᛱ ᛴᛱᛲᛵ;
    public final View ᛶᛴᛵᲁ;
    public final ᲇᲇᲈᲀ ᛸᛲᛵᲁ;
    public final boolean ᛸᛳᛱᛷ;
    public final boolean ᲀᛵᛵᲁ;
    public final boolean ᲁᲈᲁᛶ;
    public final ᛷᛵᲇᲁ ᲇᛲᛲᛳ;
    public final ᛷᲇᛴᛱ ᲇᛸᛵᛶ;
    public final ᛴᛶᛲᛲ ᲈᛵᲇᛶ;

    public ᛴᛳᛵᛲ(View view, ᛴᛶᛲᛲ r4, ᛷᛵᲇᲁ r5, ᲇᲇᲈᲀ r6, ᛷᲇᛴᛱ r7, ᛷᲇᛴᛱ r8, boolean z, boolean z2, boolean z3, boolean z4) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-288188555333632L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-288231505006592L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-288295929516032L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-288381828861952L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-288484908077056L);
        this.ᛶᛴᛵᲁ = view;
        this.ᲈᛵᲇᛶ = r4;
        this.ᲇᛲᛲᛳ = r5;
        this.ᛸᛲᛵᲁ = r6;
        this.ᲇᛸᛵᛶ = r7;
        this.ᛴᛱᛲᛵ = r8;
        this.ᛲᛲᛸᲈ = z;
        this.ᲁᲈᲁᛶ = z2;
        this.ᛸᛳᛱᛷ = z3;
        this.ᲀᛵᛵᲁ = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ᛴᛳᛵᛲ) {
            ᛴᛳᛵᛲ r4 = (ᛴᛳᛵᛲ) obj;
            if (this.ᛶᛴᛵᲁ.equals(r4.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r4.ᲈᛵᲇᛶ) && this.ᲇᛲᛲᛳ.equals(r4.ᲇᛲᛲᛳ) && this.ᛸᛲᛵᲁ.equals(r4.ᛸᛲᛵᲁ) && this.ᲇᛸᛵᛶ == r4.ᲇᛸᛵᛶ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, r4.ᛴᛱᛲᛵ) && this.ᛲᛲᛸᲈ == r4.ᛲᛲᛸᲈ && this.ᲁᲈᲁᛶ == r4.ᲁᲈᲁᛶ && this.ᛸᛳᛱᛷ == r4.ᛸᛳᛱᛷ && this.ᲀᛵᛵᲁ == r4.ᲀᛵᛵᲁ) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.ᲇᛸᛵᛶ.hashCode() + ((this.ᛸᛲᛵᲁ.hashCode() + ((this.ᲇᛲᛲᛳ.hashCode() + ((this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31)) * 31)) * 31)) * 31)) * 31;
        ᛷᲇᛴᛱ r2 = this.ᛴᛱᛲᛵ;
        return Boolean.hashCode(this.ᲀᛵᛵᲁ) + ᲁᛲᲀᛸ.ᲇᛲᛲᛳ(ᲁᛲᲀᛸ.ᲇᛲᛲᛳ(ᲁᛲᲀᛸ.ᲇᛲᛲᛳ((iHashCode + (r2 == null ? 0 : r2.hashCode())) * 31, 31, this.ᛲᛲᛸᲈ), 31, this.ᲁᲈᲁᛶ), 31, this.ᛸᛳᛱᛷ);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-289099088400384L));
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-289193577680896L));
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-289270887092224L));
        sb.append(this.ᲇᛲᛲᛳ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-289369671340032L));
        sb.append(this.ᛸᛲᛵᲁ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-289485635457024L));
        sb.append(this.ᲇᛸᛵᛶ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-289631664345088L));
        sb.append(this.ᛴᛱᛲᛵ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-289812052971520L));
        ᲁᛴᛸᛱ.ᛶᛱᛳᛸ(sb, this.ᛲᛲᛸᲈ, -289928017088512L);
        ᲁᛴᛸᛱ.ᛶᛱᛳᛸ(sb, this.ᲁᲈᲁᛶ, -290065456041984L);
        ᲁᛴᛸᛱ.ᛶᛱᛳᛸ(sb, this.ᛸᛳᛱᛷ, -290220074864640L);
        return ᲁᛸᛵᛴ.ᛷᲈᛸᲀ(sb, this.ᲀᛵᛵᲁ, ')');
    }
}
