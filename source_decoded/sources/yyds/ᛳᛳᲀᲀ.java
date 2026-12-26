package yyds;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import com.android.NativeUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛳᛳᲀᲀ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛳᛳᲀᲀ(byte b) {
        this.ᛴᛱᛲᛵ = b;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x009c  */
    private final Object ᛶᛴᛵᲁ(Object obj) {
        Object obj2;
        ViewGroup viewGroup;
        View childAt;
        Aweme aweme;
        String str;
        ᲀᛶᲀᛶ r0 = (ᲀᛶᲀᛶ) obj;
        ᛵᲁᛴᛶ r1 = ᛵᲁᛴᛶ.ᛲᛲᛸᲈ;
        Object obj3 = r0.ᲈᛵᲇᛶ.get(0);
        if (obj3.getClass().getName().equals("com.ss.android.ugc.aweme.feed.model.VideoItemParams")) {
            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
            String str2 = (String) ᛷᛸᛵᛴ.ᛷᛵᲈᛱ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[69]);
            r1.getClass();
            if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str2, "0", false) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str2, "1", false)) {
                Object obj4 = r0.ᛶᛴᛵᲁ;
                Object[] objArr = new Object[0];
                if (obj4 != null) {
                    try {
                        int i = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                        ᛷᛲᛴᛵ r2 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj4);
                        ((ᛷᛵᲁᛶ) r2.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r3 = r2.ᛳᲈᲁᛲ();
                        r3.ᛸᛲᛵᲁ();
                        r3.ᲈᛵᲇᛶ = "getQuery";
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                        ᛴᛳᲁᛳ r4 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r3.ᛶᛴᛵᲁ());
                        if (r4 != null) {
                            obj2 = r4.ᛶᲈᛸ(Arrays.copyOf(objArr, 0));
                        } else {
                            obj2 = null;
                        }
                    } catch (Exception e) {
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e);
                    }
                } else {
                    obj2 = null;
                }
                if (obj2 == null) {
                    obj2 = null;
                }
                if (obj2 != null) {
                    Object[] objArr2 = new Object[0];
                    try {
                        int i2 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                        ᛷᛲᛴᛵ r5 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj2);
                        ((ᛷᛵᲁᛶ) r5.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r6 = r5.ᛳᲈᲁᛲ();
                        r6.ᛸᛲᛵᲁ();
                        r6.ᲈᛵᲇᛶ = "viewNullable";
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                        ᛴᛳᲁᛳ r7 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r6.ᛶᛴᛵᲁ());
                        Object obj5 = r7 != null ? r7.ᛶᲈᛸ(Arrays.copyOf(objArr2, 0)) : null;
                        if (!(obj5 instanceof ViewGroup)) {
                            obj5 = null;
                        }
                        viewGroup = (ViewGroup) obj5;
                    } catch (Exception e2) {
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e2);
                        viewGroup = null;
                    }
                    if (viewGroup != null) {
                        int i3 = ᛴᛵᛲᲈ.ᛶᛴᛵᲁ;
                        int childCount = viewGroup.getChildCount();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= childCount) {
                                childAt = null;
                                break;
                            }
                            childAt = viewGroup.getChildAt(i4);
                            if (childAt instanceof TextView) {
                                break;
                            }
                            i4++;
                        }
                        final TextView textView = (TextView) childAt;
                        if (textView != null) {
                            Object[] objArr3 = new Object[0];
                            try {
                                int i5 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r8 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj3);
                                ((ᛷᛵᲁᛶ) r8.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r9 = r8.ᛳᲈᲁᛲ();
                                r9.ᛸᛲᛵᲁ();
                                r9.ᲈᛵᲇᛶ = "getAweme";
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                                ᛴᛳᲁᛳ r10 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r9.ᛶᛴᛵᲁ());
                                Object obj6 = r10 != null ? r10.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0)) : null;
                                if (!(obj6 instanceof Aweme)) {
                                    obj6 = null;
                                }
                                aweme = (Aweme) obj6;
                            } catch (Exception e3) {
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e3);
                                aweme = null;
                            }
                            if (aweme != null) {
                                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                                ᲈᲀᲈᲀ r11 = ᛷᛸᛵᛴ.ᲈᛸᲇᛴ;
                                ᛳᛲᲇᲇ[] r12 = ᛷᛸᛵᛴ.ᲈᛵᲇᛶ;
                                String str3 = (String) r11.ᛶᛴᛵᲁ(r12[71]);
                                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str3)) {
                                    str3 = "{time} 发布地: {location}";
                                }
                                if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str3, "{time}", false)) {
                                    Map map = ᛷᛱᛱ.ᛶᛴᛵᲁ;
                                    str = ᛷᛱᛱ.ᲈᛵᲇᛶ(aweme, (String) ᛷᛸᛵᛴ.ᲈᲇᛱᲀ.ᛶᛴᛵᲁ(r12[70]));
                                } else {
                                    str = "";
                                }
                                boolean z = ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str3, "{location}", false);
                                textView.setText(ᛵᲁᛴᛶ.ᛵᛱᛲᛴ(str3, str, ""));
                                textView.setTextSize(((Number) ᛷᛸᛵᛴ.ᛵᲈᛲᛴ.ᛶᛴᛵᲁ(r12[72])).intValue());
                                String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ((String) ᛷᛸᛵᛴ.ᲈᛲᛵᛶ.ᛶᛴᛵᲁ(r12[73])).toString();
                                boolean z2 = ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string);
                                if (z) {
                                    ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛲᛱᲁᲈ(aweme, textView, str3, str, (ᛲᛲᛷ) null));
                                }
                                if (!z2) {
                                    try {
                                        textView.setTextColor(Color.parseColor(string));
                                    } catch (IllegalArgumentException unused) {
                                        textView.setTextColor(-1);
                                    }
                                } else if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str2, "2", false)) {
                                    int i6 = ᛴᛵᛲᲈ.ᛶᛴᛵᲁ;
                                    String string2 = textView.getText().toString();
                                    if (string2.length() != 0) {
                                        final int[] iArr = {-65536, -256, -16711936, -16711681, -16776961, -65281, -65536};
                                        final float fMeasureText = textView.getPaint().measureText(string2) * 3.0f;
                                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, fMeasureText);
                                        valueAnimatorOfFloat.setDuration(3000L);
                                        valueAnimatorOfFloat.setRepeatCount(-1);
                                        valueAnimatorOfFloat.setRepeatMode(1);
                                        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: yyds.ᛷᲈᛱᛱ
                                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                LinearGradient linearGradient = new LinearGradient(-fFloatValue, 0.0f, fMeasureText - fFloatValue, 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP);
                                                TextView textView2 = textView;
                                                textView2.getPaint().setShader(linearGradient);
                                                textView2.invalidate();
                                            }
                                        });
                                        textView.addOnAttachStateChangeListener(new ᛴᛸᛳᛸ(valueAnimatorOfFloat, (byte) 4));
                                        valueAnimatorOfFloat.start();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    /* JADX WARN: Code duplicated, block: B:296:0x0784  */
    /* JADX WARN: Code duplicated, block: B:63:0x0192  */
    /* JADX WARN: Code duplicated, block: B:66:0x0197  */
    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) throws IllegalAccessException, InvocationTargetException {
        int size;
        Object obj2;
        String str;
        Context context;
        Object obj3;
        Aweme aweme;
        Object obj4;
        byte b = this.ᛴᛱᛲᛵ;
        final byte b2 = 2;
        boolean z = true;
        z = true;
        z = true;
        obj = null;
        obj = null;
        Object obj5 = null;
        list = null;
        List list = null;
        int i = 0;
        ᛲᛱᛴᲀ r18 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲀᛸᛱᲇ r0 = (ᲀᛸᛱᲇ) obj;
                return new ᲈᛸᛱᛵ(r0.ᛶᛴᛵᲁ, r0.ᲈᛵᲇᛶ, r0.ᲇᛲᛲᛳ, r0.ᛸᛲᛵᲁ);
            case 1:
                ᲈᛸᛱᛵ r1 = (ᲈᛸᛱᛵ) obj;
                return new ᲀᛸᛱᲇ(r1.ᛶᛴᛵᲁ, r1.ᲈᛵᲇᛶ, r1.ᲇᛲᛲᛳ, r1.ᛸᛲᛵᲁ);
            case 2:
                return Float.valueOf(((ᛲᛲᛱᛲ) obj).ᛶᛴᛵᲁ);
            case 3:
                return ᛷᛶᲈᛳ.ᛸᛸᛶᲈ((String) obj).toString();
            case 4:
                if (((String) obj).length() <= 0) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 5:
                return new ᛵᛶᛱᛱ((String) obj);
            case 6:
                String str2 = (String) obj;
                if (!str2.equals("getAd") && !str2.equals("isAd")) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 7:
                ((ᲇᲀᛲᛲ) obj).ᛶᛴᛵᲁ(new ᛳᛳᲀᲀ((byte) 20));
                return r18;
            case 8:
                ᲀᛶᲀᛶ r2 = (ᲀᛶᲀᛶ) obj;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛸᛵᛴ.ᲇᲈᛷᲈ() && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r2.ᲇᛲᛲᛳ, Boolean.FALSE)) {
                    r2.ᲇᛲᛲᛳ = Boolean.TRUE;
                }
                return r18;
            case 9:
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛸᛵᛴ.ᛴᛱᛲᛵ()) {
                    View decorView = ActivityStack.getTopActivity().getWindow().getDecorView();
                    ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
                    SeekBar seekBar = viewGroup != null ? (SeekBar) ᛴᛵᛲᲈ.ᲇᛸᛵᛶ(viewGroup) : null;
                    if (seekBar != null) {
                        ViewGroup viewGroup2 = ᛴᛵᛲᲈ.ᛷᲈᛸᲀ(seekBar);
                        if (viewGroup2 != null) {
                            viewGroup2.setVisibility(0);
                        }
                        seekBar.setVisibility(0);
                        ViewGroup viewGroup3 = ᛴᛵᛲᲈ.ᛷᲈᛸᲀ(seekBar);
                        if (viewGroup3 != null) {
                            viewGroup3.setAlpha(1.0f);
                        }
                        seekBar.setAlpha(1.0f);
                    }
                }
                return r18;
            case 10:
                ArrayList arrayList = ((ᲀᛲᲁᛸ) obj).ᲈᛵᲇᛶ;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᲈᲀᲈᲀ r3 = ᛷᛸᛵᛴ.ᲇᛱᛳᛳ;
                ᛳᛲᲇᲇ[] r4 = ᛷᛸᛵᛴ.ᲈᛵᲇᛶ;
                boolean zBooleanValue = ((Boolean) r3.ᛶᛴᛵᲁ(r4[173])).booleanValue();
                boolean zBooleanValue2 = ((Boolean) ᛷᛸᛵᛴ.ᲇᛷᲁᛶ.ᛶᛴᛵᲁ(r4[174])).booleanValue();
                if (zBooleanValue || zBooleanValue2) {
                    int i2 = ᲈᛵᛵᲇ.ᛲᛶᲀᲀ;
                    int i3 = ᲈᛵᛵᲇ.ᲇᲀᛵᛴ;
                    if ((!zBooleanValue || i2 > 0) && (!zBooleanValue2 || i3 > 0)) {
                        int iIntValue = ((Integer) arrayList.get(0)).intValue();
                        int iIntValue2 = ((Integer) arrayList.get(1)).intValue();
                        if (!zBooleanValue || iIntValue2 <= i2) {
                            i2 = iIntValue2;
                        } else {
                            iIntValue = (int) (((double) iIntValue) * (((double) i2) / ((double) iIntValue2)));
                        }
                        if (!zBooleanValue2 || iIntValue <= i3) {
                            i3 = iIntValue;
                        } else {
                            i2 = (int) (((double) i2) * (((double) i3) / ((double) iIntValue)));
                        }
                        arrayList.set(0, Integer.valueOf(i3));
                        arrayList.set(1, Integer.valueOf(i2));
                    }
                }
                return r18;
            case 11:
                ᲀᛶᲀᛶ r5 = (ᲀᛶᲀᛶ) obj;
                ArrayList arrayList2 = r5.ᲈᛵᲇᛶ;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (((Boolean) ᛷᛸᛵᛴ.ᲀᲁᛴᛴ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[175])).booleanValue() && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r5.ᲇᛲᛲᛳ, Boolean.TRUE)) {
                    Object obj6 = arrayList2.get(0);
                    View view = obj6 instanceof View ? (View) obj6 : null;
                    if (view != null) {
                        Object obj7 = arrayList2.get(2);
                        Integer num = obj7 instanceof Integer ? (Integer) obj7 : null;
                        if (num != null) {
                            int iIntValue3 = num.intValue();
                            int width = view.getRootView().getWidth();
                            if (width <= 0) {
                                width = view.getResources().getDisplayMetrics().widthPixels;
                            }
                            if (width > 0) {
                                iIntValue3 = Math.min(iIntValue3, width);
                            }
                            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                            if (layoutParams != null) {
                                int i4 = layoutParams.width;
                                int i5 = layoutParams.height;
                                if (iIntValue3 > 0 && i4 > iIntValue3 && i5 > 0) {
                                    int i6 = (int) ((((long) i5) * ((long) iIntValue3)) / ((long) i4));
                                    int i7 = i6 >= 1 ? i6 : 1;
                                    layoutParams.width = iIntValue3;
                                    layoutParams.height = i7;
                                    view.setLayoutParams(layoutParams);
                                }
                            }
                        }
                    }
                }
                return r18;
            case 12:
                ((ᲇᲀᛲᛲ) obj).ᛶᛴᛵᲁ(new ᛳᛳᲀᲀ((byte) 25));
                return r18;
            case 13:
                ᲀᛲᲁᛸ r6 = (ᲀᛲᲁᛸ) obj;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛸᛵᛴ.ᲀᛷᛲᲈ()) {
                    ᛵᲁᛴᛶ r7 = ᛵᲁᛴᛶ.ᛲᛲᛸᲈ;
                    Object obj8 = r6.ᛶᛴᛵᲁ;
                    r7.getClass();
                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᛳᛲᛴᲀ.ᛸᛲᛵᲁ(obj8, "java.lang.String"), "homepage_hot")) {
                        Object obj9 = ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(0, r6.ᲈᛵᲇᛶ);
                        if ((obj9 instanceof List) && (!(obj9 instanceof ᛸᛱᛳᛸ) || (obj9 instanceof ᛵᛵᲈᲈ))) {
                            list = (List) obj9;
                        }
                        if (list != null && (size = list.size()) != 0) {
                            list.clear();
                            String str3 = "已忽略首页推荐非公开召回: count=" + size;
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                            if (str3.length() != 0) {
                                int length = str3.length();
                                while (i < length) {
                                    int i8 = i + 2000;
                                    if (i8 > length) {
                                        i8 = length;
                                    }
                                    String strSubstring = str3.substring(i, i8);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                                    i = i8;
                                }
                            }
                        }
                    }
                }
                return r18;
            case 14:
                ᲀᛲᲁᛸ r8 = (ᲀᛲᲁᛸ) obj;
                ArrayList arrayList3 = r8.ᲈᛵᲇᛶ;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛸᛵᛴ.ᲀᛷᛲᲈ()) {
                    String str4 = "已忽略首页缓存修正策略: type=" + ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(0, arrayList3) + ", action=" + ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(1, arrayList3);
                    if (ᛷᛸᛵᛴ.ᛶᛱᛳᛸ()) {
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                        if (str4.length() != 0) {
                            int length2 = str4.length();
                            while (i < length2) {
                                int i9 = i + 2000;
                                if (i9 > length2) {
                                    i9 = length2;
                                }
                                String strSubstring2 = str4.substring(i, i9);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                                i = i9;
                            }
                        }
                    }
                    r8.ᛶᛴᛵᲁ(null);
                }
                return r18;
            case 15:
                ᲀᛲᲁᛸ r9 = (ᲀᛲᲁᛸ) obj;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛸᛵᛴ.ᲀᛷᛲᲈ()) {
                    if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, "已忽略首页隐私双检非公开召回", -940568317792256L) != 0) {
                        int length3 = "已忽略首页隐私双检非公开召回".length();
                        while (i < length3) {
                            int i10 = i + 2000;
                            if (i10 > length3) {
                                i10 = length3;
                            }
                            String strSubstring3 = "已忽略首页隐私双检非公开召回".substring(i, i10);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring3);
                            i = i10;
                        }
                    }
                    r9.ᛶᛴᛵᲁ(null);
                }
                return r18;
            case 16:
                ᲀᛲᲁᛸ r10 = (ᲀᛲᲁᛸ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1076950709309440L);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛸᛵᛴ.ᲀᛷᛲᲈ()) {
                    ᛵᲁᛴᛶ r11 = ᛵᲁᛴᛶ.ᛲᛲᛸᲈ;
                    Object obj10 = r10.ᛶᛴᛵᲁ;
                    String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1077023723753472L);
                    r11.getClass();
                    Object obj11 = ᛳᛲᛴᲀ.ᛸᛲᛵᲁ(obj10, str5);
                    if (obj11 != null && (obj2 = ᛳᛲᛴᲀ.ᛸᛲᛵᲁ(obj11, "com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel")) != null) {
                        Object[] objArr = new Object[0];
                        try {
                            int i11 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                            ᛷᛲᛴᛵ r12 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj2);
                            ((ᛷᛵᲁᛶ) r12.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                            ᛱᛱᛷᛲ r13 = r12.ᛳᲈᲁᛲ();
                            r13.ᛸᛲᛵᲁ();
                            r13.ᲈᛵᲇᛶ = "getEventType";
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                            ᛴᛳᲁᛳ r14 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r13.ᛶᛴᛵᲁ());
                            Object obj12 = r14 != null ? r14.ᛶᲈᛸ(Arrays.copyOf(objArr, 0)) : null;
                            if (!(obj12 instanceof String)) {
                                obj12 = null;
                            }
                            str = (String) obj12;
                        } catch (Exception e) {
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e);
                            str = null;
                        }
                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, "homepage_hot")) {
                            if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, "已阻止首页非公开内容自动切换", -940568317792256L) != 0) {
                                int length4 = "已阻止首页非公开内容自动切换".length();
                                while (i < length4) {
                                    int i12 = i + 2000;
                                    if (i12 > length4) {
                                        i12 = length4;
                                    }
                                    String strSubstring4 = "已阻止首页非公开内容自动切换".substring(i, i12);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring4);
                                    i = i12;
                                }
                            }
                            r10.ᛶᛴᛵᲁ(null);
                        }
                    }
                    break;
                }
                return r18;
            case 17:
                ᲀᛲᲁᛸ r15 = (ᲀᛲᲁᛸ) obj;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛸᛵᛴ.ᲇᲈᛷᲈ()) {
                    r15.ᛶᛴᛵᲁ(null);
                }
                return r18;
            case 18:
                ᲀᛲᲁᛸ r16 = (ᲀᛲᲁᛸ) obj;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛸᛵᛴ.ᲀᛷᛲᲈ()) {
                    r16.ᛶᛴᛵᲁ(null);
                }
                return r18;
            case 19:
                ((ᲇᲀᛲᛲ) obj).ᛶᛴᛵᲁ(new ᛳᛳᲀᲀ((byte) 27));
                return r18;
            case 20:
                ᲀᛶᲀᛶ r17 = (ᲀᛶᲀᛶ) obj;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (((Boolean) ᛷᛸᛵᛴ.ᲀᛳᛳᛳ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[127])).booleanValue() && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r17.ᲈᛵᲇᛶ.get(1), "long_press_play_control_modal_switch")) {
                    r17.ᲇᛲᛲᛳ = 0;
                }
                return r18;
            case 21:
                final ᲀᛲᲁᛸ r19 = (ᲀᛲᲁᛸ) obj;
                ArrayList arrayList4 = r19.ᲈᛵᲇᛶ;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛸᛵᛴ.ᲇᲈᛱᛵ().contains("1")) {
                    int i13 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                    ᲈᛳᛳᛲ r20 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(r19.ᛶᛴᛵᲁ).ᛵᲇᛴᲇ();
                    r20.ᲁᲈᲁᛶ = "android.content.Context";
                    ᲀᛱᲀᲈ r21 = (ᲀᛱᲀᲈ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r20.ᛶᛴᛵᲁ());
                    if (r21 != null && (context = (Context) r21.ᛵᛸᛵᛴ()) != null) {
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context);
                        String str6 = "FamiliarRecommendTagHandler before " + arrayList4.get(1) + ' ' + arrayList4.get(2) + ' ' + arrayList4.get(3) + ' ' + context;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                        if (str6.length() != 0) {
                            int length5 = str6.length();
                            while (i < length5) {
                                int i14 = i + 2000;
                                if (i14 > length5) {
                                    i14 = length5;
                                }
                                String strSubstring5 = str6.substring(i, i14);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring5);
                                i = i14;
                            }
                        }
                        r19.ᛶᛴᛵᲁ(null);
                        ᛳᲇᲇᛶ r22 = ᛳᲇᲇᛶ.ᲁᛳᛵᲀ(context);
                        r22.ᲁᛱᲀᲈ = "推荐提示";
                        r22.ᛶᛱᛸᛲ();
                        r22.ᛷᲀᛴᛱ = "确定要点击推荐吗？";
                        r22.ᛶᛱᛸᛲ();
                        r22.ᛸᛲᲁᲀ("确认", new ᲀᲀᛳᛴ() { // from class: yyds.ᲇᛳᛴᛵ
                            static {
                                NativeUtil.classesInit0(149);
                            }

                            @Override // yyds.ᲀᲀᛳᛴ
                            public final native boolean ᛶᛴᛵᲁ(ᛱᛴᲀᲁ r23);
                        });
                        ᛶᲇᛶᲈ r23 = new ᛶᲇᛶᲈ((byte) 7);
                        r22.ᛶᛲᲈᲈ = "取消";
                        r22.ᛶᛷᛷᛶ = r23;
                        r22.ᛶᛱᛸᛲ();
                        r22.ᲀᛱᛶ(context);
                    }
                }
                return r18;
            case 22:
                ᲀᛲᲁᛸ r24 = (ᲀᛲᲁᛸ) obj;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(ᛷᛸᛵᛴ.ᛲᛵᛱᛲ(), "点击推荐", false)) {
                    r24.ᛶᛴᛵᲁ(Boolean.FALSE);
                }
                return r18;
            case 23:
                ((ᲇᲀᛲᛲ) obj).ᲈᛵᲇᛶ(new ᛳᛳᲀᲀ((byte) 24));
                return r18;
            case 24:
                ᲀᛲᲁᛸ r25 = (ᲀᛲᲁᛸ) obj;
                Object obj13 = r25.ᛶᛴᛵᲁ;
                Object[] objArr2 = new Object[0];
                if (obj13 != null) {
                    try {
                        int i15 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                        ᛷᛲᛴᛵ r110 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj13);
                        ((ᛷᛵᲁᛶ) r110.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r26 = r110.ᛳᲈᲁᛲ();
                        r26.ᛸᛲᛵᲁ();
                        r26.ᲈᛵᲇᛶ = "getCurrentAweme";
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                        ᛴᛳᲁᛳ r27 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r26.ᛶᛴᛵᲁ());
                        if (r27 != null) {
                            obj3 = r27.ᛶᲈᛸ(Arrays.copyOf(objArr2, 0));
                        } else {
                            obj3 = null;
                        }
                        if (!(obj3 instanceof Aweme)) {
                            obj3 = null;
                        }
                        aweme = (Aweme) obj3;
                    } catch (Exception e2) {
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e2);
                        aweme = null;
                    }
                    break;
                } else {
                    obj3 = null;
                    if (!(obj3 instanceof Aweme)) {
                        obj3 = null;
                    }
                    aweme = (Aweme) obj3;
                    break;
                }
                if (aweme == null) {
                    aweme = null;
                }
                if (aweme != null && !aweme.isLive()) {
                    r25.ᛶᛴᛵᲁ(null);
                    MotionEvent motionEvent = (MotionEvent) r25.ᲈᛵᲇᛶ.get(0);
                    int i16 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                    ᛱᛱᛷᛲ r111 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj13).ᛳᲈᲁᛲ();
                    r111.ᲈᛵᲇᛶ = "getContext";
                    r111.ᛸᛲᛵᲁ();
                    ᛴᛳᲁᛳ r112 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(r111.ᛶᛴᛵᲁ());
                    r112.ᛶᛱᛳᛸ();
                    Object objInvoke = r112.ᲇᛸᛵᛶ.invoke(r112.ᛸᛲᛵᲁ, Arrays.copyOf(new Object[0], 0));
                    Context context2 = (Context) (objInvoke != null ? objInvoke : null);
                    try {
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context2);
                        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                        List list2 = ᛷᛶᲈᛳ.ᛵᛵᛴ((String) ᛷᛸᛵᛴ.ᛲᛸᛱᲀ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[98]), new String[]{","}, 6);
                        ArrayList arrayList5 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list2, 10));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList5.add(Integer.valueOf(Integer.parseInt((String) it.next())));
                        }
                        ᲇᲀᛶᛲ[] r113 = ᛶᛳᲇᛵ.ᛶᛴᛵᲁ;
                        ArrayList arrayList6 = new ArrayList(r113.length);
                        int length6 = r113.length;
                        while (i < length6) {
                            arrayList6.add((ᛵᛴᲇ) r113[i].ᛲᛲᛸᲈ);
                            i++;
                        }
                        int i17 = ᛴᛵᛲᲈ.ᲁᲈᛳᛸ(motionEvent, context2);
                        if (i17 >= arrayList5.size()) {
                            ᛷᲀᛲᛶ r28 = ᛶᛶᛱᲇ.ᛶᛴᛵᲁ;
                            ᛶᛶᛱᲇ.ᛶᛴᛵᲁ(context2, "手势配置错误：索引 " + i17 + " 超出范围，请重新设置手势");
                        } else {
                            ((ᛱᲀᛶᲁ) arrayList6.get(((Number) arrayList5.get(i17)).intValue())).ᲇᛸᛵᛶ(r25, aweme, obj13);
                        }
                    } catch (Exception e3) {
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("执行失败", e3);
                        ᛷᲀᛲᛶ r29 = ᛶᛶᛱᲇ.ᛶᛴᛵᲁ;
                        ᛶᛶᛱᲇ.ᛶᛴᛵᲁ(context2, "执行失败: " + e3.getMessage());
                    }
                }
                return r18;
            case 25:
                ᲀᛶᲀᛶ r30 = (ᲀᛶᲀᛶ) obj;
                String str7 = "checkCanInsert after " + r30.ᲇᛲᛲᛳ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                if (str7.length() != 0) {
                    int length7 = str7.length();
                    while (i < length7) {
                        int i18 = i + 2000;
                        if (i18 > length7) {
                            i18 = length7;
                        }
                        String strSubstring6 = str7.substring(i, i18);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring6);
                        i = i18;
                    }
                }
                r30.ᲇᛲᛲᛳ = Boolean.FALSE;
                return r18;
            case 26:
                return ᛶᛴᛵᲁ(obj);
            case 27:
                ᲀᛶᲀᛶ r31 = (ᲀᛶᲀᛶ) obj;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                String str8 = (String) ᛷᛸᛵᛴ.ᛷᛵᲈᛱ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[69]);
                ᛵᲁᛴᛶ.ᛲᛲᛸᲈ.getClass();
                if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str8, "0", false) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str8, "1", false)) {
                    r31.ᲇᛲᛲᛳ = Boolean.TRUE;
                }
                return r18;
            case 28:
                ᲀᛶᲀᛶ r32 = (ᲀᛶᲀᛶ) obj;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(ᛷᛸᛵᛴ.ᛲᛵᛱᛲ(), "反馈图标", false)) {
                    ᛵᲁᛴᛶ r33 = ᛵᲁᛴᛶ.ᛲᛲᛸᲈ;
                    Object obj14 = r32.ᛶᛴᛵᲁ;
                    r33.getClass();
                    if (obj14 != null) {
                        for (Class<?> superclass = obj14.getClass(); superclass != null && !superclass.equals(Object.class); superclass = superclass.getSuperclass()) {
                            Field[] declaredFields = superclass.getDeclaredFields();
                            int length8 = declaredFields.length;
                            int i19 = 0;
                            while (true) {
                                if (i19 < length8) {
                                    Field field = declaredFields[i19];
                                    try {
                                        field.setAccessible(true);
                                        obj4 = field.get(obj14);
                                    } catch (Throwable th) {
                                        obj4 = new ᛴᲇᛴᛶ(th);
                                    }
                                    if (obj4 instanceof ᛴᲇᛴᛶ) {
                                        obj4 = null;
                                    }
                                    if (obj4 != null) {
                                        Class<?> superclass2 = obj4.getClass();
                                        while (true) {
                                            if (superclass2 != null && !superclass2.equals(Object.class)) {
                                                if (superclass2.getName().equals("com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel")) {
                                                    obj5 = obj4;
                                                } else {
                                                    superclass2 = superclass2.getSuperclass();
                                                }
                                            }
                                        }
                                    }
                                    i19++;
                                }
                            }
                        }
                    }
                    if (obj5 != null) {
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        View view2 = (View) ᲇᛸᛴᲇ.ᛳᲁᲇ(ᲇᛸᛴᲇ.ᲀᛱᛶ(new ᛵᛴᛲᛷ(ᛴᲁᲀᛱ.ᛸᛲᛵᲁ(obj5, "android.view.View"), (byte) 1), new ᛶᛴᛱᛳ(1, ᛵᲁᛴᛶ.ᛲᛲᛸᲈ, ᛵᲁᛴᛶ.class, "findFeedbackLayout", "findFeedbackLayout(Landroid/view/View;)Landroid/view/View;", 0, (byte) 7)));
                        if (view2 != null) {
                            view2.setVisibility(8);
                        }
                    }
                    break;
                }
                return r18;
            default:
                ((ᲇᲀᛲᛲ) obj).ᲈᛵᲇᛶ(new ᛳᛳᲀᲀ((byte) 22));
                return r18;
        }
    }
}
