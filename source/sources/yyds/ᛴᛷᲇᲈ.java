package yyds;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.util.Base64;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛴᛷᲇᲈ implements ᛲᛲᛱᛶ {
    public final /* synthetic */ Context ᛲᛲᛸᲈ;
    public final /* synthetic */ ᲇᛱᲇᛱ ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛷᲀᛴᛱ ᲁᲈᲁᛶ;

    public ᛴᛷᲇᲈ(ᲇᛱᲇᛱ r1, Context context, ᛷᲀᛴᛱ r3) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = context;
        this.ᲁᲈᲁᛶ = r3;
    }

    public static final void ᛴᛱᛲᛵ(int i, List list) {
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                ᛸᲁᛴᛵ.ᛵᛱᛲᛴ();
                throw null;
            }
            TextView textView = (TextView) obj;
            if (i2 == i) {
                textView.setBackgroundResource(1711800505);
                textView.setAlpha(1.0f);
            } else {
                textView.setBackgroundResource(1711800731);
                textView.setAlpha(0.6f);
            }
            i2 = i3;
        }
    }

    public static final void ᛶᛴᛵᲁ(View view, String str) {
        Integer num = ᲈᛵᲇᛶ(str);
        if (num != null) {
            int iIntValue = num.intValue();
            ᛷᛸᛵᛴ r0 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
            String str2 = ᲁᛸᛵᛴ.ᲁᲈᛳᛸ(new Object[]{Integer.valueOf(iIntValue & 16777215)}, 1, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-317317023535104L), -317342793338880L);
            r0.getClass();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-15007160471552L);
            ᛷᛸᛵᛴ.ᛵᛳᛲᛴ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[79], str2);
            ᲇᛲᛲᛳ(view);
            ᛵᛲᛴᛵ.ᲈᛵᲇᛶ(ᛵᛲᛴᛵ.ᛶᛴᛵᲁ);
        }
    }

    public static final void ᛸᛲᛵᲁ(ImageView imageView) {
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        String str = (String) ᛷᛸᛵᛴ.ᲇᛸᛶᲈ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[82]);
        if (str.length() <= 0) {
            imageView.setImageBitmap(null);
            return;
        }
        try {
            byte[] bArrDecode = Base64.decode(str, 2);
            imageView.setImageBitmap(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length));
        } catch (Exception unused) {
            imageView.setImageBitmap(null);
        }
    }

    public static final void ᲇᛲᛲᛳ(View view) {
        int color;
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        int i = ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((ᛷᛸᛵᛴ.ᛵᛷᛶ() * 255) / 100, 0, 255);
        try {
            color = Color.parseColor(ᛷᛸᛵᛴ.ᲁᛵᲀᛵ()) & 16777215;
        } catch (Exception unused) {
            color = 16119285;
        }
        view.setBackgroundColor((i << 24) | color);
    }

    public static final Integer ᲈᛵᲇᛶ(String str) {
        String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str).toString();
        if (!ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(string, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-317132339941376L), false)) {
            string = "#".concat(string);
        }
        try {
            return Integer.valueOf((Color.parseColor(string) & 16777215) | (-16777216));
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // yyds.ᛲᛲᛱᛶ
    public final void ᛷᲈᛸᲀ(ᛷᛷᲈᛸ r21) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-315955518902272L);
        Switch r1 = this.ᛴᛱᛲᛵ.ᛵᲇᛴᲇ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-315985583673344L);
        Switch r2 = this.ᛴᛱᛲᛵ.ᲈᛶᛱᛳ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-316084367921152L);
        LinearLayout linearLayout = this.ᛴᛱᛲᛵ.ᛸᛳᛶᲁ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-316200332038144L);
        EditText editText = this.ᛴᛱᛲᛵ.ᲇᲈᛱᛵ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-316299116285952L);
        View view = this.ᛴᛱᛲᛵ.ᲈᛴᛱᲇ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-316393605566464L);
        SeekBar seekBar = this.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-316505274716160L);
        TextView textView = this.ᛴᛱᛲᛵ.ᛸᛴᲈᛳ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-316599763996672L);
        TextView textView2 = this.ᛴᛱᛲᛵ.ᛸᛳᛱᛷ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-316672778440704L);
        TextView textView3 = this.ᛴᛱᛲᛵ.ᲀᛵᛵᲁ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-316771562688512L);
        ImageView imageView = this.ᛴᛱᛲᛵ.ᛵᛷᛶ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-316866051969024L);
        TextView textView4 = this.ᛴᛱᛲᛵ.ᛷᲈᛸᲀ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-316939066413056L);
        TextView textView5 = this.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-317033555693568L);
        ᲇᛱᲇᛱ r7 = this.ᛴᛱᛲᛵ;
        final List list = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(r7.ᲁᲈᛳᛸ, r7.ᲁᛱᲇᛳ, r7.ᛶᛲᲁᲀ, r7.ᛲᛴᲁᛷ);
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        r1.setChecked(ᛷᛸᛵᛴ.ᲈᛶᛱᛳ());
        r2.setChecked(ᛷᛸᛵᛴ.ᛸᛳᛶᲁ());
        linearLayout.setVisibility(ᛷᛸᛵᛴ.ᛸᛳᛶᲁ() ? 8 : 0);
        seekBar.setProgress(ᛷᛸᛵᛴ.ᛵᛷᛶ());
        textView.setText(String.valueOf(ᛷᛸᛵᛴ.ᛵᛷᛶ()));
        ᲇᲇᛱᛱ r8 = new ᲇᲇᛱᛱ();
        r8.ᛴᛱᛲᛵ = true;
        editText.setText(ᛷᛸᛵᛴ.ᲁᛵᲀᛵ());
        r8.ᛴᛱᛲᛵ = false;
        ᲇᛲᛲᛳ(view);
        ᛴᛱᛲᛵ(((Number) ᛷᛸᛵᛴ.ᛴᛴᛷᛸ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[83])).intValue(), list);
        ᛸᛲᛵᲁ(imageView);
        ᛱᛴᛲᲀ r9 = ᛱᛴᛲᲀ.ᛶᛴᛵᲁ;
        ᛱᛴᛲᲀ.ᲈᛵᲇᛶ = new ᛸᛲᲁᲀ(imageView, (byte) 6);
        r1.setOnCheckedChangeListener(new ᛵᛸᲁ((byte) 0));
        r2.setOnCheckedChangeListener(new ᛲᲀᛴᛷ(linearLayout, (byte) 0));
        editText.addTextChangedListener(new ᲁᛵᛵᛶ((Object) r8, (Object) view, (byte) 1));
        editText.setOnEditorActionListener(new ᛶᛶᲀᲁ(view, (byte) 2));
        view.setOnClickListener(new ᲇᲈᛷᲈ((Object) r21, (Object) this.ᛲᛲᛸᲈ, (Object) r8, (Object) editText, (Object) view, (byte) 1));
        textView2.setOnClickListener(new ᛸᛳᛲᲇ(seekBar, (byte) 0));
        textView3.setOnClickListener(new ᛸᛳᛲᲇ(seekBar, (byte) 1));
        seekBar.setOnSeekBarChangeListener(new ᛳᛲᲁᛵ(textView, view, (byte) 1));
        textView4.setOnClickListener(new ᲀᲇᲈᛷ((byte) 1));
        textView5.setOnClickListener(new ᛵᲇᛴᲇ(imageView, (byte) 1));
        final int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                ᛸᲁᛴᛵ.ᛵᛱᛲᛴ();
                throw null;
            }
            ((TextView) obj).setOnClickListener(new View.OnClickListener() { // from class: yyds.ᲁᛱᲁᛲ
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛵᲇᛴᲇ(view2);
                    ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                    ᲈᲀᲈᲀ r4 = ᛷᛸᛵᛴ.ᛴᛴᛷᛸ;
                    ᛳᛲᲇᲇ r0 = ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[83];
                    int i3 = i;
                    r4.ᲇᛲᛲᛳ(r0, Integer.valueOf(i3));
                    ᛴᛷᲇᲈ.ᛴᛱᛲᛵ(i3, list);
                    ᛵᛲᛴᛵ.ᲈᛵᲇᛶ(ᛵᛲᛴᛵ.ᛶᛴᛵᲁ);
                }
            });
            i = i2;
        }
        this.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ.setOnClickListener(new ᛲᛲᛸᲈ(r21, this.ᲁᲈᲁᛶ, (byte) 7));
    }
}
