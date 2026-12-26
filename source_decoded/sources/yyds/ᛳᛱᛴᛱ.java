package yyds;

import android.os.Looper;
import android.view.Choreographer;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛱᛴᛱ extends ᛵᲁᛴᛳ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ byte ᛲᛲᛸᲈ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛳᛱᛴᛱ(Object obj, Object obj2, byte b) {
        super(1);
        this.ᛲᛲᛸᲈ = b;
        this.ᛸᛳᛱᛷ = obj;
        this.ᲁᲈᲁᛶ = obj2;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        switch (this.ᛲᛲᛸᲈ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲁᛶᛸ r7 = (ᲁᛶᛸ) this.ᛸᛳᛱᛷ;
                ᛳᛵᲈᲁ r6 = (ᛳᛵᲈᲁ) this.ᲁᲈᲁᛶ;
                synchronized (r7.ᛸᛳᛱᛷ) {
                    r7.ᛷᲈᛸᲀ.remove(r6);
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 1:
                ((Choreographer) ((ᛵᛸᛶᲁ) this.ᛸᛳᛱᛷ).ᛲᛲᛸᲈ).removeFrameCallback((ᛳᛵᲈᲁ) this.ᲁᲈᲁᛶ);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 2:
                ᛵᲈᛸᛶ.ᲈᛶᛱᛳ((ᛵᲈᛸᛶ) obj, (ᛳᛱ) this.ᛸᛳᛱᛷ, 0, 0, ((ᲇᲇᛸ) this.ᲁᲈᲁᛶ).ᲈᛶᛱᛳ, 4);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 3:
                ᛵᲈᛸᛶ.ᲈᛶᛱᛳ((ᛵᲈᛸᛶ) obj, (ᛳᛱ) this.ᛸᛳᛱᛷ, 0, 0, ((ᛳᛸᛵᲈ) this.ᲁᲈᲁᛶ).ᲇᛵᲀᛷ, 4);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 4:
                ᛵᲀᛴᲁ r8 = (ᛵᲀᛴᲁ) obj;
                ᲁᛷᛷᛴ r0 = (ᲁᛷᛷᛴ) this.ᲁᲈᲁᛶ;
                ᛸᛴᲈᲀ r9 = (ᛸᛴᲈᲀ) this.ᛸᛳᛱᛷ;
                if (!r9.ᲁᲈᲁᛶ) {
                    ᛴᛶᛲᛲ r1 = r8.ᲇᛲᛲᛳ;
                    View view = r8.ᛶᛴᛵᲁ;
                    ᲀᲇᛷᛶ r2 = r1.ᲇᛸᛵᛶ();
                    r9.ᲀᛵᛵᲁ = r0;
                    if (r9.ᛸᛳᛱᛷ == null) {
                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(Looper.myLooper(), view.getHandler().getLooper())) {
                            r9.ᛸᛳᛱᛷ = r2;
                            r2.ᛶᛴᛵᲁ(r9);
                        } else {
                            view.post(new ᲈᲈᲁᲀ(r9, r2, (byte) 26));
                        }
                    } else if (r2.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(ᲀᲈᛳᛸ.ᲁᲈᲁᛶ)) {
                        r9.ᛲᛲᛸᲈ.ᛳᲈᲁᛲ(new ᲁᛷᛷᛴ(-1723985096, true, new ᛷᛴᲈᲁ(r9, r8, r0)));
                    }
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            default:
                ᛳᛱ r3 = (ᛳᛱ) this.ᛸᛳᛱᛷ;
                float f = ((ᲁᲇᛱᲀ) this.ᲁᲈᲁᛶ).ᲈᛶᛱᛳ;
                ((ᛵᲈᛸᛶ) obj).getClass();
                ᛵᲈᛸᛶ.ᛴᛱᛲᛵ(r3);
                r3.ᛶᛱᛸᛲ(ᛷᲀᲈᛶ.ᲇᛲᛲᛳ(0L, r3.ᲀᛵᛵᲁ), f, null);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
    }
}
