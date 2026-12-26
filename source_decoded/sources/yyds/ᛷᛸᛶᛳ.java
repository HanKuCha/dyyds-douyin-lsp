package yyds;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛸᛶᛳ {
    public boolean ᛲᛲᛸᲈ;
    public final ᲁᲁᛷᛱ ᛴᛱᛲᛵ;
    public final ᛶᛵᲇᛴ ᛶᛴᛵᲁ;
    public final ᲁᲁᛷᛱ ᛸᛲᛵᲁ;
    public boolean ᛸᛳᛱᛷ;
    public boolean ᲁᲈᲁᛶ;
    public final ᛴᛳᛸᛶ ᲇᛲᛲᛳ;
    public final ᲁᲁᛷᛱ ᲇᛸᛵᛶ;
    public final ᛴᛳᛸᛶ ᲈᛵᲇᛶ;

    public ᛷᛸᛶᛳ() {
        ᲀᛷᛷᛱ.ᲇᛸᛵᛶ(ᛴᛸᲈᛳ.ᛶᛴᛵᲁ);
        this.ᛶᛴᛵᲁ = ᲀᛷᛷᛱ.ᲇᛸᛵᛶ(new ᛷᛲᲁᲈ());
        this.ᲈᛵᲇᛶ = new ᛴᛳᛸᛶ();
        this.ᲇᛲᛲᛳ = new ᛴᛳᛸᛶ();
        this.ᛸᛲᛵᲁ = ᲁᲀᛶᛱ.ᛶᛴᛵᲁ();
        this.ᲇᛸᛵᛶ = ᲁᲀᛶᛱ.ᛶᛴᛵᲁ();
        this.ᛴᛱᛲᛵ = ᲁᲀᛶᛱ.ᛶᛴᛵᲁ();
    }

    public static ᛲᛲᲈᲀ ᲈᛵᲇᛶ(ᛷᛸᛶᛳ r5) {
        Object obj;
        Object next;
        ᛲᛲᲈᲀ r3;
        ᛴᛳᛸᛶ r0 = r5.ᲇᛲᛲᛳ;
        Iterator it = r5.ᲈᛵᲇᛶ.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            r3 = (ᛲᛲᲈᲀ) next;
            if (r3.ᛸᛲᛵᲁ) {
                break;
            }
        } while (!r3.ᲇᛸᛵᛶ);
        ᛲᛲᲈᲀ r1 = (ᛲᛲᲈᲀ) next;
        if (r1 != null) {
            return r1;
        }
        for (Object obj2 : r0) {
            ᛲᛲᲈᲀ r2 = (ᛲᛲᲈᲀ) obj2;
            if (r2.ᛸᛲᛵᲁ || r2.ᲇᛸᛵᛶ) {
                obj = obj2;
                break;
            }
        }
        return (ᛲᛲᲈᲀ) obj;
    }

    public final void ᛶᛴᛵᲁ() {
        boolean z;
        boolean z2;
        ᛴᛳᛸᛶ r0 = this.ᲈᛵᲇᛶ;
        if (r0.isEmpty()) {
            z = false;
        } else {
            Iterator it = r0.iterator();
            while (true) {
                if (it.hasNext()) {
                    ᛲᛲᲈᲀ r1 = (ᛲᛲᲈᲀ) it.next();
                    if (r1.ᛸᛲᛵᲁ || r1.ᲇᛸᛵᛶ) {
                        z = true;
                    }
                } else {
                    z = false;
                }
            }
        }
        ᛴᛳᛸᛶ r2 = this.ᲇᛲᛲᛳ;
        if (r2.isEmpty()) {
            z2 = false;
        } else {
            Iterator it2 = r2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    ᛲᛲᲈᲀ r4 = (ᛲᛲᲈᲀ) it2.next();
                    if (r4.ᛸᛲᛵᲁ || r4.ᲇᛸᛵᛶ) {
                        z2 = true;
                    }
                } else {
                    z2 = false;
                }
            }
        }
        boolean z3 = z || z2;
        boolean z4 = this.ᲁᲈᲁᛶ != z;
        boolean z5 = this.ᛲᛲᛸᲈ != z2;
        boolean z6 = this.ᛸᛳᛱᛷ != z3;
        if (z4) {
            ᲁᲁᛷᛱ r5 = this.ᛴᛱᛲᛵ;
            Object[] objArr = r5.ᲈᛵᲇᛶ;
            long[] jArr = r5.ᲇᛲᛲᛳ;
            int i = r5.ᲇᛸᛵᛶ;
            if (i != Integer.MAX_VALUE) {
                long j = jArr[i];
                throw ᲁᛲᲀᛸ.ᛸᛲᛵᲁ(objArr[i]);
            }
        }
        if (z5) {
            ᲁᲁᛷᛱ r6 = this.ᲇᛸᛵᛶ;
            Object[] objArr2 = r6.ᲈᛵᲇᛶ;
            long[] jArr2 = r6.ᲇᛲᛲᛳ;
            int i2 = r6.ᲇᛸᛵᛶ;
            if (i2 != Integer.MAX_VALUE) {
                long j2 = jArr2[i2];
                throw ᲁᛲᲀᛸ.ᛸᛲᛵᲁ(objArr2[i2]);
            }
        }
        if (z6) {
            ᲁᲁᛷᛱ r3 = this.ᛸᛲᛵᲁ;
            Object[] objArr3 = r3.ᲈᛵᲇᛶ;
            long[] jArr3 = r3.ᲇᛲᛲᛳ;
            int i3 = r3.ᲇᛸᛵᛶ;
            if (i3 != Integer.MAX_VALUE) {
                long j3 = jArr3[i3];
                throw ᲁᛲᲀᛸ.ᛸᛲᛵᲁ(objArr3[i3]);
            }
        }
        this.ᲁᲈᲁᛶ = z;
        this.ᛲᛲᛸᲈ = z2;
        this.ᛸᛳᛱᛷ = z3;
        ᲇᛲᛲᛳ(ᲈᛵᲇᛶ(this));
    }

    public final void ᲇᛲᛲᛳ(ᛲᛲᲈᲀ r5) {
        ᛷᛲᲁᲈ r6;
        ᛲᛲᲈᲀ r0 = ᲈᛵᲇᛶ(this);
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r0, r5)) {
            if (r0 == null) {
                r6 = new ᛷᛲᲁᲈ();
            } else {
                ArrayList arrayList = new ArrayList();
                for (ᛲᛲᲈᲀ r2 : this.ᲈᛵᲇᛶ) {
                    if (r2.ᛸᛲᛵᲁ && !r2.ᲈᛵᲇᛶ.isEmpty()) {
                        arrayList.addAll(r2.ᲈᛵᲇᛶ);
                    }
                }
                for (ᛲᛲᲈᲀ r3 : this.ᲇᛲᛲᛳ) {
                    if (r3.ᛸᛲᛵᲁ && !r3.ᲈᛵᲇᛶ.isEmpty()) {
                        arrayList.addAll(r3.ᲈᛵᲇᛶ);
                    }
                }
                r6 = new ᛷᛲᲁᲈ(r0.ᛶᛴᛵᲁ, arrayList, r0.ᲇᛲᛲᛳ, arrayList.size());
            }
            ᛶᛵᲇᛴ r1 = this.ᛶᛴᛵᲁ;
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ((ᛷᛲᲁᲈ) r1.getValue(), r6)) {
                return;
            }
            r1.ᛷᲈᛸᲀ(null, r6);
            ᲁᲁᛷᛱ r7 = this.ᛴᛱᛲᛵ;
            Object[] objArr = r7.ᲈᛵᲇᛶ;
            long[] jArr = r7.ᲇᛲᛲᛳ;
            int i = r7.ᲇᛸᛵᛶ;
            if (i != Integer.MAX_VALUE) {
                long j = jArr[i];
                throw ᲁᛲᲀᛸ.ᛸᛲᛵᲁ(objArr[i]);
            }
            ᲁᲁᛷᛱ r8 = this.ᲇᛸᛵᛶ;
            Object[] objArr2 = r8.ᲈᛵᲇᛶ;
            long[] jArr2 = r8.ᲇᛲᛲᛳ;
            int i2 = r8.ᲇᛸᛵᛶ;
            if (i2 != Integer.MAX_VALUE) {
                long j2 = jArr2[i2];
                throw ᲁᛲᲀᛸ.ᛸᛲᛵᲁ(objArr2[i2]);
            }
            ᲁᲁᛷᛱ r4 = this.ᛸᛲᛵᲁ;
            Object[] objArr3 = r4.ᲈᛵᲇᛶ;
            long[] jArr3 = r4.ᲇᛲᛲᛳ;
            int i3 = r4.ᲇᛸᛵᛶ;
            if (i3 == Integer.MAX_VALUE) {
                return;
            }
            long j3 = jArr3[i3];
            throw ᲁᛲᲀᛸ.ᛸᛲᛵᲁ(objArr3[i3]);
        }
    }
}
