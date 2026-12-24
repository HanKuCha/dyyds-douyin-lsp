package yyds;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲇᲈᛸᛳ {
    public final Field ᛶᛴᛵᲁ;
    public final Constructor ᲇᛲᛲᛳ;
    public final Method ᲈᛵᲇᛶ;

    public ᲇᲈᛸᛳ(Field field, Method method, Constructor constructor) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-431034872631296L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-431095002173440L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-431142246813696L);
        this.ᛶᛴᛵᲁ = field;
        this.ᲈᛵᲇᛶ = method;
        this.ᲇᛲᛲᛳ = constructor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲇᲈᛸᛳ)) {
            return false;
        }
        ᲇᲈᛸᛳ r3 = (ᲇᲈᛸᛳ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ) && this.ᲇᛲᛲᛳ.equals(r3.ᲇᛲᛲᛳ);
    }

    public final int hashCode() {
        return this.ᲇᛲᛲᛳ.hashCode() + ((this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-431412829753344L) + this.ᛶᛴᛵᲁ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-431541678772224L) + this.ᲈᛵᲇᛶ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-431601808314368L) + this.ᲇᛲᛲᛳ + ')';
    }
}
