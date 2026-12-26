package yyds;

import java.lang.reflect.Field;
import org.luckypray.dexkit.util.NativeReflect;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲀᛳᲀ implements ᛴᛳᲈᛲ {
    public final String ᛶᛴᛵᲁ;
    public final ᛷᲀᛲᛶ ᛸᛲᛵᲁ = new ᛷᲀᛲᛶ(new ᛸᲇᛷᛶ((Object) this, (byte) 3));
    public final String ᲇᛲᛲᛳ;
    public final String ᲈᛵᲇᛶ;

    public ᛱᲀᛳᲀ(String str) {
        int i = ᛷᛶᲈᛳ.ᲇᛳᛸᛱ(str, "->", 0, false, 6);
        int i2 = ᛷᛶᲈᛳ.ᲇᛳᛸᛱ(str, ":", i + 1, false, 4);
        if (i == -1 || i2 == -1) {
            throw new IllegalAccessError("not field descriptor: ".concat(str));
        }
        this.ᛶᛴᛵᲁ = ᛱᛸᛴᛷ.ᛶᛴᛵᲁ(str.substring(0, i));
        this.ᲈᛵᲇᛶ = str.substring(i + 2, i2);
        this.ᲇᛲᛲᛳ = ᛱᛸᛴᛷ.ᛶᛴᛵᲁ(str.substring(i2 + 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.reflect.Field] */
    /* JADX WARN: Type inference failed for: r5v8 */
    public static Field ᛶᛴᛵᲁ(ᛱᲀᛳᲀ r12, ClassLoader classLoader) {
        Object obj;
        Object obj2;
        r12.getClass();
        ᛷᲀᛲᛶ r0 = r12.ᛸᛲᛵᲁ;
        ᛶᛴᛲᲀ r1 = ᲇᲀᲀᛲ.ᛶᛴᛵᲁ;
        String str = r12.ᲈᛵᲇᛶ;
        Class cls = ᲇᲀᲀᛲ.ᛶᛴᛵᲁ(classLoader, r12.ᛶᛴᛵᲁ);
        try {
            obj = ᲇᲀᲀᛲ.ᛶᛴᛵᲁ(classLoader, r12.ᲇᛲᛲᛳ);
        } catch (Throwable th) {
            obj = new ᛴᲇᛴᛶ(th);
        }
        Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
        if (th2 != null) {
            NoSuchFieldException noSuchFieldException = new NoSuchFieldException("Field " + r12 + " not available: type missing");
            noSuchFieldException.initCause(th2);
            throw noSuchFieldException;
        }
        Class cls2 = (Class) obj;
        Class superclass = cls;
        while (true) {
            Boolean bool = 0;
            bool = 0;
            if (superclass == null) {
                for (Class superclass2 = cls; superclass2 != null; superclass2 = superclass2.getSuperclass()) {
                    try {
                        for (Field field : superclass2.getDeclaredFields()) {
                            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, field.getName()) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ((String) r0.getValue(), ᛱᛸᛴᛷ.ᲈᛵᲇᛶ(field.getType()))) {
                                field.setAccessible(true);
                                bool = field;
                                return bool;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                Field reflectedField = NativeReflect.getReflectedField(cls, str, (String) r0.getValue(), bool);
                if (reflectedField != null) {
                    reflectedField.setAccessible(true);
                    return reflectedField;
                }
                throw new NoSuchFieldException("Field " + r12 + " not found");
            }
            try {
                Field declaredField = superclass.getDeclaredField(str);
                declaredField.setAccessible(true);
                obj2 = declaredField;
            } catch (Throwable th3) {
                obj2 = new ᛴᲇᛴᛶ(th3);
            }
            Field field2 = (Field) (obj2 instanceof ᛴᲇᛴᛶ ? null : obj2);
            if (field2 != null && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(field2.getType(), cls2)) {
                return field2;
            }
            superclass = superclass.getSuperclass();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛱᲀᛳᲀ)) {
            return false;
        }
        ᛱᲀᛳᲀ r5 = (ᛱᲀᛳᲀ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r5.ᲇᛲᛲᛳ);
    }

    public final int hashCode() {
        return this.ᲇᛲᛲᛳ.hashCode() + (this.ᲈᛵᲇᛶ.hashCode() * 31) + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    public final String toString() {
        return ᛱᛸᛴᛷ.ᲇᛲᛲᛳ(this.ᛶᛴᛵᲁ) + "->" + this.ᲈᛵᲇᛶ + ":" + ((String) this.ᛸᛲᛵᲁ.getValue());
    }
}
