package yyds;

import android.content.Context;
import android.content.res.Resources;
import android.text.InputFilter;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Space;
import android.widget.TextView;
import com.kongzue.dialogx.util.views.DialogScrollView;
import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;
import com.kongzue.dialogx.util.views.MaxRelativeLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲇᛶᲀ {
    public MaxRelativeLayout bkg;
    public final RelativeLayout ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛳᲇᲇᛶ ᛲᛴᲁᛷ;
    public final ViewGroup ᛴᛱᛲᛵ;
    public final TextView ᛶᛲᲁᲀ;
    public final ArrayList ᛶᛴᛵᲁ;
    public final View ᛷᲈᛸᲀ;
    public ᛷᲇᲀᛲ ᛸᛲᛵᲁ;
    public final LinearLayout ᛸᛳᛱᛷ;
    public final TextView ᲀᛵᛵᲁ;
    public final TextView ᲁᛱᲇᛳ;
    public final View ᲁᲈᛳᛸ;
    public final EditText ᲁᲈᲁᛶ;
    public final TextView ᲇᛲᛲᛳ;
    public final TextView ᲇᛸᛵᛶ;
    public final DialogXBaseRelativeLayout ᲈᛵᲇᛶ;

    public ᲇᲇᛶᲀ(ᛳᲇᲇᛶ r9, View view) {
        this.ᛲᛴᲁᛷ = r9;
        if (view == null) {
            return;
        }
        r9.ᛲᛲᛸᲈ = new WeakReference(view);
        DialogXBaseRelativeLayout dialogXBaseRelativeLayout = (DialogXBaseRelativeLayout) view.findViewById(1711866044);
        this.ᲈᛵᲇᛶ = dialogXBaseRelativeLayout;
        this.bkg = (MaxRelativeLayout) view.findViewById(1711866006);
        TextView textView = (TextView) view.findViewById(1711867343);
        this.ᲇᛲᛲᛳ = textView;
        this.ᛸᛲᛵᲁ = (ᛷᲇᲀᛲ) view.findViewById(1711866908);
        TextView textView2 = (TextView) view.findViewById(1711867342);
        this.ᲇᛸᛵᛶ = textView2;
        this.ᛴᛱᛲᛵ = (ViewGroup) view.findViewById(1711866042);
        this.ᛲᛲᛸᲈ = (RelativeLayout) view.findViewById(1711866039);
        this.ᲁᲈᲁᛶ = (EditText) view.findViewById(1711867350);
        this.ᛸᛳᛱᛷ = (LinearLayout) view.findViewById(1711866037);
        TextView textView3 = (TextView) view.findViewById(1711866148);
        this.ᲀᛵᛵᲁ = textView3;
        this.ᛷᲈᛸᲀ = view.findViewById(1711867018);
        this.ᲁᲈᛳᛸ = view.findViewWithTag("split");
        TextView textView4 = (TextView) view.findViewById(1711866147);
        this.ᛶᛲᲁᲀ = textView4;
        TextView textView5 = (TextView) view.findViewById(1711866149);
        this.ᲁᛱᲇᛳ = textView5;
        this.ᛶᛴᛵᲁ = ᛱᛴᲀᲁ.ᛷᲈᛸᲀ(view);
        r9.ᛲᛴᲁᛷ().setTranslationZ(0.0f);
        WeakReference weakReference = ᛱᲇᲇᲈ.ᛶᛴᛵᲁ;
        if (r9.ᛳᲁᲇ == null) {
            r9.ᛳᲁᲇ = null;
        }
        if (r9.ᛶᛱᛸᛲ == null) {
            r9.ᛶᛱᛸᛲ = null;
        }
        TextPaint paint = textView.getPaint();
        byte b = 1;
        paint.setFakeBoldText(true);
        textView4.getPaint().setFakeBoldText(true);
        textView5.getPaint().setFakeBoldText(true);
        textView3.getPaint().setFakeBoldText(true);
        textView2.setMovementMethod(LinkMovementMethod.getInstance());
        dialogXBaseRelativeLayout.ᛸᛲᛵᲁ(0.0f);
        dialogXBaseRelativeLayout.ᲇᛸᛵᛶ(r9.ᲇᛵᲀᛷ);
        dialogXBaseRelativeLayout.ᲁᲈᛳᛸ = new ᲇᛶᛶᛱ(this, b);
        dialogXBaseRelativeLayout.ᛶᛲᲁᲀ = new ᛷᛲᛴᛵ((Object) this, (byte) 27);
        textView5.setOnClickListener(new ᛵᲁᛲᲈ(this, (byte) 0));
        textView4.setOnClickListener(new ᛵᲁᛲᲈ(this, b));
        textView3.setOnClickListener(new ᛵᲁᛲᲈ(this, (byte) 2));
        r9.dialogImpl = this;
        ᲇᛲᛲᛳ();
    }

    public final void ᛶᛴᛵᲁ(View view) {
        if (view != null) {
            view.setEnabled(false);
        }
        ᛳᲇᲇᛶ r3 = this.ᛲᛴᲁᛷ;
        if (r3.ᛵᛷᛶ() == null || r3.ᛵᲇᛴᲇ) {
            return;
        }
        ᛳᛱᛶᛸ r0 = r3.ᛵᛸᛵᛴ;
        byte b = 1;
        if (r0 == null) {
            r0 = new ᛳᛱᛶᛸ(this, b);
            r3.ᛵᛸᛵᛴ = r0;
        }
        r3.ᛵᲇᛴᲇ = true;
        if (r0 == null) {
            r0 = new ᛳᛱᛶᛸ(this, b);
            r3.ᛵᛸᛵᛴ = r0;
        }
        r0.ᲀᛵᛵᲁ(r3);
        ᛱᛴᲀᲁ.ᛵᛸᛵᛴ(ᲈᛵᲇᛶ(null), new ᛵᲁᲈᲁ(this, (byte) 13));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v13 */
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
    public final void ᲇᛲᛲᛳ() {
        int i;
        ?? r15;
        TextView textView = this.ᲇᛸᛵᛶ;
        TextView textView2 = this.ᲇᛲᛲᛳ;
        RelativeLayout relativeLayout = this.ᛲᛲᛸᲈ;
        TextView textView3 = this.ᲀᛵᛵᲁ;
        TextView textView4 = this.ᛶᛲᲁᲀ;
        TextView textView5 = this.ᲁᛱᲇᛳ;
        EditText editText = this.ᲁᲈᲁᛶ;
        LinearLayout linearLayout = this.ᛸᛳᛱᛷ;
        ᛳᲇᲇᛶ r9 = this.ᛲᛴᲁᛷ;
        ᛱᛴᲀᲁ r10 = r9.ᲇᛵᲀᛷ;
        ᲁᛳᲀᛸ r11 = r9.ᲇᲈᛱᛵ;
        DialogXBaseRelativeLayout dialogXBaseRelativeLayout = this.ᲈᛵᲇᛶ;
        if (dialogXBaseRelativeLayout == null || r9.ᛵᛷᛶ() == null) {
            return;
        }
        dialogXBaseRelativeLayout.ᛲᛲᛸᲈ = r9.ᛷᲈᛸᲀ;
        int[] iArr = r9.ᲈᛶᛱᛳ;
        int i2 = iArr[0];
        byte b = 1;
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        int[] iArr2 = dialogXBaseRelativeLayout.ᛶᛱᛳᛸ;
        iArr2[0] = i2;
        iArr2[1] = i3;
        iArr2[2] = i4;
        iArr2[3] = i5;
        MaxRelativeLayout maxRelativeLayout = this.bkg;
        WeakReference weakReference = ᛱᲇᲇᲈ.ᛶᛴᛵᲁ;
        maxRelativeLayout.getClass();
        this.bkg.getClass();
        this.bkg.setMinimumWidth(0);
        this.bkg.setMinimumHeight(0);
        View viewFindViewWithTag = dialogXBaseRelativeLayout.findViewWithTag("dialogx_editbox");
        if (r9.ᲇᛵᲀᛷ instanceof ᲁᛳᲇᛳ) {
            if (viewFindViewWithTag != null) {
                viewFindViewWithTag.setVisibility(0);
            }
            editText.setVisibility(0);
            if (editText != dialogXBaseRelativeLayout) {
                dialogXBaseRelativeLayout.ᲈᛶᛱᛳ = new WeakReference(editText);
            }
        } else {
            if (editText != null) {
                r9.ᲈᛴᛱᲇ(editText, false);
                editText.clearFocus();
            }
            if (viewFindViewWithTag != null) {
                viewFindViewWithTag.setVisibility(8);
            }
            editText.setVisibility(8);
        }
        dialogXBaseRelativeLayout.setClickable(true);
        if (r9.ᛴᛸᲁᛷ > -1.0f) {
            this.bkg.setOutlineProvider(new ᛸᛴᛵᛵ(this, b));
            this.bkg.setClipToOutline(true);
            ArrayList arrayList = this.ᛶᛴᛵᲁ;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    ((View) it.next()).getClass();
                    ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                    return;
                }
            }
        }
        String str = r9.ᲁᛱᲀᲈ;
        if (str == null) {
            str = null;
        }
        ᛱᛴᲀᲁ.ᛶᛲᲈᲈ(textView2, str);
        ᛱᛴᲀᲁ.ᛶᛲᲈᲈ(textView, r9.ᛷᲀᛴᛱ);
        ᛱᛴᲀᲁ.ᛶᛲᲈᲈ(textView5, r9.ᛵᛱᛲᛴ);
        ᛱᛴᲀᲁ.ᛶᛲᲈᲈ(textView4, r9.ᛶᛲᲈᲈ);
        ᛱᛴᲀᲁ.ᛶᛲᲈᲈ(textView3, r9.ᲇᛱᲈᛵ);
        editText.setText(r9.ᲁᛳᛵᲀ);
        editText.setHint(r9.ᛶᛵ);
        View view = this.ᛷᲈᛸᲀ;
        if (view != null) {
            if (r9.ᲇᛱᲈᛵ == null) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
            }
        }
        ᛱᛴᲀᲁ.ᲇᛱᲈᛵ(textView2, null);
        ᛱᛴᲀᲁ.ᲇᛱᲈᛵ(textView, null);
        ᛱᛴᲀᲁ.ᲇᛱᲈᛵ(textView5, null);
        ᛱᛴᲀᲁ.ᲇᛱᲈᛵ(textView4, r9.ᛳᲁᲇ);
        ᛱᛴᲀᲁ.ᲇᛱᲈᛵ(textView3, null);
        if (linearLayout != null) {
            linearLayout.setVisibility(((textView4 == null || textView4.getVisibility() != 0) && (textView3 == null || textView3.getVisibility() != 0) && (textView5 == null || textView5.getVisibility() != 0)) ? 8 : 0);
        }
        ᛳᲈᛵᛱ r1 = r9.ᛶᛱᛸᛲ;
        int i6 = 4;
        if (r1 != null) {
            int i7 = r1.ᲈᛵᲇᛶ;
            if (r1.ᛶᛴᛵᲁ != -1) {
                int i8 = i7 & 15;
                if (i8 != 1 && i8 != 2 && i8 != 3 && i8 != 4) {
                    i7 = 1;
                }
                editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(r9.ᛶᛱᛸᛲ.ᛶᛴᛵᲁ)});
            }
            if (r9.ᛶᛱᛸᛲ.ᲇᛲᛲᛳ) {
                i7 |= 131072;
            }
            editText.setInputType(i7);
            r9.ᛶᛱᛸᛲ.getClass();
            r9.ᛶᛱᛸᛲ.getClass();
        }
        ᛱᛴᲀᲁ.ᲁᛵᛵᛶ(r9.ᛵᛱᛲᛴ);
        ᛱᛴᲀᲁ.ᲁᛵᛵᛶ(r9.ᛶᛲᲈᲈ);
        ᛱᛴᲀᲁ.ᲁᛵᛵᛶ(r9.ᲇᛱᲈᛵ);
        View view2 = this.ᲁᲈᛳᛸ;
        if (view2 != null) {
            r9.ᛲᲀᛳᛶ();
            r11.getClass();
            i = 0;
            view2.setBackgroundColor(r9.ᲁᲈᛳᛸ(0));
        } else {
            i = 0;
        }
        linearLayout.setOrientation(i);
        r11.getClass();
        r11.getClass();
        linearLayout.removeAllViews();
        r11.getClass();
        int i9 = 2;
        int i10 = 1;
        int i11 = 3;
        int[] iArr3 = {3, 4, 2, 1};
        int i12 = 0;
        while (i12 < i6) {
            int i13 = iArr3[i12];
            if (i13 == i10) {
                linearLayout.addView(textView5);
                r11.getClass();
                r11.getClass();
                textView5.setBackgroundResource(r9.ᛲᲀᛳᛶ() ? 1711800548 : 1711800549);
            } else if (i13 == i9) {
                linearLayout.addView(textView4);
                r11.getClass();
                r11.getClass();
                textView4.setBackgroundResource(r9.ᛲᲀᛳᛶ() ? 1711800548 : 1711800549);
            } else if (i13 == i11) {
                linearLayout.addView(textView3);
                r11.getClass();
                r11.getClass();
                textView3.setBackgroundResource(r9.ᛲᲀᛳᛶ() ? 1711800548 : 1711800549);
            } else if (i13 == 4) {
                int i14 = i10;
                if (linearLayout.getChildCount() >= i14 && linearLayout.getChildAt(linearLayout.getChildCount() - i14).getVisibility() != 8) {
                    Context context = r10.ᛶᛲᲁᲀ;
                    if (context == null) {
                        context = r9.ᛵᛷᛶ();
                    }
                    Space space = new Space(context);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams.weight = 1.0f;
                    linearLayout.addView(space, layoutParams);
                }
            } else if (i13 == 5 && linearLayout.getChildCount() >= i10 && linearLayout.getChildAt(linearLayout.getChildCount() - i10).getVisibility() != 8) {
                Context context2 = r10.ᛶᛲᲁᲀ;
                if (context2 == null) {
                    context2 = r9.ᛵᛷᛶ();
                }
                View view3 = new View(context2);
                Resources resources = r9.ᲁᛵᲀᛵ();
                r9.ᛲᲀᛳᛶ();
                r11.getClass();
                view3.setBackgroundColor(resources.getColor(0));
                r11.getClass();
                linearLayout.addView(view3, new LinearLayout.LayoutParams(1, -1));
            }
            i12++;
            i9 = 2;
            i6 = 4;
            i10 = 1;
            i11 = 3;
        }
        if (r9.ᲇᲀᛴᛸ) {
            if (r9.ᛴᛸᲁᛷ()) {
                dialogXBaseRelativeLayout.setOnClickListener(new ᛵᲁᛲᲈ(this, (byte) 3));
            } else {
                dialogXBaseRelativeLayout.setOnClickListener(null);
            }
            r15 = 0;
        } else {
            r15 = 0;
            dialogXBaseRelativeLayout.setClickable(false);
        }
        ᲈᲇᛱᲀ r2 = r9.ᛱᛸᛷᛸ;
        if (r2 == null || r2.ᛲᛲᛸᲈ() == null) {
            relativeLayout.setVisibility(8);
            return;
        }
        r9.ᛱᛸᛷᛸ.ᲈᛵᲇᛶ(relativeLayout, r10);
        relativeLayout.setVisibility(r15);
        if (r9.ᛱᛸᛷᛸ.ᛲᛲᛸᲈ() instanceof ᛷᲇᲀᛲ) {
            ᛷᲇᲀᛲ r3 = this.ᛸᛲᛵᲁ;
            if (r3 instanceof DialogScrollView) {
                ((DialogScrollView) r3).setVerticalScrollBarEnabled(r15);
            }
            this.ᛸᛲᛵᲁ = (ᛷᲇᲀᛲ) r9.ᛱᛸᛷᛸ.ᛲᛲᛸᲈ();
            return;
        }
        KeyEvent.Callback callbackFindViewWithTag = r9.ᛱᛸᛷᛸ.ᛲᛲᛸᲈ().findViewWithTag("ScrollController");
        if (callbackFindViewWithTag instanceof ᛷᲇᲀᛲ) {
            ᛷᲇᲀᛲ r4 = this.ᛸᛲᛵᲁ;
            if (r4 instanceof DialogScrollView) {
                ((DialogScrollView) r4).setVerticalScrollBarEnabled(false);
            }
            this.ᛸᛲᛵᲁ = (ᛷᲇᲀᛲ) callbackFindViewWithTag;
        }
    }

    public final long ᲈᛵᲇᛶ(Animation animation) {
        if (animation == null && this.bkg.getAnimation() != null) {
            animation = this.bkg.getAnimation();
        }
        long duration = (animation == null || animation.getDuration() == 0) ? 300L : animation.getDuration();
        long j = this.ᛲᛴᲁᛷ.ᲁᛵᲀᛵ;
        return j != -1 ? j : duration;
    }
}
