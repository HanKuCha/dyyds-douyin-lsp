package yyds;

import android.app.Activity;
import android.content.Context;
import android.os.IBinder;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛷᛱᛷ implements ᛲᛲᛱᛶ {
    public final /* synthetic */ ᛸᲇᛴᲁ ᛲᛲᛸᲈ;
    public final /* synthetic */ Context ᛴᛱᛲᛵ;

    public ᲇᛷᛱᛷ(Context context, ᛸᲇᛴᲁ r2) {
        this.ᛴᛱᛲᛵ = context;
        this.ᛲᛲᛸᲈ = r2;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x006c  */
    public static final void ᛶᛴᛵᲁ() {
        ViewGroup viewGroup;
        Window window;
        View decorView;
        View view = ᲈᛵᛵᲇ.ᲇᛲᛲᛳ;
        if (view != null) {
            view.setAlpha(ᛷᛸᛵᛴ.ᛲᲈᛷᛳ(ᛷᛸᛵᛴ.ᛶᛴᛵᲁ));
        }
        ViewGroup viewGroup2 = ᲈᛵᛵᲇ.ᲈᛵᲇᛶ;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(ᛷᛸᛵᛴ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᛶᛴᛵᲁ));
        }
        ᛶᲀᛳᛲ r0 = new ᛶᲀᛳᛲ();
        Activity topActivity = ActivityStack.getTopActivity();
        View view2 = null;
        IBinder windowToken = (topActivity == null || (window = topActivity.getWindow()) == null || (decorView = window.getDecorView()) == null) ? null : decorView.getWindowToken();
        ᛵᛸᛶᛳ r3 = ᛵᛸᛶᛳ.ᛶᛴᛵᲁ;
        ᲁᛱᲀᲈ r4 = new ᲁᛱᲀᲈ(r0, windowToken, (byte) 10);
        r3.getClass();
        ᛵᛸᛶᛳ.ᛲᛴᲁᛷ(r4);
        ViewGroup viewGroup3 = (ViewGroup) r0.ᛴᛱᛲᛵ;
        if (viewGroup3 == null) {
            viewGroup3 = null;
        } else {
            ViewGroup viewGroup4 = ᛴᛵᛲᲈ.ᛷᲈᛸᲀ(viewGroup3);
            if (viewGroup4 != null) {
                viewGroup3 = viewGroup4;
            }
        }
        if (viewGroup3 != null) {
            int i = ᛴᛵᛲᲈ.ᛶᛴᛵᲁ;
            View view3 = ᛴᛵᛲᲈ.ᛴᛱᛲᛵ(viewGroup3, "com.ss.android.ugc.aweme.feed.ui.FeedRightScaleView");
            if (view3 != null && (viewGroup = ᛴᛵᛲᲈ.ᛷᲈᛸᲀ(view3)) != null) {
                view2 = viewGroup;
            } else if (viewGroup3 != null) {
                int i2 = ᛴᛵᛲᲈ.ᛶᛴᛵᲁ;
                view2 = ᛴᛵᛲᲈ.ᛴᛱᛲᛵ(viewGroup3, "com.ss.android.ugc.aweme.feed.ui.FeedRightScaleView");
            }
        } else if (viewGroup3 != null) {
            int i3 = ᛴᛵᛲᲈ.ᛶᛴᛵᲁ;
            view2 = ᛴᛵᛲᲈ.ᛴᛱᛲᛵ(viewGroup3, "com.ss.android.ugc.aweme.feed.ui.FeedRightScaleView");
        }
        if (view2 != null) {
            ᛸᲀᲈᛷ r1 = ᲀᛸᛷ.ᛶᛴᛵᲁ;
            boolean z = ᛴᲀᛷᛱ.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ;
            ᛷᛸᛵᛴ r5 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
            r5.getClass();
            int iIntValue = z ? ((Number) ᛷᛸᛵᛴ.ᛱᛸᛷᛸ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[27])).intValue() : ((Number) ᛷᛸᛵᛴ.ᛵᛸᛵᛴ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[31])).intValue();
            r5.getClass();
            ᛴᛵᛲᲈ.ᛶᛴᛵᲁ(view2, ᛷᛸᛵᛴ.ᲈᛵᲇᛶ(iIntValue, z));
        }
        if (viewGroup3 != null) {
            viewGroup3.invalidate();
        }
    }

    public static final void ᲈᛵᲇᛶ(SeekBar seekBar, TextView textView, int i, ᲀᛸᲁᛱ r4) {
        seekBar.setProgress(i);
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append('%');
        textView.setText(sb.toString());
        seekBar.setOnSeekBarChangeListener(new ᛳᛲᲁᛵ(textView, r4, (byte) 2));
    }

    @Override // yyds.ᛲᛲᛱᛶ
    public final void ᛷᲈᛸᲀ(ᛷᛷᲈᛸ r18) {
        ᛸᲇᛴᲁ r1 = this.ᛲᛲᛸᲈ;
        Switch r2 = r1.ᛸᛴᲈᛳ;
        View view = r18.ᲇᛲᛲᛳ();
        if (view != null) {
            ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.ᲁᲈᛳᛸ(view);
        }
        DisplayMetrics displayMetrics = this.ᛴᛱᛲᛵ.getResources().getDisplayMetrics();
        WindowManager.LayoutParams layoutParams = r18.ᲇᛸᛵᛶ;
        r1.ᛴᛱᛲᛵ.post(new ᲈᲈᲁᲀ(r1, r18, (byte) 10));
        SeekBar seekBar = r1.ᲈᛶᛱᛳ;
        TextView textView = r1.ᛶᛱᛳᛸ;
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        ᲈᲀᲈᲀ r4 = ᛷᛸᛵᛴ.ᲁᛵᛵᛶ;
        ᛳᛲᲇᲇ[] r6 = ᛷᛸᛵᛴ.ᲈᛵᲇᛶ;
        ᲈᛵᲇᛶ(seekBar, textView, ((Number) r4.ᛶᛴᛵᲁ(r6[25])).intValue(), new ᲈᛷᛵᛷ((byte) 28));
        ᲈᛵᲇᛶ(r1.ᛳᲈᲁᛲ, r1.ᛲᲀᛳᛶ, ((Number) ᛷᛸᛵᛴ.ᲇᲀᛴᛸ.ᛶᛴᛵᲁ(r6[26])).intValue(), new ᲈᛷᛵᛷ((byte) 29));
        ᲈᛵᲇᛶ(r1.ᛵᲇᛴᲇ, r1.ᲇᲈᛷᲈ, ((Number) ᛷᛸᛵᛴ.ᛱᛸᛷᛸ.ᛶᛴᛵᲁ(r6[27])).intValue(), new ᛳᛴᲁ((byte) 0));
        SeekBar seekBar2 = r1.ᛲᛴᲁᛷ;
        TextView textView2 = r1.ᛲᛲᛸᲈ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-88781813714944L);
        ᲈᛵᲇᛶ(seekBar2, textView2, ((Number) ᛷᛸᛵᛴ.ᛲᲀᛳᛶ.ᛶᛴᛵᲁ(r6[24])).intValue(), new ᛳᛴᲁ((byte) 1));
        SeekBar seekBar3 = r1.ᛵᛷᛶ;
        TextView textView3 = r1.ᲁᲈᛳᛸ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-88897777831936L);
        ᲈᛵᲇᛶ(seekBar3, textView3, ((Number) ᛷᛸᛵᛴ.ᲀᲈᛳᲁ.ᛶᛴᛵᲁ(r6[29])).intValue(), new ᛳᛴᲁ((byte) 2));
        ᲈᛵᲇᛶ(r1.ᛸᛳᛶᲁ, r1.ᲁᛱᲇᛳ, ((Number) ᛷᛸᛵᛴ.ᛶᲈᛸ.ᛶᛴᛵᲁ(r6[30])).intValue(), new ᛳᛴᲁ((byte) 3));
        ᲈᛵᲇᛶ(r1.ᲁᛵᲀᛵ, r1.ᛶᛲᲁᲀ, ((Number) ᛷᛸᛵᛴ.ᛵᛸᛵᛴ.ᛶᛴᛵᲁ(r6[31])).intValue(), new ᲈᛷᛵᛷ((byte) 26));
        ᲈᛵᲇᛶ(r1.ᲇᲈᛱᛵ, r1.ᛷᲈᛸᲀ, ((Number) ᛷᛸᛵᛴ.ᲇᛵᲀᛷ.ᛶᛴᛵᲁ(r6[28])).intValue(), new ᲈᛷᛵᛷ((byte) 27));
        r2.setChecked(ᛷᛸᛵᛴ.ᛴᲈᛱᲇ());
        r1.ᲈᛴᛱᲇ.setOnClickListener(new ᛵᲇᛴᲇ(r1, (byte) 7));
        r2.setOnCheckedChangeListener(new ᛵᛸᲁ((byte) 19));
        r1.ᲁᲈᲁᛶ.setOnTouchListener(new ᛷᛶᲈᲈ(r1, new ᲁᛱᛲ(), new ᲁᛱᛲ(), new ᛷᛷᛳᛸ(), layoutParams, new ᛷᛷᛳᛸ(), displayMetrics, r18, (byte) 0));
        r1.ᛸᛳᛱᛷ.setOnClickListener(new ᛸᲈᲀᛳ(r18, (byte) 0));
        r1.ᲀᛵᛵᲁ.setVisibility(0);
        ᛶᛴᛵᲁ();
    }

    @Override // yyds.ᛲᛲᛱᛶ
    public final void ᲁᲈᛳᛸ(ᛷᛷᲈᛸ r3) {
        View view = r3.ᲇᛲᛲᛳ();
        if (view != null) {
            ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.getClass();
            ᛲᛲᛸᛴ.ᛵᛷᛶ(view);
        }
    }
}
