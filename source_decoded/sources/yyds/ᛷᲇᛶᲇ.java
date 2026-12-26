package yyds;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲇᛶᲇ {
    public static final ᛷᲇᛶᲇ ᲇᛲᛲᛳ = new ᛷᲇᛶᲇ();
    public final HashMap ᛶᛴᛵᲁ = new HashMap();
    public final HashMap ᲈᛵᲇᛶ = new HashMap();

    public static void ᲈᛵᲇᛶ(HashMap map, ᛸᲁᛶᛵ r4, ᛶᛴᛳᛲ r5, Class cls) {
        ᛶᛴᛳᛲ r0 = (ᛶᛴᛳᛲ) map.get(r4);
        if (r0 == null) {
            map.put(r4, r5);
            return;
        }
        if (r5 == r0) {
            return;
        }
        throw new IllegalArgumentException("Method " + r4.ᲈᛵᲇᛶ.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + String.valueOf(r0) + ", new value " + String.valueOf(r5));
    }

    public final ᛴᛴᛴᛵ ᛶᛴᛵᲁ(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.ᛶᛴᛵᲁ;
        if (superclass != null) {
            ᛴᛴᛴᛵ r4 = (ᛴᛴᛴᛵ) map2.get(superclass);
            if (r4 == null) {
                r4 = ᛶᛴᛵᲁ(superclass, null);
            }
            map.putAll(r4.ᲈᛵᲇᛶ);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            ᛴᛴᛴᛵ r8 = (ᛴᛴᛴᛵ) map2.get(cls2);
            if (r8 == null) {
                r8 = ᛶᛴᛵᲁ(cls2, null);
            }
            for (Map.Entry entry : r8.ᲈᛵᲇᛶ.entrySet()) {
                ᲈᛵᲇᛶ(map, (ᛸᲁᛶᛵ) entry.getKey(), (ᛶᛴᛳᛲ) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            ᛷᛸᲀᲁ r9 = (ᛷᛸᲀᲁ) method.getAnnotation(ᛷᛸᲀᲁ.class);
            if (r9 != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!ᛴᛶᛲᛲ.class.isAssignableFrom(parameterTypes[0])) {
                        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                    i = 1;
                }
                ᛶᛴᛳᛲ r10 = r9.value();
                if (parameterTypes.length > 1) {
                    if (!ᛶᛴᛳᛲ.class.isAssignableFrom(parameterTypes[1])) {
                        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("invalid parameter type. second arg must be an event");
                        return null;
                    }
                    if (r10 != ᛶᛴᛳᛲ.ON_ANY) {
                        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Second arg is supported only for ON_ANY value");
                        return null;
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("cannot have more than 2 params");
                    return null;
                }
                ᲈᛵᲇᛶ(map, new ᛸᲁᛶᛵ(method, i), r10, cls);
                z = true;
            }
        }
        ᛴᛴᛴᛵ r15 = new ᛴᛴᛴᛵ(map);
        map2.put(cls, r15);
        this.ᲈᛵᲇᛶ.put(cls, Boolean.valueOf(z));
        return r15;
    }
}
