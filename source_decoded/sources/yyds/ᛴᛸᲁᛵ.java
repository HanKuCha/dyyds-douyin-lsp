package yyds;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛸᲁᛵ implements ᛴᛵᛷᛸ, View.OnAttachStateChangeListener {
    public final ᛵᛷᲈᲇ ᛲᛲᛸᲈ;
    public final ᛱᛲᛱᲀ ᛲᛴᲁᛷ;
    public final ᲈᛲᛵᛷ ᛴᛱᛲᛵ;
    public boolean ᛵᛷᛶ;
    public ᛱᛲᛱᲀ ᛶᛲᲁᲀ;
    public final ᲀᛱᛶ ᛸᛳᛶᲁ;
    public long ᲁᛱᲇᛳ;
    public ᛸᛴᲇ ᲁᲈᲁᛶ;
    public ᛵᛶᲁᛱ ᲇᲈᛱᛵ;
    public final ArrayList ᛸᛳᛱᛷ = new ArrayList();
    public int ᲀᛵᛵᲁ = 1;
    public boolean ᛷᲈᛸᲀ = true;
    public final ᲁᲁᛴ ᲁᲈᛳᛸ = ᛱᛶᲀᲁ.ᛶᛴᛵᲁ(1, 0, 6);

    public ᛴᛸᲁᛵ(ᲈᛲᛵᛷ r3, ᛵᛷᲈᲇ r4) {
        this.ᛴᛱᛲᛵ = r3;
        this.ᛲᛲᛸᲈ = r4;
        new Handler(Looper.getMainLooper());
        ᛱᛲᛱᲀ r5 = ᲁᲁᲈᛲ.ᛶᛴᛵᲁ;
        this.ᛶᛲᲁᲀ = r5;
        this.ᛲᛴᲁᛷ = new ᛱᛲᛱᲀ();
        this.ᲇᲈᛱᛵ = new ᛵᛶᲁᛱ(r3.getSemanticsOwner().ᛶᛴᛵᲁ(), r5);
        this.ᛸᛳᛶᲁ = new ᲀᛱᛶ(this, (byte) 3);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.ᛴᛱᛲᛵ.getHandler().removeCallbacks(this.ᛸᛳᛶᲁ);
        this.ᲁᲈᲁᛶ = null;
    }

    public final ᛲᲁᛸᛳ ᛲᛲᛸᲈ() {
        if (this.ᛷᲈᛸᲀ) {
            this.ᛷᲈᛸᲀ = false;
            this.ᛶᛲᲁᲀ = ᲁᛱᛶᛷ.ᛶᛲᲁᲀ(this.ᛴᛱᛲᛵ.getSemanticsOwner(), ᲀᛷᛱᲁ.ᲀᛵᛵᲁ);
            this.ᲁᛱᲇᛳ = System.currentTimeMillis();
        }
        return this.ᛶᛲᲁᲀ;
    }

    public final void ᛴᛱᛲᛵ(ᛲᲁᛸᛳ r36) {
        int[] iArr;
        long[] jArr;
        int[] iArr2;
        long[] jArr2;
        long j;
        char c;
        long j2;
        int i;
        int i2;
        long[] jArr3;
        ᛵᛶᲁᛱ r32;
        int i3;
        String str;
        long j3;
        String str2;
        ᛲᲁᛸᛳ r1 = r36;
        int[] iArr3 = r1.ᲈᛵᲇᛶ;
        long[] jArr4 = r1.ᛶᛴᛵᲁ;
        int length = jArr4.length - 2;
        if (length < 0) {
            return;
        }
        int i4 = 0;
        while (true) {
            long j4 = jArr4[i4];
            char c2 = 7;
            long j5 = -9187201950435737472L;
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i5 = 8;
                int i6 = 8 - ((~(i4 - length)) >>> 31);
                int i7 = 0;
                while (i7 < i6) {
                    if ((j4 & 255) < 128) {
                        int i8 = iArr3[(i4 << 3) + i7];
                        c = c2;
                        ᛵᛶᲁᛱ r11 = (ᛵᛶᲁᛱ) this.ᛲᛴᲁᛷ.ᲈᛵᲇᛶ(i8);
                        ᛶᲈᛲᲇ r5 = (ᛶᲈᛲᲇ) r1.ᲈᛵᲇᛶ(i8);
                        ᛵᛲᛸ r6 = r5 != null ? r5.ᛶᛴᛵᲁ : null;
                        if (r6 == null) {
                            throw ᲁᛸᛵᛴ.ᲁᛱᲇᛳ("no value for specified key");
                        }
                        j2 = j5;
                        int i9 = r6.ᛴᛱᛲᛵ;
                        ᛴᲀᛶᛷ r7 = r6.ᛸᛲᛵᲁ.ᛴᛱᛲᛵ;
                        String str3 = "Invalid content capture ID";
                        if (r11 != null) {
                            iArr2 = iArr3;
                            jArr2 = jArr4;
                            j = j4;
                            i = i7;
                            Object[] objArr = r7.ᲈᛵᲇᛶ;
                            long[] jArr5 = r7.ᛶᛴᛵᲁ;
                            int length2 = jArr5.length - 2;
                            if (length2 >= 0) {
                                int i10 = 0;
                                while (true) {
                                    long j6 = jArr5[i10];
                                    Object[] objArr2 = objArr;
                                    long[] jArr6 = jArr5;
                                    if ((((~j6) << c) & j6 & j2) != j2) {
                                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                        int i12 = 0;
                                        while (i12 < i11) {
                                            if ((j6 & 255) < 128) {
                                                ᲀᛳᛱᲇ r15 = (ᲀᛳᛱᲇ) objArr2[(i10 << 3) + i12];
                                                i3 = i12;
                                                ᲀᛳᛱᲇ r2 = ᛲᛵᲁᛷ.ᛲᲀᛳᛶ;
                                                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r15, r2)) {
                                                    Object obj = r11.ᛶᛴᛵᲁ.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(r2);
                                                    if (obj == null) {
                                                        obj = null;
                                                    }
                                                    List list = (List) obj;
                                                    ᲇᛶᛷᛵ r16 = list != null ? (ᲇᛶᛷᛵ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(list) : null;
                                                    Object obj2 = r7.ᛲᛲᛸᲈ(r2);
                                                    if (obj2 == null) {
                                                        obj2 = null;
                                                    }
                                                    List list2 = (List) obj2;
                                                    ᲇᛶᛷᛵ r3 = list2 != null ? (ᲇᛶᛷᛵ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(list2) : null;
                                                    if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r16, r3)) {
                                                        String strValueOf = String.valueOf(r3);
                                                        ᛸᛴᲇ r17 = this.ᲁᲈᲁᛶ;
                                                        if (r17 != null) {
                                                            AutofillId autofillId = r17.ᛱᛸᛷᛸ(i9);
                                                            if (autofillId == null) {
                                                                throw ᲁᛸᛵᛴ.ᲁᛱᲇᛳ("Invalid content capture ID");
                                                            }
                                                            ((ContentCaptureSession) r17.ᛲᛲᛸᲈ).notifyViewTextChanged(autofillId, strValueOf);
                                                        }
                                                    }
                                                }
                                                j6 >>= 8;
                                                i12 = i3 + 1;
                                                r11 = r11;
                                                jArr6 = jArr6;
                                            } else {
                                                i3 = i12;
                                            }
                                            j6 >>= 8;
                                            i12 = i3 + 1;
                                            r11 = r11;
                                            jArr6 = jArr6;
                                        }
                                        jArr3 = jArr6;
                                        r32 = r11;
                                        if (i11 != 8) {
                                            break;
                                        }
                                    } else {
                                        jArr3 = jArr6;
                                        r32 = r11;
                                    }
                                    if (i10 == length2) {
                                        break;
                                    }
                                    i10++;
                                    objArr = objArr2;
                                    r11 = r32;
                                    jArr5 = jArr3;
                                }
                            }
                        } else {
                            Object[] objArr3 = r7.ᲈᛵᲇᛶ;
                            long[] jArr7 = r7.ᛶᛴᛵᲁ;
                            int i13 = i5;
                            int length3 = jArr7.length - 2;
                            iArr2 = iArr3;
                            jArr2 = jArr4;
                            if (length3 >= 0) {
                                int i14 = 0;
                                while (true) {
                                    long j7 = jArr7[i14];
                                    j = j4;
                                    if ((((~j7) << c) & j7 & j2) != j2) {
                                        int i15 = 8 - ((~(i14 - length3)) >>> 31);
                                        int i16 = 0;
                                        while (i16 < i15) {
                                            if ((j7 & 255) < 128) {
                                                j3 = j7;
                                                ᲀᛳᛱᲇ r4 = (ᲀᛳᛱᲇ) objArr3[(i14 << 3) + i16];
                                                ᲀᛳᛱᲇ r8 = ᛲᛵᲁᛷ.ᛲᲀᛳᛶ;
                                                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r4, r8)) {
                                                    Object obj3 = r7.ᛲᛲᛸᲈ(r8);
                                                    if (obj3 == null) {
                                                        obj3 = null;
                                                    }
                                                    List list3 = (List) obj3;
                                                    String strValueOf2 = String.valueOf(list3 != null ? (ᲇᛶᛷᛵ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(list3) : null);
                                                    ᛸᛴᲇ r9 = this.ᲁᲈᲁᛶ;
                                                    if (r9 != null) {
                                                        str2 = str3;
                                                        AutofillId autofillId2 = r9.ᛱᛸᛷᛸ(i9);
                                                        if (autofillId2 == null) {
                                                            throw ᲁᛸᛵᛴ.ᲁᛱᲇᛳ(str2);
                                                        }
                                                        ((ContentCaptureSession) r9.ᛲᛲᛸᲈ).notifyViewTextChanged(autofillId2, strValueOf2);
                                                    }
                                                }
                                                j7 = j3 >> i13;
                                                i16++;
                                                i7 = i7;
                                                str3 = str2;
                                            } else {
                                                j3 = j7;
                                            }
                                            str2 = str3;
                                            j7 = j3 >> i13;
                                            i16++;
                                            i7 = i7;
                                            str3 = str2;
                                        }
                                        str = str3;
                                        i = i7;
                                        if (i15 != i13) {
                                            break;
                                        }
                                    } else {
                                        str = str3;
                                        i = i7;
                                    }
                                    if (i14 == length3) {
                                        break;
                                    }
                                    i14++;
                                    j4 = j;
                                    i7 = i;
                                    str3 = str;
                                    i13 = 8;
                                }
                            } else {
                                j = j4;
                                i = i7;
                            }
                        }
                        i2 = 8;
                    } else {
                        iArr2 = iArr3;
                        jArr2 = jArr4;
                        j = j4;
                        c = c2;
                        j2 = j5;
                        i = i7;
                        i2 = i5;
                    }
                    j4 = j >> i2;
                    i7 = i + 1;
                    r1 = r36;
                    i5 = i2;
                    c2 = c;
                    j5 = j2;
                    iArr3 = iArr2;
                    jArr4 = jArr2;
                }
                iArr = iArr3;
                jArr = jArr4;
                if (i6 != i5) {
                    return;
                }
            } else {
                iArr = iArr3;
                jArr = jArr4;
            }
            if (i4 == length) {
                return;
            }
            i4++;
            r1 = r36;
            iArr3 = iArr;
            jArr4 = jArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x005b A[LOOP:0: B:5:0x0017->B:15:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x005e A[EDGE_INSN: B:19:0x005e->B:16:0x005e BREAK  A[LOOP:0: B:5:0x0017->B:15:0x005b], SYNTHETIC] */
    public final void ᛶᛲᲁᲀ() {
        ᛱᛲᛱᲀ r1 = this.ᛲᛴᲁᛷ;
        r1.ᲇᛲᛲᛳ();
        ᛲᲁᛸᛳ r2 = ᛲᛲᛸᲈ();
        int[] iArr = r2.ᲈᛵᲇᛶ;
        Object[] objArr = r2.ᲇᛲᛲᛳ;
        long[] jArr = r2.ᛶᛴᛵᲁ;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            r1.ᛲᛲᛸᲈ(iArr[i4], new ᛵᛶᲁᛱ(((ᛶᲈᛲᲇ) objArr[i4]).ᛶᛴᛵᲁ, ᛲᛲᛸᲈ()));
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    } else if (i != length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        this.ᲇᲈᛱᛵ = new ᛵᛶᲁᛱ(this.ᛴᛱᛲᛵ.getSemanticsOwner().ᛶᛴᛵᲁ(), ᛲᛲᛸᲈ());
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059  */
    /* JADX WARN: Code duplicated, block: B:25:0x0062  */
    /* JADX WARN: Code duplicated, block: B:28:0x006f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:33:0x0085  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0082, code lost:
    
        if (yyds.ᛱᲈᛳᛲ.ᛸᛳᛱᛷ(100, r0) == r4) goto L32;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0082 -> B:13:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ᛶᛴᛵᲁ(ᲀᛶᛲᲀ r9) {
        ᲈᛷᛸᛸ r0;
        ᛸᲇᛶᛸ r10;
        ᛸᲇᛶᛸ r1;
        Handler handler;
        Object obj;
        if (r9 instanceof ᲈᛷᛸᛸ) {
            r0 = (ᲈᛷᛸᛸ) r9;
            int i = r0.ᲁᲈᛳᛸ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᲁᲈᛳᛸ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᲈᛷᛸᛸ(this, r9);
            }
        } else {
            r0 = new ᲈᛷᛸᛸ(this, r9);
        }
        Object obj2 = r0.ᲀᛵᛵᲁ;
        int i2 = r0.ᲁᲈᛳᛸ;
        ᛱᲇᛶ r4 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj2);
            r10 = new ᛸᲇᛶᛸ(this.ᲁᲈᛳᛸ);
            r0.ᛸᛳᛱᛷ = r10;
            r0.ᲁᲈᛳᛸ = 1;
            obj = r10.ᛶᛴᛵᲁ(r0);
            if (obj != r4) {
                r1 = r10;
                obj2 = obj;
                if (!((Boolean) obj2).booleanValue()) {
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
                r1.ᲇᛲᛲᛳ();
                if (ᲁᲈᲁᛶ()) {
                    ᛸᛳᛱᛷ();
                }
                handler = this.ᛴᛱᛲᛵ.getHandler();
                if (!this.ᛵᛷᛶ) {
                    this.ᛵᛷᛶ = true;
                    handler.post(this.ᛸᛳᛶᲁ);
                }
                r0.ᛸᛳᛱᛷ = r1;
                r0.ᲁᲈᛳᛸ = 2;
            }
            return r4;
        }
        if (i2 == 1) {
            r1 = r0.ᛸᛳᛱᛷ;
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj2);
            if (!((Boolean) obj2).booleanValue()) {
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            }
            r1.ᲇᛲᛲᛳ();
            if (ᲁᲈᲁᛶ()) {
                ᛸᛳᛱᛷ();
            }
            handler = this.ᛴᛱᛲᛵ.getHandler();
            if (!this.ᛵᛷᛶ && handler != null) {
                this.ᛵᛷᛶ = true;
                handler.post(this.ᛸᛳᛶᲁ);
            }
            r0.ᛸᛳᛱᛷ = r1;
            r0.ᲁᲈᛳᛸ = 2;
        } else {
            if (i2 != 2) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r1 = r0.ᛸᛳᛱᛷ;
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj2);
        }
        r10 = r1;
        r0.ᛸᛳᛱᛷ = r10;
        r0.ᲁᲈᛳᛸ = 1;
        obj = r10.ᛶᛴᛵᲁ(r0);
        if (obj != r4) {
            r1 = r10;
            obj2 = obj;
            if (!((Boolean) obj2).booleanValue()) {
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            }
            r1.ᲇᛲᛲᛳ();
            if (ᲁᲈᲁᛶ()) {
                ᛸᛳᛱᛷ();
            }
            handler = this.ᛴᛱᛲᛵ.getHandler();
            if (!this.ᛵᛷᛶ) {
                this.ᛵᛷᛶ = true;
                handler.post(this.ᛸᛳᛶᲁ);
            }
            r0.ᛸᛳᛱᛷ = r1;
            r0.ᲁᲈᛳᛸ = 2;
        }
        return r4;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:90:0x016c  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void ᛷᲈᛸᲀ(int i, ᛵᛲᛸ r20) {
        ᲀᛸᲁᛱ r2;
        ᲁᲀᛵᲀ r10;
        ᲀᛸᛱᲇ r4;
        ᲀᛸᲁᛱ r3;
        if (ᲁᲈᲁᛶ()) {
            ᛴᲀᛶᛷ r5 = r20.ᛸᛲᛵᲁ.ᛴᛱᛲᛵ;
            Object obj = r5.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᲇᲀᛴᛸ);
            if (obj == null) {
                obj = null;
            }
            Boolean bool = (Boolean) obj;
            if (this.ᲀᛵᛵᲁ == 1 && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool, Boolean.TRUE)) {
                Object obj2 = r5.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᲁᲈᛳᛸ);
                if (obj2 == null) {
                    obj2 = null;
                }
                ᛵᲈᛲᛴ r6 = (ᛵᲈᛲᛴ) obj2;
                if (r6 != null && (r3 = (ᲀᛸᲁᛱ) r6.ᲈᛵᲇᛶ) != null) {
                }
            } else if (this.ᲀᛵᛵᲁ == 2 && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool, Boolean.FALSE)) {
                Object obj3 = r5.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᲁᲈᛳᛸ);
                if (obj3 == null) {
                    obj3 = null;
                }
                ᛵᲈᛲᛴ r7 = (ᛵᲈᛲᛴ) obj3;
                if (r7 != null && (r2 = (ᲀᛸᲁᛱ) r7.ᲈᛵᲇᛶ) != null) {
                }
            }
            int i2 = r20.ᛴᛱᛲᛵ;
            ᛸᛴᲇ r8 = this.ᲁᲈᲁᛶ;
            Object[] objArr = 0;
            if (r8 != null) {
                AutofillId autofillId = this.ᛴᛱᛲᛵ.getAutofillId();
                ᛵᛲᛸ r9 = r20.ᲁᲈᛳᛸ();
                int i3 = r20.ᛴᛱᛲᛵ;
                if (r9 == null || (autofillId = r8.ᛱᛸᛷᛸ(r9.ᛴᛱᛲᛵ)) != null) {
                    ViewStructure viewStructureNewVirtualViewStructure = ((ContentCaptureSession) r8.ᛲᛲᛸᲈ).newVirtualViewStructure(autofillId, i3);
                    ᲁᲀᛵᲀ r11 = new ᲁᲀᛵᲀ(viewStructureNewVirtualViewStructure, objArr == true ? 1 : 0);
                    ᛵᲁᛲᲇ r12 = r20.ᛸᛲᛵᲁ;
                    ᲀᛳᛱᲇ r13 = ᛲᛵᲁᛷ.ᲁᛱᲀᲈ;
                    ᛴᲀᛶᛷ r14 = r12.ᛴᛱᛲᛵ;
                    if (r14.ᲇᛲᛲᛳ(r13)) {
                        r10 = null;
                    } else {
                        Bundle extras = viewStructureNewVirtualViewStructure.getExtras();
                        if (extras != null) {
                            extras.putLong("android.view.contentcapture.EventTimestamp", this.ᲁᛱᲇᛳ);
                            extras.putInt("android.view.ViewStructure.extra.EXTRA_VIEW_NODE_INDEX", i);
                        }
                        Object obj4 = r14.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᲇᲈᛷᲈ);
                        if (obj4 == null) {
                            obj4 = null;
                        }
                        String str = (String) obj4;
                        if (str != null) {
                            viewStructureNewVirtualViewStructure.setId(i3, null, null, str);
                        }
                        Object obj5 = r14.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛶᛲᲁᲀ);
                        if (obj5 == null) {
                            obj5 = null;
                        }
                        if (((Boolean) obj5) != null) {
                            viewStructureNewVirtualViewStructure.setClassName("android.widget.ViewGroup");
                        }
                        Object obj6 = r14.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛲᲀᛳᛶ);
                        if (obj6 == null) {
                            obj6 = null;
                        }
                        List list = (List) obj6;
                        if (list != null) {
                            viewStructureNewVirtualViewStructure.setClassName("android.widget.TextView");
                            viewStructureNewVirtualViewStructure.setText(ᛶᛱᛸᛷ.ᛶᛴᛵᲁ(list, "\n", null, 62));
                        }
                        Object obj7 = r14.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᲇᛵᲀᛷ);
                        if (obj7 == null) {
                            obj7 = null;
                        }
                        ᲇᛶᛷᛵ r15 = (ᲇᛶᛷᛵ) obj7;
                        if (r15 != null) {
                            viewStructureNewVirtualViewStructure.setClassName("android.widget.EditText");
                            viewStructureNewVirtualViewStructure.setText(r15);
                        }
                        Object obj8 = r14.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛶᛴᛵᲁ);
                        if (obj8 == null) {
                            obj8 = null;
                        }
                        List list2 = (List) obj8;
                        if (list2 != null) {
                            viewStructureNewVirtualViewStructure.setContentDescription(ᛶᛱᛸᛷ.ᛶᛴᛵᲁ(list2, "\n", null, 62));
                        }
                        Object obj9 = r14.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛶᛱᛳᛸ);
                        if (obj9 == null) {
                            obj9 = null;
                        }
                        if (((ᛶᛱᛶᛸ) obj9) != null) {
                            viewStructureNewVirtualViewStructure.setClassName("android.widget.Button");
                        }
                        ᲇᲁᛴᲇ r16 = ᛳᛴᛱᛸ.ᛶᛲᲁᲀ(r12);
                        if (r16 != null) {
                            ᛲᛵᲀᛲ r17 = r16.ᛶᛴᛵᲁ;
                            ᛵᛶᲀᛶ r18 = r17.ᲈᛵᲇᛶ;
                            ᛵᲇᛳᲀ r19 = r17.ᛲᛲᛸᲈ;
                            viewStructureNewVirtualViewStructure.setTextStyle(r19.ᲀᛵᛵᲁ() * r19.ᲈᛵᲇᛶ() * ᛲᛲᛳᛸ.ᲇᛲᛲᛳ(r18.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ), 0, 0, 0);
                        }
                        ᛴᛶᛴᲀ r21 = r20.ᛸᛲᛵᲁ();
                        if (r21 == null) {
                            r4 = ᲀᛸᛱᲇ.ᲇᛸᛵᛶ;
                        } else {
                            ᛴᛶᛴᲀ r22 = r21.ᛲᲈᛳᲀ().ᲁᛵᲀᛵ ? r21 : null;
                            if (r22 != null) {
                                r4 = r20.ᛶᛴᛵᲁ(r22);
                            } else {
                                r4 = ᲀᛸᛱᲇ.ᲇᛸᛵᛶ;
                            }
                        }
                        float f = r4.ᛶᛴᛵᲁ;
                        float f2 = r4.ᲈᛵᲇᛶ;
                        viewStructureNewVirtualViewStructure.setDimens((int) f, (int) f2, 0, 0, (int) (r4.ᲇᛲᛲᛳ - f), (int) (r4.ᛸᛲᛵᲁ - f2));
                        r10 = r11;
                    }
                } else {
                    r10 = null;
                }
            } else {
                r10 = null;
            }
            if (r10 != null) {
                this.ᛸᛳᛱᛷ.add(new ᛷᛱᛸᛷ(i2, this.ᲁᛱᲇᛳ, 1, r10));
            }
            List list3 = r20.ᛸᛳᛱᛷ((4 & 1) != 0 ? !r20.ᲈᛵᲇᛶ : false, (4 & 2) == 0);
            int size = list3.size();
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                Object obj10 = list3.get(i5);
                if (ᛲᛲᛸᲈ().ᛶᛴᛵᲁ(((ᛵᛲᛸ) obj10).ᛴᛱᛲᛵ)) {
                    ᛷᲈᛸᲀ(i4, (ᛵᛲᛸ) obj10);
                    i4++;
                }
            }
        }
    }

    @Override // yyds.ᛴᛵᛷᛸ
    public final void ᛸᛲᛵᲁ(ᛴᛶᛲᛲ r2) {
        this.ᲁᲈᲁᛶ = (ᛸᛴᲇ) this.ᛲᛲᛸᲈ.ᲈᛵᲇᛶ();
        ᛷᲈᛸᲀ(-1, this.ᛴᛱᛲᛵ.getSemanticsOwner().ᛶᛴᛵᲁ());
        ᛸᛳᛱᛷ();
    }

    public final void ᛸᛳᛱᛷ() {
        ᛸᛴᲇ r0 = this.ᲁᲈᲁᛶ;
        if (r0 != null) {
            ContentCaptureSession contentCaptureSession = (ContentCaptureSession) r0.ᛲᛲᛸᲈ;
            ArrayList arrayList = this.ᛸᛳᛱᛷ;
            if (arrayList.isEmpty()) {
                return;
            }
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ᛷᛱᛸᛷ r6 = (ᛷᛱᛸᛷ) arrayList.get(i);
                int i2 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(r6.ᲇᛲᛲᛳ);
                if (i2 == 0) {
                    ᲁᲀᛵᲀ r5 = r6.ᛸᛲᛵᲁ;
                    if (r5 != null) {
                        contentCaptureSession.notifyViewAppeared((ViewStructure) r5.ᛴᛱᛲᛵ);
                    }
                } else if (i2 != 1) {
                    ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                    return;
                } else {
                    AutofillId autofillId = r0.ᛱᛸᛷᛸ(r6.ᛶᛴᛵᲁ);
                    if (autofillId != null) {
                        contentCaptureSession.notifyViewDisappeared(autofillId);
                    }
                }
            }
            contentCaptureSession.notifyViewsDisappeared(((View) r0.ᲁᲈᲁᛶ).getAutofillId(), new long[]{Long.MIN_VALUE});
            arrayList.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ᲀᛵᛵᲁ(ᛵᛲᛸ r10, ᛵᛶᲁᛱ r11) {
        ᛶᛳᛸᛱ r0 = new ᛶᛳᛸᛱ((Object) r11, (Object) this, (byte) (0 == true ? 1 : 0));
        r10.getClass();
        List list = r10.ᛸᛳᛱᛷ((4 & 1) != 0 ? !r10.ᲈᛵᲇᛶ : false, (4 & 2) == 0);
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            if (ᛲᛲᛸᲈ().ᛶᛴᛵᲁ(((ᛵᛲᛸ) obj).ᛴᛱᛲᛵ)) {
                r0.ᛴᛱᛲᛵ(Integer.valueOf(i), obj);
                i++;
            }
        }
        List list2 = r10.ᛸᛳᛱᛷ((4 & 1) != 0 ? !r10.ᲈᛵᲇᛶ : false, (4 & 2) == 0);
        int size2 = list2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ᛵᛲᛸ r1 = (ᛵᛲᛸ) list2.get(i3);
            ᛲᲁᛸᛳ r2 = ᛲᛲᛸᲈ();
            int i4 = r1.ᛴᛱᛲᛵ;
            if (r2.ᛶᛴᛵᲁ(i4)) {
                ᛱᛲᛱᲀ r3 = this.ᛲᛴᲁᛷ;
                if (r3.ᛶᛴᛵᲁ(i4)) {
                    Object obj2 = r3.ᲈᛵᲇᛶ(i4);
                    if (obj2 == null) {
                        throw ᲁᛸᛵᛴ.ᲁᛱᲇᛳ("node not present in pruned tree before this change");
                    }
                    ᲀᛵᛵᲁ(r1, (ᛵᛶᲁᛱ) obj2);
                } else {
                    continue;
                }
            }
        }
    }

    public final void ᲁᲈᛳᛸ(ᛵᛲᛸ r8) {
        if (ᲁᲈᲁᛶ()) {
            this.ᛸᛳᛱᛷ.add(new ᛷᛱᛸᛷ(r8.ᛴᛱᛲᛵ, this.ᲁᛱᲇᛳ, 2, null));
            List list = r8.ᛸᛳᛱᛷ((4 & 1) != 0 ? !r8.ᲈᛵᲇᛶ : false, (4 & 2) == 0);
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ᲁᲈᛳᛸ((ᛵᛲᛸ) list.get(i));
            }
        }
    }

    public final boolean ᲁᲈᲁᛶ() {
        return this.ᲁᲈᲁᛶ != null;
    }

    @Override // yyds.ᛴᛵᛷᛸ
    public final void ᲈᛵᲇᛶ(ᛴᛶᛲᛲ r1) {
        ᲁᲈᛳᛸ(this.ᛴᛱᛲᛵ.getSemanticsOwner().ᛶᛴᛵᲁ());
        ᛸᛳᛱᛷ();
        this.ᲁᲈᲁᛶ = null;
    }
}
