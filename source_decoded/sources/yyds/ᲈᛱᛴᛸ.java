package yyds;

import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛱᛴᛸ implements ᲇᛶᛸᛴ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ Object ᲇᛲᛲᛳ;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    public ᲈᛱᛴᛸ(ᛱᲀᲀᲈ r2, ᛱᲀᲀᲈ r3) {
        this.ᛶᛴᛵᲁ = (byte) 1;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = r3;
    }

    @Override // yyds.ᲇᛶᛸᛴ
    public final void ᛶᛴᛵᲁ() {
        byte b = this.ᛶᛴᛵᲁ;
        Object obj = this.ᲈᛵᲇᛶ;
        Object obj2 = this.ᲇᛲᛲᛳ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛱᛷᛴᛷ r3 = (ᛱᛷᛴᛷ) obj2;
                if (!((Boolean) r3.ᛶᛴᛵᲁ.getValue()).booleanValue()) {
                    ᛷᛲᲁᛶ r0 = (ᛷᛲᲁᛶ) r3.ᲀᛵᛵᲁ.getValue();
                    if (r0 != null) {
                        r0.ᲈᛵᲇᛶ();
                    }
                    ᲁᛱᛶᛶ.ᛸᛲᲁᲀ((ᛱᲀᲀᲈ) obj, new ᲈᛲᛸᲇ(r3, (byte) 3));
                }
                break;
            case 1:
                ᲁᛱᛶᛶ.ᛸᛲᲁᲀ((ᛱᲀᲀᲈ) obj, ᛱᛸᛲᲁ.ᛷᲈᛸᲀ);
                ᲁᛱᛶᛶ.ᛸᛲᲁᲀ((ᛱᲀᲀᲈ) obj2, ᛱᛸᛲᲁ.ᲁᲈᛳᛸ);
                break;
            case 2:
                ((ᛲᛲᲈᲀ) obj2).ᛶᛴᛵᲁ();
                ((ᛶᲈᛸᛲ) obj).ᲇᛸᛵᛶ = null;
                break;
            case 3:
                ((ᲀᛳᛶᲁ) obj2).ᲀᛵᛵᲁ.remove((ᲀᛳᛶᲁ) obj);
                break;
            case 4:
                ᲀᛳᛶᲁ r4 = (ᲀᛳᛶᲁ) obj2;
                ᛴᛱᲀᲀ r1 = (ᛴᛱᲀᲀ) ((ᛱᛲᛵᛶ) obj).ᲈᛵᲇᛶ.getValue();
                if (r1 != null) {
                    r4.ᛸᛳᛱᛷ.remove(r1.ᛴᛱᛲᛵ);
                }
                break;
            default:
                ᛷᛷᛴᛵ r5 = (ᛷᛷᛴᛵ) obj2;
                View view = (View) obj;
                int i = r5.ᲈᛶᛱᛳ - 1;
                r5.ᲈᛶᛱᛳ = i;
                if (i == 0) {
                    WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                    ᛸᲈᛲᲀ.ᲈᛵᲇᛶ(view, null);
                    view.setWindowInsetsAnimationCallback(null);
                    view.removeOnAttachStateChangeListener(r5.ᛵᲇᛴᲇ);
                }
                break;
        }
    }

    public /* synthetic */ ᲈᛱᛴᛸ(Object obj, Object obj2, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲇᛲᛲᛳ = obj;
        this.ᲈᛵᲇᛶ = obj2;
    }
}
