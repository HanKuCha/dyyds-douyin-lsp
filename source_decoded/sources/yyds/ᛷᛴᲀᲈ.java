package yyds;

import android.view.View;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛴᲀᲈ implements View.OnClickListener {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛷᛴᲀᲈ(Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᲇᛲᛳᲀ) obj).ᲈᛵᲇᛶ();
                break;
            case 1:
                ᛱᛳᲀᲀ r1 = (ᛱᛳᲀᲀ) obj;
                r1.ᛸᛴᲈᛳ.obtainMessage(1, r1.ᲈᛵᲇᛶ).sendToTarget();
                break;
            default:
                ᛲᛲᛷᛸ r2 = ((Toolbar) obj).ᛳᲁᲇ;
                ᛷᛲᛱ r3 = r2 == null ? null : r2.ᛲᛲᛸᲈ;
                if (r3 != null) {
                    r3.collapseActionView();
                }
                break;
        }
    }
}
