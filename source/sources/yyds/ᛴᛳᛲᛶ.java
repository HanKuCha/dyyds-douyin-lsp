package yyds;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.ss.android.ugc.awemes.MainActivity;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛴᛳᛲᛶ extends FrameLayout {
    public final View ᛲᛲᛸᲈ;
    public final View ᛲᛴᲁᛷ;
    public float ᛲᲀᛳᛶ;
    public ValueAnimator ᛳᲈᲁᛲ;
    public final View ᛴᛱᛲᛵ;
    public final TextView ᛵᛷᛶ;
    public final ᛵᛷᛷᲀ ᛵᲇᛴᲇ;
    public final TextView ᛶᛱᛳᛸ;
    public final ᛸᲇᲁᛲ ᛶᛲᲁᲀ;
    public final ᲈᛷᛶᲇ ᛷᲈᛸᲀ;
    public final View ᛸᛳᛱᛷ;
    public final TextView ᛸᛳᛶᲁ;
    public final LinearLayout ᛸᛴᲈᛳ;
    public final ImageView ᲀᛵᛵᲁ;
    public final LinearLayout ᲁᛱᲇᛳ;
    public boolean ᲁᛵᛵᛶ;
    public final TextView ᲁᛵᲀᛵ;
    public final ᛴᲈᛴᛵ ᲁᲈᛳᛸ;
    public final ᛳᲈᛶᛳ ᲁᲈᲁᛶ;
    public final /* synthetic */ MainActivity ᲇᲀᛴᛸ;
    public final TextView ᲇᲈᛱᛵ;
    public ᛸᛱᛴᛵ ᲇᲈᛷᲈ;
    public final TextView ᲈᛴᛱᲇ;
    public final TextView ᲈᛶᛱᛳ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛴᛳᛲᛶ(MainActivity mainActivity, Context context) {
        super(context);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1343908696559616L);
        this.ᲇᲀᛴᛸ = mainActivity;
        setClipChildren(false);
        setClipToPadding(false);
        setOutlineProvider(new ᲀᲇᲇᛳ((byte) 1));
        View view = new View(context);
        List list = MainActivity.ᛴᛸᲁᛷ;
        view.setBackground(MainActivity.ᛶᲈᛸ(mainActivity.ᛸᛳᛱᛷ(1711669518), mainActivity.ᛵᛷᛶ(24), null, 0));
        view.setAlpha(0.12f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.leftMargin = mainActivity.ᛲᛴᲁᛷ(10);
        layoutParams.rightMargin = mainActivity.ᛲᛴᲁᛷ(10);
        layoutParams.bottomMargin = mainActivity.ᛲᛴᲁᛷ(26);
        view.setLayoutParams(layoutParams);
        this.ᛴᛱᛲᛵ = view;
        View view2 = new View(context);
        view2.setBackground(MainActivity.ᛶᲈᛸ(mainActivity.ᛸᛳᛱᛷ(1711669395), mainActivity.ᛵᛷᛶ(24), null, 0));
        view2.setAlpha(0.17f);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.leftMargin = mainActivity.ᛲᛴᲁᛷ(5);
        layoutParams2.rightMargin = mainActivity.ᛲᛴᲁᛷ(5);
        layoutParams2.bottomMargin = mainActivity.ᛲᛴᲁᛷ(20);
        view2.setLayoutParams(layoutParams2);
        this.ᛲᛲᛸᲈ = view2;
        addView(view);
        addView(view2);
        ᛳᲈᛶᛳ r4 = new ᛳᲈᛶᛳ(mainActivity, context);
        r4.setCameraDistance(mainActivity.getResources().getDisplayMetrics().density * 7200.0f);
        r4.setElevation(0.0f);
        r4.setStateListAnimator(null);
        r4.setLayerType(2, null);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams3.bottomMargin = mainActivity.ᛲᛴᲁᛷ(24);
        r4.setLayoutParams(layoutParams3);
        this.ᲁᲈᲁᛶ = r4;
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams4.leftMargin = mainActivity.ᛲᛴᲁᛷ(1);
        layoutParams4.topMargin = mainActivity.ᛲᛴᲁᛷ(1);
        layoutParams4.rightMargin = mainActivity.ᛲᛴᲁᛷ(1);
        layoutParams4.bottomMargin = mainActivity.ᛲᛴᲁᛷ(1);
        ᲈᛷᛶᲇ r9 = new ᲈᛷᛶᲇ(mainActivity, context);
        r9.setImportantForAccessibility(2);
        r9.setClickable(false);
        this.ᛷᲈᛸᲀ = r9;
        r4.addView(r9, new FrameLayout.LayoutParams(layoutParams4));
        ᛸᲇᲁᛲ r10 = new ᛸᲇᲁᛲ(context);
        r10.setClipToOutline(true);
        r10.setOutlineProvider(new ᲈᛱᛶᛱ(mainActivity, (byte) 2));
        this.ᛶᛲᲁᲀ = r10;
        r4.addView(r10, new FrameLayout.LayoutParams(layoutParams4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(mainActivity.ᛲᛴᲁᛷ(16), mainActivity.ᛲᛴᲁᛷ(14), mainActivity.ᛲᛴᲁᛷ(16), mainActivity.ᛲᛴᲁᛷ(12));
        r4.addView(linearLayout, new FrameLayout.LayoutParams(layoutParams4));
        ᛴᲈᛴᛵ r11 = new ᛴᲈᛴᛵ(mainActivity, context);
        r11.setImportantForAccessibility(2);
        r11.setClickable(false);
        this.ᲁᲈᛳᛸ = r11;
        r4.addView(r11, new FrameLayout.LayoutParams(layoutParams4));
        r4.ᛴᛱᛲᛵ = new ᲁᛵᛲᛸ(this, (byte) 4);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setOverScrollMode(2);
        linearLayout.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        scrollView.addView(linearLayout2, new FrameLayout.LayoutParams(-1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(mainActivity.ᛲᛴᲁᛷ(72), mainActivity.ᛲᛴᲁᛷ(72));
        layoutParams5.topMargin = mainActivity.ᛲᛴᲁᛷ(8);
        frameLayout.setLayoutParams(layoutParams5);
        View view3 = new View(context);
        view3.setAlpha(0.9f);
        view3.setLayoutParams(new FrameLayout.LayoutParams(mainActivity.ᛲᛴᲁᛷ(72), mainActivity.ᛲᛴᲁᛷ(72)));
        this.ᛸᛳᛱᛷ = view3;
        frameLayout.addView(view3);
        ImageView imageView = new ImageView(context);
        imageView.setLayoutParams(new FrameLayout.LayoutParams(mainActivity.ᛲᛴᲁᛷ(56), mainActivity.ᛲᛴᲁᛷ(56), 17));
        imageView.setClipToOutline(true);
        imageView.setOutlineProvider(new ᲈᛱᛶᛱ(mainActivity, (byte) 1));
        imageView.setClickable(true);
        imageView.setFocusable(true);
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.selectableItemBackgroundBorderless, typedValue, true);
        imageView.setForeground(context.getDrawable(typedValue.resourceId));
        imageView.setOnClickListener(new ᛸᛵᛱᛱ(mainActivity, imageView, (byte) 2));
        this.ᲀᛵᛵᲁ = imageView;
        frameLayout.addView(imageView);
        linearLayout2.addView(frameLayout);
        TextView textView = new TextView(context);
        textView.setTextSize(20.0f);
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView.setTypeface(typeface);
        textView.setTextColor(mainActivity.ᛸᛳᛱᛷ(1711669495));
        textView.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity(17);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams6.topMargin = mainActivity.ᛲᛴᲁᛷ(12);
        textView.setLayoutParams(layoutParams6);
        this.ᲁᛵᲀᛵ = textView;
        linearLayout2.addView(textView);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(11.0f);
        textView2.setTextColor(mainActivity.ᛸᛳᛱᛷ(1711669509));
        textView2.setMaxLines(1);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams7.topMargin = mainActivity.ᛲᛴᲁᛷ(4);
        textView2.setLayoutParams(layoutParams7);
        this.ᲈᛶᛱᛳ = textView2;
        linearLayout2.addView(textView2);
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams8.topMargin = mainActivity.ᛲᛴᲁᛷ(16);
        layoutParams8.leftMargin = mainActivity.ᛲᛴᲁᛷ(8);
        layoutParams8.rightMargin = mainActivity.ᛲᛴᲁᛷ(8);
        linearLayout3.setLayoutParams(layoutParams8);
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(0);
        linearLayout4.setGravity(16);
        linearLayout4.setPadding(mainActivity.ᛲᛴᲁᛷ(10), mainActivity.ᛲᛴᲁᛷ(5), mainActivity.ᛲᛴᲁᛷ(11), mainActivity.ᛲᛴᲁᛷ(5));
        this.ᲁᛱᲇᛳ = linearLayout4;
        View view4 = new View(context);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(mainActivity.ᛲᛴᲁᛷ(7), mainActivity.ᛲᛴᲁᛷ(7));
        layoutParams9.rightMargin = mainActivity.ᛲᛴᲁᛷ(6);
        view4.setLayoutParams(layoutParams9);
        this.ᛲᛴᲁᛷ = view4;
        linearLayout4.addView(view4);
        TextView textView3 = new TextView(context);
        textView3.setTextSize(11.5f);
        textView3.setTypeface(typeface);
        this.ᲇᲈᛱᛵ = textView3;
        linearLayout4.addView(textView3);
        linearLayout3.addView(linearLayout4);
        linearLayout3.addView(new View(context), new LinearLayout.LayoutParams(0, 1, 1.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        linearLayout5.setOrientation(1);
        linearLayout5.setGravity(8388613);
        linearLayout5.setPadding(mainActivity.ᛲᛴᲁᛷ(10), mainActivity.ᛲᛴᲁᛷ(4), mainActivity.ᛲᛴᲁᛷ(10), mainActivity.ᛲᛴᲁᛷ(4));
        TextView textView4 = new TextView(context);
        textView4.setTextSize(18.0f);
        Typeface typeface2 = Typeface.MONOSPACE;
        textView4.setTypeface(Typeface.create(typeface2, 1));
        textView4.setTextColor(mainActivity.ᛸᛳᛱᛷ(1711669495));
        textView4.setMaxLines(1);
        textView4.setEllipsize(truncateAt);
        textView4.setGravity(8388613);
        this.ᛵᛷᛶ = textView4;
        linearLayout5.addView(textView4);
        TextView textView5 = new TextView(context);
        textView5.setTextSize(10.0f);
        textView5.setTypeface(typeface2);
        textView5.setTextColor(mainActivity.ᛸᛳᛱᛷ(1711669509));
        textView5.setMaxLines(1);
        textView5.setEllipsize(truncateAt);
        textView5.setGravity(8388613);
        textView5.setPadding(0, mainActivity.ᛲᛴᲁᛷ(2), 0, 0);
        this.ᛸᛳᛶᲁ = textView5;
        linearLayout5.addView(textView5);
        linearLayout3.addView(linearLayout5);
        linearLayout2.addView(linearLayout3);
        View view5 = new View(context);
        view5.setBackgroundColor(mainActivity.ᛸᛳᛱᛷ(1711669366));
        view5.setAlpha(0.3f);
        LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(-1, mainActivity.ᛲᛴᲁᛷ(1));
        layoutParams10.topMargin = mainActivity.ᛲᛴᲁᛷ(14);
        layoutParams10.leftMargin = mainActivity.ᛲᛴᲁᛷ(16);
        layoutParams10.rightMargin = mainActivity.ᛲᛴᲁᛷ(16);
        view5.setLayoutParams(layoutParams10);
        linearLayout2.addView(view5);
        TextView textView6 = new TextView(context);
        textView6.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1343943056297984L));
        textView6.setTextSize(12.0f);
        textView6.setTypeface(typeface);
        textView6.setTextColor(mainActivity.ᛸᛳᛱᛷ(1711669509));
        textView6.setGravity(17);
        LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams11.topMargin = mainActivity.ᛲᛴᲁᛷ(14);
        linearLayout2.addView(textView6, layoutParams11);
        ᛵᛷᛷᲀ r3 = new ᛵᛷᛷᲀ(context);
        r3.setPadding(0, mainActivity.ᛲᛴᲁᛷ(6), 0, 0);
        this.ᛵᲇᛴᲇ = r3;
        linearLayout2.addView(r3, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        LinearLayout.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams12.topMargin = mainActivity.ᛲᛴᲁᛷ(8);
        linearLayout6.setLayoutParams(layoutParams12);
        this.ᛸᛴᲈᛳ = linearLayout6;
        TextView textView7 = new TextView(context);
        textView7.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1343968826101760L));
        textView7.setTextSize(12.5f);
        textView7.setTypeface(typeface);
        textView7.setGravity(17);
        textView7.setPadding(mainActivity.ᛲᛴᲁᛷ(12), mainActivity.ᛲᛴᲁᛷ(8), mainActivity.ᛲᛴᲁᛷ(12), mainActivity.ᛲᛴᲁᛷ(8));
        textView7.setMinimumHeight(mainActivity.ᛲᛴᲁᛷ(40));
        textView7.setVisibility(8);
        this.ᲈᛴᛱᲇ = textView7;
        linearLayout6.addView(textView7, new LinearLayout.LayoutParams(-2, -2));
        ᲈᛵᲇᛶ(textView7, mainActivity.ᛵᛷᛶ(999));
        TextView textView8 = new TextView(context);
        textView8.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1343994595905536L));
        textView8.setTextSize(12.5f);
        textView8.setTypeface(typeface);
        textView8.setGravity(17);
        textView8.setTextColor(MainActivity.ᛲᲀᛳᛶ(mainActivity));
        textView8.setPadding(mainActivity.ᛲᛴᲁᛷ(16), mainActivity.ᛲᛴᲁᛷ(8), mainActivity.ᛲᛴᲁᛷ(16), mainActivity.ᛲᛴᲁᛷ(8));
        textView8.setMinimumHeight(mainActivity.ᛲᛴᲁᛷ(40));
        this.ᛶᛱᛳᛸ = textView8;
        linearLayout6.addView(textView8, new LinearLayout.LayoutParams(-2, -2));
        linearLayout.addView(linearLayout6);
        ᲈᛵᲇᛶ(textView8, mainActivity.ᛵᛷᛶ(999));
        r4.setOnClickListener(new ᛲᛲᛸᲈ(mainActivity, this, (byte) 18));
        addView(r4);
    }

    public static void ᲇᛲᛲᛳ(ᛴᛳᛲᛶ r1, TextView textView, boolean z, int i, int i2, int i3) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        }
        layoutParams2.width = z ? 0 : -1;
        layoutParams2.weight = z ? 1.0f : 0.0f;
        layoutParams2.setMarginStart(i);
        layoutParams2.setMarginEnd(i2);
        textView.setLayoutParams(layoutParams2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ᛸᲇᲁᛲ r0 = this.ᛶᛲᲁᲀ;
        ValueAnimator valueAnimator = r0.ᛸᛳᛱᛷ;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        r0.ᛸᛳᛱᛷ = null;
        ValueAnimator valueAnimator2 = this.ᛳᲈᲁᛲ;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.ᛳᲈᲁᛲ = null;
        super.onDetachedFromWindow();
    }

    public final void ᛶᛴᛵᲁ() {
        float f;
        boolean z = this.ᲁᛵᛵᛶ;
        MainActivity mainActivity = this.ᲇᲀᛴᛸ;
        if (z) {
            List list = MainActivity.ᛴᛸᲁᛷ;
            f = -mainActivity.ᲇᲈᛱᛵ(2.2f);
        } else {
            f = 0.0f;
        }
        float f2 = this.ᛲᲀᛳᛶ * (-3.0f);
        View view = this.ᛴᛱᛲᛵ;
        view.setRotation(f2);
        List list2 = MainActivity.ᛴᛸᲁᛷ;
        view.setTranslationY((0.45f * f) + (mainActivity.ᛵᛷᛶ(14) * this.ᛲᲀᛳᛶ));
        float f3 = this.ᛲᲀᛳᛶ * (-1.5f);
        View view2 = this.ᛲᛲᛸᲈ;
        view2.setRotation(f3);
        view2.setTranslationY((f * 0.7f) + (mainActivity.ᛵᛷᛶ(7) * this.ᛲᲀᛳᛶ));
    }

    public final void ᲈᛵᲇᛶ(TextView textView, float f) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(f);
        List list = MainActivity.ᛴᛸᲁᛷ;
        RippleDrawable rippleDrawable = new RippleDrawable(ColorStateList.valueOf(MainActivity.ᛸᛲᛵᲁ(0.3f, this.ᲇᲀᛴᛸ.ᛷᲀᛴᛱ(true), -1)), null, gradientDrawable);
        if (textView.getForeground() == null) {
            textView.setForeground(rippleDrawable);
        }
        final ᛶᲀᛳᛲ r3 = new ᛶᲀᛳᛲ();
        ᛸᛸᛴᛸ r0 = new ᛸᛸᛴᛸ(f);
        textView.getOverlay().add(r0);
        r3.ᛴᛱᛲᛵ = r0;
        textView.setOnTouchListener(new View.OnTouchListener() { // from class: yyds.ᛱᲇᲈᛲ
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1 && action != 3) {
                        return false;
                    }
                    view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                    return false;
                }
                view.animate().scaleX(0.97f).scaleY(0.97f).setDuration(120L).start();
                ᛸᛸᛴᛸ r4 = (ᛸᛸᛴᛸ) r3.ᛴᛱᛲᛵ;
                if (r4 == null) {
                    return false;
                }
                int width = view.getWidth();
                int height = view.getHeight();
                if (width <= 0 || height <= 0) {
                    return false;
                }
                r4.ᲇᛸᛵᛶ = 0.0f;
                r4.ᛴᛱᛲᛵ = true;
                r4.scheduleSelf(new ᛳᛷᛳᛴ(r4, System.currentTimeMillis()), 0L);
                r4.invalidateSelf();
                return false;
            }
        });
    }
}
