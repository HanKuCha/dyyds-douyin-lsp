package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛴᛲᛴ extends ClassLoader {
    public ᛵᛴᛲᛴ(ClassLoader classLoader) {
        super(classLoader);
    }

    @Override // java.lang.ClassLoader
    public final Class findClass(String str) {
        return ᛵᛴᛲᛴ.class.getClassLoader().loadClass(str);
    }

    @Override // java.lang.ClassLoader
    public final Class loadClass(String str) {
        Class<?> clsLoadClass;
        try {
            if (!str.startsWith("com.airbnb.lottie") && (clsLoadClass = super.loadClass(str)) != null) {
                return clsLoadClass;
            }
        } catch (Throwable unused) {
        }
        return findClass(str);
    }

    @Override // java.lang.ClassLoader
    public final Class loadClass(String str, boolean z) {
        Class<?> clsLoadClass;
        try {
            if (!str.startsWith("com.airbnb.lottie") && (clsLoadClass = super.loadClass(str, z)) != null) {
                return clsLoadClass;
            }
        } catch (Throwable unused) {
        }
        return findClass(str);
    }
}
