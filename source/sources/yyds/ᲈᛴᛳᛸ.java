package yyds;

import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᲈᛴᛳᛸ implements ᛱᲀᛶᲁ {
    public final /* synthetic */ Constructor ᛲᛲᛸᲈ;
    public final /* synthetic */ Constructor ᛴᛱᛲᛵ;
    public final /* synthetic */ Field ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᲈᛴᛳᛸ(Constructor constructor, Constructor constructor2, Object obj, Field field) {
        this.ᛴᛱᛲᛵ = constructor;
        this.ᛲᛲᛸᲈ = constructor2;
        this.ᲁᲈᲁᛶ = obj;
        this.ᛸᛳᛱᛷ = field;
    }

    @Override // yyds.ᛱᲀᛶᲁ
    public final Object ᲇᛸᛵᛶ(Object obj, Object obj2, Object obj3) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-751211799646208L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-751233274482688L);
        Constructor constructor = this.ᛴᛱᛲᛵ;
        Object objNewInstance = constructor.newInstance(null);
        Field field = this.ᛸᛳᛱᛷ;
        field.set(objNewInstance, (File) obj);
        Object objNewInstance2 = constructor.newInstance(null);
        field.set(objNewInstance2, (Long) obj3);
        Object obj4 = this.ᲁᲈᲁᛶ;
        Object objNewInstance3 = this.ᛲᛲᛸᲈ.newInstance(obj4, objNewInstance, (List) obj2, objNewInstance2);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-751259044286464L);
        ((Runnable) objNewInstance3).run();
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }
}
