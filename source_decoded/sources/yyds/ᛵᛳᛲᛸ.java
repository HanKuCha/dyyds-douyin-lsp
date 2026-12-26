package yyds;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛳᛲᛸ {
    public final /* synthetic */ boolean ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛲᲁᛵᲈ ᛴᛱᛲᛵ;
    public final String ᛶᛴᛵᲁ;
    public final /* synthetic */ Method ᛸᛲᛵᲁ;
    public final /* synthetic */ boolean ᲁᲈᲁᛶ;
    public final String ᲇᛲᛲᛳ;
    public final /* synthetic */ ᛲᲁᛵᲈ ᲇᛸᛵᛶ;
    public final Field ᲈᛵᲇᛶ;

    public ᛵᛳᛲᛸ(String str, Field field, Method method, ᛲᲁᛵᲈ r4, ᛲᲁᛵᲈ r5, boolean z, boolean z2) {
        this.ᛸᛲᛵᲁ = method;
        this.ᲇᛸᛵᛶ = r4;
        this.ᛴᛱᛲᛵ = r5;
        this.ᛲᛲᛸᲈ = z;
        this.ᲁᲈᲁᛶ = z2;
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = field;
        this.ᲇᛲᛲᛳ = field.getName();
    }

    public final void ᛶᛴᛵᲁ(ᛴᛴᛶᛲ r3, Object obj) throws IllegalAccessException {
        Object objInvoke;
        Method method = this.ᛸᛲᛵᲁ;
        if (method != null) {
            try {
                objInvoke = method.invoke(obj, null);
            } catch (InvocationTargetException e) {
                throw new ᲁᛶᲇᛲ(ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("Accessor ", ᛴᛱᛱᛸ.ᛸᛲᛵᲁ(method, false), " threw exception"), e.getCause());
            }
        } else {
            objInvoke = this.ᲈᛵᲇᛶ.get(obj);
        }
        if (objInvoke == obj) {
            return;
        }
        r3.ᲁᛱᲇᛳ(this.ᛶᛴᛵᲁ);
        this.ᲇᛸᛵᛶ.ᲇᛲᛲᛳ(r3, objInvoke);
    }
}
