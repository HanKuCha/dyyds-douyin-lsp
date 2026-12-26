package yyds;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛲᛸᲁ implements ᛸᛸᲀᛴ {
    public static final Map ᲈᛵᲇᛶ;
    public final Class ᛶᛴᛵᲁ;

    static {
        List list = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(ᛷᛲᲁᛶ.class, ᲀᛸᲁᛱ.class, ᛶᲀᲇᲁ.class, ᛱᲀᛶᲁ.class, ᛴᲇᛷᲁ.class, ᲈᛴᛱᛷ.class, ᲀᛵᛴᛴ.class, ᛳᛲᲇᛲ.class, ᛴᛳᲈᛵ.class, ᲀᛱᛷᛱ.class, ᛸᛳᛷᲀ.class, ᲀᛴᛱᛲ.class, ᛴᲁᛱᛸ.class, ᛱᲈᲈᲇ.class, ᛶᛱᛲᛸ.class, ᛷᛱᲇᛳ.class, ᛵᛱᛴᲁ.class, ᲈᛲᛲᲀ.class, ᛵᛱᛴᲈ.class, ᛸᛴᛳ.class, ᛷᲁᛷ.class, ᛱᛱᛸᛷ.class, ᛳᛵᲁᛴ.class);
        ArrayList arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                ᛸᲁᛴᛵ.ᛵᛱᛲᛴ();
                throw null;
            }
            arrayList.add(new ᲇᲀᛶᛲ((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        ᲈᛵᲇᛶ = ᛲᲈᛴᛵ.ᲈᛴᛱᲇ(arrayList);
    }

    public ᛱᛲᛸᲁ(Class cls) {
        this.ᛶᛴᛵᲁ = cls;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ᛱᛲᛸᲁ) && ᛸᲁᲇᛱ.ᲁᛱᲇᛳ(this).equals(ᛸᲁᲇᛱ.ᲁᛱᲇᛳ((ᛱᛲᛸᲁ) obj));
    }

    public final int hashCode() {
        return ᛸᲁᲇᛱ.ᲁᛱᲇᛳ(this).hashCode();
    }

    public final String toString() {
        return this.ᛶᛴᛵᲁ.toString() + " (Kotlin reflection is not available)";
    }

    @Override // yyds.ᛸᛸᲀᛴ
    public final Class ᛶᛴᛵᲁ() {
        return this.ᛶᛴᛵᲁ;
    }

    public final boolean ᛸᛲᛵᲁ(Object obj) {
        Map map = ᲈᛵᲇᛶ;
        Class cls = this.ᛶᛴᛵᲁ;
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return ᛶᛸᛵᛶ.ᲇᲈᛷᲈ(num.intValue(), obj);
        }
        if (cls.isPrimitive()) {
            cls = ᛸᲁᲇᛱ.ᲁᛱᲇᛳ(ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(cls));
        }
        return cls.isInstance(obj);
    }

    public final String ᲇᛲᛲᛳ() {
        String str;
        Class cls = this.ᛶᛴᛵᲁ;
        String strConcat = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            if (!cls.isArray()) {
                String str2 = ᛵᛳᲁᲈ.ᛳᲈᲁᛲ(cls.getName());
                return str2 == null ? cls.getSimpleName() : str2;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (str = ᛵᛳᲁᲈ.ᛳᲈᲁᛲ(componentType.getName())) != null) {
                strConcat = str.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            String str3 = enclosingMethod.getName() + '$';
            int i = ᛷᛶᲈᛳ.ᲇᛳᛸᛱ(simpleName, str3, 0, false, 6);
            if (i != -1) {
                return simpleName.substring(str3.length() + i, simpleName.length());
            }
        } else {
            Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
            if (enclosingConstructor == null) {
                return ᛷᛶᲈᛳ.ᲈᛵᛷᛶ(simpleName, '$');
            }
            String str4 = enclosingConstructor.getName() + '$';
            int i2 = ᛷᛶᲈᛳ.ᲇᛳᛸᛱ(simpleName, str4, 0, false, 6);
            if (i2 != -1) {
                return simpleName.substring(str4.length() + i2, simpleName.length());
            }
        }
        return simpleName;
    }

    public final String ᲈᛵᲇᛶ() {
        String str;
        Class cls = this.ᛶᛴᛵᲁ;
        String strConcat = null;
        if (cls.isAnonymousClass() || cls.isLocalClass()) {
            return null;
        }
        if (!cls.isArray()) {
            String str2 = ᛵᛳᲁᲈ.ᲇᛸᛵᛶ(cls.getName());
            return str2 == null ? cls.getCanonicalName() : str2;
        }
        Class<?> componentType = cls.getComponentType();
        if (componentType.isPrimitive() && (str = ᛵᛳᲁᲈ.ᲇᛸᛵᛶ(componentType.getName())) != null) {
            strConcat = str.concat("Array");
        }
        return strConcat == null ? "kotlin.Array" : strConcat;
    }
}
