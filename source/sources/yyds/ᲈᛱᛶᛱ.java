package yyds;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.ss.android.ugc.awemes.MainActivity;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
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
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1343792732442624L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1343814207279104L);
                int width = view.getWidth();
                int height = view.getHeight();
                List list = MainActivity.ᛴᛸᲁᛷ;
                outline.setRoundRect(0, 0, width, height, mainActivity.ᛵᛷᛶ(11));
                break;
            case 1:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1336147690655744L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1336169165492224L);
                int width2 = view.getWidth();
                int height2 = view.getHeight();
                List list2 = MainActivity.ᛴᛸᲁᛷ;
                outline.setRoundRect(0, 0, width2, height2, mainActivity.ᛵᛷᛶ(14));
                break;
            case 2:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-424364788420608L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-424386263257088L);
                int width3 = view.getWidth();
                int height3 = view.getHeight();
                List list3 = MainActivity.ᛴᛸᲁᛷ;
                outline.setRoundRect(0, 0, width3, height3, mainActivity.ᛵᛷᛶ(25));
                break;
            default:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1329821203828736L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1329842678665216L);
                int width4 = view.getWidth();
                int height4 = view.getHeight();
                List list4 = MainActivity.ᛴᛸᲁᛷ;
                outline.setRoundRect(0, 0, width4, height4, mainActivity.ᛵᛷᛶ(11));
                break;
        }
    }
}
