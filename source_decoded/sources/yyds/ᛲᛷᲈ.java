package yyds;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛷᲈ extends ᛷᲈᛱᲇ {
    public final String ᛲᛲᛸᲈ;
    public final List ᛴᛱᛲᛵ;

    public ᛲᛷᲈ(List list, char c) {
        if (list.isEmpty()) {
            throw new ᲁᛸᲇᛶ("Empty properties");
        }
        this.ᛴᛱᛲᛵ = list;
        this.ᛲᛲᛸᲈ = Character.toString(c);
    }

    @Override // yyds.ᛷᲈᛱᲇ
    public final boolean ᛲᛲᛸᲈ() {
        List list = this.ᛴᛱᛲᛵ;
        return list.size() == 1 || (ᲇᛸᛵᛶ() && list.size() > 1);
    }

    @Override // yyds.ᛷᲈᛱᲇ
    public final void ᛶᛴᛵᲁ(String str, ᲈᲇᲁᛴ r5, Object obj, ᛱᛵᛵᛵ r7) {
        ᛷᛷᛴᲈ r6 = r7.ᛶᛴᛵᲁ;
        ᛶᲀᛸᛱ r0 = r6.ᛶᛴᛵᲁ;
        if (obj instanceof Map) {
            List list = this.ᛴᛱᛲᛵ;
            if (list.size() == 1 || (ᲇᛸᛵᛶ() && list.size() > 1)) {
                ᛸᛲᛵᲁ(str, obj, r7, list);
                return;
            }
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(null);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.set(0, (String) it.next());
                ᛸᛲᛵᲁ(str, obj, r7, arrayList);
            }
            return;
        }
        if (!ᲁᲈᲁᛶ() || r6.ᲇᛲᛲᛳ.contains(ᲀᲇᛷᛷ.ᛸᛳᛱᛷ)) {
            return;
        }
        String name = obj == null ? "null" : obj.getClass().getName();
        throw new ᛶᲈᛲᲁ("Expected to find an object with property " + ᲈᛵᲇᛶ() + " in path " + str + " but found '" + name + "'. This is not a json object according to the JsonProvider: '" + ᛶᲀᛸᛱ.class.getName() + "'.");
    }

    @Override // yyds.ᛷᲈᛱᲇ
    public final String ᲈᛵᲇᛶ() {
        return "[" + ᛵᛳᲁᲈ.ᲇᲈᛱᛵ(",", this.ᛲᛲᛸᲈ, this.ᛴᛱᛲᛵ) + "]";
    }
}
