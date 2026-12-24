package yyds;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛳᲁᲀᛲ extends ᲈᛵᛶᛴ {
    public Map ᛴᛱᛲᛵ;
    public final ᛱᛴᛱᲇ ᛸᛲᛵᲁ;
    public final Context ᲇᛲᛲᛳ;
    public final ᲁᛵᲇᛳ ᲇᛸᛵᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛳᲁᲀᛲ(Context context, ᛱᛴᛱᲇ r4, ᲁᛵᲇᛳ r5) {
        super(new ᛱᲇᲁᛳ((byte) 0));
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-322513933963264L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-322548293701632L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-322608423243776L);
        this.ᲇᛲᛲᛳ = context;
        this.ᛸᛲᛵᲁ = r4;
        this.ᲇᛸᛵᛶ = r5;
        this.ᛴᛱᛲᛵ = ᛶᲇᛵᲈ.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final ᛳᛵᲁᲈ ᛴᛱᛲᛵ(ViewGroup viewGroup, int i) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-322720092393472L);
        return new ᲀᛷᛶᛷ(this, ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ).inflate(1712062587, viewGroup, false));
    }

    public final int ᛸᛳᛱᛷ(int i) {
        return (int) ((i * this.ᲇᛲᛲᛳ.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final int ᲁᲈᲁᛶ(int i) {
        Context context = this.ᲇᛲᛲᛳ;
        return context.getResources().getColor(i, context.getTheme());
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final void ᲇᛸᛵᛶ(ᛳᛵᲁᲈ r18, int i) {
        String strConcat;
        String strConcat2;
        String str;
        String upperCase;
        String str2;
        String string;
        ᲀᛷᛶᛷ r2 = (ᲀᛷᛶᛷ) r18;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-322750157164544L);
        ᛱᛵᛴᛶ r3 = this.ᲈᛵᲇᛶ;
        Object obj = r3.ᛴᛱᛲᛵ.get(i);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-322780221935616L);
        ᛱᛴᛱᛱ r4 = (ᛱᛴᛱᛱ) obj;
        Integer num = (Integer) this.ᛴᛱᛲᛵ.get(((ᛱᛴᛱᛱ) r3.ᛴᛱᛲᛵ.get(i)).ᛶᛴᛵᲁ());
        View view = r2.ᲈᛶᛱᛳ;
        TextView textView = r2.ᲇᲈᛷᲈ;
        TextView textView2 = r2.ᲈᛴᛱᲇ;
        TextView textView3 = r2.ᛲᲀᛳᛶ;
        ᛳᲁᲀᛲ r7 = r2.ᲁᛵᛵᛶ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-125435064619008L);
        boolean z = r4.ᲇᛲᛲᛳ;
        int i2 = num != null ? 1 : 0;
        String str3 = r4.ᛸᛲᛵᲁ;
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str3)) {
            str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(z ? -125456539455488L : -125495194161152L);
        }
        textView2.setText(str3);
        textView2.setTypeface(null, i2);
        TextView textView4 = r2.ᛶᛱᛳᛸ;
        int i3 = r4.ᲁᲈᛳᛸ;
        String str4 = r4.ᲁᲈᲁᛶ;
        String str5 = r4.ᛲᛲᛸᲈ;
        String str6 = r4.ᛸᛳᛱᛷ;
        if (z) {
            if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str5)) {
                strConcat = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-125692762656768L).concat(str5);
            } else if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6) || str4.equals(str6)) {
                strConcat = r4.ᲈᛶᛱᛳ == ᛷᲇᲁᛴ.ᛲᛲᛸᲈ ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-125731417362432L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-125752892198912L);
            } else {
                strConcat = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-125714237493248L).concat(str6);
            }
        } else if (i3 > 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(i3);
            strConcat = ᲁᛴᛸᛱ.ᛶᛲᲁᲀ(-125774367035392L, sb);
        } else {
            strConcat = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-125795841871872L);
        }
        textView4.setText(strConcat);
        String string2 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(r4.ᛲᛴᲁᛷ.replace('\n', ' ').replace('\r', ' ')).toString();
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string2)) {
            strConcat2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-125808726773760L);
        } else if (ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(string2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-125813021741056L), false) || ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(string2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-125821611675648L), false)) {
            strConcat2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-125830201610240L);
        } else {
            strConcat2 = ᛷᛶᲈᛳ.ᛳᛶᲇᛵ(42, string2).concat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(string2.length() > 42 ? -125860266381312L : -125868856315904L));
        }
        textView.setText(strConcat2);
        CharSequence text = textView.getText();
        textView.setVisibility((text == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(text)) ? 8 : 0);
        TextView textView5 = r2.ᛳᲈᲁᛲ;
        long j = r4.ᲁᛱᲇᛳ;
        r7.getClass();
        if (j <= 0) {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-322836056510464L);
        } else {
            if (j < 10000000000L) {
                j *= 1000;
            }
            str = new SimpleDateFormat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-322840351477760L), Locale.getDefault()).format(new Date(j));
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-322891891085312L);
        }
        textView5.setText(str);
        ImageView imageView = r2.ᛵᲇᛴᲇ;
        TextView textView6 = r2.ᛸᛴᲈᛳ;
        String str7 = r4.ᛷᲈᛸᲀ;
        if (z) {
            String string3 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str3).toString();
            Character chValueOf = string3.length() == 0 ? null : Character.valueOf(string3.charAt(0));
            if (chValueOf == null || (string = chValueOf.toString()) == null) {
                upperCase = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-125675582787584L);
            } else {
                Locale locale = Locale.getDefault();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-125533848866816L);
                upperCase = string.toUpperCase(locale);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-125602568343552L);
            }
        } else {
            upperCase = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-125684172722176L);
        }
        textView6.setText(upperCase);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(r7.ᲁᲈᲁᛶ(z ? 1711669387 : 1711669522));
        gradientDrawable.setStroke(r7.ᛸᛳᛱᛷ(1), r7.ᲁᲈᲁᛶ(z ? 1711669384 : 1711669509));
        textView6.setBackground(gradientDrawable);
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str7)) {
            ᛵᛵᛱᲈ r5 = com.bumptech.glide.ᛶᛴᛵᲁ.ᲇᛸᛵᛶ(imageView);
            r5.getClass();
            r5.ᛶᛴᛵᲁ(new ᛲᲈᛶᲇ(imageView));
            imageView.setVisibility(8);
            textView6.setVisibility(0);
        } else {
            textView6.setVisibility(0);
            imageView.setVisibility(0);
            ((ᛱᲁᛸᲇ) com.bumptech.glide.ᛶᛴᛵᲁ.ᲇᛸᛵᛶ(imageView).ᲇᛲᛲᛳ(str7).ᲈᛵᲇᛶ()).ᛳᲈᲁᛲ(imageView);
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(r7.ᛸᛳᛱᛷ(14));
        gradientDrawable2.setColor(r7.ᲁᲈᲁᛶ(i2 == 0 ? 1711669323 : 1711669387));
        gradientDrawable2.setStroke(r7.ᛸᛳᛱᛷ(i2 != 0 ? 2 : 1), r7.ᲁᲈᲁᛶ(i2 != 0 ? 1711669384 : 1711669366));
        view.setBackground(gradientDrawable2);
        if (i2 == 0) {
            str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-125520963964928L);
        } else {
            str2 = r7.ᛸᛲᛵᲁ == ᛱᛴᛱᲇ.ᛴᛱᛲᛵ ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-125525258932224L) : num.toString();
        }
        textView3.setText(str2);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setShape(1);
        gradientDrawable3.setColor(i2 != 0 ? r7.ᲁᲈᲁᛶ(1711669384) : 0);
        gradientDrawable3.setStroke(r7.ᛸᛳᛱᛷ(1), r7.ᲁᲈᲁᛶ(i2 == 0 ? 1711669426 : 1711669384));
        textView3.setBackground(gradientDrawable3);
        textView3.setTextColor(r7.ᲁᲈᲁᛶ(i2 != 0 ? 1711669401 : 1711669426));
        view.setOnClickListener(new ᛲᛲᛸᲈ(r7, r4, (byte) 5));
    }
}
