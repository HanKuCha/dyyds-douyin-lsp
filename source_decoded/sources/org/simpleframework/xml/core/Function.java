package org.simpleframework.xml.core;

import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
class Function {
    private final boolean contextual;
    private final Method method;

    public Function(Method method, boolean z) {
        this.contextual = z;
        this.method = method;
    }

    public Object call(Context context, Object obj) {
        if (obj == null) {
            return null;
        }
        Map map = context.getSession().getMap();
        boolean z = this.contextual;
        Method method = this.method;
        return z ? method.invoke(obj, map) : method.invoke(obj, null);
    }

    public Function(Method method) {
        this(method, false);
    }
}
