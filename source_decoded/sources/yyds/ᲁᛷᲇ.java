package yyds;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛷᲇ implements PointerInputEventHandler {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public static final ᲁᛷᲇ ᲈᛵᲇᛶ = new ᲁᛷᲇ(0);
    public static final ᲁᛷᲇ ᲇᛲᛲᛳ = new ᲁᛷᲇ(1);
    public static final ᲁᛷᲇ ᛸᛲᛵᲁ = new ᲁᛷᲇ(2);
    public static final ᲁᛷᲇ ᲇᛸᛵᛶ = new ᲁᛷᲇ(3);
    public static final ᲁᛷᲇ ᛴᛱᛲᛵ = new ᲁᛷᲇ(4);

    public /* synthetic */ ᲁᛷᲇ(byte b) {
        this.ᛶᛴᛵᲁ = b;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(ᛶᛲᲇᛶ r5, ᛲᛲᛷ r6) {
        byte b = this.ᛶᛴᛵᲁ;
        ᛲᛲᛷ r0 = null;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛱᲇᛶ r2 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Object obj = ((ᛱᲇᛸᛱ) r5).ᛸᛸᛶᲈ(new ᛴᛶᛲᛱ(r0, (byte) 0), r6);
                return obj == r2 ? obj : r1;
            case 1:
                Object obj2 = ((ᛱᲇᛸᛱ) r5).ᛸᛸᛶᲈ(new ᛴᛶᛲᛱ(r0, (byte) 1), r6);
                return obj2 == r2 ? obj2 : r1;
            case 2:
                Object obj3 = ((ᛱᲇᛸᛱ) r5).ᛸᛸᛶᲈ(new ᛴᛶᛲᛱ(r0, (byte) 2), r6);
                return obj3 == r2 ? obj3 : r1;
            case 3:
                Object obj4 = ᛴᛵᛶᲁ.ᛸᛲᛵᲁ(r5, new ᛳᲇᲇᲀ((byte) 18), r6);
                return obj4 == r2 ? obj4 : r1;
            default:
                Object obj5 = ((ᛱᲇᛸᛱ) r5).ᛸᛸᛶᲈ(new ᛴᛶᛲᛱ(r0, (byte) 3), r6);
                return obj5 == r2 ? obj5 : r1;
        }
    }
}
