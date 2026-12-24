package yyds;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.text.Editable;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.app.CustomRecyclerView;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛳᛱᛶᛸ {
    public static Method ᛸᛲᛵᲁ;
    public static final ᲀᲈᲁᲁ ᲇᛲᛲᛳ = new ᲀᲈᲁᲁ(1000);
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    static {
        new ᲀᲈᲁᲁ(1007);
        new ᲀᲈᲁᲁ(1008);
        new ᲀᲈᲁᲁ(1002);
    }

    public /* synthetic */ ᛳᛱᛶᛸ(Object obj, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
    }

    public static final ᲀᛸᛱᲇ ᛲᛲᛸᲈ(ᲇᲁᛴᛷ r14, boolean z) {
        ᲇᲁᛴᛷ r0 = ᛶᛲᲁᲀ(r14);
        float f = (int) (r0.ᲀᲈᛳᲁ() >> 32);
        float f2 = (int) (r0.ᲀᲈᛳᲁ() & 4294967295L);
        ᲀᛸᛱᲇ r15 = r0.ᲇᲈᛷᲈ(r14, z);
        float f3 = r15.ᛶᛴᛵᲁ;
        if (z) {
            if (f3 < 0.0f) {
                f3 = 0.0f;
            }
            if (f3 > f) {
                f3 = f;
            }
        }
        float f4 = r15.ᲈᛵᲇᛶ;
        if (z) {
            if (f4 < 0.0f) {
                f4 = 0.0f;
            }
            if (f4 > f2) {
                f4 = f2;
            }
        }
        float f5 = r15.ᲇᛲᛲᛳ;
        if (z) {
            if (f5 < 0.0f) {
                f5 = 0.0f;
            }
            if (f5 <= f) {
                f = f5;
            }
            f5 = f;
        }
        float f6 = r15.ᛸᛲᛵᲁ;
        if (z) {
            float f7 = f6 >= 0.0f ? f6 : 0.0f;
            if (f7 <= f2) {
                f2 = f7;
            }
            f6 = f2;
        }
        if (f3 == f5 || f4 == f6) {
            return ᲀᛸᛱᲇ.ᲇᛸᛵᛶ;
        }
        long j = r0.ᛴᛱᛲᛵ((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L));
        long j2 = r0.ᛴᛱᛲᛵ((((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L));
        long j3 = r0.ᛴᛱᛲᛵ((((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L));
        long j4 = r0.ᛴᛱᛲᛵ((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j4 >> 32));
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j3 >> 32));
        float fMin = Math.min(fIntBitsToFloat, Math.min(fIntBitsToFloat2, Math.min(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fMax = Math.max(fIntBitsToFloat, Math.max(fIntBitsToFloat2, Math.max(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (j & 4294967295L));
        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (j2 & 4294967295L));
        float fIntBitsToFloat7 = Float.intBitsToFloat((int) (j4 & 4294967295L));
        float fIntBitsToFloat8 = Float.intBitsToFloat((int) (j3 & 4294967295L));
        return new ᲀᛸᛱᲇ(fMin, Math.min(fIntBitsToFloat5, Math.min(fIntBitsToFloat6, Math.min(fIntBitsToFloat7, fIntBitsToFloat8))), fMax, Math.max(fIntBitsToFloat5, Math.max(fIntBitsToFloat6, Math.max(fIntBitsToFloat7, fIntBitsToFloat8))));
    }

    public static final Rect ᛲᛴᲁᛷ(TextPaint textPaint, CharSequence charSequence, int i, int i2) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            if (spanned.nextSpanTransition(i - 1, i2, MetricAffectingSpan.class) != i2) {
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                TextPaint textPaint2 = new TextPaint();
                while (i < i2) {
                    int iNextSpanTransition = spanned.nextSpanTransition(i, i2, MetricAffectingSpan.class);
                    MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spanned.getSpans(i, iNextSpanTransition, MetricAffectingSpan.class);
                    textPaint2.set(textPaint);
                    for (MetricAffectingSpan metricAffectingSpan : metricAffectingSpanArr) {
                        if (spanned.getSpanStart(metricAffectingSpan) != spanned.getSpanEnd(metricAffectingSpan)) {
                            metricAffectingSpan.updateMeasureState(textPaint2);
                        }
                    }
                    textPaint2.getTextBounds(charSequence, i, iNextSpanTransition, rect2);
                    rect.right = rect2.width() + rect.right;
                    rect.top = Math.min(rect.top, rect2.top);
                    rect.bottom = Math.max(rect.bottom, rect2.bottom);
                    i = iNextSpanTransition;
                }
                return rect;
            }
        }
        Rect rect3 = new Rect();
        textPaint.getTextBounds(charSequence, i, i2, rect3);
        return rect3;
    }

    public static final ᲀᛸᛱᲇ ᛴᛱᛲᛵ(ᲇᲁᛴᛷ r6) {
        ᲇᲁᛴᛷ r0 = r6.ᛸᛳᛱᛷ();
        return r0 != null ? r0.ᲇᲈᛷᲈ(r6, true) : new ᲀᛸᛱᲇ(0.0f, 0.0f, (int) (r6.ᲀᲈᛳᲁ() >> 32), (int) (r6.ᲀᲈᛳᲁ() & 4294967295L));
    }

    public static final void ᛵᛷᛶ(ᲇᛲᛳᛷ r0) {
        ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r0).ᲇᲀᛴᛸ();
    }

    public static final ᲇᲀᛶᛲ ᛵᲇᛴᲇ(String str, String str2) {
        return new ᲇᲀᛶᛲ(str, str2);
    }

    public static final ᲇᲁᛴᛷ ᛶᛲᲁᲀ(ᲇᲁᛴᛷ r2) {
        ᲇᲁᛴᛷ r0;
        ᲇᲁᛴᛷ r1 = r2.ᛸᛳᛱᛷ();
        while (true) {
            ᲇᲁᛴᛷ r3 = r1;
            r0 = r2;
            r2 = r3;
            if (r2 == null) {
                break;
            }
            r1 = r2.ᛸᛳᛱᛷ();
        }
        ᛴᛶᛴᲀ r4 = r0 instanceof ᛴᛶᛴᲀ ? (ᛴᛶᛴᲀ) r0 : null;
        if (r4 == null) {
            return r0;
        }
        ᛴᛶᛴᲀ r5 = r4;
        while (true) {
            r5 = r5.ᛵᲇᛴᲇ;
            if (r5 == null) {
                return r4;
            }
            r4 = r5;
        }
    }

    public static final void ᛶᛴᛵᲁ(final float f, final ᲀᛸᲁᛱ r22, final List list, final ᛶᲁᛵᛸ r24, final int i, ᛶᲁᲀᲁ r26, final int i2) {
        int i3;
        ᛳᛵᛱᛷ r17;
        r26.ᲇᛳᛸᛱ(1690506729);
        if ((i2 & 6) == 0) {
            i3 = (r26.ᲇᛲᛲᛳ(f) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= r26.ᲁᲈᲁᛶ(r22) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= r26.ᲁᲈᲁᛶ(list) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= r26.ᛴᛱᛲᛵ(r24) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= r26.ᛸᛲᛵᲁ(i == 0 ? -1 : ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i)) ? 16384 : 8192;
        }
        if (r26.ᛶᛵ(i3 & 1, (i3 & 9363) != 9362)) {
            final ᛶᛴᛶᛵ r15 = ᛳᛲᛵᲁ.ᲁᛵᛵᛶ(r22, r26);
            ᲇᛲᲇᛵ r7 = ᲇᲁᛲᲁ.ᛶᛴᛵᲁ;
            final float f2 = ((ᛵᲇᛳᲀ) r26.ᲀᛵᛵᲁ(ᛶᛲᲈᲇ.ᲁᲈᲁᛶ)).ᲁᛵᲀᛵ(26.0f);
            final ᲀᛷᛸ r9 = (ᲀᛷᛸ) r26.ᲀᛵᛵᲁ(ᛶᛲᲈᲇ.ᲁᲈᛳᛸ);
            Object obj = r26.ᛶᛲᲈᲈ();
            Object obj2 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
            if (obj == obj2) {
                obj = new ᛵᛴᛲᛳ();
                r26.ᲇᛴᲈᲈ(obj);
            }
            final ᛵᛴᛲᛳ r13 = (ᛵᛴᛲᛳ) obj;
            Object obj3 = r26.ᛶᛲᲈᲈ();
            if (obj3 == obj2) {
                obj3 = new ᛳᛵᛱᛷ(0.0f);
                r26.ᲇᛴᲈᲈ(obj3);
            }
            final ᛳᛵᛱᛷ r19 = (ᛳᛵᛱᛷ) obj3;
            Object obj4 = r26.ᛶᛲᲈᲈ();
            if (obj4 == obj2) {
                obj4 = new ᛳᛵᛱᛷ(0.0f);
                r26.ᲇᛴᲈᲈ(obj4);
            }
            final ᛳᛵᛱᛷ r11 = (ᛳᛵᛱᛷ) obj4;
            final boolean z = ((ᲀᲈᲈᲁ) r26.ᲀᛵᛵᲁ(ᛶᛲᲈᲇ.ᲁᛱᲇᛳ)) == ᲀᲈᲈᲁ.ᛲᛲᛸᲈ;
            ᛶᲁᛵᛸ r8 = ᛷᛴᛱᲀ.ᲁᛵᲀᛵ(ᲁᛱᛶᛷ.ᛸᛳᛱᛷ(ᲇᛲᲁᛸ.ᛶᛴᛵᲁ, r7).ᲇᛲᛲᛳ(r24), 26.0f);
            boolean z2 = r26.ᛲᛲᛸᲈ(z) | r26.ᲁᲈᲁᛶ(list);
            Object obj5 = r26.ᛶᛲᲈᲈ();
            if (z2 || obj5 == obj2) {
                obj5 = new ᲀᛸᲁᛱ() { // from class: yyds.ᲁᲇᛱᛴ
                    @Override // yyds.ᲀᛸᲁᛱ
                    public final Object ᲁᲈᲁᛶ(Object obj6) {
                        ᲀᛴᲀᲈ r10 = (ᲀᛴᲀᲈ) obj6;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (r10.ᛴᛱᛲᛵ.ᛸᛲᛵᲁ() >> 32));
                        float f3 = (r10.ᲈᛵᲇᛶ() * 26.0f) / 2.0f;
                        boolean z3 = z;
                        List list2 = list;
                        if (z3) {
                            if (list2.size() <= 1) {
                                list2 = ᲈᛴᛱᛵ.ᛵᲈᛲᛴ(list2);
                            } else {
                                list2 = ᲈᛴᛱᛵ.ᲈᛲᛵᛶ(list2);
                                Collections.reverse(list2);
                            }
                        }
                        return r10.ᛶᛴᛵᲁ(new ᲁᛷᛸᲇ(new ᛱᛸᲀᛱ(new ᛸᛲᛲᛲ(list2, ((long) Float.floatToRawIntBits(f3)) << 32, ((long) Float.floatToRawIntBits(fIntBitsToFloat - f3)) << 32), ᲀᛷᛳᲇ.ᲈᛵᲇᛶ(ᲀᛷᛳᲇ.ᲇᛲᛲᛳ, 0.1f), new ᲀᛶᲇᛳ(r10.ᲈᛵᲇᛶ() * 0.5f)), (byte) 6));
                    }
                };
                r26.ᲇᛴᲈᲈ(obj5);
            }
            ᛶᲁᛵᛸ r10 = ᲀᛷᛷᛱ.ᛸᛳᛶᲁ(r8, (ᲀᛸᲁᛱ) obj5);
            Object obj6 = r26.ᛶᛲᲈᲈ();
            if (obj6 == obj2) {
                obj6 = new ᛸᛲᲁᲀ((Object) r11, (byte) 5);
                r26.ᲇᛴᲈᲈ(obj6);
            }
            ᛶᲁᛵᛸ r12 = ᛸᲁᲇᛱ.ᛸᛳᛶᲁ(r10, (ᲀᛸᲁᛱ) obj6);
            boolean z3 = r26.ᛲᛲᛸᲈ(z) | r26.ᲇᛲᛲᛳ(f2) | r26.ᛴᛱᛲᛵ(r15) | ((i3 & 57344) == 16384) | r26.ᲁᲈᲁᛶ(r9);
            Object obj7 = r26.ᛶᛲᲈᲈ();
            if (z3 || obj7 == obj2) {
                Object obj8 = new ᲀᛸᲁᛱ() { // from class: yyds.ᛷᛸᲈᛶ
                    @Override // yyds.ᲀᛸᲁᛱ
                    public final Object ᲁᲈᲁᛶ(Object obj9) {
                        float fFloatValue = ((Float) obj9).floatValue();
                        if (z) {
                            fFloatValue = -fFloatValue;
                        }
                        ᛳᛵᛱᛷ r0 = r19;
                        r0.ᲁᲈᲁᛶ(r0.ᛲᛲᛸᲈ() + fFloatValue);
                        float f3 = r0.ᛲᛲᛸᲈ();
                        float f4 = r11.ᛲᛲᛸᲈ();
                        float f5 = f2;
                        float f6 = f5 / 2.0f;
                        float f7 = ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(ᛲᛸᛸᛲ.ᲇᛲᛲᛳ((ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(f3, f6, f4 - f6) - f6) / (f4 - f5), 0.0f, 1.0f), 0.0f, 1.0f);
                        ((ᲀᛸᲁᛱ) r15.getValue()).ᲁᲈᲁᛶ(Float.valueOf(f7));
                        ᛵᛴᛲᛳ r2 = r13;
                        r2.getClass();
                        int i4 = i;
                        if (i4 != 1) {
                            ᲀᛷᛸ r14 = r9;
                            if (f7 != 0.0f && f7 != 1.0f) {
                                r2.ᛶᛴᛵᲁ = false;
                            } else if (!r2.ᛶᛴᛵᲁ) {
                                ((ᲀᲀᲁᛵ) r14).ᛶᛴᛵᲁ(23);
                                r2.ᛶᛴᛵᲁ = true;
                            }
                            if (i4 == 3) {
                                boolean z4 = (f7 == 0.0f || f7 == 1.0f) ? false : true;
                                if (f7 != r2.ᲈᛵᲇᛶ && z4) {
                                    ((ᲀᲀᲁᛵ) r14).ᛶᛴᛵᲁ(9);
                                    r2.ᲈᛵᲇᛶ = f7;
                                }
                            }
                        }
                        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    }
                };
                r17 = r11;
                r26.ᲇᛴᲈᲈ(obj8);
                obj7 = obj8;
            } else {
                r17 = r11;
            }
            ᛲᲈᛵᲇ r14 = ᛷᲁᛸᛲ.ᛶᛴᛵᲁ;
            ᛶᛴᛶᛵ r5 = ᛳᛲᛵᲁ.ᲁᛵᛵᛶ((ᲀᛸᲁᛱ) obj7, r26);
            Object obj9 = r26.ᛶᛲᲈᲈ();
            if (obj9 == obj2) {
                Object obj10 = new ᛷᛸᛱ(new ᛶᛵᲀᛳ(r5, (byte) 3));
                r26.ᲇᛴᲈᲈ(obj10);
                obj9 = obj10;
            }
            ᛷᛸᛱ r16 = (ᛷᛸᛱ) obj9;
            boolean z4 = r26.ᛲᛲᛸᲈ(z) | r26.ᲇᛲᛲᛳ(f2) | r26.ᛴᛱᛲᛵ(r15);
            Object obj11 = r26.ᛶᛲᲈᲈ();
            if (z4 || obj11 == obj2) {
                Object obj12 = new ᛵᛳᛵᛱ(z, f2, r15, r13, r17, r19, null);
                r26.ᲇᛴᲈᲈ(obj12);
                obj11 = obj12;
            }
            ᛳᛲᛵᲁ.ᛶᛴᛵᲁ(r12.ᲇᛲᛲᛳ(new ᛱᲁᛸᛲ(r16, (ᛱᲀᛶᲁ) obj11, ᛷᲁᛸᛲ.ᲈᛵᲇᛶ)), null, ᛱᲈᛳᛲ.ᛸᛴᲈᛳ(-1013281473, new ᛱᲀᛶᲁ() { // from class: yyds.ᛳᲇᛵᛴ
                @Override // yyds.ᛱᲀᛶᲁ
                public final Object ᲇᛸᛵᛶ(Object obj13, Object obj14, Object obj15) {
                    ᛳᲁᛸᛳ r18 = (ᛳᲁᛸᛳ) obj13;
                    ᛶᲁᲀᲁ r4 = (ᛶᲁᲀᲁ) obj14;
                    int iIntValue = ((Integer) obj15).intValue();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= r4.ᛴᛱᛲᛵ(r18) ? 4 : 2;
                    }
                    if (r4.ᛶᛵ(iIntValue & 1, (iIntValue & 19) != 18)) {
                        ᛱᛳᲀ r3 = new ᛱᛳᲀ(ᛶᲀᲇᛶ.ᲁᲈᛳᛸ);
                        ᲁᲇᲀᲀ r20 = r18.ᛶᛴᛵᲁ;
                        long j = r18.ᲈᛵᲇᛶ;
                        float f3 = ᛴᲁᛸᛵ.ᲇᛲᛲᛳ(j) ? r20.ᛷᲀᛸᛶ(ᛴᲁᛸᛵ.ᛲᛲᛸᲈ(j)) : Float.POSITIVE_INFINITY;
                        final float f4 = f;
                        boolean z5 = r4.ᲇᛲᛲᛳ(f4);
                        Object obj16 = r4.ᛶᛲᲈᲈ();
                        if (z5 || obj16 == ᛷᲈᲀᛵ.ᛶᛴᛵᲁ) {
                            obj16 = new ᛷᛲᲁᛶ() { // from class: yyds.ᛷᛲᛲᲁ
                                @Override // yyds.ᛷᛲᲁᛶ
                                public final Object ᲈᛵᲇᛶ() {
                                    return Float.valueOf(f4);
                                }
                            };
                            r4.ᲇᛴᲈᲈ(obj16);
                        }
                        ᛳᛱᛶᛸ.ᲇᛸᛵᛶ((ᛷᛲᲁᛶ) obj16, f3, f2, r3, r4, 3072);
                    } else {
                        r4.ᛶᛱᛸᛲ();
                    }
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
            }, r26), r26, 3072);
        } else {
            r26.ᛶᛱᛸᛲ();
        }
        ᛸᛳᲇᲇ r18 = r26.ᛸᛳᛶᲁ();
        if (r18 != null) {
            r18.ᛸᛲᛵᲁ = new ᛶᲀᲇᲁ() { // from class: yyds.ᛵᲁᲈᛷ
                @Override // yyds.ᛶᲀᲇᲁ
                public final Object ᛴᛱᛲᛵ(Object obj13, Object obj14) {
                    ((Integer) obj14).getClass();
                    ᛳᛱᛶᛸ.ᛶᛴᛵᲁ(f, r22, list, r24, i, (ᛶᲁᲀᲁ) obj13, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(i2 | 1));
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
            };
        }
    }

    public static final ᲀᛸᛱᲇ ᛸᛲᛵᲁ(long j, long j2) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new ᲀᛸᛱᲇ(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j2 & 4294967295L)) + Float.intBitsToFloat(i2));
    }

    public static final ᛴᛲᛲᛱ ᛸᛳᛱᛷ(ᛴᛲᛲᛱ r1) {
        return ((r1 instanceof ᲀᛳᛳᛶ) || (r1 instanceof ᲀᲈᲁᲈ)) ? r1 : new ᲀᲈᲁᲈ(r1);
    }

    public static final ᛶᲁᛵᛸ ᛸᛳᛶᲁ(ᛶᲁᛵᛸ r1, ᲀᛸᲁᛱ r2) {
        return r1.ᲇᛲᛲᛳ(new ᲀᛶᛶᛸ(r2));
    }

    public static final boolean ᛸᛴᲈᛳ(Throwable th, ᛷᛲᲁᛶ r7) {
        List listAsList;
        Object objInvoke;
        Integer num = ᛲᛱᲀᛴ.ᛶᛴᛵᲁ;
        ᛳᲇᛷᲀ r1 = null;
        if (num == null || num.intValue() >= 19) {
            listAsList = Arrays.asList(th.getSuppressed());
        } else {
            Method method = ᲁᛱᛷᛲ.ᲈᛵᲇᛶ;
            listAsList = (method == null || (objInvoke = method.invoke(th, null)) == null) ? ᛶᛳᛲᲇ.ᛴᛱᛲᛵ : Arrays.asList((Throwable[]) objInvoke);
        }
        int size = listAsList.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            if (((Throwable) listAsList.get(i)) instanceof ᛳᲇᛷᲀ) {
                return false;
            }
        }
        try {
            ᲇᛳᛶᲈ r8 = (ᲇᛳᛶᲈ) r7.ᲈᛵᲇᛶ();
            if (r8 != null) {
                List list = r8.ᛶᛴᛵᲁ;
                if (r8.ᲈᛵᲇᛶ) {
                    int size2 = list.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((ᛳᛶᛳᛳ) list.get(i2)).getClass();
                    }
                } else if (!list.isEmpty()) {
                    z = true;
                }
            }
            if (z) {
                r1 = new ᛳᲇᛷᲀ(r8);
            }
        } catch (Throwable th2) {
            r1 = th2;
        }
        if (r1 != null) {
            ᛷᛵᛷᛳ.ᲇᛸᛵᛶ(th, r1);
        }
        return z;
    }

    public static final ᛷᲇᛴᛱ ᲁᛱᲇᛳ(View view) {
        while (view != null) {
            Object tag = view.getTag(1711867432);
            ᛷᲇᛴᛱ r1 = tag instanceof ᛷᲇᛴᛱ ? (ᛷᲇᛴᛱ) tag : null;
            if (r1 != null) {
                return r1;
            }
            Object obj = ᛴᛵᲈᛷ.ᲁᲈᲁᛶ(view);
            view = obj instanceof View ? (View) obj : null;
        }
        return null;
    }

    public static ᛸᛳᛸᲀ ᲁᛵᲀᛵ(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i = byteBufferDuplicate.getShort() & 65535;
        if (i > 100) {
            ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("Cannot read metadata.");
            return null;
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                j = -1;
                break;
            }
            int i3 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i3) {
                break;
            }
            i2++;
        }
        if (j != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j - ((long) byteBufferDuplicate.position()))));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j2 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            for (int i4 = 0; i4 < j2; i4++) {
                int i5 = byteBufferDuplicate.getInt();
                long j3 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
                byteBufferDuplicate.getInt();
                if (1164798569 == i5 || 1701669481 == i5) {
                    byteBufferDuplicate.position((int) (j3 + j));
                    ᛸᛳᛸᲀ r0 = new ᛸᛳᛸᲀ();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    r0.ᛸᛳᛱᛷ = byteBufferDuplicate;
                    r0.ᛴᛱᛲᛵ = iPosition;
                    int i6 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    r0.ᛲᛲᛸᲈ = i6;
                    r0.ᲁᲈᲁᛶ = ((ByteBuffer) r0.ᛸᛳᛱᛷ).getShort(i6);
                    return r0;
                }
            }
        }
        ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("Cannot read metadata.");
        return null;
    }

    public static List ᲁᲈᛳᛸ(String str, String str2, String str3) throws IllegalAccessException, InvocationTargetException {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-718514213621760L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-718557163294720L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-718600112967680L);
        Method method = ᛸᛲᛵᲁ;
        ᛶᛳᛲᲇ r1 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        if (method == null) {
            ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-718634472706048L));
            return r1;
        }
        ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-718853516038144L) + str + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-718990954991616L) + str2 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-719055379501056L) + str3);
        Method method2 = ᛸᛲᛵᲁ;
        if (method2 == null) {
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-718424019308544L);
            method2 = null;
        }
        Object objInvoke = method2.invoke(null, str, str2, str3);
        ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-719111214075904L) + objInvoke);
        int i = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
        ᛷᛲᛴᛵ r5 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(objInvoke);
        ((ᛷᛵᲁᛶ) r5.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
        ᲈᛳᛳᛲ r6 = r5.ᛵᲇᛴᲇ();
        ᲁᛱᛶᛶ.ᛶᛱᛸᛲ(r6.ᛸᛲᛵᲁ, (ᲀᛴᛷᛲ[]) Arrays.copyOf(new ᲀᛴᛷᛲ[]{ᲀᛴᛷᛲ.ᛲᛲᛸᲈ}, 1));
        r6.ᲁᲈᲁᛶ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-719154163748864L);
        ᲀᛱᲀᲈ r7 = (ᲀᛱᲀᲈ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r6.ᛶᛴᛵᲁ());
        Object obj = r7 != null ? r7.ᛶᲈᛸ() : null;
        List list = obj instanceof List ? (List) obj : null;
        if (list == null) {
            return r1;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof String) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    public static final ᛴᛸᲁᛴ ᲁᲈᲁᛶ(ᛴᛸᲁᛴ r4) {
        ᛴᛸᲁᛴ r0 = r4.ᲇᛲᛲᛳ();
        int i = r0.ᲈᛵᲇᛶ();
        for (int i2 = 0; i2 < i; i2++) {
            r0.ᲇᛸᛵᛶ(i2, r4.ᛶᛴᛵᲁ(i2));
        }
        return r0;
    }

    public static final void ᲇᛲᛲᛳ(final float f, final float f2, final float f3, final float f4, final ᲀᛸᲁᛱ r16, int i, ᛶᲁᲀᲁ r18, final int i2) {
        final int i3;
        r18.ᲇᛳᛸᛱ(1669469932);
        int i4 = i2 | (r18.ᲇᛲᛲᛳ(f) ? 4 : 2) | (r18.ᲇᛲᛲᛳ(f2) ? 32 : 16) | (r18.ᲇᛲᛲᛳ(f3) ? 256 : 128) | (r18.ᲇᛲᛲᛳ(f4) ? 2048 : 1024) | (r18.ᲁᲈᲁᛶ(r16) ? 16384 : 8192) | 196608;
        if (r18.ᛶᛵ(i4 & 1, (74899 & i4) != 74898)) {
            boolean z = ((i4 & 14) == 4) | ((i4 & 112) == 32) | ((i4 & 896) == 256);
            Object obj = r18.ᛶᛲᲈᲈ();
            if (z || obj == ᛷᲈᲀᛵ.ᛶᛴᛵᲁ) {
                long j = ᛸᛶᲀᛳ.ᛶᛴᛵᲁ(new ᛸᛶᲀᛳ(f, f2 * 100.0f, 100.0f * f3));
                obj = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(new ᲀᛷᛳᲇ(ᲀᛷᛳᲇ.ᲈᛵᲇᛶ(j, 0.0f)), new ᲀᛷᛳᲇ(ᲀᛷᛳᲇ.ᲈᛵᲇᛶ(j, 1.0f)));
                r18.ᲇᛴᲈᲈ(obj);
            }
            ᛵᛲᲁᲈ r1 = ᛷᛴᛱᲀ.ᛸᛲᛵᲁ;
            final long j2 = ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4291611852L);
            final long j3 = ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4289374890L);
            ᛶᛴᛵᲁ(f4, r16, (List) obj, r1.ᲇᛲᛲᛳ(ᲀᛷᛷᛱ.ᛸᛳᛶᲁ(ᲇᛲᲁᛸ.ᛶᛴᛵᲁ, new ᲀᛸᲁᛱ() { // from class: yyds.ᛸᛴᲁᲇ
                @Override // yyds.ᲀᛸᲁᛱ
                public final Object ᲁᲈᲁᛶ(Object obj2) {
                    ᲀᛴᲀᲈ r15 = (ᲀᛴᲀᲈ) obj2;
                    float f5 = r15.ᲈᛵᲇᛶ() * 3.0f;
                    if (f5 < 1.0f) {
                        f5 = 1.0f;
                    }
                    int iCeil = (int) Math.ceil(Float.intBitsToFloat((int) (r15.ᛴᛱᛲᛵ.ᛸᛲᛵᲁ() & 4294967295L)) / f5);
                    if (iCeil < 1) {
                        iCeil = 1;
                    }
                    final ᲀᛱᛳᛷ r8 = ᛷᛲᛳᛷ.ᛶᛴᛵᲁ();
                    float f6 = 0.0f;
                    for (int i5 = 0; i5 < iCeil; i5++) {
                        for (float f7 = (i5 & 1) == 0 ? f5 : 0.0f; f7 < Float.intBitsToFloat((int) (r15.ᛴᛱᛲᛵ.ᛸᛲᛵᲁ() >> 32)); f7 += 2.0f * f5) {
                            ᲀᛱᛳᛷ.ᛶᛴᛵᲁ(r8, new ᲀᛸᛱᲇ(f7, f6, Math.min(f7 + f5, Float.intBitsToFloat((int) (r15.ᛴᛱᛲᛵ.ᛸᛲᛵᲁ() >> 32))), Math.min(f6 + f5, Float.intBitsToFloat((int) (r15.ᛴᛱᛲᛵ.ᛸᛲᛵᲁ() & 4294967295L)))));
                        }
                        f6 += f5;
                    }
                    final long j4 = j2;
                    final long j5 = j3;
                    return r15.ᛶᛴᛵᲁ(new ᲁᛷᛸᲇ(new ᲀᛸᲁᛱ() { // from class: yyds.ᛱᲈᛳᲁ
                        @Override // yyds.ᲀᛸᲁᛱ
                        public final Object ᲁᲈᲁᛶ(Object obj3) {
                            ᛲᲁᛷᛷ r0 = (ᛲᲁᛷᛷ) obj3;
                            ᛲᲁᛷᛷ.ᛵᛷᛶ(r0, j4, 0L, 0L, 0.0f, null, 126);
                            r0.ᲁᲈᲁᛶ(r8, j5);
                            return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                        }
                    }, (byte) 6));
                }
            })), 2, r18, ((i4 >> 9) & 126) | 24576);
            i3 = 2;
        } else {
            r18.ᛶᛱᛸᛲ();
            i3 = i;
        }
        ᛸᛳᲇᲇ r8 = r18.ᛸᛳᛶᲁ();
        if (r8 != null) {
            r8.ᛸᛲᛵᲁ = new ᛶᲀᲇᲁ(f, f2, f3, f4, r16, i3, i2) { // from class: yyds.ᲁᛵᛸᛳ
                public final /* synthetic */ float ᛲᛲᛸᲈ;
                public final /* synthetic */ float ᛴᛱᛲᛵ;
                public final /* synthetic */ int ᛷᲈᛸᲀ;
                public final /* synthetic */ float ᛸᛳᛱᛷ;
                public final /* synthetic */ ᲀᛸᲁᛱ ᲀᛵᛵᲁ;
                public final /* synthetic */ float ᲁᲈᲁᛶ;

                @Override // yyds.ᛶᲀᲇᲁ
                public final Object ᛴᛱᛲᛵ(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int i5 = ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(1);
                    ᛳᛱᛶᛸ.ᲇᛲᛲᛳ(this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ, this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ, (ᛶᲁᲀᲁ) obj2, i5);
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
            };
        }
    }

    public static final void ᲇᛸᛵᛶ(final ᛷᛲᲁᛶ r8, final float f, final float f2, final ᛶᲁᛵᛸ r11, ᛶᲁᲀᲁ r12, final int i) {
        r12.ᲇᛳᛸᛱ(-1247663349);
        int i2 = (r12.ᲁᲈᲁᛶ(r8) ? 4 : 2) | i | (r12.ᲇᛲᛲᛳ(f) ? 32 : 16) | (r12.ᲇᛲᛲᛳ(f2) ? 256 : 128) | (r12.ᛴᛱᛲᛵ(r11) ? 16384 : 8192);
        if (r12.ᛶᛵ(i2 & 1, (i2 & 9363) != 9362)) {
            boolean z = ((i2 & 112) == 32) | ((i2 & 896) == 256) | ((i2 & 14) == 4);
            Object obj = r12.ᛶᛲᲈᲈ();
            ᛴᛶᛲᲀ r1 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
            if (z || obj == r1) {
                obj = new ᲀᛸᲁᛱ() { // from class: yyds.ᛱᛴᲈᲈ
                    @Override // yyds.ᲀᛸᲁᛱ
                    public final Object ᲁᲈᲁᛶ(Object obj2) {
                        ᛵᲇᛳᲀ r3 = (ᛵᲇᛳᲀ) obj2;
                        float f3 = r3.ᲁᛵᲀᛵ(f);
                        float f4 = f2;
                        return new ᛷᲀᲈᛶ(((long) r3.ᛲᲀᛳᛶ(r3.ᛲᲁᛷᛶ((f4 / 2.0f) + (((Number) r8.ᲈᛵᲇᛶ()).floatValue() * (f3 - f4))) - 10.0f)) << 32);
                    }
                };
                r12.ᲇᛴᲈᲈ(obj);
            }
            ᛶᲁᛵᛸ r0 = ᛷᛴᛱᲀ.ᛲᲀᛳᛶ(ᛲᲈᛴᛵ.ᲁᛱᲇᛳ(r11, (ᲀᛸᲁᛱ) obj), 20.0f);
            Object obj2 = r12.ᛶᛲᲈᲈ();
            if (obj2 == r1) {
                obj2 = new ᲈᲁᛲᛵ((byte) 19);
                r12.ᲇᛴᲈᲈ(obj2);
            }
            ᛵᲀᲇᲇ.ᛶᛴᛵᲁ(ᲀᛷᛷᛱ.ᛸᛳᛶᲁ(r0, (ᲀᛸᲁᛱ) obj2), r12, 0);
        } else {
            r12.ᛶᛱᛸᛲ();
        }
        ᛸᛳᲇᲇ r13 = r12.ᛸᛳᛶᲁ();
        if (r13 != null) {
            r13.ᛸᛲᛵᲁ = new ᛶᲀᲇᲁ(f, f2, r11, i) { // from class: yyds.ᛴᛴᛷᛴ
                public final /* synthetic */ float ᛲᛲᛸᲈ;
                public final /* synthetic */ ᛶᲁᛵᛸ ᛸᛳᛱᛷ;
                public final /* synthetic */ float ᲁᲈᲁᛶ;

                @Override // yyds.ᛶᲀᲇᲁ
                public final Object ᛴᛱᛲᛵ(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int i3 = ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(3073);
                    ᛳᛱᛶᛸ.ᲇᛸᛵᛶ(this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ, (ᛶᲁᲀᲁ) obj3, i3);
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
            };
        }
    }

    public static final ᛶᛴᛲᛵ ᲇᲈᛱᛵ(ᛲᛲᛷ r9) {
        Unsafe unsafe;
        ᛶᛴᛲᛵ r8;
        ᛶᛴᛲᛵ r6;
        if (!(r9 instanceof ᛴᛷᛴᛸ)) {
            return new ᛶᛴᛲᛵ(1, r9);
        }
        ᛴᛷᛴᛸ r3 = (ᛴᛷᛴᛸ) r9;
        ᛸᛲᲈᛴ r7 = ᛴᛸᛳᛶ.ᲇᛲᛲᛳ;
        long j = ᛴᛷᛴᛸ.ᛶᛲᲁᲀ;
        loop0: while (true) {
            unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            Object objectVolatile = unsafe.getObjectVolatile(r3, j);
            r8 = null;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(r3, j, r7);
                r6 = null;
                break;
            }
            if (objectVolatile instanceof ᛶᛴᛲᛵ) {
                do {
                    unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                    if (unsafe.compareAndSwapObject(r3, ᛴᛷᛴᛸ.ᛶᛲᲁᲀ, objectVolatile, r7)) {
                        r6 = (ᛶᛴᛲᛵ) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(r3, j) == objectVolatile);
            } else if (objectVolatile != r7 && !(objectVolatile instanceof Throwable)) {
                ᛱᛶᲁᛸ.ᛷᲈᛸᲀ(objectVolatile, "Inconsistent state ");
                return null;
            }
        }
        if (r6 != null) {
            long j2 = ᛶᛴᛲᛵ.ᛶᛲᲁᲀ;
            Object objectVolatile2 = unsafe.getObjectVolatile(r6, j2);
            if (!(objectVolatile2 instanceof ᲇᛵᛱᛴ) || ((ᲇᛵᛱᛴ) objectVolatile2).ᛸᛲᛵᲁ == null) {
                unsafe.putIntVolatile(r6, ᛶᛴᛲᛵ.ᛷᲈᛸᲀ, 536870911);
                unsafe.putObjectVolatile(r6, j2, ᛸᛶᛴᛴ.ᛶᛴᛵᲁ);
                r8 = r6;
            } else {
                r6.ᲇᲈᛱᛵ();
            }
            if (r8 != null) {
                return r8;
            }
        }
        return new ᛶᛴᛲᛵ(2, r9);
    }

    public static final long ᲈᛵᲇᛶ(float f, boolean z, boolean z2) {
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((z ? 1L : 0L) | (z2 ? 2L : 0L)) & 4294967295L);
    }

    public static final void ᲈᛶᛱᛳ(ᛶᲀᛳᛲ r16, ᲇᲇᛱᛱ r17, ᛶᲀᛳᛲ r18, ᛶᲀᛳᛲ r19, CustomRecyclerView customRecyclerView, TextView textView, TextView textView2, EditText editText, List list) {
        String lowerCase;
        List list2;
        String str;
        String string;
        String string2;
        if (list != null) {
            r16.ᛴᛱᛲᛵ = list;
            r17.ᛴᛱᛲᛵ = true;
        }
        Editable text = editText.getText();
        ᛳᲇᲁᛱ r6 = null;
        if (text == null || (string = text.toString()) == null || (string2 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(string).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string2.toLowerCase(Locale.ROOT);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-389141761626112L);
        }
        if (lowerCase == null) {
            lowerCase = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-389214776070144L);
        }
        boolean z = ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(lowerCase);
        Object obj = r16.ᛴᛱᛲᛵ;
        if (z) {
            list2 = (List) obj;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (Iterable) obj) {
                ᛳᛵᛳ r11 = (ᛳᛵᛳ) obj2;
                String str2 = r11.ᛶᛴᛵᲁ();
                Locale locale = Locale.ROOT;
                String lowerCase2 = str2.toLowerCase(locale);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-389219071037440L);
                if (!ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(lowerCase2, lowerCase, false)) {
                    String lowerCase3 = r11.ᲇᛲᛲᛳ().toLowerCase(locale);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-389292085481472L);
                    if (!ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(lowerCase3, lowerCase, false)) {
                        ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
                        String lowerCase4 = ᛵᛸᛶᛳ.ᲇᲈᛱᛵ(r11).ᛶᛴᛵᲁ.toLowerCase(locale);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-389365099925504L);
                        if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(lowerCase4, lowerCase, false)) {
                        }
                    }
                }
                arrayList.add(obj2);
            }
            list2 = arrayList;
        }
        r18.ᛴᛱᛲᛵ = list2;
        Object obj3 = r19.ᛴᛱᛲᛵ;
        if (obj3 == null) {
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-389438114369536L);
        } else {
            r6 = (ᛳᲇᲁᛱ) obj3;
        }
        r6.ᛸᛳᛱᛷ((List) r18.ᛴᛱᛲᛵ);
        boolean zIsEmpty = ((Collection) r18.ᛴᛱᛲᛵ).isEmpty();
        customRecyclerView.setVisibility(!zIsEmpty ? 0 : 8);
        textView.setVisibility(zIsEmpty ? 0 : 8);
        if (r17.ᛴᛱᛲᛵ) {
            Editable text2 = editText.getText();
            str = (text2 == null || !(!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(text2))) ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-389562668421120L) + ((List) r16.ᛴᛱᛲᛵ).size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-389575553323008L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-389515423780864L) + ((List) r18.ᛴᛱᛲᛵ).size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-389532603650048L) + ((List) r16.ᛴᛱᛲᛵ).size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-389549783519232L);
        } else {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-389472474107904L);
        }
        textView2.setText(str);
        textView.setText(r17.ᛴᛱᛲᛵ ? (((Collection) r16.ᛴᛱᛲᛵ).isEmpty() || !((List) r18.ᛴᛱᛲᛵ).isEmpty()) ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-389691517440000L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-389657157701632L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-389614208028672L));
    }

    public final void ᛷᲈᛸᲀ(Object obj) {
        byte b = this.ᛶᛴᛵᲁ;
        long duration = 300;
        Object obj2 = this.ᲈᛵᲇᛶ;
        byte b2 = 0;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛱᛷᲇᛸ r12 = (ᛱᛷᲇᛸ) obj;
                ᛳᛳᛸᛳ r6 = (ᛳᛳᛸᛳ) obj2;
                ᛱᛷᲇᛸ r0 = r6.ᲈᛶᛱᛳ;
                long j = r0.ᛸᛳᛶᲁ;
                duration = j >= 0 ? j : 300L;
                RelativeLayout relativeLayout = r6.ᲇᛲᛲᛳ;
                if (r12.ᛳᲁᲇ()) {
                    r0.getClass();
                } else {
                    r0.getClass();
                    relativeLayout.setPadding(0, 0, 0, 0);
                }
                float measuredHeight = r0.ᲈᛶᛱᛳ() == null ? Resources.getSystem().getDisplayMetrics().heightPixels : r0.ᲈᛶᛱᛳ().getMeasuredHeight();
                float f = r6.ᲈᛵᲇᛶ.getUnsafePlace().top + 0.0f;
                r6.ᲁᛵᲀᛵ = f;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(relativeLayout, "y", measuredHeight, f);
                objectAnimatorOfFloat.setDuration(duration);
                objectAnimatorOfFloat.setAutoCancel(true);
                objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(2.0f));
                objectAnimatorOfFloat.start();
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(duration);
                valueAnimatorOfFloat.addUpdateListener(new ᲇᛶᲁᛸ(this, b2));
                valueAnimatorOfFloat.start();
                break;
            case 1:
                ᲇᲇᛶᲀ r7 = (ᲇᲇᛶᲀ) obj2;
                ᛳᲇᲇᛶ r13 = r7.ᛲᛴᲁᛷ;
                r13.ᲇᲈᛱᛵ.getClass();
                r13.ᲇᲈᛱᛵ.getClass();
                int i = r13.ᲀᲈᛳᲁ;
                int i2 = i != 0 ? i : 1711341584;
                Context context = r13.ᲇᛵᲀᛷ.ᛶᛲᲁᲀ;
                if (context == null) {
                    context = r13.ᛵᛷᛶ();
                }
                Animation animation = ᛳᛲᛵᲁ.ᲁᛵᲀᛵ(context, i2);
                Animation animation2 = (animation != null || r7.bkg.getAnimation() == null) ? animation : r7.bkg.getAnimation();
                if (animation2 != null && animation2.getDuration() != 0) {
                    duration = animation2.getDuration();
                }
                long j2 = r13.ᛸᛳᛶᲁ;
                if (j2 >= 0) {
                    duration = j2;
                }
                animation.setDuration(duration);
                animation.setInterpolator(new DecelerateInterpolator());
                r7.bkg.startAnimation(animation);
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat2.setDuration(duration);
                valueAnimatorOfFloat2.addUpdateListener(new ᛳᛱᲈᛲ(this, b2));
                valueAnimatorOfFloat2.start();
                break;
            default:
                ᛳᲁᛶᛳ r8 = (ᛳᲁᛶᛳ) obj2;
                ᛵᲀᛲᲀ r14 = r8.ᛸᛳᛱᛷ;
                Animation animation3 = ᛳᛲᛵᲁ.ᲁᛵᲀᛵ(r14.ᛵᛷᛶ(), 1711341584);
                Animation animation4 = (animation3 != null || r8.bkg.getAnimation() == null) ? animation3 : r8.bkg.getAnimation();
                if (animation4 != null && animation4.getDuration() != 0) {
                    duration = animation4.getDuration();
                }
                long j3 = r14.ᛸᛳᛶᲁ;
                if (j3 >= 0) {
                    duration = j3;
                }
                animation3.setInterpolator(new DecelerateInterpolator());
                animation3.setDuration(duration);
                r8.bkg.startAnimation(animation3);
                ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat3.setDuration(duration);
                valueAnimatorOfFloat3.addUpdateListener(new ᲀᛲᛵᲀ(this, b2));
                valueAnimatorOfFloat3.start();
                r8.ᲈᛵᲇᛶ.animate().setDuration(duration).alpha(1.0f).setInterpolator(new DecelerateInterpolator()).setListener(null);
                break;
        }
    }

    public final void ᲀᛵᛵᲁ(Object obj) {
        byte b = this.ᛶᛴᛵᲁ;
        Object obj2 = this.ᲈᛵᲇᛶ;
        byte b2 = 1;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛳᛳᛸᛳ r2 = (ᛳᛳᛸᛳ) obj2;
                long j = r2.ᲈᛶᛱᛳ.ᲁᛵᲀᛵ;
                if (j == -1) {
                    j = 300;
                }
                RelativeLayout relativeLayout = r2.ᲇᛲᛲᛳ;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(relativeLayout, "y", relativeLayout.getY(), relativeLayout.getHeight());
                objectAnimatorOfFloat.setDuration(j);
                objectAnimatorOfFloat.start();
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                valueAnimatorOfFloat.setDuration(j);
                valueAnimatorOfFloat.addUpdateListener(new ᲇᛶᲁᛸ(this, b2));
                valueAnimatorOfFloat.start();
                break;
            case 1:
                ᲇᲇᛶᲀ r3 = (ᲇᲇᛶᲀ) obj2;
                ᛳᲇᲇᛶ r9 = r3.ᛲᛴᲁᛷ;
                r9.ᲇᲈᛱᛵ.getClass();
                r9.ᲇᲈᛱᛵ.getClass();
                int i = r9.ᛶᲈᛸ;
                int i2 = i != 0 ? i : 1711341585;
                Context context = r9.ᲇᛵᲀᛷ.ᛶᛲᲁᲀ;
                if (context == null) {
                    context = r9.ᛵᛷᛶ();
                }
                Animation animation = ᛳᛲᛵᲁ.ᲁᛵᲀᛵ(context, i2);
                long j2 = r3.ᲈᛵᲇᛶ(animation);
                animation.setInterpolator(new AccelerateInterpolator());
                animation.setDuration(j2);
                r3.bkg.startAnimation(animation);
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
                valueAnimatorOfFloat2.setDuration(j2);
                valueAnimatorOfFloat2.addUpdateListener(new ᛳᛱᲈᛲ(this, b2));
                valueAnimatorOfFloat2.start();
                break;
            default:
                ᛳᲁᛶᛳ r4 = (ᛳᲁᛶᛳ) obj2;
                Context context2 = r4.ᛸᛳᛱᛷ.ᛵᛷᛶ();
                if (context2 == null) {
                    context2 = r4.ᲈᛵᲇᛶ.getContext();
                }
                if (context2 != null) {
                    Animation animation2 = ᛳᛲᛵᲁ.ᲁᛵᲀᛵ(context2, 1711341585);
                    long j3 = r4.ᲈᛵᲇᛶ(animation2);
                    animation2.setDuration(j3);
                    animation2.setInterpolator(new AccelerateInterpolator());
                    r4.bkg.startAnimation(animation2);
                    r4.ᲈᛵᲇᛶ.animate().alpha(0.0f).setInterpolator(new AccelerateInterpolator()).setDuration(j3);
                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                    valueAnimatorOfFloat3.setDuration(j3);
                    valueAnimatorOfFloat3.addUpdateListener(new ᲀᛲᛵᲀ(this, b2));
                    valueAnimatorOfFloat3.start();
                }
                break;
        }
    }
}
