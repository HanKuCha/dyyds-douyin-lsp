package yyds;

import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ss.android.ugc.awemes.MainActivity;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛳᛸᛶᛳ extends ᛳᛵᲁᲈ {
    public final /* synthetic */ ᲇᛴᛸᲇ ᛵᲇᛴᲇ;
    public final ᛸᲀᛱᛷ ᲈᛶᛱᛳ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛳᛸᛶᛳ(ᲇᛴᛸᲇ r3, ᛸᲀᛱᛷ r4) {
        super(r4);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-404109722652672L);
        this.ᛵᲇᛴᲇ = r3;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-404152672325632L);
        this.ᲈᛶᛱᛳ = r4;
    }

    public final LinearLayout ᛸᛳᛶᲁ(String str, int i, String str2) {
        ᛸᲀᛱᛷ r1 = this.ᲈᛶᛱᛳ;
        LinearLayout linearLayout = new LinearLayout(r1.getContext());
        MainActivity mainActivity = this.ᛵᲇᛴᲇ.ᛸᛲᛵᲁ;
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView = new TextView(r1.getContext());
        textView.setText(str);
        textView.setTextSize(9.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setLetterSpacing(0.1f);
        List list = MainActivity.ᛴᛸᲁᛷ;
        textView.setTextColor(mainActivity.ᛸᛳᛱᛷ(1711669509));
        linearLayout.addView(textView);
        TextView textView2 = new TextView(r1.getContext());
        textView2.setText(str2);
        textView2.setTextSize(13.0f);
        textView2.setTypeface(Typeface.create(Typeface.MONOSPACE, 1));
        textView2.setTextColor(i);
        textView2.setMaxLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setPadding(0, mainActivity.ᛲᛴᲁᛷ(3), 0, 0);
        linearLayout.addView(textView2);
        return linearLayout;
    }

    public final View ᲁᛵᲀᛵ() {
        View view = new View(this.ᲈᛶᛱᛳ.getContext());
        MainActivity mainActivity = this.ᛵᲇᛴᲇ.ᛸᛲᛵᲁ;
        List list = MainActivity.ᛴᛸᲁᛷ;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(mainActivity.ᛲᛴᲁᛷ(1), mainActivity.ᛲᛴᲁᛷ(28));
        layoutParams.leftMargin = mainActivity.ᛲᛴᲁᛷ(6);
        layoutParams.rightMargin = mainActivity.ᛲᛴᲁᛷ(6);
        view.setLayoutParams(layoutParams);
        view.setBackgroundColor(MainActivity.ᲀᛵᛵᲁ(mainActivity.ᛸᛳᛱᛷ(1711669366), 180));
        return view;
    }
}
