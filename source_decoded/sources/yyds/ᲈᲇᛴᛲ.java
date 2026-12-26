package yyds;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲇᛴᛲ implements ᛷᲁᲈᲈ {
    public final /* synthetic */ Serializable ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᲈᲇᛴᛲ(Serializable serializable, Object obj, Object obj2, Object obj3, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = serializable;
        this.ᲁᲈᲁᛶ = obj;
        this.ᛸᛳᛱᛷ = obj2;
        this.ᲀᛵᛵᲁ = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00a8  */
    @Override // yyds.ᛷᲁᲈᲈ
    public final Object ᛸᛲᛵᲁ(Object obj, ᛲᛲᛷ r10) {
        ᛱᲇᛴᛸ r0;
        byte b = this.ᛴᛱᛲᛵ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        byte b2 = 1;
        Serializable serializable = this.ᛲᛲᛸᲈ;
        byte b3 = 0;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (r10 instanceof ᛱᲇᛴᛸ) {
                    r0 = (ᛱᲇᛴᛸ) r10;
                    int i = r0.ᛶᛲᲁᲀ;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        r0.ᛶᛲᲁᲀ = i - Integer.MIN_VALUE;
                    } else {
                        r0 = new ᛱᲇᛴᛸ(this, r10);
                    }
                } else {
                    r0 = new ᛱᲇᛴᛸ(this, r10);
                }
                Object obj2 = r0.ᛷᲈᛸᲀ;
                int i2 = r0.ᛶᛲᲁᲀ;
                if (i2 == 0) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj2);
                    ᛵᛳᛵᛶ r11 = (ᛵᛳᛵᛶ) ((ᛶᲀᛳᛲ) serializable).ᛴᛱᛲᛵ;
                    if (r11 != null) {
                        r11.ᲇᛲᛲᛳ(new ᛷᛲᛲᛶ("Child of the scoped flow was cancelled", b3));
                        r0.ᛸᛳᛱᛷ = this;
                        r0.ᲀᛵᛵᲁ = obj;
                        r0.ᛶᛲᲁᲀ = 1;
                        Object obj3 = r11.ᛶᛱᛳᛸ(r0);
                        ᛱᲇᛶ r2 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                        if (obj3 == r2) {
                            return r2;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = r0.ᲀᛵᛵᲁ;
                    this = r0.ᛸᛳᛱᛷ;
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj2);
                }
                ((ᛶᲀᛳᛲ) this.ᛲᛲᛸᲈ).ᛴᛱᛲᛵ = ᛸᲁᲇᛱ.ᛵᛷᛶ(1, null, (ᛷᲈᛱᲈ) this.ᲁᲈᲁᛶ, new ᛶᛱᛱᛲ((ᛲᛸᛶᛲ) this.ᛸᛳᛱᛷ, (ᛷᲁᲈᲈ) this.ᲀᛵᛵᲁ, obj, null));
                return r1;
            default:
                ᲇᛵᲈᛷ r9 = (ᲇᛵᲈᛷ) obj;
                ᛷᛷᛳᛸ r12 = (ᛷᛷᛳᛸ) this.ᛸᛳᛱᛷ;
                ᛷᛷᛳᛸ r3 = (ᛷᛷᛳᛸ) this.ᲁᲈᲁᛶ;
                ᛷᛷᛳᛸ r4 = (ᛷᛷᛳᛸ) serializable;
                if (r9 instanceof ᛸᛳᛶᛱ) {
                    r4.ᛴᛱᛲᛵ++;
                } else if ((r9 instanceof ᲈᲇᛲᛶ) || (r9 instanceof ᲇᛳᛷᛸ)) {
                    r4.ᛴᛱᛲᛵ--;
                } else if (r9 instanceof ᛵᛷᲇᲁ) {
                    r3.ᛴᛱᛲᛵ++;
                } else if (r9 instanceof ᛸᛴᲀᛵ) {
                    r3.ᛴᛱᛲᛵ--;
                } else if (r9 instanceof ᲈᲈᲇᛴ) {
                    r12.ᛴᛱᛲᛵ++;
                } else if (r9 instanceof ᛲᲇᲀᲇ) {
                    r12.ᛴᛱᛲᛵ--;
                }
                boolean z = r4.ᛴᛱᛲᛵ > 0;
                boolean z2 = r3.ᛴᛱᛲᛵ > 0;
                boolean z3 = r12.ᛴᛱᛲᛵ > 0;
                ᲁᲈᛱᛶ r8 = (ᲁᲈᛱᛶ) this.ᲀᛵᛵᲁ;
                if (r8.ᛵᲇᛴᲇ != z) {
                    r8.ᛵᲇᛴᲇ = z;
                    b3 = 1;
                }
                if (r8.ᛸᛴᲈᛳ != z2) {
                    r8.ᛸᛴᲈᛳ = z2;
                    b3 = 1;
                }
                if (r8.ᲈᛴᛱᲇ != z3) {
                    r8.ᲈᛴᛱᲇ = z3;
                } else {
                    b2 = b3;
                }
                if (b2 != 0) {
                    ᛶᛱᛱᛸ.ᲇᲈᛱᛵ(r8);
                }
                return r1;
        }
    }
}
