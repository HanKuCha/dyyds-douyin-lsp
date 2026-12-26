package yyds;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛲᛶᛷᲁ implements ᛴᛴᲇᲈ {
    @Override // yyds.ᛴᛴᲇᲈ
    public final ᛲᲁᛵᲈ ᛶᛴᛵᲁ(ᛷᛷᛶᛶ r2, ᛳᛶᲀᛲ r3) {
        Type genericComponentType;
        Type type = r3.ᲈᛵᲇᛶ;
        if (type instanceof GenericArrayType) {
            genericComponentType = ((GenericArrayType) type).getGenericComponentType();
        } else {
            if (!(type instanceof Class)) {
                return null;
            }
            Class cls = (Class) type;
            if (!cls.isArray()) {
                return null;
            }
            genericComponentType = cls.getComponentType();
        }
        return new ᲈᛲᲁᲁ(r2, r2.ᲇᛸᛵᛶ(new ᛳᛶᲀᛲ(genericComponentType)), ᛷᛵᛷᛳ.ᛲᛴᲁᛷ(genericComponentType));
    }
}
