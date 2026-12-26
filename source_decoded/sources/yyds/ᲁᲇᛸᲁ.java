package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲁᲇᛸᲁ {
    public static final ᛷᛵᲈᛷ ᛶᛴᛵᲁ;

    static {
        ᛷᛵᲈᛷ r0 = null;
        try {
            r0 = (ᛷᛵᲈᛷ) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (r0 == null) {
            r0 = new ᛷᛵᲈᛷ();
        }
        ᛶᛴᛵᲁ = r0;
    }

    public static ᛱᛲᛸᲁ ᛶᛴᛵᲁ(Class cls) {
        ᛶᛴᛵᲁ.getClass();
        return new ᛱᛲᛸᲁ(cls);
    }

    public static void ᲈᛵᲇᛶ(ᲇᛶᛲᛵ r0) {
        ᛶᛴᛵᲁ.getClass();
    }
}
