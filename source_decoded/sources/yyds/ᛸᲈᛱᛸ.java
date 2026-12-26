package yyds;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲈᛱᛸ implements View.OnAttachStateChangeListener {
    public final /* synthetic */ ᛷᲀᛸᛶ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛸᲈᛱᛸ(ᛷᲀᛸᛶ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    private final void ᛶᛴᛵᲁ(View view) {
    }

    private final void ᲈᛵᲇᛶ(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        byte b = this.ᛴᛱᛲᛵ;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.ᛴᛱᛲᛵ;
        ᛷᲀᛸᛶ r2 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                r2.ᛴᛱᛲᛵ();
                break;
            default:
                for (Object obj : ᲇᛸᛴᲇ.ᛸᛲᲁᲀ(r2.getParent(), ᛵᛶᛷᛱ.ᛶᛲᲁᲀ)) {
                    if (obj instanceof View) {
                        Object tag = ((View) obj).getTag(1711866541);
                        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                        if (bool != null ? bool.booleanValue() : false) {
                            break;
                        }
                    }
                }
                r2.ᛴᛱᛲᛵ();
                break;
        }
    }
}
