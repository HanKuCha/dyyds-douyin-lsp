package yyds;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛲᲇᲈ extends ClassLoader {
    public static final String ᛶᛴᛵᲁ = ᛲᲁᛱᛷ.class.getName();
    public static final Class[] ᲈᛵᲇᛶ;

    static {
        Class cls = Integer.TYPE;
        ᲈᛵᲇᛶ = new Class[]{String.class, byte[].class, cls, cls};
    }

    public ᛱᛲᲇᲈ(ClassLoader classLoader) {
        super(classLoader);
    }

    @Override // java.lang.ClassLoader
    public final synchronized Class loadClass(String str, boolean z) {
        if (str.equals(ᛶᛴᛵᲁ)) {
            return ᛲᲁᛱᛷ.class;
        }
        return super.loadClass(str, z);
    }

    public final Class ᛶᛴᛵᲁ(String str, byte[] bArr) {
        try {
            Method declaredMethod = ClassLoader.class.getDeclaredMethod("defineClass", ᲈᛵᲇᛶ);
            declaredMethod.setAccessible(true);
            return (Class) declaredMethod.invoke(getParent(), str, bArr, 0, Integer.valueOf(bArr.length));
        } catch (Exception unused) {
            return defineClass(str, bArr, 0, bArr.length);
        }
    }
}
