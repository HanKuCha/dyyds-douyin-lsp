package yyds;

import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲇᛱᛸᲀ {
    public final WeakReference ᛶᛴᛵᲁ;
    public final Field ᲈᛵᲇᛶ;

    public ᲇᛱᛸᲀ(WeakReference weakReference, Field field) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-876792348413952L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-876835298086912L);
        this.ᛶᛴᛵᲁ = weakReference;
        this.ᲈᛵᲇᛶ = field;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲇᛱᛸᲀ)) {
            return false;
        }
        ᲇᛱᛸᲀ r3 = (ᲇᛱᛸᲀ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r3.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        return this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-876972737040384L));
        ᲁᛸᛵᛴ.ᛸᛳᛶᲁ(sb, this.ᛶᛴᛵᲁ, -877088701157376L);
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(')');
        return sb.toString();
    }
}
