package yyds;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.app.CustomCardView;
import com.android.app.CustomConstraintLayout;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲀᲀᛴᲁ extends ᛱᛶᛴᛷ {
    public final LinkedHashSet ᛸᛲᛵᲁ;
    public final ᲁᛱᲀᲈ ᲇᛲᛲᛳ;
    public final ArrayList ᲈᛵᲇᛶ;

    public ᲀᲀᛴᲁ(ArrayList arrayList, ᲁᛱᲀᲈ r4) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-384193959301120L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-384241203941376L);
        this.ᲈᛵᲇᛶ = arrayList;
        this.ᲇᛲᛲᛳ = r4;
        this.ᛸᛲᛵᲁ = new LinkedHashSet();
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final ᛳᛵᲁᲈ ᛴᛱᛲᛵ(ViewGroup viewGroup, int i) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-384322808320000L);
        View viewInflate = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(viewGroup.getContext()).inflate(1712062592, viewGroup, false);
        int i2 = 1711866577;
        ImageView imageView = (ImageView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866577);
        if (imageView != null) {
            i2 = 1711866699;
            if (((CustomConstraintLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866699)) != null) {
                i2 = 1711866953;
                View view = ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866953);
                if (view != null) {
                    i2 = 1711867290;
                    TextView textView = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867290);
                    if (textView != null) {
                        i2 = 1711867327;
                        TextView textView2 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867327);
                        if (textView2 != null) {
                            i2 = 1711867328;
                            TextView textView3 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867328);
                            if (textView3 != null) {
                                ᲈᲇᛱᲁ r1 = new ᲈᲇᛱᲁ((CustomCardView) viewInflate, imageView, view, textView, textView2, textView3);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-384352873091072L);
                                return new ᛷᲁᲈᛳ(this, r1);
                            }
                        }
                    }
                }
            }
        }
        ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1436606975709184L).concat(viewInflate.getResources().getResourceName(i2)));
        return null;
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final int ᛶᛴᛵᲁ() {
        return this.ᲈᛵᲇᛶ.size();
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final void ᲇᛸᛵᛶ(ᛳᛵᲁᲈ r12, int i) {
        ᛷᲁᲈᛳ r13 = (ᛷᲁᲈᛳ) r12;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-384408707665920L);
        ᲇᲈᛸᛱ r11 = (ᲇᲈᛸᛱ) this.ᲈᛵᲇᛶ.get(i);
        ᲀᲀᛴᲁ r0 = r13.ᛵᲇᛴᲇ;
        ᲈᲇᛱᲁ r1 = r13.ᲈᛶᛱᛳ;
        TextView textView = (TextView) r1.ᲁᲈᛳᛸ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-74084435628032L);
        List list = r11.ᲈᛵᲇᛶ;
        List list2 = r11.ᛶᛴᛵᲁ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            String str = (String) obj;
            if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-74105910464512L), false) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-74131680268288L), false) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-74153155104768L), false)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            list2 = arrayList;
        }
        if (r0.ᲈᛵᲇᛶ.size() > 3) {
            textView.setText(String.valueOf(i + 1));
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        r13.ᛸᛳᛶᲁ(r0.ᛸᛲᛵᲁ.contains(Integer.valueOf(i)));
        CustomCardView customCardView = (CustomCardView) r1.ᛲᛲᛸᲈ;
        ImageView imageView = (ImageView) r1.ᲁᲈᲁᛶ;
        TextView textView2 = (TextView) r1.ᲀᛵᛵᲁ;
        customCardView.setOnClickListener(new ᛲᛲᛸᲈ(r13, r0, (byte) 14));
        Context context = imageView.getContext();
        boolean zIsEmpty = list2.isEmpty();
        String str2 = (String) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(list2);
        if (str2 == null) {
            str2 = (String) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(list);
        }
        ᛱᲁᛸᲇ r14 = (ᛱᲁᛸᲇ) com.bumptech.glide.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ(context).ᲇᛲᛲᛳ(str2).ᲇᛸᛵᛶ(ᲇᛲᛲᛵ.ᲈᛵᲇᛶ);
        r14.getClass();
        ((ᛱᲁᛸᲇ) r14.ᛸᛳᛶᲁ(ᲁᛲᛷᲇ.ᛸᛲᛵᲁ, new ᛲᛳᲇᛷ())).ᛳᲈᲁᛲ(imageView);
        boolean zIsEmpty2 = list.isEmpty();
        if (zIsEmpty) {
            if (!zIsEmpty2) {
                textView2.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-74191809810432L));
                textView2.setVisibility(0);
                return;
            }
        } else if (!zIsEmpty2) {
            textView2.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-74178924908544L));
            textView2.setVisibility(0);
            return;
        }
        textView2.setVisibility(8);
    }
}
