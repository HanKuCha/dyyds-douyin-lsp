package yyds;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.ss.android.ugc.awemes.ui.ProgressParticleView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛸᲁᛳ implements ᛷᛵᲇᛴ {
    public final TextView ᛲᛲᛸᲈ;
    public final TextView ᛲᛴᲁᛷ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 0;
    public final View ᛵᛷᛶ;
    public final TextView ᛶᛲᲁᲀ;
    public final ViewGroup ᛷᲈᛸᲀ;
    public final TextView ᛸᛳᛱᛷ;
    public final View ᛸᛳᛶᲁ;
    public final TextView ᲀᛵᛵᲁ;
    public final TextView ᲁᛱᲇᛳ;
    public final View ᲁᛵᲀᛵ;
    public final TextView ᲁᲈᛳᛸ;
    public final TextView ᲁᲈᲁᛶ;
    public final View ᲇᲈᛱᛵ;

    public ᛱᛸᲁᛳ(LinearLayout linearLayout, Button button, Button button2, LinearLayout linearLayout2, EditText editText, EditText editText2, EditText editText3, ImageView imageView, ImageView imageView2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.ᛷᲈᛸᲀ = linearLayout;
        this.ᲁᲈᛳᛸ = button2;
        this.ᛶᛲᲁᲀ = editText;
        this.ᲁᛱᲇᛳ = editText2;
        this.ᛲᛴᲁᛷ = editText3;
        this.ᲇᲈᛱᛵ = imageView;
        this.ᛵᛷᛶ = imageView2;
        this.ᛸᛳᛶᲁ = linearLayout3;
        this.ᲁᛵᲀᛵ = linearLayout4;
        this.ᛲᛲᛸᲈ = textView;
        this.ᲁᲈᲁᛶ = textView2;
        this.ᛸᛳᛱᛷ = textView3;
        this.ᲀᛵᛵᲁ = textView4;
    }

    @Override // yyds.ᛷᛵᲇᛴ
    public final View getRoot() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return (FrameLayout) this.ᛷᲈᛸᲀ;
            default:
                return (LinearLayout) this.ᛷᲈᛸᲀ;
        }
    }

    public ᛱᛸᲁᛳ(FrameLayout frameLayout, TextView textView, ProgressBar progressBar, ProgressParticleView progressParticleView, ProgressBar progressBar2, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9) {
        this.ᛷᲈᛸᲀ = frameLayout;
        this.ᛲᛲᛸᲈ = textView;
        this.ᛵᛷᛶ = progressBar;
        this.ᲁᛵᲀᛵ = progressParticleView;
        this.ᛸᛳᛶᲁ = progressBar2;
        this.ᲁᲈᲁᛶ = textView2;
        this.ᛸᛳᛱᛷ = textView3;
        this.ᲀᛵᛵᲁ = textView4;
        this.ᲁᲈᛳᛸ = textView5;
        this.ᛶᛲᲁᲀ = textView6;
        this.ᲁᛱᲇᛳ = textView7;
        this.ᛲᛴᲁᛷ = textView8;
        this.ᲇᲈᛱᛵ = textView9;
    }
}
