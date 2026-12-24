package yyds;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛸᛳᛱᛷ extends ᛱᛶᛴᛷ {
    public final ArrayList ᛸᛲᛵᲁ;
    public final ᛲᲀᛳᛶ ᲇᛲᛲᛳ;
    public final ᛳᲈᲁᛲ ᲈᛵᲇᛶ;

    public ᛸᛳᛱᛷ(ᛳᲈᲁᛲ r3, ᛲᲀᛳᛶ r4) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-364437109739520L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-364471469477888L);
        this.ᲈᛵᲇᛶ = r3;
        this.ᲇᛲᛲᛳ = r4;
        this.ᛸᛲᛵᲁ = new ArrayList();
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final ᛳᛵᲁᲈ ᛴᛱᛲᛵ(ViewGroup viewGroup, int i) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-364583138627584L);
        View viewInflate = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(viewGroup.getContext()).inflate(1712062579, viewGroup, false);
        int i2 = 1711865879;
        Switch r3 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711865879);
        if (r3 != null) {
            i2 = 1711865880;
            TextView textView = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711865880);
            if (textView != null) {
                i2 = 1711865881;
                TextView textView2 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711865881);
                if (textView2 != null) {
                    i2 = 1711865883;
                    TextView textView3 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711865883);
                    if (textView3 != null) {
                        i2 = 1711865884;
                        TextView textView4 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711865884);
                        if (textView4 != null) {
                            i2 = 1711865885;
                            TextView textView5 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711865885);
                            if (textView5 != null) {
                                i2 = 1711865886;
                                TextView textView6 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711865886);
                                if (textView6 != null) {
                                    LinearLayout linearLayout = (LinearLayout) viewInflate;
                                    ᲇᛴᲀᲈ r1 = new ᲇᛴᲀᲈ(linearLayout, r3, textView, textView2, textView3, textView4, textView5, textView6);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-364613203398656L);
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᛵᲇᛴᲇ(linearLayout);
                                    return new ᲁᲈᲁᛶ(this, r1);
                                }
                            }
                        }
                    }
                }
            }
        }
        ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1434605520949248L).concat(viewInflate.getResources().getResourceName(i2)));
        return null;
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final int ᛶᛴᛵᲁ() {
        return this.ᛸᛲᛵᲁ.size();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00bb  */
    @Override // yyds.ᛱᛶᛴᛷ
    public final void ᲇᛸᛵᛶ(ᛳᛵᲁᲈ r13, int i) {
        String str;
        boolean z;
        ᲁᲈᲁᛶ r14 = (ᲁᲈᲁᛶ) r13;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-364669037973504L);
        ᲇᛸᛵᛶ r12 = (ᲇᛸᛵᛶ) this.ᛸᛲᛵᲁ.get(i);
        ᛸᛳᛱᛷ r15 = r14.ᛵᲇᛴᲇ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-400304381628416L);
        String str2 = r12.ᲁᲈᲁᛶ;
        ᲇᛴᲀᲈ r16 = r14.ᲈᛶᛱᛳ;
        TextView textView = (TextView) r16.ᛸᛳᛱᛷ;
        TextView textView2 = (TextView) r16.ᲁᲈᲁᛶ;
        TextView textView3 = (TextView) r16.ᲁᲈᛳᛸ;
        Switch r4 = (Switch) r16.ᲁᛱᲇᛳ;
        textView.setText(r12.ᛶᛴᛵᲁ);
        ((TextView) r16.ᛶᛲᲁᲀ).setText(r12.ᲈᛵᲇᛶ.ᛴᛱᛲᛵ);
        TextView textView4 = (TextView) r16.ᛷᲈᛸᲀ;
        String str3 = r12.ᲇᛲᛲᛳ;
        textView4.setText(str3 == null ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-400330151432192L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-400364511170560L).concat(ᲁᲈᲁᛶ.ᛸᛳᛶᲁ(180, str3)));
        ᛸᛲᛵᲁ r1 = r12.ᛴᛱᛲᛵ;
        int i2 = 8;
        byte b = 0;
        textView3.setVisibility(r1 == null ? 8 : 0);
        if (r1 != null) {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(r1.ᛸᛲᛵᲁ ? -400381691039744L : -400394575941632L) + (char) 65306 + ᲁᲈᲁᛶ.ᛸᛳᛶᲁ(180, r1.ᲇᛲᛲᛳ);
        } else {
            str = null;
        }
        textView3.setText(str);
        r4.setOnCheckedChangeListener(null);
        r4.setVisibility(r1 == null ? 8 : 0);
        if (r1 != null) {
            z = r1.ᛸᛲᛵᲁ;
        }
        r4.setChecked(z);
        r4.setOnCheckedChangeListener(r1 != null ? new ᛴᛱᛲᛵ(r15, r12, b) : null);
        String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(r12.ᛲᛲᛸᲈ ? -400428935680000L : -400463295418368L);
        TextView textView5 = (TextView) r16.ᲀᛵᛵᲁ;
        StringBuilder sb = new StringBuilder(str4);
        String str5 = r12.ᲇᛸᛵᛶ;
        if (str5 != null) {
            sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-400514835025920L));
            sb.append(str5);
        }
        String str6 = r12.ᛸᛲᛵᲁ;
        if (str6 != null) {
            sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-400532014895104L));
            sb.append(ᲁᲈᲁᛶ.ᛸᛳᛶᲁ(80, str6));
        }
        textView5.setText(sb.toString());
        if (str2 != null && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
            i2 = 0;
        }
        textView2.setVisibility(i2);
        textView2.setText(str2);
        ((LinearLayout) r16.ᛲᛲᛸᲈ).setOnClickListener(new ᛲᛲᛸᲈ(r15, r12, b));
    }
}
