package yyds;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛳᲇᛵᲇ implements ᲇᛵᛶᲁ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;

    public /* synthetic */ ᛳᲇᛵᲇ(byte b) {
        this.ᛶᛴᛵᲁ = b;
    }

    @Override // yyds.ᲇᛵᛶᲁ
    public final void accept(Object obj) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (obj != null) {
                    throw new ClassCastException();
                }
                throw null;
            case 1:
                if (obj != null) {
                    throw new ClassCastException();
                }
                throw null;
            case 2:
                TextView textView = (TextView) obj;
                Resources resources = textView.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(1711734874);
                textView.setMinimumWidth(dimensionPixelSize);
                textView.setMinimumHeight(dimensionPixelSize);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
                layoutParams.gravity = 21;
                layoutParams.setMarginEnd(resources.getDimensionPixelOffset(1711734873));
                textView.setLayoutParams(layoutParams);
                Context context = textView.getContext();
                textView.setBackground(new ᛸᛱᲀᛵ(ᛶᛵᲈ.ᲁᛱᲇᛳ(context, 1711800407)));
                textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                textView.setGravity(17);
                textView.setIncludeFontPadding(false);
                textView.setSingleLine(true);
                textView.setTextColor(ᛶᛸᛵᛶ.ᛵᛷᛶ(context, R.attr.textColorPrimaryInverse));
                textView.setTextSize(0, resources.getDimensionPixelSize(1711734875));
                return;
            default:
                TextView textView2 = (TextView) obj;
                Resources resources2 = textView2.getResources();
                textView2.setMinimumWidth(resources2.getDimensionPixelSize(1711734868));
                textView2.setMinimumHeight(resources2.getDimensionPixelSize(1711734867));
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) textView2.getLayoutParams();
                layoutParams2.gravity = 49;
                layoutParams2.setMarginEnd(resources2.getDimensionPixelOffset(1711734866));
                textView2.setLayoutParams(layoutParams2);
                Context context2 = textView2.getContext();
                textView2.setBackground(new ᛳᛲᛵᲀ(context2));
                textView2.setElevation(resources2.getDimensionPixelOffset(1711734865));
                textView2.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                textView2.setGravity(17);
                textView2.setIncludeFontPadding(false);
                textView2.setSingleLine(true);
                textView2.setTextColor(ᛶᛸᛵᛶ.ᛵᛷᛶ(context2, R.attr.textColorPrimaryInverse));
                textView2.setTextSize(0, resources2.getDimensionPixelSize(1711734871));
                return;
        }
    }

    public /* synthetic */ ᛳᲇᛵᲇ(ᲇᛴᲀᛲ r1, byte b) {
        this.ᛶᛴᛵᲁ = b;
    }
}
