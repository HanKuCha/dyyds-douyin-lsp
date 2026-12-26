package yyds;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲀᲀᛷ {
    public static final ᛵᲀᲀᛷ ᛶᛴᛵᲁ = new ᛵᲀᲀᛷ();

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
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method.getName(), str) && method.getParameterTypes().length == 0) {
                break;
            }
        }
        Method method2 = (Method) next;
        if (method2 == null) {
            return null;
        }
        method2.setAccessible(true);
        return method2;
    }

    public static void ᲇᛲᛲᛳ(Aweme aweme, Object obj, String str) {
        Object obj2;
        Object obj3;
        Object obj4;
        Object objInvoke;
        Iterable iterable;
        Object next;
        Object objInvoke2;
        String str2;
        String name;
        Field field;
        if (obj == null) {
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-682823035392000L));
            return;
        }
        try {
            String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-680868825272320L);
            Class<?> superclass = obj.getClass();
            while (true) {
                obj3 = null;
                if (superclass != null && !superclass.equals(Object.class)) {
                    Field[] declaredFields = superclass.getDeclaredFields();
                    int length = declaredFields.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            field = declaredFields[i];
                            if (field.getType().getName().equals(str3)) {
                                break;
                            } else {
                                i++;
                            }
                        } else {
                            field = null;
                            break;
                        }
                    }
                    if (field != null) {
                        field.setAccessible(true);
                        obj4 = field.get(obj);
                        break;
                    }
                    superclass = superclass.getSuperclass();
                } else {
                    obj4 = null;
                    break;
                }
            }
            if (obj4 != null) {
                Method method = ᲈᛵᲇᛶ(obj4, "getComponents");
                if (method != null) {
                    objInvoke = method.invoke(obj4, null);
                } else {
                    objInvoke = null;
                }
                if (objInvoke instanceof Iterable) {
                    iterable = (Iterable) objInvoke;
                } else {
                    iterable = null;
                }
                if (iterable != null) {
                    Iterator it = iterable.iterator();
                    do {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next != null) {
                                name = next.getClass().getName();
                            } else {
                                name = null;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    } while (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(name, "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.backgroundplay.ListenAwemeComponent"));
                    if (next != null) {
                        Method method2 = ᲈᛵᲇᛶ(next, "getEventType");
                        if (method2 != null) {
                            objInvoke2 = method2.invoke(next, null);
                        } else {
                            objInvoke2 = null;
                        }
                        if (objInvoke2 instanceof String) {
                            str2 = (String) objInvoke2;
                        } else {
                            str2 = null;
                        }
                        if (str2 != null) {
                            ᲈᛴᛳᛲ r2 = ᛶᛵᲈ.ᲁᛵᲀᛵ(new ᲈᛳᛶᛳ(next.getClass(), null));
                            while (r2.hasNext()) {
                                Object next2 = r2.next();
                                Method method3 = (Method) next2;
                                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method3.getName(), "startListenAwemeActivityV2") && method3.getParameterTypes().length == 2 && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method3.getParameterTypes()[0], String.class) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method3.getReturnType(), Void.TYPE)) {
                                    obj3 = next2;
                                    break;
                                }
                            }
                            Method method4 = (Method) obj3;
                            if (method4 != null) {
                                Object obj5 = ᛶᛴᛵᲁ(method4.getParameterTypes()[1], str2, str);
                                if (obj5 != null) {
                                    method4.setAccessible(true);
                                    method4.invoke(next, str2, obj5);
                                    obj2 = Boolean.TRUE;
                                    Throwable th = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
                                    if (th != null) {
                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("听抖音入口不可用", th);
                                        ᛶᛴᛵᲁ.getClass();
                                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-682823035392000L));
                                        obj2 = Boolean.FALSE;
                                    }
                                    return;
                                }
                                throw new IllegalStateException("listen parameter is unavailable".toString());
                            }
                            throw new IllegalStateException("listen entry is unavailable".toString());
                        }
                        throw new IllegalStateException("event type is unavailable".toString());
                    }
                    throw new IllegalStateException("listen component is not ready".toString());
                }
                throw new IllegalStateException("feed component list is not ready".toString());
            }
            throw new IllegalStateException("feed component is not ready".toString());
        } catch (Throwable th2) {
            obj2 = new ᛴᲇᛴᛶ(th2);
        }
    }
}
