package yyds;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛲᲈᛱ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᛶᛴᛶᛵ ᛲᛴᲁᛷ;
    public final /* synthetic */ ᛱᛳᛵᛴ ᛵᛷᛶ;
    public final /* synthetic */ List ᛶᛲᲁᲀ;
    public final /* synthetic */ int ᛷᲈᛸᲀ;
    public final /* synthetic */ long ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛶᛴᛶᛵ ᲁᛱᲇᛳ;
    public final /* synthetic */ List ᲁᲈᛳᛸ;
    public final /* synthetic */ ᛱᛳᛵᛴ ᲇᲈᛱᛵ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛳᛲᲈᛱ(long j, int i, List list, List list2, ᛶᛴᛶᛵ r6, ᛶᛴᛶᛵ r7, ᛱᛳᛵᛴ r8, ᛱᛳᛵᛴ r9, ᛲᛲᛷ r10) {
        super(2, r10);
        this.ᲀᛵᛵᲁ = j;
        this.ᛷᲈᛸᲀ = i;
        this.ᲁᲈᛳᛸ = list;
        this.ᛶᛲᲁᲀ = list2;
        this.ᲁᛱᲇᛳ = r6;
        this.ᛲᛴᲁᛷ = r7;
        this.ᲇᲈᛱᛵ = r8;
        this.ᛵᛷᛶ = r9;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        int i;
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        long j = this.ᲀᛵᛵᲁ;
        ᛸᛶᲀᛳ r3 = ᲈᲀᛳᛷ.ᛱᛸᛷᛸ(j);
        float f = r3.ᛶᛴᛵᲁ;
        float f2 = r3.ᲈᛵᲇᛶ / 100.0f;
        float f3 = r3.ᲇᛲᛲᛳ / 100.0f;
        Float f4 = new Float(f);
        Float f5 = new Float(f2);
        Float f6 = new Float(f3);
        ᛵᲈᛲᛷ r6 = new ᛵᲈᛲᛷ(f4, f5, f6);
        ᛶᛴᛶᛵ r10 = this.ᲁᛱᲇᛳ;
        ᛵᲈᛲᛷ r11 = (ᛵᲈᛲᛷ) r10.getValue();
        ᛲᛱᛴᲀ r12 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛶᛴᛶᛵ r13 = this.ᛲᛴᲁᛷ;
        if (r11 != null) {
            float fAbs = Math.abs(((Number) r11.ᛴᛱᛲᛵ).floatValue() - f4.floatValue());
            if (Math.min(fAbs, 360.0f - fAbs) <= 1.5f && Math.abs(((Number) r11.ᛲᛲᛸᲈ).floatValue() - f5.floatValue()) <= 0.02f && Math.abs(((Number) r11.ᲁᲈᲁᛶ).floatValue() - f6.floatValue()) <= 0.02f) {
                r13.setValue(Float.valueOf(ᲀᛷᛳᲇ.ᲇᛲᛲᛳ(j)));
                r10.setValue(r6);
                return r12;
            }
        }
        int i2 = 0;
        boolean z = f2 < 0.05f;
        int i3 = z ? this.ᛷᲈᛸᲀ - 1 : ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(ᛶᛵᲈ.ᲇᛵᲀᛷ(((f % 360.0f) / 360.0f) * 12.0f), 0, 11);
        if (z) {
            List list = this.ᲁᲈᛳᛸ;
            int size = list.size();
            float f7 = Float.POSITIVE_INFINITY;
            i = 0;
            while (i2 < size) {
                float fFloatValue = f3 - ((Number) list.get(i2)).floatValue();
                float f8 = fFloatValue * fFloatValue;
                if (f8 < f7) {
                    i = i2;
                    f7 = f8;
                }
                i2++;
            }
        } else {
            List list2 = this.ᛶᛲᲁᲀ;
            int size2 = list2.size();
            float f9 = Float.POSITIVE_INFINITY;
            i = 0;
            while (i2 < size2) {
                long j2 = j;
                float fFloatValue2 = f2 - ((Number) ((ᲇᲀᛶᛲ) list2.get(i2)).ᛴᛱᛲᛵ).floatValue();
                float fFloatValue3 = f3 - ((Number) ((ᲇᲀᛶᛲ) list2.get(i2)).ᛲᛲᛸᲈ).floatValue();
                float f10 = (fFloatValue3 * fFloatValue3) + (fFloatValue2 * fFloatValue2);
                if (f10 < f9) {
                    f9 = f10;
                    i = i2;
                }
                i2++;
                j = j2;
            }
        }
        this.ᲇᲈᛱᛵ.ᲁᲈᲁᛶ(i3);
        this.ᛵᛷᛶ.ᲁᲈᲁᛶ(i);
        r13.setValue(Float.valueOf(ᲀᛷᛳᲇ.ᲇᛲᛲᛳ(j)));
        r10.setValue(r6);
        return r12;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        ᛳᛲᲈᛱ r0 = (ᛳᛲᲈᛱ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2);
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        r0.ᛲᛴᲁᛷ(r1);
        return r1;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r13) {
        return new ᛳᛲᲈᛱ(this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, r13);
    }
}
