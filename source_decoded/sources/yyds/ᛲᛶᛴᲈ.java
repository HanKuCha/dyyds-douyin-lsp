package yyds;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛶᛴᲈ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᛱᲇᛸᛱ ᛷᲈᛸᲀ;
    public byte ᲀᛵᛵᲁ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛲᛶᛴᲈ(ᛱᲇᛸᛱ r1, ᛲᛲᛷ r2) {
        super(2, r2);
        this.ᛷᲈᛸᲀ = r1;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        byte b = this.ᲀᛵᛵᲁ;
        if (b == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᛱᲇᛸᛱ r3 = this.ᛷᲈᛸᲀ;
            PointerInputEventHandler pointerInputEventHandler = r3.ᲈᛴᛱᲇ;
            this.ᲀᛵᛵᲁ = (byte) 2;
            Object objInvoke = pointerInputEventHandler.invoke(r3, this);
            ᛱᲇᛶ r4 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (objInvoke == r4) {
                return r4;
            }
        } else {
            if (b != 1 && b != 2) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᛲᛶᛴᲈ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r2) {
        return new ᛲᛶᛴᲈ(this.ᛷᲈᛸᲀ, r2);
    }
}
