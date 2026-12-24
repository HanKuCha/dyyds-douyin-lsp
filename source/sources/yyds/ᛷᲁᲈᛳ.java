package yyds;

import android.view.View;
import android.widget.TextView;
import com.android.app.CustomCardView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛷᲁᲈᛳ extends ᛳᛵᲁᲈ {
    public final /* synthetic */ ᲀᲀᛴᲁ ᛵᲇᛴᲇ;
    public final ᲈᲇᛱᲁ ᲈᛶᛱᛳ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛷᲁᲈᛳ(ᲀᲀᛴᲁ r3, ᲈᲇᛱᲁ r4) {
        super((CustomCardView) r4.ᛲᛲᛸᲈ);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-74050075889664L);
        this.ᛵᲇᛴᲇ = r3;
        this.ᲈᛶᛱᛳ = r4;
    }

    public final void ᛸᛳᛶᲁ(boolean z) {
        ᲈᲇᛱᲁ r4 = this.ᲈᛶᛱᛳ;
        CustomCardView customCardView = (CustomCardView) r4.ᛲᛲᛸᲈ;
        customCardView.setSelected(z);
        customCardView.setContentDescription(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(z ? -74204694712320L : -74243349417984L));
        ((View) r4.ᛸᛳᛱᛷ).setVisibility(z ? 0 : 8);
        ((TextView) r4.ᛷᲈᛸᲀ).setVisibility(z ? 0 : 8);
    }
}
