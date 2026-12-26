package yyds;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛱᛳᛳ extends ᲈᛷᛸᲀ {
    public final /* synthetic */ int ᲇᛲᛲᛳ;
    public final /* synthetic */ Method ᲈᛵᲇᛶ;

    public ᛵᛱᛳᛳ(Method method, int i) {
        this.ᲈᛵᲇᛶ = method;
        this.ᲇᛲᛲᛳ = i;
    }

    @Override // yyds.ᲈᛷᛸᲀ
    public final Object ᛶᛴᛵᲁ(Class cls) {
        String str = ᛸᛴᲇ.ᲇᲈᛱᛵ(cls);
        if (str != null) {
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(str));
        }
        return this.ᲈᛵᲇᛶ.invoke(null, cls, Integer.valueOf(this.ᲇᛲᛲᛳ));
    }
}
