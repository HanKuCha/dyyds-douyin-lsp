package yyds;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛷᛲᛱ implements PointerInputEventHandler {
    public final /* synthetic */ ᛶᛴᛶᛵ ᛶᛴᛵᲁ;

    public ᛷᛷᛲᛱ(ᛶᛴᛶᛵ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(ᛶᛲᲇᛶ r3, ᛲᛲᛷ r4) {
        Object obj = ᛴᛵᛶᲁ.ᛸᛲᛵᲁ(r3, new ᛶᛵᲀᛳ(this.ᛶᛴᛵᲁ, (byte) 2), r4);
        return obj == ᛱᲇᛶ.ᛴᛱᛲᛵ ? obj : ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }
}
