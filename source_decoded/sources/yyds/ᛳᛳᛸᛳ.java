package yyds;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.kongzue.dialogx.util.views.DialogScrollView;
import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;
import com.kongzue.dialogx.util.views.MaxRelativeLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛳᛸᛳ {
    public MaxRelativeLayout bkg;
    public final TextView ᛲᛲᛸᲈ;
    public final TextView ᛲᛴᲁᛷ;
    public ᛷᲇᲀᛲ ᛴᛱᛲᛵ;
    public final TextView ᛵᛷᛶ;
    public final ImageView ᛶᛲᲁᲀ;
    public ᛷᛵᲀᲀ ᛶᛴᛵᲁ;
    public final ViewGroup ᛷᲈᛸᲀ;
    public final ImageView ᛸᛲᛵᲁ;
    public final ViewGroup ᛸᛳᛱᛷ;
    public final ArrayList ᛸᛳᛶᲁ;
    public final RelativeLayout ᲀᛵᛵᲁ;
    public final LinearLayout ᲁᛱᲇᛳ;
    public float ᲁᛵᲀᛵ = -1.0f;
    public final ImageView ᲁᲈᛳᛸ;
    public final View ᲁᲈᲁᛶ;
    public final RelativeLayout ᲇᛲᛲᛳ;
    public final TextView ᲇᛸᛵᛶ;
    public final TextView ᲇᲈᛱᛵ;
    public final DialogXBaseRelativeLayout ᲈᛵᲇᛶ;
    public final /* synthetic */ ᛱᛷᲇᛸ ᲈᛶᛱᛳ;

    public ᛳᛳᛸᛳ(ᛱᛷᲇᛸ r11, View view) {
        this.ᲈᛶᛱᛳ = r11;
        if (view == null) {
            return;
        }
        r11.getClass();
        r11.ᛲᛲᛸᲈ = new WeakReference(view);
        DialogXBaseRelativeLayout dialogXBaseRelativeLayout = (DialogXBaseRelativeLayout) view.findViewById(1711866044);
        this.ᲈᛵᲇᛶ = dialogXBaseRelativeLayout;
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(1711866035);
        this.ᲇᛲᛲᛳ = relativeLayout;
        this.bkg = (MaxRelativeLayout) view.findViewById(1711866006);
        this.ᛸᛲᛵᲁ = (ImageView) view.findViewById(1711866527);
        TextView textView = (TextView) view.findViewById(1711867343);
        this.ᲇᛸᛵᛶ = textView;
        this.ᛴᛱᛲᛵ = (ᛷᲇᲀᛲ) view.findViewById(1711866908);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(1711866038);
        this.ᛲᛲᛸᲈ = (TextView) view.findViewById(1711867342);
        View viewFindViewWithTag = view.findViewWithTag("split");
        this.ᲁᲈᲁᛶ = viewFindViewWithTag;
        this.ᛸᛳᛱᛷ = (ViewGroup) view.findViewById(1711866042);
        this.ᲀᛵᛵᲁ = (RelativeLayout) view.findViewById(1711866039);
        byte b = 1;
        if (!r11.ᛳᲁᲇ) {
            ViewGroup viewGroup = (ViewGroup) textView.getParent();
            ((ViewGroup) linearLayout.getParent()).removeView(linearLayout);
            viewGroup.addView(linearLayout, 1, new ViewGroup.LayoutParams(-1, -2));
        }
        this.ᛷᲈᛸᲀ = (ViewGroup) view.findViewWithTag("cancelBox");
        this.ᲁᛱᲇᛳ = (LinearLayout) view.findViewById(1711866037);
        TextView textView2 = (TextView) view.findViewById(1711866147);
        this.ᛲᛴᲁᛷ = textView2;
        TextView textView3 = (TextView) view.findViewById(1711866148);
        this.ᲇᲈᛱᛵ = textView3;
        TextView textView4 = (TextView) view.findViewById(1711866149);
        this.ᛵᛷᛶ = textView4;
        this.ᲁᲈᛳᛸ = (ImageView) view.findViewWithTag("imgPositiveButtonSplit");
        this.ᛶᛲᲁᲀ = (ImageView) view.findViewWithTag("imgOtherButtonSplit");
        this.ᛸᛳᛶᲁ = ᛱᛴᲀᲁ.ᛷᲈᛸᲀ(view);
        r11.ᛷᲀᛸᛶ = 1;
        ᲁᛳᲀᛸ r12 = r11.ᲇᲈᛱᛵ;
        r11.ᛲᛴᲁᛷ().setTranslationZ(0.0f);
        WeakReference weakReference = ᛱᲇᲇᲈ.ᛶᛴᛵᲁ;
        ᛷᲁᲁᛶ r8 = r11.ᛸᛲᲁᲀ;
        if (r8 == null) {
            r11.ᛸᛲᲁᲀ = null;
            r8 = null;
        }
        if (r8 == null) {
            r11.ᛸᛲᲁᲀ = null;
        }
        if (r11.ᛶᛱᛸᛲ == null) {
            r11.ᛶᛱᛸᛲ = null;
        }
        if (r11.ᛶᛷᛷᛶ == null) {
            r11.ᛶᛷᛷᛶ = null;
        }
        if (r11.ᲀᲈᛳᲁ == null) {
            r11.ᲀᲈᛳᲁ = null;
        }
        if (textView != null) {
            textView.getPaint().setFakeBoldText(true);
        }
        if (textView2 != null) {
            textView2.getPaint().setFakeBoldText(true);
        }
        if (textView4 != null) {
            textView4.getPaint().setFakeBoldText(true);
        }
        if (textView3 != null) {
            textView3.getPaint().setFakeBoldText(true);
        }
        relativeLayout.setY(r11.ᲈᛶᛱᛳ() == null ? Resources.getSystem().getDisplayMetrics().heightPixels : r11.ᲈᛶᛱᛳ().getMeasuredHeight());
        dialogXBaseRelativeLayout.ᲇᛸᛵᛶ(r11.ᲀᛱᛶ);
        byte b2 = 0;
        dialogXBaseRelativeLayout.ᲁᲈᛳᛸ = new ᲇᛶᛶᛱ(this, b2);
        if (textView2 != null) {
            textView2.setOnClickListener(new ᛷᛸᛸᲈ(this, b2));
        }
        if (textView3 != null) {
            textView3.setOnClickListener(new ᛷᛸᛸᲈ(this, b));
        }
        byte b3 = 2;
        if (textView4 != null) {
            textView4.setOnClickListener(new ᛷᛸᛸᲈ(this, b3));
        }
        if (viewFindViewWithTag != null) {
            r12.getClass();
            int i = r11.ᛲᲀᛳᛶ() ? 1711800721 : 1711800722;
            r11.ᛲᲀᛳᛶ();
            viewFindViewWithTag.setBackgroundResource(i);
            ViewGroup.LayoutParams layoutParams = viewFindViewWithTag.getLayoutParams();
            layoutParams.height = 1;
            viewFindViewWithTag.setLayoutParams(layoutParams);
        }
        dialogXBaseRelativeLayout.ᛶᛲᲁᲀ = new ᛷᛲᛴᛵ((Object) this, (byte) 5);
        relativeLayout.post(new ᲀᛱᛲᲀ(this, b3));
        ᲀᛱᛲᲀ r13 = new ᲀᛱᛲᲀ(this, b2);
        long j = r11.ᛸᛳᛶᲁ;
        ᛱᛴᲀᲁ.ᛵᛸᛵᛴ(j < 0 ? 300L : j, r13);
        r11.dialogImpl = this;
        ᲇᛲᛲᛳ();
    }

    public final void ᛶᛴᛵᲁ(View view) {
        ᛱᛷᲇᛸ r0 = this.ᲈᛶᛱᛳ;
        r0.getClass();
        byte b = 0;
        if (view != null) {
            view.setEnabled(false);
        }
        if (r0.ᛵᛷᛶ() == null || r0.ᛵᲇᛴᲇ) {
            return;
        }
        ᛳᛱᛶᛸ r5 = r0.ᛴᛸᲁᛷ;
        if (r5 == null) {
            r5 = new ᛳᛱᛶᛸ(this, b);
            r0.ᛴᛸᲁᛷ = r5;
        }
        byte b2 = 1;
        r0.ᛵᲇᛴᲇ = true;
        if (r5 == null) {
            r5 = new ᛳᛱᛶᛸ(this, b);
            r0.ᛴᛸᲁᛷ = r5;
        }
        r5.ᲀᛵᛵᲁ(r0);
        ᲀᛱᛲᲀ r6 = new ᲀᛱᛲᲀ(this, b2);
        long j = r0.ᲁᛵᲀᛵ;
        if (j == -1) {
            j = 300;
        }
        ᛱᛴᲀᲁ.ᛵᛸᛵᛴ(j, r6);
    }

    public final void ᲇᛲᛲᛳ() {
        int i;
        GradientDrawable gradientDrawable;
        ViewGroup viewGroup = this.ᛷᲈᛸᲀ;
        ImageView imageView = this.ᛸᛲᛵᲁ;
        View view = this.ᲁᲈᲁᛶ;
        TextView textView = this.ᛲᛴᲁᛷ;
        TextView textView2 = this.ᛲᛲᛸᲈ;
        TextView textView3 = this.ᲇᛸᛵᛶ;
        TextView textView4 = this.ᛵᛷᛶ;
        TextView textView5 = this.ᲇᲈᛱᛵ;
        ᛱᛷᲇᛸ r9 = this.ᲈᛶᛱᛳ;
        DialogXBaseRelativeLayout dialogXBaseRelativeLayout = this.ᲈᛵᲇᛶ;
        if (dialogXBaseRelativeLayout != null) {
            Activity activity = r9.ᛵᛷᛶ();
            ᛱᛷᲇᛸ r12 = r9.ᲀᛱᛶ;
            if (activity != null) {
                MaxRelativeLayout maxRelativeLayout = this.bkg;
                WeakReference weakReference = ᛱᲇᲇᲈ.ᛶᛴᛵᲁ;
                maxRelativeLayout.getClass();
                this.bkg.getClass();
                this.bkg.setMinimumWidth(0);
                this.bkg.setMinimumHeight(0);
                dialogXBaseRelativeLayout.ᛲᛲᛸᲈ = r9.ᛷᲈᛸᲀ;
                int[] iArr = r9.ᲈᛶᛱᛳ;
                int i2 = iArr[0];
                int i3 = iArr[1];
                int i4 = iArr[2];
                byte b = 3;
                int i5 = iArr[3];
                int[] iArr2 = dialogXBaseRelativeLayout.ᛶᛱᛳᛸ;
                iArr2[0] = i2;
                iArr2[1] = i3;
                iArr2[2] = i4;
                iArr2[3] = i5;
                ᛱᛴᲀᲁ.ᛶᛲᲈᲈ(textView3, r9.ᛱᛸᛷᛸ);
                ᛱᛴᲀᲁ.ᛶᛲᲈᲈ(textView2, r9.ᲇᛵᲀᛷ);
                ᛱᛴᲀᲁ.ᲇᛱᲈᛵ(textView3, null);
                ᛱᛴᲀᲁ.ᲇᛱᲈᛵ(textView2, null);
                ᛱᛴᲀᲁ.ᲇᛱᲈᛵ(textView, r9.ᛶᛱᛸᛲ);
                ᛱᛴᲀᲁ.ᲇᛱᲈᛵ(textView5, r9.ᛶᛷᛷᛶ);
                ᛱᛴᲀᲁ.ᲇᛱᲈᛵ(textView4, r9.ᛸᛲᲁᲀ);
                if (!r9.ᲁᛳᛵᲀ) {
                    dialogXBaseRelativeLayout.setClickable(false);
                } else if (r9.ᛶᛱᛸᛲ()) {
                    dialogXBaseRelativeLayout.setOnClickListener(new ᛷᛸᛸᲈ(this, b));
                } else {
                    dialogXBaseRelativeLayout.setOnClickListener(null);
                }
                this.ᲇᛲᛲᛳ.setOnClickListener(new ᛷᛸᛸᲈ(this, (byte) 4));
                if (r9.ᛶᛵ > -1.0f) {
                    if ((this.bkg.getBackground() instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) this.bkg.getBackground()) != null) {
                        float f = r9.ᛶᛵ;
                        gradientDrawable.setCornerRadii(new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f});
                    }
                    this.bkg.setOutlineProvider(new ᛸᛴᛵᛵ(this, (byte) 0));
                    this.bkg.setClipToOutline(true);
                    ArrayList arrayList = this.ᛸᛳᛶᲁ;
                    if (arrayList != null) {
                        Iterator it = arrayList.iterator();
                        if (it.hasNext()) {
                            ((View) it.next()).getClass();
                            ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                            return;
                        }
                    }
                }
                ᲈᲇᛱᲀ r10 = r9.ᲇᲀᛴᛸ;
                if (r10 != null && r10.ᛲᛲᛸᲈ() != null) {
                    r9.ᲇᲀᛴᛸ.ᲈᛵᲇᛶ(this.ᲀᛵᛵᲁ, r12);
                    if (r9.ᲇᲀᛴᛸ.ᛲᛲᛸᲈ() instanceof ᛷᲇᲀᛲ) {
                        ᛷᲇᲀᛲ r11 = this.ᛴᛱᛲᛵ;
                        if (r11 instanceof DialogScrollView) {
                            ((DialogScrollView) r11).setVerticalScrollBarEnabled(false);
                        }
                        this.ᛴᛱᛲᛵ = (ᛷᲇᲀᛲ) r9.ᲇᲀᛴᛸ.ᛲᛲᛸᲈ();
                    } else {
                        KeyEvent.Callback callbackFindViewWithTag = r9.ᲇᲀᛴᛸ.ᛲᛲᛸᲈ().findViewWithTag("ScrollController");
                        if (callbackFindViewWithTag instanceof ᛷᲇᲀᛲ) {
                            ᛷᲇᲀᛲ r13 = this.ᛴᛱᛲᛵ;
                            if (r13 instanceof DialogScrollView) {
                                ((DialogScrollView) r13).setVerticalScrollBarEnabled(false);
                            }
                            this.ᛴᛱᛲᛵ = (ᛷᲇᲀᛲ) callbackFindViewWithTag;
                        }
                    }
                }
                if (r9.ᛳᲁᲇ() && r9.ᛶᛱᛸᛲ()) {
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                } else if (imageView != null) {
                    imageView.setVisibility(8);
                }
                ᛷᛵᲀᲀ r2 = this.ᛶᛴᛵᲁ;
                if (r2 != null) {
                    r2.ᛶᛴᛵᲁ(r12, this);
                }
                if (view == null) {
                    i = 0;
                } else if (textView3.getVisibility() == 0 || textView2.getVisibility() == 0) {
                    i = 0;
                    view.setVisibility(0);
                } else {
                    view.setVisibility(8);
                    i = 0;
                }
                if (viewGroup != null) {
                    if (ᛱᛴᲀᲁ.ᲁᛵᛵᛶ(r9.ᲀᲈᛳᲁ)) {
                        viewGroup.setVisibility(8);
                    } else {
                        viewGroup.setVisibility(i);
                    }
                }
                ᛱᛴᲀᲁ.ᛶᛲᲈᲈ(textView4, r9.ᛶᲈᛸ);
                ᛱᛴᲀᲁ.ᛶᛲᲈᲈ(textView, r9.ᲀᲈᛳᲁ);
                ᛱᛴᲀᲁ.ᛶᛲᲈᲈ(textView5, r9.ᛵᛸᛵᛴ);
                LinearLayout linearLayout = this.ᲁᛱᲇᛳ;
                if (linearLayout != null) {
                    linearLayout.setVisibility(((textView == null || textView.getVisibility() != 0) && (textView5 == null || textView5.getVisibility() != 0) && (textView4 == null || textView4.getVisibility() != 0)) ? 8 : i);
                }
                ImageView imageView2 = this.ᲁᲈᛳᛸ;
                if (imageView2 != null) {
                    imageView2.setVisibility(textView4.getVisibility());
                }
                ImageView imageView3 = this.ᛶᛲᲁᲀ;
                if (imageView3 != null) {
                    imageView3.setVisibility(textView5.getVisibility());
                }
            }
        }
    }

    public final void ᲈᛵᲇᛶ() {
        ᛱᛷᲇᛸ r0 = this.ᲈᛶᛱᛳ;
        boolean z = r0.ᛶᛱᛸᛲ();
        DialogXBaseRelativeLayout dialogXBaseRelativeLayout = this.ᲈᛵᲇᛶ;
        if (z) {
            new ᛶᛷᛵᛴ((byte) 1);
            ᛶᛴᛵᲁ(dialogXBaseRelativeLayout);
            return;
        }
        long j = r0.ᲁᛵᲀᛵ;
        if (j < 0) {
            j = 300;
        }
        RelativeLayout relativeLayout = this.ᲇᛲᛲᛳ;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(relativeLayout, "y", relativeLayout.getY(), dialogXBaseRelativeLayout.getUnsafePlace().top);
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.start();
    }
}
