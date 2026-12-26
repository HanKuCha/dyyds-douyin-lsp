package yyds;

import java.util.AbstractCollection;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛱᛲᛵ {
    public static final ᲇᛱᛲᛵ ᛶᛲᲁᲀ;
    public static final ᛸᛴᲇ ᛷᲈᛸᲀ;
    public static final List ᲁᛱᲇᛳ;
    public static final ᲇᛲᛲᲇ ᲁᲈᛳᛸ;
    public static final ᲈᛵᛷᛳ ᲀᛵᛵᲁ = ᲈᛵᛷᛳ.ᛸᛲᛵᲁ;
    public static final int ᛲᛴᲁᛷ = 1;
    public static final int ᲇᲈᛱᛵ = 1;
    public static final int ᛵᛷᛶ = 2;
    public final ᛱᲁᛳᲇ ᛶᛴᛵᲁ = ᛱᲁᛳᲇ.ᲁᲈᲁᛶ;
    public final int ᛲᛲᛸᲈ = ᛲᛴᲁᛷ;
    public final HashMap ᲈᛵᲇᛶ = new HashMap();
    public final ArrayList ᲇᛲᛲᛳ = new ArrayList();
    public final ArrayList ᛸᛲᛵᲁ = new ArrayList();
    public ᲈᛵᛷᛳ ᲇᛸᛵᛶ = ᲀᛵᛵᲁ;
    public final int ᲁᲈᲁᛶ = ᲇᲈᛱᛵ;
    public final int ᛸᛳᛱᛷ = ᛵᛷᛶ;
    public final ArrayDeque ᛴᛱᛲᛵ = new ArrayDeque();

    static {
        ᛸᛴᲇ r0 = new ᛸᛴᲇ(Collections.EMPTY_MAP, Collections.EMPTY_LIST, (byte) 16);
        ᛷᲈᛸᲀ = r0;
        ᲇᛲᛲᲇ r1 = new ᲇᛲᛲᲇ(r0);
        ᲁᲈᛳᛸ = r1;
        ᲇᛱᛲᛵ r2 = new ᲇᛱᛲᛵ();
        ᛶᛲᲁᲀ = r2;
        ᲁᛱᲇᛳ = r2.ᛶᛴᛵᲁ(r0, r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List ᲈᛵᲇᛶ(AbstractCollection abstractCollection) {
        if (abstractCollection.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        if (abstractCollection.size() == 1) {
            return Collections.singletonList(abstractCollection instanceof List ? ((List) abstractCollection).get(0) : abstractCollection.iterator().next());
        }
        return Collections.unmodifiableList(Arrays.asList(abstractCollection.toArray()));
    }

    public final List ᛶᛴᛵᲁ(ᛸᛴᲇ r9, ᲇᛲᛲᲇ r10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(ᲀᛷ.ᲁᛵᛵᛶ);
        int i = this.ᲁᲈᲁᛶ;
        byte b = 1;
        arrayList.add(i == 1 ? ᛵᛳᛱ.ᲇᛲᛲᛳ : new ᛸᛱᛸᲀ(i));
        arrayList.add(this.ᛶᛴᛵᲁ);
        ArrayList arrayList2 = this.ᲇᛲᛲᛳ;
        if (!arrayList2.isEmpty()) {
            ArrayList arrayList3 = new ArrayList(arrayList2);
            Collections.reverse(arrayList3);
            arrayList.addAll(arrayList3);
        }
        ArrayList arrayList4 = this.ᛸᛲᛵᲁ;
        if (!arrayList4.isEmpty()) {
            ArrayList arrayList5 = new ArrayList(arrayList4);
            Collections.reverse(arrayList5);
            arrayList.addAll(arrayList5);
        }
        List list = ᲁᛷᲀᛱ.ᛶᛴᛵᲁ;
        arrayList.add(ᲀᛷ.ᛸᛳᛶᲁ);
        arrayList.add(ᲀᛷ.ᛲᛲᛸᲈ);
        arrayList.add(ᲀᛷ.ᛸᛲᛵᲁ);
        arrayList.add(ᲀᛷ.ᲇᛸᛵᛶ);
        arrayList.add(ᲀᛷ.ᛴᛱᛲᛵ);
        ᛵᛵᲀᲀ r1 = ᲀᛷ.ᛷᲈᛸᲀ;
        arrayList.add(new ᛶᛱ(Long.TYPE, Long.class, r1));
        arrayList.add(new ᛶᛱ(Double.TYPE, Double.class, ᲀᛷ.ᛶᛲᲁᲀ));
        arrayList.add(new ᛶᛱ(Float.TYPE, Float.class, ᲀᛷ.ᲁᲈᛳᛸ));
        byte b2 = 0;
        int i2 = this.ᛸᛳᛱᛷ;
        arrayList.add(i2 == 2 ? ᛵᛷᛳᛸ.ᲈᛵᲇᛶ : new ᛱᲇᛴᛷ(new ᛵᛷᛳᛸ(i2), b2));
        arrayList.add(ᲀᛷ.ᲁᲈᲁᛶ);
        arrayList.add(ᲀᛷ.ᛸᛳᛱᛷ);
        arrayList.add(new ᲇᛵᲈᛲ(AtomicLong.class, new ᛷᛲᲈᲁ(r1, b).ᛶᛴᛵᲁ(), b2));
        arrayList.add(new ᲇᛵᲈᛲ(AtomicLongArray.class, new ᛷᛲᲈᲁ(r1, b2).ᛶᛴᛵᲁ(), b2));
        arrayList.add(ᲀᛷ.ᲀᛵᛵᲁ);
        arrayList.add(ᲀᛷ.ᲁᛱᲇᛳ);
        arrayList.add(ᲀᛷ.ᲁᛵᲀᛵ);
        arrayList.add(ᲀᛷ.ᲈᛶᛱᛳ);
        arrayList.add(ᲀᛷ.ᛲᛴᲁᛷ);
        arrayList.add(ᲀᛷ.ᲇᲈᛱᛵ);
        arrayList.add(ᲀᛷ.ᛵᛷᛶ);
        arrayList.add(ᲀᛷ.ᛵᲇᛴᲇ);
        arrayList.add(ᲀᛷ.ᛸᛴᲈᛳ);
        arrayList.add(ᲀᛷ.ᛶᛱᛳᛸ);
        arrayList.add(ᲀᛷ.ᲇᲈᛷᲈ);
        arrayList.add(ᲀᛷ.ᛲᲀᛳᛶ);
        arrayList.add(ᲀᛷ.ᲈᛴᛱᲇ);
        arrayList.add(ᲀᛷ.ᲈᛵᲇᛶ);
        arrayList.add(ᛵᛶᛱᛸ.ᲇᛲᛲᛳ);
        arrayList.add(ᲀᛷ.ᛳᲈᲁᛲ);
        ᲈᛶᛳᛲ.ᲈᛵᲇᛶ r2 = null;
        try {
            ᲈᛳᛴᲀ r5 = ᲈᛶᛳᛲ.ᛶᛴᛵᲁ;
            ((ᲈᛶᛳᛲ) ((ᛱᲈᛱᛲ) ᲈᛶᛳᛲ.class.getDeclaredConstructor(null).newInstance(null))).getClass();
            r2 = ᲈᛶᛳᛲ.ᲀᛵᛵᲁ;
        } catch (LinkageError | ReflectiveOperationException unused) {
        }
        if (r2 != null) {
            arrayList.add(r2);
        }
        arrayList.addAll(ᲁᛷᲀᛱ.ᛶᛴᛵᲁ);
        arrayList.add(ᲈᛲᲁᲁ.ᲇᛲᛲᛳ);
        arrayList.add(ᲀᛷ.ᛶᛴᛵᲁ);
        arrayList.add(new ᲀᛸᛶᲁ(r9, b2));
        arrayList.add(new ᲀᛸᛶᲁ(r9, b));
        arrayList.add(r10);
        arrayList.add(ᲀᛷ.ᲇᲀᛴᛸ);
        arrayList.add(new ᲈᲇᛳᛳ(r9, this.ᛲᛲᛸᲈ, this.ᛶᛴᛵᲁ, r10, ᲈᛵᲇᛶ(this.ᛴᛱᛲᛵ)));
        arrayList.trimToSize();
        return Collections.unmodifiableList(arrayList);
    }
}
