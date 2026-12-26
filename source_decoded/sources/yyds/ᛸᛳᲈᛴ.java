package yyds;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛳᲈᛴ implements ᛸᛳᛸᛷ {
    public final /* synthetic */ ᲀᛸᲁᛱ ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛷᲈᲁᛱ ᛴᛱᛲᛵ;
    public final /* synthetic */ int ᛶᛴᛵᲁ;
    public final /* synthetic */ ᲁᛷᛸᲇ ᛸᛲᛵᲁ;
    public final /* synthetic */ Map ᲇᛲᛲᛳ;
    public final /* synthetic */ ᛶᛸᲁᛶ ᲇᛸᛵᛶ;
    public final /* synthetic */ int ᲈᛵᲇᛶ;

    public ᛸᛳᲈᛴ(int i, int i2, Map map, ᲁᛷᛸᲇ r4, ᛶᛸᲁᛶ r5, ᛷᲈᲁᛱ r6, ᲀᛸᲁᛱ r7) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = i2;
        this.ᲇᛲᛲᛳ = map;
        this.ᛸᛲᛵᲁ = r4;
        this.ᲇᛸᛵᛶ = r5;
        this.ᛴᛱᛲᛵ = r6;
        this.ᛲᛲᛸᲈ = r7;
    }

    @Override // yyds.ᛸᛳᛸᛷ
    public final Map ᛶᛴᛵᲁ() {
        return this.ᲇᛲᛲᛳ;
    }

    @Override // yyds.ᛸᛳᛸᛷ
    public final ᲀᛸᲁᛱ ᛸᛲᛵᲁ() {
        return this.ᛸᛲᛵᲁ;
    }

    @Override // yyds.ᛸᛳᛸᛷ
    public final int ᲇᛲᛲᛳ() {
        return this.ᲈᛵᲇᛶ;
    }

    @Override // yyds.ᛸᛳᛸᛷ
    public final int ᲇᛸᛵᛶ() {
        return this.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛸᛳᛸᛷ
    public final void ᲈᛵᲇᛶ() {
        ᛷᛳᛱ r1;
        ᲀᛷᲈᲁ r0 = this.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ;
        boolean z = this.ᲇᛸᛵᛶ.ᲁᛱᲇᛳ();
        ᲀᛸᲁᛱ r2 = this.ᛲᛲᛸᲈ;
        if (!z || (r1 = ((ᛲᲁᲇᛲ) r0.ᛶᲈᛸ.ᲁᲈᲁᛶ).ᛳᛱᲈᛳ) == null) {
            r2.ᲁᲈᲁᛶ(((ᛲᲁᲇᛲ) r0.ᛶᲈᛸ.ᲁᲈᲁᛶ).ᲇᲈᛱᛵ);
        } else {
            r2.ᲁᲈᲁᛶ(r1.ᲇᲈᛱᛵ);
        }
    }
}
