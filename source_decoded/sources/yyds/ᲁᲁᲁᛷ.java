package yyds;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.android.app.CustomCardView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲁᲁᛷ implements ᛷᛵᲇᛴ {
    public Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public Object ᛶᛲᲁᲀ;
    public final Object ᛷᲈᛸᲀ;
    public final Object ᛸᛳᛱᛷ;
    public final Object ᲀᛵᛵᲁ;
    public final Object ᲁᲈᛳᛸ;
    public final Object ᲁᲈᲁᛶ;

    public ᲁᲁᲁᛷ() {
        this.ᛴᛱᛲᛵ = (byte) 0;
        this.ᛲᛲᛸᲈ = "";
        this.ᲁᲈᲁᛶ = new ArrayList();
        this.ᛸᛳᛱᛷ = new ArrayList();
        this.ᲀᛵᛵᲁ = new ArrayList();
        this.ᛷᲈᛸᲀ = new ArrayList();
        this.ᲁᲈᛳᛸ = new ArrayList();
    }

    @Override // yyds.ᛷᛵᲇᛴ
    public final View getRoot() {
        switch (this.ᛴᛱᛲᛵ) {
            case 1:
                return (LinearLayout) this.ᛲᛲᛸᲈ;
            default:
                return (CustomCardView) this.ᛲᛲᛸᲈ;
        }
    }

    public ᲁᲁᲁᛷ(CustomCardView customCardView, ImageView imageView, View view, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.ᛴᛱᛲᛵ = (byte) 3;
        this.ᛲᛲᛸᲈ = customCardView;
        this.ᲁᲈᲁᛶ = imageView;
        this.ᛸᛳᛱᛷ = view;
        this.ᲀᛵᛵᲁ = textView;
        this.ᛷᲈᛸᲀ = textView2;
        this.ᲁᲈᛳᛸ = textView3;
        this.ᛶᛲᲁᲀ = textView4;
    }

    public ᲁᲁᲁᛷ(LinearLayout linearLayout, Button button, Button button2, EditText editText, TextView textView, RadioGroup radioGroup, RadioButton radioButton, RadioButton radioButton2) {
        this.ᛴᛱᛲᛵ = (byte) 1;
        this.ᛲᛲᛸᲈ = linearLayout;
        this.ᲁᲈᲁᛶ = button;
        this.ᛸᛳᛱᛷ = button2;
        this.ᲀᛵᛵᲁ = editText;
        this.ᛷᲈᛸᲀ = textView;
        this.ᲁᲈᛳᛸ = radioButton;
        this.ᛶᛲᲁᲀ = radioButton2;
    }

    public ᲁᲁᲁᛷ(ᛷᛵᛳᛱ r3, ᛷᛵᛳᛱ r4, ᛷᛵᛳᛱ r5, ᛷᛵᛳᛱ r6, ᛱᛸᲈ r7, ᛱᛸᲈ r8) {
        this.ᛴᛱᛲᛵ = (byte) 2;
        this.ᛶᛲᲁᲀ = ᛳᲁᛲᲁ.ᲁᛵᛵᛶ(150, new ᛶᲀᛸᛱ((Object) this, (byte) 19));
        this.ᛲᛲᛸᲈ = r3;
        this.ᲁᲈᲁᛶ = r4;
        this.ᛸᛳᛱᛷ = r5;
        this.ᲀᛵᛵᲁ = r6;
        this.ᛷᲈᛸᲀ = r7;
        this.ᲁᲈᛳᛸ = r8;
    }
}
