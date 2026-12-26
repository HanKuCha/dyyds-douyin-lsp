package yyds;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛲᛷ {
    public final Class ᛶᛴᛵᲁ;
    public final ᛸᲀᲈᛷ ᛸᛲᛵᲁ;
    public final ᛶᲁᲀ ᲇᛲᛲᛳ;
    public final String ᲇᛸᛵᛶ;
    public final List ᲈᛵᲇᛶ;

    public ᛴᛲᛷ(Class cls, Class cls2, Class cls3, List list, ᛶᲁᲀ r5, ᛸᲀᲈᛷ r6) {
        this.ᛶᛴᛵᲁ = cls;
        this.ᲈᛵᲇᛶ = list;
        this.ᲇᛲᛲᛳ = r5;
        this.ᛸᛲᛵᲁ = r6;
        this.ᲇᛸᛵᛶ = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public final String toString() {
        return "DecodePath{ dataClass=" + this.ᛶᛴᛵᲁ + ", decoders=" + this.ᲈᛵᲇᛶ + ", transcoder=" + this.ᲇᛲᛲᛳ + '}';
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c2  */
    public final ᛳᛶᛴᲁ ᛶᛴᛵᲁ(int i, int i2, ᛳᲇᲈᛲ r20, ᛷᛵᛳᲀ r21, ᛲᛷᛴᛶ r22) {
        ᛳᛶᛴᲁ r15;
        ᛵᛷᛱᛲ r12;
        int i3;
        ᛷᛱᛴᲇ r1;
        boolean z;
        boolean z2;
        boolean z3;
        Object obj;
        String str;
        ᛸᲀᲈᛷ r7 = this.ᛸᛲᛵᲁ;
        List list = (List) r7.ᛶᛴᛵᲁ();
        try {
            ᛳᛶᛴᲁ r2 = ᲈᛵᲇᛶ(r21, i, i2, r22, list);
            r7.ᲇᛵᲀᛷ(list);
            ᛱᛴᛶᛲ r3 = (ᛱᛴᛶᛲ) r20.ᲇᛲᛲᛳ;
            int i4 = r20.ᲈᛵᲇᛶ;
            ᛷᛴᛴᛷ r4 = r3.ᛴᛱᛲᛵ;
            Class<?> cls = r2.get().getClass();
            if (i4 != 4) {
                ᛵᛷᛱᛲ r8 = r4.ᲇᛸᛵᛶ(cls);
                r12 = r8;
                r15 = r8.ᛶᛴᛵᲁ(r3.ᛶᛲᲁᲀ, r2, r3.ᛵᛷᛶ, r3.ᛸᛳᛶᲁ);
            } else {
                r15 = r2;
                r12 = null;
            }
            if (!r2.equals(r15)) {
                r2.ᲇᛸᛵᛶ();
            }
            if (r4.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ().ᛸᛲᛵᲁ.ᛶᛴᛵᲁ(r15.ᛸᛲᛵᲁ()) != null) {
                r1 = r4.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ().ᛸᛲᛵᲁ.ᛶᛴᛵᲁ(r15.ᛸᛲᛵᲁ());
                if (r1 == null) {
                    throw new ᲀᲁᛱ(r15.ᛸᛲᛵᲁ());
                }
                i3 = r1.ᛸᛴᲈᛳ(r3.ᲈᛶᛱᛳ);
            } else {
                i3 = 3;
                r1 = null;
            }
            ᲀᛱᲀᲀ r9 = r3.ᲁᛵᛵᛶ;
            ArrayList arrayList = r4.ᲈᛵᲇᛶ();
            int size = arrayList.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                if (((ᲀᛱᛸᛷ) arrayList.get(i5)).ᛶᛴᛵᲁ.equals(r9)) {
                    z = true;
                    break;
                }
                i5++;
            }
            switch (r3.ᲁᛵᲀᛵ.ᛶᛴᛵᲁ) {
                case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                    if (i4 == 4 || i4 == 5) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    break;
                case 1:
                case 2:
                    z2 = false;
                    break;
                default:
                    if (((!z && i4 == 3) || i4 == 1) && i3 == 2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    break;
            }
            if (z2) {
                if (r1 == null) {
                    throw new ᲀᲁᛱ(r15.get().getClass());
                }
                int i6 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i3);
                if (i6 == 0) {
                    z3 = false;
                    obj = new ᛵᲇᛸᲁ(r3.ᲁᛵᛵᛶ, r3.ᲁᛱᲇᛳ);
                } else {
                    if (i6 != 1) {
                        if (i3 == 1) {
                            str = "SOURCE";
                        } else if (i3 != 2) {
                            str = i3 != 3 ? "null" : "NONE";
                        } else {
                            str = "TRANSFORMED";
                        }
                        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Unknown strategy: ".concat(str));
                        return null;
                    }
                    z3 = false;
                    obj = new ᲀᛳᛷ(r4.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ, r3.ᲁᛵᛵᛶ, r3.ᲁᛱᲇᛳ, r3.ᛵᛷᛶ, r3.ᛸᛳᛶᲁ, r12, cls, r3.ᲈᛶᛱᛳ);
                }
                ᛱᛲᛳᛷ r5 = (ᛱᛲᛳᛷ) ᛱᛲᛳᛷ.ᲀᛵᛵᲁ.ᛶᛴᛵᲁ();
                r5.ᛸᛳᛱᛷ = z3;
                r5.ᲁᲈᲁᛶ = true;
                r5.ᛲᛲᛸᲈ = r15;
                ᛸᲀᲈᛷ r6 = r3.ᛷᲈᛸᲀ;
                r6.ᲁᲈᲁᛶ = obj;
                r6.ᛲᛲᛸᲈ = r1;
                r6.ᛸᛳᛱᛷ = r5;
                r15 = r5;
            }
            return this.ᲇᛲᛲᛳ.ᲀᛵᛵᲁ(r15, r22);
        } catch (Throwable th) {
            r7.ᲇᛵᲀᛷ(list);
            throw th;
        }
    }

    public final ᛳᛶᛴᲁ ᲈᛵᲇᛶ(ᛷᛵᛳᲀ r10, int i, int i2, ᛲᛷᛴᛶ r13, List list) throws ᛳᲈᲇᛶ {
        List list2 = this.ᲈᛵᲇᛶ;
        int size = list2.size();
        ᛳᛶᛴᲁ r2 = null;
        for (int i3 = 0; i3 < size; i3++) {
            ᛷᲀᲁ r4 = (ᛷᲀᲁ) list2.get(i3);
            try {
                if (r4.ᛶᛴᛵᲁ(r10.ᲇᛸᛵᛶ(), r13)) {
                    r2 = r4.ᲈᛵᲇᛶ(r10.ᲇᛸᛵᛶ(), i, i2, r13);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + r4, e);
                }
                list.add(e);
            }
            if (r2 != null) {
                break;
            }
        }
        if (r2 != null) {
            return r2;
        }
        throw new ᛳᲈᲇᛶ(this.ᲇᛸᛵᛶ, new ArrayList(list));
    }
}
