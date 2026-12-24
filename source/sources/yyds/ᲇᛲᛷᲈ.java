package yyds;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲇᛲᛷᲈ extends ᛱᛶᛴᛷ {
    public final ᛵᲇᲈᛲ ᛸᛲᛵᲁ;
    public final ArrayList ᲇᛲᛲᛳ;
    public final ᛵᲇᲈᛲ ᲇᛸᛵᛶ;
    public final Context ᲈᛵᲇᛶ;

    public ᲇᛲᛷᲈ(Context context, ArrayList arrayList, ᛵᲇᲈᛲ r5, ᛵᲇᲈᛲ r6) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1404308821643264L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1404343181381632L);
        this.ᲈᛵᲇᛶ = context;
        this.ᲇᛲᛲᛳ = arrayList;
        this.ᛸᛲᛵᲁ = r5;
        this.ᲇᛸᛵᛶ = r6;
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final ᛳᛵᲁᲈ ᛴᛱᛲᛵ(ViewGroup viewGroup, int i) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1404390426021888L);
        return new ᲀᲇᛸᛶ(ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ).inflate(1712062495, viewGroup, false));
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final int ᛶᛴᛵᲁ() {
        return this.ᲇᛲᛲᛳ.size();
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final void ᲇᛸᛵᛶ(ᛳᛵᲁᲈ r4, int i) {
        ᲀᲇᛸᛶ r5 = (ᲀᲇᛸᛶ) r4;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1404420490792960L);
        ImageView imageView = r5.ᛸᛴᲈᛳ;
        final String str = (String) this.ᲇᛲᛲᛳ.get(i);
        r5.ᲈᛶᛱᛳ.setText(str);
        ImageView imageView2 = r5.ᛵᲇᛴᲇ;
        final byte b = 0;
        imageView2.setVisibility(0);
        imageView.setVisibility(0);
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: yyds.ᛵᛲᲇᛱ
            public final /* synthetic */ ᲇᛲᛷᲈ ᛲᛲᛸᲈ;

            {
                this.ᛲᛲᛸᲈ = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                String str2 = str;
                ᲇᛲᛷᲈ r1 = this.ᛲᛲᛸᲈ;
                switch (b2) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        r1.ᛸᛲᛵᲁ.ᲁᲈᲁᛶ(str2);
                        break;
                    default:
                        r1.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ(str2);
                        break;
                }
            }
        });
        final byte b2 = 1;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: yyds.ᛵᛲᲇᛱ
            public final /* synthetic */ ᲇᛲᛷᲈ ᛲᛲᛸᲈ;

            {
                this.ᛲᛲᛸᲈ = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                String str2 = str;
                ᲇᛲᛷᲈ r1 = this.ᛲᛲᛸᲈ;
                switch (b3) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        r1.ᛸᛲᛵᲁ.ᲁᲈᲁᛶ(str2);
                        break;
                    default:
                        r1.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ(str2);
                        break;
                }
            }
        });
    }
}
