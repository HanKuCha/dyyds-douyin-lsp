package yyds;

import android.app.Activity;
import android.graphics.Typeface;
import android.os.StrictMode;
import android.util.Log;
import android.view.View;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲀᛱᲁ implements Runnable {
    public Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final Object ᲁᲈᲁᛶ;

    public ᛲᲀᛱᲁ(ᲇᛷᛱᛴ r1, ᛲᲀᛶᲇ r2, int i) {
        this.ᛴᛱᛲᛵ = (byte) 5;
        this.ᲁᲈᲁᛶ = r1;
        this.ᛲᛲᛸᲈ = r2;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0201  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        ᲇᛷᛱᛸ r2;
        ᛷᲀᛶᛳ r19;
        int i;
        int i2;
        byte b = this.ᛴᛱᛲᛵ;
        int i3 = 1;
        Object obj = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛱᛳᛷᛶ r0 = (ᛱᛳᛷᛶ) this.ᛲᛲᛸᲈ;
                ᛱᛳᲀᛳ r4 = (ᛱᛳᲀᛳ) obj;
                ᛳᛱᛶᲈ r1 = r4.ᲁᲈᲁᛶ;
                if (r1 != null && (r2 = r1.ᲀᛵᛵᲁ) != null) {
                    r2.ᛶᛴᛵᲁ(r1);
                }
                View view = (View) r4.ᛶᛲᲁᲀ;
                if (view != null && view.getWindowToken() != null) {
                    if (r0.ᲈᛵᲇᛶ()) {
                        r4.ᛶᛱᛳᛸ = r0;
                    } else if (r0.ᲇᛸᛵᛶ != null) {
                        r0.ᛸᛲᛵᲁ(0, 0, false, false);
                        r4.ᛶᛱᛳᛸ = r0;
                    }
                }
                r4.ᛳᲈᲁᛲ = null;
                break;
            case 1:
                ᲁᲈᛷᛶ r5 = (ᲁᲈᛷᛶ) obj;
                ᛱᛵᛴᛶ r3 = r5.ᲀᛵᛵᲁ;
                if (r3.ᛲᛲᛸᲈ == r5.ᲁᲈᲁᛶ) {
                    List list = r5.ᛲᛲᛸᲈ;
                    ᛷᲀᛶᛳ r6 = (ᛷᲀᛶᛳ) this.ᛲᛲᛸᲈ;
                    ᲀᛲᛳᲁ r7 = r5.ᛸᛳᛱᛷ;
                    r3.ᲇᛸᛵᛶ = list;
                    r3.ᛴᛱᛲᛵ = Collections.unmodifiableList(list);
                    ᛶᲀᛸᛱ r8 = r3.ᛶᛴᛵᲁ;
                    int[] iArr = (int[]) r6.ᲇᛸᛵᛶ;
                    ArrayList arrayList = (ArrayList) r6.ᛸᛲᛵᲁ;
                    int i4 = r6.ᛶᛴᛵᲁ;
                    ᛷᛲᛴᛵ r9 = (ᛷᛲᛴᛵ) r6.ᛲᛲᛸᲈ;
                    ᛲᲁᲀᛳ r10 = new ᛲᲁᲀᛳ(r8);
                    ArrayDeque arrayDeque = new ArrayDeque();
                    int i5 = r6.ᲈᛵᲇᛶ;
                    int size = arrayList.size() - 1;
                    int i6 = i5;
                    int i7 = i4;
                    while (size >= 0) {
                        ᛲᲈᛸᛷ r14 = (ᛲᲈᛸᛷ) arrayList.get(size);
                        int i8 = r14.ᛶᛴᛵᲁ;
                        int i9 = i3;
                        int i10 = r14.ᲇᛲᛲᛳ;
                        int i11 = i8 + i10;
                        int i12 = r14.ᲈᛵᲇᛶ;
                        int[] iArr2 = iArr;
                        int i13 = i12 + i10;
                        ArrayList arrayList2 = arrayList;
                        while (i7 > i11) {
                            i7--;
                            int i14 = iArr2[i7];
                            if ((i14 & 12) != 0) {
                                int i15 = i14 >> 4;
                                int i16 = i4;
                                ᲇᛱᛸᛴ r11 = ᛷᲀᛶᛳ.ᛴᛱᛲᛵ(arrayDeque, i15, false);
                                if (r11 != null) {
                                    int i17 = (i16 - r11.ᲈᛵᲇᛶ) - 1;
                                    r10.ᲇᛲᛲᛳ(i7, i17);
                                    if ((i14 & 4) != 0) {
                                        r9.ᲈᛴᛱᲇ(i7, i15);
                                        r10.ᲈᛵᲇᛶ(i17, i9);
                                    }
                                } else {
                                    boolean z = i9;
                                    arrayDeque.add(new ᲇᛱᛸᛴ(i7, (i16 - i7) - (z ? 1 : 0), z));
                                }
                                i4 = i16;
                            } else {
                                int i18 = i4;
                                if (r10.ᲈᛵᲇᛶ != 2 || (i2 = r10.ᲇᛲᛲᛳ) < i7 || i2 > i7 + 1) {
                                    r10.ᛶᛴᛵᲁ();
                                    r10.ᲇᛲᛲᛳ = i7;
                                    r10.ᛸᛲᛵᲁ = 1;
                                    r10.ᲈᛵᲇᛶ = (byte) 2;
                                } else {
                                    r10.ᛸᛲᛵᲁ++;
                                    r10.ᲇᛲᛲᛳ = i7;
                                }
                                i4 = i18 - 1;
                            }
                            i11 = i11;
                            i9 = 1;
                        }
                        while (i6 > i13) {
                            i6--;
                            int i19 = ((int[]) r6.ᛴᛱᛲᛵ)[i6];
                            if ((i19 & 12) != 0) {
                                int i20 = i19 >> 4;
                                r19 = r6;
                                ᲇᛱᛸᛴ r12 = ᛷᲀᛶᛳ.ᛴᛱᛲᛵ(arrayDeque, i20, true);
                                if (r12 == null) {
                                    arrayDeque.add(new ᲇᛱᛸᛴ(i6, i4 - i7, false));
                                } else {
                                    r10.ᲇᛲᛲᛳ((i4 - r12.ᲈᛵᲇᛶ) - 1, i7);
                                    if ((i19 & 4) != 0) {
                                        r9.ᲈᛴᛱᲇ(i20, i6);
                                        r10.ᲈᛵᲇᛶ(i7, 1);
                                    }
                                }
                            } else {
                                r19 = r6;
                                if (r10.ᲈᛵᲇᛶ != 1 || i7 < (i = r10.ᲇᛲᛲᛳ)) {
                                    r10.ᛶᛴᛵᲁ();
                                    r10.ᲇᛲᛲᛳ = i7;
                                    r10.ᛸᛲᛵᲁ = 1;
                                    r10.ᲈᛵᲇᛶ = (byte) 1;
                                } else {
                                    int i21 = r10.ᛸᛲᛵᲁ;
                                    if (i7 <= i + i21) {
                                        r10.ᛸᛲᛵᲁ = i21 + 1;
                                        r10.ᲇᛲᛲᛳ = Math.min(i7, i);
                                    } else {
                                        r10.ᛶᛴᛵᲁ();
                                        r10.ᲇᛲᛲᛳ = i7;
                                        r10.ᛸᛲᛵᲁ = 1;
                                        r10.ᲈᛵᲇᛶ = (byte) 1;
                                    }
                                }
                                i4++;
                            }
                            r6 = r19;
                        }
                        ᛷᲀᛶᛳ r110 = r6;
                        int i22 = i12;
                        int i23 = i8;
                        for (int i24 = 0; i24 < i10; i24++) {
                            if ((iArr2[i23] & 15) == 2) {
                                r9.ᲈᛴᛱᲇ(i23, i22);
                                r10.ᲈᛵᲇᛶ(i23, 1);
                            }
                            i23++;
                            i22++;
                        }
                        size--;
                        iArr = iArr2;
                        i3 = 1;
                        i6 = i12;
                        i7 = i8;
                        arrayList = arrayList2;
                        r6 = r110;
                    }
                    r10.ᛶᛴᛵᲁ();
                    r3.ᛶᛴᛵᲁ(r7);
                }
                break;
            case 2:
                Typeface typeface = (Typeface) obj;
                ᲈᲀᲇᲀ r13 = (ᲈᲀᲇᲀ) ((ᲁᲀᛵᲀ) this.ᛲᛲᛸᲈ).ᛴᛱᛲᛵ;
                if (r13 != null) {
                    r13.ᲈᛵᲇᛶ(typeface);
                }
                break;
            case 3:
                if (((ᲁᛸᲈᲁ) obj).ᲈᛵᲇᛶ) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    ((Runnable) this.ᛲᛲᛸᲈ).run();
                } catch (Throwable th) {
                    if (Log.isLoggable("GlideExecutor", 6)) {
                        Log.e("GlideExecutor", "Request threw uncaught throwable", th);
                        return;
                    }
                    return;
                }
                break;
            case 4:
                ((ᛶᛴᛲᛵ) this.ᛲᛲᛸᲈ).ᲀᲈᛳᲁ((ᛶᛴᛴᲇ) obj);
                break;
            case 5:
                ᛲᲀᛶᲇ r15 = (ᛲᲀᛶᲇ) this.ᛲᛲᛸᲈ;
                ᲇᛷᛱᛴ r16 = (ᲇᛷᛱᛴ) obj;
                ᛶᲇᛸᛵ r17 = r16.ᛸᛳᛶᲁ;
                if (r17 != null && r17.ᛶᛱᛳᛸ && !r15.ᛷᲈᛸᲀ && r15.ᲇᛸᛵᛶ.ᲈᛵᲇᛶ() != -1) {
                    ᛸᛲᛸᲈ itemAnimator = r16.ᛸᛳᛶᲁ.getItemAnimator();
                    if (itemAnimator == null || !itemAnimator.ᛴᛱᛲᛵ()) {
                        ArrayList arrayList3 = r16.ᲇᲈᛱᛵ;
                        int size2 = arrayList3.size();
                        for (int i25 = 0; i25 < size2; i25++) {
                            if (((ᛲᲀᛶᲇ) arrayList3.get(i25)).ᲁᲈᛳᛸ) {
                            }
                        }
                        r16.ᛶᛲᲁᲀ.ᛶᛲᲁᲀ();
                    }
                    r16.ᛸᛳᛶᲁ.post(this);
                    break;
                }
                break;
            case 6:
                ᲈᛵᛳᛲ r18 = (ᲈᛵᛳᛲ) obj;
                ᛴᛶᛲᛳ r20 = r18.ᲁᲈᲁᛶ;
                int i26 = 0;
                while (true) {
                    try {
                        ((Runnable) this.ᛲᛲᛸᲈ).run();
                    } catch (Throwable th2) {
                        ᛲᲈᛴᛵ.ᲁᲈᲁᛶ(th2, ᛲᛲᲈᛶ.ᛴᛱᛲᛵ);
                    }
                    Runnable runnable = r18.ᛶᲈᛸ();
                    if (runnable == null) {
                        break;
                    } else {
                        this.ᛲᛲᛸᲈ = runnable;
                        i26++;
                        if (i26 >= 16 && r20.ᲇᛵᲀᛷ(r18)) {
                            r20.ᛱᛸᛷᛸ(r18, this);
                            break;
                        }
                    }
                    break;
                }
                break;
            case 7:
                ((ᛴᛳᲇᲇ) this.ᛲᛲᛸᲈ).accept(obj);
                break;
            case 8:
                ((ᛶᛴᛲᛵ) obj).ᲀᲈᛳᲁ((ᛸᛷᲈᛲ) this.ᛲᛲᛸᲈ);
                break;
            default:
                ᲁᛱᛶᛷ.ᲀᲈᛳᲁ((Activity) this.ᛲᛲᛸᲈ, (View) obj);
                break;
        }
    }

    public /* synthetic */ ᛲᲀᛱᲁ(Object obj, Object obj2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᲁᲈᲁᛶ = obj;
        this.ᛲᛲᛸᲈ = obj2;
    }

    public /* synthetic */ ᛲᲀᛱᲁ(byte b, Object obj, Object obj2, boolean z) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
    }
}
