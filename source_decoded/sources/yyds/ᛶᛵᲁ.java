package yyds;

import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛵᲁ implements ParameterizedType {
    public final Type ᛲᛲᛸᲈ;
    public final Type ᛴᛱᛲᛵ;
    public final Type[] ᲁᲈᲁᛶ;

    public ᛶᛵᲁ(Type type, Class cls, Type... typeArr) {
        if (type == null && !Modifier.isStatic(cls.getModifiers()) && cls.getDeclaringClass() != null) {
            ᛶᲀᲁᛲ.ᲁᲈᲁᛶ(cls, "Must specify owner type for ");
            throw null;
        }
        this.ᛴᛱᛲᛵ = type != null ? ᛷᛵᛷᛳ.ᛲᛲᛸᲈ(type) : null;
        this.ᛲᛲᛸᲈ = ᛷᛵᛷᛳ.ᛲᛲᛸᲈ(cls);
        Type[] typeArr2 = (Type[]) typeArr.clone();
        this.ᲁᲈᲁᛶ = typeArr2;
        int length = typeArr2.length;
        for (int i = 0; i < length; i++) {
            ᛷᛵᛷᛳ.ᲁᲈᲁᛶ(this.ᲁᲈᲁᛶ[i]);
            Type[] typeArr3 = this.ᲁᲈᲁᛶ;
            typeArr3[i] = ᛷᛵᛷᛳ.ᛲᛲᛸᲈ(typeArr3[i]);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ParameterizedType) && ᛷᛵᛷᛳ.ᲁᲈᛳᛸ(this, (ParameterizedType) obj);
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return (Type[]) this.ᲁᲈᲁᛶ.clone();
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.ᛴᛱᛲᛵ;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.ᛲᛲᛸᲈ;
    }

    public final int hashCode() {
        int iHashCode = Arrays.hashCode(this.ᲁᲈᲁᛶ) ^ this.ᛲᛲᛸᲈ.hashCode();
        Type type = this.ᛴᛱᛲᛵ;
        return iHashCode ^ (type != null ? type.hashCode() : 0);
    }

    public final String toString() {
        Type[] typeArr = this.ᲁᲈᲁᛶ;
        int length = typeArr.length;
        Type type = this.ᛲᛲᛸᲈ;
        if (length == 0) {
            return ᛷᛵᛷᛳ.ᲇᲈᛷᲈ(type);
        }
        StringBuilder sb = new StringBuilder((length + 1) * 30);
        sb.append(ᛷᛵᛷᛳ.ᲇᲈᛷᲈ(type));
        sb.append("<");
        sb.append(ᛷᛵᛷᛳ.ᲇᲈᛷᲈ(typeArr[0]));
        for (int i = 1; i < length; i++) {
            sb.append(", ");
            sb.append(ᛷᛵᛷᛳ.ᲇᲈᛷᲈ(typeArr[i]));
        }
        sb.append(">");
        return sb.toString();
    }
}
