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
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛳᛳᲀᲀ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛳᛳᲀᲀ(byte b) {
        this.ᛴᛱᛲᛵ = b;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00c7  */
    private final Object ᛶᛴᛵᲁ(Object obj) {
        Object obj2;
        ViewGroup viewGroup;
        View childAt;
        Aweme aweme;
        String str;
        ᲀᛶᲀᛶ r0 = (ᲀᛶᲀᛶ) obj;
        ᛵᲁᛴᛶ r1 = ᛵᲁᛴᛶ.ᛲᛲᛸᲈ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1078080285708288L);
        Object obj3 = r0.ᲈᛵᲇᛶ.get(0);
        if (obj3.getClass().getName().equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1078131825315840L))) {
            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
            String str2 = (String) ᛷᛸᛵᛴ.ᛷᛵᲈᛱ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[69]);
            r1.getClass();
            if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1072917735018496L), false) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1072926324953088L), false)) {
                Object obj4 = r0.ᛶᛴᛵᲁ;
                String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1078355163615232L);
                Object[] objArr = new Object[0];
                if (obj4 != null) {
                    try {
                        int i = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                        ᛷᛲᛴᛵ r2 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj4);
                        ((ᛷᛵᲁᛶ) r2.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r3 = r2.ᛳᲈᲁᛲ();
                        r3.ᛸᛲᛵᲁ();
                        r3.ᲈᛵᲇᛶ = str3;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                        ᛴᛳᲁᛳ r4 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r3.ᛶᛴᛵᲁ());
                        if (r4 != null) {
                            obj2 = r4.ᛶᲈᛸ(Arrays.copyOf(objArr, 0));
                        } else {
                            obj2 = null;
                        }
                    } catch (Exception e) {
                        String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1078393818320896L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str4, e);
                    }
                } else {
                    obj2 = null;
                }
                if (obj2 == null) {
                    obj2 = null;
                }
                if (obj2 != null) {
                    String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1078466832764928L);
                    Object[] objArr2 = new Object[0];
                    try {
                        int i2 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                        ᛷᛲᛴᛵ r5 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj2);
                        ((ᛷᛵᲁᛶ) r5.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r6 = r5.ᛳᲈᲁᛲ();
                        r6.ᛸᛲᛵᲁ();
                        r6.ᲈᛵᲇᛶ = str5;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                        ᛴᛳᲁᛳ r7 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r6.ᛶᛴᛵᲁ());
                        Object obj5 = r7 != null ? r7.ᛶᲈᛸ(Arrays.copyOf(objArr2, 0)) : null;
                        if (!(obj5 instanceof ViewGroup)) {
                            obj5 = null;
                        }
                        viewGroup = (ViewGroup) obj5;
                    } catch (Exception e2) {
                        String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1078522667339776L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str6, e2);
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
                            String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1078595681783808L);
                            Object[] objArr3 = new Object[0];
                            try {
                                int i5 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᛷᛲᛴᛵ r8 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj3);
                                ((ᛷᛵᲁᛶ) r8.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                ᛱᛱᛷᛲ r9 = r8.ᛳᲈᲁᛲ();
                                r9.ᛸᛲᛵᲁ();
                                r9.ᲈᛵᲇᛶ = str7;
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                                ᛴᛳᲁᛳ r10 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r9.ᛶᛴᛵᲁ());
                                Object obj6 = r10 != null ? r10.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0)) : null;
                                if (!(obj6 instanceof Aweme)) {
                                    obj6 = null;
                                }
                                aweme = (Aweme) obj6;
                            } catch (Exception e3) {
                                String str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1078634336489472L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str8, e3);
                                aweme = null;
                            }
                            if (aweme != null) {
                                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                                ᲈᲀᲈᲀ r11 = ᛷᛸᛵᛴ.ᲈᛸᲇᛴ;
                                ᛳᛲᲇᲇ[] r12 = ᛷᛸᛵᛴ.ᲈᛵᲇᛶ;
                                String str9 = (String) r11.ᛶᛴᛵᲁ(r12[71]);
                                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str9)) {
                                    str9 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1072934914887680L);
                                }
                                if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str9, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1078707350933504L), false)) {
                                    Map map = ᛷᛱᛱ.ᛶᛴᛵᲁ;
                                    str = ᛷᛱᛱ.ᲈᛵᲇᛶ(aweme, (String) ᛷᛸᛵᛴ.ᲈᲇᛱᲀ.ᛶᛴᛵᲁ(r12[70]));
                                } else {
                                    str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1078737415704576L);
                                }
                                boolean z = ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str9, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1078741710671872L), false);
                                textView.setText(ᛵᲁᛴᛶ.ᛵᛱᛲᛴ(str9, str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1078788955312128L)));
                                textView.setTextSize(((Number) ᛷᛸᛵᛴ.ᛵᲈᛲᛴ.ᛶᛴᛵᲁ(r12[72])).intValue());
                                String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ((String) ᛷᛸᛵᛴ.ᲈᛲᛵᛶ.ᛶᛴᛵᲁ(r12[73])).toString();
                                boolean z2 = ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string);
                                if (z) {
                                    ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛲᛱᲁᲈ(aweme, textView, str9, str, (ᛲᛲᛷ) null));
                                }
                                if (!z2) {
                                    try {
                                        textView.setTextColor(Color.parseColor(string));
                                    } catch (IllegalArgumentException unused) {
                                        textView.setTextColor(-1);
                                    }
                                } else if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1078793250279424L), false)) {
                                    int i6 = ᛴᛵᛲᲈ.ᛶᛴᛵᲁ;
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-829968614952960L);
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
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-831136846057472L);
                                                Object animatedValue = valueAnimator.getAnimatedValue();
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-831179795730432L);
                                                float fFloatValue = ((Float) animatedValue).floatValue();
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

    /* JADX WARN: Code duplicated, block: B:296:0x0976  */
    /* JADX WARN: Code duplicated, block: B:63:0x0201  */
    /* JADX WARN: Code duplicated, block: B:66:0x0206  */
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
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-672742747148288L);
                return ᛷᛶᲈᛳ.ᛸᛸᛶᲈ((String) obj).toString();
            case 4:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-672755632050176L);
                if (((String) obj).length() <= 0) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 5:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-672768516952064L);
                return new ᛵᛶᛱᛱ((String) obj);
            case 6:
                String str2 = (String) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-672313250418688L);
                if (!str2.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-672356200091648L)) && !str2.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-672381969895424L))) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 7:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1081378820591616L);
                ((ᲇᲀᛲᛲ) obj).ᛶᛴᛵᲁ(new ᛳᛳᲀᲀ((byte) 20));
                return r18;
            case 8:
                ᲀᛶᲀᛶ r2 = (ᲀᛶᲀᛶ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1076254924607488L);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛸᛵᛴ.ᲇᲈᛷᲈ() && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r2.ᲇᛲᛲᛳ, Boolean.FALSE)) {
                    r2.ᲇᛲᛲᛳ = Boolean.TRUE;
                }
                return r18;
            case 9:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1081426065231872L);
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
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1081494784708608L);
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
                        Object obj6 = arrayList.get(0);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1081567799152640L);
                        int iIntValue = ((Integer) obj6).intValue();
                        Object obj7 = arrayList.get(1);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1081773957582848L);
                        int iIntValue2 = ((Integer) obj7).intValue();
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
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1081980116013056L);
                ArrayList arrayList2 = r5.ᲈᛵᲇᛶ;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (((Boolean) ᛷᛸᛵᛴ.ᲀᲁᛴᛴ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[175])).booleanValue() && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r5.ᲇᛲᛲᛳ, Boolean.TRUE)) {
                    Object obj8 = arrayList2.get(0);
                    View view = obj8 instanceof View ? (View) obj8 : null;
                    if (view != null) {
                        Object obj9 = arrayList2.get(2);
                        Integer num = obj9 instanceof Integer ? (Integer) obj9 : null;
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
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1082194864377856L);
                ((ᲇᲀᛲᛲ) obj).ᛶᛴᛵᲁ(new ᛳᛳᲀᲀ((byte) 25));
                return r18;
            case 13:
                ᲀᛲᲁᛸ r6 = (ᲀᛲᲁᛸ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1076323644084224L);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛸᛵᛴ.ᲀᛷᛲᲈ()) {
                    ᛵᲁᛴᛶ r7 = ᛵᲁᛴᛶ.ᛲᛲᛸᲈ;
                    Object obj10 = r6.ᛶᛴᛵᲁ;
                    String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1076396658528256L);
                    r7.getClass();
                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᛳᛲᛴᲀ.ᛸᛲᛵᲁ(obj10, str3), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1076469672972288L))) {
                        Object obj11 = ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(0, r6.ᲈᛵᲇᛶ);
                        if ((obj11 instanceof List) && (!(obj11 instanceof ᛸᛱᛳᛸ) || (obj11 instanceof ᛵᛵᲈᲈ))) {
                            list = (List) obj11;
                        }
                        if (list != null && (size = list.size()) != 0) {
                            list.clear();
                            String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1076525507547136L) + size;
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                            if (str4.length() != 0) {
                                int length = str4.length();
                                while (i < length) {
                                    int i8 = i + 2000;
                                    if (i8 > length) {
                                        i8 = length;
                                    }
                                    String strSubstring = str4.substring(i, i8);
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
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1076615701860352L);
                ArrayList arrayList3 = r8.ᲈᛵᲇᛶ;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛸᛵᛴ.ᲀᛷᛲᲈ()) {
                    String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1076688716304384L) + ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(0, arrayList3) + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1076770320683008L) + ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(1, arrayList3);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940701461778432L);
                    if (ᛷᛸᛵᛴ.ᛶᛱᛳᛸ()) {
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                        if (str5.length() != 0) {
                            int length2 = str5.length();
                            while (i < length2) {
                                int i9 = i + 2000;
                                if (i9 > length2) {
                                    i9 = length2;
                                }
                                String strSubstring2 = str5.substring(i, i9);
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
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1076813270355968L);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛸᛵᛴ.ᲀᛷᛲᲈ()) {
                    String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1076886284800000L);
                    if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str6, -940568317792256L) != 0) {
                        int length3 = str6.length();
                        while (i < length3) {
                            int i10 = i + 2000;
                            if (i10 > length3) {
                                i10 = length3;
                            }
                            String strSubstring3 = str6.substring(i, i10);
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
                    Object obj12 = r10.ᛶᛴᛵᲁ;
                    String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1077023723753472L);
                    r11.getClass();
                    Object obj13 = ᛳᛲᛴᲀ.ᛸᛲᛵᲁ(obj12, str7);
                    if (obj13 != null && (obj2 = ᛳᛲᛴᲀ.ᛸᛲᛵᲁ(obj13, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1077277126823936L))) != null) {
                        String str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1077526234927104L);
                        Object[] objArr = new Object[0];
                        try {
                            int i11 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                            ᛷᛲᛴᛵ r12 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj2);
                            ((ᛷᛵᲁᛶ) r12.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                            ᛱᛱᛷᛲ r13 = r12.ᛳᲈᲁᛲ();
                            r13.ᛸᛲᛵᲁ();
                            r13.ᲈᛵᲇᛶ = str8;
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                            ᛴᛳᲁᛳ r14 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r13.ᛶᛴᛵᲁ());
                            Object obj14 = r14 != null ? r14.ᛶᲈᛸ(Arrays.copyOf(objArr, 0)) : null;
                            if (!(obj14 instanceof String)) {
                                obj14 = null;
                            }
                            str = (String) obj14;
                        } catch (Exception e) {
                            String str9 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1077582069501952L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str9, e);
                            str = null;
                        }
                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1077655083945984L))) {
                            String str10 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1077710918520832L);
                            if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str10, -940568317792256L) != 0) {
                                int length4 = str10.length();
                                while (i < length4) {
                                    int i12 = i + 2000;
                                    if (i12 > length4) {
                                        i12 = length4;
                                    }
                                    String strSubstring4 = str10.substring(i, i12);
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
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1076181910163456L);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛸᛵᛴ.ᲇᲈᛷᲈ()) {
                    r15.ᛶᛴᛵᲁ(null);
                }
                return r18;
            case 18:
                ᲀᛲᲁᛸ r16 = (ᲀᛲᲁᛸ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1077908487016448L);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛸᛵᛴ.ᲀᛷᛲᲈ()) {
                    r16.ᛶᛴᛵᲁ(null);
                }
                return r18;
            case 19:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1078033041068032L);
                ((ᲇᲀᛲᛲ) obj).ᛶᛴᛵᲁ(new ᛳᛳᲀᲀ((byte) 27));
                return r18;
            case 20:
                ᲀᛶᲀᛶ r17 = (ᲀᛶᲀᛶ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1081168367194112L);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (((Boolean) ᛷᛸᛵᛴ.ᲀᛳᛳᛳ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[127])).booleanValue() && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r17.ᲈᛵᲇᛶ.get(1), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1081219906801664L))) {
                    r17.ᲇᛲᛲᛳ = 0;
                }
                return r18;
            case 21:
                final ᲀᛲᲁᛸ r19 = (ᲀᛲᲁᛸ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1079897056874496L);
                ArrayList arrayList4 = r19.ᲈᛵᲇᛶ;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛸᛵᛴ.ᲇᲈᛱᛵ().contains(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1079952891449344L))) {
                    int i13 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                    ᲈᛳᛳᛲ r20 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(r19.ᛶᛴᛵᲁ).ᛵᲇᛴᲇ();
                    r20.ᲁᲈᲁᛶ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1079961481383936L);
                    ᲀᛱᲀᲈ r21 = (ᲀᛱᲀᲈ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r20.ᛶᛴᛵᲁ());
                    if (r21 != null && (context = (Context) r21.ᛵᛸᛵᛴ()) != null) {
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context);
                        String str11 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1080064560599040L) + arrayList4.get(1) + ' ' + arrayList4.get(2) + ' ' + arrayList4.get(3) + ' ' + context;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                        if (str11.length() != 0) {
                            int length5 = str11.length();
                            while (i < length5) {
                                int i14 = i + 2000;
                                if (i14 > length5) {
                                    i14 = length5;
                                }
                                String strSubstring5 = str11.substring(i, i14);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring5);
                                i = i14;
                            }
                        }
                        r19.ᛶᛴᛵᲁ(null);
                        ᛳᲇᲇᛶ r22 = ᛳᲇᲇᛶ.ᲁᛳᛵᲀ(context);
                        r22.ᲁᛱᲀᲈ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1080219179421696L);
                        r22.ᛶᛱᛸᛲ();
                        r22.ᛷᲀᛴᛱ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1080240654258176L);
                        r22.ᛶᛱᛸᛲ();
                        r22.ᛸᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1080283603931136L), new ᲀᲀᛳᛴ() { // from class: yyds.ᲇᛳᛴᛵ
                            static {
                                NativeUtil.classesInit0(149);
                            }

                            @Override // yyds.ᲀᲀᛳᛴ
                            public final native boolean ᛶᛴᛵᲁ(ᛱᛴᲀᲁ r23);
                        });
                        String str12 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1080296488833024L);
                        ᛶᲇᛶᲈ r23 = new ᛶᲇᛶᲈ((byte) 7);
                        r22.ᛶᛲᲈᲈ = str12;
                        r22.ᛶᛷᛷᛶ = r23;
                        r22.ᛶᛱᛸᛲ();
                        r22.ᲀᛱᛶ(context);
                    }
                }
                return r18;
            case 22:
                ᲀᛲᲁᛸ r24 = (ᲀᛲᲁᛸ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1079772502822912L);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(ᛷᛸᛵᛴ.ᛲᛵᛱᛲ(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1079828337397760L), false)) {
                    r24.ᛶᛴᛵᲁ(Boolean.FALSE);
                }
                return r18;
            case 23:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1079725258182656L);
                ((ᲇᲀᛲᛲ) obj).ᲈᛵᲇᛶ(new ᛳᛳᲀᲀ((byte) 24));
                return r18;
            case 24:
                ᲀᛲᲁᛸ r25 = (ᲀᛲᲁᛸ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1079046653349888L);
                Object obj15 = r25.ᛶᛴᛵᲁ;
                String str13 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1079102487924736L);
                Object[] objArr2 = new Object[0];
                if (obj15 != null) {
                    try {
                        int i15 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                        ᛷᛲᛴᛵ r110 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj15);
                        ((ᛷᛵᲁᛶ) r110.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r26 = r110.ᛳᲈᲁᛲ();
                        r26.ᛸᛲᛵᲁ();
                        r26.ᲈᛵᲇᛶ = str13;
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
                        String str14 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1079171207401472L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str14, e2);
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
                    Object obj16 = r25.ᲈᛵᲇᛶ.get(0);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1079244221845504L);
                    MotionEvent motionEvent = (MotionEvent) obj16;
                    int i16 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                    ᛱᛱᛷᛲ r111 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj15).ᛳᲈᲁᛲ();
                    r111.ᲈᛵᲇᛶ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1079510509817856L);
                    r111.ᛸᛲᛵᲁ();
                    ᛴᛳᲁᛳ r112 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(r111.ᛶᛴᛵᲁ());
                    r112.ᛶᛱᛳᛸ();
                    Object objInvoke = r112.ᲇᛸᛵᛶ.invoke(r112.ᛸᛲᛵᲁ, Arrays.copyOf(new Object[0], 0));
                    Context context2 = (Context) (objInvoke != null ? objInvoke : null);
                    try {
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context2);
                        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                        List list2 = ᛷᛶᲈᛳ.ᛵᛵᛴ((String) ᛷᛸᛵᛴ.ᛲᛸᛱᲀ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[98]), new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1079557754458112L)}, 6);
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
                            ᛶᛶᛱᲇ.ᛶᛴᛵᲁ(context2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1079566344392704L) + i17 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1079613589032960L));
                        } else {
                            ((ᛱᲀᛶᲁ) arrayList6.get(((Number) arrayList5.get(i17)).intValue())).ᲇᛸᛵᛶ(r25, aweme, obj15);
                        }
                    } catch (Exception e3) {
                        String str15 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1079673718575104L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str15, e3);
                        ᛷᲀᛲᛶ r29 = ᛶᛶᛱᲇ.ᛶᛴᛵᲁ;
                        ᛶᛶᛱᲇ.ᛶᛴᛵᲁ(context2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1079695193411584L) + e3.getMessage());
                    }
                }
                return r18;
            case 25:
                ᲀᛶᲀᛶ r30 = (ᲀᛶᲀᛶ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1082048835489792L);
                String str16 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1082100375097344L) + r30.ᲇᛲᛲᛳ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                if (str16.length() != 0) {
                    int length7 = str16.length();
                    while (i < length7) {
                        int i18 = i + 2000;
                        if (i18 > length7) {
                            i18 = length7;
                        }
                        String strSubstring6 = str16.substring(i, i18);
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
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1077981501460480L);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                String str17 = (String) ᛷᛸᛵᛴ.ᛷᛵᲈᛱ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[69]);
                ᛵᲁᛴᛶ.ᛲᛲᛸᲈ.getClass();
                if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str17, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1072917735018496L), false) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str17, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1072926324953088L), false)) {
                    r31.ᲇᛲᛲᛳ = Boolean.TRUE;
                }
                return r18;
            case 28:
                ᲀᛶᲀᛶ r32 = (ᲀᛶᲀᛶ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1078849084854272L);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(ᛷᛸᛵᛴ.ᛲᛵᛱᛲ(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1078900624461824L), false)) {
                    ᛵᲁᛴᛶ r33 = ᛵᲁᛴᛶ.ᛲᛲᛸᲈ;
                    Object obj17 = r32.ᛶᛴᛵᲁ;
                    r33.getClass();
                    if (obj17 != null) {
                        for (Class<?> superclass = obj17.getClass(); superclass != null && !superclass.equals(Object.class); superclass = superclass.getSuperclass()) {
                            Field[] declaredFields = superclass.getDeclaredFields();
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1075314326769664L);
                            int length8 = declaredFields.length;
                            int i19 = 0;
                            while (true) {
                                if (i19 < length8) {
                                    Field field = declaredFields[i19];
                                    try {
                                        field.setAccessible(true);
                                        obj4 = field.get(obj17);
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
                                                if (superclass2.getName().equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1075413111017472L))) {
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
                        ᛴᲁᲀᛱ r34 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                        String str18 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1078922099298304L);
                        r34.getClass();
                        View view2 = (View) ᲇᛸᛴᲇ.ᛳᲁᲇ(ᲇᛸᛴᲇ.ᲀᛱᛶ(new ᛵᛴᛲᛷ(ᛴᲁᲀᛱ.ᛸᛲᛵᲁ(obj5, str18), (byte) 1), new ᛶᛴᛱᛳ(1, ᛵᲁᛴᛶ.ᛲᛲᛸᲈ, ᛵᲁᛴᛶ.class, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1165199402340352L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1165281006718976L), 0, (byte) 7)));
                        if (view2 != null) {
                            view2.setVisibility(8);
                        }
                    }
                    break;
                }
                return r18;
            default:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1079849812234240L);
                ((ᲇᲀᛲᛲ) obj).ᲈᛵᲇᛶ(new ᛳᛳᲀᲀ((byte) 22));
                return r18;
        }
    }
}
