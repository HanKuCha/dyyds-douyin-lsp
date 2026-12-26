package yyds;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛱᛶᛷ implements ᛸᛳᛸᛷ {
    public final /* synthetic */ ᛶᛷᛶᲁ ᛴᛱᛲᛵ;
    public final /* synthetic */ int ᛶᛴᛵᲁ;
    public final /* synthetic */ ᲁᛷᛸᲇ ᛸᛲᛵᲁ;
    public final /* synthetic */ Map ᲇᛲᛲᛳ;
    public final /* synthetic */ ᲀᛸᲁᛱ ᲇᛸᛵᛶ;
    public final /* synthetic */ int ᲈᛵᲇᛶ;

    public ᛲᛱᛶᛷ(int i, int i2, Map map, ᲁᛷᛸᲇ r4, ᲀᛸᲁᛱ r5, ᛶᛷᛶᲁ r6) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = i2;
        this.ᲇᛲᛲᛳ = map;
        this.ᛸᛲᛵᲁ = r4;
        this.ᲇᛸᛵᛶ = r5;
        this.ᛴᛱᛲᛵ = r6;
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
        this.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ(this.ᛴᛱᛲᛵ.ᲇᲈᛱᛵ);
    }
}
