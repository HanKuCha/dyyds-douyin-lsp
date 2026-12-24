package yyds;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ss.android.ugc.awemes.MainActivity;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲇᛴᛸᲇ extends ᛱᛶᛴᛷ {
    public final /* synthetic */ MainActivity ᛸᛲᛵᲁ;
    public ᛴᛲᛱ ᲇᛲᛲᛳ;
    public final ArrayList ᲈᛵᲇᛶ = new ArrayList();

    public ᲇᛴᛸᲇ(MainActivity mainActivity) {
        this.ᛸᛲᛵᲁ = mainActivity;
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final void ᛲᛲᛸᲈ(ᛳᛵᲁᲈ r4) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1401822035578880L);
        if (r4 instanceof ᲁᲀᛱᲀ) {
            ᛴᛳᛲᛶ r3 = ((ᲁᲀᛱᲀ) r4).ᲈᛶᛱᛳ;
            r3.ᲁᛵᛵᛶ = false;
            r3.ᛶᛴᛵᲁ();
            ᛳᲈᛶᛳ r0 = r3.ᲁᲈᲁᛶ;
            r0.ᛶᛴᛵᲁ();
            ᛴᲈᛴᛵ r1 = r3.ᲁᲈᛳᛸ;
            r1.ᲀᛵᛵᲁ = -1.0f;
            r1.ᛷᲈᛸᲀ = -1.0f;
            r1.ᲁᲈᛳᛸ = false;
            r1.invalidate();
            r0.animate().cancel();
            ᛸᲇᲁᛲ r5 = r3.ᛶᛲᲁᲀ;
            ValueAnimator valueAnimator = r5.ᛸᛳᛱᛷ;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            r5.ᛸᛳᛱᛷ = null;
            ValueAnimator valueAnimator2 = r3.ᛳᲈᲁᛲ;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            r3.ᛳᲈᲁᛲ = null;
        }
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final ᛳᛵᲁᲈ ᛴᛱᛲᛵ(ViewGroup viewGroup, int i) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1401693186560000L);
        MainActivity mainActivity = this.ᛸᛲᛵᲁ;
        if (i != 1) {
            if (i == 3) {
                Context context = viewGroup.getContext();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1401723251331072L);
                ᛴᛳᛲᛶ r0 = new ᛴᛳᛲᛶ(mainActivity, context);
                List list = MainActivity.ᛴᛸᲁᛷ;
                ᲈᲁᲀᲀ r1 = new ᲈᲁᲀᲀ((int) (mainActivity.getResources().getDisplayMetrics().widthPixels * 0.74f), -1);
                ((ViewGroup.MarginLayoutParams) r1).topMargin = mainActivity.ᛲᛴᲁᛷ(2);
                ((ViewGroup.MarginLayoutParams) r1).bottomMargin = mainActivity.ᛲᛴᲁᛷ(4);
                r0.setLayoutParams(r1);
                return new ᲁᲀᛱᲀ(r0);
            }
            Context context2 = viewGroup.getContext();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1401852100349952L);
            ᛸᲀᛱᛷ r2 = new ᛸᲀᛱᛷ(mainActivity, context2);
            r2.setOrientation(1);
            List list2 = MainActivity.ᛴᛸᲁᛷ;
            int i2 = mainActivity.ᛲᛴᲁᛷ(14);
            r2.setPadding(i2, i2, i2, i2);
            ᲈᲁᲀᲀ r3 = new ᲈᲁᲀᲀ(-1, -2);
            ((ViewGroup.MarginLayoutParams) r3).bottomMargin = mainActivity.ᛲᛴᲁᛷ(14);
            r2.setLayoutParams(r3);
            return new ᛳᛸᛶᛳ(this, r2);
        }
        LinearLayout linearLayout = new LinearLayout(viewGroup.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        List list3 = MainActivity.ᛴᛸᲁᛷ;
        linearLayout.setPadding(mainActivity.ᛲᛴᲁᛷ(20), mainActivity.ᛲᛴᲁᛷ(34), mainActivity.ᛲᛴᲁᛷ(20), mainActivity.ᛲᛴᲁᛷ(34));
        linearLayout.setBackground(MainActivity.ᛶᲈᛸ(mainActivity.ᛸᛳᛱᛷ(1711669323), mainActivity.ᛵᛷᛶ(16), Integer.valueOf(mainActivity.ᛸᛳᛱᛷ(1711669366)), mainActivity.ᛲᛴᲁᛷ(1)));
        ᲈᲁᲀᲀ r9 = new ᲈᲁᲀᲀ(-1, -2);
        ((ViewGroup.MarginLayoutParams) r9).bottomMargin = mainActivity.ᛲᛴᲁᛷ(12);
        linearLayout.setLayoutParams(r9);
        TextView textView = new TextView(viewGroup.getContext());
        textView.setTextSize(16.0f);
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView.setTypeface(typeface);
        textView.setGravity(17);
        textView.setTextColor(mainActivity.ᛸᛳᛱᛷ(1711669495));
        linearLayout.addView(textView);
        TextView textView2 = new TextView(viewGroup.getContext());
        textView2.setTextSize(13.0f);
        textView2.setGravity(17);
        textView2.setTextColor(mainActivity.ᛸᛳᛱᛷ(1711669509));
        textView2.setPadding(0, mainActivity.ᛲᛴᲁᛷ(8), 0, 0);
        textView2.setLineSpacing(mainActivity.ᛵᛷᛶ(2), 1.0f);
        linearLayout.addView(textView2);
        TextView textView3 = new TextView(viewGroup.getContext());
        textView3.setTextSize(13.0f);
        textView3.setTypeface(typeface);
        textView3.setGravity(17);
        textView3.setTextColor(mainActivity.ᛷᲀᛴᛱ(true));
        textView3.setPadding(mainActivity.ᛲᛴᲁᛷ(14), mainActivity.ᛲᛴᲁᛷ(7), mainActivity.ᛲᛴᲁᛷ(14), mainActivity.ᛲᛴᲁᛷ(7));
        textView3.setMinimumHeight(mainActivity.ᛲᛴᲁᛷ(48));
        textView3.setMinWidth(mainActivity.ᛲᛴᲁᛷ(88));
        textView3.setBackground(MainActivity.ᛶᲈᛸ(MainActivity.ᛸᛲᛵᲁ(0.1f, mainActivity.ᛷᲀᛴᛱ(true), mainActivity.ᛸᛳᛱᛷ(1711669323)), mainActivity.ᛵᛷᛶ(999), Integer.valueOf(MainActivity.ᛸᛲᛵᲁ(0.3f, mainActivity.ᛷᲀᛴᛱ(true), mainActivity.ᛸᛳᛱᛷ(1711669323))), mainActivity.ᛲᛴᲁᛷ(1)));
        textView3.setClickable(true);
        textView3.setFocusable(true);
        textView3.setVisibility(8);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = mainActivity.ᛲᛴᲁᛷ(16);
        textView3.setLayoutParams(layoutParams);
        linearLayout.addView(textView3);
        linearLayout.setLayoutParams(new ᲈᲁᲀᲀ((int) (mainActivity.getResources().getDisplayMetrics().widthPixels * 0.74f), -1));
        linearLayout.setGravity(17);
        return new ᛸᛲᲀᲀ(linearLayout);
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final int ᛶᛴᛵᲁ() {
        ArrayList arrayList = this.ᲈᛵᲇᛶ;
        return arrayList.size() + ((!arrayList.isEmpty() || this.ᲇᛲᛲᛳ == null) ? 0 : 1);
    }

    public final void ᲁᲈᲁᛶ(ᛴᛲᛱ r3) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1401392538849280L);
        this.ᲈᛵᲇᛶ.clear();
        this.ᲇᛲᛲᛳ = r3;
        MainActivity mainActivity = this.ᛸᛲᛵᲁ;
        TextView textView = mainActivity.ᛳᲈᲁᛲ;
        if (textView != null) {
            textView.setText(r3.ᛶᛴᛵᲁ);
        }
        ᲇᛲᛲᛳ();
        mainActivity.ᛶᛵ();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // yyds.ᛱᛶᛴᛷ
    public final void ᲇᛸᛵᛶ(ᛳᛵᲁᲈ r27, int i) {
        int i2;
        int i3;
        ᛸᛱᛴᛵ r2;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1401791970807808L);
        byte b = 10;
        if (r27 instanceof ᛸᛲᲀᲀ) {
            ᛸᛲᲀᲀ r1 = (ᛸᛲᲀᲀ) r27;
            ᛴᛲᛱ r0 = this.ᲇᛲᛲᛳ;
            if (r0 == null) {
                r0 = MainActivity.ᲈᛴᛱᲇ();
            }
            TextView textView = r1.ᛸᛴᲈᛳ;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1387012988342272L);
            r1.ᲈᛶᛱᛳ.setText(r0.ᛶᛴᛵᲁ);
            r1.ᛵᲇᛴᲇ.setText(r0.ᲈᛵᲇᛶ);
            String str = r0.ᲇᛲᛲᛳ;
            if (str == null || r0.ᛸᛲᛵᲁ == null) {
                textView.setVisibility(8);
                textView.setOnClickListener(null);
                return;
            } else {
                textView.setText(str);
                textView.setVisibility(0);
                textView.setOnClickListener(new ᛵᲇᛴᲇ(r0, b));
                return;
            }
        }
        boolean z = r27 instanceof ᲁᲀᛱᲀ;
        ArrayList arrayList = this.ᲈᛵᲇᛶ;
        if (z) {
            ᛴᛳᛲᛶ r3 = ((ᲁᲀᛱᲀ) r27).ᲈᛶᛱᛳ;
            ᲈᛶᛴᛵ r4 = (ᲈᛶᛴᛵ) arrayList.get(i);
            TextView textView2 = r3.ᛸᛳᛶᲁ;
            MainActivity mainActivity = r3.ᲇᲀᛴᛸ;
            ᛵᛷᛷᲀ r13 = r3.ᛵᲇᛴᲇ;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1344016070742016L);
            String str2 = r4.ᲈᛵᲇᛶ;
            List<String> list = r4.ᛲᛲᛸᲈ;
            String str3 = r4.ᲇᛸᛵᛶ;
            ᛳᲈᛶᛳ r15 = r3.ᲁᲈᲁᛶ;
            r15.animate().cancel();
            boolean z2 = r4.ᲁᲈᲁᛶ;
            List list2 = MainActivity.ᛴᛸᲁᛷ;
            int i4 = mainActivity.ᛷᲀᛴᛱ(z2);
            float f = mainActivity.ᛵᛷᛶ(26);
            int i5 = mainActivity.ᛷᲀᛴᛱ(z2);
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{MainActivity.ᛸᛲᛵᲁ(0.18f, -16777216, i5), i5, MainActivity.ᛸᛲᛵᲁ(0.52f, i5, -1)});
            gradientDrawable.setCornerRadius(f);
            r15.setBackground(gradientDrawable);
            ᲈᛷᛶᲇ r5 = r3.ᛷᲈᛸᲀ;
            boolean z3 = mainActivity.ᛸᛳᛶᲁ();
            r5.ᲁᲈᲁᛶ = i4;
            r5.ᛸᛳᛱᛷ = z3;
            r5.invalidate();
            ᛴᲈᛴᛵ r6 = r3.ᲁᲈᛳᛸ;
            r6.ᛸᛳᛱᛷ = i4;
            r6.invalidate();
            r3.ᛴᛱᛲᛵ.setBackground(MainActivity.ᛶᲈᛸ(i4, mainActivity.ᛵᛷᛶ(26), null, 0));
            r3.ᛲᛲᛸᲈ.setBackground(MainActivity.ᛶᲈᛸ(MainActivity.ᛸᛲᛵᲁ(0.5f, i4, -1), mainActivity.ᛵᛷᛶ(26), null, 0));
            ᛸᛱᛴᛵ r7 = new ᛸᛱᛴᛵ(i4, mainActivity.ᲇᲈᛱᛵ(2.6f));
            r3.ᲇᲈᛷᲈ = r7;
            r3.ᛸᛳᛱᛷ.setBackground(r7);
            r3.ᲀᛵᛵᲁ.setImageDrawable(r4.ᛴᛱᛲᛵ);
            TextView textView3 = r3.ᲁᛵᲀᛵ;
            String str4 = r4.ᛶᛴᛵᲁ;
            textView3.setText(str4);
            r3.ᲈᛶᛱᛳ.setText(str2);
            TextView textView4 = r3.ᲇᲈᛱᛵ;
            textView4.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(z2 ? -1344033250611200L : -1344050430480384L));
            textView4.setTextColor(i4);
            r3.ᛲᛴᲁᛷ.setBackground(MainActivity.ᛶᲈᛸ(i4, mainActivity.ᛵᛷᛶ(999), null, 0));
            r3.ᲁᛱᲇᛳ.setBackground(MainActivity.ᛶᲈᛸ(MainActivity.ᛸᛲᛵᲁ(0.1f, i4, mainActivity.ᛸᛳᛱᛷ(1711669323)), mainActivity.ᛵᛷᛶ(999), Integer.valueOf(MainActivity.ᛸᛲᛵᲁ(0.35f, i4, mainActivity.ᛸᛳᛱᛷ(1711669323))), mainActivity.ᛲᛴᲁᛷ(1)));
            TextView textView5 = r3.ᛵᛷᛶ;
            String str5 = r4.ᲇᛲᛲᛳ;
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str5)) {
                str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1344067610349568L);
            }
            textView5.setText(str5);
            textView2.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1344076200284160L).concat(ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str3) ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1344089085186048L) : str3));
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str3)) {
                i3 = mainActivity.ᛸᛳᛱᛷ(1711669520);
                i2 = 1711669509;
            } else {
                i2 = 1711669509;
                i3 = mainActivity.ᛸᛳᛱᛷ(1711669509);
            }
            textView2.setTextColor(i3);
            r13.removeAllViews();
            if (list.isEmpty()) {
                Context context = r3.getContext();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1344106265055232L);
                r13.addView(mainActivity.ᲁᲈᲁᛶ(context, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1344174984531968L), mainActivity.ᛸᛳᛱᛷ(i2), mainActivity.ᛸᛳᛱᛷ(1711669517), null, false));
            } else {
                for (String str6 : list) {
                    Context context2 = r3.getContext();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1344205049303040L);
                    r13.addView(mainActivity.ᛶᛲᲈᲈ(context2, str6, ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str6, str3), i4));
                }
            }
            ᛸᲇᲁᛲ r8 = r3.ᛶᛲᲁᲀ;
            r8.getClass();
            if (!ValueAnimator.areAnimatorsEnabled()) {
                r8.invalidate();
            } else if (r8.ᛸᛳᛱᛷ == null) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(100000L);
                valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                valueAnimatorOfFloat.setRepeatCount(-1);
                valueAnimatorOfFloat.addUpdateListener(new ᲇᛶᛲ((Object) r8, (byte) 5));
                valueAnimatorOfFloat.start();
                r8.ᛸᛳᛱᛷ = valueAnimatorOfFloat;
            }
            byte b2 = 4;
            if (ValueAnimator.areAnimatorsEnabled() && (r2 = r3.ᲇᲈᛷᲈ) != null) {
                ValueAnimator valueAnimator = r3.ᛳᲈᲁᛲ;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 360.0f);
                valueAnimatorOfFloat2.setDuration(2600L);
                valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                valueAnimatorOfFloat2.setRepeatCount(-1);
                valueAnimatorOfFloat2.addUpdateListener(new ᲇᛶᛲ(r2, b2));
                valueAnimatorOfFloat2.start();
                r3.ᛳᲈᲁᛲ = valueAnimatorOfFloat2;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(str4);
            sb.append((char) 65292);
            sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(z2 ? -1344273768779776L : -1344290948648960L));
            r15.setContentDescription(sb.toString());
            LinearLayout linearLayout = r3.ᛸᛴᲈᛳ;
            TextView textView6 = r3.ᛶᛱᛳᛸ;
            TextView textView7 = r3.ᲈᛴᛱᲇ;
            List list3 = MainActivity.ᛴᛸᲁᛷ;
            Set set = mainActivity.ᲇᛵᲀᛷ;
            boolean z4 = (set == null ? ᲁᲇᛸᛴ.ᛴᛱᛲᛵ : set.contains(str2) ? ᲁᲇᛸᛴ.ᛲᛲᛸᲈ : ᲁᲇᛸᛴ.ᲁᲈᲁᛶ) == ᲁᲇᛸᛴ.ᲁᲈᲁᛶ && (mainActivity.ᛱᛸᛷᛸ != null);
            textView7.setVisibility(z4 ? 0 : 8);
            textView7.setEnabled(true);
            textView7.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1344308128518144L));
            if (z4) {
                textView7.setBackground(MainActivity.ᛶᲈᛸ(MainActivity.ᛸᛲᛵᲁ(0.06f, mainActivity.ᛷᲀᛴᛱ(true), mainActivity.ᛸᛳᛱᛷ(1711669323)), mainActivity.ᛵᛷᛶ(999), Integer.valueOf(MainActivity.ᛸᛲᛵᲁ(0.45f, mainActivity.ᛷᲀᛴᛱ(true), mainActivity.ᛸᛳᛱᛷ(1711669323))), mainActivity.ᛲᛴᲁᛷ(1)));
                textView7.setTextColor(mainActivity.ᛷᲀᛴᛱ(true));
            }
            textView6.setBackground(mainActivity.ᛷᲈᛸᲀ());
            textView6.setTextColor(MainActivity.ᛲᲀᛳᛶ(mainActivity));
            Intent launchIntentForPackage = mainActivity.getPackageManager().getLaunchIntentForPackage(str2);
            boolean z5 = launchIntentForPackage != null;
            textView6.setVisibility(z5 ? 0 : 8);
            if (z5) {
                textView6.setOnClickListener(new ᲈᛶᛱᛳ((Object) mainActivity, (Object) r3, (Object) launchIntentForPackage, (byte) 12));
            } else {
                textView6.setOnClickListener(null);
            }
            boolean z6 = z4 && z5;
            linearLayout.setVisibility((z4 || z5) ? 0 : 8);
            linearLayout.setGravity(z6 ? 16 : 17);
            ᛴᛳᛲᛶ.ᲇᛲᛲᛳ(r3, textView7, z6, 0, z6 ? mainActivity.ᛲᛴᲁᛷ(4) : 0, 4);
            ᛴᛳᛲᛶ.ᲇᛲᛲᛳ(r3, textView6, z6, z6 ? mainActivity.ᛲᛴᲁᛷ(4) : 0, 0, 8);
            textView7.setOnClickListener(new ᛲᛲᛸᲈ(r3, r4, (byte) 19));
            return;
        }
        if (r27 instanceof ᛳᛸᛶᛳ) {
            ᛳᛸᛶᛳ r9 = (ᛳᛸᛶᛳ) r27;
            ᲈᛶᛴᛵ r10 = (ᲈᛶᛴᛵ) arrayList.get(i);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-404564989186048L);
            String str7 = r10.ᲈᛵᲇᛶ;
            String str8 = r10.ᲇᛸᛵᛶ;
            List<String> list4 = r10.ᛲᛲᛸᲈ;
            MainActivity mainActivity2 = r9.ᛵᲇᛴᲇ.ᛸᛲᛵᲁ;
            boolean z7 = r10.ᲁᲈᲁᛶ;
            List list5 = MainActivity.ᛴᛸᲁᛷ;
            int i6 = mainActivity2.ᛷᲀᛴᛱ(z7);
            ᛸᲀᛱᛷ r16 = r9.ᲈᛶᛱᛳ;
            r16.ᲁᲈᲁᛶ = i6;
            r16.invalidate();
            StringBuilder sb2 = new StringBuilder();
            String str9 = r10.ᛶᛴᛵᲁ;
            sb2.append(str9);
            sb2.append((char) 65292);
            sb2.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(z7 ? -404582169055232L : -404599348924416L));
            r16.setContentDescription(sb2.toString());
            r16.removeAllViews();
            LinearLayout linearLayout2 = new LinearLayout(r16.getContext());
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(16);
            int i7 = mainActivity2.ᛷᲀᛴᛱ(z7);
            FrameLayout frameLayout = new FrameLayout(r16.getContext());
            frameLayout.setLayoutParams(new LinearLayout.LayoutParams(mainActivity2.ᛲᛴᲁᛷ(54), mainActivity2.ᛲᛴᲁᛷ(54)));
            frameLayout.setBackground(MainActivity.ᛶᲈᛸ(MainActivity.ᲀᛵᛵᲁ(i7, mainActivity2.ᛸᛳᛶᲁ() ? 38 : 26), mainActivity2.ᛵᛷᛶ(17), Integer.valueOf(MainActivity.ᲀᛵᛵᲁ(i7, mainActivity2.ᛸᛳᛶᲁ() ? 116 : 78)), mainActivity2.ᛲᛴᲁᛷ(1)));
            View view = new View(r16.getContext());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(mainActivity2.ᛲᛴᲁᛷ(50), mainActivity2.ᛲᛴᲁᛷ(50));
            layoutParams.gravity = 17;
            view.setLayoutParams(layoutParams);
            view.setBackground(new ᛸᛱᛴᛵ(i7, mainActivity2.ᲇᲈᛱᛵ(1.8f)));
            view.setImportantForAccessibility(2);
            frameLayout.addView(view);
            ImageView imageView = new ImageView(r16.getContext());
            imageView.setImageDrawable(r10.ᛴᛱᛲᛵ);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(mainActivity2.ᛲᛴᲁᛷ(42), mainActivity2.ᛲᛴᲁᛷ(42));
            layoutParams2.gravity = 17;
            imageView.setLayoutParams(layoutParams2);
            imageView.setClipToOutline(true);
            imageView.setOutlineProvider(new ᲈᛱᛶᛱ(mainActivity2, (byte) 0));
            imageView.setClickable(true);
            imageView.setFocusable(true);
            TypedValue typedValue = new TypedValue();
            imageView.getContext().getTheme().resolveAttribute(R.attr.selectableItemBackgroundBorderless, typedValue, true);
            imageView.setForeground(imageView.getContext().getDrawable(typedValue.resourceId));
            imageView.setOnClickListener(new ᛸᛵᛱᛱ(mainActivity2, imageView, (byte) 1));
            frameLayout.addView(imageView);
            linearLayout2.addView(frameLayout);
            LinearLayout linearLayout3 = new LinearLayout(r16.getContext());
            linearLayout3.setOrientation(1);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2, 1.0f);
            layoutParams3.leftMargin = mainActivity2.ᛲᛴᲁᛷ(12);
            linearLayout3.setLayoutParams(layoutParams3);
            TextView textView8 = new TextView(r16.getContext());
            textView8.setText(str9);
            textView8.setTextSize(17.0f);
            Typeface typeface = Typeface.DEFAULT_BOLD;
            textView8.setTypeface(typeface);
            textView8.setTextColor(mainActivity2.ᛸᛳᛱᛷ(1711669495));
            textView8.setMaxLines(1);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView8.setEllipsize(truncateAt);
            linearLayout3.addView(textView8);
            TextView textView9 = new TextView(r16.getContext());
            textView9.setText(str7);
            textView9.setTextSize(12.0f);
            textView9.setTextColor(mainActivity2.ᛸᛳᛱᛷ(1711669509));
            textView9.setPadding(0, mainActivity2.ᛲᛴᲁᛷ(3), 0, 0);
            textView9.setMaxLines(1);
            textView9.setEllipsize(truncateAt);
            linearLayout3.addView(textView9);
            linearLayout2.addView(linearLayout3);
            LinearLayout linearLayout4 = new LinearLayout(r16.getContext());
            linearLayout4.setOrientation(1);
            linearLayout4.setGravity(8388613);
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams4.leftMargin = mainActivity2.ᛲᛴᲁᛷ(10);
            linearLayout4.setLayoutParams(layoutParams4);
            int i8 = mainActivity2.ᛷᲀᛴᛱ(z7);
            Context context3 = r16.getContext();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-404758262714368L);
            TextView textView10 = mainActivity2.ᲁᲈᲁᛶ(context3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(z7 ? -404826982191104L : -404844162060288L), i8, MainActivity.ᲀᛵᛵᲁ(i8, mainActivity2.ᛸᛳᛶᲁ() ? 44 : 24), Integer.valueOf(MainActivity.ᲀᛵᛵᲁ(i8, mainActivity2.ᛸᛳᛶᲁ() ? 122 : 82)), true);
            textView10.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            linearLayout4.addView(textView10);
            Set set2 = mainActivity2.ᲇᛵᲀᛷ;
            ᲁᲇᛸᛴ r11 = set2 == null ? ᲁᲇᛸᛴ.ᛴᛱᛲᛵ : set2.contains(str7) ? ᲁᲇᛸᛴ.ᛲᛲᛸᲈ : ᲁᲇᛸᛴ.ᲁᲈᲁᛶ;
            if (r11 != ᲁᲇᛸᛴ.ᛲᛲᛸᲈ) {
                TextView textView11 = new TextView(r16.getContext());
                ᲁᲇᛸᛴ r12 = ᲁᲇᛸᛴ.ᲁᲈᲁᛶ;
                textView11.setText(r11 == r12 ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-404672363368448L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-404702428139520L));
                textView11.setTextSize(11.0f);
                textView11.setGravity(8388613);
                textView11.setTextColor(mainActivity2.ᛸᛳᛱᛷ(r11 == r12 ? 1711669520 : 1711669509));
                textView11.setMaxLines(1);
                textView11.setPadding(0, mainActivity2.ᛲᛴᲁᛷ(2), 0, 0);
                linearLayout4.addView(textView11);
            }
            linearLayout2.addView(linearLayout4);
            r16.addView(linearLayout2);
            int i9 = mainActivity2.ᛷᲀᛴᛱ(z7);
            String str10 = r10.ᲇᛲᛲᛳ;
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str10)) {
                str10 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-404861341929472L);
            }
            String str11 = ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str8) ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-404869931864064L) : str8;
            LinearLayout linearLayout5 = new LinearLayout(r16.getContext());
            linearLayout5.setOrientation(0);
            linearLayout5.setGravity(16);
            linearLayout5.setPadding(mainActivity2.ᛲᛴᲁᛷ(10), mainActivity2.ᛲᛴᲁᛷ(8), mainActivity2.ᛲᛴᲁᛷ(10), mainActivity2.ᛲᛴᲁᛷ(8));
            linearLayout5.setBackground(MainActivity.ᛶᲈᛸ(MainActivity.ᲀᛵᛵᲁ(i9, mainActivity2.ᛸᛳᛶᲁ() ? 32 : 18), mainActivity2.ᛵᛷᛶ(14), Integer.valueOf(MainActivity.ᲀᛵᛵᲁ(i9, mainActivity2.ᛸᛳᛶᲁ() ? 100 : 62)), mainActivity2.ᛲᛴᲁᛷ(1)));
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams5.topMargin = mainActivity2.ᛲᛴᲁᛷ(12);
            linearLayout5.setLayoutParams(layoutParams5);
            linearLayout5.addView(r9.ᛸᛳᛶᲁ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-404887111733248L), mainActivity2.ᛸᛳᛱᛷ(1711669495), str10));
            linearLayout5.addView(r9.ᲁᛵᲀᛵ());
            linearLayout5.addView(r9.ᛸᛳᛶᲁ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-404908586569728L), ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str8) ? mainActivity2.ᛸᛳᛱᛷ(1711669520) : i9, str11));
            linearLayout5.addView(r9.ᲁᛵᲀᛵ());
            linearLayout5.addView(r9.ᛸᛳᛶᲁ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-404930061406208L), i9, String.valueOf(list4.size())));
            r16.addView(linearLayout5);
            String str12 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-404616528793600L) + list4.size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-404650888531968L);
            LinearLayout linearLayout6 = new LinearLayout(r16.getContext());
            linearLayout6.setOrientation(0);
            linearLayout6.setGravity(16);
            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams6.topMargin = mainActivity2.ᛲᛴᲁᛷ(12);
            linearLayout6.setLayoutParams(layoutParams6);
            View view2 = new View(r16.getContext());
            view2.setLayoutParams(new LinearLayout.LayoutParams(mainActivity2.ᛲᛴᲁᛷ(3), mainActivity2.ᛲᛴᲁᛷ(14)));
            view2.setBackground(MainActivity.ᛶᲈᛸ(i6, mainActivity2.ᛵᛷᛶ(999), null, 0));
            linearLayout6.addView(view2);
            TextView textView12 = new TextView(r16.getContext());
            textView12.setText(str12);
            textView12.setTextSize(11.0f);
            textView12.setTypeface(typeface);
            textView12.setLetterSpacing(0.06f);
            textView12.setTextColor(mainActivity2.ᛸᛳᛱᛷ(1711669509));
            LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(0, -2, 1.0f);
            layoutParams7.leftMargin = mainActivity2.ᛲᛴᲁᛷ(8);
            textView12.setLayoutParams(layoutParams7);
            linearLayout6.addView(textView12);
            TextView textView13 = new TextView(r16.getContext());
            textView13.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-404728197943296L));
            textView13.setTextSize(8.5f);
            textView13.setTypeface(Typeface.create(Typeface.MONOSPACE, 1));
            textView13.setLetterSpacing(0.16f);
            textView13.setTextColor(MainActivity.ᲀᛵᛵᲁ(i6, mainActivity2.ᛸᛳᛶᲁ() ? 186 : 150));
            linearLayout6.addView(textView13);
            r16.addView(linearLayout6);
            int i10 = mainActivity2.ᛷᲀᛴᛱ(z7);
            Context context4 = r16.getContext();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-404951536242688L);
            ᛵᛷᛷᲀ r14 = new ᛵᛷᛷᲀ(context4);
            r14.setPadding(0, mainActivity2.ᛲᛴᲁᛷ(8), 0, 0);
            if (list4.isEmpty()) {
                Context context5 = r16.getContext();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-405020255719424L);
                r14.addView(mainActivity2.ᲁᲈᲁᛶ(context5, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-405088975196160L), mainActivity2.ᛸᛳᛱᛷ(1711669509), mainActivity2.ᛸᛳᛱᛷ(1711669517), null, false));
            } else {
                for (String str13 : list4) {
                    Context context6 = r16.getContext();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-405119039967232L);
                    r14.addView(mainActivity2.ᛶᛲᲈᲈ(context6, str13, ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str13, str8), i10));
                }
            }
            r16.addView(r14);
        }
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final int ᲈᛵᲇᛶ() {
        return (!this.ᲈᛵᲇᛶ.isEmpty() || this.ᲇᛲᛲᛳ == null) ? 3 : 1;
    }
}
