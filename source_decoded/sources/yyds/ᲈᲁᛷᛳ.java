package yyds;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲁᛷᛳ extends ᛳᛴᛱᛸ {
    public final Method ᛸᛳᛱᛷ;
    public final Method ᲁᲈᲁᛶ;
    public final Method ᛴᛱᛲᛵ = Class.class.getMethod("isRecord", null);
    public final Method ᛲᛲᛸᲈ = Class.class.getMethod("getRecordComponents", null);

    public ᲈᲁᛷᛳ() throws ClassNotFoundException {
        Class<?> cls = Class.forName("java.lang.reflect.RecordComponent");
        this.ᲁᲈᲁᛶ = cls.getMethod("getName", null);
        this.ᛸᛳᛱᛷ = cls.getMethod("getType", null);
    }

    @Override // yyds.ᛳᛴᛱᛸ
    public final boolean ᛲᛴᲁᛷ(Class cls) {
        try {
            return ((Boolean) this.ᛴᛱᛲᛵ.invoke(cls, null)).booleanValue();
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.14.0). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e);
        }
    }

    @Override // yyds.ᛳᛴᛱᛸ
    public final Constructor ᛷᲈᛸᲀ(Class cls) {
        try {
            Object[] objArr = (Object[]) this.ᛲᛲᛸᲈ.invoke(cls, null);
            Class<?>[] clsArr = new Class[objArr.length];
            for (int i = 0; i < objArr.length; i++) {
                clsArr[i] = (Class) this.ᛸᛳᛱᛷ.invoke(objArr[i], null);
            }
            return cls.getDeclaredConstructor(clsArr);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.14.0). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e);
        }
    }

    @Override // yyds.ᛳᛴᛱᛸ
    public final Method ᲀᛵᛵᲁ(Class cls, Field field) {
        try {
            return cls.getMethod(field.getName(), null);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.14.0). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e);
        }
    }

    @Override // yyds.ᛳᛴᛱᛸ
    public final String[] ᲁᲈᛳᛸ(Class cls) {
        try {
            Object[] objArr = (Object[]) this.ᛲᛲᛸᲈ.invoke(cls, null);
            String[] strArr = new String[objArr.length];
            for (int i = 0; i < objArr.length; i++) {
                strArr[i] = (String) this.ᲁᲈᲁᛶ.invoke(objArr[i], null);
            }
            return strArr;
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.14.0). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e);
        }
    }
}
