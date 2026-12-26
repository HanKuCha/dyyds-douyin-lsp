package yyds;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛲᛲᛷᛲ implements ᛲᛲᛷ, ᛵᲇᲀᛱ, Serializable {
    public final ᛲᛲᛷ ᛴᛱᛲᛵ;

    public ᛲᛲᛷᛲ(ᛲᛲᛷ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object name = ᲁᛱᲇᛳ();
        if (name == null) {
            name = getClass().getName();
        }
        sb.append(name);
        return sb.toString();
    }

    @Override // yyds.ᛵᲇᲀᛱ
    public ᛵᲇᲀᛱ ᛲᛲᛸᲈ() {
        ᛲᛲᛷ r1 = this.ᛴᛱᛲᛵ;
        if (r1 instanceof ᛵᲇᲀᛱ) {
            return (ᛵᲇᲀᛱ) r1;
        }
        return null;
    }

    public Object ᛲᛴᲁᛷ(Object obj) {
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // yyds.ᛲᛲᛷ
    public final void ᛷᲈᛸᲀ(Object obj) {
        ?? r2 = this;
        while (true) {
            ᛲᛲᛷᛲ r3 = (ᛲᛲᛷᛲ) r2;
            ᛲᛲᛷ r0 = r3.ᛴᛱᛲᛵ;
            try {
                obj = r3.ᛲᛴᲁᛷ(obj);
                if (obj == ᛱᲇᛶ.ᛴᛱᛲᛵ) {
                    return;
                }
            } catch (Throwable th) {
                obj = new ᛴᲇᛴᛶ(th);
            }
            r3.ᲇᲈᛱᛵ();
            if (!(r0 instanceof ᛲᛲᛷᛲ)) {
                r0.ᛷᲈᛸᲀ(obj);
                return;
            }
            r2 = r0;
        }
    }

    public StackTraceElement ᲁᛱᲇᛳ() {
        int iIntValue;
        String strC;
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        ᛸᛲᛸᲇ r0 = (ᛸᛲᛸᲇ) getClass().getAnnotation(ᛸᛲᛸᲇ.class);
        String str = null;
        if (r0 == null || r0.v() < 1) {
            return null;
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i = iIntValue >= 0 ? r0.l()[iIntValue] : -1;
        ᲁᛴᛱᛵ r3 = ᛷᛴᛱᲀ.ᲈᛵᲇᛶ;
        ᲁᛴᛱᛵ r4 = ᛷᛴᛱᲀ.ᲇᛲᛲᛳ;
        if (r4 == null) {
            try {
                ᲁᛴᛱᛵ r7 = new ᲁᛴᛱᛵ(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                ᛷᛴᛱᲀ.ᲇᛲᛲᛳ = r7;
                r4 = r7;
            } catch (Exception unused2) {
                ᛷᛴᛱᲀ.ᲇᛲᛲᛳ = r3;
                r4 = r3;
            }
        }
        if (r4 != r3 && (method = (Method) r4.ᛴᛱᛲᛵ) != null && (objInvoke = method.invoke(getClass(), null)) != null && (method2 = (Method) r4.ᛲᛲᛸᲈ) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
            Method method3 = (Method) r4.ᲁᲈᲁᛶ;
            Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                str = (String) objInvoke3;
            }
        }
        if (str == null) {
            strC = r0.c();
        } else {
            strC = str + '/' + r0.c();
        }
        return new StackTraceElement(strC, r0.m(), r0.f(), i);
    }

    public ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r2) {
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void ᲇᲈᛱᛵ() {
    }
}
