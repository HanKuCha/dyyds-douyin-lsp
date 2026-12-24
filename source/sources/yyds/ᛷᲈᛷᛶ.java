package yyds;

import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛷᲈᛷᛶ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ Object ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ ᲇᲀᛲᲇ ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛷᲈᛷᛶ(Object obj, ᲇᲀᛲᲇ r2, ᛲᛲᛷ r3, byte b) {
        super(2, r3);
        this.ᲀᛵᛵᲁ = b;
        this.ᛷᲈᛸᲀ = obj;
        this.ᲁᲈᛳᛸ = r2;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᲇᲀᛲᲇ r2 = this.ᲁᲈᛳᛸ;
        Object obj2 = this.ᛷᲈᛸᲀ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                TextView textView = r2.ᛸᛳᛱᛷ;
                if (!(obj2 instanceof ᛴᲇᛴᛶ)) {
                    textView.setText((String) obj2);
                }
                Throwable th = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
                if (th != null) {
                    textView.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-340857739284480L) + th.getMessage());
                }
                break;
            default:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                TextView textView2 = r2.ᲁᛱᲇᛳ;
                if (!(obj2 instanceof ᛴᲇᛴᛶ)) {
                    textView2.setText((String) obj2);
                }
                Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
                if (th2 != null) {
                    textView2.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-136331396648960L) + th2.getMessage());
                }
                break;
        }
        return r1;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛷᲈᛱᲈ r3 = (ᛷᲈᛱᲈ) obj;
        ᛲᛲᛷ r4 = (ᛲᛲᛷ) obj2;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᛷᲈᛷᛶ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                break;
            default:
                ((ᛷᲈᛷᛶ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                break;
        }
        return r1;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r4) {
        byte b = this.ᲀᛵᛵᲁ;
        ᲇᲀᛲᲇ r0 = this.ᲁᲈᛳᛸ;
        Object obj2 = this.ᛷᲈᛸᲀ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛷᲈᛷᛶ(obj2, r0, r4, (byte) 0);
            default:
                return new ᛷᲈᛷᛶ(obj2, r0, r4, (byte) 1);
        }
    }
}
