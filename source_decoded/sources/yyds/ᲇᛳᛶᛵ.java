package yyds;

import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛳᛶᛵ extends ClassLoader {
    public static final /* synthetic */ int ᛸᛲᛵᲁ = 0;
    public final ClassLoader ᛶᛴᛵᲁ;
    public final ClassLoader ᲇᛲᛲᛳ;
    public final ClassLoader ᲈᛵᲇᛶ;

    public native ᲇᛳᛶᛵ(ClassLoader classLoader, ClassLoader classLoader2);

    @Override // java.lang.ClassLoader
    public final native URL getResource(String str);

    @Override // java.lang.ClassLoader
    public final native Class loadClass(String str, boolean z);
}
