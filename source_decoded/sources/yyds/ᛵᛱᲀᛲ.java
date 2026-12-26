package yyds;

import android.app.Activity;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛱᲀᛲ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ long ᛶᛲᲁᲀ;
    public final /* synthetic */ long ᛷᲈᛸᲀ;
    public byte ᲀᛵᛵᲁ;
    public final /* synthetic */ Activity ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛵᛱᲀᛲ(long j, Activity activity, long j2, ᛲᛲᛷ r6) {
        super(2, r6);
        this.ᛷᲈᛸᲀ = j;
        this.ᲁᲈᛳᛸ = activity;
        this.ᛶᛲᲁᲀ = j2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004a, code lost:
    
        if (yyds.ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r9, r3, r8) == r0) goto L21;
     */
    @Override // yyds.ᛲᛲᛷᛲ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ᛲᛴᲁᛷ(Object obj) {
        ᛱᲇᛶ r0;
        byte b = this.ᲀᛵᛵᲁ;
        if (b == 0 || b == 1) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            do {
                boolean z = ᛱᲁᛷᲀ.ᛸᛲᛵᲁ;
                r0 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                if (!z && System.currentTimeMillis() < this.ᛷᲈᛸᲀ) {
                    this.ᲀᛵᛵᲁ = (byte) 1;
                } else if (!ᛱᲁᛷᲀ.ᛸᛲᛵᲁ) {
                    ᛳᛶᲈᲇ r9 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    ᛶᛴᛴᲇ r10 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                    ᛶᛱᲀᲁ r3 = new ᛶᛱᲀᲁ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, null);
                    this.ᲀᛵᛵᲁ = (byte) 2;
                }
            } while (ᛱᲈᛳᛲ.ᛸᛳᛱᛷ(1000L, this) != r0);
            return r0;
        }
        if (b != 2) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᛵᛱᲀᛲ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r9) {
        return new ᛵᛱᲀᛲ(this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, r9);
    }
}
