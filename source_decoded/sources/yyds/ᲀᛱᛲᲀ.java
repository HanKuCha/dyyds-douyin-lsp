package yyds;

import android.view.View;
import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛱᛲᲀ implements Runnable {
    public final /* synthetic */ ᛳᛳᛸᛳ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᲀᛱᛲᲀ(ᛳᛳᛸᛳ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.ᛴᛱᛲᛵ;
        byte b2 = 0;
        ᛳᛳᛸᛳ r4 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛱᛷᲇᛸ r2 = r4.ᲈᛶᛱᛳ;
                ᛱᛷᲇᛸ r3 = r2.ᲀᛱᛶ;
                ᛳᛳᛸᛳ r5 = r2.dialogImpl;
                ᛷᛵᲀᲀ r0 = new ᛷᛵᲀᲀ();
                r0.ᛶᛴᛵᲁ = false;
                r0.ᛶᛴᛵᲁ(r3, r5);
                r4.ᛶᛴᛵᲁ = r0;
                return;
            case 1:
                DialogXBaseRelativeLayout dialogXBaseRelativeLayout = r4.ᲈᛵᲇᛶ;
                if (dialogXBaseRelativeLayout != null) {
                    dialogXBaseRelativeLayout.setVisibility(8);
                }
                ᛱᛴᲀᲁ.ᛸᛳᛱᛷ(r4.ᲈᛶᛱᛳ.ᛲᛴᲁᛷ());
                return;
            default:
                ᛱᛷᲇᛸ r1 = r4.ᲈᛶᛱᛳ;
                ᛳᛱᛶᛸ r6 = r1.ᛴᛸᲁᛷ;
                if (r6 == null) {
                    r6 = new ᛳᛱᛶᛸ(r4, b2);
                    r1.ᛴᛸᲁᛷ = r6;
                }
                r6.ᛷᲈᛸᲀ(r1);
                r1.ᲇᲈᛱᛵ.getClass();
                ArrayList arrayList = r4.ᛸᛳᛶᲁ;
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    if (it.hasNext()) {
                        if (((View) it.next()) != null) {
                            ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                            return;
                        } else {
                            r1.getClass();
                            throw null;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
