package yyds;

import android.content.res.Resources;
import android.graphics.Rect;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛷᛸᲇ extends ᛵᲁᛴᛳ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ byte ᛲᛲᛸᲈ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲁᛷᛸᲇ(ᛶᲀᛸᛱ r1, ᛶᛴᛱᛸ r2, ᲇᲇᛱᛱ r3) {
        super(1);
        this.ᛲᛲᛸᲈ = (byte) 8;
        this.ᲁᲈᲁᛶ = r3;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        byte b = this.ᛲᛲᛸᲈ;
        ᛲᛸᛲᛶ r1 = ᛲᛸᛲᛶ.ᛲᛲᛸᲈ;
        ᛲᛸᛲᛶ r2 = ᛲᛸᛲᛶ.ᛴᛱᛲᛵ;
        byte b2 = 1;
        ᛲᛱᛴᲀ r7 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Object obj2 = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛶᲇᛱᛲ r15 = (ᛶᲇᛱᛲ) obj;
                ᲇᲇᛳᛳ r14 = (ᲇᲇᛳᛳ) obj2;
                if (r15.ᛶᲈᛸ() != Integer.MAX_VALUE) {
                    if (r15.ᛶᛴᛵᲁ().ᛶᛴᛵᲁ) {
                        r15.ᲁᛵᛵᛶ();
                    }
                    for (Map.Entry entry : ((HashMap) r15.ᛶᛴᛵᲁ().ᛴᛱᛲᛵ).entrySet()) {
                        r14.ᛶᛴᛵᲁ((ᛳᛵᛳᛷ) entry.getKey(), ((Number) entry.getValue()).intValue(), r15.ᛶᛲᲁᲀ());
                    }
                    for (ᛴᛶᛴᲀ r16 = r15.ᛶᛲᲁᲀ().ᛵᲇᛴᲇ; !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r16, ((ᛶᲇᛱᛲ) r14.ᛸᛲᛵᲁ).ᛶᛲᲁᲀ()); r16 = r16.ᛵᲇᛴᲇ) {
                        for (ᛳᛵᛳᛷ r3 : r14.ᲇᛲᛲᛳ(r16).keySet()) {
                            r14.ᛶᛴᛵᲁ(r3, r14.ᛸᛲᛵᲁ(r16, r3), r16);
                        }
                    }
                }
                return r7;
            case 1:
                return Boolean.valueOf(((ᛴᛵᛳᛷ) obj).ᲈᛸᲇᛴ(((ᛸᛱᛲᲀ) obj2).ᛶᛴᛵᲁ));
            case 2:
                ᛲᲈᛵᛵ r8 = (ᛲᲈᛵᛵ) obj;
                ᲈᛲᛵᛷ r17 = ((ᛱᲇᛶᛶ) obj2).ᛵᲇᛴᲇ;
                if (r17.getInsetsListener().ᛶᛲᲁᲀ.ᛲᛲᛸᲈ() > 0) {
                    ᛱᛲᛱᲀ r18 = ᛳᛳᛱᲇ.ᛶᛴᛵᲁ;
                    r8.ᛴᛱᛲᛵ = true;
                    ᛶᛷᛶᲁ r19 = r8.ᛸᛳᛱᛷ;
                    ᲇᲁᛴᛷ r0 = r19.ᛶᛵᛵᛷ();
                    if (ᛷᲀᲈᛶ.ᛶᛴᛵᲁ(r8.ᛲᛲᛸᲈ, 9223372034707292159L)) {
                        r8.ᛲᛲᛸᲈ = ᲁᛱᛶᛷ.ᛱᛸᛷᛸ(r0.ᲇᛲᛲᛳ(0L));
                        r8.ᲁᲈᲁᛶ = r0.ᲀᲈᛳᲁ();
                    }
                    r19.ᛱᲀᛲᲀ().ᛵᛸᛵᛴ.ᲈᛵᲇᛶ();
                    long j = r0.ᲀᲈᛳᲁ();
                    ᛴᲀᛶᛷ r110 = r17.getInsetsListener().ᲁᲈᛳᛸ;
                    int i = (int) (j >> 32);
                    int i2 = (int) (j & 4294967295L);
                    for (ᛱᛷᛵ r4 : ᛳᛳᛱᲇ.ᲈᛵᲇᛶ) {
                        ᲈᛲᲀᲈ r5 = (ᲈᛲᲀᲈ) r110.ᛲᛲᛸᲈ(r4);
                        ᛳᛳᛱᲇ.ᛶᛴᛵᲁ(r8, ((ᛱᛵᛸᲁ) r4).ᲇᛲᛲᛳ, r5.ᲁᲈᲁᛶ, i, i2);
                        if (((Boolean) r5.ᲈᛵᲇᛶ.getValue()).booleanValue()) {
                            ᛳᛳᛱᲇ.ᛶᛴᛵᲁ(r8, r5.ᛴᛱᛲᛵ, r5.ᲀᛵᛵᲁ, i, i2);
                            ᛳᛳᛱᲇ.ᛶᛴᛵᲁ(r8, r5.ᛲᛲᛸᲈ, r5.ᛷᲈᛸᲀ, i, i2);
                        }
                        ᛳᛳᛱᲇ.ᛶᛴᛵᲁ(r8, ((ᛱᛵᛸᲁ) r4).ᛸᛲᛵᲁ, r5.ᛸᛳᛱᛷ, i, i2);
                    }
                    ᛸᛱᛴᛸ r111 = r17.getInsetsListener().ᲁᛱᲇᛳ;
                    if (r111.ᛸᛳᛱᛷ()) {
                        ᛱᲀᲀᲈ r112 = r17.getInsetsListener().ᛲᛴᲁᛷ;
                        Object[] objArr = r111.ᛶᛴᛵᲁ;
                        int i3 = r111.ᲈᛵᲇᛶ;
                        for (int i4 = 0; i4 < i3; i4++) {
                            ᛶᛴᛶᛵ r6 = (ᛶᛴᛶᛵ) objArr[i4];
                            ᛶᛲᛷᛸ r9 = (ᛶᛲᛷᛸ) r112.get(i4);
                            Rect rect = (Rect) r6.getValue();
                            r8.ᛶᛴᛵᲁ(r9.ᲈᛵᲇᛶ(), rect.left);
                            r8.ᛶᛴᛵᲁ(r9.ᛸᛲᛵᲁ(), rect.top);
                            r8.ᛶᛴᛵᲁ(r9.ᲇᛲᛲᛳ(), rect.right);
                            r8.ᛶᛴᛵᲁ(r9.ᛶᛴᛵᲁ(), rect.bottom);
                        }
                    }
                }
                return r7;
            case 3:
                ((ᛶᲀᛳᛲ) obj2).ᛴᛱᛲᛵ = (ᛴᛵᛳᛷ) obj;
                return Boolean.TRUE;
            case 4:
                return Boolean.valueOf(((ᛱᛲᛱᲀ) obj2).ᛶᛴᛵᲁ(((ᛵᛲᛸ) obj).ᛴᛱᛲᛵ));
            case 5:
                return Boolean.valueOf(ᛳᛲᛵᲁ.ᛸᛳᛶᲁ((ᛵᛲᛸ) obj, (Resources) obj2));
            case 6:
                ᛸᛸᛲᛳ r113 = (ᛸᛸᛲᛳ) obj;
                ((ᲀᛸᲁᛱ) obj2).ᲁᲈᲁᛶ(r113);
                r113.ᛶᛴᛵᲁ();
                return r7;
            case 7:
                return new ᛴᛴᛴ((ᛶᛴᛱᛴ) obj2, b2);
            case 8:
                ᛶᛴᛱᛸ r114 = (ᛶᛴᛱᛸ) obj;
                if (!r114.ᲁᛵᲀᛵ) {
                    return r1;
                }
                if (r114.ᛵᲇᛴᲇ != null) {
                    ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("DragAndDropTarget self reference must be null at the start of a drag and drop session");
                }
                r114.ᛵᲇᛴᲇ = null;
                ᲇᲇᛱᛱ r115 = (ᲇᲇᛱᛱ) obj2;
                r115.ᛴᛱᛲᛵ = r115.ᛴᛱᛲᛵ;
                return r2;
            case 9:
                ᛶᛴᛱᛸ r116 = (ᛶᛴᛱᛸ) obj;
                if (!r116.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
                    return r1;
                }
                ᛶᛴᛱᛸ r10 = r116.ᛵᲇᛴᲇ;
                if (r10 != null) {
                    ᲁᛷᛸᲇ r11 = new ᲁᛷᛸᲇ((ᛶᲀᛸᛱ) obj2, (byte) 9);
                    if (r11.ᲁᲈᲁᛶ(r10) == r2) {
                        ᛴᛵᲈᛷ.ᲇᲈᛷᲈ(r10, r11);
                    }
                }
                r116.ᛵᲇᛴᲇ = null;
                r116.ᲈᛶᛱᛳ = null;
                return r2;
            case 10:
                if (ᛵᲈᛶᛷ.ᲈᛵᲇᛶ.compareAndSet(false, true)) {
                    ((ᲁᲁᛴ) obj2).ᛸᛳᛶᲁ(r7);
                }
                return r7;
            case 11:
                ᛲᲁᛷᛷ r117 = (ᛲᲁᛷᛷ) obj;
                ᛸᛷᲀᲁ r118 = (ᛸᛷᲀᲁ) obj2;
                ᲀᛱᛳᛷ r12 = r118.ᲁᲈᛳᛸ;
                if (r118.ᲁᛱᲇᛳ && r118.ᲈᛴᛱᲇ && r12 != null) {
                    ᛸᲀᲈᛷ r13 = r117.ᛸᛴᲈᛳ();
                    long j2 = r13.ᛸᛴᲈᛳ();
                    r13.ᛵᛷᛶ().ᛸᛳᛱᛷ();
                    try {
                        ((ᛸᲀᲈᛷ) ((ᛶᲀᛸᛱ) r13.ᲁᲈᲁᛶ).ᛲᛲᛸᲈ).ᛵᛷᛶ().ᛶᛴᛵᲁ(r12);
                        r118.ᲇᛲᛲᛳ(r117);
                    } finally {
                        r13.ᛵᛷᛶ().ᛲᛲᛸᲈ();
                        r13.ᛷᲀᛴᛱ(j2);
                    }
                } else {
                    r118.ᲇᛲᛲᛳ(r117);
                }
                return r7;
            case 12:
                ᛲᲁᛷᛷ r119 = (ᛲᲁᛷᛷ) obj;
                ᛱᲀᛱᲈ r20 = r119.ᛸᛴᲈᛳ().ᛵᛷᛶ();
                ᛶᲀᲇᲁ r120 = ((ᛱᲀᛲᛱ) obj2).ᛸᛳᛱᛷ;
                if (r120 != null) {
                    r120.ᛴᛱᛲᛵ(r20, (ᛸᛷᲀᲁ) r119.ᛸᛴᲈᛳ().ᛲᛲᛸᲈ);
                }
                return r7;
            case 13:
                ((ᛵᲈᛴᛳ) obj2).ᲈᛵᲇᛶ((ᛸᲇᛲᛴ) obj);
                return Boolean.TRUE;
            case 14:
                ᛳᛲᲇᲇ[] r21 = ᛸᛷᲀᲈ.ᛶᛴᛵᲁ;
                ((ᛳᛷᛴᛱ) obj).ᛶᛴᛵᲁ(ᛲᛵᲁᛷ.ᛶᛴᛵᲁ, Collections.singletonList((String) obj2));
                return r7;
            case 15:
                ᛱᲇᛶᛲ r121 = (ᛱᲇᛶᛲ) obj;
                ᛳᛸᛵᲈ r122 = (ᛳᛸᛵᲈ) obj2;
                r121.ᲇᛸᛵᛶ(r122.ᲈᛶᛱᛳ);
                r121.ᛴᛱᛲᛵ(r122.ᛵᲇᛴᲇ);
                r121.ᲇᛲᛲᛳ(r122.ᛸᛴᲈᛳ);
                r121.ᛸᛳᛱᛷ(0.0f);
                float f = r122.ᲈᛴᛱᲇ;
                if (r121.ᛷᲈᛸᲀ != f) {
                    r121.ᛴᛱᛲᛵ |= 32;
                    r121.ᛷᲈᛸᲀ = f;
                }
                float f2 = r122.ᛶᛱᛳᛸ;
                if (r121.ᲁᛱᲇᛳ != f2) {
                    r121.ᛴᛱᛲᛵ |= 2048;
                    r121.ᲁᛱᲇᛳ = f2;
                }
                r121.ᛲᛲᛸᲈ(r122.ᲇᲈᛷᲈ);
                ᛸᛴᲇᲈ r22 = r122.ᛳᲈᲁᛲ;
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r121.ᲇᲈᛱᛵ, r22)) {
                    r121.ᛴᛱᛲᛵ |= 8192;
                    r121.ᲇᲈᛱᛵ = r22;
                }
                boolean z = r122.ᛲᲀᛳᛶ;
                if (r121.ᛵᛷᛶ != z) {
                    r121.ᛴᛱᛲᛵ |= 16384;
                    r121.ᛵᛷᛶ = z;
                }
                long j3 = r122.ᲁᛵᛵᛶ;
                long j4 = r121.ᲁᲈᛳᛸ;
                int i5 = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
                if (!ᲈᛸᛷᛸ.ᛶᛴᛵᲁ(j4, j3)) {
                    r121.ᛴᛱᛲᛵ |= 64;
                    r121.ᲁᲈᛳᛸ = j3;
                }
                long j5 = r122.ᲇᲀᛴᛸ;
                if (!ᲈᛸᛷᛸ.ᛶᛴᛵᲁ(r121.ᛶᛲᲁᲀ, j5)) {
                    r121.ᛴᛱᛲᛵ |= 128;
                    r121.ᛶᛲᲁᲀ = j5;
                }
                byte b3 = r122.ᛱᛸᛷᛸ;
                if (r121.ᛵᲇᛴᲇ != b3) {
                    r121.ᛴᛱᛲᛵ |= 524288;
                    r121.ᛵᲇᛴᲇ = b3;
                }
                return r7;
            default:
                Throwable th = (Throwable) obj;
                ᛴᛶᛵᲁ r123 = (ᛴᛶᛵᲁ) obj2;
                ᛶᛴᛲᛵ r23 = r123.ᲁᲈᲁᛶ;
                if (r23 != null) {
                    r23.ᛲᛴᲁᛷ(th);
                }
                r123.ᲁᲈᲁᛶ = null;
                return r7;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᲁᛷᛸᲇ(Object obj, byte b) {
        super(1);
        this.ᛲᛲᛸᲈ = b;
        this.ᲁᲈᲁᛶ = obj;
    }
}
