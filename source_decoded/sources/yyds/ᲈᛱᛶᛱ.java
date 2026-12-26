package yyds;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.ss.android.ugc.awemes.MainActivity;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛱᛶᛱ extends ViewOutlineProvider {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ MainActivity ᲈᛵᲇᛶ;

    public /* synthetic */ ᲈᛱᛶᛱ(MainActivity mainActivity, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = mainActivity;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        byte b = this.ᛶᛴᛵᲁ;
        MainActivity mainActivity = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                int width = view.getWidth();
                int height = view.getHeight();
                List list = MainActivity.ᛴᛸᲁᛷ;
                outline.setRoundRect(0, 0, width, height, mainActivity.ᛵᛷᛶ(11));
                break;
            case 1:
                int width2 = view.getWidth();
                int height2 = view.getHeight();
                List list2 = MainActivity.ᛴᛸᲁᛷ;
                outline.setRoundRect(0, 0, width2, height2, mainActivity.ᛵᛷᛶ(14));
                break;
            case 2:
                int width3 = view.getWidth();
                int height3 = view.getHeight();
                List list3 = MainActivity.ᛴᛸᲁᛷ;
                outline.setRoundRect(0, 0, width3, height3, mainActivity.ᛵᛷᛶ(25));
                break;
            default:
                int width4 = view.getWidth();
                int height4 = view.getHeight();
                List list4 = MainActivity.ᛴᛸᲁᛷ;
                outline.setRoundRect(0, 0, width4, height4, mainActivity.ᛵᛷᛶ(11));
                break;
        }
    }
}
