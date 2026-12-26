package yyds;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛳᲁᛳ extends ᛴᲁᛱᲇ {
    public final Method ᲇᛸᛵᛶ;

    public ᛴᛳᲁᛳ(Method method) {
        this.ᲇᛸᛵᛶ = method;
    }

    public final Object ᛵᛸᛵᛴ(Object... objArr) {
        Object obj;
        try {
            obj = ᛶᲈᛸ(Arrays.copyOf(objArr, objArr.length));
        } catch (Throwable th) {
            obj = new ᛴᲇᛴᛶ(th);
        }
        if (obj instanceof ᛴᲇᛴᛶ) {
            return null;
        }
        return obj;
    }

    public final Object ᛶᲈᛸ(Object... objArr) {
        ᛶᛱᛳᛸ();
        return this.ᲇᛸᛵᛶ.invoke(this.ᛸᛲᛵᲁ, Arrays.copyOf(objArr, objArr.length));
    }

    @Override // yyds.ᛴᲁᛱᲇ
    public final ᛴᲁᛱᲇ ᲀᲈᛳᲁ(Object obj) {
        ᲇᛵᲀᛷ(obj);
        return this;
    }

    public final Object ᲁᛱᲀᲈ(Object... objArr) {
        Object objInvoke;
        try {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            ᛶᛱᛳᛸ();
            objInvoke = this.ᲇᛸᛵᛶ.invoke(this.ᛸᛲᛵᲁ, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            if (objInvoke == null) {
                objInvoke = null;
            }
        } catch (Throwable th) {
            objInvoke = new ᛴᲇᛴᛶ(th);
        }
        if (objInvoke instanceof ᛴᲇᛴᛶ) {
            return null;
        }
        return objInvoke;
    }

    @Override // yyds.ᛳᲁᛲᲁ
    public final Member ᲇᲈᛱᛵ() {
        return this.ᲇᛸᛵᛶ;
    }
}
