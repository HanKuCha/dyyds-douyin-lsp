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
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲀᛴᲁ extends ᛱᛶᛴᛷ {
    public final LinkedHashSet ᛸᛲᛵᲁ = new LinkedHashSet();
    public final ᲁᛱᲀᲈ ᲇᛲᛲᛳ;
    public final ArrayList ᲈᛵᲇᛶ;

    @Override // yyds.ᛱᛶᛴᛷ
    public final int ᛶᛴᛵᲁ() {
        return this.ᲈᛵᲇᛶ.size();
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final void ᲇᛸᛵᛶ(ᛳᛵᲁᲈ r12, int i) {
        ᛷᲁᲈᛳ r13 = (ᛷᲁᲈᛳ) r12;
        ᲇᲈᛸᛱ r11 = (ᲇᲈᛸᛱ) this.ᲈᛵᲇᛶ.get(i);
        ᲀᲀᛴᲁ r0 = r13.ᛵᲇᛴᲇ;
        ᲈᲇᛱᲁ r1 = r13.ᲈᛶᛱᛳ;
        TextView textView = (TextView) r1.ᲁᲈᛳᛸ;
        List list = r11.ᲈᛵᲇᛶ;
        List list2 = r11.ᛶᛴᛵᲁ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            String str = (String) obj;
            if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, ".jpeg", false) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, ".png", false) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, ".webp", false)) {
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
                textView2.setText("视频");
                textView2.setVisibility(0);
                return;
            }
        } else if (!zIsEmpty2) {
            textView2.setText("实况");
            textView2.setVisibility(0);
            return;
        }
        textView2.setVisibility(8);
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final ᛳᛵᲁᲈ ᛴᛱᛲᛵ(ViewGroup viewGroup, int i) {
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
                                return new ᛷᲁᲈᛳ(this, new ᲈᲇᛱᲁ((CustomCardView) viewInflate, imageView, view, textView, textView2, textView3));
                            }
                        }
                    }
                }
            }
        }
        ᛱᛶᲁᛸ.ᛶᛲᲁᲀ("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
        return null;
    }

    public ᲀᲀᛴᲁ(ArrayList arrayList, ᲁᛱᲀᲈ r4) {
        this.ᲈᛵᲇᛶ = arrayList;
        this.ᲇᛲᛲᛳ = r4;
    }
}
