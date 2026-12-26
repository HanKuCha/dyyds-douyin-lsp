package yyds;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛸᲈᛳ implements PointerInputEventHandler {
    public final /* synthetic */ int ᛶᛴᛵᲁ;
    public final /* synthetic */ ᛶᛴᛶᛵ ᛸᛲᛵᲁ;
    public final /* synthetic */ ᛶᛴᛶᛵ ᲇᛲᛲᛳ;
    public final /* synthetic */ boolean ᲈᛵᲇᛶ;

    public ᲁᛸᲈᛳ(int i, boolean z, ᛶᛴᛶᛵ r3, ᛶᛴᛶᛵ r4) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = z;
        this.ᲇᛲᛲᛳ = r3;
        this.ᛸᛲᛵᲁ = r4;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(ᛶᛲᲇᛶ r7, ᛲᛲᛷ r8) {
        Object obj = ᲀᛷᛷᛱ.ᲁᲈᲁᛶ(r7, new ᲇᛶᲁᛶ(this.ᛶᛴᛵᲁ, this.ᲈᛵᲇᛶ, this.ᲇᛲᛲᛳ, this.ᛸᛲᛵᲁ, null), r8);
        return obj == ᛱᲇᛶ.ᛴᛱᛲᛵ ? obj : ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }
}
