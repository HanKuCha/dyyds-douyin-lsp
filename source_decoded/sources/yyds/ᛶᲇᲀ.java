package yyds;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛶᲇᲀ implements View.OnClickListener {
    public final /* synthetic */ ᛶᲀᛳᛲ ᛲᛲᛸᲈ;
    public final /* synthetic */ Context ᛲᛴᲁᛷ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 0;
    public final /* synthetic */ Enum ᛵᛷᛶ;
    public final /* synthetic */ LinearLayout ᛶᛲᲁᲀ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛷᲈᛸᲀ;
    public final /* synthetic */ LinkedHashMap ᛸᛳᛱᛷ;
    public final /* synthetic */ ᛱᲀᲀᲇ ᲀᛵᛵᲁ;
    public final /* synthetic */ TextView ᲁᛱᲇᛳ;
    public final /* synthetic */ boolean ᲁᲈᛳᛸ;
    public final /* synthetic */ Map ᲁᲈᲁᛶ;
    public final /* synthetic */ int ᲇᲈᛱᛵ;

    public /* synthetic */ ᛶᲇᲀ(ᲀᛸᲀᛶ r2, ᛶᲀᛳᛲ r3, Map map, LinkedHashMap linkedHashMap, ᛱᲀᲀᲇ r6, ᛶᲀᛳᛲ r7, boolean z, LinearLayout linearLayout, TextView textView, Context context, int i) {
        this.ᛵᛷᛶ = r2;
        this.ᛲᛲᛸᲈ = r3;
        this.ᲁᲈᲁᛶ = map;
        this.ᛸᛳᛱᛷ = linkedHashMap;
        this.ᲀᛵᛵᲁ = r6;
        this.ᛷᲈᛸᲀ = r7;
        this.ᲁᲈᛳᛸ = z;
        this.ᛶᛲᲁᲀ = linearLayout;
        this.ᲁᛱᲇᛳ = textView;
        this.ᛲᛴᲁᛷ = context;
        this.ᲇᲈᛱᛵ = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.ᛴᛱᛲᛵ;
        Enum r0 = this.ᛵᛷᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛶᲁᛵᛱ r1 = (ᛶᲁᛵᛱ) r0;
                ᛶᲀᛳᛲ r4 = this.ᛲᛲᛸᲈ;
                if (r4.ᛴᛱᛲᛵ != r1) {
                    r4.ᛴᛱᛲᛵ = r1;
                    ᛸᛴᛷᛷ.ᲇᛸᛵᛶ(this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ, this.ᲀᛵᛵᲁ, r4, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛷᲈᛸᲀ);
                }
                break;
            default:
                ᲀᛸᲀᛶ r2 = (ᲀᛸᲀᛶ) r0;
                ᛶᲀᛳᛲ r10 = this.ᛲᛲᛸᲈ;
                if (r2 != r10.ᛴᛱᛲᛵ) {
                    r10.ᛴᛱᛲᛵ = r2;
                    ᛸᛴᛷᛷ.ᲇᛸᛵᛶ(this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ, this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, r10);
                }
                break;
        }
    }

    public /* synthetic */ ᛶᲇᲀ(ᛶᲀᛳᛲ r2, ᛶᲁᛵᛱ r3, Map map, LinkedHashMap linkedHashMap, ᛱᲀᲀᲇ r6, boolean z, LinearLayout linearLayout, TextView textView, Context context, int i, ᛶᲀᛳᛲ r12) {
        this.ᛲᛲᛸᲈ = r2;
        this.ᛵᛷᛶ = r3;
        this.ᲁᲈᲁᛶ = map;
        this.ᛸᛳᛱᛷ = linkedHashMap;
        this.ᲀᛵᛵᲁ = r6;
        this.ᲁᲈᛳᛸ = z;
        this.ᛶᛲᲁᲀ = linearLayout;
        this.ᲁᛱᲇᛳ = textView;
        this.ᛲᛴᲁᛷ = context;
        this.ᲇᲈᛱᛵ = i;
        this.ᛷᲈᛸᲀ = r12;
    }
}
