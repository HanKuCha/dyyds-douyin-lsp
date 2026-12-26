package yyds;

import com.highcapable.kavaref.extension.ClassLoaderProvider;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲈᛱᛳᛳ {
    public static final /* synthetic */ int ᛶᛴᛵᲁ = 0;

    public static final Class ᛶᛴᛵᲁ(ClassLoader classLoader, String str) {
        if (classLoader == null) {
            classLoader = ClassLoaderProvider.INSTANCE.getClassLoader();
        }
        Class<?> cls = classLoader != null ? Class.forName(str, false, classLoader) : Class.forName(str);
        if (cls != null) {
            return cls;
        }
        ᛱᛶᲁᛸ.ᛷᲈᛸᲀ(str, "JVM class not resolved: ");
        return null;
    }

    public static Class ᲇᛲᛲᛳ(String str, ClassLoader classLoader, int i) {
        Object obj;
        if ((i & 1) != 0) {
            classLoader = null;
        }
        try {
            obj = ᛶᛴᛵᲁ(classLoader, str);
        } catch (Throwable th) {
            obj = new ᛴᲇᛴᛶ(th);
        }
        return (Class) (obj instanceof ᛴᲇᛴᛶ ? null : obj);
    }

    public static /* synthetic */ Class ᲈᛵᲇᛶ(String str, ClassLoader classLoader, int i) {
        if ((i & 1) != 0) {
            classLoader = null;
        }
        return ᛶᛴᛵᲁ(classLoader, str);
    }
}
