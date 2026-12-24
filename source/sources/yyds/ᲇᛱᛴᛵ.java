package yyds;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲇᛱᛴᛵ {
    public final Class ᛶᛴᛵᲁ;
    public final Field ᛸᛲᛵᲁ;
    public final ArrayList ᲇᛲᛲᛳ;
    public final Field ᲇᛸᛵᛶ;
    public final ᛷᛲᲁᛶ ᲈᛵᲇᛶ;

    public ᲇᛱᛴᛵ(Class cls, List list, ᛷᛲᲁᛶ r10) {
        this.ᛶᛴᛵᲁ = cls;
        this.ᲈᛵᲇᛶ = r10;
        Field[] declaredFields = cls.getDeclaredFields();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1262686570024960L);
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (Field field : declaredFields) {
            if (!Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        this.ᲇᛲᛲᛳ = arrayList;
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ.getSuperclass(), Object.class)) {
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (!Modifier.isFinal(((Field) it.next()).getModifiers())) {
                    }
                }
            }
            if (list.size() != 2 || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(list.get(0), list.get(1))) {
                ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1262871253618688L));
                throw null;
            }
            if (!list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    Field field2 = (Field) it2.next();
                    if (!this.ᲇᛲᛲᛳ.contains(field2) || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(field2.getType(), Long.TYPE)) {
                        ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1262939973095424L));
                        throw null;
                    }
                }
            }
            Iterator it3 = this.ᲇᛲᛲᛳ.iterator();
            while (it3.hasNext()) {
                ((Field) it3.next()).setAccessible(true);
            }
            Object obj = null;
            boolean z2 = false;
            for (Object obj2 : this.ᲇᛲᛲᛳ) {
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ((Field) obj2, list.get(0))) {
                    if (z2) {
                        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1263025872441344L));
                        throw null;
                    }
                    z2 = true;
                    obj = obj2;
                }
            }
            if (!z2) {
                ᛶᲀᲁᛲ.ᲁᛵᲀᛵ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1263249210740736L));
                throw null;
            }
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1263485433942016L);
            this.ᛸᛲᛵᲁ = (Field) obj;
            Object obj3 = null;
            for (Object obj4 : this.ᲇᛲᛲᛳ) {
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ((Field) obj4, list.get(1))) {
                    if (z) {
                        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1263536973549568L));
                        throw null;
                    }
                    z = true;
                    obj3 = obj4;
                }
            }
            if (!z) {
                ᛶᲀᲁᛲ.ᲁᛵᲀᛵ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1263760311848960L));
                throw null;
            }
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1263996535050240L);
            this.ᲇᛸᛵᛶ = (Field) obj3;
            return;
        }
        ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1262785354272768L));
        throw null;
    }
}
