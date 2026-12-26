package yyds;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛸᛸᛱ extends ᛸᲈᛸᲀ {
    public List ᛲᛲᛸᲈ;
    public final ᛴᲀᛶᛷ ᛲᛴᲁᛷ;
    public final ArrayList ᛴᛱᛲᛵ;
    public ᛷᛲᛱᲇ ᛵᛷᛶ;
    public final ᛶᛵᲇᛴ ᛵᲇᛴᲇ;
    public final ᲀᛷᲇᛵ ᛶᛱᛳᛸ;
    public final ᲇᛱᛳᛶ ᛶᛲᲁᲀ;
    public final ᛵᛸᛶᲁ ᛶᛴᛵᲁ;
    public final ArrayList ᛷᲈᛸᲀ;
    public ᛵᛳᛵᛶ ᛸᛲᛵᲁ;
    public final ᛵᲈᛴᛳ ᛸᛳᛱᛷ;
    public ᛶᛴᛲᛵ ᛸᛳᛶᲁ;
    public final ᛶᛸᛳ ᛸᛴᲈᛳ;
    public final ArrayList ᲀᛵᛵᲁ;
    public final ᛴᲀᛶᛷ ᲁᛱᲇᛳ;
    public final ᛶᛵᲇᛴ ᲁᛵᲀᛵ;
    public final ᛴᲀᛶᛷ ᲁᲈᛳᛸ;
    public ᛷᛲᛱᲇ ᲁᲈᲁᛶ;
    public final Object ᲇᛲᛲᛳ;
    public Throwable ᲇᛸᛵᛶ;
    public ArrayList ᲇᲈᛱᛵ;
    public final ᲁᲇᛷᛱ ᲈᛴᛱᲇ;
    public final ᲁᛴᛱᛵ ᲈᛵᲇᛶ;
    public boolean ᲈᛶᛱᛳ;
    public static final ᛶᛵᲇᛴ ᲇᲈᛷᲈ = ᲀᛷᛷᛱ.ᲇᛸᛵᛶ(ᛷᛸᛲᛲ.ᛸᛳᛱᛷ);
    public static final AtomicReference ᛳᲈᲁᛲ = new AtomicReference(Boolean.FALSE);

    public ᛴᛸᛸᛱ(ᲁᲇᛷᛱ r5) {
        ᛵᛸᛶᲁ r0 = new ᛵᛸᛶᲁ(new ᛱᲇᛴᛱ(this, (byte) 0));
        this.ᛶᛴᛵᲁ = r0;
        this.ᲈᛵᲇᛶ = new ᲁᛴᛱᛵ(new ᛱᲇᛴᛱ(this, (byte) 1));
        this.ᲇᛲᛲᛳ = new Object();
        this.ᛴᛱᛲᛵ = new ArrayList();
        this.ᲁᲈᲁᛶ = new ᛷᛲᛱᲇ();
        this.ᛸᛳᛱᛷ = new ᛵᲈᛴᛳ(new ᲇᛸᲇᛶ[16]);
        this.ᲀᛵᛵᲁ = new ArrayList();
        this.ᛷᲈᛸᲀ = new ArrayList();
        this.ᲁᲈᛳᛸ = new ᛴᲀᛶᛷ();
        this.ᛶᛲᲁᲀ = new ᲇᛱᛳᛶ((byte) 3);
        this.ᲁᛱᲇᛳ = new ᛴᲀᛶᛷ();
        this.ᛲᛴᲁᛷ = new ᛴᲀᛶᛷ();
        this.ᲁᛵᲀᛵ = ᲀᛷᛷᛱ.ᲇᛸᛵᛶ(null);
        this.ᛵᲇᛴᲇ = ᲀᛷᛷᛱ.ᲇᛸᛵᛶ(ᛵᛱᲀᛱ.ᲁᲈᲁᛶ);
        new ᲁᛴᛱᛵ((byte) 7);
        ᛶᛸᛳ r2 = new ᛶᛸᛳ((ᛵᛳᛵᛶ) r5.ᛳᲈᲁᛲ(ᛴᛶᛲᲀ.ᛲᛴᲁᛷ));
        r2.ᲇᲈᛱᛵ(new ᛸᛲᲁᲀ((Object) this, (byte) 24));
        this.ᛸᛴᲈᛳ = r2;
        this.ᲈᛴᛱᲇ = r5.ᲇᲀᛴᛸ(r0).ᲇᲀᛴᛸ(r2);
        this.ᛶᛱᛳᛸ = new ᲀᛷᲇᛵ((byte) 12);
    }

    public static final void ᲇᲀᛴᛸ(ArrayList arrayList, ᛴᛸᛸᛱ r1, ᲇᛸᲇᛶ r2) {
        arrayList.clear();
        synchronized (r1.ᲇᛲᛲᛳ) {
            Iterator it = r1.ᛷᲈᛸᲀ.iterator();
            if (it.hasNext()) {
                ((ᲀᛳᲇᲁ) it.next()).getClass();
                throw null;
            }
        }
    }

    public static void ᲈᛶᛱᛳ(ᛷᲁᛷᛳ r2) {
        try {
            if (r2.ᲈᛴᛱᲇ() instanceof ᛱᛳᲁᛸ) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
            r2.ᲇᛲᛲᛳ();
        } catch (Throwable th) {
            r2.ᲇᛲᛲᛳ();
            throw th;
        }
    }

    public final List ᛱᛸᛷᛸ(ArrayList arrayList, ᛷᛲᛱᲇ r20) {
        ᛷᲁᛷᛳ r7;
        ArrayList arrayList2;
        HashMap map = new HashMap(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            ((ᲀᛳᲇᲁ) obj).getClass();
            Object arrayList3 = map.get(null);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                map.put(null, arrayList3);
            }
            ((ArrayList) arrayList3).add(obj);
        }
        for (Map.Entry entry : map.entrySet()) {
            ᲇᛸᲇᛶ r6 = (ᲇᛸᲇᛶ) entry.getKey();
            List list = (List) entry.getValue();
            if (r6.ᲇᲈᛷᲈ.ᲀᲈᛳᲁ) {
                ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Check failed");
            }
            ᛸᛲᲁᲀ r8 = new ᛸᛲᲁᲀ((Object) r6, (byte) 23);
            ᛲᛳᛱ r9 = new ᛲᛳᛱ((Object) r6, (Object) r20, (byte) 3);
            ᛷᛳᲇᛲ r10 = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ();
            ᛷᲁᛷᛳ r11 = r10 instanceof ᛷᲁᛷᛳ ? (ᛷᲁᛷᛳ) r10 : null;
            if (r11 == null || (r7 = r11.ᲇᲀᛴᛸ(r8, r9)) == null) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Cannot create a mutable snapshot of an read-only snapshot");
                return null;
            }
            try {
                ᛷᛳᲇᛲ r12 = r7.ᲀᛵᛵᲁ();
                try {
                    synchronized (this.ᲇᛲᛲᛳ) {
                        arrayList2 = new ArrayList(list.size());
                        int size2 = list.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            ᲀᛳᲇᲁ r14 = (ᲀᛳᲇᲁ) list.get(i2);
                            ᛴᲀᛶᛷ r15 = this.ᲁᲈᛳᛸ;
                            r14.getClass();
                            Object obj2 = ᲇᲈᛵᛴ.ᛶᛴᛵᲁ(r15);
                            arrayList2.add(new ᲇᲀᛶᛲ(r14, obj2));
                        }
                        int size3 = arrayList2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            ᲇᲀᛶᛲ r13 = (ᲇᲀᛶᛲ) arrayList2.get(i3);
                            if (r13.ᛲᛲᛸᲈ == null) {
                                ᲇᛱᛳᛶ r16 = this.ᛶᛲᲁᲀ;
                                ((ᲀᛳᲇᲁ) r13.ᛴᛱᛲᛵ).getClass();
                                if (((ᛴᲀᛶᛷ) r16.ᛲᛲᛸᲈ).ᲈᛵᲇᛶ(null)) {
                                    ArrayList arrayList4 = new ArrayList(arrayList2.size());
                                    int size4 = arrayList2.size();
                                    for (int i4 = 0; i4 < size4; i4++) {
                                        ᲇᲀᛶᛲ r17 = (ᲇᲀᛶᛲ) arrayList2.get(i4);
                                        if (r17.ᛲᛲᛸᲈ == null) {
                                            ᲇᛱᛳᛶ r18 = this.ᛶᛲᲁᲀ;
                                            ((ᲀᛳᲇᲁ) r17.ᛴᛱᛲᛵ).getClass();
                                            ᛴᲀᛶᛷ r19 = (ᛴᲀᛶᛷ) r18.ᛲᛲᛸᲈ;
                                            if (r19.ᛸᛳᛱᛷ()) {
                                                ((ᛴᲀᛶᛷ) r18.ᲁᲈᲁᛶ).ᛶᛴᛵᲁ();
                                            }
                                        }
                                        arrayList4.add(r17);
                                    }
                                    arrayList2 = arrayList4;
                                    break;
                                }
                            }
                        }
                    }
                    int size5 = arrayList2.size();
                    for (int i5 = 0; i5 < size5; i5++) {
                        if (((ᲇᲀᛶᛲ) arrayList2.get(i5)).ᛲᛲᛸᲈ != null) {
                            int size6 = arrayList2.size();
                            for (int i6 = 0; i6 < size6; i6++) {
                                if (((ᲇᲀᛶᛲ) arrayList2.get(i6)).ᛲᛲᛸᲈ == null) {
                                    ArrayList arrayList5 = new ArrayList(arrayList2.size());
                                    int size7 = arrayList2.size();
                                    for (int i7 = 0; i7 < size7; i7++) {
                                        ᲇᲀᛶᛲ r110 = (ᲇᲀᛶᛲ) arrayList2.get(i7);
                                        if (r110.ᛲᛲᛸᲈ == null) {
                                        }
                                    }
                                    synchronized (this.ᲇᛲᛲᛳ) {
                                        ᲁᛱᛶᛶ.ᛳᲁᲇ(arrayList5, this.ᛷᲈᛸᲀ);
                                    }
                                    ArrayList arrayList6 = new ArrayList(arrayList2.size());
                                    int size8 = arrayList2.size();
                                    for (int i8 = 0; i8 < size8; i8++) {
                                        Object obj3 = arrayList2.get(i8);
                                        if (((ᲇᲀᛶᛲ) obj3).ᛲᛲᛸᲈ != null) {
                                            arrayList6.add(obj3);
                                        }
                                    }
                                    arrayList2 = arrayList6;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                    r6.ᛵᛷᛶ(arrayList2);
                    ᛷᛳᲇᛲ.ᛵᛷᛶ(r12);
                    ᲈᛶᛱᛳ(r7);
                } catch (Throwable th) {
                    ᛷᛳᲇᛲ.ᛵᛷᛶ(r12);
                    throw th;
                }
            } catch (Throwable th2) {
                ᲈᛶᛱᛳ(r7);
                throw th2;
            }
        }
        return ᲈᛴᛱᛵ.ᛵᲈᛲᛴ(map.keySet());
    }

    @Override // yyds.ᛸᲈᛸᲀ
    public final void ᛲᛴᲁᛷ(ᲇᛸᲇᛶ r3) {
        synchronized (this.ᲇᛲᛲᛳ) {
            ᛷᛲᛱᲇ r1 = this.ᛵᛷᛶ;
            if (r1 == null) {
                int i = ᛲᛲᲈᛸ.ᛶᛴᛵᲁ;
                r1 = new ᛷᛲᛱᲇ();
                this.ᛵᛷᛶ = r1;
            }
            r1.ᛶᛴᛵᲁ(r3);
        }
    }

    public final List ᛲᲀᛳᛶ() {
        List list = this.ᛲᛲᛸᲈ;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = this.ᛴᛱᛲᛵ;
        List arrayList2 = arrayList.isEmpty() ? ᛶᛳᛲᲇ.ᛴᛱᛲᛵ : new ArrayList(arrayList);
        this.ᛲᛲᛸᲈ = arrayList2;
        return arrayList2;
    }

    public final boolean ᛳᲈᲁᛲ() {
        boolean z;
        synchronized (this.ᲇᛲᛲᛳ) {
            z = this.ᲁᲈᲁᛶ.ᲁᲈᲁᛶ() || this.ᛸᛳᛱᛷ.ᲁᲈᲁᛶ != 0 || ᲈᛴᛱᲇ() || ᲇᲈᛷᲈ();
        }
        return z;
    }

    public final void ᛵᛸᛵᛴ(ᲇᛸᲇᛶ r3) {
        ArrayList arrayList = this.ᲇᲈᛱᛵ;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.ᲇᲈᛱᛵ = arrayList;
        }
        if (!arrayList.contains(r3)) {
            arrayList.add(r3);
        }
        if (this.ᛴᛱᛲᛵ.remove(r3)) {
            this.ᛲᛲᛸᲈ = null;
        }
    }

    public final void ᛵᲇᛴᲇ() {
        synchronized (this.ᲇᛲᛲᛳ) {
            if (((ᛵᛱᲀᛱ) this.ᛵᲇᛴᲇ.getValue()).compareTo(ᛵᛱᲀᛱ.ᲀᛵᛵᲁ) >= 0) {
                ᛶᛵᲇᛴ r1 = this.ᛵᲇᛴᲇ;
                ᛵᛱᲀᛱ r3 = ᛵᛱᲀᛱ.ᛲᛲᛸᲈ;
                r1.getClass();
                r1.ᛷᲈᛸᲀ(null, r3);
            }
        }
        this.ᛸᛴᲈᛳ.ᲇᛲᛲᛳ(null);
    }

    public final boolean ᛶᛱᛳᛸ() {
        return this.ᛸᛳᛱᛷ.ᲁᲈᲁᛶ != 0 || ᲈᛴᛱᲇ() || ᲇᲈᛷᲈ() || this.ᲁᲈᛳᛸ.ᲇᛸᛵᛶ != 0;
    }

    @Override // yyds.ᛸᲈᛸᲀ
    public final void ᛶᛴᛵᲁ(ᲇᛸᲇᛶ r9, ᛶᲀᲇᲁ r10) throws Throwable {
        ᛵᛱᲀᛱ r3;
        boolean zContains;
        ᛷᲁᛷᛳ r1;
        boolean z = r9.ᲇᲈᛷᲈ.ᲀᲈᛳᲁ;
        synchronized (this.ᲇᛲᛲᛳ) {
            ᛵᛱᲀᛱ r2 = (ᛵᛱᲀᛱ) this.ᛵᲇᛴᲇ.getValue();
            r3 = ᛵᛱᲀᛱ.ᛲᛲᛸᲈ;
            zContains = r2.compareTo(r3) > 0 ? true ^ ᛲᲀᛳᛶ().contains(r9) : true;
        }
        try {
            ᛸᛲᲁᲀ r4 = new ᛸᛲᲁᲀ((Object) r9, (byte) 23);
            ᛲᛳᛱ r5 = new ᛲᛳᛱ((Object) r9, (Object) null, (byte) 3);
            ᛷᛳᲇᛲ r6 = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ();
            ᛷᲁᛷᛳ r7 = r6 instanceof ᛷᲁᛷᛳ ? (ᛷᲁᛷᛳ) r6 : null;
            if (r7 == null || (r1 = r7.ᲇᲀᛴᛸ(r4, r5)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                ᛷᛳᲇᛲ r8 = r1.ᲀᛵᛵᲁ();
                try {
                    r9.ᲀᛵᛵᲁ(r10);
                    ᛷᛳᲇᛲ.ᛵᛷᛶ(r8);
                    ᲈᛶᛱᛳ(r1);
                    synchronized (this.ᲇᛲᛲᛳ) {
                        if (((ᛵᛱᲀᛱ) this.ᛵᲇᛴᲇ.getValue()).compareTo(r3) > 0 && !ᛲᲀᛳᛶ().contains(r9)) {
                            this.ᛴᛱᛲᛵ.add(r9);
                            this.ᛲᛲᛸᲈ = null;
                        }
                    }
                    if (!z) {
                        ᛲᲁᲈᲇ.ᲁᲈᲁᛶ().ᛶᛲᲁᲀ();
                    }
                    try {
                        synchronized (this.ᲇᛲᛲᛳ) {
                            ArrayList arrayList = this.ᛷᲈᛸᲀ;
                            if (arrayList.size() > 0) {
                                ((ᲀᛳᲇᲁ) arrayList.get(0)).getClass();
                                throw null;
                            }
                        }
                        try {
                            r9.ᛸᛲᛵᲁ();
                            r9.ᛴᛱᛲᛵ();
                            if (z) {
                                return;
                            }
                            ᛲᲁᲈᲇ.ᲁᲈᲁᛶ().ᛶᛲᲁᲀ();
                        } catch (Throwable th) {
                            ᲀᲈᛳᲁ(th, null);
                        }
                    } catch (Throwable th2) {
                        ᲀᲈᛳᲁ(th2, r9);
                    }
                } catch (Throwable th3) {
                    ᛷᛳᲇᛲ.ᛵᛷᛶ(r8);
                    throw th3;
                }
            } catch (Throwable th4) {
                ᲈᛶᛱᛳ(r1);
                throw th4;
            }
        } catch (Throwable th5) {
            if (zContains) {
                synchronized (this.ᲇᛲᛲᛳ) {
                }
            }
            ᲀᲈᛳᲁ(th5, r9);
        }
    }

    public final boolean ᛶᲈᛸ() {
        boolean z;
        synchronized (this.ᲇᛲᛲᛳ) {
            if (this.ᲁᲈᲁᛶ.ᛲᛲᛸᲈ()) {
                return ᛶᛱᛳᛸ();
            }
            List list = ᛲᲀᛳᛶ();
            ᲀᛱᛵᛳ r3 = new ᲀᛱᛵᛳ(this.ᲁᲈᲁᛶ);
            this.ᲁᲈᲁᛶ = new ᛷᛲᛱᲇ();
            try {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ((ᲇᛸᲇᛶ) list.get(i)).ᲈᛴᛱᲇ(r3);
                    if (((ᛵᛱᲀᛱ) this.ᛵᲇᛴᲇ.getValue()).compareTo(ᛵᛱᲀᛱ.ᛲᛲᛸᲈ) <= 0) {
                        break;
                    }
                }
                synchronized (this.ᲇᛲᛲᛳ) {
                    if (ᛸᛴᲈᛳ() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    z = ᛶᛱᛳᛸ();
                }
                return z;
            } catch (Throwable th) {
                synchronized (this.ᲇᛲᛲᛳ) {
                    ᛷᛲᛱᲇ r6 = this.ᲁᲈᲁᛶ;
                    int i2 = r6.ᛸᛲᛵᲁ;
                    Iterator<E> it = r3.iterator();
                    while (it.hasNext()) {
                        r6.ᛸᛳᛱᛷ(it.next());
                    }
                    throw th;
                }
            }
        }
    }

    @Override // yyds.ᛸᲈᛸᲀ
    public final void ᛷᲈᛸᲀ(ᲇᛸᲇᛶ r3) {
        ᲀᲀᲈᛶ r2;
        synchronized (this.ᲇᛲᛲᛳ) {
            if (this.ᛸᛳᛱᛷ.ᲁᲈᲁᛶ(r3)) {
                r2 = null;
            } else {
                this.ᛸᛳᛱᛷ.ᲈᛵᲇᛶ(r3);
                r2 = ᛸᛴᲈᛳ();
            }
        }
        if (r2 != null) {
            ((ᛶᛴᛲᛵ) r2).ᛷᲈᛸᲀ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
        }
    }

    @Override // yyds.ᛸᲈᛸᲀ
    public final ᲁᲇᛷᛱ ᛸᛳᛱᛷ() {
        return this.ᲈᛴᛱᲇ;
    }

    public final ᲀᲀᲈᛶ ᛸᛴᲈᛳ() {
        ᛶᛵᲇᛴ r0 = this.ᛵᲇᛴᲇ;
        int iCompareTo = ((ᛵᛱᲀᛱ) r0.getValue()).compareTo(ᛵᛱᲀᛱ.ᛲᛲᛸᲈ);
        ᛶᛵᲇᛴ r2 = this.ᲁᛵᲀᛵ;
        ArrayList arrayList = this.ᛷᲈᛸᲀ;
        ArrayList arrayList2 = this.ᲀᛵᛵᲁ;
        ᛵᲈᛴᛳ r5 = this.ᛸᛳᛱᛷ;
        if (iCompareTo > 0) {
            Object value = r2.getValue();
            ᛵᛱᲀᛱ r3 = ᛵᛱᲀᛱ.ᛷᲈᛸᲀ;
            ᛵᛱᲀᛱ r7 = ᛵᛱᲀᛱ.ᲁᲈᲁᛶ;
            if (value == null) {
                if (this.ᛸᛲᛵᲁ == null) {
                    this.ᲁᲈᲁᛶ = new ᛷᛲᛱᲇ();
                    r5.ᛲᛲᛸᲈ();
                    if (ᲈᛴᛱᲇ() || ᲇᲈᛷᲈ()) {
                        r7 = ᛵᛱᲀᛱ.ᛸᛳᛱᛷ;
                    }
                } else {
                    r7 = (r5.ᲁᲈᲁᛶ == 0 && !this.ᲁᲈᲁᛶ.ᲁᲈᲁᛶ() && arrayList2.isEmpty() && arrayList.isEmpty() && !ᲈᛴᛱᲇ() && !ᲇᲈᛷᲈ() && this.ᲁᲈᛳᛸ.ᲇᛸᛵᛶ == 0) ? ᛵᛱᲀᛱ.ᲀᛵᛵᲁ : r3;
                }
            }
            r0.ᛷᲈᛸᲀ(null, r7);
            if (r7 != r3) {
                return null;
            }
            ᛶᛴᛲᛵ r1 = this.ᛸᛳᛶᲁ;
            this.ᛸᛳᛶᲁ = null;
            return r1;
        }
        List list = ᛲᲀᛳᛶ();
        int size = list.size();
        for (int i = 0; i < size; i++) {
        }
        this.ᛴᛱᛲᛵ.clear();
        this.ᛲᛲᛸᲈ = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        this.ᲁᲈᲁᛶ = new ᛷᛲᛱᲇ();
        r5.ᛲᛲᛸᲈ();
        arrayList2.clear();
        arrayList.clear();
        this.ᲇᲈᛱᛵ = null;
        ᛶᛴᛲᛵ r4 = this.ᛸᛳᛶᲁ;
        if (r4 != null) {
            r4.ᛲᛴᲁᛷ(null);
        }
        this.ᛸᛳᛶᲁ = null;
        r2.ᲀᛵᛵᲁ(null);
        return null;
    }

    public final void ᲀᲈᛳᲁ(Throwable th, ᲇᛸᲇᛶ r6) throws Throwable {
        if (!((Boolean) ᛳᲈᲁᛲ.get()).booleanValue() || (th instanceof ᛶᛳᲁᲁ)) {
            synchronized (this.ᲇᛲᛲᛳ) {
                Log.e("ComposeInternal", "Error was captured in composition.", th);
                ᲈᛴᛱᛴ r0 = (ᲈᛴᛱᛴ) this.ᲁᛵᲀᛵ.getValue();
                if (r0 != null) {
                    throw r0.ᛶᛴᛵᲁ;
                }
                ᛶᛵᲇᛴ r4 = this.ᲁᛵᲀᛵ;
                ᲈᛴᛱᛴ r1 = new ᲈᛴᛱᛴ(th);
                r4.getClass();
                r4.ᛷᲈᛸᲀ(null, r1);
            }
            throw th;
        }
        synchronized (this.ᲇᛲᛲᛳ) {
            Log.e("ComposeInternal", "Error was captured in composition while live edit was enabled.", th);
            this.ᲀᛵᛵᲁ.clear();
            this.ᛸᛳᛱᛷ.ᛲᛲᛸᲈ();
            this.ᲁᲈᲁᛶ = new ᛷᛲᛱᲇ();
            this.ᛷᲈᛸᲀ.clear();
            this.ᲁᲈᛳᛸ.ᛶᛴᛵᲁ();
            this.ᲁᛱᲇᛳ.ᛶᛴᛵᲁ();
            ᛶᛵᲇᛴ r2 = this.ᲁᛵᲀᛵ;
            ᲈᛴᛱᛴ r3 = new ᲈᛴᛱᛴ(th);
            r2.getClass();
            r2.ᛷᲈᛸᲀ(null, r3);
            if (r6 != null) {
                ᛵᛸᛵᛴ(r6);
            }
            if (ᛸᛴᲈᛳ() != null) {
                ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("expected to go to inactive state due to composition error");
            }
        }
    }

    public final void ᲁᛵᛵᛶ() {
        ᲀᲀᲈᛶ r1;
        synchronized (this.ᲇᛲᛲᛳ) {
            r1 = ᛸᛴᲈᛳ();
            if (((ᛵᛱᲀᛱ) this.ᛵᲇᛴᲇ.getValue()).compareTo(ᛵᛱᲀᛱ.ᛲᛲᛸᲈ) <= 0) {
                Throwable th = this.ᲇᛸᛵᛶ;
                CancellationException cancellationException = new CancellationException("Recomposer shutdown; frame clock awaiter will never resume");
                cancellationException.initCause(th);
                throw cancellationException;
            }
        }
        if (r1 != null) {
            ((ᛶᛴᛲᛵ) r1).ᛷᲈᛸᲀ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
        }
    }

    @Override // yyds.ᛸᲈᛸᲀ
    public final void ᲁᛵᲀᛵ(ᲇᛸᲇᛶ r3) {
        synchronized (this.ᲇᛲᛲᛳ) {
            if (this.ᛴᛱᛲᛵ.remove(r3)) {
                this.ᛲᛲᛸᲈ = null;
            }
            this.ᛸᛳᛱᛷ.ᲀᛵᛵᲁ(r3);
            this.ᲀᛵᛵᲁ.remove(r3);
        }
    }

    @Override // yyds.ᛸᲈᛸᲀ
    public final ᛴᛸᲀᛳ ᲁᲈᛳᛸ(ᲀᛳᲇᲁ r2) {
        ᛴᛸᲀᛳ r1;
        synchronized (this.ᲇᛲᛲᛳ) {
            r1 = (ᛴᛸᲀᛳ) this.ᲁᛱᲇᛳ.ᲀᛵᛵᲁ(r2);
        }
        return r1;
    }

    public final ᲇᛸᲇᛶ ᲇᛵᲀᛷ(ᲇᛸᲇᛶ r6, ᛷᛲᛱᲇ r7) {
        ᛷᲁᛷᛳ r5;
        if (!r6.ᲇᲈᛷᲈ.ᲀᲈᛳᲁ) {
            byte b = 3;
            if (r6.ᛳᲈᲁᛲ == 3) {
                return null;
            }
            ᛷᛲᛱᲇ r8 = this.ᛵᛷᛶ;
            if (r8 == null || !r8.ᲇᛲᛲᛳ(r6)) {
                ᛸᛲᲁᲀ r9 = new ᛸᛲᲁᲀ((Object) r6, (byte) 23);
                ᛲᛳᛱ r3 = new ᛲᛳᛱ(r6, r7, b);
                ᛷᛳᲇᛲ r2 = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ();
                ᛷᲁᛷᛳ r4 = r2 instanceof ᛷᲁᛷᛳ ? (ᛷᲁᛷᛳ) r2 : null;
                if (r4 == null || (r5 = r4.ᲇᲀᛴᛸ(r9, r3)) == null) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Cannot create a mutable snapshot of an read-only snapshot");
                } else {
                    try {
                        ᛷᛳᲇᛲ r10 = r5.ᲀᛵᛵᲁ();
                        if (r7 != null) {
                            try {
                                if (r7.ᲁᲈᲁᛶ()) {
                                    ᲀᛶᛱᲀ r11 = new ᲀᛶᛱᲀ((Object) r7, (Object) r6, (byte) 14);
                                    ᛶᲁᲀᲁ r12 = r6.ᲇᲈᛷᲈ;
                                    if (r12.ᲀᲈᛳᲁ) {
                                        ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Preparing a composition while composing is not supported");
                                    }
                                    r12.ᲀᲈᛳᲁ = true;
                                    try {
                                        r11.ᲈᛵᲇᛶ();
                                        r12.ᲀᲈᛳᲁ = false;
                                    } catch (Throwable th) {
                                        r12.ᲀᲈᛳᲁ = false;
                                        throw th;
                                    }
                                }
                            } catch (Throwable th2) {
                                ᛷᛳᲇᛲ.ᛵᛷᛶ(r10);
                                throw th2;
                            }
                        }
                        boolean z = r6.ᛸᛴᲈᛳ();
                        ᛷᛳᲇᛲ.ᛵᛷᛶ(r10);
                        ᲈᛶᛱᛳ(r5);
                        if (z) {
                            return r6;
                        }
                    } catch (Throwable th3) {
                        ᲈᛶᛱᛳ(r5);
                        throw th3;
                    }
                }
            }
        }
        return null;
    }

    @Override // yyds.ᛸᲈᛸᲀ
    public final ᛴᛴᲀᛳ ᲇᲈᛱᛵ(ᛸᲇᛷᛶ r3) {
        ᲁᛴᛱᛵ r2 = this.ᲈᛵᲇᛶ;
        ᛲᛷᛷᲈ r0 = (ᛲᛷᛷᲈ) r2.ᛲᛲᛸᲈ;
        ᛳᛵᲈᛷ r1 = new ᛳᛵᲈᛷ();
        r1.ᛶᛴᛵᲁ = r3;
        return r0.ᛶᛴᛵᲁ(r1, (ᲀᛶᛱᲀ) r2.ᲁᲈᲁᛶ);
    }

    public final boolean ᲇᲈᛷᲈ() {
        return !this.ᲈᛶᛱᛳ && (((ᲁᛳᛸᛷ) ((ᛲᛷᛷᲈ) this.ᲈᛵᲇᛶ.ᛲᛲᛸᲈ).ᛸᛳᛱᛷ).get() & 134217727) > 0;
    }

    public final boolean ᲈᛴᛱᲇ() {
        return !this.ᲈᛶᛱᛳ && (((ᲁᛳᛸᛷ) ((ᛲᛷᛷᲈ) this.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ).ᛸᛳᛱᛷ).get() & 134217727) > 0;
    }
}
