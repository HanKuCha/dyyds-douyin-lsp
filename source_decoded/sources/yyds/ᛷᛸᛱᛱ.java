package yyds;

import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛸᛱᛱ implements Runnable {
    public final /* synthetic */ ᛴᛱᛲᛷ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛷᛸᛱᛱ(ᛴᛱᛲᛷ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.ᛴᛱᛲᛵ;
        ᛴᛱᛲᛷ r2 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲀᛳᛴᛷ r3 = r2.ᲁᲈᲁᛶ;
                if (r3 != null) {
                    r3.setListSelectionHidden(true);
                    r3.requestLayout();
                }
                break;
            default:
                ᲀᛳᛴᛷ r0 = r2.ᲁᲈᲁᛶ;
                if (r0 != null) {
                    WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                    if (r0.isAttachedToWindow() && r2.ᲁᲈᲁᛶ.getCount() > r2.ᲁᲈᲁᛶ.getChildCount() && r2.ᲁᲈᲁᛶ.getChildCount() <= r2.ᛸᛳᛶᲁ) {
                        r2.ᛱᛸᛷᛸ.setInputMethodMode(2);
                        r2.show();
                        break;
                    }
                }
                break;
        }
    }
}
