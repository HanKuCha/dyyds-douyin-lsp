package yyds;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛴᛷ implements WildcardType {
    public final Type ᛲᛲᛸᲈ;
    public final Type ᛴᛱᛲᛵ;

    public ᛲᛴᛷ(Type[] typeArr, Type[] typeArr2) {
        if (typeArr2.length > 1) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("At most one lower bound is supported");
            throw null;
        }
        if (typeArr.length != 1) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Exactly one upper bound must be specified");
            throw null;
        }
        if (typeArr2.length != 1) {
            ᛷᛵᛷᛳ.ᲁᲈᲁᛶ(typeArr[0]);
            this.ᛲᛲᛸᲈ = null;
            this.ᛴᛱᛲᛵ = ᛷᛵᛷᛳ.ᛲᛲᛸᲈ(typeArr[0]);
        } else {
            ᛷᛵᛷᛳ.ᲁᲈᲁᛶ(typeArr2[0]);
            if (typeArr[0] != Object.class) {
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("When lower bound is specified, upper bound must be Object");
                throw null;
            }
            this.ᛲᛲᛸᲈ = ᛷᛵᛷᛳ.ᛲᛲᛸᲈ(typeArr2[0]);
            this.ᛴᛱᛲᛵ = Object.class;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof WildcardType) && ᛷᛵᛷᛳ.ᲁᲈᛳᛸ(this, (WildcardType) obj);
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.ᛲᛲᛸᲈ;
        return type != null ? new Type[]{type} : ᛷᛵᛷᛳ.ᲈᛵᲇᛶ;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        return new Type[]{this.ᛴᛱᛲᛵ};
    }

    public final int hashCode() {
        Type type = this.ᛲᛲᛸᲈ;
        return (type != null ? type.hashCode() + 31 : 1) ^ (this.ᛴᛱᛲᛵ.hashCode() + 31);
    }

    public final String toString() {
        Type type = this.ᛲᛲᛸᲈ;
        if (type != null) {
            return "? super " + ᛷᛵᛷᛳ.ᲇᲈᛷᲈ(type);
        }
        Type type2 = this.ᛴᛱᛲᛵ;
        if (type2 == Object.class) {
            return "?";
        }
        return "? extends " + ᛷᛵᛷᛳ.ᲇᲈᛷᲈ(type2);
    }
}
