package yyds;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲀᛱᛸ implements ᲇᛲᛷᛱ, ᲁᛴᲁᛱ {
    public final ᛷᛴᛴᛷ ᛲᛲᛸᲈ;
    public ᲀᛳᛷ ᛲᛴᲁᛷ;
    public final ᛱᛴᛶᛲ ᛴᛱᛲᛵ;
    public volatile ᲀᛱᛸᛷ ᛶᛲᲁᲀ;
    public List ᛷᲈᛸᲀ;
    public int ᛸᛳᛱᛷ = -1;
    public ᲀᛱᲀᲀ ᲀᛵᛵᲁ;
    public File ᲁᛱᲇᛳ;
    public int ᲁᲈᛳᛸ;
    public int ᲁᲈᲁᛶ;

    public ᛵᲀᛱᛸ(ᛷᛴᛴᛷ r2, ᛱᛴᛶᛲ r3) {
        this.ᛲᛲᛸᲈ = r2;
        this.ᛴᛱᛲᛵ = r3;
    }

    @Override // yyds.ᲇᛲᛷᛱ
    public final void cancel() {
        ᲀᛱᛸᛷ r0 = this.ᛶᛲᲁᲀ;
        if (r0 != null) {
            r0.ᲈᛵᲇᛶ.cancel();
        }
    }

    @Override // yyds.ᲁᛴᲁᛱ
    public final void ᛴᛱᛲᛵ(Object obj) {
        this.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ(this.ᲀᛵᛵᲁ, obj, this.ᛶᛲᲁᲀ.ᲈᛵᲇᛶ, 4, this.ᛲᛴᲁᛷ);
    }

    @Override // yyds.ᲇᛲᛷᛱ
    public final boolean ᛸᛲᛵᲁ() {
        List list;
        ArrayList arrayList;
        ArrayList arrayList2 = this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ();
        boolean z = false;
        if (!arrayList2.isEmpty()) {
            ᛷᛴᛴᛷ r3 = this.ᛲᛲᛸᲈ;
            ᛶᛵᛳᛶ r5 = r3.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ();
            Class<?> cls = r3.ᛸᛲᛵᲁ.getClass();
            Class cls2 = r3.ᛲᛲᛸᲈ;
            Class cls3 = r3.ᛷᲈᛸᲀ;
            ᲇᛱᛳᛶ r8 = r5.ᲁᲈᲁᛶ;
            ᛱᲈᛴᛲ r9 = (ᛱᲈᛴᛲ) ((AtomicReference) r8.ᛲᛲᛸᲈ).getAndSet(null);
            if (r9 == null) {
                r9 = new ᛱᲈᛴᛲ(cls, cls2, cls3);
            } else {
                r9.ᛶᛴᛵᲁ = cls;
                r9.ᲈᛵᲇᛶ = cls2;
                r9.ᲇᛲᛲᛳ = cls3;
            }
            synchronized (((ᛷᛲᛴᛲ) r8.ᲁᲈᲁᛶ)) {
                list = (List) ((ᛷᛲᛴᛲ) r8.ᲁᲈᲁᛶ).get(r9);
            }
            ((AtomicReference) r8.ᛲᛲᛸᲈ).set(r9);
            List list2 = list;
            if (list == null) {
                ArrayList arrayList3 = new ArrayList();
                ᲇᛱᛳᛶ r10 = r5.ᛶᛴᛵᲁ;
                synchronized (r10) {
                    arrayList = ((ᛸᲀᲈᛷ) r10.ᛲᛲᛸᲈ).ᛸᛳᛶᲁ(cls);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    for (Class cls4 : r5.ᲇᛲᛲᛳ.ᲁᛵᛵᛶ((Class) it.next(), cls2)) {
                        if (!r5.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ(cls4, cls3).isEmpty() && !arrayList3.contains(cls4)) {
                            arrayList3.add(cls4);
                        }
                    }
                }
                ᲇᛱᛳᛶ r6 = r5.ᲁᲈᲁᛶ;
                List listUnmodifiableList = Collections.unmodifiableList(arrayList3);
                synchronized (((ᛷᛲᛴᛲ) r6.ᲁᲈᲁᛶ)) {
                    ((ᛷᛲᛴᛲ) r6.ᲁᲈᲁᛶ).put(new ᛱᲈᛴᛲ(cls, cls2, cls3), listUnmodifiableList);
                }
                list2 = arrayList3;
            }
            if (!list2.isEmpty()) {
                while (true) {
                    List list3 = this.ᛷᲈᛸᲀ;
                    if (list3 != null && this.ᲁᲈᛳᛸ < list3.size()) {
                        this.ᛶᛲᲁᲀ = null;
                        while (!z && this.ᲁᲈᛳᛸ < this.ᛷᲈᛸᲀ.size()) {
                            List list4 = this.ᛷᲈᛸᲀ;
                            int i = this.ᲁᲈᛳᛸ;
                            this.ᲁᲈᛳᛸ = i + 1;
                            ᛲᲇᛶᛲ r1 = (ᛲᲇᛶᛲ) list4.get(i);
                            File file = this.ᲁᛱᲇᛳ;
                            ᛷᛴᛴᛷ r7 = this.ᛲᛲᛸᲈ;
                            this.ᛶᛲᲁᲀ = r1.ᛶᛴᛵᲁ(file, r7.ᲇᛸᛵᛶ, r7.ᛴᛱᛲᛵ, r7.ᛸᛳᛱᛷ);
                            if (this.ᛶᛲᲁᲀ != null && this.ᛲᛲᛸᲈ.ᲇᛲᛲᛳ(this.ᛶᛲᲁᲀ.ᲈᛵᲇᛶ.ᛶᛴᛵᲁ()) != null) {
                                this.ᛶᛲᲁᲀ.ᲈᛵᲇᛶ.ᛸᛲᛵᲁ(this.ᛲᛲᛸᲈ.ᛲᛴᲁᛷ, this);
                                z = true;
                            }
                        }
                        return z;
                    }
                    int i2 = this.ᛸᛳᛱᛷ + 1;
                    this.ᛸᛳᛱᛷ = i2;
                    if (i2 >= list2.size()) {
                        int i3 = this.ᲁᲈᲁᛶ + 1;
                        this.ᲁᲈᲁᛶ = i3;
                        if (i3 >= arrayList2.size()) {
                            break;
                        }
                        this.ᛸᛳᛱᛷ = 0;
                    }
                    ᲀᛱᲀᲀ r15 = (ᲀᛱᲀᲀ) arrayList2.get(this.ᲁᲈᲁᛶ);
                    Class cls5 = (Class) list2.get(this.ᛸᛳᛱᛷ);
                    ᛵᛷᛱᛲ r19 = this.ᛲᛲᛸᲈ.ᲇᛸᛵᛶ(cls5);
                    ᛷᛴᛴᛷ r4 = this.ᛲᛲᛸᲈ;
                    this.ᛲᛴᲁᛷ = new ᲀᛳᛷ(r4.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ, r15, r4.ᲁᛱᲇᛳ, r4.ᲇᛸᛵᛶ, r4.ᛴᛱᛲᛵ, r19, cls5, r4.ᛸᛳᛱᛷ);
                    File file2 = r4.ᲁᲈᲁᛶ.ᛶᛴᛵᲁ().ᲇᛲᛲᛳ(this.ᛲᛴᲁᛷ);
                    this.ᲁᛱᲇᛳ = file2;
                    if (file2 != null) {
                        this.ᲀᛵᛵᲁ = r15;
                        this.ᛷᲈᛸᲀ = this.ᛲᛲᛸᲈ.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ().ᛴᛱᛲᛵ(file2);
                        this.ᲁᲈᛳᛸ = 0;
                    }
                }
            } else if (!File.class.equals(this.ᛲᛲᛸᲈ.ᛷᲈᛸᲀ)) {
                StringBuilder sb = new StringBuilder("Failed to find any load path from ");
                sb.append(this.ᛲᛲᛸᲈ.ᛸᛲᛵᲁ.getClass());
                Class cls6 = this.ᛲᛲᛸᲈ.ᛷᲈᛸᲀ;
                sb.append(" to ");
                sb.append(cls6);
                throw new IllegalStateException(sb.toString());
            }
        }
        return false;
    }

    @Override // yyds.ᲁᛴᲁᛱ
    public final void ᲇᛲᛲᛳ(Exception exc) {
        this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ(this.ᛲᛴᲁᛷ, exc, this.ᛶᛲᲁᲀ.ᲈᛵᲇᛶ, 4);
    }
}
