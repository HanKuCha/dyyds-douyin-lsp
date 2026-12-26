package yyds;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛴᛴᛷ {
    public Class ᛲᛲᛸᲈ;
    public ᲁᛱᲀᛳ ᛲᛴᲁᛷ;
    public int ᛴᛱᛲᛵ;
    public boolean ᛵᛷᛶ;
    public boolean ᛶᛲᲁᲀ;
    public Class ᛷᲈᛸᲀ;
    public Object ᛸᛲᛵᲁ;
    public ᛲᛷᛴᛶ ᛸᛳᛱᛷ;
    public boolean ᛸᛳᛶᲁ;
    public ᛸᲁᛳᲇ ᲀᛵᛵᲁ;
    public ᲀᛱᲀᲀ ᲁᛱᲇᛳ;
    public boolean ᲁᲈᛳᛸ;
    public ᛳᲈᲁᛴ ᲁᲈᲁᛶ;
    public ᛱᲁᲀᲈ ᲇᛲᛲᛳ;
    public int ᲇᛸᛵᛶ;
    public ᲇᛲᛲᛵ ᲇᲈᛱᛵ;
    public final ArrayList ᛶᛴᛵᲁ = new ArrayList();
    public final ArrayList ᲈᛵᲇᛶ = new ArrayList();

    public final ArrayList ᛶᛴᛵᲁ() {
        boolean z = this.ᛶᛲᲁᲀ;
        ArrayList arrayList = this.ᲈᛵᲇᛶ;
        if (!z) {
            this.ᛶᛲᲁᲀ = true;
            arrayList.clear();
            ArrayList arrayList2 = ᲈᛵᲇᛶ();
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                ᲀᛱᛸᛷ r4 = (ᲀᛱᛸᛷ) arrayList2.get(i);
                ᲀᛱᲀᲀ r5 = r4.ᛶᛴᛵᲁ;
                List list = Collections.EMPTY_LIST;
                if (!arrayList.contains(r5)) {
                    arrayList.add(r4.ᛶᛴᛵᲁ);
                }
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (!arrayList.contains(list.get(i2))) {
                        arrayList.add((ᲀᛱᲀᲀ) list.get(i2));
                    }
                }
            }
        }
        return arrayList;
    }

    public final ᛵᲁᲀᲁ ᛸᛲᛵᲁ(Object obj) {
        ᛵᲁᲀᲁ r0;
        ᲇᛳᛵᛶ r4 = this.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ().ᲈᛵᲇᛶ;
        Class<?> cls = obj.getClass();
        synchronized (r4) {
            Iterator it = r4.ᛶᛴᛵᲁ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    r0 = null;
                    break;
                }
                ᲇᲀᲁᲁ r2 = (ᲇᲀᲁᲁ) it.next();
                if (r2.ᛶᛴᛵᲁ.isAssignableFrom(cls)) {
                    r0 = r2.ᲈᛵᲇᛶ;
                    break;
                }
            }
        }
        if (r0 != null) {
            return r0;
        }
        throw new ᲀᲁᛱ("Failed to find source encoder for data class: " + obj.getClass());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ᛷᛴᲇᛴ ᲇᛲᛲᛳ(Class cls) {
        ᛷᛴᲇᛴ r4;
        Class cls2;
        Class cls3;
        Class cls4;
        ᛷᛴᲇᛴ r10;
        ArrayList arrayList;
        ᛶᲁᲀ r5;
        Class cls5 = cls;
        ᛶᛵᛳᛶ r7 = this.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ();
        Class cls6 = this.ᛲᛲᛸᲈ;
        Class cls7 = this.ᛷᲈᛸᲀ;
        ᛶᛳᲀᲇ r0 = r7.ᛸᛳᛱᛷ;
        ᛱᲈᛴᛲ r2 = (ᛱᲈᛴᛲ) r0.ᲈᛵᲇᛶ.getAndSet(null);
        if (r2 == null) {
            r2 = new ᛱᲈᛴᛲ();
        }
        r2.ᛶᛴᛵᲁ = cls5;
        r2.ᲈᛵᲇᛶ = cls6;
        r2.ᲇᛲᛲᛳ = cls7;
        synchronized (r0.ᛶᛴᛵᲁ) {
            r4 = (ᛷᛴᲇᛴ) r0.ᛶᛴᛵᲁ.get(r2);
        }
        r0.ᲈᛵᲇᛶ.set(r2);
        r7.ᛸᛳᛱᛷ.getClass();
        if (ᛶᛳᲀᲇ.ᲇᛲᛲᛳ.equals(r4)) {
            return null;
        }
        if (r4 != null) {
            return r4;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Class<?> cls8 : r7.ᲇᛲᛲᛳ.ᲁᛵᛵᛶ(cls5, cls6)) {
            for (Class cls9 : r7.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ(cls8, cls7)) {
                ᲇᛱᛳᛶ r6 = r7.ᲇᛲᛲᛳ;
                synchronized (r6) {
                    arrayList = new ArrayList();
                    Iterator it = ((ArrayList) r6.ᛲᛲᛸᲈ).iterator();
                    while (it.hasNext()) {
                        List<ᲁᛲᛷᲀ> list = (List) ((HashMap) r6.ᲁᲈᲁᛶ).get((String) it.next());
                        if (list != null) {
                            for (ᲁᛲᛷᲀ r11 : list) {
                                if (r11.ᛶᛴᛵᲁ.isAssignableFrom(cls5) && cls8.isAssignableFrom(r11.ᲈᛵᲇᛶ)) {
                                    arrayList.add(r11.ᲇᛲᛲᛳ);
                                }
                            }
                        }
                    }
                }
                ᲇᛳᛵᛶ r8 = r7.ᛴᛱᛲᛵ;
                synchronized (r8) {
                    if (cls9.isAssignableFrom(cls8)) {
                        r5 = ᛶᲀᲇᛶ.ᛱᛸᛷᛸ;
                    } else {
                        Iterator it2 = r8.ᛶᛴᛵᲁ.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                throw new IllegalArgumentException("No transcoder registered to transcode from " + cls8 + " to " + cls9);
                            }
                            ᛱᲁᛵᛸ r9 = (ᛱᲁᛵᛸ) it2.next();
                            if (r9.ᛶᛴᛵᲁ.isAssignableFrom(cls8) && cls9.isAssignableFrom(r9.ᲈᛵᲇᛶ)) {
                                r5 = r9.ᲇᛲᛲᛳ;
                                break;
                            }
                            cls5 = cls;
                        }
                    }
                }
                arrayList2.add(new ᛴᛲᛷ(cls5, cls8, cls9, arrayList, r5, r7.ᲀᛵᛵᲁ));
                cls5 = cls;
            }
            cls5 = cls;
        }
        if (arrayList2.isEmpty()) {
            cls2 = cls;
            cls3 = cls6;
            cls4 = cls7;
            r10 = null;
        } else {
            cls2 = cls;
            cls3 = cls6;
            cls4 = cls7;
            r10 = new ᛷᛴᲇᛴ(cls2, cls3, cls4, arrayList2, r7.ᲀᛵᛵᲁ);
        }
        ᛶᛳᲀᲇ r1 = r7.ᛸᛳᛱᛷ;
        synchronized (r1.ᛶᛴᛵᲁ) {
            r1.ᛶᛴᛵᲁ.put(new ᛱᲈᛴᛲ(cls2, cls3, cls4), r10 != null ? r10 : ᛶᛳᲀᲇ.ᲇᛲᛲᛳ);
        }
        return r10;
    }

    public final ᛵᛷᛱᛲ ᲇᛸᛵᛶ(Class cls) {
        ᛵᛷᛱᛲ r0 = (ᛵᛷᛱᛲ) this.ᲀᛵᛵᲁ.get(cls);
        if (r0 == null) {
            for (Map.Entry entry : (ᲈᛷᛱᛲ) this.ᲀᛵᛵᲁ.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    r0 = (ᛵᛷᛱᛲ) entry.getValue();
                    break;
                }
            }
        }
        if (r0 != null) {
            return r0;
        }
        if (!this.ᲀᛵᛵᲁ.isEmpty() || !this.ᛵᛷᛶ) {
            return ᲇᛴᛷᛳ.ᲈᛵᲇᛶ;
        }
        ᛶᲀᲁᛲ.ᛸᛳᛶᲁ(cls, "Missing transformation for ", ". If you wish to ignore unknown resource types, use the optional transformation methods.");
        return null;
    }

    public final ArrayList ᲈᛵᲇᛶ() {
        boolean z = this.ᲁᲈᛳᛸ;
        ArrayList arrayList = this.ᛶᛴᛵᲁ;
        if (!z) {
            this.ᲁᲈᛳᛸ = true;
            arrayList.clear();
            List list = this.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ().ᛴᛱᛲᛵ(this.ᛸᛲᛵᲁ);
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ᲀᛱᛸᛷ r4 = ((ᛲᲇᛶᛲ) list.get(i)).ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ, this.ᲇᛸᛵᛶ, this.ᛴᛱᛲᛵ, this.ᛸᛳᛱᛷ);
                if (r4 != null) {
                    arrayList.add(r4);
                }
            }
        }
        return arrayList;
    }
}
