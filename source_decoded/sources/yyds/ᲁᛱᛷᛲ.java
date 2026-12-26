package yyds;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲁᛱᛷᛲ {
    public static final Method ᛶᛴᛵᲁ;
    public static final Method ᲈᛵᲇᛶ;

    static {
        Method method;
        Method method2;
        Method[] methods = Throwable.class.getMethods();
        int length = methods.length;
        int i = 0;
        while (true) {
            method = null;
            if (i >= length) {
                method2 = null;
                break;
            }
            method2 = methods[i];
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method2.getName(), "addSuppressed") && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᲁᲇᲁᲈ.ᛸᛲᛱᲀ(method2.getParameterTypes()), Throwable.class)) {
                break;
            } else {
                i++;
            }
        }
        ᛶᛴᛵᲁ = method2;
        for (Method method3 : methods) {
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method3.getName(), "getSuppressed")) {
                method = method3;
                break;
            }
        }
        ᲈᛵᲇᛶ = method;
    }
}
