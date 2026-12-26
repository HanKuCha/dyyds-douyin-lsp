package yyds;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import java.lang.reflect.Constructor;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛲᛶᛲ {
    public final Class ᛶᛴᛵᲁ;

    public final boolean ᛶᛴᛵᲁ(Constructor constructor) {
        List list = ᲁᲇᲁᲈ.ᛸᲀᲇᛲ(constructor.getParameterTypes());
        Class cls = this.ᛶᛴᛵᲁ;
        List list2 = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(Context.class, Message.class, cls);
        if (!list.equals(list2) && !list.equals(ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(Message.class, cls, Context.class))) {
            if (list.size() != 4 || !ᲈᛴᛱᛵ.ᲇᲀᛵᛴ(list, 3).equals(list2) || ((Class) ᲈᛴᛱᛵ.ᛶᛵᛵᛷ(list)).isPrimitive() || list2.contains(ᲈᛴᛱᛵ.ᛶᛵᛵᛷ(list))) {
                return false;
            }
            return true;
        }
        return true;
    }

    public ᛱᛲᛶᛲ(Class cls) {
        this.ᛶᛴᛵᲁ = cls;
    }
}
