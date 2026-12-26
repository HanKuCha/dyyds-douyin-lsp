package yyds;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛲᛴᲈ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ long ᛶᛲᲁᲀ;
    public final /* synthetic */ Context ᛷᲈᛸᲀ;
    public final /* synthetic */ File ᲀᛵᛵᲁ;
    public final /* synthetic */ long ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛶᛲᛴᲈ(File file, Context context, long j, long j2, ᛲᛲᛷ r7) {
        super(2, r7);
        this.ᲀᛵᛵᲁ = file;
        this.ᛷᲈᛸᲀ = context;
        this.ᲁᲈᛳᛸ = j;
        this.ᛶᛲᲁᲀ = j2;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        ᛶᲇᛸᲇ r0 = ᛶᲇᛸᲇ.ᛶᛴᛵᲁ;
        r0.getClass();
        return ᛶᲇᛸᲇ.ᲇᛸᛵᛶ(r0, this.ᲀᛵᛵᲁ, ᛶᲇᛸᲇ.ᛶᛴᛵᲁ(this.ᛷᲈᛸᲀ), this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, 16);
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᛶᛲᛴᲈ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r10) {
        return new ᛶᛲᛴᲈ(this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, r10);
    }
}
