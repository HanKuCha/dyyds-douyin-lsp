package yyds;

import android.view.View;
import android.widget.LinearLayout;
import com.ss.android.ugc.awemes.MainActivity;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲇᛳᲁᛶ implements ᛵᛴᛴᛷ, ᲀᛲᛷᛴ {
    public final /* synthetic */ MainActivity ᛴᛱᛲᛵ;

    public /* synthetic */ ᲇᛳᲁᛶ(MainActivity mainActivity) {
        this.ᛴᛱᛲᛵ = mainActivity;
    }

    @Override // yyds.ᲀᛲᛷᛴ
    public final void ᛶᛴᛵᲁ(ᛱᛴᲀᲁ r1) {
        List list = MainActivity.ᛴᛸᲁᛷ;
        this.ᛴᛱᛲᛵ.ᲁᛳᛵᲀ();
    }

    @Override // yyds.ᛵᛴᛴᛷ
    public final ᲀᲇᲈᲇ ᲇᛲᛲᛳ(View view, ᲀᲇᲈᲇ r7) {
        List list = MainActivity.ᛴᛸᲁᛷ;
        MainActivity mainActivity = this.ᛴᛱᛲᛵ;
        LinearLayout linearLayout = mainActivity.ᲁᲈᲁᛶ;
        if (linearLayout == null) {
            return r7;
        }
        if (mainActivity.ᲈᛴᛱᲇ != null) {
            linearLayout.setPadding(0, mainActivity.ᛲᛴᲁᛷ(8), 0, 0);
            mainActivity.ᲀᲈᛳᲁ = 0;
            mainActivity.ᛶᛴᛵᲁ();
            return r7;
        }
        ᛱᛵᲁᲇ r6 = r7.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ(647);
        LinearLayout linearLayout2 = mainActivity.ᲁᲈᲁᛶ;
        if (linearLayout2 == null) {
            linearLayout2 = null;
        }
        linearLayout2.setPadding(r6.ᛶᛴᛵᲁ, mainActivity.ᛲᛴᲁᛷ(8) + r6.ᲈᛵᲇᛶ, r6.ᲇᛲᛲᛳ, 0);
        mainActivity.ᲀᲈᛳᲁ = r6.ᛸᛲᛵᲁ;
        mainActivity.ᛶᛴᛵᲁ();
        return r7;
    }
}
