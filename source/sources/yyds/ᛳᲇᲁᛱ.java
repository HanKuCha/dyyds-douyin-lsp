package yyds;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛳᲇᲁᛱ extends ᛱᛶᛴᛷ {
    public final float ᛲᛲᛸᲈ;
    public final ᲀᛸᲁᛱ ᛴᛱᛲᛵ;
    public final Integer ᛸᛲᛵᲁ;
    public final boolean ᛸᛳᛱᛷ;
    public final ArrayList ᲁᲈᲁᛶ;
    public final LinkedHashSet ᲇᛲᛲᛳ;
    public final ᲀᛸᲁᛱ ᲇᛸᛵᛶ;
    public final Context ᲈᛵᲇᛶ;

    public ᛳᲇᲁᛱ(Context context, LinkedHashSet linkedHashSet, Integer num, ᲀᛸᲁᛱ r6, ᲀᛸᲁᛱ r7, boolean z) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-90796153376768L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-90830513115136L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-90886347689984L);
        this.ᲈᛵᲇᛶ = context;
        this.ᲇᛲᛲᛳ = linkedHashSet;
        this.ᛸᛲᛵᲁ = num;
        this.ᲇᛸᛵᛶ = r6;
        this.ᛴᛱᛲᛵ = r7;
        this.ᛲᛲᛸᲈ = context.getResources().getDisplayMetrics().density;
        this.ᲁᲈᲁᛶ = new ArrayList();
        this.ᛸᛳᛱᛷ = z;
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final void ᛲᛲᛸᲈ(ᛳᛵᲁᲈ r3) {
        ᲇᛱᛱᲀ r4 = (ᲇᛱᛱᲀ) r3;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-91122570891264L);
        ImageView imageView = r4.ᛵᲇᛴᲇ;
        ᛵᛵᛱᲈ r0 = com.bumptech.glide.ᛶᛴᛵᲁ.ᲇᛸᛵᛶ(imageView);
        r0.getClass();
        r0.ᛶᛴᛵᲁ(new ᛲᲈᛶᲇ(imageView));
        imageView.setImageDrawable(null);
        FrameLayout frameLayout = r4.ᲈᛶᛱᛳ;
        frameLayout.setOnClickListener(null);
        frameLayout.setOnLongClickListener(null);
        r4.ᛶᛱᛳᛸ.setOnClickListener(null);
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final ᛳᛵᲁᲈ ᛴᛱᛲᛵ(ViewGroup viewGroup, int i) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-91006606774272L);
        Context context = this.ᲈᛵᲇᛶ;
        FrameLayout frameLayout = new FrameLayout(context);
        ᲈᲁᲀᲀ r11 = new ᲈᲁᲀᲀ(-1, ᲁᲈᲁᛶ(84));
        r11.setMargins(ᲁᲈᲁᛶ(3), ᲁᲈᲁᛶ(3), ᲁᲈᲁᛶ(3), ᲁᲈᲁᛶ(3));
        frameLayout.setLayoutParams(r11);
        frameLayout.setPadding(ᲁᲈᲁᛶ(6), ᲁᲈᲁᛶ(6), ᲁᲈᲁᛶ(6), ᲁᲈᲁᛶ(6));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        textView.setTextSize(11.0f);
        textView.setTextColor(textView.getContext().getColor(1711669426));
        textView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-91036671545344L));
        textView2.setTextSize(12.0f);
        textView2.setTextColor(-1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(textView2.getContext().getColor(1711669384));
        textView2.setBackground(gradientDrawable);
        textView2.setLayoutParams(new FrameLayout.LayoutParams(ᲁᲈᲁᛶ(22), ᲁᲈᲁᛶ(22), 8388693));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.ic_menu_info_details);
        imageView2.setImageTintList(ColorStateList.valueOf(imageView2.getContext().getColor(1711669426)));
        imageView2.setContentDescription(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-91045261479936L));
        imageView2.setBackground(imageView2.getContext().getDrawable(R.drawable.list_selector_background));
        imageView2.setPadding(ᲁᲈᲁᛶ(3), ᲁᲈᲁᛶ(3), ᲁᲈᲁᛶ(3), ᲁᲈᲁᛶ(3));
        imageView2.setLayoutParams(new FrameLayout.LayoutParams(ᲁᲈᲁᛶ(24), ᲁᲈᲁᛶ(24), 8388659));
        frameLayout.addView(imageView);
        frameLayout.addView(textView);
        frameLayout.addView(textView2);
        frameLayout.addView(imageView2);
        return new ᲇᛱᛱᲀ(frameLayout, imageView, textView, textView2, imageView2);
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final int ᛶᛴᛵᲁ() {
        return this.ᲁᲈᲁᛶ.size();
    }

    public final void ᛸᛳᛱᛷ(List list) {
        int iNextInt;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-90967952068608L);
        ArrayList arrayList = this.ᲁᲈᲁᛶ;
        if (arrayList.size() == list.size()) {
            Iterable iterable = ᛸᲁᛴᛵ.ᲇᲈᛱᛵ(arrayList);
            if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                return;
            }
            Iterator it = iterable.iterator();
            do {
                ᲈᲈᛵᛱ r2 = (ᲈᲈᛵᛱ) it;
                if (!r2.ᲁᲈᲁᛶ) {
                    return;
                }
                iNextInt = r2.nextInt();
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((ᛳᛵᛳ) arrayList.get(iNextInt)).ᲇᛲᛲᛳ(), ((ᛳᛵᛳ) list.get(iNextInt)).ᲇᛲᛲᛳ())) {
                    break;
                }
            } while (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((ᛳᛵᛳ) arrayList.get(iNextInt)).ᲇᛸᛵᛶ(), ((ᛳᛵᛳ) list.get(iNextInt)).ᲇᛸᛵᛶ()));
        }
        arrayList.clear();
        arrayList.addAll(list);
        ᲇᛲᛲᛳ();
    }

    public final int ᲁᲈᲁᛶ(int i) {
        return (int) ((i * this.ᛲᛲᛸᲈ) + 0.5f);
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final void ᲇᛸᛵᛶ(ᛳᛵᲁᲈ r11, int i) {
        ᲇᛱᛱᲀ r12 = (ᲇᛱᛱᲀ) r11;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-91066736316416L);
        ImageView imageView = r12.ᛶᛱᛳᛸ;
        TextView textView = r12.ᛸᛴᲈᛳ;
        FrameLayout frameLayout = r12.ᲈᛶᛱᛳ;
        ᛳᛵᛳ r3 = (ᛳᛵᛳ) this.ᲁᲈᲁᛶ.get(i);
        ImageView imageView2 = r12.ᛵᲇᛴᲇ;
        String str = r3.ᛶᛴᛵᲁ();
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-91096801087488L);
        }
        imageView2.setContentDescription(str);
        String str2 = r3.ᛶᛴᛵᲁ();
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
            str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-91109685989376L);
        }
        textView.setText(str2);
        int i2 = 8;
        textView.setVisibility(ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(r3.ᲇᛸᛵᛶ()) ? 0 : 8);
        ᛵᛵᛱᲈ r1 = com.bumptech.glide.ᛶᛴᛵᲁ.ᲇᛸᛵᛶ(imageView2);
        r1.getClass();
        r1.ᛶᛴᛵᲁ(new ᛲᲈᛶᲇ(imageView2));
        if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(r3.ᲇᛸᛵᛶ())) {
            com.bumptech.glide.ᛶᛴᛵᲁ.ᲇᛸᛵᛶ(imageView2).ᲇᛲᛲᛳ(r3.ᲇᛸᛵᛶ()).ᛳᲈᲁᛲ(imageView2);
        }
        boolean z = this.ᛸᛳᛱᛷ;
        boolean z2 = z && this.ᲇᛲᛲᛳ.contains(r3.ᲇᛲᛲᛳ());
        r12.ᲈᛴᛱᲇ.setVisibility(z2 ? 0 : 8);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(ᲁᲈᲁᛶ(10));
        gradientDrawable.setColor(0);
        gradientDrawable.setStroke(ᲁᲈᲁᛶ(z2 ? 2 : 1), this.ᲈᛵᲇᛶ.getColor(z2 ? 1711669384 : 1711669366));
        frameLayout.setBackground(gradientDrawable);
        if (z && this.ᛴᛱᛲᛵ != null) {
            i2 = 0;
        }
        imageView.setVisibility(i2);
        imageView.setOnClickListener(new ᛲᛲᛸᲈ(this, r3, (byte) 17));
        frameLayout.setOnClickListener(new ᛵᲇᛳ(this, r3, r12, i));
        frameLayout.setOnLongClickListener(new ᛷᛳᛸᛲ(this, r3, (byte) 4));
    }

    public /* synthetic */ ᛳᲇᲁᛱ(Context context, LinkedHashSet linkedHashSet, Integer num, ᲀᛸᲁᛱ r11, ᛶᛸᲁᛴ r12, int i) {
        this(context, linkedHashSet, num, r11, (ᲀᛸᲁᛱ) ((i & 16) != 0 ? null : r12), true);
    }
}
