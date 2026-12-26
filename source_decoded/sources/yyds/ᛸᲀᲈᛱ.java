package yyds;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲀᲈᛱ extends ᲇᲇᛴ implements ᛶᲀᲇᲁ {
    public byte ᛲᛲᛸᲈ;
    public final /* synthetic */ View ᛸᛳᛱᛷ;
    public /* synthetic */ ᛲᛲᛷ ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛸᲀᲈᛱ(View view, ᛲᛲᛷ r2) {
        super(r2);
        this.ᛸᛳᛱᛷ = view;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        Object obj2;
        byte b = this.ᛲᛲᛸᲈ;
        View view = this.ᛸᛳᛱᛷ;
        ᛱᲇᛶ r3 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        if (b == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᲈᛴᛳᛲ r8 = (ᲈᛴᛳᛲ) this.ᲁᲈᲁᛶ;
            this.ᲁᲈᲁᛶ = r8;
            this.ᛲᛲᛸᲈ = (byte) 1;
            r8.ᲇᛲᛲᛳ(view, this);
            return r3;
        }
        ᛲᛱᛴᲀ r5 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        if (b != 1) {
            if (b == 2) {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                return r5;
            }
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ᲈᛴᛳᛲ r0 = (ᲈᛴᛳᛲ) this.ᲁᲈᲁᛶ;
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        if (view instanceof ViewGroup) {
            this.ᲁᲈᲁᛶ = null;
            this.ᛲᛲᛸᲈ = (byte) 2;
            r0.getClass();
            ᛱᛲᛴᛲ r9 = new ᛱᛲᛴᛲ(new ᲈᛴᛸᲀ((ViewGroup) view, (byte) 2));
            if (r9.ᛲᛲᛸᲈ.hasNext()) {
                r0.ᲁᲈᲁᛶ = r9;
                r0.ᛴᛱᛲᛵ = (byte) 2;
                r0.ᛸᛳᛱᛷ = this;
                obj2 = r3;
            } else {
                obj2 = r5;
            }
            if (obj2 != r3) {
                obj2 = r5;
            }
            if (obj2 == r3) {
                return r3;
            }
        }
        return r5;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᛸᲀᲈᛱ) ᲁᲈᛳᛸ((ᲈᛴᛳᛲ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r3) {
        ᛸᲀᲈᛱ r0 = new ᛸᲀᲈᛱ(this.ᛸᛳᛱᛷ, r3);
        r0.ᲁᲈᲁᛶ = (ᛲᛲᛷ) obj;
        return r0;
    }
}
