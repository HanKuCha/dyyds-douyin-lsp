package yyds;

import java.lang.reflect.Modifier;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲁᛳᲇ implements ᛴᛴᲇᲈ, Cloneable {
    public static final ᛱᲁᛳᲇ ᲁᲈᲁᛶ = new ᛱᲁᛳᲇ();
    public final List ᛲᛲᛸᲈ;
    public final List ᛴᛱᛲᛵ;

    public ᛱᲁᛳᲇ() {
        List list = Collections.EMPTY_LIST;
        this.ᛴᛱᛲᛵ = list;
        this.ᛲᛲᛸᲈ = list;
    }

    public final Object clone() {
        try {
            return (ᛱᲁᛳᲇ) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Override // yyds.ᛴᛴᲇᲈ
    public final ᛲᲁᛵᲈ ᛶᛴᛵᲁ(ᛷᛷᛶᛶ r9, ᛳᛶᲀᛲ r10) {
        Class cls = r10.ᛶᛴᛵᲁ;
        boolean z = ᲈᛵᲇᛶ(cls, true);
        boolean z2 = ᲈᛵᲇᛶ(cls, false);
        if (z || z2) {
            return new ᲀᛵᛳᛳ(this, z2, z, r9, r10);
        }
        return null;
    }

    public final boolean ᲈᛵᲇᛶ(Class cls, boolean z) {
        if (!z && !Enum.class.isAssignableFrom(cls)) {
            ᛳᛴᛱᛸ r0 = ᛴᛱᛱᛸ.ᛶᛴᛵᲁ;
            if (!Modifier.isStatic(cls.getModifiers()) && (cls.isAnonymousClass() || cls.isLocalClass())) {
                return true;
            }
        }
        Iterator it = (z ? this.ᛴᛱᛲᛵ : this.ᛲᛲᛸᲈ).iterator();
        if (!it.hasNext()) {
            return false;
        }
        it.next().getClass();
        ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
        return false;
    }
}
