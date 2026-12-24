package yyds;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲁᛴᛱᛵ implements ᛷᛵᲇᛴ, ᛸᛴᛶᲀ, ᛲᛲᛱᛶ {
    public static ᲁᛴᛱᛵ ᛸᛳᛱᛷ;
    public Object ᛲᛲᛸᲈ;
    public final Object ᛴᛱᛲᛵ;
    public Object ᲁᲈᲁᛶ;

    /* JADX WARN: Code duplicated, block: B:90:0x025c  */
    public ᲁᛴᛱᛵ(ᲇᛶᛷᛵ r40, ᛵᛶᲀᛶ r41, List list, ᛵᲇᛳᲀ r43, ᲈᲁᛶ r44) {
        int i;
        ArrayList arrayList;
        List list2;
        ᲇᛶᛷᛵ r1 = r40;
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = list;
        final byte b = 0;
        ᲈᲀᛳᛷ.ᲈᛶᛱᛳ(3, new ᛷᛲᲁᛶ(this) { // from class: yyds.ᛵᲈᛱᲇ
            public final /* synthetic */ ᲁᛴᛱᛵ ᛲᛲᛸᲈ;

            {
                this.ᛲᛲᛸᲈ = this;
            }

            @Override // yyds.ᛷᛲᲁᛶ
            public final Object ᲈᛵᲇᛶ() {
                byte b2 = b;
                float f = 0.0f;
                Object obj = null;
                int i2 = 1;
                ᲁᛴᛱᛵ r8 = this.ᛲᛲᛸᲈ;
                switch (b2) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        ArrayList arrayList2 = (ArrayList) r8.ᲁᲈᲁᛶ;
                        if (!arrayList2.isEmpty()) {
                            Object obj2 = arrayList2.get(0);
                            float f2 = ((ᛶᛷᲁᛳ) obj2).ᛶᛴᛵᲁ.ᲈᛵᲇᛶ();
                            int i3 = ᛸᲁᛴᛵ.ᛵᛷᛶ(arrayList2);
                            if (1 <= i3) {
                                while (true) {
                                    Object obj3 = arrayList2.get(i2);
                                    float f3 = ((ᛶᛷᲁᛳ) obj3).ᛶᛴᛵᲁ.ᲈᛵᲇᛶ();
                                    if (Float.compare(f2, f3) < 0) {
                                        obj2 = obj3;
                                        f2 = f3;
                                    }
                                    if (i2 != i3) {
                                        i2++;
                                    }
                                }
                            }
                            obj = obj2;
                        }
                        ᛶᛷᲁᛳ r3 = (ᛶᛷᲁᛳ) obj;
                        if (r3 != null) {
                            f = r3.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ();
                        }
                        break;
                    default:
                        ArrayList arrayList3 = (ArrayList) r8.ᲁᲈᲁᛶ;
                        if (!arrayList3.isEmpty()) {
                            Object obj4 = arrayList3.get(0);
                            float f4 = ((ᛶᛷᲁᛳ) obj4).ᛶᛴᛵᲁ.ᛸᛳᛱᛷ.ᲇᛲᛲᛳ();
                            int i4 = ᛸᲁᛴᛵ.ᛵᛷᛶ(arrayList3);
                            if (1 <= i4) {
                                while (true) {
                                    Object obj5 = arrayList3.get(i2);
                                    float f5 = ((ᛶᛷᲁᛳ) obj5).ᛶᛴᛵᲁ.ᛸᛳᛱᛷ.ᲇᛲᛲᛳ();
                                    if (Float.compare(f4, f5) < 0) {
                                        obj4 = obj5;
                                        f4 = f5;
                                    }
                                    if (i2 != i4) {
                                        i2++;
                                    }
                                }
                            }
                            obj = obj4;
                        }
                        ᛶᛷᲁᛳ r4 = (ᛶᛷᲁᛳ) obj;
                        if (r4 != null) {
                            f = r4.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ.ᲇᛲᛲᛳ();
                        }
                        break;
                }
                return Float.valueOf(f);
            }
        });
        final byte b2 = 1;
        ᲈᲀᛳᛷ.ᲈᛶᛱᛳ(3, new ᛷᛲᲁᛶ(this) { // from class: yyds.ᛵᲈᛱᲇ
            public final /* synthetic */ ᲁᛴᛱᛵ ᛲᛲᛸᲈ;

            {
                this.ᛲᛲᛸᲈ = this;
            }

            @Override // yyds.ᛷᛲᲁᛶ
            public final Object ᲈᛵᲇᛶ() {
                byte b3 = b2;
                float f = 0.0f;
                Object obj = null;
                int i2 = 1;
                ᲁᛴᛱᛵ r8 = this.ᛲᛲᛸᲈ;
                switch (b3) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        ArrayList arrayList2 = (ArrayList) r8.ᲁᲈᲁᛶ;
                        if (!arrayList2.isEmpty()) {
                            Object obj2 = arrayList2.get(0);
                            float f2 = ((ᛶᛷᲁᛳ) obj2).ᛶᛴᛵᲁ.ᲈᛵᲇᛶ();
                            int i3 = ᛸᲁᛴᛵ.ᛵᛷᛶ(arrayList2);
                            if (1 <= i3) {
                                while (true) {
                                    Object obj3 = arrayList2.get(i2);
                                    float f3 = ((ᛶᛷᲁᛳ) obj3).ᛶᛴᛵᲁ.ᲈᛵᲇᛶ();
                                    if (Float.compare(f2, f3) < 0) {
                                        obj2 = obj3;
                                        f2 = f3;
                                    }
                                    if (i2 != i3) {
                                        i2++;
                                    }
                                }
                            }
                            obj = obj2;
                        }
                        ᛶᛷᲁᛳ r3 = (ᛶᛷᲁᛳ) obj;
                        if (r3 != null) {
                            f = r3.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ();
                        }
                        break;
                    default:
                        ArrayList arrayList3 = (ArrayList) r8.ᲁᲈᲁᛶ;
                        if (!arrayList3.isEmpty()) {
                            Object obj4 = arrayList3.get(0);
                            float f4 = ((ᛶᛷᲁᛳ) obj4).ᛶᛴᛵᲁ.ᛸᛳᛱᛷ.ᲇᛲᛲᛳ();
                            int i4 = ᛸᲁᛴᛵ.ᛵᛷᛶ(arrayList3);
                            if (1 <= i4) {
                                while (true) {
                                    Object obj5 = arrayList3.get(i2);
                                    float f5 = ((ᛶᛷᲁᛳ) obj5).ᛶᛴᛵᲁ.ᛸᛳᛱᛷ.ᲇᛲᛲᛳ();
                                    if (Float.compare(f4, f5) < 0) {
                                        obj4 = obj5;
                                        f4 = f5;
                                    }
                                    if (i2 != i4) {
                                        i2++;
                                    }
                                }
                            }
                            obj = obj4;
                        }
                        ᛶᛷᲁᛳ r4 = (ᛶᛷᲁᛳ) obj;
                        if (r4 != null) {
                            f = r4.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ.ᲇᛲᛲᛳ();
                        }
                        break;
                }
                return Float.valueOf(f);
            }
        });
        ᛸᛱᛲᛴ r3 = r41.ᲈᛵᲇᛶ;
        int i2 = ᛶᛶᛳᛳ.ᛶᛴᛵᲁ;
        ArrayList arrayList2 = r1.ᛸᛳᛱᛷ;
        String str = r1.ᛲᛲᛸᲈ;
        ᛶᛳᛲᲇ r7 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        List list3 = arrayList2 != null ? ᲈᛴᛱᛵ.ᛲᛶᲀᲀ(arrayList2, new ᲁᛶᛳᲈ((byte) 9)) : r7;
        ArrayList arrayList3 = new ArrayList();
        ᛴᛳᛸᛶ r9 = new ᛴᛳᛸᛶ();
        int size = list3.size();
        int i3 = 0;
        int i4 = 0;
        while (i3 < size) {
            ᛵᛸᛳᛵ r14 = (ᛵᛸᛳᛵ) list3.get(i3);
            ᛸᛱᛲᛴ r15 = r3.ᛶᛴᛵᲁ((ᛸᛱᛲᛴ) r14.ᛶᛴᛵᲁ);
            int i5 = r14.ᲈᛵᲇᛶ;
            int i6 = r14.ᲇᛲᛲᛳ;
            if (i5 > i6) {
                ᛲᛶᲈᛳ.ᛶᛴᛵᲁ("Reversed range is not supported");
            }
            while (i4 < i5) {
                if (r9.isEmpty()) {
                    arrayList3.add(new ᛵᛸᛳᛵ(i4, i5, r3));
                    i4 = i5;
                    break;
                }
                ᛵᛸᛳᛵ r4 = (ᛵᛸᛳᛵ) r9.last();
                list3 = list3;
                int i7 = r4.ᲇᛲᛲᛳ;
                r7 = r7;
                Object obj = r4.ᛶᛴᛵᲁ;
                if (i5 < i7) {
                    arrayList3.add(new ᛵᛸᛳᛵ(i4, i5, obj));
                    i4 = i5;
                } else {
                    int i8 = size;
                    arrayList3.add(new ᛵᛸᛳᛵ(i4, i7, obj));
                    i4 = r4.ᲇᛲᛲᛳ;
                    while (!r9.isEmpty() && i4 == ((ᛵᛸᛳᛵ) r9.last()).ᲇᛲᛲᛳ) {
                        r9.removeLast();
                    }
                    size = i8;
                }
            }
            ᛵᛸᛳᛵ r5 = (ᛵᛸᛳᛵ) (r9.isEmpty() ? null : r9.ᛲᛲᛸᲈ[r9.ᲁᲈᲁᛶ(ᛸᲁᛴᛵ.ᛵᛷᛶ(r9) + r9.ᛴᛱᛲᛵ)]);
            if (r5 != null) {
                int i9 = r5.ᲇᛲᛲᛳ;
                Object obj2 = r5.ᛶᛴᛵᲁ;
                int i10 = r5.ᲈᛵᲇᛶ;
                if (i10 == i5 && i9 == i6) {
                    r9.removeLast();
                    r9.addLast(new ᛵᛸᛳᛵ(i5, i6, ((ᛸᛱᛲᛴ) obj2).ᛶᛴᛵᲁ(r15)));
                } else if (i10 == i9) {
                    arrayList3.add(new ᛵᛸᛳᛵ(i10, i9, obj2));
                    r9.removeLast();
                    r9.addLast(new ᛵᛸᛳᛵ(i5, i6, r15));
                } else {
                    if (i9 < i6) {
                        ᛶᲀᲁᛲ.ᲈᛶᛱᛳ();
                        throw null;
                    }
                    r9.addLast(new ᛵᛸᛳᛵ(i5, i6, ((ᛸᛱᛲᛴ) obj2).ᛶᛴᛵᲁ(r15)));
                }
            } else {
                r9.addLast(new ᛵᛸᛳᛵ(i5, i6, r15));
            }
            i3++;
            list3 = list3;
            r7 = r7;
            size = size;
        }
        ᛶᛳᛲᲇ r17 = r7;
        while (i4 <= str.length() && !r9.isEmpty()) {
            ᛵᛸᛳᛵ r6 = (ᛵᛸᛳᛵ) r9.last();
            Object obj3 = r6.ᛶᛴᛵᲁ;
            int i11 = r6.ᲇᛲᛲᛳ;
            arrayList3.add(new ᛵᛸᛳᛵ(i4, i11, obj3));
            while (!r9.isEmpty() && i11 == ((ᛵᛸᛳᛵ) r9.last()).ᲇᛲᛲᛳ) {
                r9.removeLast();
            }
            i4 = i11;
        }
        if (i4 < str.length()) {
            arrayList3.add(new ᛵᛸᛳᛵ(i4, str.length(), r3));
        }
        if (arrayList3.isEmpty()) {
            i = 0;
            arrayList3.add(new ᛵᛸᛳᛵ(0, 0, r3));
        } else {
            i = 0;
        }
        ArrayList arrayList4 = new ArrayList(arrayList3.size());
        int size2 = arrayList3.size();
        int i12 = i;
        while (i12 < size2) {
            ᛵᛸᛳᛵ r10 = (ᛵᛸᛳᛵ) arrayList3.get(i12);
            int i13 = r10.ᲈᛵᲇᛶ;
            int i14 = r10.ᲇᛲᛲᛳ;
            String strSubstring = i13 != i14 ? str.substring(i13, i14) : "";
            if (i13 == i14 || (list2 = r1.ᛴᛱᛲᛵ) == null) {
                arrayList = null;
            } else if (i13 != 0 || i14 < str.length()) {
                arrayList = new ArrayList(list2.size());
                int size3 = list2.size();
                int i15 = 0;
                while (i15 < size3) {
                    int i16 = size3;
                    ᛵᛸᛳᛵ r2 = (ᛵᛸᛳᛵ) list2.get(i15);
                    int i17 = i15;
                    Object obj4 = r2.ᛶᛴᛵᲁ;
                    int i18 = r2.ᲈᛵᲇᛶ;
                    int i19 = size2;
                    if (!(((ᛴᛵᛲᛶ) obj4) instanceof ᛸᛱᛲᛴ)) {
                        int i20 = r2.ᲇᛲᛲᛳ;
                        if (ᛶᛶᛳᛳ.ᛶᛴᛵᲁ(i13, i14, i18, i20)) {
                            arrayList.add(new ᛵᛸᛳᛵ((ᛴᛵᛲᛶ) r2.ᛶᛴᛵᲁ, ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(i18, i13, i14) - i13, ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(i20, i13, i14) - i13, r2.ᛸᛲᛵᲁ));
                        }
                    }
                    i15 = i17 + 1;
                    size3 = i16;
                    size2 = i19;
                    arrayList3 = arrayList3;
                    i12 = i12;
                }
            } else {
                arrayList = new ArrayList(list2.size());
                int size4 = list2.size();
                int i21 = 0;
                while (i21 < size4) {
                    int i22 = size4;
                    Object obj5 = list2.get(i21);
                    int i23 = i21;
                    if (!(((ᛴᛵᛲᛶ) ((ᛵᛸᛳᛵ) obj5).ᛶᛴᛵᲁ) instanceof ᛸᛱᛲᛴ)) {
                        arrayList.add(obj5);
                    }
                    i21 = i23 + 1;
                    size4 = i22;
                }
            }
            int i24 = size2;
            ArrayList arrayList5 = arrayList3;
            int i25 = i12;
            ᲇᛶᛷᛵ r13 = new ᲇᛶᛷᛵ(strSubstring, arrayList == null ? r17 : arrayList);
            ᛸᛱᛲᛴ r8 = (ᛸᛱᛲᛴ) r10.ᛶᛴᛵᲁ;
            ᛵᛶᲀᛶ r11 = new ᛵᛶᲀᛶ(r41.ᛶᛴᛵᲁ, r3.ᛶᛴᛵᲁ(r8.ᲈᛵᲇᛶ == 0 ? new ᛸᛱᛲᛴ(r8.ᛶᛴᛵᲁ, r3.ᲈᛵᲇᛶ, r8.ᲇᛲᛲᛳ, r8.ᛸᛲᛵᲁ, r8.ᲇᛸᛵᛶ, r8.ᛴᛱᛲᛵ, r8.ᛲᛲᛸᲈ, r8.ᲁᲈᲁᛶ, r8.ᛸᛳᛱᛷ) : r8));
            List list4 = r13.ᛴᛱᛲᛵ;
            List list5 = list4 == null ? r17 : list4;
            List list6 = (List) this.ᛲᛲᛸᲈ;
            ArrayList arrayList6 = new ArrayList(list6.size());
            int size5 = list6.size();
            int i26 = 0;
            while (i26 < size5) {
                ᛵᛸᛳᛵ r12 = (ᛵᛸᛳᛵ) list6.get(i26);
                int i27 = r12.ᲈᛵᲇᛶ;
                int i28 = r12.ᲇᛲᛲᛳ;
                if (ᛶᛶᛳᛳ.ᛶᛴᛵᲁ(i13, i14, i27, i28)) {
                    if (i13 > i27 || i28 > i14) {
                        ᛲᛶᲈᛳ.ᛶᛴᛵᲁ("placeholder can not overlap with paragraph.");
                    }
                    arrayList6.add(new ᛵᛸᛳᛵ(i27 - i13, i28 - i13, r12.ᛶᛴᛵᲁ));
                }
                i26++;
                list6 = list6;
            }
            arrayList4.add(new ᛶᛷᲁᛳ(new ᛴᛶᛳᲈ(strSubstring, r11, list5, arrayList6, r44, r43), i13, i14));
            i12 = i25 + 1;
            r1 = r40;
            str = str;
            size2 = i24;
            arrayList3 = arrayList5;
        }
        this.ᲁᲈᲁᛶ = arrayList4;
    }

    public static ᲁᛴᛱᛵ ᛵᲇᛴᲇ(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new ᲁᛴᛱᛵ(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    public static final void ᛸᛴᲈᛳ() {
        ViewGroup viewGroup;
        TextView textView;
        int color;
        ᛷᛸᛵᛴ r5;
        Window window;
        View decorView;
        ᛶᲀᛳᛲ r0 = new ᛶᲀᛳᛲ();
        Activity topActivity = ActivityStack.getTopActivity();
        IBinder windowToken = (topActivity == null || (window = topActivity.getWindow()) == null || (decorView = window.getDecorView()) == null) ? null : decorView.getWindowToken();
        ᛵᛸᛶᛳ r3 = ᛵᛸᛶᛳ.ᛶᛴᛵᲁ;
        ᲁᛱᲀᲈ r4 = new ᲁᛱᲀᲈ((Object) r0, (Object) windowToken, (byte) 10);
        r3.getClass();
        ᛵᛸᛶᛳ.ᛲᛴᲁᛷ(r4);
        ViewGroup viewGroup2 = (ViewGroup) r0.ᛴᛱᛲᛵ;
        if (viewGroup2 == null) {
            viewGroup2 = null;
        } else {
            ViewGroup viewGroup3 = ᛴᛵᛲᲈ.ᛷᲈᛸᲀ(viewGroup2);
            if (viewGroup3 != null) {
                viewGroup2 = viewGroup3;
            }
        }
        if (viewGroup2 == null || (viewGroup = ᛴᛵᛲᲈ.ᛷᲈᛸᲀ(viewGroup2)) == null || (textView = (TextView) viewGroup.findViewById(1711867403)) == null) {
            return;
        }
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        int i = ᛷᛸᛵᛴ.ᲈᲇᛱᲀ();
        if (!ᛷᛸᛵᛴ.ᲇᛸᛶᲈ()) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        textView.setTextSize(i);
        try {
            color = Color.parseColor(ᛷᛸᛵᛴ.ᛲᛶᲀᲀ());
        } catch (Exception unused) {
            color = -1;
        }
        textView.setTextColor(color);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-379658473836544L);
        if (textView instanceof ᛶᛳᛴᛴ) {
            ᛶᛳᛴᛴ r1 = (ᛶᛳᛴᛴ) textView;
            r5 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
            r5.getClass();
            r1.ᛲᛲᛸᲈ = ᛷᛸᛵᛴ.ᛲᛸᛱᛷ();
            r1.ᲈᛵᲇᛶ();
        } else {
            r5 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
            r5.getClass();
            textView.setAlpha(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(ᛷᛸᛵᛴ.ᛲᛸᛱᛷ(), 0, 100) / 100.0f);
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            int i2 = ᛴᛵᛲᲈ.ᛶᛴᛵᲁ;
            r5.getClass();
            layoutParams2.setMarginStart(ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(ᛷᛸᛵᛴ.ᛷᛵᲈᛱ()));
            layoutParams2.bottomMargin = ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(ᛷᛸᛵᛴ.ᲇᲀᛵᛴ());
            textView.setLayoutParams(layoutParams2);
        }
        r5.getClass();
        textView.setVisibility(ᛷᛸᛵᛴ.ᲇᛸᛶᲈ() ? 0 : 8);
    }

    @Override // yyds.ᛷᛵᲇᛴ
    public final View getRoot() {
        return (LinearLayout) this.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᛸᛴᛶᲀ
    public final void ᛲᛲᛸᲈ() {
        ᲈᛲᛵᛷ r0 = ((ᲀᛷᲈᲁ) this.ᛴᛱᛲᛵ).ᲁᛵᲀᛵ;
        if (r0 != null) {
            r0.ᲈᛶᛱᛳ();
        }
    }

    public final Object ᛲᛴᲁᛷ() {
        long j = ᛳᛲᛵᲁ.ᛸᛲᛵᲁ();
        if (j == ᲈᛶᛳᲁ.ᛶᛴᛵᲁ) {
            return this.ᲁᲈᲁᛶ;
        }
        ᛵᲁᲀᲈ r4 = (ᛵᲁᲀᲈ) ((AtomicReference) this.ᛴᛱᛲᛵ).get();
        int i = r4.ᛶᛴᛵᲁ(j);
        if (i >= 0) {
            return r4.ᲇᛲᛲᛳ[i];
        }
        return null;
    }

    @Override // yyds.ᛸᛴᛶᲀ
    public final void ᛴᛱᛲᛵ(int i, Object obj) {
    }

    public final Drawable ᛵᛷᛶ(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.ᛲᛲᛸᲈ;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : ᛶᛵᲈ.ᲁᛱᲇᛳ((Context) this.ᛴᛱᛲᛵ, resourceId);
    }

    public final void ᛶᛱᛳᛸ(Object obj) {
        long j = ᛳᛲᛵᲁ.ᛸᛲᛵᲁ();
        if (j == ᲈᛶᛳᲁ.ᛶᛴᛵᲁ) {
            this.ᲁᲈᲁᛶ = obj;
            return;
        }
        synchronized (this.ᛲᛲᛸᲈ) {
            ᛵᲁᲀᲈ r3 = (ᛵᲁᲀᲈ) ((AtomicReference) this.ᛴᛱᛲᛵ).get();
            int i = r3.ᛶᛴᛵᲁ(j);
            if (i < 0) {
                ((AtomicReference) this.ᛴᛱᛲᛵ).set(r3.ᲈᛵᲇᛶ(j, obj));
            } else {
                r3.ᲇᛲᛲᛳ[i] = obj;
            }
        }
    }

    @Override // yyds.ᛸᛴᛶᲀ
    public final void ᛶᛲᲁᲀ() {
        ArrayList arrayList = (ArrayList) this.ᛲᛲᛸᲈ;
        this.ᲁᲈᲁᛶ = arrayList.remove(arrayList.size() - 1);
    }

    @Override // yyds.ᛸᛴᛶᲀ
    public final void ᛶᛴᛵᲁ(int i, Object obj) {
        ((ᲀᛷᲈᲁ) this.ᲁᲈᲁᛶ).ᲇᲈᛷᲈ(i, (ᲀᛷᲈᲁ) obj);
    }

    @Override // yyds.ᛲᛲᛱᛶ
    public final void ᛷᲈᛸᲀ(ᛷᛷᲈᛸ r33) {
        int color;
        Context context = (Context) this.ᛲᛲᛸᲈ;
        ᛴᲀᛷᛵ r1 = (ᛴᲀᛷᛵ) this.ᛴᛱᛲᛵ;
        Switch r2 = r1.ᛲᛲᛸᲈ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-324352179965952L);
        View view = r33.ᲇᛲᛲᛳ();
        if (view != null) {
            ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.ᲁᲈᛳᛸ(view);
        }
        Switch r3 = r1.ᛸᛴᲈᛳ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-324382244737024L);
        SeekBar seekBar = r1.ᛵᲇᛴᲇ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-324446669246464L);
        TextView textView = r1.ᲁᛵᛵᛶ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-324532568592384L);
        TextView textView2 = r1.ᛲᛴᲁᛷ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-324596993101824L);
        TextView textView3 = r1.ᲇᲈᛱᛵ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-324687187415040L);
        LinearLayout linearLayout = r1.ᛵᛷᛶ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-324773086760960L);
        View view2 = r1.ᲇᲀᛴᛸ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-324841806237696L);
        TextView textView4 = r1.ᛶᛱᛳᛸ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-324932000550912L);
        SeekBar seekBar2 = r1.ᛸᛳᛶᲁ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-325005014994944L);
        TextView textView5 = r1.ᲇᲈᛷᲈ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-325095209308160L);
        TextView textView6 = r1.ᛸᛳᛱᛷ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-325163928784896L);
        TextView textView7 = r1.ᲀᛵᛵᲁ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-325258418065408L);
        SeekBar seekBar3 = r1.ᲈᛶᛱᛳ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-325348612378624L);
        TextView textView8 = r1.ᛲᲀᛳᛶ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-325464576495616L);
        TextView textView9 = r1.ᛶᛲᲁᲀ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-325559065776128L);
        TextView textView10 = r1.ᲁᛱᲇᛳ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-325679324860416L);
        SeekBar seekBar4 = r1.ᲁᛵᲀᛵ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-325795288977408L);
        TextView textView11 = r1.ᛳᲈᲁᛲ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-325915548061696L);
        TextView textView12 = r1.ᛷᲈᛸᲀ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-326014332309504L);
        TextView textView13 = r1.ᲁᲈᛳᛸ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-326138886361088L);
        Switch r14 = r1.ᲈᛴᛱᲇ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-326259145445376L);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        float f = displayMetrics.widthPixels;
        float f2 = displayMetrics.density;
        int i = (int) (f / f2);
        int i2 = (int) (displayMetrics.heightPixels / f2);
        seekBar3.setMax(i);
        seekBar4.setMax(i2);
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        int i3 = ᛷᛸᛵᛴ.ᲈᲇᛱᲀ();
        final byte b = 0;
        int i4 = ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(ᛷᛸᛵᛴ.ᛲᛸᛱᛷ(), 0, 100);
        int i5 = ᛷᛸᛵᛴ.ᛷᛵᲈᛱ();
        if (i5 <= i) {
            i = i5;
        }
        int i6 = ᛷᛸᛵᛴ.ᲇᲀᛵᛴ();
        if (i6 <= i2) {
            i2 = i6;
        }
        r2.setChecked(ᛷᛸᛵᛴ.ᲇᛸᛵᛶ());
        r3.setChecked(ᛷᛸᛵᛴ.ᲇᛸᛶᲈ());
        seekBar.setProgress(i3);
        textView.setText(i3 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-326392289431552L));
        seekBar2.setProgress(i4);
        textView5.setText(String.valueOf(i4));
        seekBar3.setProgress(i);
        textView8.setText(i + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-326405174333440L));
        seekBar4.setProgress(i2);
        textView11.setText(i2 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-326418059235328L));
        r14.setChecked(((Boolean) ᛷᛸᛵᛴ.ᛶᛱᛸᛲ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[41])).booleanValue());
        String str = ᛷᛸᛵᛴ.ᛲᛶᲀᲀ();
        try {
            color = Color.parseColor(str);
        } catch (Exception unused) {
            color = -1;
        }
        view2.setBackgroundColor(color);
        textView4.setText(str);
        ᛸᛴᲈᛳ();
        textView2.setOnClickListener(new ᛸᛳᛲᲇ(seekBar, (byte) 4));
        textView3.setOnClickListener(new ᛸᛳᛲᲇ(seekBar, (byte) 5));
        textView6.setOnClickListener(new ᛸᛳᛲᲇ(seekBar2, (byte) 6));
        textView7.setOnClickListener(new ᛸᛳᛲᲇ(seekBar2, (byte) 7));
        textView9.setOnClickListener(new ᛸᛳᛲᲇ(seekBar3, (byte) 8));
        textView10.setOnClickListener(new ᛸᛳᛲᲇ(seekBar3, (byte) 9));
        textView12.setOnClickListener(new ᛸᛳᛲᲇ(seekBar4, (byte) 2));
        textView13.setOnClickListener(new ᛸᛳᛲᲇ(seekBar4, (byte) 3));
        r2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: yyds.ᲈᲇᲀᛸ
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                switch (b) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-326461008908288L);
                        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                        ᛷᛸᛵᛴ.ᛱᲈᛷᛸ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[224], Boolean.valueOf(z));
                        break;
                    case 1:
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-326516843483136L);
                        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                        ᛷᛸᛵᛴ.ᲁᛳᛵᲀ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[37], Boolean.valueOf(z));
                        ᲁᛴᛱᛵ.ᛸᛴᲈᛳ();
                        break;
                    default:
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-326649987469312L);
                        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                        ᛷᛸᛵᛴ.ᛶᛱᛸᛲ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[41], Boolean.valueOf(z));
                        ᲁᛴᛱᛵ.ᛸᛴᲈᛳ();
                        break;
                }
            }
        });
        final byte b2 = 1;
        r3.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: yyds.ᲈᲇᲀᛸ
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                switch (b2) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-326461008908288L);
                        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                        ᛷᛸᛵᛴ.ᛱᲈᛷᛸ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[224], Boolean.valueOf(z));
                        break;
                    case 1:
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-326516843483136L);
                        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                        ᛷᛸᛵᛴ.ᲁᛳᛵᲀ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[37], Boolean.valueOf(z));
                        ᲁᛴᛱᛵ.ᛸᛴᲈᛳ();
                        break;
                    default:
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-326649987469312L);
                        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                        ᛷᛸᛵᛴ.ᛶᛱᛸᛲ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[41], Boolean.valueOf(z));
                        ᲁᛴᛱᛵ.ᛸᛴᲈᛳ();
                        break;
                }
            }
        });
        seekBar.setOnSeekBarChangeListener(new ᛶᲈᲇᲀ(textView, b2));
        linearLayout.setOnClickListener(new ᛲᲈᲁᛷ((Object) r33, (Object) context, (Object) view2, (Object) textView4, (byte) 21));
        final byte b3 = 2;
        seekBar2.setOnSeekBarChangeListener(new ᛶᲈᲇᲀ(textView5, b3));
        seekBar3.setOnSeekBarChangeListener(new ᛶᲈᲇᲀ(textView8, (byte) 3));
        seekBar4.setOnSeekBarChangeListener(new ᛶᲈᲇᲀ(textView11, (byte) 4));
        r14.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: yyds.ᲈᲇᲀᛸ
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                switch (b3) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-326461008908288L);
                        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                        ᛷᛸᛵᛴ.ᛱᲈᛷᛸ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[224], Boolean.valueOf(z));
                        break;
                    case 1:
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-326516843483136L);
                        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                        ᛷᛸᛵᛴ.ᲁᛳᛵᲀ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[37], Boolean.valueOf(z));
                        ᲁᛴᛱᛵ.ᛸᛴᲈᛳ();
                        break;
                    default:
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-326649987469312L);
                        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                        ᛷᛸᛵᛴ.ᛶᛱᛸᛲ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[41], Boolean.valueOf(z));
                        ᲁᛴᛱᛵ.ᛸᛴᲈᛳ();
                        break;
                }
            }
        });
        r1.ᲁᲈᲁᛶ.setOnClickListener(new ᛲᛲᛸᲈ(r33, (ᛷᛲᲁᛶ) this.ᲁᲈᲁᛶ, (byte) 28));
    }

    @Override // yyds.ᛸᛴᛶᲀ
    public final Object ᛸᛳᛱᛷ() {
        return this.ᲁᲈᲁᛶ;
    }

    public final Drawable ᛸᛳᛶᲁ(int i) {
        int resourceId;
        Drawable drawable;
        if (!((TypedArray) this.ᛲᛲᛸᲈ).hasValue(i) || (resourceId = ((TypedArray) this.ᛲᛲᛸᲈ).getResourceId(i, 0)) == 0) {
            return null;
        }
        ᛲᲈᛲᲇ r0 = ᛲᲈᛲᲇ.ᛶᛴᛵᲁ();
        Context context = (Context) this.ᛴᛱᛲᛵ;
        synchronized (r0) {
            drawable = r0.ᛶᛴᛵᲁ.ᲇᛸᛵᛶ(context, resourceId, true);
        }
        return drawable;
    }

    @Override // yyds.ᛸᛴᛶᲀ
    public final void ᲀᛵᛵᲁ(int i, int i2) {
        ((ᲀᛷᲈᲁ) this.ᲁᲈᲁᛶ).ᲁᛳᛵᲀ(i, i2);
    }

    public final void ᲁᛱᲇᛳ() {
        ((ArrayList) this.ᛲᛲᛸᲈ).clear();
        this.ᲁᲈᲁᛶ = (ᲀᛷᲈᲁ) this.ᛴᛱᛲᛵ;
        ((ᲀᛷᲈᲁ) this.ᛴᛱᛲᛵ).ᲇᛱᲈᛵ();
    }

    public final Typeface ᲁᛵᲀᛵ(int i, int i2, ᲈᲀᲇᲀ r15) throws Throwable {
        XmlPullParserException xmlPullParserException;
        IOException iOException;
        int resourceId = ((TypedArray) this.ᛲᛲᛸᲈ).getResourceId(i, 0);
        if (resourceId != 0) {
            TypedValue typedValue = (TypedValue) this.ᲁᲈᲁᛶ;
            if (typedValue == null) {
                typedValue = new TypedValue();
                this.ᲁᲈᲁᛶ = typedValue;
            }
            Context context = (Context) this.ᛴᛱᛲᛵ;
            ThreadLocal threadLocal = ᛸᲈᲁᛷ.ᛶᛴᛵᲁ;
            if (!context.isRestricted()) {
                Resources resources = context.getResources();
                resources.getValue(resourceId, typedValue, true);
                CharSequence charSequence = typedValue.string;
                if (charSequence == null) {
                    throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(resourceId) + "\" (" + Integer.toHexString(resourceId) + ") is not a Font: " + typedValue);
                }
                String string = charSequence.toString();
                if (!string.startsWith("res/")) {
                    r15.ᛶᛴᛵᲁ(-3);
                    return null;
                }
                Typeface typeface = (Typeface) ᛲᲁᛸ.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ(ᛲᲁᛸ.ᛸᛲᛵᲁ(resources, resourceId, string, typedValue.assetCookie, i2));
                byte b = 18;
                if (typeface != null) {
                    new Handler(Looper.getMainLooper()).post(new ᲈᲈᲁᲀ(r15, typeface, b));
                    return typeface;
                }
                try {
                    try {
                        if (!string.toLowerCase().endsWith(".xml")) {
                            Typeface typeface2 = ᛲᲁᛸ.ᲇᛲᛲᛳ(resources, resourceId, string, typedValue.assetCookie, i2);
                            if (typeface2 != null) {
                                new Handler(Looper.getMainLooper()).post(new ᲈᲈᲁᲀ(r15, typeface2, b));
                            } else {
                                r15.ᛶᛴᛵᲁ(-3);
                            }
                            return typeface2;
                        }
                        ᲁᲀᛴᛲ r3 = ᛳᛲᛵᲁ.ᛵᲇᛴᲇ(resources.getXml(resourceId), resources);
                        if (r3 != null) {
                            return ᛲᲁᛸ.ᲈᛵᲇᛶ(context, r3, resources, resourceId, string, typedValue.assetCookie, i2, r15, true);
                        }
                        try {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            r15.ᛶᛴᛵᲁ(-3);
                            return null;
                        } catch (IOException e) {
                            iOException = e;
                        } catch (XmlPullParserException e2) {
                            xmlPullParserException = e2;
                            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), xmlPullParserException);
                            r15.ᛶᛴᛵᲁ(-3);
                            return null;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        iOException = e;
                    } catch (XmlPullParserException e4) {
                        e = e4;
                        xmlPullParserException = e;
                        Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), xmlPullParserException);
                        r15.ᛶᛴᛵᲁ(-3);
                        return null;
                    }
                } catch (IOException e5) {
                    e = e5;
                } catch (XmlPullParserException e6) {
                    e = e6;
                }
                iOException = e;
                Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), iOException);
                r15.ᛶᛴᛵᲁ(-3);
                return null;
            }
        }
        return null;
    }

    @Override // yyds.ᛲᛲᛱᛶ
    public final void ᲁᲈᛳᛸ(ᛷᛷᲈᛸ r3) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-326430944137216L);
        View view = r3.ᲇᛲᛲᛳ();
        if (view != null) {
            ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.getClass();
            ᛲᛲᛸᛴ.ᛵᛷᛶ(view);
        }
    }

    @Override // yyds.ᛸᛴᛶᲀ
    public final void ᲁᲈᲁᛶ(int i, int i2, int i3) {
        ((ᲀᛷᲈᲁ) this.ᲁᲈᲁᛶ).ᛵᛸᛵᛴ(i, i2, i3);
    }

    @Override // yyds.ᛸᛴᛶᲀ
    public final void ᲇᛲᛲᛳ() {
        ᛱᛳᛲᛲ rectManager;
        ᲈᛵᛲ r0;
        ᛱᛳᛲᛲ rectManager2;
        ᲀᛷᲈᲁ r7 = (ᲀᛷᲈᲁ) this.ᲁᲈᲁᛶ;
        ᛶᛸᲁᛳ r1 = r7.ᛶᲈᛸ;
        if (!r7.ᲇᛵᲀᛷ()) {
            ᛶᛵᲈᛵ.ᛶᛴᛵᲁ("onReuse is only expected on attached node");
        }
        ᛷᲈᲁᛱ r2 = r7.ᲁᛱᲀᲈ;
        if (r2 != null) {
            r2.ᛴᛱᛲᛵ(false);
        }
        r7.ᛶᛱᛳᛸ = false;
        if (r7.ᛴᛸᲁᛷ) {
            r7.ᛴᛸᲁᛷ = false;
        } else {
            ᲁᛱᛵᲁ r3 = (ᛸᲈᛸᛶ) r7.ᛶᲈᛸ.ᲀᛵᛵᲁ;
            for (ᲁᛱᛵᲁ r4 = r3; r4 != null; r4 = r4.ᲀᛵᛵᲁ) {
                if (r4.ᲁᛵᲀᛵ) {
                    r4.ᛵᛵᛴ();
                }
            }
            for (ᲁᛱᛵᲁ r5 = r3; r5 != null; r5 = r5.ᲀᛵᛵᲁ) {
                if (r5.ᲁᛵᲀᛵ) {
                    r5.ᛶᛱᲇᛶ();
                }
            }
            while (r3 != null) {
                if (r3.ᲁᛵᲀᛵ) {
                    r3.ᛲᛲᛱᲀ();
                }
                r3 = r3.ᲀᛵᛵᲁ;
            }
        }
        int i = r7.ᛲᛲᛸᲈ;
        ᲈᛲᛵᛷ r6 = r7.ᲁᛵᲀᛵ;
        if (r6 != null && (rectManager2 = r6.getRectManager()) != null) {
            rectManager2.ᛲᛲᛸᲈ(r7);
        }
        r7.ᛲᛲᛸᲈ = ᛲᲇᲈᛷ.ᛶᛴᛵᲁ.addAndGet(1);
        ᲈᛲᛵᛷ r8 = r7.ᲁᛵᲀᛵ;
        if (r8 != null) {
            r8.getLayoutNodes().ᛴᛱᛲᛵ(i);
            r8.getLayoutNodes().ᛲᛲᛸᲈ(r7.ᛲᛲᛸᲈ, r7);
        }
        for (ᲁᛱᛵᲁ r9 = (ᲁᛱᛵᲁ) r1.ᛷᲈᛸᲀ; r9 != null; r9 = r9.ᛷᲈᛸᲀ) {
            r9.ᲇᛴᲈᲈ();
        }
        r1.ᲇᛸᛵᛶ();
        if (r1.ᲇᛲᛲᛳ(8)) {
            r7.ᲇᲀᛴᛸ();
        }
        ᲀᛷᲈᲁ.ᛸᛲᲁᲀ(r7);
        ᲈᛲᛵᛷ r10 = r7.ᲁᛵᲀᛵ;
        if (r10 != null && (r0 = r10.ᛶᛱᛸᛲ) != null) {
            ᲈᛲᛵᛷ r11 = r0.ᲁᲈᲁᛶ;
            ᲁᲀᛵᲀ r12 = r0.ᛴᛱᛲᛵ;
            ᲇᲈᲈᲇ r13 = r0.ᲁᲈᛳᛸ;
            if (r13.ᲇᛸᛵᛶ(i)) {
                r12.ᲁᛵᛵᛶ(r11, i, false);
            }
            ᛵᲁᛲᲇ r14 = r7.ᛵᲇᛴᲇ();
            if (r14 != null && r14.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ(ᛲᛵᲁᛷ.ᛵᛷᛶ)) {
                r13.ᛶᛴᛵᲁ(r7.ᛲᛲᛸᲈ);
                r12.ᲁᛵᛵᛶ(r11, r7.ᛲᛲᛸᲈ, true);
            }
        }
        ᲈᛲᛵᛷ r15 = r7.ᲁᛵᲀᛵ;
        if (r15 == null || (rectManager = r15.getRectManager()) == null) {
            return;
        }
        rectManager.ᛴᛱᛲᛵ(r7);
    }

    public final ColorStateList ᲇᲈᛱᛵ(int i) {
        int resourceId;
        ColorStateList colorStateList;
        TypedArray typedArray = (TypedArray) this.ᛲᛲᛸᲈ;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateList = ᛸᲁᛴᛵ.ᛶᛲᲁᲀ((Context) this.ᛴᛱᛲᛵ, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateList;
    }

    public final void ᲇᲈᛷᲈ() {
        ᛴᲀᛶᛷ r0 = (ᛴᲀᛶᛷ) this.ᛴᛱᛲᛵ;
        String str = (String) this.ᛲᛲᛸᲈ;
        List list = (List) r0.ᲀᛵᛵᲁ(str);
        if (list != null) {
            list.remove((ᛷᛲᲁᛶ) this.ᲁᲈᲁᛶ);
            if (list.isEmpty()) {
                return;
            }
            r0.ᲁᲈᛳᛸ(str, list);
        }
    }

    public final void ᲈᛴᛱᲇ() {
        ((TypedArray) this.ᛲᛲᛸᲈ).recycle();
    }

    @Override // yyds.ᛸᛴᛶᲀ
    public final void ᲈᛵᲇᛶ(Object obj) {
        ((ArrayList) this.ᛲᛲᛸᲈ).add(this.ᲁᲈᲁᛶ);
        this.ᲁᲈᲁᛶ = obj;
    }

    public final boolean ᲈᛶᛱᛳ() {
        if (((ᛱᛲᛳ) this.ᛴᛱᛲᛵ).ᛴᛱᛲᛵ != this.ᲁᲈᲁᛶ) {
            return true;
        }
        ᲁᛴᛱᛵ r2 = (ᲁᛴᛱᛵ) this.ᛲᛲᛸᲈ;
        return r2 != null && r2.ᲈᛶᛱᛳ();
    }

    public /* synthetic */ ᲁᛴᛱᛵ(Object obj, Object obj2, Object obj3) {
        this.ᛴᛱᛲᛵ = obj;
        this.ᛲᛲᛸᲈ = obj2;
        this.ᲁᲈᲁᛶ = obj3;
    }

    public ᲁᛴᛱᛵ(ᛳᛱᲈᛴ r3, ᛳᛱᲈᛴ r4) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-685382835900416L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-685421490606080L);
        this.ᛴᛱᛲᛵ = r3;
        this.ᛲᛲᛸᲈ = r4;
        this.ᲁᲈᲁᛶ = new WeakReference(null);
    }

    public ᲁᛴᛱᛵ(ᛱᲇᛴᛱ r3) {
        this.ᛴᛱᛲᛵ = new ᲁᛳᛸᛷ(0);
        this.ᛲᛲᛸᲈ = new ᛲᛷᛷᲈ((byte) 0);
        this.ᲁᲈᲁᛶ = new ᲀᛶᛱᲀ((Object) this, (Object) r3, (byte) 12);
    }

    public ᲁᛴᛱᛵ(byte b) {
        switch (b) {
            case 11:
                this.ᛴᛱᛲᛵ = new WeakHashMap();
                this.ᛲᛲᛸᲈ = new WeakHashMap();
                this.ᲁᲈᲁᛶ = new WeakHashMap();
                break;
            default:
                this.ᛴᛱᛲᛵ = new AtomicReference(ᛳᛲᛵᲁ.ᛴᛱᛲᛵ);
                this.ᛲᛲᛸᲈ = new Object();
                break;
        }
    }

    public ᲁᛴᛱᛵ(LinearLayout linearLayout, Button button, Button button2, EditText editText) {
        this.ᛴᛱᛲᛵ = linearLayout;
        this.ᛲᛲᛸᲈ = button2;
        this.ᲁᲈᲁᛶ = editText;
    }

    public ᲁᛴᛱᛵ(byte[] bArr, byte[] bArr2) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-628259770863616L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-628319900405760L);
        this.ᛴᛱᛲᛵ = bArr;
        this.ᛲᛲᛸᲈ = bArr2;
        this.ᲁᲈᲁᛶ = new AtomicLong(1L);
    }

    public /* synthetic */ ᲁᛴᛱᛵ(Object obj, Object obj2) {
        this.ᛴᛱᛲᛵ = obj;
        this.ᛲᛲᛸᲈ = obj2;
    }

    public ᲁᛴᛱᛵ(Context context, LocationManager locationManager) {
        this.ᲁᲈᲁᛶ = new ᛷᲁᲀᛸ();
        this.ᛴᛱᛲᛵ = context;
        this.ᛲᛲᛸᲈ = locationManager;
    }

    public ᲁᛴᛱᛵ(ᛱᛲᛳ r1, ᲁᛴᛱᛵ r2) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = r1.ᛴᛱᛲᛵ;
    }

    public ᲁᛴᛱᛵ(ᲀᛷᲈᲁ r2) {
        this.ᛴᛱᛲᛵ = r2;
        this.ᛲᛲᛸᲈ = new ArrayList();
        this.ᲁᲈᲁᛶ = r2;
    }
}
