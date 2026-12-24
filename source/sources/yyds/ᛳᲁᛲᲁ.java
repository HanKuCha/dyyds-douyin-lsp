package yyds;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.Layout;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.lang.reflect.Member;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ᛳᲁᛲᲁ {
    public static final ᛶᲀᲇᛶ ᛶᛴᛵᲁ = new ᛶᲀᲇᛶ(29);
    public static final StackTraceElement[] ᲈᛵᲇᛶ = new StackTraceElement[0];
    public static final ᲇᛳᲈᲀ ᲇᛲᛲᛳ = new ᲇᛳᲈᲀ();

    public static ᲈᛸᛸᛵ ᛱᛸᛷᛸ(int i, ᛲᛸᛸᛸ r1, int i2) {
        if ((i2 & 4) != 0) {
            r1 = ᛴᲈᛲᛱ.ᛶᛴᛵᲁ;
        }
        return new ᲈᛸᛸᛵ(i, r1);
    }

    public static final ᛵᛴᛴᲈ ᛲᛲᛸᲈ(ᛱᲇᛸᛶ r2, ᛶᲁᲀᲁ r3) {
        return new ᛵᛴᛴᲈ(r2, (ᛵᲇᛳᲀ) r3.ᲀᛵᛵᲁ(ᛶᛲᲈᲇ.ᲁᲈᲁᛶ));
    }

    public static final Object ᛲᛴᲁᛷ(ᛵᲁᛲᲇ r0, ᲀᛳᛱᲇ r1) {
        Object obj = r0.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(r1);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    public static ᛷᲁᲇᛷ ᛲᲀᛳᛶ(float f, float f2, Object obj, int i) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        if ((i & 2) != 0) {
            f2 = 1500.0f;
        }
        if ((i & 4) != 0) {
            obj = null;
        }
        return new ᛷᲁᲇᛷ(f, f2, obj);
    }

    public static void ᛳᲈᲁᛲ(Context context, ᛳᛵᛳ r18) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-331292847116288L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-331327206854656L);
        ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
        ᲀᲁᲀᲁ r0 = ᛵᛸᛶᛳ.ᲇᲈᛱᛵ(r18);
        String str = r0.ᲈᛵᲇᛶ;
        List list = r0.ᛷᲈᛸᲀ;
        List list2 = r0.ᛸᛳᛱᛷ;
        String str2 = (String) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(list2);
        if (str2 == null && (str2 = (String) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(list)) == null && (str2 = (String) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r0.ᛶᛴᛵᲁ())) == null) {
            str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-331361566593024L);
        }
        String str3 = r18.ᲇᛸᛵᛶ();
        if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str3)) {
            str2 = str3;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(ᲀᛵᛵᲁ(context, 18), 0, ᲀᛵᛵᲁ(context, 18), 0);
        ImageView imageView = new ImageView(context);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(-1, ᲀᛵᛵᲁ(context, 220)));
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setContentDescription(ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str) ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-331365861560320L) : str);
        if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
            com.bumptech.glide.ᛶᛴᛵᲁ.ᲇᛸᛵᛶ(imageView).ᲇᛲᛲᛳ(str2).ᛳᲈᲁᛲ(imageView);
        }
        linearLayout.addView(imageView);
        TextView textView = new TextView(context);
        textView.setTextColor(context.getColor(1711669495));
        textView.setTextSize(13.0f);
        textView.setPadding(0, ᲀᛵᛵᲁ(context, 8), 0, ᲀᛵᛵᲁ(context, 8));
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-331619264630784L));
        String str4 = r0.ᛶᛴᛵᲁ;
        String str5 = r0.ᲇᛸᛵᛶ;
        String str6 = r0.ᛲᛲᛸᲈ;
        String str7 = r0.ᛴᛱᛲᛵ;
        int i = r0.ᛸᛲᛵᲁ;
        int i2 = r0.ᲇᛲᛲᛳ;
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4)) {
            str4 = r18.ᲇᛲᛲᛳ();
        }
        sb.append(str4);
        if (i2 > 0 || i > 0) {
            sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-331636444499968L) + i2 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-331657919336448L) + i);
        }
        if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str7)) {
            sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-331675099205632L).concat(str7));
        }
        if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6)) {
            sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-331705163976704L).concat(str6));
        }
        if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str5)) {
            sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-331735228747776L).concat(str5));
        }
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-331760998551552L) + list2.size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-331791063322624L));
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-331803948224512L) + list.size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-331834012995584L));
        textView.setText(sb.toString());
        linearLayout.addView(textView);
        List list3 = r0.ᛶᛴᛵᲁ();
        String str8 = (String) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(list);
        if (str8 == null) {
            str8 = r0.ᲀᛵᛵᲁ;
            if (!ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str8, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-331387336396800L), false) && !ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str8, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-331421696135168L), false)) {
                str8 = null;
            }
            if (str8 == null && (str8 = (String) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(list2)) == null) {
                String str9 = r0.ᲁᲈᲁᛶ;
                str8 = (ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str9, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-331460350840832L), false) || ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str9, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-331494710579200L), false)) ? str9 : null;
                if (str8 == null) {
                    str8 = (String) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(list3);
                }
            }
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setGravity(16);
        linearLayout2.setOrientation(0);
        TextView textView2 = ᲇᛸᛵᛶ(context, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-331533365284864L));
        TextView textView3 = ᲇᛸᛵᛶ(context, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-331563430055936L));
        linearLayout2.addView(textView2);
        linearLayout2.addView(textView3);
        linearLayout.addView(linearLayout2);
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-331584904892416L);
        }
        AlertDialog alertDialogCreate = builder.setTitle(str).setView(linearLayout).setPositiveButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-331606379728896L), (DialogInterface.OnClickListener) null).create();
        textView2.setOnClickListener(new ᛲᛲᛸᲈ(list3, context, (byte) 11));
        textView3.setOnClickListener(new ᛲᲈᲁᛷ(str8, textView3, context, alertDialogCreate, (byte) 6, false));
        alertDialogCreate.show();
    }

    public static void ᛴᛱᛲᛵ(StringBuilder sb, Object obj, ᲀᛸᲁᛱ r2) {
        if (r2 != null) {
            sb.append((CharSequence) r2.ᲁᲈᲁᛶ(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) obj.toString());
        }
    }

    public static final int ᛵᛷᛶ(int i, int i2) {
        return (i >> i2) & 31;
    }

    public static final Object[] ᛵᲇᛴᲇ(int i, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 2];
        ᲁᲇᲁᲈ.ᛴᛸᲁᛷ(0, i, 6, objArr, objArr2);
        ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i, i + 2, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public static final ᛴᛶᛲᛲ ᛶᛲᲁᲀ(View view) {
        while (view != null) {
            Object tag = view.getTag(1711867431);
            ᛴᛶᛲᛲ r1 = tag instanceof ᛴᛶᛲᛲ ? (ᛴᛶᛲᛲ) tag : null;
            if (r1 != null) {
                return r1;
            }
            Object obj = ᛴᛵᲈᛷ.ᲁᲈᲁᛶ(view);
            view = obj instanceof View ? (View) obj : null;
        }
        return null;
    }

    public static final void ᛶᛴᛵᲁ(final long j, final ᲀᛸᲁᛱ r34, final ᛶᲁᛵᛸ r35, int i, int i2, boolean z, boolean z2, float f, float f2, ᛶᲁᲀᲁ r42, final int i3) {
        final int i4;
        final int i5;
        final boolean z3;
        final boolean z4;
        final float f3;
        final float f4;
        boolean z5;
        ᛶᛴᛶᛵ r6;
        int i6;
        List list;
        List list2;
        final ᛶᛴᛶᛵ r24;
        final ᛶᛴᛶᛵ r23;
        ᛶᛴᛶᛵ r10;
        r42.ᲇᛳᛸᛱ(-1116386358);
        int i7 = i3 | (r42.ᲇᛸᛵᛶ(j) ? 4 : 2) | (r42.ᲁᲈᲁᛶ(r34) ? 32 : 16) | 115043328;
        if (r42.ᛶᛵ(i7 & 1, (38347923 & i7) != 38347922)) {
            Object obj = r42.ᛶᛲᲈᲈ();
            ᛴᛶᛲᲀ r5 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
            if (obj == r5) {
                float[] fArr = {0.1f, 0.35f, 0.7f, 1.0f, 1.0f, 1.0f, 1.0f};
                float[] fArr2 = {1.0f, 1.0f, 1.0f, 0.85f, 0.65f, 0.45f, 0.2f};
                ArrayList arrayList = new ArrayList(7);
                for (int i8 = 0; i8 < 7; i8++) {
                    arrayList.add(new ᲇᲀᛶᛲ(Float.valueOf(fArr[i8]), Float.valueOf(fArr2[i8])));
                }
                z5 = true;
                r42.ᲇᛴᲈᲈ(arrayList);
                obj = arrayList;
            } else {
                z5 = true;
            }
            List list3 = (List) obj;
            Object obj2 = r42.ᛶᛲᲈᲈ();
            Object obj3 = obj2;
            if (obj2 == r5) {
                ArrayList arrayList2 = new ArrayList(7);
                for (int i9 = 0; i9 < 7; i9++) {
                    arrayList2.add(Float.valueOf(1.0f - (i9 / 6.0f)));
                }
                r42.ᲇᛴᲈᲈ(arrayList2);
                obj3 = arrayList2;
            }
            List list4 = (List) obj3;
            Object obj4 = r42.ᛶᛲᲈᲈ();
            if (obj4 == r5) {
                obj4 = new ᛱᛳᛵᛴ(0);
                r42.ᲇᛴᲈᲈ(obj4);
            }
            final ᛱᛳᛵᛴ r21 = (ᛱᛳᛵᛴ) obj4;
            Object obj5 = r42.ᛶᛲᲈᲈ();
            if (obj5 == r5) {
                obj5 = new ᛱᛳᛵᛴ(0);
                r42.ᲇᛴᲈᲈ(obj5);
            }
            final ᛱᛳᛵᛴ r22 = (ᛱᛳᛵᛴ) obj5;
            Object obj6 = r42.ᛶᛲᲈᲈ();
            if (obj6 == r5) {
                obj6 = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(Float.valueOf(ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(ᲀᛷᛳᲇ.ᲇᛲᛲᛳ(j), 0.0f, 1.0f)));
                r42.ᲇᛴᲈᲈ(obj6);
            }
            ᛶᛴᛶᛵ r7 = (ᛶᛴᛶᛵ) obj6;
            Object obj7 = r42.ᛶᛲᲈᲈ();
            if (obj7 == r5) {
                obj7 = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(null);
                r42.ᲇᛴᲈᲈ(obj7);
            }
            final ᛶᛴᛶᛵ r25 = (ᛶᛴᛶᛵ) obj7;
            Object obj8 = r42.ᛶᛲᲈᲈ();
            if (obj8 == r5) {
                obj8 = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(null);
                r42.ᲇᛴᲈᲈ(obj8);
            }
            ᛶᛴᛶᛵ r26 = (ᛶᛴᛶᛵ) obj8;
            Object[] objArr = {new ᲀᛷᛳᲇ(j), 7, 12, Boolean.valueOf(z5)};
            boolean z6 = ((i7 & 14) == 4 ? z5 : false) | r42.ᛸᛲᛵᲁ(13) | r42.ᲁᲈᲁᛶ(list4) | r42.ᲁᲈᲁᛶ(list3);
            Object obj9 = r42.ᛶᛲᲈᲈ();
            if (z6 || obj9 == r5) {
                r6 = r26;
                i6 = 7;
                Object obj10 = new ᛳᛲᲈᛱ(j, 13, list4, list3, r6, r7, r22, r21, null);
                list = list4;
                list2 = list3;
                r21 = r21;
                r42.ᲇᛴᲈᲈ(obj10);
                obj9 = obj10;
            } else {
                list = list4;
                r6 = r26;
                i6 = 7;
                list2 = list3;
            }
            ᛶᲀᲇᲁ r9 = (ᛶᲀᲇᲁ) obj9;
            ᲁᲇᛷᛱ r0 = r42.ᛶᛱᛸᛲ;
            boolean z7 = false;
            for (Object obj11 : Arrays.copyOf(objArr, 4)) {
                z7 |= r42.ᛴᛱᛲᛵ(obj11);
            }
            Object obj12 = r42.ᛶᛲᲈᲈ();
            if (z7 || obj12 == r5) {
                r42.ᲇᛴᲈᲈ(new ᛲᛶᛳᛱ(r0, r9));
            }
            final ᛶᛴᛶᛵ r1 = ᛳᛲᛵᲁ.ᲁᛵᛵᛶ(r34, r42);
            ᲇᛲᲇᛵ r2 = ᲇᲁᛲᲁ.ᛶᛴᛵᲁ;
            ᛵᛲᛷ r3 = ᛱᲁᛵᛷ.ᛶᛴᛵᲁ(new ᲈᛳᛵᛱ(12.0f, new ᛱᛶᲁᛸ((byte) 0)), r42, 6);
            int iHashCode = Long.hashCode(r42.ᛶᛷᛷᛶ);
            ᲁᲁᛶ r8 = r42.ᲁᲈᛳᛸ();
            ᛶᲁᛵᛸ r11 = ᛳᛴᛱᛸ.ᲈᛶᛱᛳ(r42, r35);
            ᛲᲈᲁᲇ.ᲇᛲᛲᛳ.getClass();
            ᛷᛲᲁᛶ r13 = ᛲᛵᛶᲇ.ᲈᛵᲇᛶ;
            r42.ᛷᲇᛲᛷ();
            if (r42.ᛸᛲᲁᲀ) {
                r42.ᛷᲈᛸᲀ(r13);
            } else {
                r42.ᛳᛵᲀᛶ();
            }
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r3, ᛲᛵᛶᲇ.ᲇᛸᛵᛶ, r42);
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r8, ᛲᛵᛶᲇ.ᛸᛲᛵᲁ, r42);
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(Integer.valueOf(iHashCode), ᛲᛵᛶᲇ.ᛴᛱᛲᛵ, r42);
            ᛱᛶᲀᲁ.ᛳᲈᲁᛲ(r42, ᛲᛵᛶᲇ.ᛲᛲᛸᲈ);
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r11, ᛲᛵᛶᲇ.ᲇᛲᛲᛳ, r42);
            r42.ᛷᲀᛸᛶ(1496250473);
            ᛶᲁᛵᛸ r4 = ᲁᛱᛶᛷ.ᛸᛳᛱᛷ(ᛷᛴᛱᲀ.ᲁᛵᲀᛵ(ᛷᛴᛱᲀ.ᛸᛲᛵᲁ, 26.0f), r2);
            ᲀᛷᛳᲇ r12 = (ᲀᛷᛳᲇ) r25.getValue();
            ᛵᲀᲇᲇ.ᛶᛴᛵᲁ(ᲀᛷᛷᛱ.ᛸᛳᛱᛷ(r4, r12 != null ? r12.ᛶᛴᛵᲁ : j), r42, 0);
            r42.ᲇᲈᛱᛵ(false);
            boolean z8 = r42.ᛸᛲᛵᲁ(r21.ᛲᛲᛸᲈ()) | r42.ᛸᛲᛵᲁ(r22.ᛲᛲᛸᲈ());
            Object obj13 = r42.ᛶᛲᲈᲈ();
            if (z8 || obj13 == r5) {
                Object obj14 = new ᲀᛷᛳᲇ(ᛸᛳᛱᛷ(r22.ᛲᛲᛸᲈ(), r21.ᛲᛲᛸᲈ(), list2, list));
                r42.ᲇᛴᲈᲈ(obj14);
                obj13 = obj14;
            }
            final long j2 = ((ᲀᛷᛳᲇ) obj13).ᛶᛴᛵᲁ;
            int i10 = r21.ᛲᛲᛸᲈ();
            int i11 = r22.ᛲᛲᛸᲈ();
            boolean z9 = r42.ᲁᲈᲁᛶ(list2) | r42.ᲁᲈᲁᛶ(list) | r42.ᛴᛱᛲᛵ(r1);
            Object obj15 = r42.ᛶᛲᲈᲈ();
            if (z9 || obj15 == r5) {
                final List list5 = list2;
                final List list6 = list;
                r24 = r6;
                r23 = r7;
                obj15 = new ᛶᲀᲇᲁ() { // from class: yyds.ᲁᛴᲁᛴ
                    @Override // yyds.ᛶᲀᲇᲁ
                    public final Object ᛴᛱᛲᛵ(Object obj16, Object obj17) {
                        int iIntValue = ((Integer) obj16).intValue();
                        int iIntValue2 = ((Integer) obj17).intValue();
                        r21.ᲁᲈᲁᛶ(iIntValue);
                        r22.ᲁᲈᲁᛶ(iIntValue2);
                        long j3 = ᲀᛷᛳᲇ.ᲈᛵᲇᛶ(ᛳᲁᛲᲁ.ᛸᛳᛱᛷ(iIntValue2, iIntValue, list5, list6), ((Number) r23.getValue()).floatValue());
                        ᛸᛶᲀᛳ r14 = ᲈᲀᛳᛷ.ᛱᛸᛷᛸ(j3);
                        r24.setValue(new ᛵᲈᛲᛷ(Float.valueOf(r14.ᛶᛴᛵᲁ), Float.valueOf(r14.ᲈᛵᲇᛶ / 100.0f), Float.valueOf(r14.ᲇᛲᛲᛳ / 100.0f)));
                        r25.setValue(new ᲀᛷᛳᲇ(j3));
                        ((ᲀᛸᲁᛱ) r1.getValue()).ᲁᲈᲁᛶ(new ᲀᛷᛳᲇ(j3));
                        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    }
                };
                r10 = r1;
                r42.ᲇᛴᲈᲈ(obj15);
            } else {
                r10 = r1;
                r24 = r6;
                r23 = r7;
            }
            ᲇᛲᛲᛳ(16.0f, 10.0f, i10, i11, list2, list, (ᛶᲀᲇᲁ) obj15, r42, 28086);
            boolean z10 = r42.ᲇᛸᛵᛶ(j2);
            Object obj16 = r42.ᛶᛲᲈᲈ();
            if (z10 || obj16 == r5) {
                obj16 = ᲈᲀᛳᛷ.ᛱᛸᛷᛸ(j2);
                r42.ᲇᛴᲈᲈ(obj16);
            }
            ᛸᛶᲀᛳ r14 = (ᛸᛶᲀᛳ) obj16;
            float f5 = r14.ᛶᛴᛵᲁ;
            float f6 = r14.ᲈᛵᲇᛶ / 100.0f;
            float f7 = r14.ᲇᛲᛲᛳ / 100.0f;
            float fFloatValue = ((Number) r23.getValue()).floatValue();
            boolean z11 = r42.ᲇᛸᛵᛶ(j2) | r42.ᛴᛱᛲᛵ(r10);
            Object obj17 = r42.ᛶᛲᲈᲈ();
            if (z11 || obj17 == r5) {
                final ᛶᛴᛶᛵ r15 = r23;
                final ᛶᛴᛶᛵ r27 = r10;
                final ᛶᛴᛶᛵ r28 = r24;
                obj17 = new ᲀᛸᲁᛱ() { // from class: yyds.ᛶᛸᛲᛲ
                    @Override // yyds.ᲀᛸᲁᛱ
                    public final Object ᲁᲈᲁᛶ(Object obj18) {
                        Float f8 = (Float) obj18;
                        float fFloatValue2 = f8.floatValue();
                        r15.setValue(f8);
                        long j3 = j2;
                        long j4 = ᲀᛷᛳᲇ.ᲈᛵᲇᛶ(j3, fFloatValue2);
                        ᛸᛶᲀᛳ r16 = ᲈᲀᛳᛷ.ᛱᛸᛷᛸ(j3);
                        r28.setValue(new ᛵᲈᛲᛷ(Float.valueOf(r16.ᛶᛴᛵᲁ), Float.valueOf(r16.ᲈᛵᲇᛶ / 100.0f), Float.valueOf(r16.ᲇᛲᛲᛳ / 100.0f)));
                        r25.setValue(new ᲀᛷᛳᲇ(j4));
                        ((ᲀᛸᲁᛱ) r27.getValue()).ᲁᲈᲁᛶ(new ᲀᛷᛳᲇ(j4));
                        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    }
                };
                r42.ᲇᛴᲈᲈ(obj17);
            }
            ᛳᛱᛶᛸ.ᲇᛲᛲᛳ(f5, f6, f7, fFloatValue, (ᲀᛸᲁᛱ) obj17, 0, r42, 0);
            boolean z12 = z5;
            r42.ᲇᲈᛱᛵ(z12);
            z3 = z12;
            f3 = 16.0f;
            f4 = 10.0f;
            i4 = i6;
            i5 = 12;
            z4 = z3;
        } else {
            r42.ᛶᛱᛸᛲ();
            i4 = i;
            i5 = i2;
            z3 = z;
            z4 = z2;
            f3 = f;
            f4 = f2;
        }
        ᛸᛳᲇᲇ r16 = r42.ᛸᛳᛶᲁ();
        if (r16 != null) {
            r16.ᛸᛲᛵᲁ = new ᛶᲀᲇᲁ(j, r34, r35, i4, i5, z3, z4, f3, f4, i3) { // from class: yyds.ᲀᛷᲈ
                public final /* synthetic */ ᲀᛸᲁᛱ ᛲᛲᛸᲈ;
                public final /* synthetic */ long ᛴᛱᛲᛵ;
                public final /* synthetic */ float ᛶᛲᲁᲀ;
                public final /* synthetic */ boolean ᛷᲈᛸᲀ;
                public final /* synthetic */ byte ᛸᛳᛱᛷ;
                public final /* synthetic */ byte ᲀᛵᛵᲁ;
                public final /* synthetic */ float ᲁᛱᲇᛳ;
                public final /* synthetic */ boolean ᲁᲈᛳᛸ;
                public final /* synthetic */ ᛶᲁᛵᛸ ᲁᲈᲁᛶ;

                @Override // yyds.ᛶᲀᲇᲁ
                public final Object ᛴᛱᛲᛵ(Object obj18, Object obj19) {
                    ((Integer) obj19).getClass();
                    int i12 = ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(385);
                    ᛳᲁᛲᲁ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ, this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, (ᛶᲁᲀᲁ) obj18, i12);
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
            };
        }
    }

    public static final Integer ᛷᲈᛸᲀ(ᲁᛳᲁᛵ r5, ᛸᲈᛸᲀ r6, int i, int i2) {
        Integer num;
        int[] iArr = r5.ᲈᛵᲇᛶ;
        while (true) {
            if (i >= i2) {
                return null;
            }
            int i3 = iArr[(i * 5) + 3] + i;
            if (r5.ᲀᛵᛵᲁ(i) && r5.ᛸᛳᛱᛷ(i) == 206 && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r5.ᲇᲈᛱᛵ(iArr, i), ᛱᛶᛲᛵ.ᲇᛸᛵᛶ)) {
                Object obj = r5.ᲁᲈᲁᛶ(i, 0);
                ᛷᲇᛸᛲ r3 = obj instanceof ᛷᲇᛸᛲ ? (ᛷᲇᛸᛲ) obj : null;
                ᲀᛴᛲᛴ r4 = r3 != null ? r3.ᛶᛴᛵᲁ : null;
                ᛱᛵᲈᛴ r1 = r4 instanceof ᛱᛵᲈᛴ ? (ᛱᛵᲈᛴ) r4 : null;
                if (r1 != null && r1.ᛴᛱᛲᛵ == r6) {
                    return Integer.valueOf(i);
                }
            }
            if (r5.ᛸᛲᛵᲁ(i) && (num = ᛷᲈᛸᲀ(r5, r6, i + 1, i3)) != null) {
                return Integer.valueOf(num.intValue());
            }
            i = i3;
        }
    }

    public static final void ᛸᛲᛵᲁ(final List list, final List list2, final boolean z, ᛶᲁᲀᲁ r20, final int i) {
        int i2;
        Object obj;
        r20.ᲇᛳᛸᛱ(1419453516);
        int i3 = (i & 6) == 0 ? (r20.ᛸᛲᛵᲁ(7) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= r20.ᛸᛲᛵᲁ(12) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= r20.ᛲᛲᛸᲈ(true) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= r20.ᲁᲈᲁᛶ(list) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= r20.ᲁᲈᲁᛶ(list2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= r20.ᛲᛲᛸᲈ(z) ? 131072 : 65536;
        }
        if (r20.ᛶᛵ(i3 & 1, (74899 & i3) != 74898)) {
            int i4 = i3 & 14;
            boolean z2 = (i4 == 4) | ((i3 & 112) == 32) | ((i3 & 896) == 256);
            Object obj2 = r20.ᛶᛲᲈᲈ();
            Object obj3 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
            final int i5 = 13;
            if (z2 || obj2 == obj3) {
                ᲀᛷᛳᲇ[][] r9 = new ᲀᛷᛳᲇ[7][];
                int i6 = 0;
                for (int i7 = 7; i6 < i7; i7 = 7) {
                    ᲀᛷᛳᲇ[] r6 = new ᲀᛷᛳᲇ[13];
                    int i8 = 0;
                    while (i8 < 13) {
                        r6[i8] = new ᲀᛷᛳᲇ(ᛸᛳᛱᛷ(i8, i6, list, list2));
                        i8++;
                        i4 = i4;
                    }
                    r9[i6] = r6;
                    i6++;
                }
                i2 = i4;
                r20.ᲇᛴᲈᲈ(r9);
                obj = r9;
            } else {
                i2 = i4;
                obj = obj2;
            }
            final ᲀᛷᛳᲇ[][] r10 = (ᲀᛷᛳᲇ[][]) obj;
            ᛵᛲᲁᲈ r7 = ᛷᛴᛱᲀ.ᲇᛸᛵᛶ;
            boolean z3 = r20.ᛸᛲᛵᲁ(13) | (i2 == 4) | r20.ᲁᲈᲁᛶ(r10) | ((i3 & 458752) == 131072);
            Object obj4 = r20.ᛶᛲᲈᲈ();
            if (z3 || obj4 == obj3) {
                obj4 = new ᲀᛸᲁᛱ() { // from class: yyds.ᛷᛸᛴᛵ
                    @Override // yyds.ᲀᛸᲁᛱ
                    public final Object ᲁᲈᲁᛶ(Object obj5) {
                        int i9;
                        char c;
                        float fIntBitsToFloat;
                        ᛲᲁᛷᛷ r1 = (ᛲᲁᛷᛷ) obj5;
                        char c2 = ' ';
                        int iIntBitsToFloat = (int) Float.intBitsToFloat((int) (r1.ᛸᛲᛵᲁ() >> 32));
                        long j = 4294967295L;
                        int iIntBitsToFloat2 = (int) Float.intBitsToFloat((int) (r1.ᛸᛲᛵᲁ() & 4294967295L));
                        int i10 = i5;
                        int i11 = i10 + 1;
                        int[] iArr = new int[i11];
                        for (int i12 = 0; i12 < i11; i12++) {
                            iArr[i12] = (i12 * iIntBitsToFloat) / i10;
                        }
                        int[] iArr2 = new int[8];
                        int i13 = 0;
                        while (true) {
                            i9 = 7;
                            if (i13 >= 8) {
                                break;
                            }
                            iArr2[i13] = (i13 * iIntBitsToFloat2) / 7;
                            i13++;
                        }
                        int i14 = 0;
                        while (i14 < i9) {
                            float f = iArr2[i14];
                            int i15 = i14 + 1;
                            float f2 = iArr2[i15] - f;
                            int i16 = 0;
                            while (i16 < i10) {
                                float f3 = iArr[i16];
                                int i17 = i16 + 1;
                                float f4 = iArr[i17];
                                float f5 = f4 - f3;
                                long j2 = r10[i14][i16].ᛶᛴᛵᲁ;
                                if (z) {
                                    c = c2;
                                    fIntBitsToFloat = Float.intBitsToFloat((int) (r1.ᛸᛲᛵᲁ() >> c)) - f4;
                                } else {
                                    c = c2;
                                    fIntBitsToFloat = f3;
                                }
                                ᛲᲁᛷᛷ.ᛵᛷᛶ(r1, j2, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << c) | (((long) Float.floatToRawIntBits(f)) & j), (((long) Float.floatToRawIntBits(f5)) << c) | (((long) Float.floatToRawIntBits(f2)) & j), 0.0f, null, 120);
                                iArr2 = iArr2;
                                i14 = i14;
                                f = f;
                                i16 = i17;
                                i9 = 7;
                                c2 = c;
                                j = j;
                            }
                            i14 = i15;
                        }
                        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    }
                };
                r20.ᲇᛴᲈᲈ(obj4);
            }
            ᲈᛳᛷᛷ.ᛶᛴᛵᲁ(r7, (ᲀᛸᲁᛱ) obj4, r20, 6);
        } else {
            r20.ᛶᛱᛸᛲ();
        }
        ᛸᛳᲇᲇ r3 = r20.ᛸᛳᛶᲁ();
        if (r3 != null) {
            r3.ᛸᛲᛵᲁ = new ᛶᲀᲇᲁ() { // from class: yyds.ᲁᛵᛷᲇ
                @Override // yyds.ᛶᲀᲇᲁ
                public final Object ᛴᛱᛲᛵ(Object obj5, Object obj6) {
                    ((Integer) obj6).getClass();
                    int i9 = ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(i | 1);
                    ᛳᲁᛲᲁ.ᛸᛲᛵᲁ(list, list2, z, (ᛶᲁᲀᲁ) obj5, i9);
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
            };
        }
    }

    public static final long ᛸᛳᛱᛷ(int i, int i2, List list, List list2) {
        ᲇᲀᛶᛲ r5 = (ᲇᲀᛶᛲ) list.get(i2);
        return i == 12 ? ᛸᛶᲀᛳ.ᛶᛴᛵᲁ(new ᛸᛶᲀᛳ(0.0f, 0.0f, ((Number) list2.get(i2)).floatValue() * 100.0f)) : ᛸᛶᲀᛳ.ᛶᛴᛵᲁ(new ᛸᛶᲀᛳ((i * 30.0f) % 360.0f, ((Number) r5.ᛴᛱᛲᛵ).floatValue() * 100.0f, ((Number) r5.ᛲᛲᛸᲈ).floatValue() * 100.0f));
    }

    public static final Object[] ᛸᛳᛶᲁ(Object[] objArr, int i, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        ᲁᲇᲁᲈ.ᛴᛸᲁᛷ(0, i, 6, objArr, objArr2);
        ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i + 2, i, objArr.length, objArr, objArr2);
        objArr2[i] = obj;
        objArr2[i + 1] = obj2;
        return objArr2;
    }

    public static final Object[] ᛸᛴᲈᛳ(int i, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 1];
        ᲁᲇᲁᲈ.ᛴᛸᲁᛷ(0, i, 6, objArr, objArr2);
        ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i, i + 1, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public static int ᲀᛵᛵᲁ(Context context, int i) {
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static final int ᲁᛱᲇᛳ(Layout layout, int i, boolean z) {
        if (i <= 0) {
            return 0;
        }
        if (i >= layout.getText().length()) {
            return layout.getLineCount() - 1;
        }
        int lineForOffset = layout.getLineForOffset(i);
        int lineStart = layout.getLineStart(lineForOffset);
        int lineEnd = layout.getLineEnd(lineForOffset);
        if (lineStart != i) {
            return (lineEnd != i || z) ? lineForOffset : lineForOffset + 1;
        }
        return z ? lineForOffset - 1 : lineForOffset;
    }

    public static ᛸᲀᲈᛷ ᲁᛵᛵᛶ(int i, ᛳᛶᛲ r7) {
        return new ᛸᲀᲈᛷ(new ᛳᲀᲈᛳ(i), r7, ᛶᛴᛵᲁ, (byte) 18, false);
    }

    public static boolean ᲁᛵᲀᛵ(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:107:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:124:0x02f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x03b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0204  */
    /* JADX WARN: Code duplicated, block: B:50:0x021c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0228  */
    /* JADX WARN: Code duplicated, block: B:53:0x022b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0231  */
    /* JADX WARN: Code duplicated, block: B:58:0x0235  */
    /* JADX WARN: Code duplicated, block: B:60:0x023a  */
    /* JADX WARN: Code duplicated, block: B:62:0x024c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0257  */
    /* JADX WARN: Code duplicated, block: B:64:0x0262  */
    /* JADX WARN: Code duplicated, block: B:66:0x0268  */
    /* JADX WARN: Code duplicated, block: B:68:0x0278  */
    /* JADX WARN: Code duplicated, block: B:70:0x0285  */
    /* JADX WARN: Code duplicated, block: B:71:0x0291  */
    /* JADX WARN: Code duplicated, block: B:73:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:74:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:77:0x02be  */
    /* JADX WARN: Code duplicated, block: B:79:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:80:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:83:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:85:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:87:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:92:0x0311  */
    /* JADX WARN: Code duplicated, block: B:94:0x0319  */
    /* JADX WARN: Code duplicated, block: B:96:0x031d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0334  */
    public static ᛷᛷᲇᛵ ᲁᲈᛳᛸ(double d, double d2, double d3) {
        int i;
        int i2;
        int i3;
        double d4;
        double d5;
        int i4;
        double[] dArr;
        double[] dArr2;
        double d6;
        double[] dArr3;
        double d7;
        double d8;
        boolean z;
        int i5;
        int i6;
        double[] dArr4;
        double d9;
        double[] dArr5;
        int i7;
        double d10;
        double d11;
        int iCeil;
        double dFloor;
        int i8;
        int i9;
        int iFloor;
        double[] dArr6;
        double d12;
        double d13;
        double d14;
        double d15;
        double d16;
        double d17;
        double d18;
        double d19;
        double d20;
        double[] dArr7;
        double[] dArr8;
        double d21;
        double d22;
        double d23;
        double d24;
        double d25;
        double[] dArr9 = ᲁᛲᲇᛳ.ᲇᛸᛵᛶ;
        double d26 = d % 360.0d;
        if (d26 < 0.0d) {
            d26 += 360.0d;
        }
        if (d2 >= 1.0E-4d && d3 >= 1.0E-4d && d3 <= 99.9999d) {
            double d27 = (d26 / 180.0d) * 3.141592653589793d;
            double d28 = (d3 + 16.0d) / 116.0d;
            double d29 = d28 * d28 * d28;
            if (d29 <= 0.008856451679035631d) {
                d29 = ((116.0d * d28) - 16.0d) / 903.2962962962963d;
            }
            double d30 = d29 * 100.0d;
            double dSqrt = Math.sqrt(d30) * 11.0d;
            ᛷᛳᛲᛱ r8 = ᛷᛳᛲᛱ.ᲀᛵᛵᲁ;
            double dPow = 1.0d / Math.pow(1.64d - Math.pow(0.29d, r8.ᛶᛴᛵᲁ), 0.73d);
            double dCos = (Math.cos(d27 + 2.0d) + 3.8d) * 0.25d * 3846.153846153846d * r8.ᛴᛱᛲᛵ * r8.ᛸᛲᛵᲁ;
            double dSin = Math.sin(d27);
            double dCos2 = Math.cos(d27);
            int i10 = 0;
            while (true) {
                int i11 = 8;
                if (i10 < 5) {
                    d5 = d30;
                    double d31 = dSqrt / 100.0d;
                    dArr = dArr9;
                    double d32 = dPow;
                    double dPow2 = Math.pow(((d2 == 0.0d || dSqrt == 0.0d) ? 0.0d : d2 / Math.sqrt(d31)) * dPow, 1.1111111111111112d);
                    d4 = d27;
                    double dPow3 = (Math.pow(d31, (1.0d / r8.ᲇᛸᛵᛶ) / r8.ᛸᛳᛱᛷ) * r8.ᲈᛵᲇᛶ) / r8.ᲇᛲᛲᛳ;
                    double d33 = (((0.305d + dPow3) * 23.0d) * dPow2) / (((108.0d * dPow2) * dSin) + (((11.0d * dPow2) * dCos2) + (23.0d * dCos)));
                    double d34 = d33 * dCos2;
                    double d35 = d33 * dSin;
                    double d36 = dPow3 * 460.0d;
                    i4 = 1;
                    double[] dArr10 = ᛸᛴᛷᛷ.ᛲᛴᲁᛷ(new double[]{ᲁᛲᲇᛳ.ᛸᛳᛶᲁ(((288.0d * d35) + ((451.0d * d34) + d36)) / 1403.0d), ᲁᛲᲇᛳ.ᛸᛳᛶᲁ(((d36 - (891.0d * d34)) - (261.0d * d35)) / 1403.0d), ᲁᛲᲇᛳ.ᛸᛳᛶᲁ(((d36 - (d34 * 220.0d)) - (d35 * 6300.0d)) / 1403.0d)}, ᲁᛲᲇᛳ.ᛸᛲᛵᲁ);
                    double d37 = dArr10[0];
                    if (d37 >= 0.0d) {
                        double d38 = dArr10[1];
                        if (d38 >= 0.0d) {
                            double d39 = dArr10[2];
                            if (d39 >= 0.0d) {
                                double d40 = (dArr[2] * d39) + (dArr[1] * d38) + (dArr[0] * d37);
                                if (d40 > 0.0d) {
                                    if (i10 != 4) {
                                        double d41 = d40 - d5;
                                        if (Math.abs(d41) >= 0.002d) {
                                            dSqrt -= (d41 * dSqrt) / (d40 * 2.0d);
                                            i10++;
                                            dArr9 = dArr;
                                            d30 = d5;
                                            dPow = d32;
                                            d27 = d4;
                                        }
                                    }
                                    double d42 = dArr10[0];
                                    if (d42 <= 100.01d && dArr10[1] <= 100.01d && dArr10[2] <= 100.01d) {
                                        i3 = ((ᛳᛴᛱᛸ.ᛲᛲᛸᲈ(d42) & 255) << 16) | (-16777216) | ((ᛳᛴᛱᛸ.ᛲᛲᛸᲈ(dArr10[1]) & 255) << 8) | (ᛳᛴᛱᛸ.ᛲᛲᛸᲈ(dArr10[2]) & 255);
                                    }
                                    if (i3 == 0) {
                                        dArr2 = new double[3];
                                        d6 = -1.0d;
                                        dArr2[0] = -1.0d;
                                        dArr2[i4] = -1.0d;
                                        dArr2[2] = -1.0d;
                                        dArr3 = dArr2;
                                        d7 = 0.0d;
                                        d8 = 0.0d;
                                        z = false;
                                        i5 = 0;
                                        i6 = i4;
                                        while (i5 < 12) {
                                            d14 = dArr[0];
                                            d15 = dArr[i4];
                                            d16 = dArr[2];
                                            if (i5 % 4 <= i4) {
                                                d17 = 0.0d;
                                            } else {
                                                d17 = 100.0d;
                                            }
                                            if (i5 % 2 == 0) {
                                                d18 = 0.0d;
                                            } else {
                                                d18 = 100.0d;
                                            }
                                            if (i5 < 4) {
                                                d25 = ((d5 - (d15 * d17)) - (d16 * d18)) / d14;
                                                d19 = d6;
                                                if (ᲁᛲᲇᛳ.ᲁᛵᲀᛵ(d25)) {
                                                    dArr7 = new double[]{d25, d17, d18};
                                                } else {
                                                    dArr7 = new double[]{d19, d19, d19};
                                                }
                                            } else {
                                                d19 = d6;
                                                if (i5 < i11) {
                                                    d21 = ((d5 - (d14 * d18)) - (d16 * d17)) / d15;
                                                    if (ᲁᛲᲇᛳ.ᲁᛵᲀᛵ(d21)) {
                                                        dArr8 = new double[]{d18, d21, d17};
                                                        dArr7 = dArr8;
                                                    } else {
                                                        dArr7 = new double[]{d19, d19, d19};
                                                    }
                                                } else {
                                                    d20 = ((d5 - (d14 * d17)) - (d15 * d18)) / d16;
                                                    if (ᲁᛲᲇᛳ.ᲁᛵᲀᛵ(d20)) {
                                                        dArr8 = new double[]{d17, d18, d20};
                                                        dArr7 = dArr8;
                                                    } else {
                                                        dArr7 = new double[]{d19, d19, d19};
                                                    }
                                                }
                                            }
                                            if (dArr7[0] >= 0.0d) {
                                                d22 = ᲁᛲᲇᛳ.ᛵᛷᛶ(dArr7);
                                                if (!z) {
                                                    dArr2 = dArr7;
                                                    dArr3 = dArr2;
                                                    d7 = d22;
                                                    d8 = d7;
                                                    z = true;
                                                } else if (i6 == 0 || ᲁᛲᲇᛳ.ᲈᛵᲇᛶ(d7, d22, d8)) {
                                                    d23 = d7;
                                                    d24 = d4;
                                                    d7 = d23;
                                                    d4 = d24;
                                                    if (ᲁᛲᲇᛳ.ᲈᛵᲇᛶ(d23, d24, d22)) {
                                                        dArr3 = dArr7;
                                                        d8 = d22;
                                                    } else {
                                                        dArr2 = dArr7;
                                                        d7 = d22;
                                                    }
                                                    i6 = 0;
                                                }
                                            }
                                            i5++;
                                            d6 = d19;
                                            i11 = 8;
                                            i4 = 1;
                                        }
                                        double[][] dArr11 = {dArr2, dArr3};
                                        dArr4 = dArr11[0];
                                        d9 = ᲁᛲᲇᛳ.ᛵᛷᛶ(dArr4);
                                        dArr5 = dArr11[1];
                                        for (i7 = 0; i7 < 3; i7++) {
                                            d10 = dArr4[i7];
                                            d11 = dArr5[i7];
                                            if (d10 == d11) {
                                                if (d10 < d11) {
                                                    iCeil = (int) Math.floor(ᲁᛲᲇᛳ.ᲀᲈᛳᲁ(d10) - 0.5d);
                                                    dFloor = Math.ceil(ᲁᛲᲇᛳ.ᲀᲈᛳᲁ(dArr5[i7]) - 0.5d);
                                                } else {
                                                    iCeil = (int) Math.ceil(ᲁᛲᲇᛳ.ᲀᲈᛳᲁ(d10) - 0.5d);
                                                    dFloor = Math.floor(ᲁᛲᲇᛳ.ᲀᲈᛳᲁ(dArr5[i7]) - 0.5d);
                                                }
                                                i8 = (int) dFloor;
                                                for (i9 = 0; i9 < 8 && Math.abs(i8 - iCeil) > 1; i9++) {
                                                    iFloor = (int) Math.floor(((double) (iCeil + i8)) / 2.0d);
                                                    double d43 = ᲁᛲᲇᛳ.ᛴᛱᛲᛵ[iFloor];
                                                    double d44 = dArr4[i7];
                                                    double d45 = (d43 - d44) / (dArr5[i7] - d44);
                                                    double d46 = dArr4[0];
                                                    double d47 = ((dArr5[0] - d46) * d45) + d46;
                                                    double d48 = dArr4[1];
                                                    double d49 = ((dArr5[1] - d48) * d45) + d48;
                                                    double d50 = dArr4[2];
                                                    dArr6 = new double[]{d47, d49, ((dArr5[2] - d50) * d45) + d50};
                                                    d12 = ᲁᛲᲇᛳ.ᛵᛷᛶ(dArr6);
                                                    d13 = d9;
                                                    if (ᲁᛲᲇᛳ.ᲈᛵᲇᛶ(d13, d4, d12)) {
                                                        i8 = iFloor;
                                                        dArr5 = dArr6;
                                                        d9 = d13;
                                                    } else {
                                                        iCeil = iFloor;
                                                        dArr4 = dArr6;
                                                        d9 = d12;
                                                    }
                                                }
                                                d9 = d9;
                                            }
                                        }
                                        double[] dArr12 = {(dArr4[0] + dArr5[0]) / 2.0d, (dArr4[1] + dArr5[1]) / 2.0d, (dArr4[2] + dArr5[2]) / 2.0d};
                                        i2 = ((ᛳᛴᛱᛸ.ᛲᛲᛸᲈ(dArr12[0]) & 255) << 16) | (-16777216) | ((ᛳᛴᛱᛸ.ᛲᛲᛸᲈ(dArr12[1]) & 255) << 8);
                                        i = ᛳᛴᛱᛸ.ᛲᛲᛸᲈ(dArr12[2]) & 255;
                                    }
                                    return new ᛷᛷᲇᛵ(i3);
                                }
                            }
                        }
                    }
                } else {
                    d4 = d27;
                    d5 = d30;
                    i4 = 1;
                    dArr = dArr9;
                }
                i3 = 0;
                if (i3 == 0) {
                    dArr2 = new double[3];
                    d6 = -1.0d;
                    dArr2[0] = -1.0d;
                    dArr2[i4] = -1.0d;
                    dArr2[2] = -1.0d;
                    dArr3 = dArr2;
                    d7 = 0.0d;
                    d8 = 0.0d;
                    z = false;
                    i5 = 0;
                    i6 = i4;
                    while (i5 < 12) {
                        d14 = dArr[0];
                        d15 = dArr[i4];
                        d16 = dArr[2];
                        if (i5 % 4 <= i4) {
                            d17 = 0.0d;
                        } else {
                            d17 = 100.0d;
                        }
                        if (i5 % 2 == 0) {
                            d18 = 0.0d;
                        } else {
                            d18 = 100.0d;
                        }
                        if (i5 < 4) {
                            d25 = ((d5 - (d15 * d17)) - (d16 * d18)) / d14;
                            d19 = d6;
                            if (ᲁᛲᲇᛳ.ᲁᛵᲀᛵ(d25)) {
                                dArr7 = new double[]{d25, d17, d18};
                            } else {
                                dArr7 = new double[]{d19, d19, d19};
                            }
                        } else {
                            d19 = d6;
                            if (i5 < i11) {
                                d21 = ((d5 - (d14 * d18)) - (d16 * d17)) / d15;
                                if (ᲁᛲᲇᛳ.ᲁᛵᲀᛵ(d21)) {
                                    dArr8 = new double[]{d18, d21, d17};
                                    dArr7 = dArr8;
                                } else {
                                    dArr7 = new double[]{d19, d19, d19};
                                }
                            } else {
                                d20 = ((d5 - (d14 * d17)) - (d15 * d18)) / d16;
                                if (ᲁᛲᲇᛳ.ᲁᛵᲀᛵ(d20)) {
                                    dArr8 = new double[]{d17, d18, d20};
                                    dArr7 = dArr8;
                                } else {
                                    dArr7 = new double[]{d19, d19, d19};
                                }
                            }
                        }
                        if (dArr7[0] >= 0.0d) {
                            d22 = ᲁᛲᲇᛳ.ᛵᛷᛶ(dArr7);
                            if (!z) {
                                dArr2 = dArr7;
                                dArr3 = dArr2;
                                d7 = d22;
                                d8 = d7;
                                z = true;
                            } else if (i6 == 0) {
                                d23 = d7;
                                d24 = d4;
                                d7 = d23;
                                d4 = d24;
                                if (ᲁᛲᲇᛳ.ᲈᛵᲇᛶ(d23, d24, d22)) {
                                    dArr3 = dArr7;
                                    d8 = d22;
                                } else {
                                    dArr2 = dArr7;
                                    d7 = d22;
                                }
                                i6 = 0;
                            } else {
                                d23 = d7;
                                d24 = d4;
                                d7 = d23;
                                d4 = d24;
                                if (ᲁᛲᲇᛳ.ᲈᛵᲇᛶ(d23, d24, d22)) {
                                    dArr3 = dArr7;
                                    d8 = d22;
                                } else {
                                    dArr2 = dArr7;
                                    d7 = d22;
                                }
                                i6 = 0;
                            }
                        }
                        i5++;
                        d6 = d19;
                        i11 = 8;
                        i4 = 1;
                    }
                    double[][] dArr13 = {dArr2, dArr3};
                    dArr4 = dArr13[0];
                    d9 = ᲁᛲᲇᛳ.ᛵᛷᛶ(dArr4);
                    dArr5 = dArr13[1];
                    while (i7 < 3) {
                        d10 = dArr4[i7];
                        d11 = dArr5[i7];
                        if (d10 == d11) {
                            if (d10 < d11) {
                                iCeil = (int) Math.floor(ᲁᛲᲇᛳ.ᲀᲈᛳᲁ(d10) - 0.5d);
                                dFloor = Math.ceil(ᲁᛲᲇᛳ.ᲀᲈᛳᲁ(dArr5[i7]) - 0.5d);
                            } else {
                                iCeil = (int) Math.ceil(ᲁᛲᲇᛳ.ᲀᲈᛳᲁ(d10) - 0.5d);
                                dFloor = Math.floor(ᲁᛲᲇᛳ.ᲀᲈᛳᲁ(dArr5[i7]) - 0.5d);
                            }
                            i8 = (int) dFloor;
                            while (i9 < 8) {
                                iFloor = (int) Math.floor(((double) (iCeil + i8)) / 2.0d);
                                double d410 = ᲁᛲᲇᛳ.ᛴᛱᛲᛵ[iFloor];
                                double d411 = dArr4[i7];
                                double d412 = (d410 - d411) / (dArr5[i7] - d411);
                                double d413 = dArr4[0];
                                double d414 = ((dArr5[0] - d413) * d412) + d413;
                                double d415 = dArr4[1];
                                double d416 = ((dArr5[1] - d415) * d412) + d415;
                                double d51 = dArr4[2];
                                dArr6 = new double[]{d414, d416, ((dArr5[2] - d51) * d412) + d51};
                                d12 = ᲁᛲᲇᛳ.ᛵᛷᛶ(dArr6);
                                d13 = d9;
                                if (ᲁᛲᲇᛳ.ᲈᛵᲇᛶ(d13, d4, d12)) {
                                    i8 = iFloor;
                                    dArr5 = dArr6;
                                    d9 = d13;
                                } else {
                                    iCeil = iFloor;
                                    dArr4 = dArr6;
                                    d9 = d12;
                                }
                            }
                            d9 = d9;
                        }
                    }
                    double[] dArr14 = {(dArr4[0] + dArr5[0]) / 2.0d, (dArr4[1] + dArr5[1]) / 2.0d, (dArr4[2] + dArr5[2]) / 2.0d};
                    i2 = ((ᛳᛴᛱᛸ.ᛲᛲᛸᲈ(dArr14[0]) & 255) << 16) | (-16777216) | ((ᛳᛴᛱᛸ.ᛲᛲᛸᲈ(dArr14[1]) & 255) << 8);
                    i = ᛳᛴᛱᛸ.ᛲᛲᛸᲈ(dArr14[2]) & 255;
                }
                return new ᛷᛷᲇᛵ(i3);
            }
        }
        i = ᛳᛴᛱᛸ.ᛲᛲᛸᲈ(ᛳᛴᛱᛸ.ᛶᛲᲈᲈ(d3)) & 255;
        i2 = (i << 16) | (-16777216) | (i << 8);
        i3 = i2 | i;
        return new ᛷᛷᲇᛵ(i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [yyds.ᛲᛴᛵᲀ, yyds.ᛵᛲᛶᲈ] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [yyds.ᛷᛳᲁᛵ] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Integer] */
    public static final List ᲁᲈᲁᛶ(ᛱᛵᲇᛱ r5, Integer num, int i, Integer num2) {
        int iIntValue;
        int i2;
        ᛸᛱᛴᛸ r1;
        if (r5.ᲈᛴᛱᲇ || r5.ᛲᛴᲁᛷ() == 0) {
            return ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        }
        ?? r0 = new ᛵᛲᛶᲈ(r5);
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = r5.ᛸᛴᲈᛳ;
            if (iIntValue < 0) {
                iIntValue = r5.ᛱᛸᛷᛸ(r5.ᲈᛵᲇᛶ, i);
            }
        }
        if (num == 0) {
            int i3 = r5.ᛸᛳᛱᛷ - r5.ᲇᛱᲈᛵ(r5.ᲈᛵᲇᛶ, r5.ᛵᛷᛶ(i));
            ᛱᛲᛱᲀ r2 = r5.ᲁᛵᲀᛵ;
            num = Integer.valueOf(i3 + ((r2 == null || (r1 = (ᛸᛱᛴᛸ) r2.ᲈᛵᲇᛶ(i)) == null) ? 0 : r1.ᲈᛵᲇᛶ));
        }
        int i4 = r5.ᛵᛷᛶ(i) * 5;
        int[] iArr = r5.ᲈᛵᲇᛶ;
        if (i4 < iArr.length) {
            i2 = r5.ᛸᛳᛶᲁ(i);
        } else {
            int i5 = iIntValue >= 0 ? r5.ᛱᛸᛷᛸ(iArr, iIntValue) : iIntValue;
            i2 = r5.ᛸᛳᛶᲁ(iIntValue);
            int i6 = iIntValue;
            iIntValue = i5;
            i = i6;
        }
        while (i >= 0) {
            r0.ᛲᛲᛸᲈ(i2, (r5.ᲈᛵᲇᛶ[(r5.ᛵᛷᛶ(i) * 5) + 1] & 536870912) != 0 ? r5.ᲁᛵᲀᛵ(i) : ᛷᲈᲀᛵ.ᛶᛴᛵᲁ, r5.ᲁᛳᛵᲀ(i), num);
            num = r5.ᲈᛵᲇᛶ(i);
            if (iIntValue >= 0) {
                int i7 = r5.ᛱᛸᛷᛸ(r5.ᲈᛵᲇᛶ, iIntValue);
                i2 = r5.ᛸᛳᛶᲁ(iIntValue);
                int i8 = iIntValue;
                iIntValue = i7;
                i = i8;
            } else {
                i = iIntValue;
            }
        }
        return (ArrayList) r0.ᛴᛱᛲᛵ;
    }

    public static final void ᲇᛲᛲᛳ(final float f, final float f2, final int i, final int i2, final List list, final List list2, ᛶᲀᲇᲁ r32, ᛶᲁᲀᲁ r33, final int i3) {
        ᛶᲀᲇᲁ r11;
        r33.ᲇᛳᛸᛱ(-1630399722);
        int i4 = (i3 & 6) == 0 ? (r33.ᛸᛲᛵᲁ(7) ? 4 : 2) | i3 : i3;
        if ((i3 & 48) == 0) {
            i4 |= r33.ᛸᛲᛵᲁ(12) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= r33.ᛲᛲᛸᲈ(true) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= r33.ᲇᛲᛲᛳ(f) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= r33.ᲇᛲᛲᛳ(f2) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= r33.ᛸᛲᛵᲁ(i) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i4 |= r33.ᛸᛲᛵᲁ(i2) ? 1048576 : 524288;
        }
        if ((12582912 & i3) == 0) {
            i4 |= r33.ᲁᲈᲁᛶ(list) ? 8388608 : 4194304;
        }
        if ((100663296 & i3) == 0) {
            i4 |= r33.ᲁᲈᲁᛶ(list2) ? 67108864 : 33554432;
        }
        if ((805306368 & i3) == 0) {
            r11 = r32;
            i4 |= r33.ᲁᲈᲁᛶ(r11) ? 536870912 : 268435456;
        } else {
            r11 = r32;
        }
        if (r33.ᛶᛵ(i4 & 1, (306783379 & i4) != 306783378)) {
            ᛶᛴᛶᛵ r9 = ᛳᛲᛵᲁ.ᲁᛵᛵᛶ(r32, r33);
            ᲇᛲᲇᛵ r15 = ᲇᲁᛲᲁ.ᛶᛴᛵᲁ;
            ᛷᛲᛲ r16 = new ᛷᛲᛲ(f);
            ᲇᛲᲇᛵ r13 = new ᲇᛲᲇᛵ(r16, r16, r16, r16);
            boolean z = ((ᲀᲈᲈᲁ) r33.ᲀᛵᛵᲁ(ᛶᛲᲈᲇ.ᲁᛱᲇᛳ)) == ᲀᲈᲈᲁ.ᛲᛲᛸᲈ;
            Object obj = r33.ᛶᛲᲈᲈ();
            Object obj2 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
            if (obj == obj2) {
                obj = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(new ᛸᲇᛵᛶ(0L));
                r33.ᲇᛴᲈᲈ(obj);
            }
            ᛶᛴᛶᛵ r17 = (ᛶᛴᛶᛵ) obj;
            ᲇᛲᲁᛸ r12 = ᲇᛲᲁᛸ.ᛶᛴᛵᲁ;
            ᛶᲁᛵᛸ r14 = ᲁᛱᛶᛷ.ᛸᛳᛱᛷ(r12, r13);
            Object obj3 = r33.ᛶᛲᲈᲈ();
            if (obj3 == obj2) {
                obj3 = new ᛶᛵᲀᛳ(r17, (byte) 0);
                r33.ᲇᛴᲈᲈ(obj3);
            }
            ᛶᲁᛵᛸ r1 = ᲀᛷᛷᛱ.ᛱᛸᛷᛸ(r14, (ᲀᛸᲁᛱ) obj3);
            Object[] objArr = {7, 12, Boolean.TRUE, Boolean.valueOf(z)};
            boolean z2 = ((i4 & 14) == 4) | r33.ᛸᛲᛵᲁ(13) | r33.ᛲᛲᛸᲈ(z) | r33.ᛴᛱᛲᛵ(r9);
            Object obj4 = r33.ᛶᛲᲈᲈ();
            if (z2 || obj4 == obj2) {
                obj4 = new ᲁᛸᲈᛳ(13, z, r9, r17);
                r33.ᲇᛴᲈᲈ(obj4);
            }
            ᛵᛷᲁᛴ r2 = ᛵᛵᲈᛲ.ᛶᛴᛵᲁ;
            ᛶᲁᛵᛸ r3 = ᛷᛴᛱᲀ.ᲁᛵᲀᛵ(r1.ᲇᛲᛲᛳ(new ᲈᲈᲇᛶ(null, null, objArr, (PointerInputEventHandler) obj4, 3)).ᲇᛲᛲᛳ(ᛷᛴᛱᲀ.ᛸᛲᛵᲁ), 180.0f);
            ᲁᛱᲈᛷ r4 = ᛵᲀᲇᲇ.ᲇᛲᛲᛳ(ᛶᲀᲇᛶ.ᛸᛳᛱᛷ, false);
            int iHashCode = Long.hashCode(r33.ᛶᛷᛷᛶ);
            ᲁᲁᛶ r5 = r33.ᲁᲈᛳᛸ();
            ᛶᲁᛵᛸ r6 = ᛳᛴᛱᛸ.ᲈᛶᛱᛳ(r33, r3);
            ᛲᲈᲁᲇ.ᲇᛲᛲᛳ.getClass();
            ᛷᛲᲁᛶ r18 = ᛲᛵᛶᲇ.ᲈᛵᲇᛶ;
            r33.ᛷᲇᛲᛷ();
            if (r33.ᛸᛲᲁᲀ) {
                r33.ᛷᲈᛸᲀ(r18);
            } else {
                r33.ᛳᛵᲀᛶ();
            }
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r4, ᛲᛵᛶᲇ.ᲇᛸᛵᛶ, r33);
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r5, ᛲᛵᛶᲇ.ᛸᛲᛵᲁ, r33);
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(Integer.valueOf(iHashCode), ᛲᛵᛶᲇ.ᛴᛱᛲᛵ, r33);
            ᛱᛶᲀᲁ.ᛳᲈᲁᛲ(r33, ᛲᛵᛶᲇ.ᛲᛲᛸᲈ);
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r6, ᛲᛵᛶᲇ.ᲇᛲᛲᛳ, r33);
            int i5 = i4 & 1022;
            int i6 = i4 >> 12;
            ᛸᛲᛵᲁ(list, list2, z, r33, i5 | (i6 & 7168) | (i6 & 57344));
            if (((int) (((ᛸᲇᛵᛶ) r17.getValue()).ᛶᛴᛵᲁ >> 32)) <= 0 || ((int) (((ᛸᲇᛵᛶ) r17.getValue()).ᛶᛴᛵᲁ & 4294967295L)) <= 0) {
                r33.ᛷᲀᛸᛶ(704291174);
                r33.ᲇᲈᛱᛵ(false);
            } else {
                r33.ᛷᲀᛸᛶ(701699357);
                int i7 = (int) (((ᛸᲇᛵᛶ) r17.getValue()).ᛶᛴᛵᲁ >> 32);
                int i8 = (int) (((ᛸᲇᛵᛶ) r17.getValue()).ᛶᛴᛵᲁ & 4294967295L);
                int[] iArr = new int[14];
                for (int i9 = 0; i9 < 14; i9++) {
                    iArr[i9] = (i9 * i7) / 13;
                }
                int[] iArr2 = new int[8];
                for (int i10 = 0; i10 < 8; i10++) {
                    iArr2[i10] = (i10 * i8) / 7;
                }
                final float f3 = (iArr[i2] + iArr[i2 + 1]) / 2.0f;
                final float f4 = (iArr2[i] + iArr2[i + 1]) / 2.0f;
                float f5 = f2 * 2.0f;
                final int i11 = ((ᛵᲇᛳᲀ) r33.ᲀᛵᛵᲁ(ᛶᛲᲈᲇ.ᲁᲈᲁᛶ)).ᛲᲀᛳᛶ(f5 / 2.0f);
                boolean z3 = r33.ᲇᛲᛲᛳ(f3) | r33.ᛸᛲᛵᲁ(i11) | r33.ᲇᛲᛲᛳ(f4);
                Object obj5 = r33.ᛶᛲᲈᲈ();
                if (z3 || obj5 == obj2) {
                    obj5 = new ᲀᛸᲁᛱ() { // from class: yyds.ᛴᲀᲇᲁ
                        @Override // yyds.ᲀᛸᲁᛱ
                        public final Object ᲁᲈᲁᛶ(Object obj6) {
                            float f6 = i11;
                            return new ᛷᲀᲈᛶ((((long) ((int) (f3 - f6))) << 32) | (((long) ((int) (f4 - f6))) & 4294967295L));
                        }
                    };
                    r33.ᲇᛴᲈᲈ(obj5);
                }
                ᛶᲁᛵᛸ r7 = ᛷᛴᛱᲀ.ᛲᲀᛳᛶ(ᛲᲈᛴᛵ.ᲁᛱᲇᛳ(r12, (ᲀᛸᲁᛱ) obj5), f5);
                Object obj6 = r33.ᛶᛲᲈᲈ();
                if (obj6 == obj2) {
                    obj6 = new ᲈᲁᛲᛵ((byte) 18);
                    r33.ᲇᛴᲈᲈ(obj6);
                }
                ᛵᲀᲇᲇ.ᛶᛴᛵᲁ(ᲀᛷᛷᛱ.ᛸᛳᛶᲁ(r7, (ᲀᛸᲁᛱ) obj6), r33, 0);
                r33.ᲇᲈᛱᛵ(false);
            }
            r33.ᲇᲈᛱᛵ(true);
        } else {
            r33.ᛶᛱᛸᛲ();
        }
        ᛸᛳᲇᲇ r10 = r33.ᛸᛳᛶᲁ();
        if (r10 != null) {
            final ᛶᲀᲇᲁ r8 = r11;
            r10.ᛸᛲᛵᲁ = new ᛶᲀᲇᲁ() { // from class: yyds.ᲀᲇᛵᛵ
                @Override // yyds.ᛶᲀᲇᲁ
                public final Object ᛴᛱᛲᛵ(Object obj7, Object obj8) {
                    ((Integer) obj8).getClass();
                    ᛳᲁᛲᲁ.ᲇᛲᛲᛳ(f, f2, i, i2, list, list2, r8, (ᛶᲁᲀᲁ) obj7, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(i3 | 1));
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
            };
        }
    }

    public static TextView ᲇᛸᛵᛶ(Context context, String str) {
        TextView textView = new TextView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, ᲀᛵᛵᲁ(context, 40), 1.0f);
        layoutParams.setMarginStart(ᲀᛵᛵᲁ(context, 4));
        layoutParams.setMarginEnd(ᲀᛵᛵᲁ(context, 4));
        textView.setLayoutParams(layoutParams);
        textView.setGravity(17);
        textView.setTextColor(context.getColor(1711669384));
        textView.setTextSize(14.0f);
        textView.setText(str);
        textView.setBackgroundResource(1711800592);
        return textView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [yyds.ᛲᛴᛵᲀ, yyds.ᛵᛲᛶᲈ] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public static final ArrayList ᲇᲀᛴᛸ(ᲁᛳᲁᛵ r7, int i, Integer num) {
        ?? r0 = new ᛵᛲᛶᲈ(r7);
        i = r7.ᛵᛷᛶ(i);
        ᛷᛳᲁᛵ r2 = r7.ᛶᛴᛵᲁ(i);
        while (i >= 0) {
            r0.ᛲᛲᛸᲈ(r7.ᛸᛳᛱᛷ(i), r7.ᛷᲈᛸᲀ(i) ? r7.ᲇᲈᛱᛵ(r7.ᲈᛵᲇᛶ, i) : ᛷᲈᲀᛵ.ᛶᛴᛵᲁ, r7.ᛶᛴᛵᲁ.ᛴᛱᛲᛵ(i), num);
            if (i >= 0) {
                ᛷᛳᲁᛵ r6 = r2;
                r2 = r7.ᛶᛴᛵᲁ(i);
                i = r7.ᛵᛷᛶ(i);
                num = r6;
            } else {
                num = r2;
            }
        }
        return (ArrayList) r0.ᛴᛱᛲᛵ;
    }

    public static final View ᲇᲈᛷᲈ(ᲁᛱᛵᲁ r1) {
        if (!r1.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("Cannot get View because the Modifier node is not currently attached.");
        }
        return ᛶᛱᛱᛸ.ᛸᛳᛶᲁ(ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r1));
    }

    public static void ᲈᛴᛱᲇ(ᲀᛷᲇᛵ r8) {
        ᛶᛵᲇᛴ r0;
        ᛷᛸᛲᛲ r1;
        ᛷᛸᛲᛲ r3;
        do {
            r0 = ᛴᛸᛸᛱ.ᲇᲈᛷᲈ;
            r1 = (ᛷᛸᛲᛲ) r0.getValue();
            ᲇᲀᲀᲇ r2 = r1.ᲁᲈᲁᛶ;
            ᛳᛸᛷᛲ r4 = (ᛳᛸᛷᛲ) r2.get(r8);
            if (r4 == null) {
                r3 = r1;
            } else {
                Object obj = r4.ᛶᛴᛵᲁ;
                Object obj2 = r4.ᲈᛵᲇᛶ;
                ᛳᲀᛳᲀ r5 = r2.ᛴᛱᛲᛵ;
                ᛳᲀᛳᲀ r6 = r5.ᛸᛴᲈᛳ(r8 != null ? r8.hashCode() : 0, r8, 0);
                if (r5 != r6) {
                    r2 = r6 == null ? ᲇᲀᲀᲇ.ᲁᲈᲁᛶ : new ᲇᲀᲀᲇ(r6, r2.ᛲᛲᛸᲈ - 1);
                }
                ᛱᲇᛵ r7 = ᛱᲇᛵ.ᛷᲈᛸᲀ;
                if (obj != r7) {
                    r2 = r2.ᛶᛴᛵᲁ(obj, new ᛳᛸᛷᛲ(((ᛳᛸᛷᛲ) r2.get(obj)).ᛶᛴᛵᲁ, obj2));
                }
                if (obj2 != r7) {
                    r2 = r2.ᛶᛴᛵᲁ(obj2, new ᛳᛸᛷᛲ(obj, ((ᛳᛸᛷᛲ) r2.get(obj2)).ᲈᛵᲇᛶ));
                }
                Object obj3 = obj != r7 ? r1.ᛴᛱᛲᛵ : obj2;
                if (obj2 != r7) {
                    obj = r1.ᛲᛲᛸᲈ;
                }
                r3 = new ᛷᛸᛲᛲ(obj3, obj, r2);
            }
            if (r1 == r3) {
                return;
            }
        } while (!r0.ᛷᲈᛸᲀ(r1, r3));
    }

    public static final void ᲈᛵᲇᛶ(final boolean z, ᛶᲁᛵᛸ r26, final String str, long j, long j2, long j3, boolean z2, final ᛷᛲᲁᛶ r35, final ᛷᛲᲁᛶ r36, long j4, long j5, boolean z3, boolean z4, final ᲁᛷᛷᛴ r43, ᛶᲁᲀᲁ r44, final int i) {
        final ᛶᲁᛵᛸ r4;
        final long j6;
        final long j7;
        final long j8;
        final boolean z5;
        final long j9;
        final long j10;
        final boolean z6;
        final boolean z7;
        boolean z8;
        boolean z9;
        long j11;
        int i2;
        ᛶᲁᛵᛸ r12;
        long j12;
        long j13;
        long j14;
        long j15;
        final boolean z10;
        r44.ᲇᛳᛸᛱ(-159747346);
        int i3 = i | (r44.ᛲᛲᛸᲈ(z) ? 4 : 2) | 13198384 | (r44.ᲁᲈᲁᛶ(r36) ? 536870912 : 268435456);
        if (r44.ᛶᛵ(i3 & 1, (306783379 & i3) != 306783378)) {
            r44.ᛶᛷᛷᛶ();
            if ((i & 1) == 0 || r44.ᲇᲈᛷᲈ()) {
                int i4 = ᛶᛶᛴᛸ.ᲇᛲᛲᛳ;
                ᲈᲈᲀ r2 = ᛶᛶᛷᛶ.ᛶᛴᛵᲁ;
                long j16 = ((ᛶᛱᛱᲈ) r44.ᲀᛵᛵᲁ(r2)).ᛶᛴᛵᲁ();
                long j17 = ((ᲀᛷᛳᲇ) ((ᛶᛱᛱᲈ) r44.ᲀᛵᛵᲁ(r2)).ᛵᛱᛲᛴ.getValue()).ᛶᛴᛵᲁ;
                long j18 = ((ᲀᛷᛳᲇ) ((ᛶᛱᛱᲈ) r44.ᲀᛵᛵᲁ(r2)).ᲇᛵᲀᛷ.getValue()).ᛶᛴᛵᲁ;
                long j19 = ᛶᛶᛴᛸ.ᛶᛴᛵᲁ;
                long j20 = ᛶᛶᛴᛸ.ᲈᛵᲇᛶ;
                z8 = true;
                z9 = true;
                j11 = j17;
                i2 = i3 & (-4135937);
                r12 = ᲇᛲᲁᛸ.ᛶᛴᛵᲁ;
                j12 = j16;
                j13 = j18;
                j14 = j19;
                j15 = j20;
                z10 = true;
            } else {
                r44.ᛶᛱᛸᛲ();
                r12 = r26;
                j11 = j2;
                j13 = j3;
                z8 = z2;
                j14 = j4;
                j15 = j5;
                z9 = z3;
                z10 = z4;
                i2 = i3 & (-4135937);
                j12 = j;
            }
            r44.ᛵᛷᛶ();
            long j21 = j12;
            ᛶᛱᛱᛸ.ᲈᛵᲇᛶ(z, j21, j11, j13, j14, j15, ᛱᲈᛳᛲ.ᛸᛴᲈᛳ(-15414199, new ᛴᲇᛷᲁ() { // from class: yyds.ᛲᛸᛵᛳ
                @Override // yyds.ᛴᲇᛷᲁ
                public final Object ᲀᛵᛵᲁ(Object obj, Object obj2, Object obj3, Object obj4) {
                    int i5;
                    Boolean bool = (Boolean) obj;
                    boolean zBooleanValue = bool.booleanValue();
                    ᛶᲀᲇᲁ r13 = (ᛶᲀᲇᲁ) obj2;
                    ᛶᲁᲀᲁ r9 = (ᛶᲁᲀᲁ) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    if ((iIntValue & 6) == 0) {
                        i5 = (r9.ᛲᛲᛸᲈ(zBooleanValue) ? 4 : 2) | iIntValue;
                    } else {
                        i5 = iIntValue;
                    }
                    if ((iIntValue & 48) == 0) {
                        i5 |= r9.ᲁᲈᲁᛶ(r13) ? 32 : 16;
                    }
                    if (r9.ᛶᛵ(i5 & 1, (i5 & 147) != 146)) {
                        Object obj5 = r9.ᛶᛲᲈᲈ();
                        if (obj5 == ᛷᲈᲀᛵ.ᛶᛴᛵᲁ) {
                            obj5 = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(Boolean.FALSE);
                            r9.ᲇᛴᲈᲈ(obj5);
                        }
                        ᛶᛴᛶᛵ r3 = (ᛶᛴᛶᛵ) obj5;
                        r3.setValue(bool);
                        ᛲᛵᛷᛲ.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ(r3, ᲁᛲᲁᲁ.ᲈᛵᲇᛶ, ᛶᛱᛳᛵ.ᲈᛵᲇᛶ, false, false, z10, ᛱᲈᛳᛲ.ᛸᛴᲈᛳ(467680895, new ᲁᲈᛳᛸ(r13, (byte) 7), r9), r9, 27654);
                    } else {
                        r9.ᛶᛱᛸᛲ();
                    }
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
            }, r44), r12, str, z8, r35, r36, z9, r43, r44, (i2 & 14) | 920346624, ((i2 >> 21) & 1022) | 199680);
            j9 = j14;
            z6 = z9;
            z7 = z10;
            j10 = j15;
            j7 = j11;
            j8 = j13;
            r4 = r12;
            z5 = z8;
            j6 = j21;
        } else {
            r44.ᛶᛱᛸᛲ();
            r4 = r26;
            j6 = j;
            j7 = j2;
            j8 = j3;
            z5 = z2;
            j9 = j4;
            j10 = j5;
            z6 = z3;
            z7 = z4;
        }
        ᛸᛳᲇᲇ r0 = r44.ᛸᛳᛶᲁ();
        if (r0 != null) {
            r0.ᛸᛲᛵᲁ = new ᛶᲀᲇᲁ(z, r4, str, j6, j7, j8, z5, r35, r36, j9, j10, z6, z7, r43, i) { // from class: yyds.ᛵᛱᛱᲈ
                public final /* synthetic */ ᛶᲁᛵᛸ ᛲᛲᛸᲈ;
                public final /* synthetic */ long ᛲᛴᲁᛷ;
                public final /* synthetic */ boolean ᛴᛱᛲᛵ;
                public final /* synthetic */ boolean ᛵᛷᛶ;
                public final /* synthetic */ ᛷᛲᲁᛶ ᛶᛲᲁᲀ;
                public final /* synthetic */ long ᛷᲈᛸᲀ;
                public final /* synthetic */ long ᛸᛳᛱᛷ;
                public final /* synthetic */ boolean ᛸᛳᛶᲁ;
                public final /* synthetic */ long ᲀᛵᛵᲁ;
                public final /* synthetic */ ᛷᛲᲁᛶ ᲁᛱᲇᛳ;
                public final /* synthetic */ ᲁᛷᛷᛴ ᲁᛵᲀᛵ;
                public final /* synthetic */ boolean ᲁᲈᛳᛸ;
                public final /* synthetic */ String ᲁᲈᲁᛶ;
                public final /* synthetic */ long ᲇᲈᛱᛵ;

                @Override // yyds.ᛶᲀᲇᲁ
                public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int i5 = ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(100663681);
                    ᛳᲁᛲᲁ.ᲈᛵᲇᛶ(this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ, this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, this.ᲁᛵᲀᛵ, (ᛶᲁᲀᲁ) obj, i5);
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
            };
        }
    }

    public static final ᲇᲀᛶᛲ ᲈᛶᛱᛳ(long j, long j2, int i, boolean z) {
        float f = (int) (j2 >> 32);
        float f2 = ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(Float.intBitsToFloat((int) (j >> 32)), 0.0f, f - 1.0f);
        float f3 = (int) (j2 & 4294967295L);
        float f4 = ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(Float.intBitsToFloat((int) (j & 4294967295L)), 0.0f, f3 - 1.0f);
        int i2 = (int) ((f2 / f) * i);
        int i3 = i - 1;
        int i4 = ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(i2, 0, i3);
        if (z) {
            i4 = i3 - i4;
        }
        return new ᲇᲀᛶᛲ(Integer.valueOf(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) ((f4 / f3) * 7.0f), 0, 6)), Integer.valueOf(i4));
    }

    public final /* synthetic */ void ᛶᛱᛳᛸ() {
        if (ᲁᲁᲇᛵ.ᛶᛴᛵᲁ(ᲇᲈᛱᛵ())) {
            return;
        }
        ᛶᲀᲁᛲ.ᛸᛴᲈᛳ(this, "Failed to make the member \"", "\" accessible. Please check if the member is accessible or if the security manager allows it.");
    }

    public abstract Member ᲇᲈᛱᛵ();
}
