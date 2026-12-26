package yyds;

import java.lang.reflect.Array;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛷᲁᛷ extends ᛱᛸᛶᛷ {
    public ᛶᛶᛲᛵ ᛵᛷᛶ;
    public final Class ᲇᲈᛱᛵ;

    public ᛲᛷᲁᛷ(ᛸᲀᲈᛷ r1, Class cls) {
        super(r1);
        this.ᲇᲈᛱᛵ = cls.getComponentType();
    }

    @Override // yyds.ᛶᛶᛲᛵ
    public final ᛶᛶᛲᛵ ᛲᛲᛸᲈ(String str) {
        ᛶᛶᛲᛵ r2 = this.ᛵᛷᛶ;
        if (r2 != null) {
            return r2;
        }
        ᛶᛶᛲᛵ r3 = this.ᛶᛴᛵᲁ.ᛵᲇᛴᲇ(this.ᲇᲈᛱᛵ);
        this.ᛵᛷᛶ = r3;
        return r3;
    }

    @Override // yyds.ᛶᛶᛲᛵ
    public final ᛶᛶᛲᛵ ᛴᛱᛲᛵ(String str) {
        ᛶᛶᛲᛵ r2 = this.ᛵᛷᛶ;
        if (r2 != null) {
            return r2;
        }
        ᛶᛶᛲᛵ r3 = this.ᛶᛴᛵᲁ.ᛵᲇᛴᲇ(this.ᲇᲈᛱᛵ);
        this.ᛵᛷᛶ = r3;
        return r3;
    }

    @Override // yyds.ᛶᛶᛲᛵ
    public final Object ᲈᛵᲇᛶ(Object obj) {
        List list = (List) obj;
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) this.ᲇᲈᛱᛵ, list.size());
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
        return objArr;
    }
}
