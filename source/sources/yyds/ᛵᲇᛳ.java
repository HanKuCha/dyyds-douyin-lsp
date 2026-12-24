package yyds;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewOverlay;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛵᲇᛳ implements View.OnClickListener {
    public final /* synthetic */ int ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 0;
    public final /* synthetic */ Serializable ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᛵᲇᛳ(ᛷᛳᛸᛳ r1, ᛶᲀᛳᛲ r2, ᲈᲁᛴᛳ r3, Context context, int i) {
        this.ᲁᲈᲁᛶ = r1;
        this.ᛸᛳᛱᛷ = r2;
        this.ᲀᛵᛵᲁ = r3;
        this.ᛲᛲᛸᲈ = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        GradientDrawable gradientDrawable;
        ViewOverlay overlay;
        byte b = this.ᛴᛱᛲᛵ;
        int i = 0;
        int iIntValue = this.ᛲᛲᛸᲈ;
        Object obj = this.ᲀᛵᛵᲁ;
        Serializable serializable = this.ᛸᛳᛱᛷ;
        Object obj2 = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛳᲇᲁᛱ r9 = (ᛳᲇᲁᛱ) obj2;
                ᛳᛵᛳ r4 = (ᛳᛵᛳ) serializable;
                ᲇᛱᛱᲀ r3 = (ᲇᛱᛱᲀ) obj;
                boolean z = r9.ᛸᛳᛱᛷ;
                Integer num = r9.ᛸᛲᛵᲁ;
                LinkedHashSet linkedHashSet = r9.ᲇᛲᛲᛳ;
                if (!z) {
                    ᲀᛸᲁᛱ r10 = r9.ᛴᛱᛲᛵ;
                    if (r10 != null) {
                        r10.ᲁᲈᲁᛶ(r4);
                    }
                } else {
                    String str = (num == null || num.intValue() != 1) ? null : (String) ᲈᛴᛱᛵ.ᛸᲁᲈᲀ(linkedHashSet);
                    if (!linkedHashSet.remove(r4.ᲇᛲᛲᛳ())) {
                        if (num != null && num.intValue() == 1) {
                            linkedHashSet.clear();
                        }
                        if (num == null || linkedHashSet.size() < num.intValue()) {
                            linkedHashSet.add(r4.ᲇᛲᛲᛳ());
                        }
                    }
                    if (str != null && !str.equals(r4.ᲇᛲᛲᛳ())) {
                        Iterator it = r9.ᲁᲈᲁᛶ.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                i = -1;
                            } else if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((ᛳᛵᛳ) it.next()).ᲇᛲᛲᛳ(), str)) {
                                i++;
                            }
                        }
                        if (i >= 0) {
                            r9.ᛸᛲᛵᲁ(i);
                        }
                    }
                    int i2 = r3.ᲇᛲᛲᛳ();
                    Integer numValueOf = i2 >= 0 ? Integer.valueOf(i2) : null;
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    }
                    r9.ᛸᛲᛵᲁ(iIntValue);
                    r9.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ(Integer.valueOf(linkedHashSet.size()));
                }
                break;
            default:
                ᛶᲀᛳᛲ r5 = (ᛶᲀᛳᛲ) serializable;
                ᲈᲁᛴᛳ r6 = (ᲈᲁᛴᛳ) obj;
                Object tag = ((ᛷᛳᛸᛳ) obj2).ᛴᛱᛲᛵ.getTag();
                ᛱᛱᛷᲀ r11 = tag instanceof ᛱᛱᛷᲀ ? (ᛱᛱᛷᲀ) tag : null;
                if (r11 != null) {
                    View view2 = ᛸᲁᲇᛱ.ᲀᛵᛵᲁ(r11.ᛸᛲᛵᲁ);
                    if (view2 != null) {
                        view2.setVisibility(view2.getVisibility() == 0 ? 8 : 0);
                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r5.ᛴᛱᛲᛵ, r11.ᲇᛸᛵᛶ) && view2.getVisibility() != 0 && (gradientDrawable = ᛸᲁᲇᛱ.ᛴᛱᛲᛵ) != null) {
                            View view3 = ᛸᲁᲇᛱ.ᲇᛸᛵᛶ;
                            if (view3 != null && (overlay = view3.getOverlay()) != null) {
                                overlay.remove(gradientDrawable);
                            }
                            ᛸᲁᲇᛱ.ᛴᛱᛲᛵ = null;
                            ᛸᲁᲇᛱ.ᲇᛸᛵᛶ = null;
                        }
                        ᲇᛱᛳᛶ.ᲇᛱᲈᛵ(r6, r5, iIntValue);
                    } else {
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-359351868461056L).concat(r11.ᲇᛲᛲᛳ));
                    }
                }
                break;
        }
    }

    public /* synthetic */ ᛵᲇᛳ(ᛳᲇᲁᛱ r2, ᛳᛵᛳ r3, ᲇᛱᛱᲀ r4, int i) {
        this.ᲁᲈᲁᛶ = r2;
        this.ᛸᛳᛱᛷ = r3;
        this.ᲀᛵᛵᲁ = r4;
        this.ᛲᛲᛸᲈ = i;
    }
}
