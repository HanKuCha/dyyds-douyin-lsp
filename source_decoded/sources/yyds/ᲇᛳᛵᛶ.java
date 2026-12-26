package yyds;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛳᛵᛶ {
    public final ArrayList ᛶᛴᛵᲁ;

    public final void ᛴᛱᛲᛵ(String str, String str2) {
        ᛸᲁᛴᛵ.ᛵᲇᛴᲇ(str);
        ᛸᲁᛴᛵ.ᛸᛴᲈᛳ(str2, str);
        ᲇᛸᛵᛶ(str);
        ArrayList arrayList = this.ᛶᛴᛵᲁ;
        arrayList.add(str);
        arrayList.add(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str2).toString());
    }

    public final synchronized ᛷᛱᛴᲇ ᛶᛴᛵᲁ(Class cls) {
        int size = this.ᛶᛴᛵᲁ.size();
        for (int i = 0; i < size; i++) {
            ᲀᛶᲈᛸ r2 = (ᲀᛶᲈᛸ) this.ᛶᛴᛵᲁ.get(i);
            if (r2.ᛶᛴᛵᲁ.isAssignableFrom(cls)) {
                return r2.ᲈᛵᲇᛶ;
            }
        }
        return null;
    }

    public final boolean ᛸᛲᛵᲁ() {
        ᛴᲈᲈᛸ r0 = new ᛴᲈᲈᛸ((byte) 29);
        ArrayList arrayList = this.ᛶᛴᛵᲁ;
        ᲁᛱᛶᛶ.ᛸᛲᲁᲀ(arrayList, r0);
        return !arrayList.isEmpty();
    }

    public final synchronized ArrayList ᲇᛲᛲᛳ(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (ᛱᲁᛵᛸ r2 : this.ᛶᛴᛵᲁ) {
            if ((r2.ᛶᛴᛵᲁ.isAssignableFrom(cls) && cls2.isAssignableFrom(r2.ᲈᛵᲇᛶ)) && !arrayList.contains(r2.ᲈᛵᲇᛶ)) {
                arrayList.add(r2.ᲈᛵᲇᛶ);
            }
        }
        return arrayList;
    }

    public final void ᲇᛸᛵᛶ(String str) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.ᛶᛴᛵᲁ;
            if (i >= arrayList.size()) {
                return;
            }
            if (str.equalsIgnoreCase((String) arrayList.get(i))) {
                arrayList.remove(i);
                arrayList.remove(i);
                i -= 2;
            }
            i += 2;
        }
    }

    public final List ᲈᛵᲇᛶ() {
        ArrayList arrayList;
        if (this.ᛶᛴᛵᲁ.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.ᛶᛴᛵᲁ) {
            arrayList = new ArrayList(this.ᛶᛴᛵᲁ);
        }
        return arrayList;
    }

    public ᲇᛳᛵᛶ(ArrayList arrayList) {
        this.ᛶᛴᛵᲁ = arrayList;
        if (arrayList.size() == 2 && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(arrayList.get(0), arrayList.get(1))) {
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((Field) it.next()).getType(), Long.TYPE)) {
                        ᛱᛶᲁᛸ.ᛲᛲᛸᲈ("Failed requirement.");
                        throw null;
                    }
                }
            }
            Iterator it2 = this.ᛶᛴᛵᲁ.iterator();
            while (it2.hasNext()) {
                ((Field) it2.next()).setAccessible(true);
            }
            return;
        }
        ᛱᛶᲁᛸ.ᛲᛲᛸᲈ("Failed requirement.");
        throw null;
    }

    public ᲇᛳᛵᛶ(byte b) {
        switch (b) {
            case 2:
                this.ᛶᛴᛵᲁ = new ArrayList();
                break;
            case 3:
                this.ᛶᛴᛵᲁ = new ArrayList(20);
                break;
            case 4:
                this.ᛶᛴᛵᲁ = new ArrayList();
                break;
            case 5:
                this.ᛶᛴᛵᲁ = new ArrayList();
                break;
            case 6:
                this.ᛶᛴᛵᲁ = new ArrayList();
                break;
            default:
                this.ᛶᛴᛵᲁ = new ArrayList();
                break;
        }
    }
}
