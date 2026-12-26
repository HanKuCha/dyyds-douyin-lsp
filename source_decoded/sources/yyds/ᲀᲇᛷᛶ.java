package yyds;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲇᛷᛶ {
    public ᲀᲈᛳᛸ ᛲᛲᛸᲈ;
    public final ArrayList ᛴᛱᛲᛵ;
    public ᛸᲀᲈᛷ ᛶᛴᛵᲁ;
    public boolean ᛸᛲᛵᲁ;
    public final ᛶᛵᲇᛴ ᲁᲈᲁᛶ;
    public int ᲇᛲᛲᛳ;
    public boolean ᲇᛸᛵᛶ;
    public final ᲁᲀᛵᲀ ᲈᛵᲇᛶ;

    public ᲀᲇᛷᛶ(ᛴᛶᛲᛲ r3) {
        new AtomicReference(null);
        this.ᛶᛴᛵᲁ = new ᛸᲀᲈᛷ((byte) 19);
        ᲁᲀᛵᲀ r0 = new ᲁᲀᛵᲀ();
        r0.ᛴᛱᛲᛵ = new WeakReference(r3);
        this.ᲈᛵᲇᛶ = r0;
        this.ᛴᛱᛲᛵ = new ArrayList();
        ᲀᲈᛳᛸ r4 = ᲀᲈᛳᛸ.ᛲᛲᛸᲈ;
        this.ᛲᛲᛸᲈ = r4;
        this.ᲁᲈᲁᛶ = ᲀᛷᛷᛱ.ᲇᛸᛵᛶ(r4);
    }

    public final void ᛲᛲᛸᲈ(ᲀᲈᛳᛸ r2) {
        ᲇᛲᛲᛳ("setCurrentState");
        ᲇᛸᛵᛶ(r2);
    }

    public final void ᛴᛱᛲᛵ(ᛷᛵᲇᛶ r3) {
        ᲇᛲᛲᛳ("removeObserver");
        ᛸᲀᲈᛷ r2 = this.ᛶᛴᛵᲁ;
        ᛷᛴᛲᲈ r4 = (ᛷᛴᛲᲈ) ((ᛴᲀᛶᛷ) r2.ᲁᲈᲁᛶ).ᲀᛵᛵᲁ(r3);
        if (r4 == null) {
            return;
        }
        ᛷᛴᛲᲈ r0 = r4.ᛸᛳᛱᛷ;
        ᛷᛴᛲᲈ r1 = r4.ᲁᲈᲁᛶ;
        if (r0 == null) {
            r2.ᛲᛲᛸᲈ = r1;
        } else {
            r0.ᲁᲈᲁᛶ = r1;
        }
        ᛷᛴᛲᲈ r5 = r4.ᲁᲈᲁᛶ;
        if (r5 == null) {
            r2.ᛸᛳᛱᛷ = r0;
        } else {
            r5.ᛸᛳᛱᛷ = r0;
        }
        r4.ᲀᛵᛵᲁ = true;
    }

    public final void ᛶᛴᛵᲁ(ᛷᛵᲇᛶ r11) {
        ᲇᲇᛲᛸ r1;
        ᲁᛶᲁᛳ r2;
        ᛴᛶᛲᛲ r3;
        ᛶᛴᛳᛲ r4;
        ᲇᛲᛲᛳ("addObserver");
        ᲀᲈᛳᛸ r0 = this.ᛲᛲᛸᲈ;
        ᲀᲈᛳᛸ r5 = ᲀᲈᛳᛸ.ᛴᛱᛲᛵ;
        if (r0 != r5) {
            r5 = ᲀᲈᛳᛸ.ᛲᛲᛸᲈ;
        }
        ᲁᛶᲁᛳ r6 = new ᲁᛶᲁᛳ();
        r6.ᛶᛴᛵᲁ = r5;
        HashMap map = ᛶᲇ.ᛶᛴᛵᲁ;
        boolean z = r11 instanceof ᲇᲇᛲᛸ;
        boolean z2 = r11 instanceof ᛴᛵᛷᛸ;
        byte b = 2;
        Object obj = null;
        byte b2 = 0;
        if (z && z2) {
            r1 = new ᛳᛸᛳ((ᛴᛵᛷᛸ) r11, (ᲇᲇᛲᛸ) r11, b2);
        } else if (z2) {
            r1 = new ᛳᛸᛳ((ᛴᛵᛷᛸ) r11, obj, b2);
        } else if (z) {
            r1 = (ᲇᲇᛲᛸ) r11;
        } else {
            Class<?> cls = r11.getClass();
            if (ᛶᲇ.ᲈᛵᲇᛶ(cls) == 2) {
                List list = (List) ᛶᲇ.ᲈᛵᲇᛶ.get(cls);
                if (list.size() == 1) {
                    ᛶᲇ.ᛶᛴᛵᲁ((Constructor) list.get(0), r11);
                    r1 = new ᛴᛶᛶᛷ();
                } else {
                    int size = list.size();
                    ᛵᛲᲁᲁ[] r7 = new ᛵᛲᲁᲁ[size];
                    for (int i = 0; i < size; i++) {
                        ᛶᲇ.ᛶᛴᛵᲁ((Constructor) list.get(i), r11);
                        r7[i] = null;
                    }
                    r1 = new ᛳᲈᛵᛴ(r7, b);
                }
            } else {
                r1 = new ᛳᛸᛳ(r11);
            }
        }
        r6.ᲈᛵᲇᛶ = r1;
        ᛸᲀᲈᛷ r8 = this.ᛶᛴᛵᲁ;
        ᛴᲀᛶᛷ r9 = (ᛴᲀᛶᛷ) r8.ᲁᲈᲁᛶ;
        ᛷᛴᛲᲈ r10 = (ᛷᛴᛲᲈ) r9.ᛲᛲᛸᲈ(r11);
        if (r10 != null) {
            r2 = r10.ᛲᛲᛸᲈ;
        } else {
            ᛷᛴᛲᲈ r12 = new ᛷᛴᛲᲈ(r11, r6);
            r9.ᲁᲈᛳᛸ(r11, r12);
            ᛷᛴᛲᲈ r13 = (ᛷᛴᛲᲈ) r8.ᛸᛳᛱᛷ;
            if (r13 == null) {
                r8.ᛲᛲᛸᲈ = r12;
                r8.ᛸᛳᛱᛷ = r12;
            } else {
                r13.ᲁᲈᲁᛶ = r12;
                r12.ᛸᛳᛱᛷ = r13;
                r8.ᛸᛳᛱᛷ = r12;
            }
            r2 = null;
        }
        if (r2 != null || (r3 = (ᛴᛶᛲᛲ) ((WeakReference) this.ᲈᛵᲇᛶ.ᛴᛱᛲᛵ).get()) == null) {
            return;
        }
        b2 = (this.ᲇᛲᛲᛳ != 0 || this.ᛸᛲᛵᲁ) ? (byte) 1 : (byte) 0;
        ᲀᲈᛳᛸ r14 = ᲈᛵᲇᛶ(r11);
        this.ᲇᛲᛲᛳ++;
        while (r6.ᛶᛴᛵᲁ.compareTo(r14) < 0 && ((ᛴᲀᛶᛷ) this.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ).ᲇᛲᛲᛳ(r11)) {
            ᲀᲈᛳᛸ r15 = r6.ᛶᛴᛵᲁ;
            ArrayList arrayList = this.ᛴᛱᛲᛵ;
            arrayList.add(r15);
            ᛶᛶᲀᛴ r16 = ᛶᛴᛳᛲ.Companion;
            ᲀᲈᛳᛸ r17 = r6.ᛶᛴᛵᲁ;
            r16.getClass();
            int iOrdinal = r17.ordinal();
            if (iOrdinal == 1) {
                r4 = ᛶᛴᛳᛲ.ON_CREATE;
            } else if (iOrdinal != 2) {
                r4 = iOrdinal != 3 ? null : ᛶᛴᛳᛲ.ON_RESUME;
            } else {
                r4 = ᛶᛴᛳᛲ.ON_START;
            }
            if (r4 == null) {
                ᛶᲀᲁᛲ.ᲈᛴᛱᲇ(r6.ᛶᛴᛵᲁ, "no event up from ");
                return;
            } else {
                r6.ᛶᛴᛵᲁ(r3, r4);
                ᲁᛱᛶᛶ.ᛶᛷᛷᛶ(arrayList);
                r14 = ᲈᛵᲇᛶ(r11);
            }
        }
        if (b2 == 0) {
            ᲁᲈᲁᛶ();
        }
        this.ᲇᛲᛲᛳ--;
    }

    public final void ᛸᛲᛵᲁ(ᛶᛴᛳᛲ r2) {
        ᲇᛲᛲᛳ("handleLifecycleEvent");
        ᲇᛸᛵᛶ(r2.ᛶᛴᛵᲁ());
    }

    public final void ᲁᲈᲁᛶ() {
        Object obj = ((WeakReference) this.ᲈᛵᲇᛶ.ᛴᛱᛲᛵ).get();
        if (obj == null) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        final ᛴᛶᛲᛲ r0 = (ᛴᛶᛲᛲ) obj;
        while (true) {
            ᛸᲀᲈᛷ r1 = this.ᛶᛴᛵᲁ;
            final byte b = 0;
            if (((ᛴᲀᛶᛷ) r1.ᲁᲈᲁᛶ).ᲇᛸᛵᛶ == 0) {
                break;
            }
            ᛷᛴᛲᲈ r2 = (ᛷᛴᛲᲈ) r1.ᛲᛲᛸᲈ;
            if (r2 == null) {
                ᛶᲀᲁᛲ.ᲁᛵᲀᛵ("Collection is empty.");
                return;
            }
            ᲀᲈᛳᛸ r5 = r2.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ;
            ᛷᛴᛲᲈ r3 = (ᛷᛴᛲᲈ) r1.ᛸᛳᛱᛷ;
            if (r3 == null) {
                ᛶᲀᲁᛲ.ᲁᛵᲀᛵ("Collection is empty.");
                return;
            }
            ᲀᲈᛳᛸ r4 = r3.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ;
            if (r5 == r4 && this.ᛲᛲᛸᲈ == r4) {
                break;
            }
            this.ᲇᛸᛵᛶ = false;
            ᲀᲈᛳᛸ r6 = this.ᛲᛲᛸᲈ;
            if (r2 == null) {
                ᛶᲀᲁᛲ.ᲁᛵᲀᛵ("Collection is empty.");
                return;
            }
            if (r6.compareTo(r5) < 0) {
                ᛸᲀᲈᛷ r7 = this.ᛶᛴᛵᲁ;
                ᲀᛸᲁᛱ r8 = new ᲀᛸᲁᛱ(this) { // from class: yyds.ᛷᛲᛸᲁ
                    public final /* synthetic */ ᲀᲇᛷᛶ ᛲᛲᛸᲈ;

                    {
                        this.ᛲᛲᛸᲈ = this;
                    }

                    @Override // yyds.ᲀᛸᲁᛱ
                    public final Object ᲁᲈᲁᛶ(Object obj2) {
                        ᛶᛴᛳᛲ r9;
                        ᛶᛴᛳᛲ r10;
                        byte b2 = b;
                        ᛲᛱᛴᲀ r11 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                        ᛴᛶᛲᛲ r12 = r0;
                        ᲀᲇᛷᛶ r13 = this.ᛲᛲᛸᲈ;
                        Map.Entry entry = (Map.Entry) obj2;
                        switch (b2) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                ᛷᛵᲇᛶ r14 = (ᛷᛵᲇᛶ) entry.getKey();
                                ᲁᛶᲁᛳ r15 = (ᲁᛶᲁᛳ) entry.getValue();
                                while (true) {
                                    ᲀᲈᛳᛸ r16 = r15.ᛶᛴᛵᲁ;
                                    ᲀᲈᛳᛸ r17 = r13.ᛲᛲᛸᲈ;
                                    ArrayList arrayList = r13.ᛴᛱᛲᛵ;
                                    if (r16.compareTo(r17) <= 0 || r13.ᲇᛸᛵᛶ || !((ᛴᲀᛶᛷ) r13.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ).ᲇᛲᛲᛳ(r14)) {
                                        return r11;
                                    }
                                    ᛶᛶᲀᛴ r18 = ᛶᛴᛳᛲ.Companion;
                                    ᲀᲈᛳᛸ r19 = r15.ᛶᛴᛵᲁ;
                                    r18.getClass();
                                    int iOrdinal = r19.ordinal();
                                    if (iOrdinal == 2) {
                                        r9 = ᛶᛴᛳᛲ.ON_DESTROY;
                                    } else if (iOrdinal != 3) {
                                        r9 = iOrdinal != 4 ? null : ᛶᛴᛳᛲ.ON_PAUSE;
                                    } else {
                                        r9 = ᛶᛴᛳᛲ.ON_STOP;
                                    }
                                    if (r9 == null) {
                                        ᛶᲀᲁᛲ.ᛶᛱᛳᛸ(r15.ᛶᛴᛵᲁ, "no event down from ");
                                        return null;
                                    }
                                    arrayList.add(r9.ᛶᛴᛵᲁ());
                                    r15.ᛶᛴᛵᲁ(r12, r9);
                                    ᲁᛱᛶᛶ.ᛶᛷᛷᛶ(arrayList);
                                }
                                break;
                            default:
                                ᛷᛵᲇᛶ r20 = (ᛷᛵᲇᛶ) entry.getKey();
                                ᲁᛶᲁᛳ r110 = (ᲁᛶᲁᛳ) entry.getValue();
                                while (true) {
                                    ᲀᲈᛳᛸ r21 = r110.ᛶᛴᛵᲁ;
                                    ᲀᲈᛳᛸ r22 = r13.ᛲᛲᛸᲈ;
                                    ArrayList arrayList2 = r13.ᛴᛱᛲᛵ;
                                    if (r21.compareTo(r22) >= 0 || r13.ᲇᛸᛵᛶ || !((ᛴᲀᛶᛷ) r13.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ).ᲇᛲᛲᛳ(r20)) {
                                        return r11;
                                    }
                                    arrayList2.add(r110.ᛶᛴᛵᲁ);
                                    ᛶᛶᲀᛴ r23 = ᛶᛴᛳᛲ.Companion;
                                    ᲀᲈᛳᛸ r24 = r110.ᛶᛴᛵᲁ;
                                    r23.getClass();
                                    int iOrdinal2 = r24.ordinal();
                                    if (iOrdinal2 == 1) {
                                        r10 = ᛶᛴᛳᛲ.ON_CREATE;
                                    } else if (iOrdinal2 != 2) {
                                        r10 = iOrdinal2 != 3 ? null : ᛶᛴᛳᛲ.ON_RESUME;
                                    } else {
                                        r10 = ᛶᛴᛳᛲ.ON_START;
                                    }
                                    if (r10 == null) {
                                        ᛶᲀᲁᛲ.ᛶᛱᛳᛸ(r110.ᛶᛴᛵᲁ, "no event up from ");
                                        return null;
                                    }
                                    r110.ᛶᛴᛵᲁ(r12, r10);
                                    ᲁᛱᛶᛶ.ᛶᛷᛷᛶ(arrayList2);
                                }
                                break;
                        }
                    }
                };
                for (ᛷᛴᛲᲈ r9 = (ᛷᛴᛲᲈ) r7.ᛸᛳᛱᛷ; r9 != null; r9 = r9.ᛸᛳᛱᛷ) {
                    if (!r9.ᲀᛵᛵᲁ) {
                        r8.ᲁᲈᲁᛶ(r9);
                    }
                }
            }
            ᛷᛴᛲᲈ r10 = (ᛷᛴᛲᲈ) this.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ;
            if (!this.ᲇᛸᛵᛶ && r10 != null && this.ᛲᛲᛸᲈ.compareTo(r10.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ) > 0) {
                ᛸᲀᲈᛷ r11 = this.ᛶᛴᛵᲁ;
                final byte b2 = 1;
                ᲀᛸᲁᛱ r12 = new ᲀᛸᲁᛱ(this) { // from class: yyds.ᛷᛲᛸᲁ
                    public final /* synthetic */ ᲀᲇᛷᛶ ᛲᛲᛸᲈ;

                    {
                        this.ᛲᛲᛸᲈ = this;
                    }

                    @Override // yyds.ᲀᛸᲁᛱ
                    public final Object ᲁᲈᲁᛶ(Object obj2) {
                        ᛶᛴᛳᛲ r13;
                        ᛶᛴᛳᛲ r14;
                        byte b3 = b2;
                        ᛲᛱᛴᲀ r15 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                        ᛴᛶᛲᛲ r16 = r0;
                        ᲀᲇᛷᛶ r17 = this.ᛲᛲᛸᲈ;
                        Map.Entry entry = (Map.Entry) obj2;
                        switch (b3) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                ᛷᛵᲇᛶ r18 = (ᛷᛵᲇᛶ) entry.getKey();
                                ᲁᛶᲁᛳ r19 = (ᲁᛶᲁᛳ) entry.getValue();
                                while (true) {
                                    ᲀᲈᛳᛸ r110 = r19.ᛶᛴᛵᲁ;
                                    ᲀᲈᛳᛸ r111 = r17.ᛲᛲᛸᲈ;
                                    ArrayList arrayList = r17.ᛴᛱᛲᛵ;
                                    if (r110.compareTo(r111) <= 0 || r17.ᲇᛸᛵᛶ || !((ᛴᲀᛶᛷ) r17.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ).ᲇᛲᛲᛳ(r18)) {
                                        return r15;
                                    }
                                    ᛶᛶᲀᛴ r112 = ᛶᛴᛳᛲ.Companion;
                                    ᲀᲈᛳᛸ r113 = r19.ᛶᛴᛵᲁ;
                                    r112.getClass();
                                    int iOrdinal = r113.ordinal();
                                    if (iOrdinal == 2) {
                                        r13 = ᛶᛴᛳᛲ.ON_DESTROY;
                                    } else if (iOrdinal != 3) {
                                        r13 = iOrdinal != 4 ? null : ᛶᛴᛳᛲ.ON_PAUSE;
                                    } else {
                                        r13 = ᛶᛴᛳᛲ.ON_STOP;
                                    }
                                    if (r13 == null) {
                                        ᛶᲀᲁᛲ.ᛶᛱᛳᛸ(r19.ᛶᛴᛵᲁ, "no event down from ");
                                        return null;
                                    }
                                    arrayList.add(r13.ᛶᛴᛵᲁ());
                                    r19.ᛶᛴᛵᲁ(r16, r13);
                                    ᲁᛱᛶᛶ.ᛶᛷᛷᛶ(arrayList);
                                }
                                break;
                            default:
                                ᛷᛵᲇᛶ r20 = (ᛷᛵᲇᛶ) entry.getKey();
                                ᲁᛶᲁᛳ r114 = (ᲁᛶᲁᛳ) entry.getValue();
                                while (true) {
                                    ᲀᲈᛳᛸ r21 = r114.ᛶᛴᛵᲁ;
                                    ᲀᲈᛳᛸ r22 = r17.ᛲᛲᛸᲈ;
                                    ArrayList arrayList2 = r17.ᛴᛱᛲᛵ;
                                    if (r21.compareTo(r22) >= 0 || r17.ᲇᛸᛵᛶ || !((ᛴᲀᛶᛷ) r17.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ).ᲇᛲᛲᛳ(r20)) {
                                        return r15;
                                    }
                                    arrayList2.add(r114.ᛶᛴᛵᲁ);
                                    ᛶᛶᲀᛴ r23 = ᛶᛴᛳᛲ.Companion;
                                    ᲀᲈᛳᛸ r24 = r114.ᛶᛴᛵᲁ;
                                    r23.getClass();
                                    int iOrdinal2 = r24.ordinal();
                                    if (iOrdinal2 == 1) {
                                        r14 = ᛶᛴᛳᛲ.ON_CREATE;
                                    } else if (iOrdinal2 != 2) {
                                        r14 = iOrdinal2 != 3 ? null : ᛶᛴᛳᛲ.ON_RESUME;
                                    } else {
                                        r14 = ᛶᛴᛳᛲ.ON_START;
                                    }
                                    if (r14 == null) {
                                        ᛶᲀᲁᛲ.ᛶᛱᛳᛸ(r114.ᛶᛴᛵᲁ, "no event up from ");
                                        return null;
                                    }
                                    r114.ᛶᛴᛵᲁ(r16, r14);
                                    ᲁᛱᛶᛶ.ᛶᛷᛷᛶ(arrayList2);
                                }
                                break;
                        }
                    }
                };
                for (ᛷᛴᛲᲈ r13 = (ᛷᛴᛲᲈ) r11.ᛲᛲᛸᲈ; r13 != null; r13 = r13.ᲁᲈᲁᛶ) {
                    if (!r13.ᲀᛵᛵᲁ) {
                        r12.ᲁᲈᲁᛶ(r13);
                    }
                }
            }
        }
        this.ᲇᛸᛵᛶ = false;
        this.ᲁᲈᲁᛶ.ᛷᲈᛸᲀ(null, this.ᛲᛲᛸᲈ);
    }

    public final void ᲇᛲᛲᛳ(String str) {
        ᛶᛷᲇᛸ.ᲇᛱᲈᛵ().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        ᛶᲀᲁᛲ.ᲇᛸᛵᛶ(ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("Method ", str, " must be called on the main thread"));
    }

    public final void ᲇᛸᛵᛶ(ᲀᲈᛳᛸ r5) {
        if (this.ᛲᛲᛸᲈ != r5) {
            ᛴᛶᛲᛲ r0 = (ᛴᛶᛲᛲ) ((WeakReference) this.ᲈᛵᲇᛶ.ᛴᛱᛲᛵ).get();
            ᲀᲈᛳᛸ r1 = this.ᛲᛲᛸᲈ;
            ᲀᲈᛳᛸ r2 = ᲀᲈᛳᛸ.ᛲᛲᛸᲈ;
            ᲀᲈᛳᛸ r3 = ᲀᲈᛳᛸ.ᛴᛱᛲᛵ;
            if (r1 == r2 && r5 == r3) {
                throw new IllegalStateException(("State must be at least '" + ᲀᲈᛳᛸ.ᲁᲈᲁᛶ + "' to be moved to '" + r5 + "' in component " + r0).toString());
            }
            if (r1 == r3 && r1 != r5) {
                throw new IllegalStateException(("State is '" + r3 + "' and cannot be moved to `" + r5 + "` in component " + r0).toString());
            }
            this.ᛲᛲᛸᲈ = r5;
            if (this.ᛸᛲᛵᲁ || this.ᲇᛲᛲᛳ != 0) {
                this.ᲇᛸᛵᛶ = true;
                return;
            }
            this.ᛸᛲᛵᲁ = true;
            ᲁᲈᲁᛶ();
            this.ᛸᛲᛵᲁ = false;
            if (this.ᛲᛲᛸᲈ == r3) {
                this.ᛶᛴᛵᲁ = new ᛸᲀᲈᛷ((byte) 19);
            }
        }
    }

    public final ᲀᲈᛳᛸ ᲈᛵᲇᛶ(ᛷᛵᲇᛶ r4) {
        ᛷᛴᛲᲈ r5 = (ᛷᛴᛲᲈ) ((ᛴᲀᛶᛷ) this.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ).ᛲᛲᛸᲈ(r4);
        ᛷᛴᛲᲈ r6 = r5 != null ? r5.ᛸᛳᛱᛷ : null;
        ᲀᲈᛳᛸ r7 = r6 != null ? r6.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ : null;
        ArrayList arrayList = this.ᛴᛱᛲᛵ;
        ᲀᲈᛳᛸ r0 = arrayList.isEmpty() ? null : (ᲀᲈᛳᛸ) arrayList.get(arrayList.size() - 1);
        ᲀᲈᛳᛸ r3 = this.ᛲᛲᛸᲈ;
        if (r7 == null || r7.compareTo(r3) >= 0) {
            r7 = r3;
        }
        return (r0 == null || r0.compareTo(r7) >= 0) ? r7 : r0;
    }
}
