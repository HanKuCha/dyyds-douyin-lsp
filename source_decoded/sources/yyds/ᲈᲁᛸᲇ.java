package yyds;

import android.os.Build;
import android.util.Log;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲈᲁᛸᲇ {
    public static final long ᛴᛱᛲᛵ;
    public static final Unsafe ᛶᛴᛵᲁ;
    public static final long ᛸᛲᛵᲁ;
    public static final long ᲇᛲᛲᛳ;
    public static final long ᲇᛸᛵᛶ;
    public static final long ᲈᛵᲇᛶ;

    static {
        try {
            ᛶᛴᛵᲁ = (Unsafe) Unsafe.class.getDeclaredMethod("getUnsafe", null).invoke(null, null);
            long[] jArr = ᛱᛳᛲᲁ.ᛶᛴᛵᲁ;
            if (jArr == null) {
                jArr = ᲇᛲᛲᛳ();
                if (ᛱᛳᛲᲁ.ᛶᛴᛵᲁ != null) {
                    throw new IllegalArgumentException();
                }
                ᛱᛳᛲᲁ.ᛶᛴᛵᲁ = jArr;
            }
            ᲈᛵᲇᛶ = jArr[0];
            long j = jArr[1];
            long j2 = jArr[2];
            ᲇᛲᛲᛳ = j2;
            long j3 = jArr[3];
            ᛸᛲᛵᲁ = j3;
            long j4 = jArr[4];
            long j5 = jArr[5];
            long[] jArr2 = ᛸᛲᛵᲁ(j2, j3, j4);
            ᲇᛸᛵᛶ = jArr2[0];
            ᛴᛱᛲᛵ = jArr2[1];
            if (Build.VERSION.SDK_INT < 37) {
                ᲈᛵᲇᛶ("i", "j");
                ᲈᛵᲇᛶ("s", "t");
            }
        } catch (ReflectiveOperationException e) {
            Log.e("HiddenApiBypass", "Initialize error", e);
            throw new ExceptionInInitializerError(e);
        }
    }

    public static Object ᛶᛴᛵᲁ(Class cls, Object obj, String str, Object... objArr) throws NoSuchMethodException {
        if (obj != null && !cls.isInstance(obj)) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("this object is not an instance of the given class");
            return null;
        }
        Method declaredMethod = ᛴᲈᛸᛷ.class.getDeclaredMethod("invoke", Object[].class);
        declaredMethod.setAccessible(true);
        long j = ᛸᛲᛵᲁ;
        Unsafe unsafe = ᛶᛴᛵᲁ;
        long j2 = unsafe.getLong(cls, j);
        if (j2 == 0) {
            throw new NoSuchMethodException("Cannot find matching method");
        }
        int i = unsafe.getInt(j2);
        for (int i2 = 0; i2 < i; i2++) {
            ᛶᛴᛵᲁ.putLong(declaredMethod, ᲈᛵᲇᛶ, ᛴᛱᛲᛵ + (((long) i2) * ᲇᛸᛵᛶ) + j2);
            if (str.equals(declaredMethod.getName())) {
                Class<?>[] parameterTypes = declaredMethod.getParameterTypes();
                long[] jArr = ᛱᛳᛲᲁ.ᛶᛴᛵᲁ;
                if (parameterTypes.length == objArr.length) {
                    for (int i3 = 0; i3 < parameterTypes.length; i3++) {
                        if (parameterTypes[i3].isPrimitive()) {
                            Class<?> cls2 = parameterTypes[i3];
                            if ((cls2 != Integer.TYPE || (objArr[i3] instanceof Integer)) && ((cls2 != Byte.TYPE || (objArr[i3] instanceof Byte)) && ((cls2 != Character.TYPE || (objArr[i3] instanceof Character)) && ((cls2 != Boolean.TYPE || (objArr[i3] instanceof Boolean)) && ((cls2 != Double.TYPE || (objArr[i3] instanceof Double)) && ((cls2 != Float.TYPE || (objArr[i3] instanceof Float)) && ((cls2 != Long.TYPE || (objArr[i3] instanceof Long)) && (cls2 != Short.TYPE || (objArr[i3] instanceof Short))))))))) {
                            }
                        } else {
                            Object obj2 = objArr[i3];
                            if (obj2 == null || parameterTypes[i3].isInstance(obj2)) {
                            }
                        }
                    }
                    return declaredMethod.invoke(obj, objArr);
                }
                continue;
            }
        }
        throw new NoSuchMethodException("Cannot find matching method");
    }

    public static long[] ᛸᛲᛵᲁ(long j, long j2, long j3) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException {
        Method declaredMethod = ᲇᛲᛵᛶ.class.getDeclaredMethod("a", null);
        Method declaredMethod2 = ᲇᛲᛵᛶ.class.getDeclaredMethod("b", null);
        declaredMethod.setAccessible(true);
        declaredMethod2.setAccessible(true);
        MethodHandle methodHandleUnreflect = MethodHandles.lookup().unreflect(declaredMethod);
        MethodHandle methodHandleUnreflect2 = MethodHandles.lookup().unreflect(declaredMethod2);
        Unsafe unsafe = ᛶᛴᛵᲁ;
        long j4 = unsafe.getLong(methodHandleUnreflect, j);
        long j5 = unsafe.getLong(methodHandleUnreflect2, j) - j4;
        long j6 = (j4 - unsafe.getLong(ᲇᛲᛵᛶ.class, j2)) - j5;
        Field declaredField = ᲇᛲᛵᛶ.class.getDeclaredField("i");
        Field declaredField2 = ᲇᛲᛵᛶ.class.getDeclaredField("j");
        declaredField.setAccessible(true);
        declaredField2.setAccessible(true);
        MethodHandle methodHandleUnreflectGetter = MethodHandles.lookup().unreflectGetter(declaredField);
        MethodHandle methodHandleUnreflectGetter2 = MethodHandles.lookup().unreflectGetter(declaredField2);
        long j7 = unsafe.getLong(methodHandleUnreflectGetter, j);
        return new long[]{j5, j6, unsafe.getLong(methodHandleUnreflectGetter2, j) - j7, j7 - unsafe.getLong(ᲇᛲᛵᛶ.class, j3)};
    }

    public static long[] ᲇᛲᛲᛳ() throws NoSuchFieldException {
        long jObjectFieldOffset;
        long jObjectFieldOffset2;
        Field declaredField = ᲀᛵᲇᛳ.class.getDeclaredField("artMethod");
        Unsafe unsafe = ᛶᛴᛵᲁ;
        long jObjectFieldOffset3 = unsafe.objectFieldOffset(declaredField);
        long jObjectFieldOffset4 = unsafe.objectFieldOffset(ᲀᛵᲇᛳ.class.getDeclaredField("declaringClass"));
        long jObjectFieldOffset5 = unsafe.objectFieldOffset(ᛴᛷᛷ.class.getDeclaredField("artFieldOrMethod"));
        long jObjectFieldOffset6 = unsafe.objectFieldOffset(ᲀᛶᛳᛴ.class.getDeclaredField("methods"));
        try {
            jObjectFieldOffset = unsafe.objectFieldOffset(ᲀᛶᛳᛴ.class.getDeclaredField("fields"));
        } catch (NoSuchFieldException unused) {
            jObjectFieldOffset = unsafe.objectFieldOffset(ᲀᛶᛳᛴ.class.getDeclaredField("iFields"));
            jObjectFieldOffset2 = unsafe.objectFieldOffset(ᲀᛶᛳᛴ.class.getDeclaredField("sFields"));
            long j = unsafe.getLong(ᲇᛲᛵᛶ.class, jObjectFieldOffset);
            if (j != 0 && unsafe.getInt(j) == 4) {
            }
            return new long[]{jObjectFieldOffset3, jObjectFieldOffset4, jObjectFieldOffset5, jObjectFieldOffset6, jObjectFieldOffset, jObjectFieldOffset2};
        }
        jObjectFieldOffset2 = jObjectFieldOffset;
        return new long[]{jObjectFieldOffset3, jObjectFieldOffset4, jObjectFieldOffset5, jObjectFieldOffset6, jObjectFieldOffset, jObjectFieldOffset2};
    }

    public static void ᲈᛵᲇᛶ(String str, String str2) {
        Throwable th;
        try {
            Field declaredField = ᲇᛲᛵᛶ.class.getDeclaredField(str);
            Field declaredField2 = ᲇᛲᛵᛶ.class.getDeclaredField(str2);
            declaredField.setAccessible(true);
            declaredField2.setAccessible(true);
            MethodHandle methodHandleUnreflectGetter = MethodHandles.lookup().unreflectGetter(declaredField);
            MethodHandle methodHandleUnreflectGetter2 = MethodHandles.lookup().unreflectGetter(declaredField2);
            Unsafe unsafe = ᛶᛴᛵᲁ;
            long j = ᲇᛲᛲᛳ;
            long j2 = unsafe.getLong(methodHandleUnreflectGetter, j);
            try {
                unsafe.putLong(methodHandleUnreflectGetter, j, unsafe.getLong(methodHandleUnreflectGetter2, j));
                Field field = (Field) MethodHandles.reflectAs(Field.class, methodHandleUnreflectGetter);
                if (field.getDeclaringClass() == ᲇᛲᛵᛶ.class) {
                    try {
                        str2.equals(field.getName());
                    } catch (Throwable th2) {
                        th = th2;
                        ᛶᛴᛵᲁ.putLong(methodHandleUnreflectGetter, ᲇᛲᛲᛳ, j2);
                        throw th;
                    }
                }
                unsafe.putLong(methodHandleUnreflectGetter, j, j2);
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (LinkageError | ReflectiveOperationException | RuntimeException unused) {
        }
    }
}
