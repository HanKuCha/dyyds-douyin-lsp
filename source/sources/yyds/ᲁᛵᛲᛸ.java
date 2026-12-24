package yyds;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᲁᛵᛲᛸ implements ᛱᲀᛶᲁ {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᲁᛵᛲᛸ(Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
    }

    @Override // yyds.ᛱᲀᛶᲁ
    public final Object ᲇᛸᛵᛶ(Object obj, Object obj2, Object obj3) {
        byte b = this.ᛴᛱᛲᛵ;
        ᛴᛶᛲᲀ r2 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
        ᛲᛱᛴᲀ r6 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Object obj4 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛶᲁᲀᲁ r1 = (ᛶᲁᲀᲁ) obj2;
                ((Integer) obj3).getClass();
                final long j = ((ᲀᛷᛳᲇ) ((ᛶᛱᛱᲈ) r1.ᲀᛵᛵᲁ(ᛶᛶᛷᛶ.ᛶᛴᛵᲁ)).ᲇᛳᛸᛱ.getValue()).ᛶᛴᛵᲁ;
                final ᛶᛴᛶᛵ r0 = (ᛶᛴᛶᛵ) ((ᛱᛷᛴᛷ) obj4).ᛸᛳᛱᛷ.getValue();
                ᛵᛲᲁᲈ r7 = ᛷᛴᛱᲀ.ᲇᛸᛵᛶ;
                Object obj5 = r1.ᛶᛲᲈᲈ();
                if (obj5 == r2) {
                    obj5 = ᲁᛷᲇ.ᛴᛱᛲᛵ;
                    r1.ᲇᛴᲈᲈ(obj5);
                }
                ᛶᲁᛵᛸ r8 = ᛵᛵᲈᛲ.ᛶᛴᛵᲁ(r7, (PointerInputEventHandler) obj5);
                boolean z = r1.ᛴᛱᛲᛵ(r0) | r1.ᲇᛸᛵᛶ(j);
                Object obj6 = r1.ᛶᛲᲈᲈ();
                if (z || obj6 == r2) {
                    obj6 = new ᲀᛸᲁᛱ() { // from class: yyds.ᲈᛸᛷᲁ
                        @Override // yyds.ᲀᛸᲁᛱ
                        public final Object ᲁᲈᲁᛶ(Object obj7) {
                            ᛲᲁᛷᛷ r3 = (ᛲᲁᛷᛷ) obj7;
                            ᛶᛴᛶᛵ r11 = r0;
                            float f = r11 != null ? ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(((Number) r11.getValue()).floatValue(), 0.0f, 1.0f) : 1.0f;
                            long j2 = j;
                            ᛲᲁᛷᛷ.ᛵᛷᛶ(r3, ᲀᛷᛳᲇ.ᲈᛵᲇᛶ(j2, ᲀᛷᛳᲇ.ᲇᛲᛲᛳ(j2) * f), 0L, 0L, 0.0f, null, 126);
                            return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                        }
                    };
                    r1.ᲇᛴᲈᲈ(obj6);
                }
                ᛵᲀᲇᲇ.ᛶᛴᛵᲁ(ᲀᛷᛷᛱ.ᛵᛷᛶ(r8, (ᲀᛸᲁᛱ) obj6), r1, 0);
                return r6;
            case 1:
                String str = (String) obj4;
                ᛶᲁᲀᲁ r3 = (ᛶᲁᲀᲁ) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if (r3.ᛶᛵ(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ᲀᛵᛴᛶ.ᛸᛲᛵᲁ(str, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, (ᛵᛶᲀᛶ) ((ᲈᛴᛸᛱ) r3.ᲀᛵᛵᲁ(ᲀᛲᛱᛶ.ᛶᛴᛵᲁ)).ᲇᛸᛵᛶ.getValue(), r3, 0, 131070);
                } else {
                    r3.ᛶᛱᛸᛲ();
                }
                return r6;
            case 2:
                ((ᛸᛲᲁᲀ) obj4).ᲁᲈᲁᛶ((Throwable) obj);
                return r6;
            case 3:
                ᛶᲁᲀᲁ r4 = (ᛶᲁᲀᲁ) obj2;
                ((Integer) obj3).getClass();
                r4.ᛷᲀᛸᛶ(-353972293);
                ((ᲁᛸᲁᛸ) obj4).getClass();
                r4.ᛷᲀᛸᛶ(1257603829);
                ᛶᲀᲇᛶ r5 = ᛶᲀᲇᛶ.ᲁᛵᛵᛶ;
                r4.ᲇᲈᛱᛵ(false);
                boolean z2 = r4.ᛴᛱᛲᛵ(r5);
                Object obj7 = r4.ᛶᛲᲈᲈ();
                if (z2 || obj7 == r2) {
                    obj7 = new ᛷᛶ();
                    r4.ᲇᛴᲈᲈ(obj7);
                }
                ᛷᛶ r9 = (ᛷᛶ) obj7;
                r4.ᲇᲈᛱᛵ(false);
                return r9;
            case 4:
                ᛴᛳᛲᛶ r10 = (ᛴᛳᛲᛶ) obj4;
                float fFloatValue = ((Float) obj).floatValue();
                float fFloatValue2 = ((Float) obj2).floatValue();
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                ᛴᲈᛴᛵ r11 = r10.ᲁᲈᛳᛸ;
                r11.ᲀᛵᛵᲁ = fFloatValue;
                r11.ᛷᲈᛸᲀ = fFloatValue2;
                r11.ᲁᲈᛳᛸ = zBooleanValue;
                r11.invalidate();
                r10.ᲁᛵᛵᛶ = zBooleanValue;
                r10.ᛶᛴᛵᲁ();
                return r6;
            case 5:
                ᲈᛶᛶᛳ r12 = (ᲈᛶᛶᛳ) obj4;
                ᲈᛶᛶᛳ.ᛸᛳᛱᛷ.set(r12, null);
                r12.ᲇᛸᛵᛶ(null);
                return r6;
            case 6:
                ((ᛵᲀᛸᲁ) obj4).ᲈᛵᲇᛶ();
                return r6;
            default:
                ᲁᛷᛷᛴ r13 = (ᲁᛷᛷᛴ) obj4;
                ᛶᲁᲀᲁ r14 = (ᛶᲁᲀᲁ) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-291345356296192L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-291358241198080L);
                if (r14.ᛶᛵ(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    r13.ᛴᛱᛲᛵ(r14, 0);
                } else {
                    r14.ᛶᛱᛸᛲ();
                }
                return r6;
        }
    }

    public /* synthetic */ ᲁᛵᛲᛸ(Object obj, Object obj2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
    }
}
