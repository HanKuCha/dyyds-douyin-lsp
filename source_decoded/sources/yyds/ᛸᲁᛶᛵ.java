package yyds;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲁᛶᛵ {
    public final byte ᛶᛴᛵᲁ;
    public final Method ᲈᛵᲇᛶ;

    /* JADX WARN: Multi-variable type inference failed */
    public ᛸᲁᛶᛵ(Method method, int i) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛸᲁᛶᛵ)) {
            return false;
        }
        ᛸᲁᛶᛵ r3 = (ᛸᲁᛶᛵ) obj;
        return this.ᛶᛴᛵᲁ == r3.ᛶᛴᛵᲁ && this.ᲈᛵᲇᛶ.getName().equals(r3.ᲈᛵᲇᛶ.getName());
    }

    public final int hashCode() {
        return this.ᲈᛵᲇᛶ.getName().hashCode() + (this.ᛶᛴᛵᲁ * 31);
    }
}
