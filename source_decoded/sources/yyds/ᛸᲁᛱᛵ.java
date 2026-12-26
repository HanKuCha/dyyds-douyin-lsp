package yyds;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛸᲁᛱᛵ {
    public static final ᛵᛵᛶᲀ ᛶᛴᛵᲁ;

    static {
        Object obj;
        try {
            Method method = ᲇᲇᲈᲀ.class.getClassLoader().loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalSavedStateRegistryOwner", null);
            Annotation[] annotations = method.getAnnotations();
            int length = annotations.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    Object objInvoke = method.invoke(null, null);
                    if (objInvoke instanceof ᛵᛵᛶᲀ) {
                        obj = (ᛵᛵᛶᲀ) objInvoke;
                        break;
                    }
                } else if (!(annotations[i] instanceof ᛲᛳᛱᲁ)) {
                    i++;
                }
                obj = null;
                break;
            }
        } catch (Throwable th) {
            obj = new ᛴᲇᛴᛶ(th);
        }
        ᛵᛵᛶᲀ r0 = (ᛵᛵᛶᲀ) (obj instanceof ᛴᲇᛴᛶ ? null : obj);
        if (r0 == null) {
            r0 = new ᲈᲈᲀ(new ᲁᛲᛷᲁ((byte) 9), (byte) 1);
        }
        ᛶᛴᛵᲁ = r0;
    }
}
