package yyds;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;
import java.util.UUID;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲀᛷᛷᛱ {
    public static final ᛸᛲᲈᛴ ᛶᛴᛵᲁ = new ᛸᛲᲈᛴ("NONE", (byte) 1);
    public static final ᛸᛲᲈᛴ ᲈᛵᲇᛶ = new ᛸᛲᲈᛴ("PENDING", (byte) 1);

    public static final ᛶᲁᛵᛸ ᛱᛸᛷᛸ(ᛶᲁᛵᛸ r1, ᲀᛸᲁᛱ r2) {
        return r1.ᲇᛲᛲᛳ(new ᛵᛶᛸᛵ(r2));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0068  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072 A[LOOP:0: B:22:0x0066->B:25:0x0072, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x004e A[EDGE_INSN: B:30:0x004e->B:18:0x004e BREAK  A[LOOP:0: B:22:0x0066->B:25:0x0072], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x005a -> B:21:0x005d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public static final java.lang.Object ᛲᛲᛸᲈ(yyds.ᛴᛶᛵᲁ r7, yyds.ᛴᛳᲁᛸ r8, yyds.ᛲᛲᛷᛲ r9) {
        /*
            boolean r0 = r9 instanceof yyds.ᛱᛳᛳᲈ
            if (r0 == 0) goto L13
            r0 = r9
            yyds.ᛱᛳᛳᲈ r0 = (yyds.ᛱᛳᛳᲈ) r0
            int r1 = r0.ᲁᲈᛳᛸ
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.ᲁᲈᛳᛸ = r1
            goto L18
        L13:
            yyds.ᛱᛳᛳᲈ r0 = new yyds.ᛱᛳᛳᲈ
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.ᛷᲈᛸᲀ
            int r1 = r0.ᲁᲈᛳᛸ
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L34
            if (r1 != r3) goto L2d
            yyds.ᛴᛳᲁᛸ r7 = r0.ᲀᛵᛵᲁ
            yyds.ᛴᛶᛵᲁ r8 = r0.ᛸᛳᛱᛷ
            yyds.ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(r9)
            r6 = r8
            r8 = r7
            r7 = r6
            goto L5d
        L2d:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            yyds.ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(r7)
            r7 = 0
            return r7
        L34:
            yyds.ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(r9)
            yyds.ᛱᲇᛸᛱ r9 = r7.ᲀᛵᛵᲁ
            yyds.ᛵᛷᲁᛴ r9 = r9.ᲇᲈᛷᲈ
            java.util.List r9 = r9.ᛶᛴᛵᲁ
            int r1 = r9.size()
            r4 = r2
        L42:
            if (r4 >= r1) goto L78
            java.lang.Object r5 = r9.get(r4)
            yyds.ᲈᛱᛴᲀ r5 = (yyds.ᲈᛱᛴᲀ) r5
            boolean r5 = r5.ᛸᛲᛵᲁ
            if (r5 == 0) goto L75
        L4e:
            r0.ᛸᛳᛱᛷ = r7
            r0.ᲀᛵᛵᲁ = r8
            r0.ᲁᲈᛳᛸ = r3
            java.lang.Object r9 = r7.ᲇᛲᛲᛳ(r8, r0)
            yyds.ᛱᲇᛶ r1 = yyds.ᛱᲇᛶ.ᛴᛱᛲᛵ
            if (r9 != r1) goto L5d
            return r1
        L5d:
            yyds.ᛵᛷᲁᛴ r9 = (yyds.ᛵᛷᲁᛴ) r9
            java.util.List r9 = r9.ᛶᛴᛵᲁ
            int r1 = r9.size()
            r4 = r2
        L66:
            if (r4 >= r1) goto L78
            java.lang.Object r5 = r9.get(r4)
            yyds.ᲈᛱᛴᲀ r5 = (yyds.ᲈᛱᛴᲀ) r5
            boolean r5 = r5.ᛸᛲᛵᲁ
            if (r5 != 0) goto L4e
            int r4 = r4 + 1
            goto L66
        L75:
            int r4 = r4 + 1
            goto L42
        L78:
            yyds.ᛲᛱᛴᲀ r7 = yyds.ᛲᛱᛴᲀ.ᛶᛴᛵᲁ
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: yyds.ᲀᛷᛷᛱ.ᛲᛲᛸᲈ(yyds.ᛴᛶᛵᲁ, yyds.ᛴᛳᲁᛸ, yyds.ᛲᛲᛷᛲ):java.lang.Object");
    }

    public static final ᲈᲀᛳᛴ ᛲᛴᲁᛷ(ᛶᛵᛴᲀ r4, ᛶᛵᛴᲀ r5) {
        if (r4 == r5) {
            return new ᲀᲇᛳᛲ(r4, r4, 1);
        }
        return (ᛳᛲᛵᲁ.ᛲᛲᛸᲈ(r4.ᲈᛵᲇᛶ, 12884901888L) && ᛳᛲᛵᲁ.ᛲᛲᛸᲈ(r5.ᲈᛵᲇᛶ, 12884901888L)) ? new ᛱᛱᲁᛴ((ᲁᛴᲇᲈ) r4, (ᲁᛴᲇᲈ) r5) : new ᲈᲀᛳᛴ(r4, r5, 0);
    }

    public static final boolean ᛲᲀᛳᛶ(ᛷᲈᛱᲈ r1) {
        ᛵᛳᛵᛶ r2 = (ᛵᛳᛵᛶ) r1.ᛸᛳᛱᛷ().ᛳᲈᲁᛲ(ᛴᛶᛲᲀ.ᛲᛴᲁᛷ);
        if (r2 != null) {
            return r2.ᲈᛵᲇᛶ();
        }
        return true;
    }

    public static final float[] ᛳᲈᲁᛲ(float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[3];
        float f3 = fArr[6];
        float f4 = fArr[1];
        float f5 = fArr[4];
        float f6 = fArr[7];
        float f7 = fArr[2];
        float f8 = fArr[5];
        float f9 = fArr[8];
        float f10 = (f5 * f9) - (f6 * f8);
        float f11 = (f6 * f7) - (f4 * f9);
        float f12 = (f4 * f8) - (f5 * f7);
        float f13 = (f3 * f12) + (f2 * f11) + (f * f10);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f10 / f13;
        fArr2[1] = f11 / f13;
        fArr2[2] = f12 / f13;
        fArr2[3] = ((f3 * f8) - (f2 * f9)) / f13;
        fArr2[4] = ((f9 * f) - (f3 * f7)) / f13;
        fArr2[5] = ((f7 * f2) - (f8 * f)) / f13;
        fArr2[6] = ((f2 * f6) - (f3 * f5)) / f13;
        fArr2[7] = ((f3 * f4) - (f6 * f)) / f13;
        fArr2[8] = ((f * f5) - (f2 * f4)) / f13;
        return fArr2;
    }

    public static ᛶᛵᛴᲀ ᛴᛱᛲᛵ(ᛶᛵᛴᲀ r11) {
        ᛴᲀᲁᛸ r3 = ᲈᲀᛳᛷ.ᲁᲈᲁᛶ;
        ᛶᲀᛸᛱ r0 = ᛶᲀᛸᛱ.ᛸᛳᛱᛷ;
        if (ᛳᛲᛵᲁ.ᛲᛲᛸᲈ(r11.ᲈᛵᲇᛶ, 12884901888L)) {
            ᲁᛴᲇᲈ r1 = (ᲁᛴᲇᲈ) r11;
            ᛴᲀᲁᛸ r2 = r1.ᛸᛲᛵᲁ;
            if (!ᛶᛲᲁᲀ(r2, r3)) {
                return new ᲁᛴᲇᲈ(r1.ᛶᛴᛵᲁ, r1.ᲁᲈᲁᛶ, r3, ᲁᛵᛵᛶ(ᲁᲈᛳᛸ((float[]) r0.ᛲᛲᛸᲈ, r2.ᛶᛴᛵᲁ(), r3.ᛶᛴᛵᲁ()), r1.ᛸᛳᛱᛷ), r1.ᛷᲈᛸᲀ, r1.ᛶᛲᲁᲀ, r1.ᲇᛸᛵᛶ, r1.ᛴᛱᛲᛵ, r1.ᛲᛲᛸᲈ, -1);
            }
        }
        return r11;
    }

    public static final ᛶᲁᛵᛸ ᛵᛷᛶ(ᛶᲁᛵᛸ r1, ᲀᛸᲁᛱ r2) {
        return r1.ᲇᛲᛲᛳ(new ᛸᲈᛷᲁ(r2));
    }

    public static final String ᛵᛸᛵᛴ(Object obj) {
        return (obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName()) + '@' + String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1));
    }

    /* JADX WARN: Code duplicated, block: B:129:0x01b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:130:0x01b6  */
    public static final boolean ᛵᲇᛴᲇ(ᛴᛵᛳᛷ r12, ᛴᛵᛳᛷ r13, int i, ᲇᛷᛳᲀ r15) {
        boolean zBooleanValue;
        ᲁᛱᛵᲁ r7;
        ᛶᛸᲁᛳ r14;
        if (r12.ᛷᛵᲈᛱ() == ᲇᛸᲇᲁ.ᛲᛲᛸᲈ) {
            Object[] objArr = new ᛴᛵᛳᛷ[16];
            if (!r12.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
                ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitChildren called on an unattached node");
            }
            ᛵᲈᛴᛳ r4 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
            ᲁᛱᛵᲁ r5 = r12.ᛴᛱᛲᛵ;
            ᲁᛱᛵᲁ r6 = r5.ᛷᲈᛸᲀ;
            if (r6 == null) {
                ᛴᛵᲈᛷ.ᲈᛵᲇᛶ(r4, r5);
            } else {
                r4.ᲈᛵᲇᛶ(r6);
            }
            int i2 = 0;
            while (true) {
                int i3 = r4.ᲁᲈᲁᛶ;
                r7 = null;
                if (i3 == 0) {
                    break;
                }
                ᲁᛱᛵᲁ r8 = (ᲁᛱᛵᲁ) r4.ᛷᲈᛸᲀ(i3 - 1);
                if ((r8.ᛸᛳᛱᛷ & 1024) == 0) {
                    ᛴᛵᲈᛷ.ᲈᛵᲇᛶ(r4, r8);
                } else {
                    while (r8 != null) {
                        if ((r8.ᲁᲈᲁᛶ & 1024) != 0) {
                            ᛵᲈᛴᛳ r9 = null;
                            while (r8 != null) {
                                if (r8 instanceof ᛴᛵᛳᛷ) {
                                    ᛴᛵᛳᛷ r10 = (ᛴᛵᛳᛷ) r8;
                                    int i4 = i2 + 1;
                                    if (objArr.length < i4) {
                                        int length = objArr.length;
                                        Object[] objArr2 = new Object[Math.max(i4, length << 1)];
                                        System.arraycopy(objArr, 0, objArr2, 0, length);
                                        objArr = objArr2;
                                    }
                                    objArr[i2] = r10;
                                    i2 = i4;
                                } else if ((r8.ᲁᲈᲁᛶ & 1024) != 0 && (r8 instanceof ᛵᛶᛴ)) {
                                    int i5 = 0;
                                    for (ᲁᛱᛵᲁ r11 = ((ᛵᛶᛴ) r8).ᛵᲇᛴᲇ; r11 != null; r11 = r11.ᛷᲈᛸᲀ) {
                                        if ((r11.ᲁᲈᲁᛶ & 1024) != 0) {
                                            i5++;
                                            if (i5 == 1) {
                                                r8 = r11;
                                            } else {
                                                if (r9 == null) {
                                                    r9 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                                }
                                                if (r8 != null) {
                                                    r9.ᲈᛵᲇᛶ(r8);
                                                    r8 = null;
                                                }
                                                r9.ᲈᛵᲇᛶ(r11);
                                            }
                                        }
                                    }
                                    if (i5 != 1) {
                                    }
                                }
                                r8 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r9);
                            }
                            break;
                        }
                        r8 = r8.ᛷᲈᛸᲀ;
                    }
                }
            }
            Arrays.sort(objArr, 0, i2, ᲁᛶᛳᲈ.ᲈᛵᲇᛶ);
            if (i == 1) {
                ᲁᛴᛲᲇ r16 = ᛲᛸᛸᛲ.ᛸᛴᲈᛳ(0, i2);
                int i6 = r16.ᛴᛱᛲᛵ;
                int i7 = r16.ᛲᛲᛸᲈ;
                if (i6 <= i7) {
                    boolean z = false;
                    while (true) {
                        if (z) {
                            ᛴᛵᛳᛷ r17 = (ᛴᛵᛳᛷ) objArr[i6];
                            if (ᛷᛴᛱᲀ.ᲈᛴᛱᲇ(r17) && ᲈᛶᛱᛳ(r17, r15)) {
                                zBooleanValue = true;
                            }
                        }
                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(objArr[i6], r13)) {
                            z = true;
                        }
                        if (i6 != i7) {
                            i6++;
                        }
                    }
                }
                if (i == 1 && r12.ᛲᛶᲀᲀ().ᛶᛴᛵᲁ) {
                    if (!r12.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
                        ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitAncestors called on an unattached node");
                    }
                    ᲁᛱᛵᲁ r18 = r12.ᛴᛱᛲᛵ.ᲀᛵᛵᲁ;
                    ᲀᛷᲈᲁ r19 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r12);
                    loop5: while (r19 != null) {
                        if ((((ᲁᛱᛵᲁ) r19.ᛶᲈᛸ.ᛷᲈᛸᲀ).ᛸᛳᛱᛷ & 1024) != 0) {
                            while (r18 != null) {
                                if ((r18.ᲁᲈᲁᛶ & 1024) != 0) {
                                    ᲁᛱᛵᲁ r1 = r18;
                                    ᛵᲈᛴᛳ r20 = null;
                                    while (r1 != null) {
                                        if (r1 instanceof ᛴᛵᛳᛷ) {
                                            r7 = r1;
                                            break loop5;
                                        }
                                        if ((r1.ᲁᲈᲁᛶ & 1024) != 0 && (r1 instanceof ᛵᛶᛴ)) {
                                            int i8 = 0;
                                            for (ᲁᛱᛵᲁ r21 = ((ᛵᛶᛴ) r1).ᛵᲇᛴᲇ; r21 != null; r21 = r21.ᛷᲈᛸᲀ) {
                                                if ((r21.ᲁᲈᲁᛶ & 1024) != 0) {
                                                    i8++;
                                                    if (i8 == 1) {
                                                        r1 = r21;
                                                    } else {
                                                        if (r20 == null) {
                                                            r20 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                                        }
                                                        if (r1 != null) {
                                                            r20.ᲈᛵᲇᛶ(r1);
                                                            r1 = null;
                                                        }
                                                        r20.ᲈᛵᲇᛶ(r21);
                                                    }
                                                }
                                            }
                                            if (i8 != 1) {
                                            }
                                        }
                                        r1 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r20);
                                    }
                                }
                                r18 = r18.ᲀᛵᛵᲁ;
                            }
                        }
                        r19 = r19.ᛸᛳᛶᲁ();
                        r18 = (r19 == null || (r14 = r19.ᛶᲈᛸ) == null) ? null : (ᛸᲈᛸᛶ) r14.ᲀᛵᛵᲁ;
                    }
                    if (r7 != null) {
                        zBooleanValue = ((Boolean) r15.ᲁᲈᲁᛶ(r12)).booleanValue();
                    }
                }
            } else if (i == 2) {
                ᲁᛴᛲᲇ r22 = ᛲᛸᛸᛲ.ᛸᛴᲈᛳ(0, i2);
                int i9 = r22.ᛴᛱᛲᛵ;
                int i10 = r22.ᛲᛲᛸᲈ;
                if (i9 <= i10) {
                    boolean z2 = false;
                    while (true) {
                        if (z2) {
                            ᛴᛵᛳᛷ r23 = (ᛴᛵᛳᛷ) objArr[i10];
                            if (ᛷᛴᛱᲀ.ᲈᛴᛱᲇ(r23) && ᲀᛵᛵᲁ(r23, r15)) {
                                zBooleanValue = true;
                            }
                        }
                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(objArr[i10], r13)) {
                            z2 = true;
                        }
                        if (i10 != i9) {
                            i10--;
                        }
                    }
                }
                if (i == 1) {
                }
            } else {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("This function should only be used for 1-D focus search");
            }
            if (zBooleanValue) {
                return true;
            }
            ((ᲇᛴᲀᲈ) ᛴᛵᲈᛷ.ᲇᲈᛱᛵ(r12).getFocusOwner()).getClass();
            ᛸᲁᛴᛵ.ᲁᛱᲀᲈ(r12);
            return false;
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("This function should only be used within a parent that has focus.");
        zBooleanValue = false;
        if (zBooleanValue) {
            return true;
        }
        ((ᲇᛴᲀᲈ) ᛴᛵᲈᛷ.ᲇᲈᛱᛵ(r12).getFocusOwner()).getClass();
        ᛸᲁᛴᛵ.ᲁᛱᲀᲈ(r12);
        return false;
    }

    public static double ᛶᛱᛳᛸ(ᛷᛷᲇᛵ r9, double[] dArr, double[] dArr2) {
        double d;
        int iMin = Math.min(dArr.length - 1, dArr2.length);
        double d2 = r9.ᲈᛵᲇᛶ;
        int i = 0;
        while (true) {
            if (i >= iMin) {
                d = d2;
                break;
            }
            if (d2 >= dArr[i] && d2 < dArr[i + 1]) {
                d = dArr2[i] % 360.0d;
                if (d >= 0.0d) {
                    break;
                }
                d += 360.0d;
                break;
            }
            i++;
        }
        if (Math.min(dArr.length - 1, dArr2.length) <= 0) {
            d = 0.0d;
        }
        double d3 = (d2 + d) % 360.0d;
        return d3 < 0.0d ? d3 + 360.0d : d3;
    }

    public static final boolean ᛶᛲᲁᲀ(ᛴᲀᲁᛸ r3, ᛴᲀᲁᛸ r4) {
        if (r3 == r4) {
            return true;
        }
        return Math.abs(r3.ᛶᛴᛵᲁ - r4.ᛶᛴᛵᲁ) < 0.001f && Math.abs(r3.ᲈᛵᲇᛶ - r4.ᲈᛵᲇᛶ) < 0.001f;
    }

    public static final ᛲᲁᲇᛱ ᛶᛴᛵᲁ(ᲁᲇᛷᛱ r3) {
        if (r3.ᛳᲈᲁᛲ(ᛴᛶᛲᲀ.ᛲᛴᲁᛷ) == null) {
            r3 = r3.ᲇᲀᛴᛸ(new ᛶᛸᛳ(null));
        }
        return new ᛲᲁᲇᛱ(r3);
    }

    public static final Object ᛶᲈᛸ(ᲁᲇᛷᛱ r5, ᛶᲀᲇᲁ r6) throws Throwable {
        ᛵᛵᛱᲁ r2;
        ᲁᲇᛷᛱ r7;
        Thread threadCurrentThread = Thread.currentThread();
        ᛱᛶᛸᲀ r1 = ᛱᲇᛵ.ᲁᲈᲁᛶ;
        ᛴᛶᛲᛳ r3 = (ᛴᛶᛲᛳ) r5.ᛳᲈᲁᛲ(r1);
        ᛲᛲᲈᛶ r4 = ᛲᛲᲈᛶ.ᛴᛱᛲᛵ;
        if (r3 == null) {
            r2 = ᛶᛳᲇᲁ.ᛶᛴᛵᲁ();
            r7 = ᛴᛸᛳᛶ.ᛶᛲᲁᲀ(r4, r5.ᲇᲀᛴᛸ(r2), true);
            ᛳᛶᲈᲇ r8 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            if (r7 != r8 && r7.ᛳᲈᲁᛲ(r1) == null) {
                r7 = r7.ᲇᲀᛴᛸ(r8);
            }
        } else {
            r2 = (ᛵᛵᛱᲁ) ᛶᛳᲇᲁ.ᛶᛴᛵᲁ.get();
            r7 = ᛴᛸᛳᛶ.ᛶᛲᲁᲀ(r4, r5, true);
            ᛳᛶᲈᲇ r9 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            if (r7 != r9 && r7.ᛳᲈᲁᛲ(r1) == null) {
                r7 = r7.ᲇᲀᛴᛸ(r9);
            }
        }
        ᛲᲇᛱᛵ r10 = new ᛲᲇᛱᛵ(r7, threadCurrentThread, r2);
        r10.ᛶᛵᛵᛷ(1, r10, r6);
        ᛵᛵᛱᲁ r11 = r10.ᲀᛵᛵᲁ;
        if (r11 != null) {
            r11.ᲇᛱᲈᛵ(false);
        }
        while (!Thread.interrupted()) {
            try {
                long j = r11 != null ? r11.ᛶᛵ() : Long.MAX_VALUE;
                if (!(r10.ᲇᛱᲈᛵ() instanceof ᛳᛱᛱᲈ)) {
                    if (r11 != null) {
                        r11.ᛶᲈᛸ(false);
                    }
                    Object obj = ᛵᛳᲁᲈ.ᲇᲀᛴᛸ(r10.ᲇᛱᲈᛵ());
                    ᲈᛸᛷᛶ r12 = obj instanceof ᲈᛸᛷᛶ ? (ᲈᛸᛷᛶ) obj : null;
                    if (r12 == null) {
                        return obj;
                    }
                    throw r12.ᛶᛴᛵᲁ;
                }
                LockSupport.parkNanos(r10, j);
            } catch (Throwable th) {
                if (r11 != null) {
                    r11.ᛶᲈᛸ(false);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        r10.ᲈᛴᛱᲇ(interruptedException);
        throw interruptedException;
    }

    public static final void ᛷᲈᛸᲀ(ᛷᲈᛱᲈ r2, ᛱᲀᛸ r3) {
        ᛵᛳᛵᛶ r0 = (ᛵᛳᛵᛶ) r2.ᛸᛳᛱᛷ().ᛳᲈᲁᛲ(ᛴᛶᛲᲀ.ᛲᛴᲁᛷ);
        if (r0 != null) {
            r0.ᲇᛲᛲᛳ(r3);
        } else {
            ᛱᛶᲁᛸ.ᛷᲈᛸᲀ(r2, "Scope cannot be cancelled because it does not have a job: ");
        }
    }

    public static final ᛲᲁᲇᛱ ᛸᛲᛵᲁ() {
        ᛸᛶᲇᲇ r1 = ᲈᛳᛷᛷ.ᛸᛲᛵᲁ();
        ᛳᛶᲈᲇ r2 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
        return new ᛲᲁᲇᛱ(ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(r1, ᛲᲀᛷᛲ.ᛶᛴᛵᲁ));
    }

    public static ᛶᲁᛵᛸ ᛸᛳᛱᛷ(ᛶᲁᛵᛸ r1, long j) {
        return r1.ᲇᛲᛲᛳ(new ᲁᲁᛵᛶ(j));
    }

    public static final ᛶᲁᛵᛸ ᛸᛳᛶᲁ(ᛶᲁᛵᛸ r1, ᲀᛸᲁᛱ r2) {
        return r1.ᲇᛲᛲᛳ(new ᛴᲀᛸᛱ(r2));
    }

    public static ColorStateList ᛸᛴᲈᛳ(Context context, TypedArray typedArray, int i) {
        int resourceId;
        ColorStateList colorStateList;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateList = ᛸᲁᛴᛵ.ᛶᛲᲁᲀ(context, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateList;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0075 A[RETURN] */
    public static final boolean ᲀᛵᛵᲁ(ᛴᛵᛳᛷ r7, ᲇᛷᛳᲀ r8) {
        int iOrdinal = r7.ᛷᛵᲈᛱ().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                ᛴᛵᛳᛷ r0 = ᛷᛴᛱᲀ.ᛲᛴᲁᛷ(r7);
                if (r0 == null) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("ActiveParent must have a focusedChild");
                    return false;
                }
                int iOrdinal2 = r0.ᛷᛵᲈᛱ().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        if (ᲀᛵᛵᲁ(r0, r8) || ᛵᲇᛴᲇ(r7, r0, 2, r8) || (r0.ᛲᛶᲀᲀ().ᛶᛴᛵᲁ && ((Boolean) r8.ᲁᲈᲁᛶ(r0)).booleanValue())) {
                            return true;
                        }
                        return false;
                    }
                    if (iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                            return false;
                        }
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("ActiveParent must have a focusedChild");
                        return false;
                    }
                }
                return ᛵᲇᛴᲇ(r7, r0, 2, r8);
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                    return false;
                }
                if (!ᲇᛵᲀᛷ(r7, r8)) {
                    if (!(r7.ᛲᛶᲀᲀ().ᛶᛴᛵᲁ ? ((Boolean) r8.ᲁᲈᲁᛶ(r7)).booleanValue() : false)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return ᲇᛵᲀᛷ(r7, r8);
    }

    public static final boolean ᲀᲈᛳᲁ(ᛴᛵᛳᛷ r11, ᲇᛷᛳᲀ r12) {
        Object[] objArr = new ᛴᛵᛳᛷ[16];
        if (!r11.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitChildren called on an unattached node");
        }
        ᛵᲈᛴᛳ r2 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
        ᲁᛱᛵᲁ r13 = r11.ᛴᛱᛲᛵ;
        ᲁᛱᛵᲁ r3 = r13.ᛷᲈᛸᲀ;
        if (r3 == null) {
            ᛴᛵᲈᛷ.ᲈᛵᲇᛶ(r2, r13);
        } else {
            r2.ᲈᛵᲇᛶ(r3);
        }
        int i = 0;
        while (true) {
            int i2 = r2.ᲁᲈᲁᛶ;
            if (i2 == 0) {
                break;
            }
            ᲁᛱᛵᲁ r4 = (ᲁᛱᛵᲁ) r2.ᛷᲈᛸᲀ(i2 - 1);
            if ((r4.ᛸᛳᛱᛷ & 1024) == 0) {
                ᛴᛵᲈᛷ.ᲈᛵᲇᛶ(r2, r4);
            } else {
                while (r4 != null) {
                    if ((r4.ᲁᲈᲁᛶ & 1024) != 0) {
                        ᛵᲈᛴᛳ r7 = null;
                        while (r4 != null) {
                            if (r4 instanceof ᛴᛵᛳᛷ) {
                                ᛴᛵᛳᛷ r5 = (ᛴᛵᛳᛷ) r4;
                                int i3 = i + 1;
                                if (objArr.length < i3) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i3, length << 1)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i] = r5;
                                i = i3;
                            } else if ((r4.ᲁᲈᲁᛶ & 1024) != 0 && (r4 instanceof ᛵᛶᛴ)) {
                                int i4 = 0;
                                for (ᲁᛱᛵᲁ r8 = ((ᛵᛶᛴ) r4).ᛵᲇᛴᲇ; r8 != null; r8 = r8.ᛷᲈᛸᲀ) {
                                    if ((r8.ᲁᲈᲁᛶ & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            r4 = r8;
                                        } else {
                                            if (r7 == null) {
                                                r7 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                            }
                                            if (r4 != null) {
                                                r7.ᲈᛵᲇᛶ(r4);
                                                r4 = null;
                                            }
                                            r7.ᲈᛵᲇᛶ(r8);
                                        }
                                    }
                                }
                                if (i4 != 1) {
                                }
                            }
                            r4 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r7);
                        }
                        break;
                    }
                    r4 = r4.ᛷᲈᛸᲀ;
                }
            }
        }
        Arrays.sort(objArr, 0, i, ᲁᛶᛳᲈ.ᲈᛵᲇᛶ);
        for (int i5 = 0; i5 < i; i5++) {
            ᛴᛵᛳᛷ r6 = (ᛴᛵᛳᛷ) objArr[i5];
            if (ᛷᛴᛱᲀ.ᲈᛴᛱᲇ(r6) && ᲈᛶᛱᛳ(r6, r12)) {
                return true;
            }
        }
        return false;
    }

    public static final Object ᲁᛱᲇᛳ(ᛶᲀᲇᲁ r2, ᛲᛲᛷ r3) {
        ᲁᛸᛸᲀ r0 = new ᲁᛸᛸᲀ(r3, r3.ᛶᛴᛵᲁ());
        return ᛷᛵᛷᛳ.ᛶᛱᛳᛸ(r0, r0, r2);
    }

    public static final float[] ᲁᛵᛵᛶ(float[] fArr, float[] fArr2) {
        float[] fArr3 = new float[9];
        if (fArr.length < 9 || fArr2.length < 9) {
            return fArr3;
        }
        float f = fArr[0] * fArr2[0];
        float f2 = fArr[3];
        float f3 = fArr2[1];
        float f4 = fArr[6];
        float f5 = fArr2[2];
        fArr3[0] = (f4 * f5) + (f2 * f3) + f;
        float f6 = fArr[1];
        float f7 = fArr2[0];
        float f8 = fArr[4];
        float f9 = fArr[7];
        float f10 = f9 * f5;
        fArr3[1] = f10 + (f3 * f8) + (f6 * f7);
        float f11 = fArr[2] * f7;
        float f12 = fArr[5];
        float f13 = (fArr2[1] * f12) + f11;
        float f14 = fArr[8];
        fArr3[2] = (f5 * f14) + f13;
        float f15 = fArr[0];
        float f16 = fArr2[3] * f15;
        float f17 = fArr2[4];
        float f18 = (f2 * f17) + f16;
        float f19 = fArr2[5];
        fArr3[3] = (f4 * f19) + f18;
        float f20 = fArr[1];
        float f21 = fArr2[3];
        float f22 = f8 * f17;
        fArr3[4] = (f9 * f19) + f22 + (f20 * f21);
        float f23 = fArr[2];
        float f24 = f19 * f14;
        fArr3[5] = f24 + (f12 * fArr2[4]) + (f21 * f23);
        float f25 = f15 * fArr2[6];
        float f26 = fArr[3];
        float f27 = fArr2[7];
        float f28 = (f26 * f27) + f25;
        float f29 = fArr2[8];
        fArr3[6] = (f4 * f29) + f28;
        float f30 = fArr2[6];
        float f31 = f9 * f29;
        fArr3[7] = f31 + (fArr[4] * f27) + (f20 * f30);
        float f32 = f14 * f29;
        fArr3[8] = f32 + (fArr[5] * fArr2[7]) + (f23 * f30);
        return fArr3;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static ᲈᲀᲀᲇ ᲁᛵᲀᛵ(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != 79201641) {
            if (iHashCode != 79923350) {
                switch (iHashCode) {
                    case -503070503:
                        if (str.equals("TLSv1.1")) {
                            return ᲈᲀᲀᲇ.ᛸᛳᛱᛷ;
                        }
                        break;
                    case -503070502:
                        if (str.equals("TLSv1.2")) {
                            return ᲈᲀᲀᲇ.ᲁᲈᲁᛶ;
                        }
                        break;
                    case -503070501:
                        if (str.equals("TLSv1.3")) {
                            return ᲈᲀᲀᲇ.ᛲᛲᛸᲈ;
                        }
                        break;
                }
            } else if (str.equals("TLSv1")) {
                return ᲈᲀᲀᲇ.ᲀᛵᛵᲁ;
            }
        } else if (str.equals("SSLv3")) {
            return ᲈᲀᲀᲇ.ᛷᲈᛸᲀ;
        }
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Unexpected TLS version: ".concat(str));
        return null;
    }

    public static final float[] ᲁᲈᛳᛸ(float[] fArr, float[] fArr2, float[] fArr3) {
        ᲇᲀᛴᛸ(fArr, fArr2);
        ᲇᲀᛴᛸ(fArr, fArr3);
        float[] fArr4 = {fArr3[0] / fArr2[0], fArr3[1] / fArr2[1], fArr3[2] / fArr2[2]};
        float[] fArr5 = ᛳᲈᲁᛲ(fArr);
        float f = fArr4[0];
        float f2 = fArr[0] * f;
        float f3 = fArr4[1];
        float f4 = fArr[1] * f3;
        float f5 = fArr4[2];
        return ᲁᛵᛵᛶ(fArr5, new float[]{f2, f4, fArr[2] * f5, fArr[3] * f, fArr[4] * f3, fArr[5] * f5, f * fArr[6], f3 * fArr[7], f5 * fArr[8]});
    }

    public static final Object ᲁᲈᲁᛶ(ᛶᛲᲇᛶ r4, ᛶᲀᲇᲁ r5, ᛲᛲᛷ r6) {
        Object obj = ((ᛱᲇᛸᛱ) r4).ᛸᛸᛶᲈ(new ᲇᛱᲀᛲ(r6.ᛶᛴᛵᲁ(), r5, null, (byte) 0), r6);
        return obj == ᛱᲇᛶ.ᛴᛱᛲᛵ ? obj : ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    public static final void ᲇᛲᛲᛳ(ᛶᲁᛵᛸ r8, ᛶᲀᲇᲁ r9, ᛶᲁᲀᲁ r10, int i) {
        r10.ᲇᛳᛸᛱ(1090521195);
        int i2 = (r10.ᛴᛱᛲᛵ(r8) ? 4 : 2) | i | (r10.ᲁᲈᲁᛶ(r9) ? 32 : 16);
        if (r10.ᛶᛵ(i2 & 1, (i2 & 19) != 18)) {
            Object obj = r10.ᛶᛲᲈᲈ();
            if (obj == ᛷᲈᲀᛵ.ᛶᛴᛵᲁ) {
                obj = ᛴᲀᲀᛱ.ᲈᛵᲇᛶ;
                r10.ᲇᛴᲈᲈ(obj);
            }
            ᲁᛱᲈᛷ r1 = (ᲁᛱᲈᛷ) obj;
            int i3 = ((i2 >> 3) & 14) | 384 | ((i2 << 3) & 112);
            int iHashCode = Long.hashCode(r10.ᛶᛷᛷᛶ);
            ᲁᲁᛶ r4 = r10.ᲁᲈᛳᛸ();
            ᛶᲁᛵᛸ r5 = ᛳᛴᛱᛸ.ᲈᛶᛱᛳ(r10, r8);
            ᛲᲈᲁᲇ.ᲇᛲᛲᛳ.getClass();
            ᛸᛴᲁᛱ r6 = ᛲᛵᛶᲇ.ᲈᛵᲇᛶ;
            int i4 = ((i3 << 6) & 896) | 6;
            r10.ᛷᲇᛲᛷ();
            if (r10.ᛸᛲᲁᲀ) {
                r10.ᛷᲈᛸᲀ(r6);
            } else {
                r10.ᛳᛵᲀᛶ();
            }
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r1, ᛲᛵᛶᲇ.ᲇᛸᛵᛶ, r10);
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r4, ᛲᛵᛶᲇ.ᛸᛲᛵᲁ, r10);
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(Integer.valueOf(iHashCode), ᛲᛵᛶᲇ.ᛴᛱᛲᛵ, r10);
            ᛱᛶᲀᲁ.ᛳᲈᲁᛲ(r10, ᛲᛵᛶᲇ.ᛲᛲᛸᲈ);
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r5, ᛲᛵᛶᲇ.ᲇᛲᛲᛳ, r10);
            r9.ᛴᛱᛲᛵ(r10, Integer.valueOf((i4 >> 6) & 14));
            r10.ᲇᲈᛱᛵ(true);
        } else {
            r10.ᛶᛱᛸᛲ();
        }
        ᛸᛳᲇᲇ r11 = r10.ᛸᛳᛶᲁ();
        if (r11 != null) {
            r11.ᛸᛲᛵᲁ = new ᛶᛳᛸᛱ(r8, r9, i);
        }
    }

    public static final boolean ᲇᛵᲀᛷ(ᛴᛵᛳᛷ r11, ᲇᛷᛳᲀ r12) {
        Object[] objArr = new ᛴᛵᛳᛷ[16];
        if (!r11.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitChildren called on an unattached node");
        }
        ᛵᲈᛴᛳ r2 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
        ᲁᛱᛵᲁ r13 = r11.ᛴᛱᛲᛵ;
        ᲁᛱᛵᲁ r3 = r13.ᛷᲈᛸᲀ;
        if (r3 == null) {
            ᛴᛵᲈᛷ.ᲈᛵᲇᛶ(r2, r13);
        } else {
            r2.ᲈᛵᲇᛶ(r3);
        }
        int i = 0;
        while (true) {
            int i2 = r2.ᲁᲈᲁᛶ;
            if (i2 == 0) {
                break;
            }
            ᲁᛱᛵᲁ r4 = (ᲁᛱᛵᲁ) r2.ᛷᲈᛸᲀ(i2 - 1);
            if ((r4.ᛸᛳᛱᛷ & 1024) == 0) {
                ᛴᛵᲈᛷ.ᲈᛵᲇᛶ(r2, r4);
            } else {
                while (r4 != null) {
                    if ((r4.ᲁᲈᲁᛶ & 1024) != 0) {
                        ᛵᲈᛴᛳ r7 = null;
                        while (r4 != null) {
                            if (r4 instanceof ᛴᛵᛳᛷ) {
                                ᛴᛵᛳᛷ r5 = (ᛴᛵᛳᛷ) r4;
                                int i3 = i + 1;
                                if (objArr.length < i3) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i3, length << 1)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i] = r5;
                                i = i3;
                            } else if ((r4.ᲁᲈᲁᛶ & 1024) != 0 && (r4 instanceof ᛵᛶᛴ)) {
                                int i4 = 0;
                                for (ᲁᛱᛵᲁ r8 = ((ᛵᛶᛴ) r4).ᛵᲇᛴᲇ; r8 != null; r8 = r8.ᛷᲈᛸᲀ) {
                                    if ((r8.ᲁᲈᲁᛶ & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            r4 = r8;
                                        } else {
                                            if (r7 == null) {
                                                r7 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                            }
                                            if (r4 != null) {
                                                r7.ᲈᛵᲇᛶ(r4);
                                                r4 = null;
                                            }
                                            r7.ᲈᛵᲇᛶ(r8);
                                        }
                                    }
                                }
                                if (i4 != 1) {
                                }
                            }
                            r4 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r7);
                        }
                        break;
                    }
                    r4 = r4.ᛷᲈᛸᲀ;
                }
            }
        }
        Arrays.sort(objArr, 0, i, ᲁᛶᛳᲈ.ᲈᛵᲇᛶ);
        int i5 = i - 1;
        if (i5 < objArr.length) {
            while (i5 >= 0) {
                ᛴᛵᛳᛷ r0 = (ᛴᛵᛳᛷ) objArr[i5];
                if (ᛷᛴᛱᲀ.ᲈᛴᛱᲇ(r0) && ᲀᛵᛵᲁ(r0, r12)) {
                    return true;
                }
                i5--;
            }
        }
        return false;
    }

    public static final ᛶᛵᲇᛴ ᲇᛸᛵᛶ(Object obj) {
        if (obj == null) {
            obj = ᛳᛲᛵᲁ.ᲇᛸᛵᛶ;
        }
        return new ᛶᛵᲇᛴ(obj);
    }

    public static final float[] ᲇᲀᛴᛸ(float[] fArr, float[] fArr2) {
        if (fArr.length < 9 || fArr2.length < 3) {
            return fArr2;
        }
        float f = fArr2[0];
        float f2 = fArr2[1];
        float f3 = fArr2[2];
        fArr2[0] = (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
        fArr2[1] = (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
        fArr2[2] = (fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f);
        return fArr2;
    }

    public static ᲇᲀᛶᛲ ᲇᲈᛱᛵ() {
        ViewGroup viewGroup;
        ᛵᛸᛶᛳ r0 = ᛵᛸᛶᛳ.ᛶᛴᛵᲁ;
        ᛳᲇᲇᲀ r1 = new ᛳᲇᲇᲀ((byte) 24);
        r0.getClass();
        Object obj = ᛵᛸᛶᛳ.ᛲᛴᲁᛷ(r1);
        if (obj == null) {
            return null;
        }
        int i = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
        ᛷᛲᛴᛵ r2 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
        ((ᛷᛵᲁᛶ) r2.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
        ᲈᛳᛳᛲ r3 = r2.ᛵᲇᛴᲇ();
        r3.ᲁᲈᲁᛶ = "com.ss.android.ugc.aweme.feed.ui.PenetrateTouchRelativeLayout";
        r3.ᛸᛲᛵᲁ();
        ᲀᛱᲀᲈ r4 = (ᲀᛱᲀᲈ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r3.ᛶᛴᛵᲁ());
        if (r4 == null || (viewGroup = (ViewGroup) r4.ᛵᛸᛵᛴ()) == null) {
            return null;
        }
        int i2 = ᛴᛵᛲᲈ.ᛶᛴᛵᲁ;
        View view = ᛴᛵᛲᲈ.ᛴᛱᛲᛵ(viewGroup, "com.ss.android.ugc.aweme.feed.ui.FeedRightScaleView");
        if (view != null) {
            return new ᲇᲀᛶᛲ(view, viewGroup);
        }
        return null;
    }

    public static final Bundle ᲇᲈᛷᲈ(Bundle bundle, String str) {
        Bundle bundle2 = bundle.getBundle(str);
        if (bundle2 != null) {
            return bundle2;
        }
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("No valid saved state was found for the key '", str, "'. It may be missing, null, or not of the expected type. This can occur if the value was saved with a different type or if the saved state was modified unexpectedly."));
        return null;
    }

    public static final int ᲈᛴᛱᲇ(int i, int i2, int i3) {
        if (i3 > 0) {
            if (i < i2) {
                int i4 = i2 % i3;
                if (i4 < 0) {
                    i4 += i3;
                }
                int i5 = i % i3;
                if (i5 < 0) {
                    i5 += i3;
                }
                int i6 = (i4 - i5) % i3;
                if (i6 < 0) {
                    i6 += i3;
                }
                return i2 - i6;
            }
        } else {
            if (i3 >= 0) {
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Step is zero.");
                return 0;
            }
            if (i > i2) {
                int i7 = -i3;
                int i8 = i % i7;
                if (i8 < 0) {
                    i8 += i7;
                }
                int i9 = i2 % i7;
                if (i9 < 0) {
                    i9 += i7;
                }
                int i10 = (i8 - i9) % i7;
                if (i10 < 0) {
                    i10 += i7;
                }
                return i10 + i2;
            }
        }
        return i2;
    }

    public static final void ᲈᛵᲇᛶ(ᛷᛲᲁᛶ r20, ᛷᛸᛷᛶ r21, ᲁᛷᛷᛴ r22, ᛶᲁᲀᲁ r23, int i) {
        ᛷᛲᲁᛶ r1;
        ᛷᛸᛷᛶ r8;
        final Object obj;
        Object obj2;
        r23.ᲇᛳᛸᛱ(826668973);
        if (r23.ᛶᛵ(i & 1, (i & 147) != 146)) {
            View view = (View) r23.ᲀᛵᛵᲁ(ᲁᛳᛶᲀ.ᲇᛸᛵᛶ);
            ᛵᲇᛳᲀ r11 = (ᛵᲇᛳᲀ) r23.ᲀᛵᛵᲁ(ᛶᛲᲈᲇ.ᲁᲈᲁᛶ);
            ᲀᲈᲈᲁ r10 = (ᲀᲈᲈᲁ) r23.ᲀᛵᛵᲁ(ᛶᛲᲈᲇ.ᲁᛱᲇᛳ);
            ᲁᛶᲈᛲ r2 = ᛴᛵᲈᛷ.ᲁᲈᛳᛸ(r23);
            ᛶᛴᛶᛵ r3 = ᛳᛲᛵᲁ.ᲁᛵᛵᛶ(r22, r23);
            Object[] objArr = new Object[0];
            Object obj3 = r23.ᛶᛲᲈᲈ();
            Object obj4 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
            if (obj3 == obj4) {
                obj3 = ᲈᲇᛷᛱ.ᛶᛲᲁᲀ;
                r23.ᲇᛴᲈᲈ(obj3);
            }
            ᛷᛲᲁᛶ r7 = (ᛷᛲᲁᛶ) obj3;
            final Object[] objArrCopyOf = Arrays.copyOf(objArr, 0);
            ᲇᛱᛳᛶ r9 = ᛶᛸᛵᛶ.ᲇᛸᛵᛶ;
            long j = r23.ᛶᛷᛷᛶ;
            ᛶᛸᛵᛶ.ᲀᛵᛵᲁ(36);
            final String string = Long.toString(j, 36);
            final ᛵᛶᛳᛷ r14 = (ᛵᛶᛳᛷ) r23.ᲀᛵᛵᲁ(ᲁᲈᛷᛱ.ᛶᛴᛵᲁ);
            Object obj5 = r23.ᛶᛲᲈᲈ();
            if (obj5 == obj4) {
                Object obj6 = (r14 == null || (obj2 = r14.ᲇᛲᛲᛳ(string)) == null) ? null : ((ᲀᛸᲁᛱ) r9.ᲁᲈᲁᛶ).ᲁᲈᲁᛶ(obj2);
                if (obj6 == null) {
                    obj6 = r7.ᲈᛵᲇᛶ();
                }
                obj5 = new ᲀᲁᛷᛳ(r14, string, obj6, objArrCopyOf);
                r23.ᲇᛴᲈᲈ(obj5);
            }
            final ᲀᲁᛷᛳ r15 = (ᲀᲁᛷᛳ) obj5;
            Object obj7 = Arrays.equals(objArrCopyOf, r15.ᛸᛳᛱᛷ) ? r15.ᲁᲈᲁᛶ : null;
            if (obj7 == null) {
                obj7 = r7.ᲈᛵᲇᛶ();
            }
            boolean z = r23.ᲁᲈᲁᛶ(r15) | r23.ᲁᲈᲁᛶ(r9) | r23.ᲁᲈᲁᛶ(r14) | r23.ᛴᛱᛲᛵ(string) | r23.ᲁᲈᲁᛶ(obj7) | r23.ᲁᲈᲁᛶ(objArrCopyOf);
            Object obj8 = r23.ᛶᛲᲈᲈ();
            if (z || obj8 == obj4) {
                obj = obj7;
                Object obj9 = new ᛷᛲᲁᛶ() { // from class: yyds.ᛷᛸᲇᲁ
                    @Override // yyds.ᛷᛲᲁᛶ
                    public final Object ᲈᛵᲇᛶ() throws Throwable {
                        boolean z2;
                        ᲀᲁᛷᛳ r0 = r15;
                        ᛵᛶᛳᛷ r4 = r0.ᛴᛱᛲᛵ;
                        ᛵᛶᛳᛷ r5 = r14;
                        boolean z3 = true;
                        if (r4 != r5) {
                            r0.ᛴᛱᛲᛵ = r5;
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        String str = r0.ᛲᛲᛸᲈ;
                        String str2 = string;
                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, str2)) {
                            z3 = z2;
                        } else {
                            r0.ᛲᛲᛸᲈ = str2;
                        }
                        r0.ᲁᲈᲁᛶ = obj;
                        r0.ᛸᛳᛱᛷ = objArrCopyOf;
                        ᲁᛴᛱᛵ r6 = r0.ᲀᛵᛵᲁ;
                        if (r6 != null && z3) {
                            r6.ᲇᲈᛷᲈ();
                            r0.ᲀᛵᛵᲁ = null;
                            r0.ᲈᛵᲇᛶ();
                        }
                        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    }
                };
                r23.ᲇᛴᲈᲈ(obj9);
                obj8 = obj9;
            } else {
                obj = obj7;
            }
            ᛱᛵᲀᛸ.ᲇᛸᛵᛶ((ᛷᛲᲁᛶ) obj8, r23);
            UUID uuid = (UUID) obj;
            boolean z2 = r23.ᛴᛱᛲᛵ(view) | r23.ᛴᛱᛲᛵ(r11) | r23.ᛸᛲᛵᲁ(2) | r23.ᛴᛱᛲᛵ(null);
            Object obj10 = r23.ᛶᛲᲈᲈ();
            if (z2 || obj10 == obj4) {
                ᛳᲈᛶᛱ r6 = new ᛳᲈᛶᛱ(r20, r21, view, r10, r11, uuid);
                ᲁᛷᛷᛴ r4 = new ᲁᛷᛷᛴ(-1338939603, true, new ᛳᛱᲈᛳ(r3, (byte) 1));
                ᛲᛴᲁᛴ r5 = r6.ᲁᲈᛳᛸ;
                r5.setParentCompositionContext(r2);
                r5.ᲇᲈᛱᛵ.setValue(r4);
                r5.ᲈᛶᛱᛳ = true;
                r5.ᲇᛸᛵᛶ();
                r23.ᲇᛴᲈᲈ(r6);
                obj10 = r6;
            }
            ᛳᲈᛶᛱ r12 = (ᛳᲈᛶᛱ) obj10;
            boolean z3 = r23.ᲁᲈᲁᛶ(r12);
            Object obj11 = r23.ᛶᛲᲈᲈ();
            if (z3 || obj11 == obj4) {
                obj11 = new ᛲᛴᲇᲇ(r12, (byte) 0);
                r23.ᲇᛴᲈᲈ(obj11);
            }
            ᛱᛵᲀᛸ.ᲈᛵᲇᛶ(r12, (ᲀᛸᲁᛱ) obj11, r23);
            boolean z4 = r23.ᲁᲈᲁᛶ(r12) | r23.ᛸᛲᛵᲁ(r10.ordinal());
            Object obj12 = r23.ᛶᛲᲈᲈ();
            if (z4 || obj12 == obj4) {
                r1 = r20;
                r8 = r21;
                obj12 = new ᛲᲀᛳᛷ(r12, r1, r8, r10);
                r23.ᲇᛴᲈᲈ(obj12);
            } else {
                r1 = r20;
                r8 = r21;
            }
            ᛱᛵᲀᛸ.ᲇᛸᛵᛶ((ᛷᛲᲁᛶ) obj12, r23);
        } else {
            r1 = r20;
            r8 = r21;
            r23.ᛶᛱᛸᛲ();
        }
        ᛸᛳᲇᲇ r13 = r23.ᛸᛳᛶᲁ();
        if (r13 != null) {
            r13.ᛸᛲᛵᲁ = new ᛷᛴᲈᲁ(r1, r8, r22, i, (byte) 0);
        }
    }

    public static final boolean ᲈᛶᛱᛳ(ᛴᛵᛳᛷ r4, ᲇᛷᛳᲀ r5) {
        int iOrdinal = r4.ᛷᛵᲈᛱ().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                ᛴᛵᛳᛷ r0 = ᛷᛴᛱᲀ.ᛲᛴᲁᛷ(r4);
                if (r0 != null) {
                    return ᲈᛶᛱᛳ(r0, r5) || ᛵᲇᛴᲇ(r4, r0, 1, r5);
                }
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("ActiveParent must have a focusedChild");
                return false;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return r4.ᛲᛶᲀᲀ().ᛶᛴᛵᲁ ? ((Boolean) r5.ᲁᲈᲁᛶ(r4)).booleanValue() : ᲀᲈᛳᲁ(r4, r5);
                }
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return false;
            }
        }
        return ᲀᲈᛳᲁ(r4, r5);
    }
}
