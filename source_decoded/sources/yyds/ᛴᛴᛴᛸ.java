package yyds;

import android.os.Trace;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛴᛴᛸ {
    public Object ᛲᛲᛸᲈ;
    public RandomAccess ᛴᛱᛲᛵ;
    public boolean ᛶᛴᛵᲁ;
    public Object ᛸᛲᛵᲁ;
    public Object ᲁᲈᲁᛶ;
    public Object ᲇᛲᛲᛳ;
    public Object ᲇᛸᛵᛶ;
    public boolean ᲈᛵᲇᛶ;

    public static boolean ᛲᛲᛸᲈ(ᲀᛷᲈᲁ r5, ᛴᲁᛸᛵ r6) {
        boolean z;
        if (r6 != null) {
            if (r5.ᛳᲁᲇ == 3) {
                r5.ᲇᛸᛵᛶ();
            }
            z = r5.ᛵᛸᛵᛴ.ᲇᲈᛱᛵ.ᛲᛲᛱᲀ(r6.ᛶᛴᛵᲁ);
        } else {
            z = ᲀᛷᲈᲁ.ᛶᛲᲈᲈ(r5);
        }
        ᲀᛷᲈᲁ r1 = r5.ᛸᛳᛶᲁ();
        if (z && r1 != null) {
            if (r5.ᲇᲈᛱᛵ() == 1) {
                ᲀᛷᲈᲁ.ᛶᛱᛸᛲ(r1, false, 3);
                return z;
            }
            if (r5.ᲇᲈᛱᛵ() == 2) {
                r1.ᛳᲁᲇ(false);
            }
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    public static boolean ᛴᛱᛲᛵ(ᲀᛷᲈᲁ r5, ᛴᲁᛸᛵ r6) {
        boolean z;
        ᲀᛷᲈᲁ r0 = r5.ᛶᛲᲁᲀ;
        ᲈᛷᲀᛳ r1 = r5.ᛵᛸᛵᛴ;
        if (r0 == null) {
            return false;
        }
        if (r6 == null) {
            ᲀᛴᲈᛴ r7 = r1.ᛵᛷᛶ;
            ᛴᲁᛸᛵ r2 = r7 != null ? r7.ᛸᛳᛶᲁ : null;
            if (r2 == null || r0 == null) {
                z = false;
            } else {
                z = r7.ᛶᛵᛵᛷ(r2.ᛶᛴᛵᲁ);
            }
        } else if (r0 != null) {
            z = r1.ᛵᛷᛶ.ᛶᛵᛵᛷ(r6.ᛶᛴᛵᲁ);
        } else {
            z = false;
        }
        ᲀᛷᲈᲁ r3 = r5.ᛸᛳᛶᲁ();
        if (z && r3 != null) {
            if (r3.ᛶᛲᲁᲀ == null) {
                ᲀᛷᲈᲁ.ᛶᛱᛸᛲ(r3, false, 3);
                return z;
            }
            if (r5.ᛵᛷᛶ() == 1) {
                ᲀᛷᲈᲁ.ᛴᛸᲁᛷ(r3, false, 3);
                return z;
            }
            if (r5.ᛵᛷᛶ() == 2) {
                r3.ᛶᛵ(false);
            }
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    /* JADX WARN: Code duplicated, block: B:20:0x0036 A[SYNTHETIC] */
    public static boolean ᛶᛲᲁᲀ(ᲀᛷᲈᲁ r4) {
        if (r4.ᛲᛴᲁᛷ()) {
            do {
                if (r4.ᲇᲈᛱᛵ() != 3 || r4.ᛵᛸᛵᛴ.ᲇᲈᛱᛵ.ᛲᲀᛳᛶ.ᛴᛱᛲᛵ()) {
                    r4 = r4.ᛸᛳᛶᲁ();
                    if (r4 != null) {
                    }
                } else {
                    ᲀᛷᲈᲁ r0 = r4.ᛸᛳᛶᲁ();
                    if ((r0 != null ? r0.ᛵᛸᛵᛴ.ᛸᛲᛵᲁ : 0) == 1) {
                        r4 = r4.ᛸᛳᛶᲁ();
                        if (r4 != null) {
                        }
                    }
                }
            } while (!r4.ᲀᲈᛳᲁ());
            return true;
        }
        return false;
    }

    public static boolean ᲁᛱᲇᛳ(ᲀᛷᲈᲁ r4) {
        ᲀᛴᲈᛴ r5;
        ᲀᲇᲇᲇ r6;
        ᲈᛷᲀᛳ r0 = r4.ᛵᛸᛵᛴ;
        return r4.ᲀᲈᛳᲁ() || r0.ᲇᲈᛱᛵ.ᲈᛴᛱᲇ || ᛶᛲᲁᲀ(r4) || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r4.ᛶᲈᛸ(), Boolean.TRUE) || ᲁᲈᛳᛸ(r4) || r0.ᲇᲈᛱᛵ.ᛲᲀᛳᛶ.ᛴᛱᛲᛵ() || !((r5 = r0.ᛵᛷᛶ) == null || (r6 = r5.ᛸᛴᲈᛳ) == null || !r6.ᛴᛱᛲᛵ());
    }

    public static boolean ᲁᲈᛳᛸ(ᲀᛷᲈᲁ r3) {
        ᲀᛴᲈᛴ r4;
        ᲀᲇᲇᲇ r5;
        if (r3.ᛵᛸᛵᛴ.ᲇᛸᛵᛶ) {
            return (r3.ᛵᛷᛶ() == 3 && ((r4 = r3.ᛵᛸᛵᛴ.ᛵᛷᛶ) == null || (r5 = r4.ᛸᛴᲈᛳ) == null || !r5.ᛴᛱᛲᛵ())) ? false : true;
        }
        return false;
    }

    public final void ᛲᛴᲁᛷ(int i, int i2, int i3, int i4, ᛷᛶᲈᛲ r6) {
        ᛵᲇᛵᛷ r0 = (ᛵᲇᛵᛷ) this.ᲁᲈᲁᛶ;
        r0.ᛶᛴᛵᲁ = i;
        r0.ᲈᛵᲇᛶ = i3;
        r0.ᲇᛲᛲᛳ = i2;
        r0.ᛸᛲᛵᲁ = i4;
        ((ᛳᛶᛳᛶ) this.ᛲᛲᛸᲈ).ᲈᛵᲇᛶ(r6, r0);
        r6.ᛵᛱᛲᛴ(r0.ᲇᛸᛵᛶ);
        r6.ᛵᛸᛵᛴ(r0.ᛴᛱᛲᛵ);
        r6.ᲇᛵᲀᛷ = r0.ᲁᲈᲁᛶ;
        int i5 = r0.ᛲᛲᛸᲈ;
        r6.ᛲᲁᛷᛶ = i5;
        r6.ᲇᛵᲀᛷ = i5 > 0;
    }

    public final void ᛵᛷᛶ() {
        ᲀᛷᲈᲁ r0 = (ᲀᛷᲈᲁ) this.ᲇᛲᛲᛳ;
        ᛸᲀᲈᛷ r1 = (ᛸᲀᲈᛷ) this.ᛸᛲᛵᲁ;
        if (r1.ᛳᲈᲁᛲ()) {
            if (!r0.ᲇᛵᲀᛷ()) {
                ᛶᛵᲈᛵ.ᛶᛴᛵᲁ("performMeasureAndLayout called with unattached root");
            }
            if (!r0.ᲀᲈᛳᲁ()) {
                ᛶᛵᲈᛵ.ᛶᛴᛵᲁ("performMeasureAndLayout called with unplaced root");
            }
            if (this.ᛶᛴᛵᲁ) {
                ᛶᛵᲈᛵ.ᛶᛴᛵᲁ("performMeasureAndLayout called during measure layout");
            }
            if (((ᛴᲁᛸᛵ) this.ᲁᲈᲁᛶ) != null) {
                this.ᛶᛴᛵᲁ = true;
                this.ᲈᛵᲇᛶ = false;
                try {
                    if ((((ᛱᛸᛷᛵ) ((ᛶᲀᛸᛱ) r1.ᛸᛳᛱᛷ).ᛲᛲᛸᲈ).isEmpty() || ((ᛱᛸᛷᛵ) ((ᛶᲀᛸᛱ) r1.ᲁᲈᲁᛶ).ᛲᛲᛸᲈ).isEmpty()) ? false : true) {
                        if (r0.ᛶᛲᲁᲀ != null) {
                            ᛸᛴᲈᛳ(r0, true);
                        } else {
                            ᛵᲇᛴᲇ(r0);
                        }
                    }
                    ᛸᛴᲈᛳ(r0, false);
                    this.ᛶᛴᛵᲁ = false;
                    this.ᲈᛵᲇᛶ = false;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        this.ᛶᛴᛵᲁ = false;
                        this.ᲈᛵᲇᛶ = false;
                        throw th2;
                    }
                }
            }
        }
    }

    public final void ᛵᲇᛴᲇ(ᲀᛷᲈᲁ r6) {
        ᛵᲈᛴᛳ r7 = r6.ᲈᛴᛱᲇ();
        Object[] objArr = r7.ᛴᛱᛲᛵ;
        int i = r7.ᲁᲈᲁᛶ;
        for (int i2 = 0; i2 < i; i2++) {
            ᲀᛷᲈᲁ r2 = (ᲀᛷᲈᲁ) objArr[i2];
            if (r2.ᲇᲈᛱᛵ() == 1 || r2.ᛵᛸᛵᛴ.ᲇᲈᛱᛵ.ᛲᲀᛳᛶ.ᛴᛱᛲᛵ()) {
                if (ᛷᛵᛷᛳ.ᛵᛷᛶ(r2)) {
                    ᛸᛴᲈᛳ(r2, true);
                } else {
                    ᛵᲇᛴᲇ(r2);
                }
            }
        }
    }

    public final void ᛶᛱᛳᛸ(long j) {
        ᲀᛷᲈᲁ r0 = (ᲀᛷᲈᲁ) this.ᲇᛲᛲᛳ;
        ᛴᲁᛸᛵ r1 = (ᛴᲁᛸᛵ) this.ᲁᲈᲁᛶ;
        if (r1 == null ? false : ᛴᲁᛸᛵ.ᛶᛴᛵᲁ(r1.ᛶᛴᛵᲁ, j)) {
            return;
        }
        if (this.ᛶᛴᛵᲁ) {
            ᛶᛵᲈᛵ.ᛶᛴᛵᲁ("updateRootConstraints called while measuring");
        }
        this.ᲁᲈᲁᛶ = new ᛴᲁᛸᛵ(j);
        ᲀᛷᲈᲁ r4 = r0.ᛶᛲᲁᲀ;
        ᲈᛷᲀᛳ r5 = r0.ᛵᛸᛵᛴ;
        if (r4 != null) {
            r5.ᲇᛸᛵᛶ = true;
        }
        r5.ᲇᲈᛱᛵ.ᛶᛱᛳᛸ = true;
        ((ᛸᲀᲈᛷ) this.ᛸᛲᛵᲁ).ᲇᛲᛲᛳ(r4 == null ? 3 : 1, r0);
    }

    public final void ᛶᛴᛵᲁ(ᲈᲇᛱᛵ r7, int i, ArrayList arrayList, ᲇᛳᲀᛷ r10) {
        ᛵᲇᛷᲀ r8 = r7.ᛸᛲᛵᲁ;
        ᲇᛳᲀᛷ r0 = r8.ᲇᛲᛲᛳ;
        ᲈᲇᛱᛵ r1 = r8.ᛸᛳᛱᛷ;
        ᲈᲇᛱᛵ r2 = r8.ᲁᲈᲁᛶ;
        if (r0 == null) {
            ᛱᛳᲁᲇ r3 = (ᛱᛳᲁᲇ) this.ᲇᛲᛲᛳ;
            if (r8 == r3.ᛸᛲᛵᲁ || r8 == r3.ᲇᛸᛵᛶ) {
                return;
            }
            if (r10 == null) {
                r10 = new ᲇᛳᲀᛷ();
                r10.ᛶᛴᛵᲁ = null;
                r10.ᲈᛵᲇᛶ = new ArrayList();
                r10.ᛶᛴᛵᲁ = r8;
                arrayList.add(r10);
            }
            r8.ᲇᛲᛲᛳ = r10;
            r10.ᲈᛵᲇᛶ.add(r8);
            for (ᛸᲈᛵᛷ r4 : r2.ᛷᲈᛸᲀ) {
                if (r4 instanceof ᲈᲇᛱᛵ) {
                    ᛶᛴᛵᲁ((ᲈᲇᛱᛵ) r4, i, arrayList, r10);
                }
            }
            for (ᛸᲈᛵᛷ r5 : r1.ᛷᲈᛸᲀ) {
                if (r5 instanceof ᲈᲇᛱᛵ) {
                    ᛶᛴᛵᲁ((ᲈᲇᛱᛵ) r5, i, arrayList, r10);
                }
            }
            if (i == 1 && (r8 instanceof ᛷᛵᛸᛴ)) {
                for (ᛸᲈᛵᛷ r6 : ((ᛷᛵᛸᛴ) r8).ᛷᲈᛸᲀ.ᛷᲈᛸᲀ) {
                    if (r6 instanceof ᲈᲇᛱᛵ) {
                        ᛶᛴᛵᲁ((ᲈᲇᛱᛵ) r6, i, arrayList, r10);
                    }
                }
            }
            Iterator it = r2.ᲁᲈᛳᛸ.iterator();
            while (it.hasNext()) {
                ᛶᛴᛵᲁ((ᲈᲇᛱᛵ) it.next(), i, arrayList, r10);
            }
            Iterator it2 = r1.ᲁᲈᛳᛸ.iterator();
            while (it2.hasNext()) {
                ᛶᛴᛵᲁ((ᲈᲇᛱᛵ) it2.next(), i, arrayList, r10);
            }
            if (i == 1 && (r8 instanceof ᛷᛵᛸᛴ)) {
                Iterator it3 = ((ᛷᛵᛸᛴ) r8).ᛷᲈᛸᲀ.ᲁᲈᛳᛸ.iterator();
                while (it3.hasNext()) {
                    ᛶᛴᛵᲁ((ᲈᲇᛱᛵ) it3.next(), i, arrayList, r10);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0052  */
    /* JADX WARN: Code duplicated, block: B:27:0x0054  */
    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:37:0x007c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0081  */
    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Code duplicated, block: B:42:0x008a  */
    /* JADX WARN: Code duplicated, block: B:44:0x008f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0092  */
    /* JADX WARN: Code duplicated, block: B:47:0x0098  */
    /* JADX WARN: Code duplicated, block: B:61:0x009b A[SYNTHETIC] */
    public final void ᛷᲈᛸᲀ(ᲀᛷᲈᲁ r11, boolean z) {
        ᲀᛴᲈᛴ r6;
        ᲀᲇᲇᲇ r7;
        boolean z2;
        ᲈᛷᲀᛳ r8;
        boolean z3;
        boolean z4;
        ᛸᲀᲈᛷ r9;
        boolean z5;
        boolean z6;
        ᛵᲈᛴᛳ r0 = r11.ᲈᛴᛱᲇ();
        Object[] objArr = r0.ᛴᛱᛲᛵ;
        int i = r0.ᲁᲈᲁᛶ;
        for (int i2 = 0; i2 < i; i2++) {
            ᲀᛷᲈᲁ r4 = (ᲀᛷᲈᲁ) objArr[i2];
            if (z) {
                if (r4.ᛵᛷᛶ() == 1 || ((r6 = r4.ᛵᛸᛵᛴ.ᛵᛷᛶ) != null && (r7 = r6.ᛸᛴᲈᛳ) != null && r7.ᛴᛱᛲᛵ())) {
                    z2 = ᛷᛵᛷᛳ.ᛵᛷᛶ(r4);
                    r8 = r4.ᛵᛸᛵᛴ;
                    if (z2) {
                        if (r8.ᲇᛸᛵᛶ) {
                            r9 = (ᛸᲀᲈᛷ) this.ᛸᛲᛵᲁ;
                            if (r4.ᛶᛲᲁᲀ == null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (((ᛱᛸᛷᛵ) ((ᛶᲀᛸᛱ) r9.ᲁᲈᲁᛶ).ᛲᛲᛸᲈ).contains(r4)) {
                                z6 = true;
                            } else {
                                z6 = true;
                            }
                            if (z5) {
                                ᲀᛵᛵᲁ(r4, true);
                            } else {
                                ᲀᛵᛵᲁ(r4, true);
                            }
                        } else {
                            ᲀᛵᛵᲁ(r4, true);
                        }
                    }
                    if (z) {
                        z3 = r8.ᲇᛸᛵᛶ;
                    } else {
                        z3 = r4.ᛲᛴᲁᛷ();
                    }
                    if (z3) {
                        ᲈᛶᛱᛳ(r4, z);
                    }
                    if (z) {
                        z4 = r8.ᲇᛸᛵᛶ;
                    } else {
                        z4 = r4.ᛲᛴᲁᛷ();
                    }
                    if (!z4) {
                        ᛷᲈᛸᲀ(r4, z);
                    }
                }
            } else if (r4.ᲇᲈᛱᛵ() == 1 || r4.ᛵᛸᛵᛴ.ᲇᲈᛱᛵ.ᛲᲀᛳᛶ.ᛴᛱᛲᛵ()) {
                z2 = ᛷᛵᛷᛳ.ᛵᛷᛶ(r4);
                r8 = r4.ᛵᛸᛵᛴ;
                if (z2 && !z) {
                    if (r8.ᲇᛸᛵᛶ) {
                        r9 = (ᛸᲀᲈᛷ) this.ᛸᛲᛵᲁ;
                        if (r4.ᛶᛲᲁᲀ == null) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (((ᛱᛸᛷᛵ) ((ᛶᲀᛸᛱ) r9.ᲁᲈᲁᛶ).ᛲᛲᛸᲈ).contains(r4) || ((ᛱᛸᛷᛵ) ((ᛶᲀᛸᛱ) r9.ᛲᛲᛸᲈ).ᛲᛲᛸᲈ).contains(r4)) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z5 || !z6) {
                            ᲀᛵᛵᲁ(r4, true);
                        } else {
                            ᲈᛶᛱᛳ(r4, true);
                        }
                    } else {
                        ᲀᛵᛵᲁ(r4, true);
                    }
                }
                if (z) {
                    z3 = r8.ᲇᛸᛵᛶ;
                } else {
                    z3 = r4.ᛲᛴᲁᛷ();
                }
                if (z3) {
                    ᲈᛶᛱᛳ(r4, z);
                }
                if (z) {
                    z4 = r8.ᲇᛸᛵᛶ;
                } else {
                    z4 = r4.ᛲᛴᲁᛷ();
                }
                if (!z4) {
                    ᛷᲈᛸᲀ(r4, z);
                }
            }
        }
        if (z ? r11.ᛵᛸᛵᛴ.ᲇᛸᛵᛶ : r11.ᛲᛴᲁᛷ()) {
            ᲈᛶᛱᛳ(r11, z);
        }
    }

    public final int ᛸᛲᛵᲁ(ᛱᛳᲁᲇ r18, int i) {
        ArrayList arrayList;
        long jMax;
        int i2;
        float f;
        long j;
        ArrayList arrayList2 = (ArrayList) this.ᛴᛱᛲᛵ;
        int size = arrayList2.size();
        long j2 = 0;
        int i3 = 0;
        long jMax2 = 0;
        while (i3 < size) {
            ᛵᲇᛷᲀ r9 = ((ᲇᛳᲀᛷ) arrayList2.get(i3)).ᛶᛴᛵᲁ;
            if (!(r9 instanceof ᲇᛷᛵᛳ) ? !(i != 0 ? (r9 instanceof ᛷᛵᛸᛴ) : (r9 instanceof ᛴᛵᲀᛵ)) : ((ᲇᛷᛵᛳ) r9).ᛴᛱᛲᛵ != i) {
                ᛵᲇᛷᲀ r10 = i == 0 ? r18.ᛸᛲᛵᲁ : r18.ᲇᛸᛵᛶ;
                ᲈᲇᛱᛵ r11 = r10.ᲁᲈᲁᛶ;
                ᲈᲇᛱᛵ r12 = r10.ᛸᛳᛱᛷ;
                ᲈᲇᛱᛵ r13 = r9.ᲁᲈᲁᛶ;
                ᲈᲇᛱᛵ r14 = r9.ᛸᛳᛱᛷ;
                boolean zContains = r13.ᲁᲈᛳᛸ.contains(r11);
                boolean zContains2 = r14.ᲁᲈᛳᛸ.contains(r12);
                long j3 = r9.ᲀᛵᛵᲁ();
                if (!zContains) {
                    arrayList = arrayList2;
                    i2 = i3;
                    if (zContains2) {
                        jMax = Math.max(-ᲇᛳᲀᛷ.ᛶᛴᛵᲁ(r14, r14.ᛴᛱᛲᛵ), ((long) (-r14.ᛴᛱᛲᛵ)) + j3);
                    } else {
                        jMax = (r9.ᲀᛵᛵᲁ() + ((long) r13.ᛴᛱᛲᛵ)) - ((long) r14.ᛴᛱᛲᛵ);
                    }
                } else if (zContains2) {
                    long j4 = ᲇᛳᲀᛷ.ᲈᛵᲇᛶ(r13, j2);
                    arrayList = arrayList2;
                    long j5 = ᲇᛳᲀᛷ.ᛶᛴᛵᲁ(r14, j2);
                    long j6 = j4 - j3;
                    int i4 = r14.ᛴᛱᛲᛵ;
                    i2 = i3;
                    if (j6 >= (-i4)) {
                        j6 += (long) i4;
                    }
                    long j7 = r13.ᛴᛱᛲᛵ;
                    long j8 = ((-j5) - j3) - j7;
                    if (j8 >= j7) {
                        j8 -= j7;
                    }
                    ᛷᛶᲈᛲ r4 = r9.ᲈᛵᲇᛶ;
                    if (i == 0) {
                        f = r4.ᲈᛴᛸᲀ;
                    } else if (i == 1) {
                        f = r4.ᛸᛲᛱᲀ;
                    } else {
                        r4.getClass();
                        f = -1.0f;
                    }
                    if (f > 0.0f) {
                        j = (long) ((j6 / (1.0f - f)) + (j8 / f));
                    } else {
                        j = 0;
                    }
                    float f2 = j;
                    jMax = (((long) r13.ᛴᛱᛲᛵ) + ((((long) ((f2 * f) + 0.5f)) + j3) + ((long) (((1.0f - f) * f2) + 0.5f)))) - ((long) r14.ᛴᛱᛲᛵ);
                } else {
                    arrayList = arrayList2;
                    i2 = i3;
                    jMax = Math.max(ᲇᛳᲀᛷ.ᲈᛵᲇᛶ(r13, r13.ᛴᛱᛲᛵ), ((long) r13.ᛴᛱᛲᛵ) + j3);
                }
            } else {
                arrayList = arrayList2;
                jMax = j2;
                i2 = i3;
            }
            jMax2 = Math.max(jMax2, jMax);
            i3 = i2 + 1;
            arrayList2 = arrayList;
            j2 = 0;
        }
        return (int) jMax2;
    }

    public final void ᛸᛳᛱᛷ(ᛵᲇᛷᲀ r6, int i, ArrayList arrayList) {
        ᲈᲇᛱᛵ r0 = r6.ᲁᲈᲁᛶ;
        ᲈᲇᛱᛵ r1 = r6.ᛸᛳᛱᛷ;
        for (ᛸᲈᛵᛷ r2 : r0.ᛷᲈᛸᲀ) {
            if (r2 instanceof ᲈᲇᛱᛵ) {
                ᛶᛴᛵᲁ((ᲈᲇᛱᛵ) r2, i, arrayList, null);
            } else if (r2 instanceof ᛵᲇᛷᲀ) {
                ᛶᛴᛵᲁ(((ᛵᲇᛷᲀ) r2).ᲁᲈᲁᛶ, i, arrayList, null);
            }
        }
        for (ᛸᲈᛵᛷ r3 : r1.ᛷᲈᛸᲀ) {
            if (r3 instanceof ᲈᲇᛱᛵ) {
                ᛶᛴᛵᲁ((ᲈᲇᛱᛵ) r3, i, arrayList, null);
            } else if (r3 instanceof ᛵᲇᛷᲀ) {
                ᛶᛴᛵᲁ(((ᛵᲇᛷᲀ) r3).ᛸᛳᛱᛷ, i, arrayList, null);
            }
        }
        if (i == 1) {
            for (ᛸᲈᛵᛷ r4 : ((ᛷᛵᛸᛴ) r6).ᛷᲈᛸᲀ.ᛷᲈᛸᲀ) {
                if (r4 instanceof ᲈᲇᛱᛵ) {
                    ᛶᛴᛵᲁ((ᲈᲇᛱᛵ) r4, i, arrayList, null);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    /* JADX WARN: Code duplicated, block: B:31:0x008d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0096  */
    public final void ᛸᛳᛶᲁ() {
        ᛴᛴᛴᛸ r2;
        ᛴᛵᲀᛵ r15;
        ᲇᛳᲀᛸ r16;
        for (ᛷᛶᲈᛲ r7 : ((ᛱᛳᲁᲇ) this.ᲇᛲᛲᛳ).ᛸᛸᛶᲈ) {
            if (!r7.ᛶᛴᛵᲁ) {
                int[] iArr = r7.ᛳᛶᲇᛵ;
                boolean z = false;
                int i = iArr[0];
                int i2 = iArr[1];
                int i3 = r7.ᛸᛳᛶᲁ;
                int i4 = r7.ᲁᛵᲀᛵ;
                boolean z2 = i == 2 || (i == 3 && i3 == 1);
                if (i2 == 2 || (i2 == 3 && i4 == 1)) {
                    z = true;
                }
                ᛵᛶᛱᛵ r4 = r7.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ;
                boolean z3 = r4.ᲀᛵᛵᲁ;
                ᛵᛶᛱᛵ r11 = r7.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ;
                boolean z4 = r11.ᲀᛵᛵᲁ;
                boolean z5 = z2;
                if (!z3) {
                    r2 = this;
                    if (z4 && z5) {
                        r2.ᛲᛴᲁᛷ(2, r4.ᛲᛲᛸᲈ, 1, r11.ᛲᛲᛸᲈ, r7);
                        r15 = r7.ᛸᛲᛵᲁ;
                        if (i == 3) {
                            r15.ᲇᛸᛵᛶ.ᛶᛲᲁᲀ = r7.ᛲᛴᲁᛷ();
                        } else {
                            r15.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r7.ᛲᛴᲁᛷ());
                            r7.ᛶᛴᛵᲁ = true;
                        }
                    }
                } else if (z4) {
                    r2 = this;
                    r2.ᛲᛴᲁᛷ(1, r4.ᛲᛲᛸᲈ, 1, r11.ᛲᛲᛸᲈ, r7);
                    r7.ᛶᛴᛵᲁ = true;
                } else if (z) {
                    r2 = this;
                    r2.ᛲᛴᲁᛷ(1, r4.ᛲᛲᛸᲈ, 2, r11.ᛲᛲᛸᲈ, r7);
                    ᛷᛵᛸᛴ r17 = r7.ᲇᛸᛵᛶ;
                    if (i2 == 3) {
                        r17.ᲇᛸᛵᛶ.ᛶᛲᲁᲀ = r7.ᛸᛳᛱᛷ();
                    } else {
                        r17.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r7.ᛸᛳᛱᛷ());
                        r7.ᛶᛴᛵᲁ = true;
                    }
                } else {
                    r2 = this;
                    if (z4) {
                        r2.ᛲᛴᲁᛷ(2, r4.ᛲᛲᛸᲈ, 1, r11.ᛲᛲᛸᲈ, r7);
                        r15 = r7.ᛸᛲᛵᲁ;
                        if (i == 3) {
                            r15.ᲇᛸᛵᛶ.ᛶᛲᲁᲀ = r7.ᛲᛴᲁᛷ();
                        } else {
                            r15.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r7.ᛲᛴᲁᛷ());
                            r7.ᛶᛴᛵᲁ = true;
                        }
                    }
                }
                if (r7.ᛶᛴᛵᲁ && (r16 = r7.ᲇᛸᛵᛶ.ᲁᲈᛳᛸ) != null) {
                    r16.ᛸᛲᛵᲁ(r7.ᛲᲁᛷᛶ);
                }
                this = r2;
            }
        }
    }

    public final void ᛸᛴᲈᛳ(ᲀᛷᲈᲁ r2, boolean z) {
        if (r2.ᛴᛸᲁᛷ) {
            return;
        }
        ᛴᲁᛸᛵ r1 = r2 == ((ᲀᛷᲈᲁ) this.ᲇᛲᛲᛳ) ? (ᛴᲁᛸᛵ) this.ᲁᲈᲁᛶ : null;
        if (z) {
            ᛴᛱᛲᛵ(r2, r1);
        } else {
            ᛲᛲᛸᲈ(r2, r1);
        }
    }

    public final void ᲀᛵᛵᲁ(ᲀᛷᲈᲁ r2, boolean z) {
        if (!this.ᛶᛴᛵᲁ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        if (z ? r2.ᛵᛸᛵᛴ.ᲇᛸᛵᛶ : r2.ᛲᛴᲁᛷ()) {
            ᛶᛵᲈᛵ.ᛶᛴᛵᲁ("node not yet measured");
        }
        ᛷᲈᛸᲀ(r2, z);
    }

    public final boolean ᲁᛵᲀᛵ(ᲀᛷᲈᲁ r11, boolean z) {
        boolean z2;
        ᲀᛷᲈᲁ r4;
        ᲀᛷᲈᲁ r0;
        ᲀᛷᲈᲁ r1 = (ᲀᛷᲈᲁ) this.ᲇᛲᛲᛳ;
        boolean z3 = r11.ᛴᛸᲁᛷ;
        ᲈᛷᲀᛳ r2 = r11.ᛵᛸᛵᛴ;
        if (z3 || !ᲁᛱᲇᛳ(r11)) {
            return false;
        }
        ᛴᲁᛸᛵ r5 = r11 == r1 ? (ᛴᲁᛸᛵ) this.ᲁᲈᲁᛶ : null;
        if (z) {
            z2 = r2.ᲇᛸᛵᛶ ? ᛴᛱᛲᛵ(r11, r5) : false;
            if ((z2 || r2.ᛴᛱᛲᛵ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r11.ᛶᲈᛸ(), Boolean.TRUE)) {
                if (r11.ᛳᲁᲇ == 3) {
                    r11.ᛴᛱᛲᛵ();
                }
                ᲀᛴᲈᛴ r12 = r2.ᛵᛷᛶ;
                r12.getClass();
                try {
                    r12.ᲁᲈᛳᛸ = true;
                    if (!r12.ᲇᲈᛱᛵ) {
                        ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("replace() called on item that was not placed");
                    }
                    r12.ᲀᲈᛳᲁ = false;
                    boolean z4 = r12.ᛵᲇᛴᲇ != 3;
                    r12.ᛲᛲᛱᲀ(r12.ᲁᛵᲀᛵ, r12.ᲈᛶᛱᛳ);
                    if (z4 && !r12.ᲀᲈᛳᲁ && (r0 = r12.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ.ᛸᛳᛶᲁ()) != null) {
                        r0.ᛶᛵ(false);
                    }
                    r12.ᲁᲈᛳᛸ = false;
                } catch (Throwable th) {
                    r12.ᲁᲈᛳᛸ = false;
                    throw th;
                }
            }
        } else {
            z2 = r11.ᛲᛴᲁᛷ() ? ᛲᛲᛸᲈ(r11, r5) : false;
            if (r11.ᲁᛱᲇᛳ()) {
                if (r11 != r1) {
                    ᲀᛷᲈᲁ r3 = r11.ᛸᛳᛶᲁ();
                    if (r3 != null && r3.ᲀᲈᛳᲁ() && r2.ᲇᲈᛱᛵ.ᲈᛴᛱᲇ) {
                        if (r11.ᛳᲁᲇ == 3) {
                            r11.ᛴᛱᛲᛵ();
                        }
                        ᲈᲈᛱᛵ r6 = r2.ᲇᲈᛱᛵ;
                        ᲈᛷᲀᛳ r7 = r6.ᛷᲈᛸᲀ;
                        try {
                            r6.ᲁᲈᛳᛸ = true;
                            if (!r6.ᲇᲈᛱᛵ) {
                                ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("replace called on unplaced item");
                            }
                            boolean z5 = r6.ᛸᛴᲈᛳ;
                            r6.ᲇᛴᲈᲈ(r6.ᛵᛷᛶ, r6.ᲁᛵᲀᛵ, r6.ᛸᛳᛶᲁ);
                            if (z5 && !r6.ᲁᛱᲀᲈ && (r4 = r7.ᛶᛴᛵᲁ.ᛸᛳᛶᲁ()) != null) {
                                r4.ᛳᲁᲇ(false);
                            }
                            r6.ᲁᲈᛳᛸ = false;
                        } catch (Throwable th2) {
                            try {
                                r7.ᛶᛴᛵᲁ.ᲀᛱᛶ(th2);
                                throw null;
                            } catch (Throwable th3) {
                                r6.ᲁᲈᛳᛸ = false;
                                throw th3;
                            }
                        }
                    }
                } else {
                    if (r11.ᛳᲁᲇ == 3) {
                        r11.ᛴᛱᛲᛵ();
                    }
                    ᲀᛷᲈᲁ r8 = r11.ᛸᛳᛶᲁ();
                    ᛵᲈᛸᛶ.ᛷᲈᛸᲀ(r8 != null ? ((ᛲᲁᲇᛲ) r8.ᛶᲈᛸ.ᲁᲈᲁᛶ).ᲇᲈᛱᛵ : ᛶᛱᛱᛸ.ᛸᛳᛶᲁ(r11).getPlacementScope(), r2.ᲇᲈᛱᛵ, 0, 0);
                }
                ᲇᛱᛳᛶ r9 = (ᲇᛱᛳᛶ) this.ᲇᛸᛵᛶ;
                if (r11.ᛶᛵ > 0) {
                    ((ᛵᲈᛴᛳ) r9.ᛲᛲᛸᲈ).ᲈᛵᲇᛶ(r11);
                    r11.ᲁᛳᛵᲀ = true;
                }
            }
        }
        ᲁᲈᲁᛶ();
        return z2;
    }

    public final void ᲁᲈᲁᛶ() {
        ᛵᲈᛴᛳ r7 = (ᛵᲈᛴᛳ) this.ᛲᛲᛸᲈ;
        int i = r7.ᲁᲈᲁᛶ;
        if (i != 0) {
            Object[] objArr = r7.ᛴᛱᛲᛵ;
            for (int i2 = 0; i2 < i; i2++) {
                ᛳᛳᛶᲇ r3 = (ᛳᛳᛶᲇ) objArr[i2];
                if (r3.ᛶᛴᛵᲁ.ᲇᛵᲀᛷ()) {
                    boolean z = r3.ᲈᛵᲇᛶ;
                    ᲀᛷᲈᲁ r5 = r3.ᛶᛴᛵᲁ;
                    boolean z2 = r3.ᲇᛲᛲᛳ;
                    if (z) {
                        ᲀᛷᲈᲁ.ᛴᛸᲁᛷ(r5, z2, 2);
                    } else {
                        ᲀᛷᲈᲁ.ᛶᛱᛸᛲ(r5, z2, 2);
                    }
                }
            }
            r7.ᛲᛲᛸᲈ();
        }
    }

    public final void ᲇᛲᛲᛳ() {
        ᛱᛳᲁᲇ r0 = (ᛱᛳᲁᲇ) this.ᲇᛲᛲᛳ;
        ArrayList arrayList = (ArrayList) this.ᛴᛱᛲᛵ;
        ArrayList<ᛵᲇᛷᲀ> arrayList2 = (ArrayList) this.ᲇᛸᛵᛶ;
        arrayList2.clear();
        ᛱᛳᲁᲇ r3 = (ᛱᛳᲁᲇ) this.ᛸᛲᛵᲁ;
        r3.ᛸᛲᛵᲁ.ᛴᛱᛲᛵ();
        r3.ᲇᛸᛵᛶ.ᛴᛱᛲᛵ();
        arrayList2.add(r3.ᛸᛲᛵᲁ);
        arrayList2.add(r3.ᲇᛸᛵᛶ);
        HashSet hashSet = null;
        for (ᛷᛶᲈᛲ r6 : r3.ᛸᛸᛶᲈ) {
            if (r6 instanceof ᛷᛲᛷᛸ) {
                ᛵᛷᛶᛵ r7 = new ᛵᛷᛶᛵ(r6);
                r6.ᛸᛲᛵᲁ.ᛴᛱᛲᛵ();
                r6.ᲇᛸᛵᛶ.ᛴᛱᛲᛵ();
                r7.ᛴᛱᛲᛵ = ((ᛷᛲᛷᛸ) r6).ᛷᛵᲈᛱ;
                arrayList2.add(r7);
            } else {
                if (r6.ᛸᛴᲈᛳ()) {
                    if (r6.ᲈᛵᲇᛶ == null) {
                        r6.ᲈᛵᲇᛶ = new ᲇᛷᛵᛳ(r6, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(r6.ᲈᛵᲇᛶ);
                } else {
                    arrayList2.add(r6.ᛸᛲᛵᲁ);
                }
                if (r6.ᲈᛴᛱᲇ()) {
                    if (r6.ᲇᛲᛲᛳ == null) {
                        r6.ᲇᛲᛲᛳ = new ᲇᛷᛵᛳ(r6, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(r6.ᲇᛲᛲᛳ);
                } else {
                    arrayList2.add(r6.ᲇᛸᛵᛶ);
                }
                if (r6 instanceof ᲈᛴᛷᛵ) {
                    arrayList2.add(new ᲈᲀᲇᛲ(r6));
                }
            }
        }
        if (hashSet != null) {
            arrayList2.addAll(hashSet);
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            ((ᛵᲇᛷᲀ) it.next()).ᛴᛱᛲᛵ();
        }
        for (ᛵᲇᛷᲀ r4 : arrayList2) {
            if (r4.ᲈᛵᲇᛶ != r3) {
                r4.ᛸᛲᛵᲁ();
            }
        }
        arrayList.clear();
        ᛸᛳᛱᛷ(r0.ᛸᛲᛵᲁ, 0, arrayList);
        ᛸᛳᛱᛷ(r0.ᲇᛸᛵᛶ, 1, arrayList);
        this.ᛶᛴᛵᲁ = false;
    }

    public final void ᲇᛸᛵᛶ(boolean z) {
        ᲇᛱᛳᛶ r0 = (ᲇᛱᛳᛶ) this.ᲇᛸᛵᛶ;
        ᛵᲈᛴᛳ r1 = (ᛵᲈᛴᛳ) r0.ᛲᛲᛸᲈ;
        if (z) {
            ᲀᛷᲈᲁ r2 = (ᲀᛷᲈᲁ) this.ᲇᛲᛲᛳ;
            if (r2.ᛶᛵ > 0) {
                r1.ᛲᛲᛸᲈ();
                r1.ᲈᛵᲇᛶ(r2);
                r2.ᲁᛳᛵᲀ = true;
            }
        }
        if (r1.ᲁᲈᲁᛶ != 0) {
            Trace.beginSection("Compose:onPositionedCallbacks");
            try {
                r0.ᛸᛳᛶᲁ();
            } finally {
                Trace.endSection();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v2, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v4 */
    public final boolean ᲇᲈᛱᛵ(ᛸᛳᛲᛶ r17) {
        boolean z;
        ?? r12;
        boolean z2;
        ᲀᛷᲈᲁ r7;
        boolean z3;
        boolean z4;
        ᛸᲀᲈᛷ r0 = (ᛸᲀᲈᛷ) this.ᛸᛲᛵᲁ;
        ᛶᲀᛸᛱ r2 = (ᛶᲀᛸᛱ) r0.ᲁᲈᲁᛶ;
        ᲀᛷᲈᲁ r3 = (ᲀᛷᲈᲁ) this.ᲇᛲᛲᛳ;
        if (!r3.ᲇᛵᲀᛷ()) {
            ᛶᛵᲈᛵ.ᛶᛴᛵᲁ("performMeasureAndLayout called with unattached root");
        }
        if (!r3.ᲀᲈᛳᲁ()) {
            ᛶᛵᲈᛵ.ᛶᛴᛵᲁ("performMeasureAndLayout called with unplaced root");
        }
        if (this.ᛶᛴᛵᲁ) {
            ᛶᛵᲈᛵ.ᛶᛴᛵᲁ("performMeasureAndLayout called during measure layout");
        }
        int i = 0;
        if (((ᛴᲁᛸᛵ) this.ᲁᲈᲁᛶ) != null) {
            this.ᛶᛴᛵᲁ = true;
            this.ᲈᛵᲇᛶ = true;
            try {
                if (r0.ᛳᲈᲁᛲ()) {
                    z = false;
                    while (true) {
                        ᛶᲀᛸᛱ r8 = (ᛶᲀᛸᛱ) r0.ᛸᛳᛱᛷ;
                        ᛱᛸᛷᛵ r9 = (ᛱᛸᛷᛵ) r8.ᛲᛲᛸᲈ;
                        ᛶᲀᛸᛱ r10 = (ᛶᲀᛸᛱ) r0.ᛲᛲᛸᲈ;
                        ᛱᛸᛷᛵ r11 = (ᛱᛸᛷᛵ) r10.ᛲᛲᛸᲈ;
                        if (!((ᛱᛸᛷᛵ) r2.ᛲᛲᛸᲈ).isEmpty()) {
                            r7 = (ᲀᛷᲈᲁ) ((ᛱᛸᛷᛵ) r2.ᛲᛲᛸᲈ).first();
                            r2.ᲇᲈᛷᲈ(r7);
                            z3 = r7.ᛶᛲᲁᲀ != null;
                            z2 = false;
                        } else if (!r11.isEmpty()) {
                            r7 = (ᲀᛷᲈᲁ) r11.first();
                            r10.ᲇᲈᛷᲈ(r7);
                            z3 = r7.ᛶᛲᲁᲀ != null;
                            z2 = true;
                        } else {
                            if (r9.isEmpty()) {
                                break;
                            }
                            ᲀᛷᲈᲁ r13 = (ᲀᛷᲈᲁ) r9.first();
                            r8.ᲇᲈᛷᲈ(r13);
                            z2 = true;
                            r7 = r13;
                            z3 = false;
                        }
                        if (z2) {
                            z4 = ᲁᛵᲀᛵ(r7, z3);
                        } else {
                            z4 = ᲈᛶᛱᛳ(r7, z3);
                            if (r7.ᛵᛸᛵᛴ.ᛴᛱᛲᛵ) {
                                r0.ᲇᛲᛲᛳ(2, r7);
                            }
                            if (r7.ᲁᛱᲇᛳ()) {
                                r0.ᲇᛲᛲᛳ(4, r7);
                            }
                        }
                        if (r7 == r3 && z4) {
                            z = true;
                        }
                    }
                    if (r17 != null) {
                        r17.ᲈᛵᲇᛶ();
                    }
                } else {
                    z = false;
                }
                this.ᛶᛴᛵᲁ = false;
                this.ᲈᛵᲇᛶ = false;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    this.ᛶᛴᛵᲁ = false;
                    this.ᲈᛵᲇᛶ = false;
                    throw th2;
                }
            }
        } else {
            z = false;
        }
        ᛵᲈᛴᛳ r1 = (ᛵᲈᛴᛳ) this.ᛴᛱᛲᛵ;
        Object[] objArr = r1.ᛴᛱᛲᛵ;
        int i2 = r1.ᲁᲈᲁᛶ;
        int i3 = 0;
        while (i3 < i2) {
            ᛶᛸᲁᛳ r14 = ((ᲀᛷᲈᲁ) objArr[i3]).ᛶᲈᛸ;
            ᛲᲁᲇᛲ r15 = (ᛲᲁᲇᛲ) r14.ᲁᲈᲁᛶ;
            boolean z5 = ᛵᛵᲁᲇ.ᛴᛱᛲᛵ(4194304);
            ᲁᛱᛵᲁ r16 = r15.ᲀᛱᛶ;
            if (z5 || (r16 = r16.ᲀᛵᛵᲁ) != null) {
                ᛱᲇᛶᛲ r18 = ᛴᛶᛴᲀ.ᛳᲁᲇ;
                ᲁᛱᛵᲁ r19 = r15.ᛴᲀᛵᲈ(z5);
                while (r19 != null && (r19.ᛸᛳᛱᛷ & 4194304) != 0) {
                    if ((r19.ᲁᲈᲁᛶ & 4194304) != 0) {
                        ?? r110 = r19;
                        ?? r111 = 0;
                        while (r110 != 0) {
                            if (r110 instanceof ᛶᛴᛷᛳ) {
                                ((ᛶᛴᛷᛳ) r110).ᲈᛴᛱᲇ((ᛲᲁᲇᛲ) r14.ᲁᲈᲁᛶ);
                            } else {
                                if ((r110.ᲁᲈᲁᛶ & 4194304) != 0 && (r110 instanceof ᛵᛶᛴ)) {
                                    ᲁᛱᛵᲁ r112 = ((ᛵᛶᛴ) r110).ᛵᲇᛴᲇ;
                                    int i4 = i;
                                    r12 = r110;
                                    r111 = r111;
                                    while (r112 != null) {
                                        if ((r112.ᲁᲈᲁᛶ & 4194304) != 0) {
                                            i4++;
                                            r111 = r111;
                                            if (i4 == 1) {
                                                r12 = r112;
                                            } else {
                                                if (r111 == 0) {
                                                    r111 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                                }
                                                if (r12 != 0) {
                                                    r111.ᲈᛵᲇᛶ(r12);
                                                    r12 = 0;
                                                }
                                                r111.ᲈᛵᲇᛶ(r112);
                                            }
                                        }
                                        r112 = r112.ᛷᲈᛸᲀ;
                                        r12 = r12;
                                        r111 = r111;
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                i = 0;
                                r110 = r12;
                                r111 = r111;
                            }
                            r12 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r111);
                            i = 0;
                            r110 = r12;
                            r111 = r111;
                        }
                    }
                    if (r19 == r16) {
                        break;
                    }
                    r19 = r19.ᛷᲈᛸᲀ;
                    i = 0;
                }
            }
            i3++;
            i = 0;
        }
        r1.ᛲᛲᛸᲈ();
        return z;
    }

    public final boolean ᲈᛴᛱᲇ(ᲀᛷᲈᲁ r6, boolean z) {
        int i = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(r6.ᛵᛸᛵᛴ.ᛸᛲᛵᲁ);
        if (i != 0 && i != 1) {
            if (i == 2 || i == 3) {
                ((ᛵᲈᛴᛳ) this.ᛲᛲᛸᲈ).ᲈᛵᲇᛶ(new ᛳᛳᛶᲇ(r6, false, z));
            } else {
                if (i != 4) {
                    ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                    return false;
                }
                if (!r6.ᛲᛴᲁᛷ() || z) {
                    r6.ᛵᛸᛵᛴ.ᲇᲈᛱᛵ.ᛶᛱᛳᛸ = true;
                    if (!r6.ᛴᛸᲁᛷ && (r6.ᲀᲈᛳᲁ() || ᛶᛲᲁᲀ(r6))) {
                        ᲀᛷᲈᲁ r7 = r6.ᛸᛳᛶᲁ();
                        if (r7 == null || !r7.ᛲᛴᲁᛷ()) {
                            ((ᛸᲀᲈᛷ) this.ᛸᛲᛵᲁ).ᲇᛲᛲᛳ(3, r6);
                        }
                        if (!this.ᲈᛵᲇᛶ) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01be  */
    /* JADX WARN: Code duplicated, block: B:111:0x0209  */
    /* JADX WARN: Code duplicated, block: B:116:0x0243  */
    /* JADX WARN: Code duplicated, block: B:138:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:141:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:143:0x030d  */
    /* JADX WARN: Code duplicated, block: B:149:0x02df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:0x02dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:0x02df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x01a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x01ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x020c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x024e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x0278 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x0272 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x023b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x0205 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x0202 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x01e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x0192 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x0160 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x012c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x010d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x000a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:92:0x0197  */
    /* JADX WARN: Code duplicated, block: B:93:0x0199 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:96:0x01a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b1  */
    public final void ᲈᛵᲇᛶ(ᛱᛳᲁᲇ r25) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        float f;
        int i15;
        int i16;
        int i17;
        ArrayList<ᛷᛶᲈᛲ> arrayList = r25.ᛸᛸᛶᲈ;
        int[] iArr = r25.ᛳᛶᲇᛵ;
        for (ᛷᛶᲈᛲ r9 : arrayList) {
            int[] iArr2 = r9.ᛳᛶᲇᛵ;
            ᲀᲁᛷᲁ[] r4 = r9.ᛴᛸᲁᛷ;
            ᲀᲁᛷᲁ r5 = r9.ᛵᛱᛲᛴ;
            ᲀᲁᛷᲁ r6 = r9.ᲁᛱᲀᲈ;
            ᲀᲁᛷᲁ r7 = r9.ᛷᲀᛴᛱ;
            ᲀᲁᛷᲁ r8 = r9.ᛵᛸᛵᛴ;
            int i18 = iArr2[0];
            int i19 = iArr2[1];
            if (r9.ᲇᛴᲈᲈ == 8) {
                r9.ᛶᛴᛵᲁ = true;
            } else {
                float f2 = r9.ᲈᛴᛱᲇ;
                if (f2 < 1.0f && i18 == 3) {
                    r9.ᛸᛳᛶᲁ = 2;
                }
                float f3 = r9.ᛳᲈᲁᛲ;
                if (f3 < 1.0f && i19 == 3) {
                    r9.ᲁᛵᲀᛵ = 2;
                }
                if (r9.ᛳᛱᲈᛳ > 0.0f) {
                    if (i18 == 3) {
                        if (i19 != 2) {
                            i17 = 1;
                            if (i19 == 1) {
                            }
                        }
                        r9.ᛸᛳᛶᲁ = 3;
                    } else {
                        i17 = 1;
                    }
                    if (i19 == 3 && (i18 == 2 || i18 == i17)) {
                        r9.ᲁᛵᲀᛵ = 3;
                    } else if (i18 == 3 && i19 == 3) {
                        if (r9.ᛸᛳᛶᲁ == 0) {
                            r9.ᛸᛳᛶᲁ = 3;
                        }
                        if (r9.ᲁᛵᲀᛵ == 0) {
                            r9.ᲁᛵᲀᛵ = 3;
                        }
                    }
                }
                if (i18 == 3 && r9.ᛸᛳᛶᲁ == 1 && (r8.ᛴᛱᛲᛵ == null || r7.ᛴᛱᛲᛵ == null)) {
                    i18 = 2;
                }
                if (i19 == 3 && r9.ᲁᛵᲀᛵ == 1 && (r6.ᛴᛱᛲᛵ == null || r5.ᛴᛱᛲᛵ == null)) {
                    i19 = 2;
                }
                ᛴᛵᲀᛵ r12 = r9.ᛸᛲᛵᲁ;
                r12.ᛸᛲᛵᲁ = i18;
                int i20 = r9.ᛸᛳᛶᲁ;
                r12.ᛶᛴᛵᲁ = i20;
                ᛷᛵᛸᛴ r13 = r9.ᲇᛸᛵᛶ;
                r13.ᛸᛲᛵᲁ = i19;
                int i21 = r9.ᲁᛵᲀᛵ;
                r13.ᛶᛴᛵᲁ = i21;
                if (i18 == 4 || i18 == 1) {
                    if (i19 == 4) {
                        if (i19 != 1) {
                            i6 = 2;
                            if (i19 != 2) {
                                if (i18 != 3) {
                                    i7 = i19;
                                    i8 = 1;
                                } else if (i19 == i6 && i19 != 1) {
                                    i7 = i19;
                                    i9 = 3;
                                    i8 = 1;
                                    if (i7 == i9) {
                                        if (i18 == i6 && i18 != i8) {
                                            i13 = i9;
                                            i10 = i7;
                                            i11 = i6;
                                        } else if (i21 == i9) {
                                            if (i18 == i6) {
                                                ᛲᛴᲁᛷ(i6, 0, i6, 0, r9);
                                            }
                                            int i22 = r9.ᛲᛴᲁᛷ();
                                            f = r9.ᛳᛱᲈᛳ;
                                            if (r9.ᛷᲀᛸᛶ == -1) {
                                                f = 1.0f / f;
                                            }
                                            ᛲᛴᲁᛷ(i8, i22, i8, (int) ((i22 * f) + 0.5f), r9);
                                            r9.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛲᛴᲁᛷ());
                                            r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛸᛳᛱᛷ());
                                            r9.ᛶᛴᛵᲁ = true;
                                        } else {
                                            i10 = i7;
                                            i11 = i6;
                                            if (i21 == 1) {
                                                ᛲᛴᲁᛷ(i18, 0, i11, 0, r9);
                                                r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛶᛲᲁᲀ = r9.ᛸᛳᛱᛷ();
                                            } else if (i21 == 2) {
                                                i14 = iArr[1];
                                                if (i14 != i8 || i14 == 4) {
                                                    ᛲᛴᲁᛷ(i18, r9.ᛲᛴᲁᛷ(), i8, (int) ((f3 * r25.ᛸᛳᛱᛷ()) + 0.5f), r9);
                                                    r9.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛲᛴᲁᛷ());
                                                    r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛸᛳᛱᛷ());
                                                    r9.ᛶᛴᛵᲁ = true;
                                                } else {
                                                    i13 = 3;
                                                }
                                            } else if (r4[2].ᛴᛱᛲᛵ != null || r4[3].ᛴᛱᛲᛵ == null) {
                                                ᛲᛴᲁᛷ(i11, 0, i10, 0, r9);
                                                r9.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛲᛴᲁᛷ());
                                                r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛸᛳᛱᛷ());
                                                r9.ᛶᛴᛵᲁ = true;
                                            } else {
                                                i13 = 3;
                                            }
                                        }
                                        i12 = 1;
                                    } else {
                                        i10 = i7;
                                        i11 = i6;
                                        i12 = 1;
                                        i13 = 3;
                                    }
                                    if (i18 != i13 && i10 == i13) {
                                        if (i20 == i12 || i21 == i12) {
                                            ᛲᛴᲁᛷ(i11, 0, i11, 0, r9);
                                            r9.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛶᛲᲁᲀ = r9.ᛲᛴᲁᛷ();
                                            r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛶᛲᲁᲀ = r9.ᛸᛳᛱᛷ();
                                        } else if (i21 == 2 && i20 == 2 && iArr[0] == i8 && iArr[i12] == i8) {
                                            ᛲᛴᲁᛷ(i8, (int) ((f2 * r25.ᛲᛴᲁᛷ()) + 0.5f), i8, (int) ((f3 * r25.ᛸᛳᛱᛷ()) + 0.5f), r9);
                                            r9.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛲᛴᲁᛷ());
                                            r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛸᛳᛱᛷ());
                                            r9.ᛶᛴᛵᲁ = true;
                                        }
                                    }
                                } else if (i20 == 3) {
                                    if (i19 == i6) {
                                        ᛲᛴᲁᛷ(i6, 0, i6, 0, r9);
                                    }
                                    int i23 = r9.ᛸᛳᛱᛷ();
                                    ᛲᛴᲁᛷ(1, (int) ((i23 * r9.ᛳᛱᲈᛳ) + 0.5f), 1, i23, r9);
                                    r9.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛲᛴᲁᛷ());
                                    r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛸᛳᛱᛷ());
                                    r9.ᛶᛴᛵᲁ = true;
                                } else {
                                    i15 = i6;
                                    i8 = 1;
                                    if (i20 == 1) {
                                        ᛲᛴᲁᛷ(i15, 0, i19, 0, r9);
                                        r9.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛶᛲᲁᲀ = r9.ᛲᛴᲁᛷ();
                                    } else {
                                        i6 = i15;
                                        i7 = i19;
                                        if (i20 == 2) {
                                            i16 = iArr[0];
                                            if (i16 != 1 || i16 == 4) {
                                                ᛲᛴᲁᛷ(1, (int) ((f2 * r25.ᛲᛴᲁᛷ()) + 0.5f), i7, r9.ᛸᛳᛱᛷ(), r9);
                                                r9.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛲᛴᲁᛷ());
                                                r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛸᛳᛱᛷ());
                                                r9.ᛶᛴᛵᲁ = true;
                                            }
                                        } else if (r4[0].ᛴᛱᛲᛵ != null || r4[1].ᛴᛱᛲᛵ == null) {
                                            ᛲᛴᲁᛷ(i6, 0, i7, 0, r9);
                                            r9.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛲᛴᲁᛷ());
                                            r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛸᛳᛱᛷ());
                                            r9.ᛶᛴᛵᲁ = true;
                                        }
                                    }
                                }
                                i9 = 3;
                                if (i7 == i9) {
                                    i10 = i7;
                                    i11 = i6;
                                    i12 = 1;
                                    i13 = 3;
                                } else if (i18 == i6) {
                                    if (i21 == i9) {
                                        if (i18 == i6) {
                                            ᛲᛴᲁᛷ(i6, 0, i6, 0, r9);
                                        }
                                        int i24 = r9.ᛲᛴᲁᛷ();
                                        f = r9.ᛳᛱᲈᛳ;
                                        if (r9.ᛷᲀᛸᛶ == -1) {
                                            f = 1.0f / f;
                                        }
                                        ᛲᛴᲁᛷ(i8, i24, i8, (int) ((i24 * f) + 0.5f), r9);
                                        r9.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛲᛴᲁᛷ());
                                        r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛸᛳᛱᛷ());
                                        r9.ᛶᛴᛵᲁ = true;
                                    } else {
                                        i10 = i7;
                                        i11 = i6;
                                        if (i21 == 1) {
                                            ᛲᛴᲁᛷ(i18, 0, i11, 0, r9);
                                            r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛶᛲᲁᲀ = r9.ᛸᛳᛱᛷ();
                                        } else if (i21 == 2) {
                                            i14 = iArr[1];
                                            if (i14 != i8) {
                                            }
                                            ᛲᛴᲁᛷ(i18, r9.ᛲᛴᲁᛷ(), i8, (int) ((f3 * r25.ᛸᛳᛱᛷ()) + 0.5f), r9);
                                            r9.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛲᛴᲁᛷ());
                                            r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛸᛳᛱᛷ());
                                            r9.ᛶᛴᛵᲁ = true;
                                        } else {
                                            if (r4[2].ᛴᛱᛲᛵ != null) {
                                            }
                                            ᛲᛴᲁᛷ(i11, 0, i10, 0, r9);
                                            r9.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛲᛴᲁᛷ());
                                            r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛸᛳᛱᛷ());
                                            r9.ᛶᛴᛵᲁ = true;
                                        }
                                    }
                                } else if (i21 == i9) {
                                    if (i18 == i6) {
                                        ᛲᛴᲁᛷ(i6, 0, i6, 0, r9);
                                    }
                                    int i25 = r9.ᛲᛴᲁᛷ();
                                    f = r9.ᛳᛱᲈᛳ;
                                    if (r9.ᛷᲀᛸᛶ == -1) {
                                        f = 1.0f / f;
                                    }
                                    ᛲᛴᲁᛷ(i8, i25, i8, (int) ((i25 * f) + 0.5f), r9);
                                    r9.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛲᛴᲁᛷ());
                                    r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛸᛳᛱᛷ());
                                    r9.ᛶᛴᛵᲁ = true;
                                } else {
                                    i10 = i7;
                                    i11 = i6;
                                    if (i21 == 1) {
                                        ᛲᛴᲁᛷ(i18, 0, i11, 0, r9);
                                        r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛶᛲᲁᲀ = r9.ᛸᛳᛱᛷ();
                                    } else if (i21 == 2) {
                                        i14 = iArr[1];
                                        if (i14 != i8) {
                                        }
                                        ᛲᛴᲁᛷ(i18, r9.ᛲᛴᲁᛷ(), i8, (int) ((f3 * r25.ᛸᛳᛱᛷ()) + 0.5f), r9);
                                        r9.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛲᛴᲁᛷ());
                                        r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛸᛳᛱᛷ());
                                        r9.ᛶᛴᛵᲁ = true;
                                    } else {
                                        if (r4[2].ᛴᛱᛲᛵ != null) {
                                        }
                                        ᛲᛴᲁᛷ(i11, 0, i10, 0, r9);
                                        r9.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛲᛴᲁᛷ());
                                        r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛸᛳᛱᛷ());
                                        r9.ᛶᛴᛵᲁ = true;
                                    }
                                }
                                if (i18 != i13) {
                                }
                            }
                        } else {
                            i = 1;
                        }
                        i2 = r9.ᛲᛴᲁᛷ();
                        if (i18 == 4) {
                            i2 = (r25.ᛲᛴᲁᛷ() - r8.ᛲᛲᛸᲈ) - r7.ᛲᛲᛸᲈ;
                            i18 = i;
                        }
                        i3 = r9.ᛸᛳᛱᛷ();
                        if (i19 == 4) {
                            i4 = (r25.ᛸᛳᛱᛷ() - r6.ᛲᛲᛸᲈ) - r5.ᛲᛲᛸᲈ;
                            i5 = i;
                        } else {
                            i4 = i3;
                            i5 = i19;
                        }
                        ᛲᛴᲁᛷ(i18, i2, i5, i4, r9);
                        r9.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛲᛴᲁᛷ());
                        r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛸᛳᛱᛷ());
                        r9.ᛶᛴᛵᲁ = true;
                    }
                    i = 1;
                    i2 = r9.ᛲᛴᲁᛷ();
                    if (i18 == 4) {
                        i2 = (r25.ᛲᛴᲁᛷ() - r8.ᛲᛲᛸᲈ) - r7.ᛲᛲᛸᲈ;
                        i18 = i;
                    }
                    i3 = r9.ᛸᛳᛱᛷ();
                    if (i19 == 4) {
                        i4 = (r25.ᛸᛳᛱᛷ() - r6.ᛲᛲᛸᲈ) - r5.ᛲᛲᛸᲈ;
                        i5 = i;
                    } else {
                        i4 = i3;
                        i5 = i19;
                    }
                    ᛲᛴᲁᛷ(i18, i2, i5, i4, r9);
                    r9.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛲᛴᲁᛷ());
                    r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛸᛳᛱᛷ());
                    r9.ᛶᛴᛵᲁ = true;
                } else {
                    i6 = 2;
                    if (i18 == 2) {
                        if (i19 == 4) {
                            if (i19 != 1) {
                                i6 = 2;
                                if (i19 != 2) {
                                }
                            } else {
                                i = 1;
                            }
                            i2 = r9.ᛲᛴᲁᛷ();
                            if (i18 == 4) {
                                i2 = (r25.ᛲᛴᲁᛷ() - r8.ᛲᛲᛸᲈ) - r7.ᛲᛲᛸᲈ;
                                i18 = i;
                            }
                            i3 = r9.ᛸᛳᛱᛷ();
                            if (i19 == 4) {
                                i4 = (r25.ᛸᛳᛱᛷ() - r6.ᛲᛲᛸᲈ) - r5.ᛲᛲᛸᲈ;
                                i5 = i;
                            } else {
                                i4 = i3;
                                i5 = i19;
                            }
                            ᛲᛴᲁᛷ(i18, i2, i5, i4, r9);
                            r9.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛲᛴᲁᛷ());
                            r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛸᛳᛱᛷ());
                            r9.ᛶᛴᛵᲁ = true;
                        }
                        i = 1;
                        i2 = r9.ᛲᛴᲁᛷ();
                        if (i18 == 4) {
                            i2 = (r25.ᛲᛴᲁᛷ() - r8.ᛲᛲᛸᲈ) - r7.ᛲᛲᛸᲈ;
                            i18 = i;
                        }
                        i3 = r9.ᛸᛳᛱᛷ();
                        if (i19 == 4) {
                            i4 = (r25.ᛸᛳᛱᛷ() - r6.ᛲᛲᛸᲈ) - r5.ᛲᛲᛸᲈ;
                            i5 = i;
                        } else {
                            i4 = i3;
                            i5 = i19;
                        }
                        ᛲᛴᲁᛷ(i18, i2, i5, i4, r9);
                        r9.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛲᛴᲁᛷ());
                        r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛸᛳᛱᛷ());
                        r9.ᛶᛴᛵᲁ = true;
                    }
                    if (i18 != 3) {
                        if (i19 == i6) {
                        }
                        if (i20 == 3) {
                            if (i19 == i6) {
                                ᛲᛴᲁᛷ(i6, 0, i6, 0, r9);
                            }
                            int i26 = r9.ᛸᛳᛱᛷ();
                            ᛲᛴᲁᛷ(1, (int) ((i26 * r9.ᛳᛱᲈᛳ) + 0.5f), 1, i26, r9);
                            r9.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛲᛴᲁᛷ());
                            r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛸᛳᛱᛷ());
                            r9.ᛶᛴᛵᲁ = true;
                        } else {
                            i15 = i6;
                            i8 = 1;
                            if (i20 == 1) {
                                ᛲᛴᲁᛷ(i15, 0, i19, 0, r9);
                                r9.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛶᛲᲁᲀ = r9.ᛲᛴᲁᛷ();
                            } else {
                                i6 = i15;
                                i7 = i19;
                                if (i20 == 2) {
                                    i16 = iArr[0];
                                    if (i16 != 1) {
                                    }
                                    ᛲᛴᲁᛷ(1, (int) ((f2 * r25.ᛲᛴᲁᛷ()) + 0.5f), i7, r9.ᛸᛳᛱᛷ(), r9);
                                    r9.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛲᛴᲁᛷ());
                                    r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛸᛳᛱᛷ());
                                    r9.ᛶᛴᛵᲁ = true;
                                } else {
                                    if (r4[0].ᛴᛱᛲᛵ != null) {
                                    }
                                    ᛲᛴᲁᛷ(i6, 0, i7, 0, r9);
                                    r9.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛲᛴᲁᛷ());
                                    r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛸᛳᛱᛷ());
                                    r9.ᛶᛴᛵᲁ = true;
                                }
                            }
                        }
                    } else {
                        i7 = i19;
                        i8 = 1;
                    }
                    i9 = 3;
                    if (i7 == i9) {
                        i10 = i7;
                        i11 = i6;
                        i12 = 1;
                        i13 = 3;
                    } else if (i18 == i6) {
                        if (i21 == i9) {
                            if (i18 == i6) {
                                ᛲᛴᲁᛷ(i6, 0, i6, 0, r9);
                            }
                            int i27 = r9.ᛲᛴᲁᛷ();
                            f = r9.ᛳᛱᲈᛳ;
                            if (r9.ᛷᲀᛸᛶ == -1) {
                                f = 1.0f / f;
                            }
                            ᛲᛴᲁᛷ(i8, i27, i8, (int) ((i27 * f) + 0.5f), r9);
                            r9.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛲᛴᲁᛷ());
                            r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛸᛳᛱᛷ());
                            r9.ᛶᛴᛵᲁ = true;
                        } else {
                            i10 = i7;
                            i11 = i6;
                            if (i21 == 1) {
                                ᛲᛴᲁᛷ(i18, 0, i11, 0, r9);
                                r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛶᛲᲁᲀ = r9.ᛸᛳᛱᛷ();
                            } else if (i21 == 2) {
                                i14 = iArr[1];
                                if (i14 != i8) {
                                }
                                ᛲᛴᲁᛷ(i18, r9.ᛲᛴᲁᛷ(), i8, (int) ((f3 * r25.ᛸᛳᛱᛷ()) + 0.5f), r9);
                                r9.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛲᛴᲁᛷ());
                                r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛸᛳᛱᛷ());
                                r9.ᛶᛴᛵᲁ = true;
                            } else {
                                if (r4[2].ᛴᛱᛲᛵ != null) {
                                }
                                ᛲᛴᲁᛷ(i11, 0, i10, 0, r9);
                                r9.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛲᛴᲁᛷ());
                                r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛸᛳᛱᛷ());
                                r9.ᛶᛴᛵᲁ = true;
                            }
                        }
                    } else if (i21 == i9) {
                        if (i18 == i6) {
                            ᛲᛴᲁᛷ(i6, 0, i6, 0, r9);
                        }
                        int i28 = r9.ᛲᛴᲁᛷ();
                        f = r9.ᛳᛱᲈᛳ;
                        if (r9.ᛷᲀᛸᛶ == -1) {
                            f = 1.0f / f;
                        }
                        ᛲᛴᲁᛷ(i8, i28, i8, (int) ((i28 * f) + 0.5f), r9);
                        r9.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛲᛴᲁᛷ());
                        r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛸᛳᛱᛷ());
                        r9.ᛶᛴᛵᲁ = true;
                    } else {
                        i10 = i7;
                        i11 = i6;
                        if (i21 == 1) {
                            ᛲᛴᲁᛷ(i18, 0, i11, 0, r9);
                            r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛶᛲᲁᲀ = r9.ᛸᛳᛱᛷ();
                        } else if (i21 == 2) {
                            i14 = iArr[1];
                            if (i14 != i8) {
                            }
                            ᛲᛴᲁᛷ(i18, r9.ᛲᛴᲁᛷ(), i8, (int) ((f3 * r25.ᛸᛳᛱᛷ()) + 0.5f), r9);
                            r9.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛲᛴᲁᛷ());
                            r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛸᛳᛱᛷ());
                            r9.ᛶᛴᛵᲁ = true;
                        } else {
                            if (r4[2].ᛴᛱᛲᛵ != null) {
                            }
                            ᛲᛴᲁᛷ(i11, 0, i10, 0, r9);
                            r9.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛲᛴᲁᛷ());
                            r9.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r9.ᛸᛳᛱᛷ());
                            r9.ᛶᛴᛵᲁ = true;
                        }
                    }
                    if (i18 != i13) {
                    }
                }
            }
        }
    }

    public final boolean ᲈᛶᛱᛳ(ᲀᛷᲈᲁ r3, boolean z) {
        boolean z2 = false;
        if (!r3.ᛴᛸᲁᛷ && ᲁᛱᲇᛳ(r3)) {
            ᛴᲁᛸᛵ r0 = r3 == ((ᲀᛷᲈᲁ) this.ᲇᛲᛲᛳ) ? (ᛴᲁᛸᛵ) this.ᲁᲈᲁᛶ : null;
            if (z) {
                if (r3.ᛵᛸᛵᛴ.ᲇᛸᛵᛶ) {
                    z2 = ᛴᛱᛲᛵ(r3, r0);
                }
            } else if (r3.ᛲᛴᲁᛷ()) {
                z2 = ᛲᛲᛸᲈ(r3, r0);
            }
            ᲁᲈᲁᛶ();
        }
        return z2;
    }
}
