package yyds;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛷᛳᲇᛷ {
    public final String ᛶᛴᛵᲁ;
    public final WeakReference ᲇᛲᛲᛳ;
    public final long ᲈᛵᲇᛶ;

    public ᛷᛳᲇᛷ(String str, long j, WeakReference weakReference) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-705771045654528L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-705809700360192L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = j;
        this.ᲇᛲᛲᛳ = weakReference;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛷᛳᲇᛷ)) {
            return false;
        }
        ᛷᛳᲇᛷ r5 = (ᛷᛳᲇᛷ) obj;
        return this.ᛶᛴᛵᲁ.equals(r5.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ == r5.ᲈᛵᲇᛶ && this.ᲇᛲᛲᛳ.equals(r5.ᲇᛲᛲᛳ);
    }

    public final int hashCode() {
        return this.ᲇᛲᛲᛳ.hashCode() + ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(this.ᛶᛴᛵᲁ.hashCode() * 31, 31, this.ᲈᛵᲇᛶ);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-705908484608000L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -705977204084736L);
        ᲁᛴᛸᛱ.ᛸᛴᲈᛳ(sb, this.ᲈᛵᲇᛶ, -706037333626880L);
        sb.append(this.ᲇᛲᛲᛳ);
        sb.append(')');
        return sb.toString();
    }
}
