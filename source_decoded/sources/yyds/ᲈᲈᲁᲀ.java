package yyds;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.android.NativeUtil;
import com.android.app.CustomCardView;
import com.ss.android.ugc.awemes.MainActivity;
import com.ss.android.ugc.awemes.WardDatabase;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲈᲈᲁᲀ implements Runnable {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᲈᲈᲁᲀ(Object obj, Object obj2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:130:0x03cf A[PHI: r5
  0x03cf: PHI (r5v25 int) = (r5v12 int), (r5v26 int), (r5v27 int), (r5v28 int) binds: [B:74:0x01fd, B:76:0x0208, B:78:0x0213, B:80:0x021e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup.LayoutParams layoutParams;
        Object obj;
        ᛶᛲᛷ r8;
        Object obj2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Object obj3;
        Throwable cause;
        int i = 0;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲇᲇᛲᛱ.ᛶᛴᛵᲁ((ᛴᛸᲁᛵ) this.ᛲᛲᛸᲈ, (LongSparseArray) this.ᲁᲈᲁᛶ);
                return;
            case 1:
                ᛴᛸᛲᛶ r1 = (ᛴᛸᛲᛶ) this.ᛲᛲᛸᲈ;
                try {
                    ((Runnable) this.ᲁᲈᲁᛶ).run();
                    return;
                } finally {
                    r1.ᛶᛴᛵᲁ();
                }
            case 2:
                ViewGroup viewGroup = (ViewGroup) this.ᛲᛲᛸᲈ;
                ViewGroup viewGroup2 = (ViewGroup) this.ᲁᲈᲁᛶ;
                if (viewGroup.findViewById(1711866204) == null) {
                    View viewInflate = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(viewGroup.getContext()).inflate(1712062497, viewGroup, false);
                    LinearLayout linearLayout = (LinearLayout) viewInflate;
                    ImageView imageView = (ImageView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866857);
                    if (imageView == null) {
                        ᛱᛶᲁᛸ.ᛶᛲᲁᲀ("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(1711866857)));
                        return;
                    }
                    if (viewGroup2 != null) {
                        viewGroup2.addView(linearLayout, 0);
                    } else {
                        ᛸᛳᛱᛸ.ᛲᛲᛸᲈ.getClass();
                        float f = viewGroup.getResources().getDisplayMetrics().density;
                        int i2 = (int) (7.0f * f);
                        int i3 = (int) (5.0f * f);
                        if (viewGroup instanceof FrameLayout) {
                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                            layoutParams2.gravity = 8388629;
                            layoutParams2.setMarginEnd(i2);
                            layoutParams2.bottomMargin = i3;
                            layoutParams = layoutParams2;
                        } else if (viewGroup instanceof LinearLayout) {
                            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                            layoutParams3.gravity = 8388613;
                            layoutParams3.setMarginEnd(i2);
                            layoutParams3.bottomMargin = i3;
                            layoutParams = layoutParams3;
                        } else {
                            layoutParams = new ViewGroup.LayoutParams(-2, -2);
                        }
                        viewGroup.addView(linearLayout, viewGroup.getChildCount(), layoutParams);
                    }
                    imageView.setOnClickListener(new ᲀᲇᲈᛷ((byte) 0));
                    return;
                }
                return;
            case 3:
                ((ᛸᛲᲁᲀ) this.ᛲᛲᛸᲈ).ᲁᲈᲁᛶ((Bitmap) this.ᲁᲈᲁᛶ);
                return;
            case 4:
                ViewGroup viewGroup3 = (ViewGroup) ((ViewGroup) this.ᛲᛲᛸᲈ).findViewById(((Integer) this.ᲁᲈᲁᛶ).intValue());
                if (viewGroup3 != null) {
                    viewGroup3.setBackground(null);
                    viewGroup3.setBackgroundColor(0);
                    viewGroup3.post(new ᲀᛴᲁᲁ(viewGroup3, (byte) 1));
                    return;
                }
                return;
            case 5:
                TextView textView = (TextView) this.ᛲᛲᛸᲈ;
                Object obj4 = this.ᲁᲈᲁᛶ;
                if (textView.getParent() != null) {
                    ᛵᲇᛳᛷ.ᛲᛲᛸᲈ.getClass();
                    ᛵᲇᛳᛷ.ᲁᛱᲀᲈ(obj4, false);
                    return;
                }
                return;
            case 6:
                Context context = (Context) this.ᛲᛲᛸᲈ;
                ScrollView scrollView = (ScrollView) this.ᲁᲈᲁᛶ;
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                int i4 = (int) (displayMetrics.heightPixels * 0.5f);
                float f2 = displayMetrics.density;
                int i5 = ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(i4, (int) (180.0f * f2), (int) (500.0f * f2));
                ViewGroup.LayoutParams layoutParams4 = scrollView.getLayoutParams();
                layoutParams4.height = i5;
                scrollView.setLayoutParams(layoutParams4);
                return;
            case 7:
                ᛵᛷᛱᛵ r2 = (ᛵᛷᛱᛵ) this.ᛲᛲᛸᲈ;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r2.ᛶᛴᛵᲁ().ᲁᲈᲁᛶ, (String) this.ᲁᲈᲁᛶ)) {
                    r2.ᛶᛴᛵᲁ().ᲀᛵᛵᲁ = false;
                    if (r2.ᛶᛴᛵᲁ().ᛸᛲᛵᲁ != null) {
                        r2.ᛶᛴᛵᲁ().ᛸᛳᛱᛷ = true;
                        return;
                    }
                    return;
                }
                return;
            case 8:
                ViewGroup viewGroup4 = (ViewGroup) this.ᛲᛲᛸᲈ;
                ᲇᲈᲁᲈ r6 = (ᲇᲈᲁᲈ) this.ᲁᲈᲁᛶ;
                ᛸᲀᲇᲁ r0 = ᛸᲀᲇᲁ.ᛲᛲᛸᲈ;
                try {
                    Map map = ᛸᲀᲇᲁ.ᛷᲈᛸᲀ;
                    synchronized (map) {
                        r8 = (ᛶᛲᛷ) map.get(viewGroup4);
                    }
                    if (r8 != null) {
                        ᛶᛲᛷ r7 = r8.ᛶᛴᛵᲁ == r6 ? r8 : null;
                        if (r7 != null) {
                            r0.getClass();
                            ᛸᲀᲇᲁ.ᲀᲈᛳᲁ(viewGroup4, r7, true);
                        }
                    }
                    obj = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                } catch (Throwable th) {
                    obj = new ᛴᲇᛴᛶ(th);
                }
                Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
                if (th2 != null) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("刷新视频右侧自定义图标失败: " + r6, th2);
                    return;
                }
                return;
            case 9:
                ᲈᛷᛵᲁ r3 = (ᲈᛷᛵᲁ) this.ᛲᛲᛸᲈ;
                ViewGroup viewGroup5 = (ViewGroup) this.ᲁᲈᲁᛶ;
                synchronized (r3) {
                    r3.ᛸᛳᛱᛷ = false;
                }
                try {
                    ᛵᛱᲁᛴ.ᛲᛲᛸᲈ.getClass();
                    ᛵᛱᲁᛴ.ᲁᛳᛵᲀ(viewGroup5);
                    obj2 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    break;
                } catch (Throwable th3) {
                    obj2 = new ᛴᲇᛴᛶ(th3);
                }
                Throwable th4 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
                if (th4 != null) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("重新隐藏首页底栏内容失败", th4);
                    return;
                }
                return;
            case 10:
                ᛸᲇᛴᲁ r4 = (ᛸᲇᛴᲁ) this.ᛲᛲᛸᲈ;
                ᛷᛷᲈᛸ r5 = (ᛷᛷᲈᛸ) this.ᲁᲈᲁᛶ;
                int[] iArr = new int[2];
                r4.ᛴᛱᛲᛵ.getLocationOnScreen(iArr);
                r5.ᲀᛵᛵᲁ(iArr[0], iArr[1]);
                return;
            case 11:
                Activity activity = (Activity) this.ᛲᛲᛸᲈ;
                String str = (String) this.ᲁᲈᲁᛶ;
                ᛶᛴᛶᛳ.ᛶᛴᛵᲁ.getClass();
                ᛶᛴᛶᛳ.ᛶᛴᛵᲁ(activity, str);
                return;
            case 12:
                Activity activity2 = (Activity) this.ᛲᛲᛸᲈ;
                ᛶᛴᛳᛲ r9 = (ᛶᛴᛳᛲ) this.ᲁᲈᲁᛶ;
                ᛶᛴᛶᛳ.ᛶᛴᛵᲁ.getClass();
                ᛶᛴᛶᛳ.ᲇᛲᛲᛳ(activity2, r9);
                return;
            case 13:
                MainActivity mainActivity = (MainActivity) this.ᛲᛲᛸᲈ;
                ᛶᛵᲀᛱ r10 = (ᛶᛵᲀᛱ) this.ᲁᲈᲁᛶ;
                List list = MainActivity.ᛴᛸᲁᛷ;
                if (mainActivity.isFinishing() || mainActivity.isDestroyed()) {
                    return;
                }
                mainActivity.ᛱᛸᛷᛸ = r10;
                mainActivity.ᛱᛸᛷᛸ();
                if (r10 != null) {
                    ᲈᛳᛷᛷ.ᛶᲈᛸ(mainActivity, r10.ᛴᛱᛲᛵ("xy"), Boolean.FALSE);
                    return;
                }
                return;
            case 14:
                MainActivity mainActivity2 = (MainActivity) this.ᛲᛲᛸᲈ;
                ᲀᲈᛸᛳ r11 = (ᲀᲈᛸᛳ) this.ᲁᲈᲁᛶ;
                List list2 = MainActivity.ᛴᛸᲁᛷ;
                View decorView = mainActivity2.getWindow().getDecorView();
                WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                ᲀᲇᲈᲇ r12 = ᛷᲀᲀ.ᛶᛴᛵᲁ(decorView);
                if (r12 != null) {
                    mainActivity2.ᲈᛵᲇᛶ(r11, r12);
                    return;
                }
                return;
            case 15:
                View view = (View) this.ᛲᛲᛸᲈ;
                MainActivity mainActivity3 = (MainActivity) this.ᲁᲈᲁᛶ;
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                view.setTranslationZ(0.0f);
                List list3 = MainActivity.ᛴᛸᲁᛷ;
                mainActivity3.ᲇᛱᲈᛵ();
                return;
            case 16:
                Object obj5 = this.ᛲᛲᛸᲈ;
                View view2 = (View) this.ᲁᲈᲁᛶ;
                ᛵᛸᛱᛶ.ᛲᛲᛸᲈ.getClass();
                ᛵᛸᛱᛶ.ᲁᛳᛵᲀ(obj5, view2, null);
                return;
            case 17:
                ((ᛶᛴᛳᛶ) this.ᛲᛲᛸᲈ).ᲈᛵᲇᛶ((Bundle) this.ᲁᲈᲁᛶ);
                return;
            case 18:
                ((ᲈᲀᲇᲀ) this.ᛲᛲᛸᲈ).ᲈᛵᲇᛶ((Typeface) this.ᲁᲈᲁᛶ);
                return;
            case 19:
                FrameLayout frameLayout = (FrameLayout) this.ᛲᛲᛸᲈ;
                Context context2 = (Context) this.ᲁᲈᲁᛶ;
                frameLayout.removeAllViews();
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                int i6 = ᛷᛸᛵᛴ.ᛶᛲᲈᲈ();
                View viewInflate2 = ᲁᛸᛵᛴ.ᛸᛲᛵᲁ(ᛴᲁᲀᛱ.ᛶᛴᛵᲁ, context2, context2).inflate(i6 == 4 ? 1712062632 : 1712062633, (ViewGroup) frameLayout, false);
                frameLayout.addView(viewInflate2);
                ᲈᲀᲈᲀ r13 = ᛷᛸᛵᛴ.ᛷᛴᲀᲈ;
                ᛳᛲᲇᲇ[] r14 = ᛷᛸᛵᛴ.ᲈᛵᲇᛶ;
                ArrayList arrayList5 = new ArrayList(ᛷᛶᲈᛳ.ᛵᛵᛴ((String) r13.ᛶᛴᛵᲁ(r14[99]), new String[]{","}, 6));
                ArrayList arrayList6 = new ArrayList(ᛷᛶᲈᛳ.ᛵᛵᛴ((String) ᛷᛸᛵᛴ.ᛲᛸᛱᲀ.ᛶᛴᛵᲁ(r14[98]), new String[]{","}, 6));
                int i7 = 1711866029;
                int i8 = 1711866028;
                if (i6 == 4) {
                    LinearLayout linearLayout2 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866022);
                    if (linearLayout2 != null) {
                        TextView textView2 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866023);
                        if (textView2 != null) {
                            LinearLayout linearLayout3 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866024);
                            if (linearLayout3 != null) {
                                TextView textView3 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866025);
                                if (textView3 != null) {
                                    LinearLayout linearLayout4 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866026);
                                    if (linearLayout4 != null) {
                                        TextView textView4 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866027);
                                        if (textView4 != null) {
                                            LinearLayout linearLayout5 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866028);
                                            if (linearLayout5 != null) {
                                                TextView textView5 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866029);
                                                if (textView5 != null) {
                                                    i7 = 1711866170;
                                                    if (((CustomCardView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866170)) != null) {
                                                        i7 = 1711866180;
                                                        if (((CustomCardView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866180)) != null) {
                                                            i7 = 1711866181;
                                                            if (((CustomCardView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866181)) != null) {
                                                                LinearLayout linearLayout6 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711867138);
                                                                if (linearLayout6 != null) {
                                                                    TextView textView6 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711867139);
                                                                    if (textView6 != null) {
                                                                        LinearLayout linearLayout7 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711867140);
                                                                        if (linearLayout7 != null) {
                                                                            TextView textView7 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711867141);
                                                                            if (textView7 != null) {
                                                                                LinearLayout linearLayout8 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711867142);
                                                                                if (linearLayout8 != null) {
                                                                                    TextView textView8 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711867143);
                                                                                    if (textView8 != null) {
                                                                                        LinearLayout linearLayout9 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711867144);
                                                                                        if (linearLayout9 != null) {
                                                                                            TextView textView9 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711867145);
                                                                                            if (textView9 != null) {
                                                                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-100081872670720L);
                                                                                                ᲇᲀᛶᛲ[] r15 = ᲇᛴᲀᲁ.ᲈᛵᲇᛶ;
                                                                                                ArrayList arrayList7 = new ArrayList(r15.length);
                                                                                                int length = r15.length;
                                                                                                int i9 = 0;
                                                                                                while (i9 < length) {
                                                                                                    int i10 = i9;
                                                                                                    arrayList7.add((String) r15[i10].ᛴᛱᛲᛵ);
                                                                                                    i9 = i10 + 1;
                                                                                                }
                                                                                                ᲇᲀᛶᛲ[] r16 = ᛶᛳᲇᛵ.ᛶᛴᛵᲁ;
                                                                                                ArrayList arrayList8 = new ArrayList(r16.length);
                                                                                                int length2 = r16.length;
                                                                                                int i11 = 0;
                                                                                                while (i11 < length2) {
                                                                                                    int i12 = i11;
                                                                                                    arrayList8.add((String) r16[i12].ᛴᛱᛲᛵ);
                                                                                                    i11 = i12 + 1;
                                                                                                }
                                                                                                List list4 = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(new ᲇᲀᛶᛲ(textView7, linearLayout7), new ᲇᲀᛶᛲ(textView6, linearLayout6), new ᲇᲀᛶᛲ(textView9, linearLayout9), new ᲇᲀᛶᛲ(textView8, linearLayout8), new ᲇᲀᛶᛲ(textView3, linearLayout3), new ᲇᲀᛶᛲ(textView2, linearLayout2), new ᲇᲀᛶᛲ(textView5, linearLayout5), new ᲇᲀᛶᛲ(textView4, linearLayout4));
                                                                                                ArrayList<ᛴᛶᛱᛵ> arrayList9 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list4, 10));
                                                                                                int i13 = 0;
                                                                                                for (Object obj6 : list4) {
                                                                                                    int i14 = i13 + 1;
                                                                                                    if (i13 < 0) {
                                                                                                        ᛸᲁᛴᛵ.ᛵᛱᛲᛴ();
                                                                                                        throw null;
                                                                                                    }
                                                                                                    ᲇᲀᛶᛲ r17 = (ᲇᲀᛶᛲ) obj6;
                                                                                                    TextView textView10 = (TextView) r17.ᛴᛱᛲᛵ;
                                                                                                    LinearLayout linearLayout10 = (LinearLayout) r17.ᛲᛲᛸᲈ;
                                                                                                    final boolean z = i13 % 2 == 0;
                                                                                                    if (z) {
                                                                                                        arrayList3 = arrayList7;
                                                                                                        arrayList4 = arrayList5;
                                                                                                    } else {
                                                                                                        arrayList3 = arrayList8;
                                                                                                        arrayList4 = arrayList6;
                                                                                                    }
                                                                                                    final byte b = 2;
                                                                                                    arrayList9.add(new ᛴᛶᛱᛵ(arrayList4, arrayList3, textView10, linearLayout10, i13 / 2, new ᲀᛸᲁᛱ() { // from class: yyds.ᲁᛱᲈᛶ
                                                                                                        static {
                                                                                                            NativeUtil.classesInit0(236);
                                                                                                        }

                                                                                                        @Override // yyds.ᲀᛸᲁᛱ
                                                                                                        public final native Object ᲁᲈᲁᛶ(Object obj7);
                                                                                                    }));
                                                                                                    i13 = i14;
                                                                                                }
                                                                                                for (ᛴᛶᛱᛵ r18 : arrayList9) {
                                                                                                    ᛷᛷᛳᛸ r19 = new ᛷᛷᛳᛸ();
                                                                                                    int i15 = Integer.parseInt((String) r18.ᛶᛴᛵᲁ.get(r18.ᲇᛸᛵᛶ));
                                                                                                    r19.ᛴᛱᛲᛵ = i15;
                                                                                                    r18.ᲇᛲᛲᛳ.setText((CharSequence) r18.ᲈᛵᲇᛶ.get(i15));
                                                                                                    r18.ᛸᛲᛵᲁ.setOnClickListener(new ᛲᛲᛸᲈ(r19, r18, (byte) 24));
                                                                                                }
                                                                                            } else {
                                                                                                i8 = 1711867145;
                                                                                            }
                                                                                        } else {
                                                                                            i8 = 1711867144;
                                                                                        }
                                                                                    } else {
                                                                                        i8 = 1711867143;
                                                                                    }
                                                                                } else {
                                                                                    i8 = 1711867142;
                                                                                }
                                                                            } else {
                                                                                i8 = 1711867141;
                                                                            }
                                                                        } else {
                                                                            i8 = 1711867140;
                                                                        }
                                                                    } else {
                                                                        i8 = 1711867139;
                                                                    }
                                                                } else {
                                                                    i8 = 1711867138;
                                                                }
                                                            } else {
                                                                i8 = i7;
                                                            }
                                                        } else {
                                                            i8 = i7;
                                                        }
                                                    } else {
                                                        i8 = i7;
                                                    }
                                                } else {
                                                    i8 = i7;
                                                }
                                            }
                                        } else {
                                            i8 = 1711866027;
                                        }
                                    } else {
                                        i8 = 1711866026;
                                    }
                                } else {
                                    i8 = 1711866025;
                                }
                            } else {
                                i8 = 1711866024;
                            }
                        } else {
                            i8 = 1711866023;
                        }
                    } else {
                        i8 = 1711866022;
                    }
                    ᛱᛶᲁᛸ.ᛶᛲᲁᲀ("Missing required view with ID: ".concat(viewInflate2.getResources().getResourceName(i8)));
                    return;
                }
                ᲇᲀᛶᛲ[] r20 = ᲇᛴᲀᲁ.ᲈᛵᲇᛶ;
                ArrayList arrayList10 = new ArrayList(r20.length);
                for (ᲇᲀᛶᛲ r21 : r20) {
                    arrayList10.add((String) r21.ᛴᛱᛲᛵ);
                }
                ᲇᲀᛶᛲ[] r22 = ᛶᛳᲇᛵ.ᛶᛴᛵᲁ;
                ArrayList arrayList11 = new ArrayList(r22.length);
                for (ᲇᲀᛶᛲ r23 : r22) {
                    arrayList11.add((String) r23.ᛴᛱᛲᛵ);
                }
                List list5 = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(new ᲇᲀᛶᛲ(viewInflate2.findViewById(1711867141), viewInflate2.findViewById(1711867140)), new ᲇᲀᛶᛲ(viewInflate2.findViewById(1711867139), viewInflate2.findViewById(1711867138)), new ᲇᲀᛶᛲ(viewInflate2.findViewById(1711867137), viewInflate2.findViewById(1711867136)), new ᲇᲀᛶᛲ(viewInflate2.findViewById(1711867135), viewInflate2.findViewById(1711867134)), new ᲇᲀᛶᛲ(viewInflate2.findViewById(1711867145), viewInflate2.findViewById(1711867144)), new ᲇᲀᛶᛲ(viewInflate2.findViewById(1711867143), viewInflate2.findViewById(1711867142)), new ᲇᲀᛶᛲ(viewInflate2.findViewById(1711866714), viewInflate2.findViewById(1711866713)), new ᲇᲀᛶᛲ(viewInflate2.findViewById(1711866712), viewInflate2.findViewById(1711866711)), new ᲇᲀᛶᛲ(viewInflate2.findViewById(1711866710), viewInflate2.findViewById(1711866709)), new ᲇᲀᛶᛲ(viewInflate2.findViewById(1711866708), viewInflate2.findViewById(1711866707)), new ᲇᲀᛶᛲ(viewInflate2.findViewById(1711866718), viewInflate2.findViewById(1711866717)), new ᲇᲀᛶᛲ(viewInflate2.findViewById(1711866716), viewInflate2.findViewById(1711866715)), new ᲇᲀᛶᛲ(viewInflate2.findViewById(1711866025), viewInflate2.findViewById(1711866024)), new ᲇᲀᛶᛲ(viewInflate2.findViewById(1711866023), viewInflate2.findViewById(1711866022)), new ᲇᲀᛶᛲ(viewInflate2.findViewById(1711866021), viewInflate2.findViewById(1711866020)), new ᲇᲀᛶᛲ(viewInflate2.findViewById(1711866019), viewInflate2.findViewById(1711866018)), new ᲇᲀᛶᛲ(viewInflate2.findViewById(1711866029), viewInflate2.findViewById(1711866028)), new ᲇᲀᛶᛲ(viewInflate2.findViewById(1711866027), viewInflate2.findViewById(1711866026)));
                ArrayList<ᛴᛶᛱᛵ> arrayList12 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list5, 10));
                int i16 = 0;
                for (Object obj7 : list5) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        ᛸᲁᛴᛵ.ᛵᛱᛲᛴ();
                        throw null;
                    }
                    ᲇᲀᛶᛲ r24 = (ᲇᲀᛶᛲ) obj7;
                    TextView textView11 = (TextView) r24.ᛴᛱᛲᛵ;
                    LinearLayout linearLayout11 = (LinearLayout) r24.ᛲᛲᛸᲈ;
                    final boolean z2 = i16 % 2 == 0;
                    if (z2) {
                        arrayList2 = arrayList5;
                        arrayList = arrayList10;
                    } else {
                        arrayList = arrayList11;
                        arrayList2 = arrayList6;
                    }
                    final byte b2 = 3;
                    arrayList12.add(new ᛴᛶᛱᛵ(arrayList2, arrayList, textView11, linearLayout11, i16 / 2, new ᲀᛸᲁᛱ() { // from class: yyds.ᲁᛱᲈᛶ
                        static {
                            NativeUtil.classesInit0(236);
                        }

                        @Override // yyds.ᲀᛸᲁᛱ
                        public final native Object ᲁᲈᲁᛶ(Object obj8);
                    }));
                    i16 = i17;
                }
                for (ᛴᛶᛱᛵ r25 : arrayList12) {
                    ᛷᛷᛳᛸ r26 = new ᛷᛷᛳᛸ();
                    int i18 = Integer.parseInt((String) r25.ᛶᛴᛵᲁ.get(r25.ᲇᛸᛵᛶ));
                    r26.ᛴᛱᛲᛵ = i18;
                    r25.ᲇᛲᛲᛳ.setText((CharSequence) r25.ᲈᛵᲇᛶ.get(i18));
                    r25.ᛸᛲᛵᲁ.setOnClickListener(new ᲈᛶᛱᛳ((Object) r26, (Object) r25, context2, (byte) 17));
                }
                frameLayout.setAlpha(0.0f);
                frameLayout.animate().alpha(1.0f).setDuration(500L).setInterpolator(new DecelerateInterpolator()).start();
                return;
            case 20:
                Toast.makeText((Context) this.ᛲᛲᛸᲈ, (String) this.ᲁᲈᲁᛶ, 0).show();
                return;
            case 21:
                Runnable runnable = (Runnable) this.ᛲᛲᛸᲈ;
                ᛴᛸᛲᛶ r27 = (ᛴᛸᛲᛶ) this.ᲁᲈᲁᛶ;
                try {
                    runnable.run();
                    return;
                } finally {
                    r27.ᛶᛴᛵᲁ();
                }
            case 22:
                ᛳᲈᲁᛲ r28 = (ᛳᲈᲁᛲ) this.ᛲᛲᛸᲈ;
                String str2 = (String) this.ᲁᲈᲁᛶ;
                ᲈᛶᛱᲈ r29 = ᲈᛶᛱᲈ.ᛶᛴᛵᲁ;
                byte b3 = 23;
                try {
                    ᲁᛷᲁᛳ r30 = ᛸᛳᛱ.ᲁᲈᲁᛶ(ᛸᛳᛱ.ᛶᛴᛵᲁ, "getUserSearchByDouyinId", "根据抖音号打开用户主页", 2);
                    if (r30 == null) {
                        ᲀᛵᲀᛵ r31 = ᲀᛵᲀᛵ.ᛶᛴᛵᲁ;
                        r29.getClass();
                        ᲈᛶᛱᲈ.ᲈᛵᲇᛶ.post(new ᲈᲈᲁᲀ(r28, r31, b3));
                        return;
                    }
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    Method method = r30.ᲈᛵᲇᛶ(ᛴᲁᲀᛱ.ᲁᛱᲇᛳ(), null);
                    r29.getClass();
                    obj3 = ᲈᛶᛱᲈ.ᲈᛵᲇᛶ(method, str2);
                    if (obj3 == null) {
                        obj3 = ᲇᛲᲇᛴ.ᛶᛴᛵᲁ;
                    }
                    r29.getClass();
                    ᲈᛶᛱᲈ.ᲈᛵᲇᛶ.post(new ᲈᲈᲁᲀ(r28, obj3, b3));
                    return;
                } catch (Throwable th5) {
                    th = th5;
                    StringBuilder sb = new StringBuilder("抖音号主页查找失败: ");
                    r29.getClass();
                    while (th.getCause() != null && th.getCause() != th && (cause = th.getCause()) != null) {
                        th = cause;
                    }
                    sb.append(th.getClass().getSimpleName());
                    String string = sb.toString();
                    if (string.length() != 0) {
                        int length3 = string.length();
                        while (i < length3) {
                            int i19 = i + 2000;
                            if (i19 > length3) {
                                i19 = length3;
                            }
                            String strSubstring = string.substring(i, i19);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                            i = i19;
                        }
                    }
                    obj3 = ᛳᛶᛴᛶ.ᛶᛴᛵᲁ;
                }
                break;
            case 23:
                ((ᛳᲈᲁᛲ) this.ᛲᛲᛸᲈ).ᲁᲈᲁᛶ((ᛳᛷᲁᛱ) this.ᲁᲈᲁᛶ);
                return;
            case 24:
                ᲈᲁᛴᛳ r32 = (ᲈᲁᛴᛳ) this.ᛲᛲᛸᲈ;
                ᛷᛷᲈᛸ r33 = (ᛷᛷᲈᛸ) this.ᲁᲈᲁᛶ;
                int[] iArr2 = new int[2];
                ((LinearLayout) r32.ᛴᛱᛲᛵ).getLocationOnScreen(iArr2);
                r33.ᲀᛵᛵᲁ(iArr2[0], iArr2[1]);
                return;
            case 25:
                WardDatabase wardDatabase = (WardDatabase) this.ᛲᛲᛸᲈ;
                List list6 = (List) this.ᲁᲈᲁᛶ;
                wardDatabase.ᲁᛱᲇᛳ().ᛶᛴᛵᲁ();
                if (list6.isEmpty()) {
                    return;
                }
                ᲈᲀᲇᛳ r34 = wardDatabase.ᲁᛱᲇᛳ();
                r34.getClass();
                ᛸᛴᛷᛷ.ᛸᛳᛶᲁ(r34.ᛶᛴᛵᲁ, new ᛵᛸᲈᲈ(r34, list6));
                return;
            default:
                ᛸᛴᲈᲀ r35 = (ᛸᛴᲈᲀ) this.ᛲᛲᛸᲈ;
                ᲀᲇᛷᛶ r36 = (ᲀᲇᛷᛶ) this.ᲁᲈᲁᛶ;
                if (r35.ᲁᲈᲁᛶ) {
                    return;
                }
                r35.ᛸᛳᛱᛷ = r36;
                r36.ᛶᛴᛵᲁ(r35);
                return;
        }
    }
}
