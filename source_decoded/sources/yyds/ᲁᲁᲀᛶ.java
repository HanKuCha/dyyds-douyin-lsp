package yyds;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲁᲀᛶ extends ᛵᛶᛴ implements ᲈᲇᛷᛳ, ᛲᛴᛶᲈ, ᲇᛲᛴᲈ, ᛵᛶᛸᛶ {
    public ᛲᛷᛵ ᛱᛸᛷᛸ;
    public ᲁᛵᲀᛷ ᛲᲀᛳᛶ;
    public ᛱᲀᛶᲁ ᛳᲁᲇ;
    public ᲁᲁᛴ ᛳᲈᲁᛲ;
    public ᛱᲀᛶᲁ ᛴᛸᲁᛷ;
    public ᲈᛳᛳᛸ ᛵᛱᛲᛴ;
    public ᲀᛵᛴᛶ ᛵᛸᛵᛴ;
    public boolean ᛶᛱᛳᛸ;
    public ᲁᛶᛲᛴ ᛶᛲᲈᲈ;
    public int ᛶᛵ;
    public ᛸᛸᲇ ᛶᲈᛸ;
    public long ᛷᲀᛴᛱ;
    public int ᛸᛴᲈᛳ;
    public ᲇᛴᛸᛳ ᲀᲈᛳᲁ;
    public ᛸᛴᲀᲈ ᲁᛱᲀᲈ;
    public ᛷᛸᛱ ᲁᛳᛵᲀ;
    public boolean ᲁᛵᛵᛶ;
    public long ᲇᛱᲈᛵ;
    public ᛷᛴᛵ ᲇᛵᲀᛷ;
    public boolean ᲇᲀᛴᛸ;
    public ᲁᛸᲀᛷ ᲇᲈᛷᲈ;
    public ᲀᛴᲀᲀ ᲈᛴᛱᲇ;

    public static void ᲈᲇᛱᲀ(ᲁᲁᲀᛶ r3, ᲈᛱᛴᲀ r4, long j, long j2, int i) {
        if ((i & 4) != 0) {
            j2 = 0;
        }
        ᲇᛴᛸᛳ r9 = r3.ᲀᲈᛳᲁ;
        if (r9 == null) {
            r9 = new ᲇᛴᛸᛳ();
            r9.ᛲᛲᛸᲈ = null;
            r9.ᲁᲈᲁᛶ = Long.MAX_VALUE;
            r9.ᛸᛳᛱᛷ = false;
            r3.ᲀᲈᛳᲁ = r9;
        }
        r9.ᛲᛲᛸᲈ = r4;
        r9.ᲁᲈᲁᛶ = j;
        ᲈᛳᛳᛸ r5 = r3.ᛵᛱᛲᛴ;
        int i2 = r3.ᛸᛴᲈᛳ;
        if (r5 == null) {
            r3.ᛵᛱᛲᛴ = new ᲈᛳᛳᛸ(i2);
        } else {
            r5.ᛶᛴᛵᲁ = i2;
            r5.ᲈᛵᲇᛶ = j2;
        }
        r9.ᛸᛳᛱᛷ = false;
        r3.ᛵᛸᛵᛴ = r9;
    }

    @Override // yyds.ᲈᲇᛷᛳ
    public final void ᛱᛸᛷᛸ(ᛵᛷᲁᛴ r18, ᛴᛳᲁᛸ r19, long j) {
        Object obj;
        Object obj2;
        ᛴᛳᲁᛸ r12;
        Object obj3;
        Object obj4;
        Object obj5;
        boolean z = true;
        this.ᲇᲀᛴᛸ = true;
        if (this.ᲇᲈᛷᲈ == null) {
            ᲁᛸᲀᛷ r4 = new ᲁᛸᲀᛷ(this);
            ᛸᛸᛶᲈ(r4);
            this.ᲇᲈᛷᲈ = r4;
        }
        if (this.ᛶᛱᛳᛸ) {
            ᲀᛵᛴᛶ r5 = this.ᛵᛸᛵᛴ;
            Object obj6 = r5;
            if (r5 == null) {
                ᛲᛷᛵ r6 = this.ᛱᛸᛷᛸ;
                ᛲᛷᛵ r7 = r6;
                if (r6 == null) {
                    ᛲᛷᛵ r8 = new ᛲᛷᛵ();
                    r8.ᛲᛲᛸᲈ = 3;
                    r8.ᲁᲈᲁᛶ = false;
                    this.ᛱᛸᛷᛸ = r8;
                    r7 = r8;
                }
                this.ᛵᛸᛵᛴ = r7;
                obj6 = r7;
            }
            boolean z2 = obj6 instanceof ᛲᛷᛵ;
            ᛴᛳᲁᛸ r13 = ᛴᛳᲁᛸ.ᛴᛱᛲᛵ;
            ᛴᛳᲁᛸ r14 = ᛴᛳᲁᛸ.ᛲᛲᛸᲈ;
            if (z2) {
                ᛲᛷᛵ r9 = (ᛲᛷᛵ) obj6;
                if (r18.ᛶᛴᛵᲁ.isEmpty() || !ᛴᛵᛶᲁ.ᲇᛸᛵᛶ(r18, false)) {
                    return;
                }
                ᲈᛱᛴᲀ r1 = (ᲈᛱᛴᲀ) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(r18.ᛶᛴᛵᲁ);
                int i = ᲁᛲᛳᲇ.ᛶᛴᛵᲁ[ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(r9.ᛲᛲᛸᲈ)] == 1 ? 1 : r9.ᛲᛲᛸᲈ;
                r9.ᛲᛲᛸᲈ = i;
                if (r19 == r13 && i == 2) {
                    r1.ᛶᛴᛵᲁ();
                    r9.ᲁᲈᲁᛶ = true;
                }
                if (r19 == r14) {
                    if (i == 1) {
                        ᲈᲇᛱᲀ(this, r1, r1.ᛶᛴᛵᲁ, 0L, 12);
                        return;
                    }
                    if (r9.ᲁᲈᲁᛶ) {
                        ᛵᛳᛲᛴ(r1, r1, 0L);
                        ᛲᲈᛳᲀ(r1, 0L);
                        long j2 = r1.ᛶᛴᛵᲁ;
                        ᛷᛴᛵ r3 = this.ᲇᛵᲀᛷ;
                        if (r3 == null) {
                            r3 = new ᛷᛴᛵ();
                            r3.ᛲᛲᛸᲈ = Long.MAX_VALUE;
                            this.ᲇᛵᲀᛷ = r3;
                        }
                        r3.ᛲᛲᛸᲈ = j2;
                        this.ᛵᛸᛵᛴ = r3;
                        return;
                    }
                    return;
                }
                return;
            }
            boolean z3 = obj6 instanceof ᲇᛴᛸᛳ;
            ᛴᛳᲁᛸ r15 = ᛴᛳᲁᛸ.ᲁᲈᲁᛶ;
            if (!z3) {
                if (obj6 instanceof ᛸᛸᲇ) {
                    ᛸᛸᲇ r10 = (ᛸᛸᲇ) obj6;
                    if (r19 == r15) {
                        List list = r18.ᛶᛴᛵᲁ;
                        int size = list.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            if (((ᲈᛱᛴᲀ) list.get(i2)).ᲈᛵᲇᛶ()) {
                                z = false;
                                break;
                            }
                        }
                        int size2 = list.size();
                        for (int i3 = 0; i3 < size2; i3++) {
                            if (((ᲈᛱᛴᲀ) list.get(i3)).ᛸᛲᛵᲁ) {
                                if (list.isEmpty()) {
                                    break;
                                }
                                if (z) {
                                    long j3 = ᛳᛵᛸᛲ.ᲇᛲᛲᛳ(((ᲈᛱᛴᲀ) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(list)).ᲇᛲᛲᛳ, r10.ᛲᛲᛸᲈ.ᲇᛲᛲᛳ);
                                    ᲈᛱᛴᲀ r2 = r10.ᛲᛲᛸᲈ;
                                    if (r2 != null) {
                                        ᲈᲇᛱᲀ(this, r2, r10.ᲁᲈᲁᛶ, j3, 8);
                                        return;
                                    } else {
                                        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("AwaitGesturePickup.initialDown was not initialized.");
                                        return;
                                    }
                                }
                                return;
                            }
                        }
                        ᲇᲀᛵᛴ();
                        return;
                    }
                    return;
                }
                if (!(obj6 instanceof ᛷᛴᛵ)) {
                    ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                    return;
                }
                ᛷᛴᛵ r11 = (ᛷᛴᛵ) obj6;
                if (r19 == r14) {
                    long j4 = r11.ᛲᛲᛸᲈ;
                    List list2 = r18.ᛶᛴᛵᲁ;
                    int size3 = list2.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= size3) {
                            obj = null;
                            break;
                        }
                        obj = list2.get(i4);
                        if (ᛶᛸᛵᛶ.ᛲᛴᲁᛷ(((ᲈᛱᛴᲀ) obj).ᛶᛴᛵᲁ, j4)) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    ᲈᛱᛴᲀ r16 = (ᲈᛱᛴᲀ) obj;
                    if (r16 != null) {
                        boolean z4 = ᛱᛶᲀᲁ.ᲁᲈᲁᛶ(r16);
                        Object obj7 = ᛱᛷᛳᛷ.ᛶᛴᛵᲁ;
                        if (!z4) {
                            if (r16.ᲈᛵᲇᛶ()) {
                                ᲈᛷᛵᛱ().ᛸᛳᛶᲁ(obj7);
                                return;
                            } else {
                                if (ᛳᛵᛸᛲ.ᲈᛵᲇᛶ(ᛱᛶᲀᲁ.ᲇᲈᛷᲈ(r16, true)) != 0.0f) {
                                    ᛲᲈᛳᲀ(r16, ᛱᛶᲀᲁ.ᲇᲈᛷᲈ(r16, false));
                                    r16.ᛶᛴᛵᲁ();
                                    return;
                                }
                                return;
                            }
                        }
                        List list3 = r18.ᛶᛴᛵᲁ;
                        int size4 = list3.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 >= size4) {
                                obj2 = null;
                                break;
                            }
                            Object obj8 = list3.get(i5);
                            if (((ᲈᛱᛴᲀ) obj8).ᛸᛲᛵᲁ) {
                                obj2 = obj8;
                                break;
                            }
                            i5++;
                        }
                        ᲈᛱᛴᲀ r17 = (ᲈᛱᛴᲀ) obj2;
                        if (r17 != null) {
                            r11.ᛲᛲᛸᲈ = r17.ᛶᛴᛵᲁ;
                            return;
                        }
                        if (r16.ᲈᛵᲇᛶ() || !ᛱᛶᲀᲁ.ᲁᲈᲁᛶ(r16)) {
                            ᲈᛷᛵᛱ().ᛸᛳᛶᲁ(obj7);
                        } else {
                            ᛴᛸᛳᛶ.ᛴᛱᛲᛵ(ᛱᛸᛷᲁ(), r16, 0L);
                            float f = ((ᛴᲇᛶᛷ) ᛶᛵᲈ.ᛲᛲᛸᲈ(this, ᛶᛲᲈᲇ.ᲈᛶᛱᛳ)).ᛶᛴᛵᲁ();
                            long j5 = ᛱᛸᛷᲁ().ᛸᛲᛵᲁ(ᛷᛴᛱᲀ.ᛴᛱᛲᛵ(f, f));
                            ᛵᲈᲈᛷ r20 = (ᛵᲈᲈᛷ) ᛱᛸᛷᲁ().ᛲᛲᛸᲈ;
                            ᛳᛸᛷᛷ r21 = (ᛳᛸᛷᛷ) r20.ᲈᛵᲇᛶ;
                            ᲁᲇᲁᲈ.ᛳᛱᲈᛳ(r21.ᲈᛵᲇᛶ);
                            r21.ᲇᛲᛲᛳ = 0;
                            ᛳᛸᛷᛷ r22 = (ᛳᛸᛷᛷ) r20.ᲇᛲᛲᛳ;
                            ᲁᲇᲁᲈ.ᛳᛱᲈᛳ(r22.ᲈᛵᲇᛶ);
                            r22.ᲇᛲᛲᛳ = 0;
                            r20.ᛶᛴᛵᲁ = 0L;
                            ᲈᛷᛵᛱ().ᛸᛳᛶᲁ(new ᛸᛷᛸᲇ(ᛷᲁᛸᛲ.ᛶᛴᛵᲁ(j5)));
                            this.ᲇᲀᛴᛸ = false;
                        }
                        ᲇᲀᛵᛴ();
                        return;
                    }
                    return;
                }
                return;
            }
            ᲇᛴᛸᛳ r23 = (ᲇᛴᛸᛳ) obj6;
            if (r19 != r13) {
                List list4 = r18.ᛶᛴᛵᲁ;
                int size5 = list4.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size5) {
                        r12 = r15;
                        obj3 = null;
                        break;
                    }
                    obj3 = list4.get(i6);
                    int i7 = size5;
                    r12 = r15;
                    if (ᛶᛸᛵᛶ.ᛲᛴᲁᛷ(((ᲈᛱᛴᲀ) obj3).ᛶᛴᛵᲁ, r23.ᲁᲈᲁᛶ)) {
                        break;
                    }
                    i6++;
                    size5 = i7;
                    r15 = r12;
                }
                ᲈᛱᛴᲀ r110 = (ᲈᛱᛴᲀ) obj3;
                if (r110 == null) {
                    int size6 = list4.size();
                    int i8 = 0;
                    while (true) {
                        if (i8 >= size6) {
                            obj5 = null;
                            break;
                        }
                        obj5 = list4.get(i8);
                        if (((ᲈᛱᛴᲀ) obj5).ᛸᛲᛵᲁ) {
                            break;
                        } else {
                            i8++;
                        }
                    }
                    r110 = (ᲈᛱᛴᲀ) obj5;
                    if (r110 == null) {
                        ᲇᲀᛵᛴ();
                        return;
                    }
                    r23.ᲁᲈᲁᛶ = r110.ᛶᛴᛵᲁ;
                }
                if (r19 == r14) {
                    if (r110.ᲈᛵᲇᛶ()) {
                        ᲈᛱᛴᲀ r24 = r23.ᛲᛲᛸᲈ;
                        if (r24 == null) {
                            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("AwaitTouchSlop.initialDown was not initialized");
                            return;
                        }
                        long j6 = r23.ᲁᲈᲁᛶ;
                        ᲈᛳᛳᛸ r25 = this.ᛵᛱᛲᛴ;
                        if (r25 == null) {
                            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("AwaitTouchSlop.touchSlopDetector was not initialized");
                            return;
                        }
                        ᛷᛵᲈᛱ(r24, j6, r25);
                    } else if (ᛱᛶᲀᲁ.ᲁᲈᲁᛶ(r110)) {
                        int size7 = list4.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 >= size7) {
                                obj4 = null;
                                break;
                            }
                            Object obj9 = list4.get(i9);
                            if (((ᲈᛱᛴᲀ) obj9).ᛸᛲᛵᲁ) {
                                obj4 = obj9;
                                break;
                            }
                            i9++;
                        }
                        ᲈᛱᛴᲀ r111 = (ᲈᛱᛴᲀ) obj4;
                        if (r111 == null) {
                            ᲇᲀᛵᛴ();
                        } else {
                            r23.ᲁᲈᲁᛶ = r111.ᛶᛴᛵᲁ;
                        }
                    } else {
                        ᛴᲇᛶᛷ r26 = (ᛴᲇᛶᛷ) ᛶᛵᲈ.ᛲᛲᛸᲈ(this, ᛶᛲᲈᲇ.ᲈᛶᛱᛳ);
                        float f2 = r110.ᛸᛳᛱᛷ == 2 ? r26.ᛸᛲᛵᲁ() * 0.0069444445f : r26.ᛸᛲᛵᲁ();
                        ᲈᛳᛳᛸ r27 = this.ᛵᛱᛲᛴ;
                        if (r27 == null) {
                            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Touch slop detector not initialized.");
                            return;
                        }
                        long j7 = r27.ᛶᛴᛵᲁ(ᛱᛶᲀᲁ.ᲇᲈᛷᲈ(r110, true), f2, true);
                        if ((9223372034707292159L & j7) != 9205357640488583168L) {
                            boolean z5 = ᛳᲈᲁᛲ(r110);
                            ᛵᛵᛵ r112 = ᛴᛵᲈᛷ.ᲇᛸᛵᛶ(this, ᲁᛸᲀᛷ.ᛵᲇᛴᲇ);
                            ᲁᛸᲀᛷ r113 = r112 instanceof ᲁᛸᲀᛷ ? (ᲁᛸᲀᛷ) r112 : null;
                            ᛵᛶᛸᛶ r114 = r113 != null ? r113.ᲈᛶᛱᛳ : null;
                            boolean z6 = r114 != null && r114.ᛳᲈᲁᛲ(r110);
                            if (z5 || !z6) {
                                r110.ᛶᛴᛵᲁ();
                                ᛵᛳᛲᛴ(r23.ᛲᛲᛸᲈ, r110, j7);
                                ᛲᲈᛳᲀ(r110, j7);
                                long j8 = r110.ᛶᛴᛵᲁ;
                                ᛷᛴᛵ r28 = this.ᲇᛵᲀᛷ;
                                if (r28 == null) {
                                    r28 = new ᛷᛴᛵ();
                                    r28.ᛲᛲᛸᲈ = Long.MAX_VALUE;
                                    this.ᲇᛵᲀᛷ = r28;
                                }
                                r28.ᛲᛲᛸᲈ = j8;
                                this.ᛵᛸᛵᛴ = r28;
                            } else {
                                r23.ᛸᛳᛱᛷ = true;
                            }
                        } else {
                            r23.ᛸᛳᛱᛷ = true;
                        }
                    }
                }
                if (r19 == r12 && r23.ᛸᛳᛱᛷ) {
                    if (!r110.ᲈᛵᲇᛶ()) {
                        r23.ᛸᛳᛱᛷ = false;
                        return;
                    }
                    ᲈᛱᛴᲀ r29 = r23.ᛲᛲᛸᲈ;
                    if (r29 == null) {
                        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("AwaitTouchSlop.initialDown was not initialized");
                        return;
                    }
                    long j9 = r23.ᲁᲈᲁᛶ;
                    ᲈᛳᛳᛸ r30 = this.ᛵᛱᛲᛴ;
                    if (r30 != null) {
                        ᛷᛵᲈᛱ(r29, j9, r30);
                    } else {
                        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("AwaitTouchSlop.touchSlopDetector was not initialized");
                    }
                }
            }
        }
    }

    public final ᛸᛴᲀᲈ ᛱᛸᛷᲁ() {
        ᛸᛴᲀᲈ r0 = this.ᲁᛱᲀᲈ;
        if (r0 != null) {
            return r0;
        }
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Velocity Tracker not initialized.");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ᛲᛵᛱᛲ(ᛶᲀᛶ r5, ᲀᛶᛲᲀ r6) {
        ᛴᲀᛱᲈ r0;
        ᲁᛵᲀᛷ r7;
        long j;
        if (r6 instanceof ᛴᲀᛱᲈ) {
            r0 = (ᛴᲀᛱᲈ) r6;
            int i = r0.ᛷᲈᛸᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᛷᲈᛸᲀ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᛴᲀᛱᲈ(this, r6);
            }
        } else {
            r0 = new ᛴᲀᛱᲈ(this, r6);
        }
        Object obj = r0.ᛸᛳᛱᛷ;
        int i2 = r0.ᛷᲈᛸᲀ;
        if (i2 != 0) {
            if (i2 == 1) {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                r5 = null;
            } else {
                if (i2 != 2) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                r5 = null;
                r7 = null;
            }
            this.ᛲᲀᛳᛶ = r7;
            j = r5.ᛶᛴᛵᲁ;
            if (this.ᲁᛵᲀᛵ && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛸᲁᛷ, ᛷᲁᛸᛲ.ᛶᛴᛵᲁ)) {
                ᛸᲁᲇᛱ.ᛵᛷᛶ(1, null, ᛸᛲᛱᲀ(), new ᛵᛸᛴ(this, j, null));
            }
            return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        ᲁᛵᲀᛷ r8 = this.ᛲᲀᛳᛶ;
        r7 = new ᲁᛵᲀᛷ();
        this.ᛲᲀᛳᛶ = r7;
        j = r5.ᛶᛴᛵᲁ;
        if (this.ᲁᛵᲀᛵ) {
            ᛸᲁᲇᛱ.ᛵᛷᛶ(1, null, ᛸᛲᛱᲀ(), new ᛵᛸᛴ(this, j, null));
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    public final void ᛲᲈᛳᲀ(ᲈᛱᛴᲀ r7, long j) {
        long j2 = ᛴᛵᲈᛷ.ᲁᛱᲇᛳ(this.ᛴᛱᛲᛵ).ᲇᛲᛲᛳ(0L);
        if (!ᛳᛵᛸᛲ.ᛶᛴᛵᲁ(this.ᛷᲀᛴᛱ, 9205357640488583168L) && !ᛳᛵᛸᛲ.ᛶᛴᛵᲁ(j2, this.ᛷᲀᛴᛱ)) {
            this.ᲇᛱᲈᛵ = ᛳᛵᛸᛲ.ᛸᛲᛵᲁ(this.ᲇᛱᲈᛵ, ᛳᛵᛸᛲ.ᲇᛲᛲᛳ(j2, this.ᛷᲀᛴᛱ));
        }
        this.ᛷᲀᛴᛱ = j2;
        ᛴᛸᛳᛶ.ᛴᛱᛲᛵ(ᛱᛸᛷᲁ(), r7, this.ᲇᛱᲈᛵ);
        ᲈᛷᛵᛱ().ᛸᛳᛶᲁ(new ᛶᛱᛱ(j));
    }

    @Override // yyds.ᲁᛱᛵᲁ
    public final void ᛳᛵᲀᛶ() {
        this.ᲁᛵᛵᛶ = false;
        if (this.ᛲᲀᛳᛶ != null) {
            this.ᛲᲀᛳᛶ = null;
        }
        this.ᲇᛱᲈᛵ = 0L;
        ᲁᛸᲀᛷ r0 = this.ᲇᲈᛷᲈ;
        if (r0 != null) {
            ᛲᛸᛱᛷ(r0);
        }
        this.ᲇᲈᛷᲈ = null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ᛳᛷᲀᛵ(ᛸᛷᛸᲇ r5, ᲀᛶᛲᲀ r6) {
        ᛳᲀᛶᛷ r0;
        if (r6 instanceof ᛳᲀᛶᛷ) {
            r0 = (ᛳᲀᛶᛷ) r6;
            int i = r0.ᛷᲈᛸᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᛷᲈᛸᲀ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᛳᲀᛶᛷ(this, r6);
            }
        } else {
            r0 = new ᛳᲀᛶᛷ(this, r6);
        }
        Object obj = r0.ᛸᛳᛱᛷ;
        int i2 = r0.ᛷᲈᛸᲀ;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            if (this.ᛲᲀᛳᛶ != null) {
            }
            ᛵᲈᛲᛴ(r5);
            return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
        if (i2 != 1) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        r5 = null;
        this.ᛲᲀᛳᛶ = null;
        ᛵᲈᛲᛴ(r5);
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛵᛶᛸᛶ
    public final boolean ᛳᲈᲁᛲ(ᲈᛱᛴᲀ r9) {
        if (ᛱᛶᲀᲁ.ᛴᛱᛲᛵ(r9)) {
            return this.ᛶᛱᛳᛸ;
        }
        if (!ᛱᛶᲀᲁ.ᲁᲈᲁᛶ(r9)) {
            if (this.ᛵᛱᛲᛴ == null) {
                this.ᛵᛱᛲᛴ = new ᲈᛳᛳᛸ(this.ᛸᛴᲈᛳ);
            }
            float f = ((ᛴᲇᛶᛷ) ᛶᛵᲈ.ᛲᛲᛸᲈ(this, ᛶᛲᲈᲇ.ᲈᛶᛱᛳ)).ᛸᛲᛵᲁ();
            long j = ᛱᛶᲀᲁ.ᲇᲈᛷᲈ(r9, false);
            ᲈᛳᛳᛸ r8 = this.ᛵᛱᛲᛴ;
            if (r8 == null) {
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Touch slop detector not initialized.");
                return false;
            }
            if (!ᛳᛵᛸᛲ.ᛶᛴᛵᲁ(r8.ᛶᛴᛵᲁ(j, f, false), 9205357640488583168L)) {
                long j2 = ᛳᛵᛸᛲ.ᛸᛲᛵᲁ(r8.ᲈᛵᲇᛶ, j);
                double dAtan2 = ((double) (((float) Math.atan2(Math.abs(Float.intBitsToFloat((int) (j2 & 4294967295L))), Math.abs(Float.intBitsToFloat((int) (j2 >> 32))))) * 180.0f)) / 3.141592653589793d;
                int i = r8.ᛶᛴᛵᲁ;
                int i2 = i == 0 ? -1 : ᛱᲁᲈᲈ.ᛶᛴᛵᲁ[ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i)];
                if (i2 == 1 ? dAtan2 < 30.0d : !(i2 != 2 || dAtan2 <= 30.0d)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // yyds.ᛵᛶᛸᛶ
    public final boolean ᛴᛸᲁᛷ(ᛳᛷᲈᛴ r1) {
        return ᛶᛸᛵᛶ.ᛲᛲᛸᲈ(r1) && this.ᛶᛱᛳᛸ;
    }

    public final void ᛴᲀᛵᲈ() {
        this.ᲁᛵᛵᛶ = true;
        if (this.ᛳᲈᲁᛲ == null) {
            this.ᛳᲈᲁᛲ = ᛱᛶᲀᲁ.ᛶᛴᛵᲁ(Integer.MAX_VALUE, 0, 6);
        }
        ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᛸᛲᛱᲀ(), new ᛲᛱᲁᲈ(this, null));
    }

    @Override // yyds.ᲈᲇᛷᛳ
    public final void ᛵᛱᛲᛴ() {
        if (this.ᲇᲀᛴᛸ) {
            ᲇᲀᛵᛴ();
            if (this.ᲁᛵᛵᛶ) {
                ᲈᛷᛵᛱ().ᛸᛳᛶᲁ(ᛱᛷᛳᛷ.ᛶᛴᛵᲁ);
            }
            this.ᲁᛱᲀᲈ = null;
        }
        this.ᲇᲀᛴᛸ = false;
    }

    public final void ᛵᛳᛲᛴ(ᲈᛱᛴᲀ r4, ᲈᛱᛴᲀ r5, long j) {
        if (this.ᲁᛱᲀᲈ == null) {
            this.ᲁᛱᲀᲈ = new ᛸᛴᲀᲈ((byte) 17);
        }
        ᛴᛸᛳᛶ.ᛴᛱᛲᛵ(ᛱᛸᛷᲁ(), r4, 0L);
        long j2 = ᛳᛵᛸᛲ.ᲇᛲᛲᛳ(r5.ᲇᛲᛲᛳ, j);
        this.ᲇᛱᲈᛵ = 0L;
        this.ᲈᛴᛱᲇ.getClass();
        if (Boolean.TRUE.booleanValue()) {
            if (!this.ᲁᛵᛵᛶ) {
                if (this.ᛳᲈᲁᛲ == null) {
                    this.ᛳᲈᲁᛲ = ᛱᛶᲀᲁ.ᛶᛴᛵᲁ(Integer.MAX_VALUE, 0, 6);
                }
                ᛴᲀᛵᲈ();
            }
            this.ᛷᲀᛴᛱ = ᛴᛵᲈᛷ.ᲁᛱᲇᛳ(this).ᲇᛲᛲᛳ(0L);
            ᲈᛷᛵᛱ().ᛸᛳᛶᲁ(new ᛶᲀᛶ(j2));
        }
    }

    @Override // yyds.ᛲᛴᛶᲈ
    public final void ᛵᲇᛴᲇ() {
        ᲁᛶᛲᛴ r2 = this.ᛶᛲᲈᲈ;
        if (r2 != null) {
            r2.ᛶᛴᛵᲁ();
            ᲁᲁᲀᛶ r0 = r2.ᛶᛴᛵᲁ;
            if (r0.ᲁᛵᛵᛶ) {
                r0.ᲈᛸᲇᛴ(ᛱᛷᛳᛷ.ᛶᛴᛵᲁ);
            }
            r2.ᛲᛲᛸᲈ = null;
            ᛳᲇᲈᛲ r3 = r2.ᛷᲈᛸᲀ;
            r3.ᲈᛵᲇᛶ = 0;
            ((ᛳᛶᲀ) r3.ᲇᛲᛲᛳ).ᲈᛵᲇᛶ = 0;
        }
    }

    public final void ᛵᲈᛲᛴ(ᛸᛷᛸᲇ r5) {
        if (!this.ᲁᛵᲀᛵ || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛳᲁᲇ, ᛷᲁᛸᛲ.ᲈᛵᲇᛶ)) {
            return;
        }
        ᛸᲁᲇᛱ.ᛵᛷᛶ(1, null, ᛸᛲᛱᲀ(), new ᲇᛱᲈᛵ(this, r5, null, (byte) 9));
    }

    public final void ᛷᛵᲈᛱ(ᲈᛱᛴᲀ r4, long j, ᲈᛳᛳᛸ r7) {
        ᛸᛸᲇ r0 = this.ᛶᲈᛸ;
        if (r0 == null) {
            r0 = new ᛸᛸᲇ();
            r0.ᛲᛲᛸᲈ = null;
            r0.ᲁᲈᲁᛶ = Long.MAX_VALUE;
            this.ᛶᲈᛸ = r0;
        }
        r0.ᛲᛲᛸᲈ = r4;
        r0.ᲁᲈᲁᛶ = j;
        r7.ᲈᛵᲇᛶ = 0L;
        this.ᛵᛸᛵᛴ = r0;
    }

    @Override // yyds.ᛲᛴᛶᲈ
    public final void ᛸᛳᛱᛷ(ᛲᛸᛱᲇ r25, ᛴᛳᲁᛸ r26) {
        Object obj;
        Object obj2;
        boolean z;
        long jFloatToRawIntBits;
        float fIntBitsToFloat;
        long jFloatToRawIntBits2;
        float fIntBitsToFloat2;
        Object obj3;
        Object obj4;
        Object obj5;
        int i = r25.ᲈᛵᲇᛶ;
        ArrayList arrayList = (ArrayList) r25.ᲇᛲᛲᛳ;
        if (this.ᲇᲈᛷᲈ == null) {
            ᲁᛸᲀᛷ r4 = new ᲁᛸᲀᛷ(this);
            ᛸᛸᛶᲈ(r4);
            this.ᲇᲈᛷᲈ = r4;
        }
        if (this.ᛶᛱᛳᛸ) {
            ᲁᛶᛲᛴ r5 = this.ᛶᛲᲈᲈ;
            if (r5 == null) {
                r5 = new ᲁᛶᛲᛴ(this);
                this.ᛶᛲᲈᲈ = r5;
            }
            ᲁᛶᛲᛴ r6 = r5;
            ᲁᲁᲀᛶ r0 = r6.ᛶᛴᛵᲁ;
            ᛱᛶᲀᲁ r7 = r6.ᛴᛱᛲᛵ;
            Object obj6 = r7;
            if (r7 == null) {
                ᛶᛱᲀᲀ r8 = r6.ᲈᛵᲇᛶ;
                ᛶᛱᲀᲀ r9 = r8;
                if (r8 == null) {
                    ᛶᛱᲀᲀ r10 = new ᛶᛱᲀᲀ();
                    r10.ᛷᲈᛸᲀ = 3;
                    r10.ᲁᲈᛳᛸ = false;
                    r6.ᲈᛵᲇᛶ = r10;
                    r9 = r10;
                }
                r6.ᛴᛱᛲᛵ = r9;
                obj6 = r9;
            }
            boolean z2 = obj6 instanceof ᛶᛱᲀᲀ;
            ᛴᛳᲁᛸ r11 = ᛴᛳᲁᛸ.ᛴᛱᛲᛵ;
            ᛴᛳᲁᛸ r12 = ᛴᛳᲁᛸ.ᛲᛲᛸᲈ;
            if (z2) {
                ᛶᛱᲀᲀ r13 = (ᛶᛱᲀᲀ) obj6;
                if (arrayList.isEmpty()) {
                    return;
                }
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    if (!ᛶᛸᛵᛶ.ᛲᛲᛸᲈ((ᛳᛷᲈᛴ) arrayList.get(i2))) {
                        return;
                    }
                }
                ᛳᛷᲈᛴ r14 = (ᛳᛷᲈᛴ) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(arrayList);
                int i3 = ᛷᲇᛴᲀ.ᛶᛴᛵᲁ[ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(r13.ᛷᲈᛸᲀ)] == 1 ? 1 : r13.ᛷᲈᛸᲀ;
                r13.ᛷᲈᛸᲀ = i3;
                if (r26 == r11 && i3 == 2) {
                    r14.ᛸᛳᛱᛷ = true;
                    r13.ᲁᲈᛳᛸ = true;
                }
                if (r26 == r12) {
                    if (i3 == 1) {
                        ᲁᛶᛲᛴ.ᲇᛲᛲᛳ(r6, r14, r14.ᛶᛴᛵᲁ, 0L, 12);
                        return;
                    }
                    if (r13.ᲁᲈᛳᛸ) {
                        r6.ᛴᛱᛲᛵ(r14, r14, new ᲀᛳᛸᲇ(i), 0L);
                        r6.ᲇᛸᛵᛶ(r14, new ᲀᛳᛸᲇ(i), 0L);
                        long j = r14.ᛶᛴᛵᲁ;
                        ᲈᛸᲁᛲ r2 = r6.ᲇᛲᛲᛳ;
                        if (r2 == null) {
                            r2 = new ᲈᛸᲁᛲ();
                            r2.ᛷᲈᛸᲀ = Long.MAX_VALUE;
                            r6.ᲇᛲᛲᛳ = r2;
                        }
                        r2.ᛷᲈᛸᲀ = j;
                        r6.ᛴᛱᛲᛵ = r2;
                        return;
                    }
                    return;
                }
                return;
            }
            boolean z3 = obj6 instanceof ᲁᛷᛶᲀ;
            ᛴᛳᲁᛸ r15 = ᛴᛳᲁᛸ.ᲁᲈᲁᛶ;
            if (z3) {
                ᲁᛷᛶᲀ r16 = (ᲁᛷᛶᲀ) obj6;
                if (r26 != r11) {
                    int size2 = arrayList.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= size2) {
                            obj3 = null;
                            break;
                        }
                        Object obj7 = arrayList.get(i4);
                        if (ᛶᛸᛵᛶ.ᛲᛴᲁᛷ(((ᛳᛷᲈᛴ) obj7).ᛶᛴᛵᲁ, r16.ᲁᲈᛳᛸ)) {
                            obj3 = obj7;
                            break;
                        }
                        i4++;
                    }
                    ᛳᛷᲈᛴ r17 = (ᛳᛷᲈᛴ) obj3;
                    if (r17 == null) {
                        int size3 = arrayList.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 >= size3) {
                                obj5 = null;
                                break;
                            }
                            obj5 = arrayList.get(i5);
                            if (((ᛳᛷᲈᛴ) obj5).ᛸᛲᛵᲁ) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                        r17 = (ᛳᛷᲈᛴ) obj5;
                        if (r17 == null) {
                            r6.ᛶᛴᛵᲁ();
                            return;
                        }
                        r16.ᲁᲈᛳᛸ = r17.ᛶᛴᛵᲁ;
                    }
                    ᛳᛷᲈᛴ r18 = r17;
                    if (r26 == r12) {
                        if (r18.ᛸᛳᛱᛷ) {
                            ᛳᛷᲈᛴ r1 = r16.ᛷᲈᛸᲀ;
                            if (r1 == null) {
                                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("AwaitTouchSlop.initialDown was not initialized");
                                return;
                            }
                            long j2 = r16.ᲁᲈᛳᛸ;
                            ᲈᛳᛳᛸ r3 = r6.ᛸᛳᛱᛷ;
                            if (r3 == null) {
                                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("AwaitTouchSlop.touchSlopDetector was not initialized");
                                return;
                            }
                            r6.ᲈᛵᲇᛶ(r1, j2, r3);
                        } else if (ᛶᛸᛵᛶ.ᲁᲈᲁᛶ(r18)) {
                            int size4 = arrayList.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 >= size4) {
                                    obj4 = null;
                                    break;
                                }
                                Object obj8 = arrayList.get(i6);
                                if (((ᛳᛷᲈᛴ) obj8).ᛸᛲᛵᲁ) {
                                    obj4 = obj8;
                                    break;
                                }
                                i6++;
                            }
                            ᛳᛷᲈᛴ r19 = (ᛳᛷᲈᛴ) obj4;
                            if (r19 == null) {
                                r6.ᛶᛴᛵᲁ();
                            } else {
                                r16.ᲁᲈᛳᛸ = r19.ᛶᛴᛵᲁ;
                            }
                        } else {
                            float f = ((ᛴᲇᛶᛷ) ᛶᛵᲈ.ᛲᛲᛸᲈ(r0, ᛶᛲᲈᲇ.ᲈᛶᛱᛳ)).ᛸᛲᛵᲁ();
                            ᲈᛳᛳᛸ r20 = r6.ᛸᛳᛱᛷ;
                            if (r20 == null) {
                                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Touch slop detector not initialized.");
                                return;
                            }
                            long j3 = r20.ᛶᛴᛵᲁ(ᛶᛸᛵᛶ.ᲇᛵᲀᛷ(r18, r0.ᛸᛴᲈᛳ, new ᲀᛳᛸᲇ(i), true), f, true);
                            if ((9223372034707292159L & j3) != 9205357640488583168L) {
                                r18.ᛸᛳᛱᛷ = true;
                                r6.ᛴᛱᛲᛵ(r16.ᛷᲈᛸᲀ, r18, new ᲀᛳᛸᲇ(i), j3);
                                r6.ᲇᛸᛵᛶ(r18, new ᲀᛳᛸᲇ(i), j3);
                                long j4 = r18.ᛶᛴᛵᲁ;
                                ᲈᛸᲁᛲ r21 = r6.ᲇᛲᛲᛳ;
                                if (r21 == null) {
                                    r21 = new ᲈᛸᲁᛲ();
                                    r21.ᛷᲈᛸᲀ = Long.MAX_VALUE;
                                    r6.ᲇᛲᛲᛳ = r21;
                                }
                                r21.ᛷᲈᛸᲀ = j4;
                                r6.ᛴᛱᛲᛵ = r21;
                            } else {
                                r16.ᛶᛲᲁᲀ = true;
                            }
                        }
                    }
                    if (r26 == r15 && r16.ᛶᛲᲁᲀ) {
                        if (!r18.ᛸᛳᛱᛷ) {
                            r16.ᛶᛲᲁᲀ = false;
                            return;
                        }
                        ᛳᛷᲈᛴ r22 = r16.ᛷᲈᛸᲀ;
                        if (r22 == null) {
                            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("AwaitTouchSlop.initialDown was not initialized");
                            return;
                        }
                        long j5 = r16.ᲁᲈᛳᛸ;
                        ᲈᛳᛳᛸ r23 = r6.ᛸᛳᛱᛷ;
                        if (r23 != null) {
                            r6.ᲈᛵᲇᛶ(r22, j5, r23);
                            return;
                        } else {
                            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("AwaitTouchSlop.touchSlopDetector was not initialized");
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            if (obj6 instanceof ᲇᲁᲁᛳ) {
                ᲇᲁᲁᛳ r24 = (ᲇᲁᲁᛳ) obj6;
                if (r26 == r15) {
                    int size5 = arrayList.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 >= size5) {
                            z = true;
                            break;
                        } else {
                            if (((ᛳᛷᲈᛴ) arrayList.get(i7)).ᛸᛳᛱᛷ) {
                                z = false;
                                break;
                            }
                            i7++;
                        }
                    }
                    int size6 = arrayList.size();
                    for (int i8 = 0; i8 < size6; i8++) {
                        if (((ᛳᛷᲈᛴ) arrayList.get(i8)).ᛸᛲᛵᲁ) {
                            if (arrayList.isEmpty()) {
                                break;
                            }
                            if (z) {
                                ᛳᛷᲈᛴ r27 = (ᛳᛷᲈᛴ) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(arrayList);
                                int i9 = r0.ᛸᛴᲈᛳ;
                                if (i9 == 0) {
                                    jFloatToRawIntBits = r27.ᲇᛲᛲᛳ;
                                } else {
                                    if (i == 1) {
                                        fIntBitsToFloat = Float.intBitsToFloat((int) (r27.ᲇᛲᛲᛳ >> 32));
                                    } else if (i == 2) {
                                        fIntBitsToFloat = Float.intBitsToFloat((int) (r27.ᲇᛲᛲᛳ & 4294967295L));
                                    } else {
                                        jFloatToRawIntBits = r27.ᲇᛲᛲᛳ;
                                    }
                                    jFloatToRawIntBits = i9 == 2 ? ((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32 : ((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L;
                                }
                                ᛳᛷᲈᛴ r110 = r24.ᛷᲈᛸᲀ;
                                int i10 = r0.ᛸᛴᲈᛳ;
                                if (i10 == 0) {
                                    jFloatToRawIntBits2 = r110.ᲇᛲᛲᛳ;
                                } else {
                                    if (i == 1) {
                                        fIntBitsToFloat2 = Float.intBitsToFloat((int) (r110.ᲇᛲᛲᛳ >> 32));
                                    } else if (i == 2) {
                                        fIntBitsToFloat2 = Float.intBitsToFloat((int) (r110.ᲇᛲᛲᛳ & 4294967295L));
                                    } else {
                                        jFloatToRawIntBits2 = r110.ᲇᛲᛲᛳ;
                                    }
                                    jFloatToRawIntBits2 = i10 == 2 ? ((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32 : ((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L;
                                }
                                long j6 = ᛳᛵᛸᛲ.ᲇᛲᛲᛳ(jFloatToRawIntBits, jFloatToRawIntBits2);
                                ᛳᛷᲈᛴ r28 = r24.ᛷᲈᛸᲀ;
                                if (r28 != null) {
                                    ᲁᛶᛲᛴ.ᲇᛲᛲᛳ(r6, r28, r24.ᲁᲈᛳᛸ, j6, 8);
                                    return;
                                } else {
                                    ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("AwaitGesturePickup.initialDown was not initialized.");
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    r6.ᛶᛴᛵᲁ();
                    return;
                }
                return;
            }
            if (!(obj6 instanceof ᲈᛸᲁᛲ)) {
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return;
            }
            ᲈᛸᲁᛲ r29 = (ᲈᛸᲁᛲ) obj6;
            if (r26 == r12) {
                long j7 = r29.ᛷᲈᛸᲀ;
                int size7 = arrayList.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size7) {
                        obj = null;
                        break;
                    }
                    obj = arrayList.get(i11);
                    if (ᛶᛸᛵᛶ.ᛲᛴᲁᛷ(((ᛳᛷᲈᛴ) obj).ᛶᛴᛵᲁ, j7)) {
                        break;
                    } else {
                        i11++;
                    }
                }
                ᛳᛷᲈᛴ r30 = (ᛳᛷᲈᛴ) obj;
                if (r30 != null) {
                    boolean z4 = ᛶᛸᛵᛶ.ᲁᲈᲁᛶ(r30);
                    ᛱᛷᛳᛷ r31 = ᛱᛷᛳᛷ.ᛶᛴᛵᲁ;
                    if (!z4) {
                        if (r30.ᛸᛳᛱᛷ) {
                            r0.ᲈᛸᲇᛴ(r31);
                            return;
                        } else {
                            if (ᛳᛵᛸᛲ.ᲈᛵᲇᛶ(ᛶᛸᛵᛶ.ᲇᛵᲀᛷ(r30, r0.ᛸᛴᲈᛳ, new ᲀᛳᛸᲇ(i), true)) != 0.0f) {
                                r6.ᲇᛸᛵᛶ(r30, new ᲀᛳᛸᲇ(i), ᛶᛸᛵᛶ.ᲇᛵᲀᛷ(r30, r0.ᛸᛴᲈᛳ, new ᲀᛳᛸᲇ(i), false));
                                r30.ᛸᛳᛱᛷ = true;
                                return;
                            }
                            return;
                        }
                    }
                    int size8 = arrayList.size();
                    int i12 = 0;
                    while (true) {
                        if (i12 >= size8) {
                            obj2 = null;
                            break;
                        }
                        Object obj9 = arrayList.get(i12);
                        if (((ᛳᛷᲈᛴ) obj9).ᛸᛲᛵᲁ) {
                            obj2 = obj9;
                            break;
                        }
                        i12++;
                    }
                    ᛳᛷᲈᛴ r111 = (ᛳᛷᲈᛴ) obj2;
                    if (r111 != null) {
                        r29.ᛷᲈᛸᲀ = r111.ᛶᛴᛵᲁ;
                        return;
                    }
                    if (r30.ᛸᛳᛱᛷ || !ᛶᛸᛵᛶ.ᲁᲈᲁᛶ(r30)) {
                        r0.ᲈᛸᲇᛴ(r31);
                    } else {
                        ᛶᛸᛵᛶ.ᲇᛲᛲᛳ(r6.ᛸᛲᛵᲁ(), r30, r0.ᛸᛴᲈᛳ, new ᲀᛳᛸᲇ(i), r6.ᲀᛵᛵᲁ, r6.ᲁᲈᛳᛸ);
                        float f2 = ((ᛴᲇᛶᛷ) ᛶᛵᲈ.ᛲᛲᛸᲈ(r0, ᛶᛲᲈᲇ.ᲈᛶᛱᛳ)).ᛶᛴᛵᲁ();
                        long j8 = r6.ᛸᛲᛵᲁ().ᛸᛲᛵᲁ(ᛷᛴᛱᲀ.ᛴᛱᛲᛵ(f2, f2));
                        ᛵᲈᲈᛷ r32 = (ᛵᲈᲈᛷ) r6.ᛸᛲᛵᲁ().ᛲᛲᛸᲈ;
                        ᛳᛸᛷᛷ r33 = (ᛳᛸᛷᛷ) r32.ᲈᛵᲇᛶ;
                        ᲁᲇᲁᲈ.ᛳᛱᲈᛳ(r33.ᲈᛵᲇᛶ);
                        r33.ᲇᛲᛲᛳ = 0;
                        ᛳᛸᛷᛷ r34 = (ᛳᛸᛷᛷ) r32.ᲇᛲᛲᛳ;
                        ᲁᲇᲁᲈ.ᛳᛱᲈᛳ(r34.ᲈᛵᲇᛶ);
                        r34.ᲇᛲᛲᛳ = 0;
                        r32.ᛶᛴᛵᲁ = 0L;
                        r0.ᲈᛸᲇᛴ(new ᛸᛷᛸᲇ(ᛷᲁᛸᛲ.ᛶᛴᛵᲁ(j8)));
                    }
                    r6.ᛶᛴᛵᲁ();
                }
            }
        }
    }

    public final void ᲇᲀᛵᛴ() {
        ᛲᛷᛵ r0 = this.ᛱᛸᛷᛸ;
        if (r0 == null) {
            r0 = new ᛲᛷᛵ();
            r0.ᛲᛲᛸᲈ = 3;
            r0.ᲁᲈᲁᛶ = false;
            this.ᛱᛸᛷᛸ = r0;
        }
        r0.ᛲᛲᛸᲈ = 3;
        r0.ᲁᲈᲁᛶ = false;
        this.ᛵᛸᛵᛴ = r0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ᲈᛲᛵᛶ(ᲀᛶᛲᲀ r5) {
        ᛱᲀᛳᛶ r0;
        if (r5 instanceof ᛱᲀᛳᛶ) {
            r0 = (ᛱᲀᛳᛶ) r5;
            int i = r0.ᛷᲈᛸᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᛷᲈᛸᲀ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᛱᲀᛳᛶ(this, r5);
            }
        } else {
            r0 = new ᛱᲀᛳᛶ(this, r5);
        }
        Object obj = r0.ᛸᛳᛱᛷ;
        int i2 = r0.ᛷᲈᛸᲀ;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            if (this.ᛲᲀᛳᛶ != null) {
            }
            ᛵᲈᛲᛴ(new ᛸᛷᛸᲇ(0L));
            return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
        if (i2 != 1) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        this.ᛲᲀᛳᛶ = null;
        ᛵᲈᛲᛴ(new ᛸᛷᛸᲇ(0L));
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    public final ᛴᛱᛳᛱ ᲈᛷᛵᛱ() {
        ᲁᲁᛴ r0 = this.ᛳᲈᲁᛲ;
        if (r0 != null) {
            return r0;
        }
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Events channel not initialized.");
        return null;
    }

    public final void ᲈᛸᲇᛴ(ᛷᛸᛳᲇ r2) {
        if ((r2 instanceof ᛶᲀᛶ) && !this.ᲁᛵᛵᛶ) {
            this.ᲁᛵᛵᛶ = true;
            ᛴᲀᛵᲈ();
        }
        ᲈᛷᛵᛱ().ᛸᛳᛶᲁ(r2);
    }
}
