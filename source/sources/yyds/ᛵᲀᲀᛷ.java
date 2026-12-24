package yyds;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛵᲀᲀᛷ {
    public static final ᛵᲀᲀᛷ ᛶᛴᛵᲁ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-682874574999552L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-683132273037312L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-683561769766912L);
        ᛶᛴᛵᲁ = new ᛵᲀᲀᛷ();
    }

    public static Object ᛶᛴᛵᲁ(Class cls, String str, String str2) {
        Object next;
        ᲈᛴᛳᛲ r6 = ᛶᛵᲈ.ᲁᛵᲀᛵ(new ᲁᲁᛴᲈ(cls, null));
        while (true) {
            if (!r6.hasNext()) {
                next = null;
                break;
            }
            next = r6.next();
            Constructor constructor = (Constructor) next;
            if (constructor.getParameterTypes().length == 2 && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(constructor.getParameterTypes()[0], String.class) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(constructor.getParameterTypes()[1], String.class)) {
                break;
            }
        }
        Constructor constructor2 = (Constructor) next;
        if (constructor2 == null) {
            return null;
        }
        constructor2.setAccessible(true);
        return constructor2.newInstance(str, str2);
    }

    public static void ᲇᛲᛲᛳ(Aweme aweme, Object obj, String str) {
        Object obj2;
        Object obj3;
        Object obj4;
        Object next;
        Field field;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-680817285664768L);
        if (obj == null) {
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-682823035392000L));
            return;
        }
        try {
            String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-680868825272320L);
            Class<?> superclass = obj.getClass();
            while (true) {
                obj3 = null;
                if (superclass == null || superclass.equals(Object.class)) {
                    obj4 = null;
                    break;
                }
                Field[] declaredFields = superclass.getDeclaredFields();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-682625466896384L);
                int length = declaredFields.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        field = null;
                        break;
                    }
                    field = declaredFields[i];
                    if (field.getType().getName().equals(str2)) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (field != null) {
                    field.setAccessible(true);
                    obj4 = field.get(obj);
                    break;
                }
                superclass = superclass.getSuperclass();
            }
            if (obj4 == null) {
                throw new IllegalStateException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-681126523310080L).toString());
            }
            Method method = ᲈᛵᲇᛶ(obj4, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-681246782394368L));
            Object objInvoke = method != null ? method.invoke(obj4, null) : null;
            Iterable iterable = objInvoke instanceof Iterable ? (Iterable) objInvoke : null;
            if (iterable == null) {
                throw new IllegalStateException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-681306911936512L).toString());
            }
            Iterator it = iterable.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(next != null ? next.getClass().getName() : null, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-681448645857280L)));
            if (next == null) {
                throw new IllegalStateException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-681878142586880L).toString());
            }
            Method method2 = ᲈᛵᲇᛶ(next, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-682006991605760L));
            Object objInvoke2 = method2 != null ? method2.invoke(next, null) : null;
            String str3 = objInvoke2 instanceof String ? (String) objInvoke2 : null;
            if (str3 == null) {
                throw new IllegalStateException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-682062826180608L).toString());
            }
            ᲈᛴᛳᛲ r2 = ᛶᛵᲈ.ᲁᛵᲀᛵ(new ᲈᛳᛶᛳ(next.getClass(), null));
            while (r2.hasNext()) {
                Object next2 = r2.next();
                Method method3 = (Method) next2;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method3.getName(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-682174495330304L)) && method3.getParameterTypes().length == 2 && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method3.getParameterTypes()[0], String.class) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method3.getReturnType(), Void.TYPE)) {
                    obj3 = next2;
                    break;
                }
            }
            Method method4 = (Method) obj3;
            if (method4 == null) {
                throw new IllegalStateException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-682290459447296L).toString());
            }
            Class<?> cls = method4.getParameterTypes()[1];
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-682410718531584L);
            Object obj5 = ᛶᛴᛵᲁ(cls, str3, str);
            if (obj5 == null) {
                throw new IllegalStateException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-682449373237248L).toString());
            }
            method4.setAccessible(true);
            method4.invoke(next, str3, obj5);
            obj2 = Boolean.TRUE;
            Throwable th = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
            if (th != null) {
                String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-682586812190720L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str4, th);
                ᛶᛴᛵᲁ.getClass();
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-682823035392000L));
                obj2 = Boolean.FALSE;
            }
        } catch (Throwable th2) {
            obj2 = new ᛴᲇᛴᛶ(th2);
        }
    }

    public static Method ᲈᛵᲇᛶ(Object obj, String str) {
        Object next;
        ᲈᛴᛳᛲ r5 = ᛶᛵᲈ.ᲁᛵᲀᛵ(new ᲈᛳᛶᛳ(obj.getClass(), null));
        while (true) {
            if (!r5.hasNext()) {
                next = null;
                break;
            }
            next = r5.next();
            Method method = (Method) next;
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method.getName(), str)) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-682724251144192L);
                if (parameterTypes.length == 0) {
                    break;
                }
            }
        }
        Method method2 = (Method) next;
        if (method2 == null) {
            return null;
        }
        method2.setAccessible(true);
        return method2;
    }
}
