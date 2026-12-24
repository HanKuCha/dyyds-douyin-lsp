package yyds;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.app.CustomRecyclerView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛲᛱᲈᛴ extends ᛵᛴᲇ implements ᲀᛸᲁᛱ {
    public static final ᛲᛱᲈᛴ ᛶᛲᲁᲀ = new ᛲᛱᲈᛴ(1, ᛵᛶᲀᲁ.class, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-125873151283200L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-125907511021568L), 0);

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-126367072522240L);
        View viewInflate = ((LayoutInflater) obj).inflate(1712062544, (ViewGroup) null, false);
        int i = 1711866091;
        TextView textView = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866091);
        if (textView != null) {
            i = 1711866568;
            ImageView imageView = (ImageView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866568);
            if (imageView != null) {
                i = 1711866634;
                LinearLayout linearLayout = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866634);
                if (linearLayout != null) {
                    i = 1711866881;
                    CustomRecyclerView customRecyclerView = (CustomRecyclerView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866881);
                    if (customRecyclerView != null) {
                        i = 1711867272;
                        TextView textView2 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867272);
                        if (textView2 != null) {
                            return new ᛵᛶᲀᲁ((LinearLayout) viewInflate, textView, imageView, linearLayout, customRecyclerView, textView2);
                        }
                    }
                }
            }
        }
        ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1430954798747648L).concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }
}
