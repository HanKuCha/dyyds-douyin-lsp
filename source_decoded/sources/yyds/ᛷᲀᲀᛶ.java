package yyds;

import android.os.Process;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲀᲀᛶ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ long ᛷᲈᛸᲀ;
    public boolean ᲀᛵᛵᲁ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛷᲀᲀᛶ(long j, ᛲᛲᛷ r3) {
        super(2, r3);
        this.ᛷᲈᛸᲀ = j;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        boolean z = this.ᲀᛵᛵᲁ;
        if (z && !z) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        while (!ᛱᲁᛷᲀ.ᛸᛲᛵᲁ && System.currentTimeMillis() < this.ᛷᲈᛸᲀ) {
            this.ᲀᛵᛵᲁ = true;
            Object obj2 = ᛱᲈᛳᛲ.ᛸᛳᛱᛷ(1000L, this);
            ᛱᲇᛶ r0 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (obj2 == r0) {
                return r0;
            }
        }
        if (!ᛱᲁᛷᲀ.ᛸᛲᛵᲁ) {
            Process.killProcess(Process.myPid());
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᛷᲀᲀᛶ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r4) {
        return new ᛷᲀᲀᛶ(this.ᛷᲈᛸᲀ, r4);
    }
}
