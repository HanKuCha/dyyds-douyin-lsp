package yyds;

import android.widget.CompoundButton;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛴᛱᛲᛵ implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ Object ᲇᛲᛲᛳ;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    public /* synthetic */ ᛴᛱᛲᛵ(Object obj, Object obj2, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
        this.ᲇᛲᛲᛳ = obj2;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        byte b = this.ᛶᛴᛵᲁ;
        int i = 8;
        Object obj = this.ᲇᛲᛲᛳ;
        Object obj2 = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-400562079666176L);
                ((ᛸᛳᛱᛷ) obj2).ᲇᛲᛲᛳ.ᛴᛱᛲᛵ((ᲇᛸᛵᛶ) obj, Boolean.valueOf(z));
                break;
            case 1:
                ᛶᲀᛳᛲ r2 = (ᛶᲀᛳᛲ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-338482622369792L);
                LinearLayout linearLayout = ((ᲁᲀᛵᲇ) obj2).ᛸᛳᛶᲁ;
                if (z && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r2.ᛴᛱᛲᛵ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-338538456944640L)) && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r2.ᛴᛱᛲᛵ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-338564226748416L))) {
                    i = 0;
                }
                linearLayout.setVisibility(i);
                break;
            case 2:
                ᲀᛸᲁᛱ r3 = (ᲀᛸᲁᛱ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-308739973844992L);
                ((ᛶᛲᛱᲁ) obj2).ᛷᲈᛸᲀ(Boolean.valueOf(z));
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-308795808419840L));
                if (r3 != null) {
                    r3.ᲁᲈᲁᛶ(Boolean.valueOf(z));
                }
                break;
            default:
                LinearLayout linearLayout2 = (LinearLayout) obj2;
                LinearLayout linearLayout3 = (LinearLayout) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-397405278703616L);
                i = z ? 0 : 8;
                linearLayout2.setVisibility(i);
                linearLayout3.setVisibility(i);
                break;
        }
    }
}
