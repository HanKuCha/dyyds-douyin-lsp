package com.highcapable.kavaref.extension;

import com.highcapable.kavaref.extension.TypeRef;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import yyds.ᛱᛶᲁᛸ;
import yyds.ᛳᛴᛱᛸ;
import yyds.ᛷᛲᲁᛶ;
import yyds.ᛷᲀᛲᛶ;
import yyds.ᛸᲁᛴᛵ;
import yyds.ᛸᲁᲇᛱ;
import yyds.ᲀᛳᲈᲈ;
import yyds.ᲁᲇᛸᲁ;
import yyds.ᲁᲇᲁᲈ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class TypeRef<T> {
    private final ᲀᛳᲈᲈ rawType$delegate;
    private final ᲀᛳᲈᲈ type$delegate;

    public TypeRef() {
        final byte b = 0;
        this.type$delegate = new ᛷᲀᛲᛶ(new ᛷᛲᲁᛶ(this) { // from class: yyds.ᛴᛷᲁᛷ
            public final /* synthetic */ TypeRef ᛲᛲᛸᲈ;

            {
                this.ᛲᛲᛸᲈ = this;
            }

            @Override // yyds.ᛷᛲᲁᛶ
            public final Object ᲈᛵᲇᛶ() {
                byte b2 = b;
                TypeRef typeRef = this.ᛲᛲᛸᲈ;
                switch (b2) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        return TypeRef.type_delegate$lambda$0(typeRef);
                    default:
                        return TypeRef.rawType_delegate$lambda$0(typeRef);
                }
            }
        });
        final byte b2 = 1;
        this.rawType$delegate = new ᛷᲀᛲᛶ(new ᛷᛲᲁᛶ(this) { // from class: yyds.ᛴᛷᲁᛷ
            public final /* synthetic */ TypeRef ᛲᛲᛸᲈ;

            {
                this.ᛲᛲᛸᲈ = this;
            }

            @Override // yyds.ᛷᛲᲁᛶ
            public final Object ᲈᛵᲇᛶ() {
                byte b3 = b2;
                TypeRef typeRef = this.ᛲᛲᛸᲈ;
                switch (b3) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        return TypeRef.type_delegate$lambda$0(typeRef);
                    default:
                        return TypeRef.rawType_delegate$lambda$0(typeRef);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Class rawType_delegate$lambda$0(TypeRef typeRef) {
        return ᛳᛴᛱᛸ.ᛶᲈᛸ(typeRef.getType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Type type_delegate$lambda$0(TypeRef typeRef) {
        Type genericSuperclass = typeRef.getClass().getGenericSuperclass();
        Class<TypeRef> cls = TypeRef.class;
        if (!(genericSuperclass instanceof ParameterizedType)) {
            Class<TypeRef> cls2 = ᛸᲁᲇᛱ.ᛲᛴᲁᛷ(ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(cls));
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(genericSuperclass, cls2 != null ? cls2 : TypeRef.class)) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("TypeRef must be created with a type argument: object : TypeRef<...>() {}.");
                return null;
            }
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Must only create direct subclasses of TypeRef.");
            return null;
        }
        ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
        Type rawType = parameterizedType.getRawType();
        Class<TypeRef> cls3 = ᛸᲁᲇᛱ.ᛲᛴᲁᛷ(ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(cls));
        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(rawType, cls3 != null ? cls3 : TypeRef.class)) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Must only create direct subclasses of TypeRef.");
            return null;
        }
        Type type = (Type) ᲁᲇᲁᲈ.ᛷᲀᛸᛶ(parameterizedType.getActualTypeArguments());
        if (type != null) {
            return type;
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Type argument cannot be null.");
        return null;
    }

    public boolean equals(Object obj) {
        return (obj instanceof TypeRef) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(getType(), ((TypeRef) obj).getType());
    }

    public final Class<T> getRawType() {
        return (Class) this.rawType$delegate.getValue();
    }

    public final Type getType() {
        return (Type) this.type$delegate.getValue();
    }

    public int hashCode() {
        return getType().hashCode();
    }

    public String toString() {
        return getType().toString();
    }
}
