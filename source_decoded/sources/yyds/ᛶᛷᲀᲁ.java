package yyds;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛷᲀᲁ {
    public static final ArrayDeque ᲈᛵᲇᛶ = new ArrayDeque(0);
    public Object ᛶᛴᛵᲁ;

    public static ᛶᛷᲀᲁ ᛶᛴᛵᲁ(Object obj) {
        ᛶᛷᲀᲁ r1;
        ArrayDeque arrayDeque = ᲈᛵᲇᛶ;
        synchronized (arrayDeque) {
            r1 = (ᛶᛷᲀᲁ) arrayDeque.poll();
        }
        if (r1 == null) {
            r1 = new ᛶᛷᲀᲁ();
        }
        r1.ᛶᛴᛵᲁ = obj;
        return r1;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ᛶᛷᲀᲁ) && this.ᛶᛴᛵᲁ.equals(((ᛶᛷᲀᲁ) obj).ᛶᛴᛵᲁ);
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }
}
