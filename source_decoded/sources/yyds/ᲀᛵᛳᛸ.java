package yyds;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛵᛳᛸ implements GenericArrayType {
    public final Type ᛴᛱᛲᛵ;

    public ᲀᛵᛳᛸ(Type type) {
        this.ᛴᛱᛲᛵ = ᛷᛵᛷᛳ.ᛲᛲᛸᲈ(type);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && ᛷᛵᛷᛳ.ᲁᲈᛳᛸ(this, (GenericArrayType) obj);
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.ᛴᛱᛲᛵ;
    }

    public final int hashCode() {
        return this.ᛴᛱᛲᛵ.hashCode();
    }

    public final String toString() {
        return ᛷᛵᛷᛳ.ᲇᲈᛷᲈ(this.ᛴᛱᛲᛵ) + "[]";
    }
}
