package yyds;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛱᛵᛶ extends ᲇᛷᲈᛵ {
    public static final HashMap ᲇᛸᛵᛶ;
    public final HashMap ᛸᛲᛵᲁ;
    public final Object[] ᲇᛲᛲᛳ;
    public final Constructor ᲈᛵᲇᛶ;

    static {
        HashMap map = new HashMap();
        map.put(Byte.TYPE, (byte) 0);
        map.put(Short.TYPE, (short) 0);
        map.put(Integer.TYPE, 0);
        map.put(Long.TYPE, 0L);
        map.put(Float.TYPE, Float.valueOf(0.0f));
        map.put(Double.TYPE, Double.valueOf(0.0d));
        map.put(Character.TYPE, (char) 0);
        map.put(Boolean.TYPE, Boolean.FALSE);
        ᲇᛸᛵᛶ = map;
    }

    public ᛷᛱᛵᛶ(Class cls, ᲇᛴᛵ r6) {
        super(r6);
        this.ᛸᛲᛵᲁ = new HashMap();
        ᛳᛴᛱᛸ r7 = ᛴᛱᛱᛸ.ᛶᛴᛵᲁ;
        Constructor constructor = r7.ᛷᲈᛸᲀ(cls);
        this.ᲈᛵᲇᛶ = constructor;
        ᛴᛱᛱᛸ.ᛴᛱᛲᛵ(constructor);
        String[] strArr = r7.ᲁᲈᛳᛸ(cls);
        for (int i = 0; i < strArr.length; i++) {
            this.ᛸᛲᛵᲁ.put(strArr[i], Integer.valueOf(i));
        }
        Class<?>[] parameterTypes = this.ᲈᛵᲇᛶ.getParameterTypes();
        this.ᲇᛲᛲᛳ = new Object[parameterTypes.length];
        for (int i2 = 0; i2 < parameterTypes.length; i2++) {
            this.ᲇᛲᛲᛳ[i2] = ᲇᛸᛵᛶ.get(parameterTypes[i2]);
        }
    }

    @Override // yyds.ᲇᛷᲈᛵ
    public final void ᛴᛱᛲᛵ(Object obj, ᛳᛷᛳᛱ r4, ᛵᛳᛲᛸ r5) {
        Object[] objArr = (Object[]) obj;
        String str = r5.ᲇᛲᛲᛳ;
        Integer num = (Integer) this.ᛸᛲᛵᲁ.get(str);
        if (num == null) {
            throw new IllegalStateException("Could not find the index in the constructor '" + ᛴᛱᛱᛸ.ᲈᛵᲇᛶ(this.ᲈᛵᲇᛶ) + "' for field with name '" + str + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
        }
        int iIntValue = num.intValue();
        Object obj2 = r5.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ(r4);
        if (obj2 != null || !r5.ᛲᛲᛸᲈ) {
            objArr[iIntValue] = obj2;
        } else {
            StringBuilder sb = ᲁᛸᛵᛴ.ᛶᛲᲁᲀ("null is not allowed as value for record component '", str, "' of primitive type; at path ");
            sb.append(r4.ᛲᛴᲁᛷ(false));
            throw new ᲀᛸᛳᲀ(sb.toString());
        }
    }

    @Override // yyds.ᲇᛷᲈᛵ
    public final Object ᛸᛲᛵᲁ() {
        return (Object[]) this.ᲇᛲᛲᛳ.clone();
    }

    @Override // yyds.ᲇᛷᲈᛵ
    public final Object ᲇᛸᛵᛶ(Object obj) {
        Object[] objArr = (Object[]) obj;
        Constructor constructor = this.ᲈᛵᲇᛶ;
        try {
            return constructor.newInstance(objArr);
        } catch (IllegalAccessException e) {
            ᛳᛴᛱᛸ r6 = ᛴᛱᛱᛸ.ᛶᛴᛵᲁ;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.14.0). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
        } catch (IllegalArgumentException | InstantiationException e2) {
            throw new RuntimeException("Failed to invoke constructor '" + ᛴᛱᛱᛸ.ᲈᛵᲇᛶ(constructor) + "' with args " + Arrays.toString(objArr), e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException("Failed to invoke constructor '" + ᛴᛱᛱᛸ.ᲈᛵᲇᛶ(constructor) + "' with args " + Arrays.toString(objArr), e3.getCause());
        }
    }
}
