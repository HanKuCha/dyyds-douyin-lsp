package yyds;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛷ extends ᛱᲈᛳᛲ {
    public final /* synthetic */ byte ᛶᛲᲁᲀ;
    public final /* synthetic */ Object ᲁᛱᲇᛳ;

    public /* synthetic */ ᛶᛷ(Object obj, byte b) {
        this.ᛶᛲᲁᲀ = b;
        this.ᲁᛱᲇᛳ = obj;
    }

    @Override // yyds.ᛴᛸᛵᛶ
    public final void ᛶᛴᛵᲁ() {
        byte b = this.ᛶᛲᲁᲀ;
        Object obj = this.ᲁᛱᲇᛳ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲇᛷᲀᛳ r3 = ((ᲁᛵᛲᛳ) obj).ᛲᛲᛸᲈ;
                r3.ᛳᲈᲁᛲ.setAlpha(1.0f);
                r3.ᲇᲀᛴᛸ.ᛸᛲᛵᲁ(null);
                r3.ᲇᲀᛴᛸ = null;
                break;
            case 1:
                ᲇᛷᲀᛳ r4 = (ᲇᛷᲀᛳ) obj;
                r4.ᛳᲈᲁᛲ.setAlpha(1.0f);
                r4.ᲇᲀᛴᛸ.ᛸᛲᛵᲁ(null);
                r4.ᲇᲀᛴᛸ = null;
                break;
            default:
                ᲇᛷᲀᛳ r5 = (ᲇᛷᲀᛳ) ((ᛸᛴᲇ) obj).ᲁᲈᲁᛶ;
                r5.ᛳᲈᲁᛲ.setVisibility(8);
                PopupWindow popupWindow = r5.ᛲᲀᛳᛶ;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (r5.ᛳᲈᲁᛲ.getParent() instanceof View) {
                    View view = (View) r5.ᛳᲈᲁᛲ.getParent();
                    WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                    view.requestApplyInsets();
                }
                r5.ᛳᲈᲁᛲ.ᲇᛸᛵᛶ();
                r5.ᲇᲀᛴᛸ.ᛸᛲᛵᲁ(null);
                r5.ᲇᲀᛴᛸ = null;
                ViewGroup viewGroup = r5.ᲀᲈᛳᲁ;
                WeakHashMap weakHashMap2 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                viewGroup.requestApplyInsets();
                break;
        }
    }

    @Override // yyds.ᛱᲈᛳᛲ, yyds.ᛴᛸᛵᛶ
    public final void ᲇᛲᛲᛳ() {
        byte b = this.ᛶᛲᲁᲀ;
        Object obj = this.ᲁᛱᲇᛳ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᲁᛵᛲᛳ) obj).ᛲᛲᛸᲈ.ᛳᲈᲁᛲ.setVisibility(0);
                break;
            case 1:
                ᲇᛷᲀᛳ r2 = (ᲇᛷᲀᛳ) obj;
                r2.ᛳᲈᲁᛲ.setVisibility(0);
                if (r2.ᛳᲈᲁᛲ.getParent() instanceof View) {
                    View view = (View) r2.ᛳᲈᲁᛲ.getParent();
                    WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                    view.requestApplyInsets();
                }
                break;
        }
    }
}
