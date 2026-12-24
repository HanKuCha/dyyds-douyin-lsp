package yyds;

import android.os.Handler;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛷᲀᛴᛲ {
    public static final ᛷᲀᛴᛲ ᛶᛴᛵᲁ;
    public static volatile WeakReference ᛸᛲᛵᲁ;
    public static volatile ᲇᲈᛸᛳ ᲇᛲᛲᛳ;
    public static volatile String ᲇᛸᛵᛶ;
    public static final ᛷᲀᛲᛶ ᲈᛵᲇᛶ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-919342589415424L);
        ᛶᛴᛵᲁ = new ᛷᲀᛴᛲ();
        ᲈᛵᲇᛶ = new ᛷᲀᛲᛶ(new ᲁᛲᛷᲁ((byte) 22));
        ᛸᛲᛵᲁ = new WeakReference(null);
        ᲇᛸᛵᛶ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-919424193794048L);
    }

    public static boolean ᛶᛴᛵᲁ(float f) {
        Object obj;
        ᲇᲈᛸᛳ r0 = ᲇᛲᛲᛳ;
        if (r0 != null && (obj = ᛸᛲᛵᲁ.get()) != null) {
            if (r0.ᲈᛵᲇᛶ.getDeclaringClass().isInstance(obj)) {
                return ᛸᛲᛵᲁ(f, obj, ᲇᛸᛵᛶ, r0);
            }
            String strConcat = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-918732704059392L).concat(obj.getClass().getName());
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
            if (strConcat.length() != 0) {
                int length = strConcat.length();
                int i = 0;
                while (i < length) {
                    int i2 = i + 2000;
                    if (i2 > length) {
                        i2 = length;
                    }
                    String strSubstring = strConcat.substring(i, i2);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                    i = i2;
                }
            }
        }
        return false;
    }

    public static boolean ᛸᛲᛵᲁ(final float f, final Object obj, final String str, final ᲇᲈᛸᛳ r7) {
        if (Math.abs(f) > Float.MAX_VALUE) {
            String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-918818603405312L) + f;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
            if (str2.length() != 0) {
                int length = str2.length();
                int i = 0;
                while (i < length) {
                    int i2 = i + 2000;
                    if (i2 > length) {
                        i2 = length;
                    }
                    String strSubstring = str2.substring(i, i2);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                    i = i2;
                }
            }
        } else if (r7.ᲈᛵᲇᛶ.getDeclaringClass().isInstance(obj)) {
            ((Handler) ᲈᛵᲇᛶ.getValue()).post(new Runnable() { // from class: yyds.ᲈᛵᛴᲁ
                @Override // java.lang.Runnable
                public final void run() {
                    Object obj2;
                    Object obj3 = obj;
                    ᲇᲈᛸᛳ r1 = r7;
                    float f2 = f;
                    String str3 = str;
                    try {
                        ᛷᲀᛴᛲ.ᛶᛴᛵᲁ.getClass();
                        if (r1.ᲈᛵᲇᛶ.getDeclaringClass().isInstance(obj3)) {
                            r1.ᲈᛵᲇᛶ.invoke(obj3, ᛷᲀᛴᛲ.ᲇᛲᛲᛳ(r1.ᲇᛲᛲᛳ, f2, str3));
                        }
                        obj2 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    } catch (Throwable th) {
                        obj2 = new ᛴᲇᛴᛶ(th);
                    }
                    Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
                    if (th2 != null) {
                        String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-919235215233024L) + f2 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-919321114578944L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str4, th2);
                    }
                }
            });
            return true;
        }
        return false;
    }

    public static Object ᲇᛲᛲᛳ(Constructor constructor, float f, String str) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Class cls;
        int i;
        Object objValueOf;
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-918857258110976L);
        ArrayList arrayList = new ArrayList(parameterTypes.length);
        int length = parameterTypes.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            Class<?> cls2 = parameterTypes[i2];
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(cls2, Float.TYPE) || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(cls2, Float.class)) {
                i = i3;
                objValueOf = Float.valueOf(f);
            } else {
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(cls2, String.class)) {
                    ᛶᲀᲁᛲ.ᛲᛴᲁᛷ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-919037646737408L).concat(cls2.getName()));
                    return null;
                }
                i = i3 + 1;
                objValueOf = i3 == 0 ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-918956042358784L) : str;
            }
            arrayList.add(objValueOf);
            i2++;
            i3 = i;
        }
        Object[] array = arrayList.toArray(new Object[0]);
        Object objNewInstance = constructor.newInstance(Arrays.copyOf(array, array.length));
        Field[] declaredFields = objNewInstance.getClass().getDeclaredFields();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-919093481312256L);
        ArrayList arrayList2 = new ArrayList();
        int length2 = declaredFields.length;
        int i4 = 0;
        while (true) {
            cls = Boolean.TYPE;
            if (i4 >= length2) {
                break;
            }
            Field field = declaredFields[i4];
            if (!Modifier.isStatic(field.getModifiers()) && (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(field.getType(), cls) || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(field.getType(), Boolean.class))) {
                arrayList2.add(field);
            }
            i4++;
        }
        Field field2 = (Field) ᲈᛴᛱᛵ.ᛸᛸᛶᲈ(arrayList2);
        if (field2 != null) {
            field2.setAccessible(true);
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(field2.getType(), cls)) {
                field2.setBoolean(objNewInstance, false);
            } else {
                field2.set(objNewInstance, Boolean.FALSE);
            }
        }
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-919192265560064L);
        return objNewInstance;
    }

    public static void ᲈᛵᲇᛶ(Field field, Method method, Constructor constructor) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-918457826152448L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-918517955694592L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-918565200334848L);
        field.setAccessible(true);
        method.setAccessible(true);
        constructor.setAccessible(true);
        ᲇᛲᛲᛳ = new ᲇᲈᛸᛳ(field, method, constructor);
    }
}
