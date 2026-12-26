package yyds;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛸᛲᛳ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᲁᛸᛲᛶ ᛷᲈᛸᲀ;
    public final /* synthetic */ File ᲀᛵᛵᲁ;
    public final /* synthetic */ long ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲇᛸᛲᛳ(long j, File file, ᲁᛸᛲᛶ r4, ᛲᛲᛷ r5) {
        super(2, r5);
        this.ᲀᛵᛵᲁ = file;
        this.ᛷᲈᛸᲀ = r4;
        this.ᲁᲈᛳᛸ = j;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        ᛶᲇᛸᲇ r0 = ᛶᲇᛸᲇ.ᛶᛴᛵᲁ;
        Context context = this.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ;
        r0.getClass();
        return ᛶᲇᛸᲇ.ᲇᛸᛵᛶ(r0, this.ᲀᛵᛵᲁ, ᛶᲇᛸᲇ.ᛶᛴᛵᲁ(context), 0L, this.ᲁᲈᛳᛸ, 20);
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᲇᛸᛲᛳ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r8) {
        return new ᲇᛸᛲᛳ(this.ᲁᲈᛳᛸ, this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ, r8);
    }
}
