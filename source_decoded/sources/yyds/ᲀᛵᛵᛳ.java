package yyds;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛵᛵᛳ extends ᛸᛶᛶᛳ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ ᲈᛸᛵᲈ ᛲᛴᲁᛷ;
    public final /* synthetic */ ᛸᛵᛳᛳ ᛶᛲᲁᲀ;
    public ᲇᲇᛱᛱ ᛷᲈᛸᲀ;
    public ᛲᲈᲇᛷ ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᛱᲇᛳ;
    public boolean ᲁᲈᛳᛸ;
    public final /* synthetic */ long ᲇᲈᛱᛵ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲀᛵᛵᛳ(ᛸᛵᛳᛳ r1, Object obj, ᲈᛸᛵᲈ r3, long j, ᛲᛲᛷ r6) {
        super(1, r6);
        this.ᛶᛲᲁᲀ = r1;
        this.ᲁᛱᲇᛳ = obj;
        this.ᛲᛴᲁᛷ = r3;
        this.ᲇᲈᛱᛵ = j;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        ᛲᲈᲇᛷ r1;
        ᲇᲇᛱᛱ r0;
        ᲈᛸᛵᲈ r2 = this.ᛲᛴᲁᛷ;
        boolean z = this.ᲁᲈᛳᛸ;
        byte b = 1;
        ᛸᛵᛳᛳ r9 = this.ᛶᛲᲁᲀ;
        try {
            if (!z) {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                r9.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ = (ᛴᛸᲁᛴ) ᛱᲈᛳᛲ.ᛸᛲᛵᲁ.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ(this.ᲁᛱᲇᛳ);
                r9.ᲇᛲᛲᛳ.setValue(r2.ᲇᛲᛲᛳ);
                r9.ᲈᛵᲇᛶ.setValue(Boolean.TRUE);
                ᛲᲈᲇᛷ r3 = r9.ᛶᛴᛵᲁ;
                ᛲᲈᲇᛷ r10 = new ᛲᲈᲇᛷ(r3.ᛴᛱᛲᛵ, r3.ᛲᛲᛸᲈ.getValue(), ᛳᛱᛶᛸ.ᲁᲈᲁᛶ(r3.ᲁᲈᲁᛶ), r3.ᛸᛳᛱᛷ, Long.MIN_VALUE, r3.ᛷᲈᛸᲀ);
                ᲇᲇᛱᛱ r11 = new ᲇᲇᛱᛱ();
                long j = this.ᲇᲈᛱᛵ;
                ᛳᲈᲁᛲ r4 = new ᛳᲈᲁᛲ(r9, r10, r11, b);
                this.ᲀᛵᛵᲁ = r10;
                this.ᛷᲈᛸᲀ = r11;
                this.ᲁᲈᛳᛸ = true;
                Object obj2 = ᛶᛵᲈ.ᲈᛵᲇᛶ(r10, r2, j, r4, this);
                ᛱᲇᛶ r5 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                if (obj2 == r5) {
                    return r5;
                }
                r1 = r10;
                r0 = r11;
            } else {
                if (!z) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                r0 = this.ᛷᲈᛸᲀ;
                r1 = this.ᲀᛵᛵᲁ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            }
            int i = r0.ᛴᛱᛲᛵ ? 1 : 2;
            ᛲᲈᲇᛷ r6 = r9.ᛶᛴᛵᲁ;
            r6.ᲁᲈᲁᛶ.ᛸᛲᛵᲁ();
            r6.ᛸᛳᛱᛷ = Long.MIN_VALUE;
            r9.ᲈᛵᲇᛶ.setValue(Boolean.FALSE);
            return new ᛳᲇᲈᛲ(r1, i, b);
        } catch (CancellationException e) {
            ᛲᲈᲇᛷ r7 = r9.ᛶᛴᛵᲁ;
            r7.ᲁᲈᲁᛶ.ᛸᛲᛵᲁ();
            r7.ᛸᛳᛱᛷ = Long.MIN_VALUE;
            r9.ᲈᛵᲇᛶ.setValue(Boolean.FALSE);
            throw e;
        }
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        ᲈᛸᛵᲈ r3 = this.ᛲᛴᲁᛷ;
        long j = this.ᲇᲈᛱᛵ;
        return new ᲀᛵᛵᛳ(this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, r3, j, (ᛲᛲᛷ) obj).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }
}
