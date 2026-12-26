package yyds;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛴᛵᛵ extends ViewOutlineProvider {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    public /* synthetic */ ᛸᛴᛵᛵ(Object obj, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        byte b = this.ᛶᛴᛵᲁ;
        Object obj = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                int width = view.getWidth();
                float height = view.getHeight();
                float f = ((ᛳᛳᛸᛳ) obj).ᲈᛶᛱᛳ.ᛶᛵ;
                outline.setRoundRect(0, 0, width, (int) (height + f), f);
                break;
            case 1:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((ᲇᲇᛶᲀ) obj).ᛲᛴᲁᛷ.ᛴᛸᲁᛷ);
                break;
            default:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((ᛳᲁᛶᛳ) obj).ᛸᛳᛱᛷ.ᛱᛸᛷᛸ);
                break;
        }
    }
}
