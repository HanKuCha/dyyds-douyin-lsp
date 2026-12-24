package yyds;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import java.lang.reflect.Constructor;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛱᛲᛶᛲ {
    public final Class ᛶᛴᛵᲁ;

    public ᛱᛲᛶᛲ(Class cls) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-826558410919936L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-826609950527488L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-826661490135040L);
        this.ᛶᛴᛵᲁ = cls;
    }

    public final boolean ᛶᛴᛵᲁ(Constructor constructor) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-826713029742592L);
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-826764569350144L);
        List list = ᲁᲇᲁᲈ.ᛸᲀᲇᛲ(parameterTypes);
        Class cls = this.ᛶᛴᛵᲁ;
        List list2 = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(Context.class, Message.class, cls);
        if (list.equals(list2) || list.equals(ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(Message.class, cls, Context.class))) {
            return true;
        }
        return list.size() == 4 && ᲈᛴᛱᛵ.ᲇᲀᛵᛴ(list, 3).equals(list2) && !((Class) ᲈᛴᛱᛵ.ᛶᛵᛵᛷ(list)).isPrimitive() && !list2.contains(ᲈᛴᛱᛵ.ᛶᛵᛵᛷ(list));
    }
}
