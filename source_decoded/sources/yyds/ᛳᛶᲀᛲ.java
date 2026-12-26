package yyds;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛳᛶᲀᛲ<T> {
    public final Class ᛶᛴᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final Type ᲈᛵᲇᛶ;

    public ᛳᛶᲀᛲ() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
            if (parameterizedType.getRawType() == ᛳᛶᲀᛲ.class) {
                Type type = ᛷᛵᛷᛳ.ᛲᛲᛸᲈ(parameterizedType.getActualTypeArguments()[0]);
                if (!Objects.equals(System.getProperty("gson.allowCapturingTypeVariables"), "true")) {
                    ᛶᛴᛵᲁ(type);
                }
                this.ᲈᛵᲇᛶ = type;
                this.ᛶᛴᛵᲁ = ᛷᛵᛷᛳ.ᛲᛴᲁᛷ(type);
                this.ᲇᛲᛲᛳ = type.hashCode();
                return;
            }
        } else if (genericSuperclass == ᛳᛶᲀᛲ.class) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("TypeToken must be created with a type argument: new TypeToken<...>() {}; When using code shrinkers (ProGuard, R8, ...) make sure that generic signatures are preserved.\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#type-token-raw");
            throw null;
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Must only create direct subclasses of TypeToken");
        throw null;
    }

    public static void ᛶᛴᛵᲁ(Type type) {
        if (type instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type;
            throw new IllegalArgumentException("TypeToken type argument must not contain a type variable; captured type variable " + typeVariable.getName() + " declared by " + typeVariable.getGenericDeclaration() + "\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#typetoken-type-variable");
        }
        if (type instanceof GenericArrayType) {
            ᛶᛴᛵᲁ(((GenericArrayType) type).getGenericComponentType());
            return;
        }
        int i = 0;
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type ownerType = parameterizedType.getOwnerType();
            if (ownerType != null) {
                ᛶᛴᛵᲁ(ownerType);
            }
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments.length;
            while (i < length) {
                ᛶᛴᛵᲁ(actualTypeArguments[i]);
                i++;
            }
            return;
        }
        if (!(type instanceof WildcardType)) {
            if (type != null) {
                return;
            }
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("TypeToken captured `null` as type argument; probably a compiler / runtime bug");
            return;
        }
        WildcardType wildcardType = (WildcardType) type;
        for (Type type2 : wildcardType.getLowerBounds()) {
            ᛶᛴᛵᲁ(type2);
        }
        Type[] upperBounds = wildcardType.getUpperBounds();
        int length2 = upperBounds.length;
        while (i < length2) {
            ᛶᛴᛵᲁ(upperBounds[i]);
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ᛳᛶᲀᛲ) {
            return ᛷᛵᛷᛳ.ᲁᲈᛳᛸ(this.ᲈᛵᲇᛶ, ((ᛳᛶᲀᛲ) obj).ᲈᛵᲇᛶ);
        }
        return false;
    }

    public final int hashCode() {
        return this.ᲇᛲᛲᛳ;
    }

    public final String toString() {
        return ᛷᛵᛷᛳ.ᲇᲈᛷᲈ(this.ᲈᛵᲇᛶ);
    }

    public ᛳᛶᲀᛲ(Type type) {
        Type type2 = ᛷᛵᛷᛳ.ᛲᛲᛸᲈ(type);
        this.ᲈᛵᲇᛶ = type2;
        this.ᛶᛴᛵᲁ = ᛷᛵᛷᛳ.ᛲᛴᲁᛷ(type2);
        this.ᲇᛲᛲᛳ = type2.hashCode();
    }
}
