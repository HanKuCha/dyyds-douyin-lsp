package yyds;

import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛱᛲᲀᛴ implements ᛱᲀᛶᲁ {
    public final /* synthetic */ Method ᛲᛲᛸᲈ;
    public final /* synthetic */ Constructor ᛴᛱᛲᛵ;
    public final /* synthetic */ Method ᛷᲈᛸᲀ;
    public final /* synthetic */ Method ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᛱᛲᲀᛴ(Constructor constructor, Method method, Object obj, Method method2, Object obj2, Method method3) {
        this.ᛴᛱᛲᛵ = constructor;
        this.ᛲᛲᛸᲈ = method;
        this.ᲁᲈᲁᛶ = obj;
        this.ᛸᛳᛱᛷ = method2;
        this.ᲀᛵᛵᲁ = obj2;
        this.ᛷᲈᛸᲀ = method3;
    }

    @Override // yyds.ᛱᲀᛶᲁ
    public final Object ᲇᛸᛵᛶ(Object obj, Object obj2, Object obj3) throws IllegalAccessException, InvocationTargetException {
        File file = (File) obj;
        List list = (List) obj2;
        Long l = (Long) obj3;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-751499562455040L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-751521037291520L);
        Constructor constructor = this.ᛴᛱᛲᛵ;
        Method method = this.ᛲᛲᛸᲈ;
        Object obj4 = this.ᲁᲈᲁᛶ;
        if (constructor != null) {
            method.invoke(obj4, constructor.newInstance(file, list, l));
        } else {
            method.invoke(obj4, file, list, l);
        }
        Object objInvoke = this.ᛸᛳᛱᛷ.invoke(null, this.ᲀᛵᛵᲁ);
        if (objInvoke != null) {
            Method method2 = this.ᛷᲈᛸᲀ;
            if (!method2.getDeclaringClass().isInstance(objInvoke)) {
                ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-751546807095296L));
                return null;
            }
            method2.invoke(objInvoke, Boolean.TRUE);
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }
}
