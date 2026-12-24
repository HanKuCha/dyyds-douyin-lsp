package yyds;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᲀᛶᛱᲀ implements ᛷᛲᲁᛶ {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᲀᛶᛱᲀ(ᛶᛴᛶᛳ r1, Activity activity, String str) {
        this.ᛴᛱᛲᛵ = (byte) 6;
        this.ᛲᛲᛸᲈ = activity;
        this.ᲁᲈᲁᛶ = str;
    }

    /* JADX WARN: Code duplicated, block: B:166:0x0330  */
    /* JADX WARN: Code duplicated, block: B:172:0x034e  */
    /* JADX WARN: Code duplicated, block: B:201:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0091 A[LOOP:0: B:13:0x005e->B:23:0x0091, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // yyds.ᛷᛲᲁᛶ
    public final Object ᲈᛵᲇᛶ() {
        List list;
        ᲁᛳᲁᛵ r1;
        long j;
        ᛶᛴᲁᲇ r14;
        byte b = 8;
        ᲀᲇᛶᲈ r3 = null;
        ᛸᛱᲇᛵVarArr = null;
        ᛸᛱᲇᛵ[] r4 = null;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛵᛷᛲᛱ r0 = (ᛵᛷᛲᛱ) this.ᛲᛲᛸᲈ;
                ᛸᛸᛲᛳ r15 = (ᛸᛸᛲᛳ) this.ᲁᲈᲁᛶ;
                ᛴᲈᲇᛴ r2 = r0.ᛵᲇᛴᲇ;
                ᲀᛷᛶᛲ r5 = r15.ᛴᛱᛲᛵ;
                r0.ᛳᲈᲁᛲ = r2.ᛶᛴᛵᲁ(r5.ᛸᛲᛵᲁ(), r5.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ, r15);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 1:
                ᲀᛳᛲᛴ r6 = (ᲀᛳᛲᛴ) this.ᛲᛲᛸᲈ;
                ᲈᲁᛴᲈ r16 = (ᲈᲁᛴᲈ) this.ᲁᲈᲁᛶ;
                r6.ᛴᛱᛲᛵ(r16);
                if (r6.ᛸᛳᛶᲁ == r16) {
                    r6.ᛸᛳᛶᲁ = null;
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 2:
                ᛸᛸᲁᛸ r7 = (ᛸᛸᲁᛸ) this.ᛲᛲᛸᲈ;
                Object obj = this.ᲁᲈᲁᛶ;
                ᛶᲁᲀᲁ r8 = r7.ᛴᛱᛲᛵ;
                ᛲᛶᲀ r9 = r8.ᲇᛲᛲᛳ;
                ᲁᛳᲁᛵ r10 = r9.ᲇᛲᛲᛳ();
                int i = 0;
                while (true) {
                    try {
                        if (i < r9.ᛲᛲᛸᲈ) {
                            if (r10.ᲁᲈᛳᛸ(i)) {
                                Object obj2 = r10.ᲁᛱᲇᛳ(i);
                                if (obj2 != obj) {
                                    ᛷᲇᛸᛲ r11 = obj2 instanceof ᛷᲇᛸᛲ ? (ᛷᲇᛸᛲ) obj2 : null;
                                    if ((r11 != null ? r11.ᛶᛴᛵᲁ : null) == obj) {
                                    }
                                }
                                ᲀᲇᛶᲈ r17 = new ᲀᲇᛶᲈ(i, null);
                                r10.ᲇᛲᛲᛳ();
                                r3 = r17;
                                if (r3 != null) {
                                    int i2 = r3.ᛶᛴᛵᲁ;
                                    Integer num = r3.ᲈᛵᲇᛶ;
                                    r1 = r9.ᲇᛲᛲᛳ();
                                    try {
                                        ArrayList arrayList = ᛳᲁᛲᲁ.ᲇᲀᛴᛸ(r1, i2, num);
                                        r1.ᲇᛲᛲᛳ();
                                        list = ᲈᛴᛱᛵ.ᲈᛵᛷᛶ(arrayList, r8.ᲇᛵᲀᛷ());
                                    } catch (Throwable th) {
                                        r1.ᲇᛲᛲᛳ();
                                        throw th;
                                    }
                                } else {
                                    list = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                                }
                                return new ᲇᛳᛶᲈ(list, r8.ᲇᲀᛴᛸ);
                            }
                            int[] iArr = r10.ᲈᛵᲇᛶ;
                            int i3 = i + 1;
                            int i4 = (i3 < r10.ᲇᛲᛲᛳ ? iArr[(i3 * 5) + 4] : r10.ᲇᛸᛵᛶ) - ᛵᲈᛲᲈ.ᛸᛲᛵᲁ(iArr, i);
                            int i5 = 0;
                            while (true) {
                                if (i5 >= i4) {
                                    i = i3;
                                } else {
                                    Object obj3 = r10.ᲁᲈᲁᛶ(i, i5);
                                    if (obj3 != obj) {
                                        ᛷᲇᛸᛲ r12 = obj3 instanceof ᛷᲇᛸᛲ ? (ᛷᲇᛸᛲ) obj3 : null;
                                        if ((r12 != null ? r12.ᛶᛴᛵᲁ : null) != obj) {
                                            i5++;
                                        }
                                    }
                                    r3 = new ᲀᲇᛶᲈ(i, Integer.valueOf(i5));
                                }
                            }
                        }
                        r10.ᲇᛲᛲᛳ();
                        if (r3 != null) {
                            int i6 = r3.ᛶᛴᛵᲁ;
                            Integer num2 = r3.ᲈᛵᲇᛶ;
                            r1 = r9.ᲇᛲᛲᛳ();
                            ArrayList arrayList2 = ᛳᲁᛲᲁ.ᲇᲀᛴᛸ(r1, i6, num2);
                            r1.ᲇᛲᛲᛳ();
                            list = ᲈᛴᛱᛵ.ᲈᛵᛷᛶ(arrayList2, r8.ᲇᛵᲀᛷ());
                        } else {
                            list = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                        }
                        return new ᲇᛳᛶᲈ(list, r8.ᲇᲀᛴᛸ);
                    } catch (Throwable th2) {
                        r10.ᲇᛲᛲᛳ();
                        throw th2;
                    }
                }
            case 3:
                ᲈᲀᲈᲀ r13 = (ᲈᲀᲈᲀ) this.ᛲᛲᛸᲈ;
                return r13.ᲈᛵᲇᛶ.ᛴᛱᛲᛵ(((ᲁᲇᲇᛲ) ((ᛳᛲᲇᲇ) this.ᲁᲈᲁᛶ)).ᛸᛳᛱᛷ, r13.ᛶᛴᛵᲁ);
            case 4:
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, (ᛷᲈᛱᲈ) this.ᛲᛲᛸᲈ, new ᛸᲁᛴᲇ((ᲀᛸᲁᛱ) this.ᲁᲈᲁᛶ, null, (byte) 3));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 5:
                ((ᛶᲀᛳᛲ) this.ᛲᛲᛸᲈ).ᛴᛱᛲᛵ = ᛶᛵᲈ.ᛲᛲᛸᲈ((ᛱᛵᲈᛸ) this.ᲁᲈᲁᛶ, ᛱᛳᲀᛱ.ᛶᛴᛵᲁ);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 6:
                Activity activity = (Activity) this.ᛲᛲᛸᲈ;
                String str = (String) this.ᲁᲈᲁᛶ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-172353287360512L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-172391942066176L);
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(Looper.myLooper(), Looper.getMainLooper())) {
                    ᛶᛴᛶᛳ.ᛶᛴᛵᲁ(activity, str);
                } else {
                    activity.runOnUiThread(new ᲈᲈᲁᲀ(activity, str, (byte) 11));
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 7:
                ᛷᛴ r18 = (ᛷᛴ) this.ᛲᛲᛸᲈ;
                Activity activity2 = (Activity) this.ᲁᲈᲁᛶ;
                String str2 = r18.ᛸᛲᛵᲁ;
                String str3 = r18.ᛶᛴᛵᲁ;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1023027394908160L))) {
                    String str4 = r18.ᲇᛸᛵᛶ;
                    if (str4 != null) {
                        str3 = str4;
                    }
                    ᛶᲀᲇᛶ.ᛵᲇᛴᲇ(activity2, str3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-432469391708160L));
                } else {
                    Map map = ᛷᛱᛱ.ᛶᛴᛵᲁ;
                    String str5 = r18.ᲈᛵᲇᛶ;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-624115127422976L);
                    ᛷᛱᛱ.ᲀᛵᛵᲁ(str3, str5, null, activity2);
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 8:
                ((ᲁᛵᲈᛶ) this.ᛲᛲᛸᲈ).ᛴᛱᛲᛵ.ᛶᛴᛵᲁ((ᲁᛸᛲᲀ) ((ᛶᲀᛳᛲ) this.ᲁᲈᲁᛶ).ᛴᛱᛲᛵ);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 9:
                ᲁᛵᲈᛶ r19 = (ᲁᛵᲈᛶ) this.ᛲᛲᛸᲈ;
                ᛸᛱᲇᛵ r110 = (ᛸᛱᲇᛵ) this.ᲁᲈᲁᛶ;
                try {
                    r19.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ(r110);
                    break;
                } catch (IOException e) {
                    ᛴᛸᲈᲀ r20 = ᲀᛲᲁᲈ.ᛶᛴᛵᲁ;
                    ᛴᛸᲈᲀ r21 = ᲀᛲᲁᲈ.ᛶᛴᛵᲁ;
                    String str6 = "Http2Connection.Listener failure for " + r19.ᲁᲈᲁᛶ;
                    r21.getClass();
                    Log.i("OkHttp", str6, e);
                    try {
                        r110.ᲇᛲᛲᛳ(2, e);
                        break;
                    } catch (IOException unused) {
                    }
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 10:
                ᲈᲁᲇᲀ r22 = (ᲈᲁᲇᲀ) this.ᛲᛲᛸᲈ;
                ᲁᛸᛲᲀ r111 = (ᲁᛸᛲᲀ) this.ᲁᲈᲁᛶ;
                ᛶᲀᛳᛲ r23 = new ᛶᲀᛳᛲ();
                ᲁᛵᲈᛶ r24 = r22.ᛲᛲᛸᲈ;
                synchronized (r24.ᲁᛵᛵᛶ) {
                    synchronized (r24) {
                        ᲁᛸᛲᲀ r25 = r24.ᲈᛴᛱᲇ;
                        ᲁᛸᛲᲀ r26 = new ᲁᛸᛲᲀ();
                        for (int i7 = 0; i7 < 10; i7++) {
                            if ((r25.ᛶᛴᛵᲁ & (1 << i7)) != 0) {
                                r26.ᲈᛵᲇᛶ(i7, r25.ᲈᛵᲇᛶ[i7]);
                            }
                        }
                        for (int i8 = 0; i8 < 10; i8++) {
                            if ((r111.ᛶᛴᛵᲁ & (1 << i8)) != 0) {
                                r26.ᲈᛵᲇᛶ(i8, r111.ᲈᛵᲇᛶ[i8]);
                            }
                        }
                        r23.ᛴᛱᛲᛵ = r26;
                        j = ((long) r26.ᛶᛴᛵᲁ()) - ((long) r25.ᛶᛴᛵᲁ());
                        if (j != 0 && !r24.ᛲᛲᛸᲈ.isEmpty()) {
                            r4 = (ᛸᛱᲇᛵ[]) r24.ᛲᛲᛸᲈ.values().toArray(new ᛸᛱᲇᛵ[0]);
                        }
                        r24.ᲈᛴᛱᲇ = (ᲁᛸᛲᲀ) r23.ᛴᛱᛲᛵ;
                        ᛵᛲᛳᛵ.ᲈᛵᲇᛶ(r24.ᛲᛴᲁᛷ, r24.ᲁᲈᲁᛶ + " onSettings", new ᲀᛶᛱᲀ(r24, r23, b));
                    }
                    try {
                        r24.ᲁᛵᛵᛶ.ᲈᛵᲇᛶ((ᲁᛸᛲᲀ) r23.ᛴᛱᛲᛵ);
                    } catch (IOException e2) {
                        r24.ᲈᛵᲇᛶ(2, 2, e2);
                    }
                    break;
                }
                if (r4 != null) {
                    for (ᛸᛱᲇᛵ r27 : r4) {
                        synchronized (r27) {
                            r27.ᲀᛵᛵᲁ += j;
                            if (j > 0) {
                                r27.notifyAll();
                            }
                            break;
                        }
                    }
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 11:
                View view = (View) this.ᛲᛲᛸᲈ;
                ᛵᛴᛶᛲ r112 = (ᛵᛴᛶᛲ) this.ᲁᲈᲁᛶ;
                ᛲᛱᛴᲀ r28 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                Map map2 = ᛶᲁᛶᛴ.ᛷᲈᛸᲀ;
                if (!map2.containsKey(view)) {
                    ᛳᛷᛸ r29 = new ᛳᛷᛸ(r112, (byte) 1);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1308548230811648L);
                    map2.put(view, new ᛸᛸᛳᲀ(r29));
                    view.addOnLayoutChangeListener(r29);
                    if (view.getVisibility() != 8) {
                        view.setVisibility(8);
                    }
                }
                return r28;
            case 12:
                ᲁᛴᛱᛵ r30 = (ᲁᛴᛱᛵ) this.ᛲᛲᛸᲈ;
                ᛱᲇᛴᛱ r113 = (ᛱᲇᛴᛱ) this.ᲁᲈᲁᛶ;
                if (((ᲁᛳᛸᛷ) r30.ᛴᛱᛲᛵ).get() == 0) {
                    r113.ᲈᛵᲇᛶ();
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 13:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.ᛲᛲᛸᲈ;
                AtomicReference atomicReference = (AtomicReference) this.ᲁᲈᲁᛶ;
                if (atomicBoolean.compareAndSet(false, true) && (r14 = (ᛶᛴᲁᲇ) atomicReference.get()) != null) {
                    r14.ᲈᛵᲇᛶ();
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 14:
                ᛷᛲᛱᲇ r31 = (ᛷᛲᛱᲇ) this.ᛲᛲᛸᲈ;
                ᲇᛸᲇᛶ r114 = (ᲇᛸᲇᛶ) this.ᲁᲈᲁᛶ;
                Object[] objArr = r31.ᲈᛵᲇᛶ;
                long[] jArr = r31.ᛶᛴᛵᲁ;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i9 = 0;
                    while (true) {
                        long j2 = jArr[i9];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i10 = 8 - ((~(i9 - length)) >>> 31);
                            for (int i11 = 0; i11 < i10; i11++) {
                                if ((255 & j2) < 128) {
                                    r114.ᲇᲈᛷᲈ(objArr[(i9 << 3) + i11]);
                                }
                                j2 >>= 8;
                            }
                            if (i10 == 8) {
                                if (i9 != length) {
                                    i9++;
                                }
                            }
                        } else if (i9 != length) {
                            i9++;
                        }
                    }
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 15:
                ᛵᛶᛱᛱ r32 = (ᛵᛶᛱᛱ) this.ᛲᛲᛸᲈ;
                String str7 = (String) this.ᲁᲈᲁᛶ;
                return ᛶᛵᲈ.ᛷᲈᛸᲀ(r32.ᛴᛱᛲᛵ.matcher(str7), 0, str7);
            case 16:
                ᛲᲈᲈᛱ.ᛸᛲᛵᲁ((ᲀᛸᛶᛱ) this.ᛲᛲᛸᲈ, (ᛷᛷᛳᛸ) this.ᲁᲈᲁᛶ);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            default:
                ᛱᲇᛵ.ᲁᲈᲁᛶ(ᛱᲇᛵ.ᛲᛲᛸᲈ, (Context) this.ᛲᛲᛸᲈ, null, ((ᛱᲈᲇᛳ) this.ᲁᲈᲁᛶ).ᛶᛴᛵᲁ(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-392616390168576L), 26);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
    }

    public /* synthetic */ ᲀᛶᛱᲀ(Object obj, Object obj2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
    }
}
