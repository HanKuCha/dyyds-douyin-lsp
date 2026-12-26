package yyds;

import com.ss.android.ugc.awemes.WardDatabase;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛴᛶᛳ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ boolean ᛶᛲᲁᲀ;
    public final /* synthetic */ WardDatabase ᛷᲈᛸᲀ;
    public boolean ᲀᛵᛵᲁ;
    public final /* synthetic */ ᲀᛸᲁᛱ ᲁᛱᲇᛳ;
    public final /* synthetic */ boolean ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛴᛴᛶᛳ(WardDatabase wardDatabase, ᛲᛲᛷ r2, ᲀᛸᲁᛱ r3, boolean z, boolean z2) {
        super(2, r2);
        this.ᛷᲈᛸᲀ = wardDatabase;
        this.ᲁᲈᛳᛸ = z;
        this.ᛶᛲᲁᲀ = z2;
        this.ᲁᛱᲇᛳ = r3;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        boolean z = this.ᲀᛵᛵᲁ;
        if (z) {
            if (z) {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                return obj;
            }
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        ᲀᛸᲁᛱ r5 = this.ᲁᛱᲇᛳ;
        WardDatabase wardDatabase = this.ᛷᲈᛸᲀ;
        boolean z2 = this.ᛶᛲᲁᲀ;
        boolean z3 = this.ᲁᲈᛳᛸ;
        ᛲᛵᛲᛸ r2 = new ᛲᛵᛲᛸ(wardDatabase, null, r5, z2, z3);
        this.ᲀᛵᛵᲁ = true;
        Object obj2 = wardDatabase.ᛶᛲᲁᲀ(z3, r2, this);
        ᛱᲇᛶ r9 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        return obj2 == r9 ? r9 : obj2;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᛴᛴᛶᛳ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r8) {
        boolean z = this.ᛶᛲᲁᲀ;
        return new ᛴᛴᛶᛳ(this.ᛷᲈᛸᲀ, r8, this.ᲁᛱᲇᛳ, this.ᲁᲈᛳᛸ, z);
    }
}
