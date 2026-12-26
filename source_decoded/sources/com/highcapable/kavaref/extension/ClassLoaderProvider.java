package com.highcapable.kavaref.extension;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ClassLoaderProvider {
    public static final ClassLoaderProvider INSTANCE = new ClassLoaderProvider();
    private static ClassLoader classLoader;

    private ClassLoaderProvider() {
    }

    public final ClassLoader getClassLoader() {
        return classLoader;
    }

    public final void setClassLoader(ClassLoader classLoader2) {
        classLoader = classLoader2;
    }
}
