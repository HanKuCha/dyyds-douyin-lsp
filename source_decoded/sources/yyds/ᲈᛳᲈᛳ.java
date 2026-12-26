package yyds;

import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛳᲈᛳ implements Runnable {
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public ᲈᛳᲈᛳ(ᲁᲀᛵᲀ r1, int i) {
        this.ᛴᛱᛲᛵ = (byte) 0;
    }

    private final void ᛶᛴᛵᲁ() {
    }

    /* JADX WARN: Code duplicated, block: B:215:0x03fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:216:0x0400 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:217:0x0402  */
    /* JADX WARN: Code duplicated, block: B:218:0x0409  */
    /* JADX WARN: Code duplicated, block: B:219:0x040e  */
    /* JADX WARN: Code duplicated, block: B:221:0x0417  */
    /* JADX WARN: Code duplicated, block: B:222:0x041e  */
    /* JADX WARN: Code duplicated, block: B:223:0x0423  */
    /* JADX WARN: Code duplicated, block: B:225:0x043d  */
    /* JADX WARN: Code duplicated, block: B:227:0x0443  */
    /* JADX WARN: Code duplicated, block: B:229:0x0447  */
    /* JADX WARN: Code duplicated, block: B:233:0x0464  */
    /* JADX WARN: Code duplicated, block: B:250:0x049b  */
    /* JADX WARN: Code duplicated, block: B:252:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:255:0x04cd A[Catch: Exception -> 0x04df, TryCatch #1 {Exception -> 0x04df, blocks: (B:253:0x04a9, B:255:0x04cd, B:257:0x04d7, B:260:0x04dc), top: B:327:0x04a9 }] */
    /* JADX WARN: Code duplicated, block: B:256:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:259:0x04db  */
    /* JADX WARN: Code duplicated, block: B:264:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:266:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:269:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:313:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:351:0x0448 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:223:0x0423, please report this as an issue */
    @Override // java.lang.Runnable
    public final void run() {
        long j;
        long j2;
        Integer num;
        int iIntValue;
        long j3;
        long j4;
        ᛵᛲᲇᛸ r0;
        Object objInvoke;
        ᛲᛸᲀᛵ r1;
        Object obj;
        Integer num2;
        int iIntValue2;
        Object[] objArr;
        ᛴᛳᲁᛳ r2;
        Object obj2;
        int i;
        ᛵᛲᲇᛸ r3;
        Integer num3;
        int i2;
        int iOrdinal;
        String str;
        int length;
        int i3;
        int i4;
        Object obj3;
        Object obj4;
        Object obj5;
        int i5;
        Object objInvoke2 = null;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return;
            case 1:
                try {
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (ᛵᲁᛲᛱ.ᲇᛲᛲᛳ()) {
                        ᛵᲁᛲᛱ.ᛶᛴᛵᲁ().ᛸᛲᛵᲁ();
                        break;
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            case 2:
                ᛶᲀᛸᲁ r4 = ᛶᲀᛸᲁ.ᛲᛲᛸᲈ;
                r4.getClass();
                if (ᛶᲀᛸᲁ.ᲁᛵᲀᛵ) {
                    Object obj6 = ᛶᲀᛸᲁ.ᲁᛱᲇᛳ.get();
                    ViewGroup viewGroup = (ViewGroup) ᛶᲀᛸᲁ.ᛲᛴᲁᛷ.get();
                    if (obj6 == null || viewGroup == null || !viewGroup.isAttachedToWindow() || !viewGroup.isShown()) {
                        ᛶᲀᛸᲁ.ᛸᛲᛱᲀ(r4, null, 2);
                        return;
                    }
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    int i6 = 0;
                    Object obj7 = ᛳᛲᛴᲀ.ᲁᛵᛵᛶ(viewGroup, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-993976236118016L), new Object[0]);
                    if (obj7 != null) {
                        j = -1027240757825536L;
                        String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-994023480758272L);
                        Object[] objArr2 = new Object[0];
                        try {
                            int i7 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                            ᛷᛲᛴᛵ r5 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj7);
                            j2 = 1500;
                            try {
                                ((ᛷᛵᲁᛶ) r5.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r6 = r5.ᛳᲈᲁᛲ();
                                r6.ᛸᛲᛵᲁ();
                                r6.ᲈᛵᲇᛶ = str2;
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                                ᛴᛳᲁᛳ r7 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r6.ᛶᛴᛵᲁ());
                                Object obj8 = r7 != null ? r7.ᛶᲈᛸ(Arrays.copyOf(objArr2, 0)) : null;
                                if (!(obj8 instanceof Integer)) {
                                    obj8 = null;
                                }
                                num = (Integer) obj8;
                            } catch (Exception e) {
                                e = e;
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e);
                                num = null;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            j2 = 1500;
                        }
                        iIntValue = num != null ? num.intValue() : 0;
                        break;
                    } else {
                        j2 = 1500;
                        iIntValue = 0;
                        j = -1027240757825536L;
                    }
                    ᛱᛵᛸᛷ r8 = ᛶᲀᛸᲁ.ᛶᛷᛷᛶ(viewGroup);
                    if (r8 == null) {
                        j3 = 45000;
                    } else {
                        ᛱᛵᛸᛷ r9 = ᛶᲀᛸᲁ.ᲇᲈᛷᲈ;
                        if (r9 == null) {
                            ᛶᲀᛸᲁ.ᲇᲈᛷᲈ = r8;
                            j3 = 45000;
                        } else {
                            int i8 = r8.ᛶᛴᛵᲁ;
                            int i9 = r9.ᛶᛴᛵᲁ;
                            j3 = 45000;
                            if (i8 > i9 || r8.ᲈᛵᲇᛶ > r9.ᲈᛵᲇᛶ || ((i8 == i9 && r8.ᲇᛲᛲᛳ < r9.ᲇᛲᛲᛳ) || ((i5 = r9.ᲇᛸᛵᛶ) != Integer.MIN_VALUE && r8.ᲇᛸᛵᛶ > i5))) {
                                ᛶᲀᛸᲁ.ᲇᲈᛷᲈ = r8;
                                ᛶᲀᛸᲁ.ᛳᲈᲁᛲ = 0L;
                                ᛶᲀᛸᲁ.ᛲᲀᛳᛶ = 0;
                                ᛶᲀᛸᲁ.ᛵᲇᛴᲇ = jElapsedRealtime;
                            }
                        }
                    }
                    ᛲᛵᛸᛸ r10 = ᛶᲀᛸᲁ.ᛸᛲᲁᲀ(obj6);
                    if (r10 == null) {
                        ᛶᲀᛸᲁ.ᛵᛸᛵᛴ("读取作品列表状态失败");
                        return;
                    }
                    ᛲᲇᛱᛶ r11 = r10.ᲇᛲᛲᛳ;
                    ᛲᲇᛱᛶ r12 = ᛶᲀᛸᲁ.ᲈᛴᛱᲇ;
                    if (r12 == null) {
                        ᛶᲀᛸᲁ.ᲈᛴᛱᲇ = r11;
                    } else if (!r11.equals(r12)) {
                        ᛶᲀᛸᲁ.ᲈᛴᛱᲇ = r11;
                        ᛶᲀᛸᲁ.ᛶᛱᛳᛸ = null;
                        ᛶᲀᛸᲁ.ᛸᛴᲈᛳ = 0L;
                        ᛶᲀᛸᲁ.ᛳᲈᲁᛲ = 0L;
                        ᛶᲀᛸᲁ.ᛲᲀᛳᛶ = 0;
                        ᛶᲀᛸᲁ.ᛵᲇᛴᲇ = jElapsedRealtime;
                    }
                    if (jElapsedRealtime - ᛶᲀᛸᲁ.ᛵᲇᛴᲇ >= j3) {
                        String str3 = "主页作品到底: timeout count=" + iIntValue;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                        if (str3.length() != 0) {
                            int length2 = str3.length();
                            while (i6 < length2) {
                                int i10 = i6 + 2000;
                                if (i10 > length2) {
                                    i10 = length2;
                                }
                                String strSubstring = str3.substring(i6, i10);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                                i6 = i10;
                            }
                        }
                        ᛶᲀᛸᲁ.ᛵᛸᛵᛴ("加载超时，请稍后重试");
                        return;
                    }
                    Class cls = Integer.TYPE;
                    if (iIntValue > 0 && iIntValue != ᛶᲀᛸᲁ.ᲈᛶᛱᛳ) {
                        try {
                            j4 = -940602677530624L;
                            try {
                                viewGroup.getClass().getMethod(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-994152329777152L), cls).invoke(viewGroup, Integer.valueOf(iIntValue - 1));
                                ᛶᲀᛸᲁ.ᲈᛶᛱᛳ = iIntValue;
                                obj5 = ᛵᛲᲇᛸ.ᛲᛲᛸᲈ;
                            } catch (Throwable th) {
                                th = th;
                                obj5 = new ᛴᲇᛴᛶ(th);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            j4 = -940602677530624L;
                        }
                        Throwable th3 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj5);
                        if (th3 != null) {
                            String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-994251114024960L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str4, th3);
                        }
                        ᛵᛲᲇᛸ r13 = ᛵᛲᲇᛸ.ᲁᲈᲁᛶ;
                        if (obj5 instanceof ᛴᲇᛴᛶ) {
                            obj5 = r13;
                        }
                        r0 = (ᛵᛲᲇᛸ) obj5;
                        break;
                    } else {
                        j4 = -940602677530624L;
                        r0 = ᛵᛲᲇᛸ.ᛴᛱᛲᛵ;
                    }
                    if (r0 == ᛵᛲᲇᛸ.ᲁᲈᲁᛶ) {
                        ᛶᲀᛸᲁ.ᛵᛸᛵᛴ("启动平滑滚动失败");
                        return;
                    }
                    boolean z = r0 == ᛵᛲᲇᛸ.ᛲᛲᛸᲈ;
                    if (r10.ᲈᛵᲇᛶ) {
                        ᛶᲀᛸᲁ.ᛷᲇᛲᛷ(ᲈᛲᲈᛸ.ᲁᲈᲁᛶ);
                        ᛶᲀᛸᲁ.ᲇᛳᛸᛱ();
                        return;
                    }
                    if (r10.ᛶᛴᛵᲁ) {
                        ᛶᲀᛸᲁ.ᛳᲈᲁᛲ = 0L;
                        ᛶᲀᛸᲁ.ᛲᲀᛳᛶ = 0;
                        boolean z2 = z || !ᛶᲀᛸᲁ.ᛳᲁᲇ(viewGroup);
                        if (iIntValue > 0) {
                            ᛱᛵᛸᛷ r14 = ᛶᲀᛸᲁ.ᲇᲈᛷᲈ;
                            if (r14 != null) {
                                int i11 = r14.ᲈᛵᲇᛶ;
                                Integer numValueOf = Integer.valueOf(i11);
                                if (i11 < 0) {
                                    numValueOf = null;
                                }
                                if (numValueOf != null) {
                                    iIntValue2 = numValueOf.intValue();
                                } else {
                                    obj = ᛳᛲᛴᲀ.ᲁᛵᛵᛶ(viewGroup, "getLayoutManager", new Object[0]);
                                    if (obj != null) {
                                        objArr = new Object[0];
                                        try {
                                            int i12 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                            ᛷᛲᛴᛵ r15 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                                            ((ᛷᛵᲁᛶ) r15.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                            ᛱᛱᛷᛲ r16 = r15.ᛳᲈᲁᛲ();
                                            r16.ᛸᛲᛵᲁ();
                                            r16.ᲈᛵᲇᛶ = "findLastVisibleItemPosition";
                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                            r2 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r16.ᛶᛴᛵᲁ());
                                            if (r2 != null) {
                                                obj2 = r2.ᛶᲈᛸ(Arrays.copyOf(objArr, 0));
                                            } else {
                                                obj2 = null;
                                            }
                                            if (!(obj2 instanceof Integer)) {
                                                obj2 = null;
                                            }
                                            num2 = (Integer) obj2;
                                        } catch (Exception e3) {
                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e3);
                                            num2 = null;
                                        }
                                    } else {
                                        num2 = null;
                                    }
                                    if (num2 != null) {
                                        iIntValue2 = num2.intValue();
                                    }
                                }
                                i = iIntValue - 9;
                                if (i < 0) {
                                    i = 0;
                                }
                                if (iIntValue2 < i) {
                                }
                            } else {
                                obj = ᛳᛲᛴᲀ.ᲁᛵᛵᛶ(viewGroup, "getLayoutManager", new Object[0]);
                                if (obj != null) {
                                    objArr = new Object[0];
                                    int i13 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                    ᛷᛲᛴᛵ r17 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                                    ((ᛷᛵᲁᛶ) r17.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                    ᛱᛱᛷᛲ r18 = r17.ᛳᲈᲁᛲ();
                                    r18.ᛸᛲᛵᲁ();
                                    r18.ᲈᛵᲇᛶ = "findLastVisibleItemPosition";
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                    r2 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r18.ᛶᛴᛵᲁ());
                                    if (r2 != null) {
                                        obj2 = r2.ᛶᲈᛸ(Arrays.copyOf(objArr, 0));
                                    } else {
                                        obj2 = null;
                                    }
                                    if (!(obj2 instanceof Integer)) {
                                        obj2 = null;
                                    }
                                    num2 = (Integer) obj2;
                                } else {
                                    num2 = null;
                                }
                                if (num2 != null) {
                                    iIntValue2 = num2.intValue();
                                    i = iIntValue - 9;
                                    if (i < 0) {
                                        i = 0;
                                    }
                                    if (iIntValue2 < i) {
                                    }
                                }
                            }
                            if (z2) {
                                ᛶᲀᛸᲁ.ᛷᲇᛲᛷ(ᲈᛲᲈᛸ.ᛲᛲᛸᲈ);
                                ᛶᲀᛸᲁ.ᲇᛳᛸᛱ();
                                return;
                            }
                            break;
                        } else if (z2) {
                            ᛶᲀᛸᲁ.ᛷᲇᛲᛷ(ᲈᛲᲈᛸ.ᛲᛲᛸᲈ);
                            ᛶᲀᛸᲁ.ᲇᛳᛸᛱ();
                            return;
                        }
                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᛶᲀᛸᲁ.ᛶᛱᛳᛸ, r11)) {
                            r1 = ᛲᛸᲀᛵ.ᛴᛱᛲᛵ;
                        } else {
                            long j5 = ᛶᲀᛸᲁ.ᛸᛴᲈᛳ;
                            if (j5 == 0 || jElapsedRealtime - j5 >= j2) {
                                ᛶᲀᛸᲁ.ᛸᛴᲈᛳ = jElapsedRealtime;
                                ᛶᲀᛸᲁ.ᛶᛱᛳᛸ = r11;
                                String str5 = "主页作品到底: request next page modelCount=" + r11.ᛶᛴᛵᲁ;
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                                if (str5.length() != 0) {
                                    int length3 = str5.length();
                                    while (i6 < length3) {
                                        int i14 = i6 + 2000;
                                        if (i14 > length3) {
                                            i14 = length3;
                                        }
                                        String strSubstring2 = str5.substring(i6, i14);
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                                        i6 = i14;
                                    }
                                }
                                try {
                                    Method method = ᛶᲀᛸᲁ.ᛳᲁᲇ;
                                    if (method == null) {
                                        throw new IllegalArgumentException("Required value was null.".toString());
                                    }
                                    objInvoke = method.invoke(obj6, null);
                                    Throwable th4 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(objInvoke);
                                    if (th4 == null) {
                                        r1 = ᛲᛸᲀᛵ.ᛲᛲᛸᲈ;
                                    } else {
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("主页作品到底: 请求下一页失败", th4);
                                        ᛶᲀᛸᲁ.ᛲᛲᛸᲈ.getClass();
                                        ᛶᲀᛸᲁ.ᛵᛸᛵᛴ("加载下一页失败");
                                        r1 = ᛲᛸᲀᛵ.ᲁᲈᲁᛶ;
                                    }
                                } catch (Throwable th5) {
                                    objInvoke = new ᛴᲇᛴᛶ(th5);
                                }
                            } else {
                                r1 = ᛲᛸᲀᛵ.ᛴᛱᛲᛵ;
                            }
                        }
                        int iOrdinal2 = r1.ordinal();
                        if (iOrdinal2 == 0) {
                            ᛶᲀᛸᲁ.ᛷᲇᛲᛷ(z2 ? ᲈᛲᲈᛸ.ᛲᛲᛸᲈ : ᲈᛲᲈᛸ.ᲁᲈᲁᛶ);
                        } else {
                            if (iOrdinal2 != 1) {
                                if (iOrdinal2 != 2) {
                                    ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                                    return;
                                }
                                return;
                            }
                            ᛶᲀᛸᲁ.ᛷᲇᛲᛷ(z2 ? ᲈᛲᲈᛸ.ᛲᛲᛸᲈ : ᲈᛲᲈᛸ.ᲁᲈᲁᛶ);
                        }
                        ᛶᲀᛸᲁ.ᲇᛳᛸᛱ();
                        return;
                    }
                    ᛶᲀᛸᲁ.ᛷᲇᛲᛷ(ᲈᛲᲈᛸ.ᛲᛲᛸᲈ);
                    if (z || !ᛶᲀᛸᲁ.ᛳᲁᲇ(viewGroup)) {
                        ᛶᲀᛸᲁ.ᲇᛳᛸᛱ();
                        return;
                    }
                    long j6 = ᛶᲀᛸᲁ.ᛳᲈᲁᛲ;
                    if (j6 == 0) {
                        ᛶᲀᛸᲁ.ᛳᲈᲁᛲ = jElapsedRealtime;
                        ᛶᲀᛸᲁ.ᛲᲀᛳᛶ = 0;
                        j6 = jElapsedRealtime;
                    }
                    if (jElapsedRealtime - j6 >= 4000 && jElapsedRealtime - ᛶᲀᛸᲁ.ᛵᲇᛴᲇ >= 4000) {
                        ᛶᲀᛸᲁ.ᛵᛸᛵᛴ("页面尾部没有继续移动");
                        return;
                    }
                    int height = (viewGroup.getHeight() * 3) / 4;
                    int i15 = height < 1 ? 1 : height;
                    ViewParent viewParent = ᛶᲀᛸᲁ.ᛵᛱᛲᛴ(viewGroup);
                    if (viewParent != null) {
                        try {
                            Method method2 = ᛶᲀᛸᲁ.ᛸᲁᲈᲀ;
                            Object objInvoke3 = method2 != null ? method2.invoke(viewParent, 0, Integer.valueOf(i15)) : null;
                            if (objInvoke3 instanceof Integer) {
                                objInvoke2 = (Integer) objInvoke3;
                            }
                            break;
                        } catch (Throwable th6) {
                            objInvoke2 = new ᛴᲇᛴᛶ(th6);
                        }
                        Throwable th7 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(objInvoke2);
                        if (th7 != null) {
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("主页作品到底: 计算外层剩余滚动距离失败", th7);
                        }
                        if (ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(objInvoke2) != null || (num3 = (Integer) objInvoke2) == null) {
                            r3 = ᛵᛲᲇᛸ.ᲁᲈᲁᛶ;
                        } else {
                            i2 = ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(num3.intValue(), 0, i15);
                        }
                        iOrdinal = r3.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal != 1) {
                                if (iOrdinal == 2) {
                                    ᛶᲀᛸᲁ.ᛵᛸᛵᛴ("补齐页面尾部失败");
                                    return;
                                } else {
                                    ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                                    return;
                                }
                            }
                            i4 = ᛶᲀᛸᲁ.ᛲᲀᛳᛶ + 1;
                            ᛶᲀᛸᲁ.ᛲᲀᛳᛶ = i4;
                            if (i4 > 8) {
                                ᛶᲀᛸᲁ.ᛵᛸᛵᛴ("页面尾部没有继续移动");
                                return;
                            } else {
                                ᛶᲀᛸᲁ.ᲇᛳᛸᛱ();
                                return;
                            }
                        }
                        str = "主页作品到底: finished count=" + iIntValue;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                        if (str.length() != 0) {
                            length = str.length();
                            while (i6 < length) {
                                i3 = i6 + 2000;
                                if (i3 > length) {
                                    i3 = length;
                                }
                                String strSubstring3 = str.substring(i6, i3);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring3);
                                i6 = i3;
                            }
                        }
                        viewGroup.performHapticFeedback(4);
                        if (ᛶᲀᛸᲁ.ᲇᲈᛱᛵ.get() == null) {
                            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("已到作品底部");
                        }
                        ᛶᲀᛸᲁ.ᛸᛲᛱᲀ(r4, ᲈᛲᲈᛸ.ᛸᛳᛱᛷ, 1);
                        return;
                    }
                    i2 = 0;
                    if (viewParent == null || i2 <= 0) {
                        if (viewGroup.canScrollVertically(1)) {
                            try {
                                viewGroup.getClass().getMethod("smoothScrollBy", cls, cls).invoke(viewGroup, 0, Integer.valueOf(i15));
                                obj3 = ᛵᛲᲇᛸ.ᛲᛲᛸᲈ;
                            } catch (Throwable th8) {
                                obj3 = new ᛴᲇᛴᛶ(th8);
                            }
                            Throwable th9 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj3);
                            if (th9 != null) {
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("主页作品到底: final smoothScrollBy failed", th9);
                            }
                            ᛵᛲᲇᛸ r19 = ᛵᛲᲇᛸ.ᲁᲈᲁᛶ;
                            if (obj3 instanceof ᛴᲇᛴᛶ) {
                                obj3 = r19;
                            }
                            r3 = (ᛵᛲᲇᛸ) obj3;
                        } else {
                            r3 = ᛵᛲᲇᛸ.ᛴᛱᛲᛵ;
                        }
                        break;
                    } else {
                        Method method3 = ᛶᲀᛸᲁ.ᲈᛴᛸᲀ;
                        if (method3 == null) {
                            r3 = ᛵᛲᲇᛸ.ᲁᲈᲁᛶ;
                        } else {
                            try {
                                method3.invoke(viewParent, 0, Integer.valueOf(i2));
                                obj4 = ᛵᛲᲇᛸ.ᛲᛲᛸᲈ;
                            } catch (Throwable th10) {
                                obj4 = new ᛴᲇᛴᛶ(th10);
                            }
                            Throwable th11 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj4);
                            if (th11 != null) {
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("主页作品到底: 外层平滑滚动失败", th11);
                            }
                            ᛵᛲᲇᛸ r20 = ᛵᛲᲇᛸ.ᲁᲈᲁᛶ;
                            if (obj4 instanceof ᛴᲇᛴᛶ) {
                                obj4 = r20;
                            }
                            r3 = (ᛵᛲᲇᛸ) obj4;
                        }
                        break;
                    }
                    iOrdinal = r3.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal != 1) {
                            if (iOrdinal == 2) {
                                ᛶᲀᛸᲁ.ᛵᛸᛵᛴ("补齐页面尾部失败");
                                return;
                            } else {
                                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                                return;
                            }
                        }
                        i4 = ᛶᲀᛸᲁ.ᛲᲀᛳᛶ + 1;
                        ᛶᲀᛸᲁ.ᛲᲀᛳᛶ = i4;
                        if (i4 > 8) {
                            ᛶᲀᛸᲁ.ᛵᛸᛵᛴ("页面尾部没有继续移动");
                            return;
                        } else {
                            ᛶᲀᛸᲁ.ᲇᛳᛸᛱ();
                            return;
                        }
                    }
                    str = "主页作品到底: finished count=" + iIntValue;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                    if (str.length() != 0) {
                        length = str.length();
                        while (i6 < length) {
                            i3 = i6 + 2000;
                            if (i3 > length) {
                                i3 = length;
                            }
                            String strSubstring4 = str.substring(i6, i3);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring4);
                            i6 = i3;
                        }
                    }
                    viewGroup.performHapticFeedback(4);
                    if (ᛶᲀᛸᲁ.ᲇᲈᛱᛵ.get() == null) {
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("已到作品底部");
                    }
                    ᛶᲀᛸᲁ.ᛸᛲᛱᲀ(r4, ᲈᛲᲈᛸ.ᛸᛳᛱᛷ, 1);
                    return;
                }
                return;
            default:
                ᛶᲀᛸᲁ.ᛲᛲᛸᲈ.getClass();
                if (ᛶᲀᛸᲁ.ᲁᛵᛵᛶ) {
                    Object obj9 = ᛶᲀᛸᲁ.ᲁᛳᛵᲀ.get();
                    if (obj9 == null) {
                        ᛶᲀᛸᲁ.ᲇᛱᲈᛵ("主页已关闭");
                        return;
                    }
                    ᛶᛷᛳᲀ r21 = ᛶᲀᛸᲁ.ᛶᛱᛸᛲ(obj9, true);
                    if (r21 == null) {
                        ᛶᲀᛸᲁ.ᲇᛱᲈᛵ("读取作品列表失败");
                        return;
                    }
                    List list = r21.ᛶᛴᛵᲁ;
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    if (list.size() > ᛶᲀᛸᲁ.ᲇᲀᛴᛸ) {
                        ᛶᲀᛸᲁ.ᲇᲀᛴᛸ = list.size();
                        ᛶᲀᛸᲁ.ᛱᛸᛷᛸ = jElapsedRealtime2;
                        ᛶᲀᛸᲁ.ᲇᛵᲀᛷ = 0L;
                    }
                    ᛶᲀᛸᲁ.ᛶᲈᛸ(r21);
                    if (!r21.ᲈᛵᲇᛶ) {
                        ᛶᲀᛸᲁ.ᲇᛱᲈᛵ(null);
                        return;
                    }
                    if (jElapsedRealtime2 - ᛶᲀᛸᲁ.ᛱᛸᛷᛸ >= 45000) {
                        ᛶᲀᛸᲁ.ᲇᛱᲈᛵ("加载超时，已保留当前 " + list.size() + " 个作品");
                        return;
                    }
                    if (r21.ᲇᛲᛲᛳ) {
                        Handler handler = ᛶᲀᛸᲁ.ᲁᲈᲁᛶ;
                        ᲈᛳᲈᛳ r22 = ᛶᲀᛸᲁ.ᛸᲀᲇᛲ;
                        handler.removeCallbacks(r22);
                        handler.postDelayed(r22, 450L);
                        return;
                    }
                    long j7 = ᛶᲀᛸᲁ.ᲇᛵᲀᛷ;
                    if (j7 == 0 || jElapsedRealtime2 - j7 >= 1500) {
                        ᛶᲀᛸᲁ.ᲇᛵᲀᛷ = jElapsedRealtime2;
                        try {
                            Method method4 = ᛶᲀᛸᲁ.ᛳᲁᲇ;
                            if (method4 != null) {
                                objInvoke2 = method4.invoke(obj9, null);
                            }
                        } catch (Throwable th12) {
                            objInvoke2 = new ᛴᲇᛴᛶ(th12);
                        }
                        Throwable th13 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(objInvoke2);
                        if (th13 != null) {
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("主页批量下载: 请求下一页失败", th13);
                            ᛶᲀᛸᲁ.ᛲᛲᛸᲈ.getClass();
                            ᛶᲀᛸᲁ.ᲇᛱᲈᛵ("加载下一页失败");
                            return;
                        }
                        break;
                    }
                    Handler handler2 = ᛶᲀᛸᲁ.ᲁᲈᲁᛶ;
                    ᲈᛳᲈᛳ r23 = ᛶᲀᛸᲁ.ᛸᲀᲇᛲ;
                    handler2.removeCallbacks(r23);
                    handler2.postDelayed(r23, 450L);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ᲈᛳᲈᛳ(byte b) {
        this.ᛴᛱᛲᛵ = b;
    }
}
