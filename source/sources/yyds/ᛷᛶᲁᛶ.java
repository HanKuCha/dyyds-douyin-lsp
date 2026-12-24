package yyds;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛷᛶᲁᛶ {
    public final String ᛶᛴᛵᲁ;
    public final WeakReference ᲇᛲᛲᛳ;
    public final int ᲈᛵᲇᛶ;

    public ᛷᛶᲁᛶ(String str, int i, WeakReference weakReference) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-676363404578816L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-676393469349888L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = i;
        this.ᲇᛲᛲᛳ = weakReference;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛷᛶᲁᛶ)) {
            return false;
        }
        ᛷᛶᲁᛶ r3 = (ᛷᛶᲁᛶ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ == r3.ᲈᛵᲇᛶ && this.ᲇᛲᛲᛳ.equals(r3.ᲇᛲᛲᛳ);
    }

    public final int hashCode() {
        return this.ᲇᛲᛲᛳ.hashCode() + ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲈᛵᲇᛶ, this.ᛶᛴᛵᲁ.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-676509433466880L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -676621102616576L);
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᲈᛵᲇᛶ, -676694117060608L);
        sb.append(this.ᲇᛲᛲᛳ);
        sb.append(')');
        return sb.toString();
    }
}
