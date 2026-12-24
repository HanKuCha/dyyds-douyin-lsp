package yyds;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import com.android.app.CustomRecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛳᛷᲁᲈ {
    public static final ᛳᛷᲁᲈ ᛶᛴᛵᲁ = new ᛳᛷᲁᲈ();
    public static volatile ᛳᲈᲁᛲ ᲈᛵᲇᛶ;

    public static final void ᛲᛲᛸᲈ(ᲁᲀᛵᲇ r3, ᛶᲀᛳᛲ r4) {
        String str;
        ArrayList arrayList = ᛸᛲᛵᲁ(r4);
        TextView textView = r3.ᛲᲀᛳᛶ;
        if (arrayList.isEmpty()) {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-337039513358336L);
        } else {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-337060988194816L) + arrayList.size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-337078168064000L);
        }
        textView.setText(str);
    }

    public static final void ᛴᛱᛲᛵ(ᛶᲀᛳᛲ r9, ᲁᲀᛵᲇ r10, ᛶᲀᛳᛲ r11, ᛶᲀᛳᛲ r12, Context context) {
        boolean z = (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r9.ᛴᛱᛲᛵ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-337464715120640L)) || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r9.ᛴᛱᛲᛵ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-337490484924416L))) ? false : true;
        TextView textView = r10.ᲇᲈᛷᲈ;
        Switch r3 = r10.ᛸᛴᲈᛳ;
        EditText editText = r10.ᛶᛲᲁᲀ;
        ᲁᲇᛵᛱ r5 = ᲁᲇᛵᛱ.ᛶᛴᛵᲁ;
        String str = (String) r9.ᛴᛱᛲᛵ;
        r5.getClass();
        textView.setText(ᲁᲇᛵᛱ.ᛶᛴᛵᲁ(str));
        r10.ᛵᛷᛶ.setVisibility((ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r9.ᛴᛱᛲᛵ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-337516254728192L)) || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r9.ᛴᛱᛲᛵ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-337542024531968L))) ? 0 : 8);
        r10.ᲁᛵᲀᛵ.setVisibility((ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r9.ᛴᛱᛲᛵ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-337567794335744L)) || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r9.ᛴᛱᛲᛵ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-337593564139520L))) ? 0 : 8);
        editText.setEnabled(z);
        editText.setAlpha(z ? 1.0f : 0.5f);
        r3.setEnabled(z);
        r10.ᛸᛳᛶᲁ.setVisibility((z && r3.isChecked()) ? 0 : 8);
        ᛲᛲᛸᲈ(r10, r11);
        ᲁᲈᲁᛶ(r10, r12);
        ᲇᛸᛵᛶ(context, r12, r10);
    }

    public static final void ᛶᛲᲁᲀ(TextView textView, CustomRecyclerView customRecyclerView, LinearLayout linearLayout, Context context) {
        List list = ᛵᛷᛳᛵ.ᲇᛲᛲᛳ();
        textView.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-336914959306752L) + list.size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-336927844208640L));
        if (list.isEmpty()) {
            customRecyclerView.setVisibility(8);
            linearLayout.setVisibility(0);
            return;
        }
        customRecyclerView.setVisibility(0);
        linearLayout.setVisibility(8);
        ᲇᲀᲇᛸ r1 = new ᲇᲀᲇᛸ(context, new ᛶᛸᛶᛳ((byte) 0, context, linearLayout, textView, customRecyclerView), new ᛶᛸᛶᛳ((byte) 1, context, linearLayout, textView, customRecyclerView));
        customRecyclerView.setAdapter(r1);
        r1.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ(list, null);
    }

    public static int ᛶᛴᛵᲁ(Context context, int i) {
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static final void ᛷᲈᛸᲀ(ᛶᲀᛳᛲ r3, ᲇᲇᛱᛱ r4, ᛳᲇᲁᛱ r5, TextView textView, CustomRecyclerView customRecyclerView, TextView textView2, List list, LinkedHashSet linkedHashSet, List list2, boolean z) {
        String str;
        if (list2 != null) {
            r3.ᛴᛱᛲᛵ = list2;
            r4.ᛴᛱᛲᛵ = z || !list2.isEmpty();
        }
        List list3 = ᲈᛴᛱᛵ.ᛵᲈᛲᛴ(r5.ᲁᲈᲁᛶ);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list3) {
            if (linkedHashSet.contains(((ᛳᛵᛳ) obj).ᲇᛲᛲᛳ())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = ᲈᛴᛱᛵ.ᲈᛵᛷᛶ(ᲈᛴᛱᛵ.ᲈᛵᛷᛶ(list, arrayList), (Iterable) r3.ᛴᛱᛲᛵ);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(((ᛳᛵᛳ) obj2).ᲈᛵᲇᛶ())) {
                arrayList3.add(obj2);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList3) {
            if (hashSet.add(((ᛳᛵᛳ) obj3).ᲇᛲᛲᛳ())) {
                arrayList4.add(obj3);
            }
        }
        r5.ᛸᛳᛱᛷ(arrayList4);
        textView.setVisibility(arrayList4.isEmpty() ? 0 : 8);
        customRecyclerView.setVisibility(arrayList4.isEmpty() ? 8 : 0);
        if (!r4.ᛴᛱᛲᛵ) {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-340668760723456L);
        } else if (arrayList4.isEmpty()) {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-340711710396416L);
        } else {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-340750365102080L) + ((List) r3.ᛴᛱᛲᛵ).size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-340763250003968L);
        }
        textView2.setText(str);
        if (arrayList4.isEmpty()) {
            textView.setText(r4.ᛴᛱᛲᛵ ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-340784724840448L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-340814789611520L));
        }
    }

    public static final ArrayList ᛸᛲᛵᲁ(ᛶᲀᛳᛲ r5) {
        ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
        String str = ᛵᛸᛶᛳ.ᲁᛱᲇᛳ();
        Iterable iterable = (Iterable) r5.ᛴᛱᛲᛵ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            ᛳᛵᛳ r3 = (ᛳᛵᛳ) obj;
            String str2 = r3.ᛸᛲᛵᲁ();
            if (str2 == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2) || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r3.ᛸᛲᛵᲁ(), str)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static void ᛸᛳᛱᛷ(Context context, final List list, Integer num, String str, String str2, ᲀᛸᲁᛱ r22) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335944296697856L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335978656436224L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-336051670880256L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-336077440684032L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-336128980291584L);
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context);
        List list2 = ᲈᛴᛱᛵ.ᲇᲀᛵᛴ(list, num != null ? num.intValue() : Integer.MAX_VALUE);
        final LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((ᛳᛵᛳ) it.next()).ᲇᛲᛲᛳ());
        }
        View viewInflate = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(context).inflate(1712062540, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(1711867259);
        TextView textView2 = (TextView) viewInflate.findViewById(1711867252);
        final TextView textView3 = (TextView) viewInflate.findViewById(1711867255);
        TextView textView4 = (TextView) viewInflate.findViewById(1711867258);
        final TextView textView5 = (TextView) viewInflate.findViewById(1711867253);
        ImageView imageView = (ImageView) viewInflate.findViewById(1711866573);
        TextView textView6 = (TextView) viewInflate.findViewById(1711866103);
        TextView textView7 = (TextView) viewInflate.findViewById(1711866104);
        final CustomRecyclerView customRecyclerView = (CustomRecyclerView) viewInflate.findViewById(1711866879);
        textView.setText(str);
        textView2.setText(str2);
        final ᛳᲇᲁᛱ r0 = new ᛳᲇᲁᛱ(context, linkedHashSet, num, new ᛸᛶᛷᲀ(textView4, textView7, num), (ᛶᛸᲁᛴ) null, 48);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(4);
        customRecyclerView.setLayoutManager(gridLayoutManager);
        customRecyclerView.setAdapter(r0);
        customRecyclerView.setHasFixedSize(true);
        ᲁᲈᛳᛸ(textView4, textView7, num, linkedHashSet.size());
        final ᛶᲀᛳᛲ r4 = new ᛶᲀᛳᛲ();
        r4.ᛴᛱᛲᛵ = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        final ᲇᲇᛱᛱ r5 = new ᲇᲇᛱᛱ();
        ᛷᲈᛸᲀ(r4, r5, r0, textView5, customRecyclerView, textView3, list, linkedHashSet, null, false);
        Dialog dialog = new Dialog(context, R.style.Theme.Translucent.NoTitleBar);
        dialog.setContentView(viewInflate);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setLayout(-1, (int) (context.getResources().getDisplayMetrics().heightPixels * 0.85f));
            window.setWindowAnimations(R.style.Animation.InputMethod);
            window.setBackgroundDrawableResource(R.color.transparent);
        }
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        imageView.setOnClickListener(new ᛶᛱᛳᛸ(dialog, (byte) 14));
        textView6.setOnClickListener(new ᛶᛱᛳᛸ(dialog, (byte) 12));
        textView7.setOnClickListener(new ᛲᲈᲁᛷ((Object) r22, (Object) r0, (Object) dialog, (Object) linkedHashSet, (byte) 9));
        dialog.show();
        final Handler handler = new Handler(Looper.getMainLooper());
        ᛸᛶᲇᲇ r1 = ᲈᛳᛷᛷ.ᛸᛲᛵᲁ();
        ᛳᛶᲈᲇ r2 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
        final ᛲᲁᲇᛱ r6 = ᲀᛷᛷᛱ.ᛶᛴᛵᲁ(ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(r1, ᛷᲀᛸᛱ.ᛲᛲᛸᲈ));
        final ᲇᲇᛱᛱ r10 = new ᲇᲇᛱᛱ();
        final ᛶᲀᛳᛲ r13 = new ᛶᲀᛳᛲ();
        final ᛶᲀᛳᛲ r12 = new ᛶᲀᛳᛲ();
        ᛵᛸᛶᛳ r3 = ᛵᛸᛶᛳ.ᛶᛴᛵᲁ;
        ᛷᛲᲁᛶ r7 = new ᛷᛲᲁᛶ() { // from class: yyds.ᛸᲁᲀᲇ
            @Override // yyds.ᛷᛲᲁᛶ
            public final Object ᲈᛵᲇᛶ() {
                final Handler handler2 = handler;
                final TextView textView8 = textView5;
                final TextView textView9 = textView3;
                final CustomRecyclerView customRecyclerView2 = customRecyclerView;
                final LinkedHashSet linkedHashSet2 = linkedHashSet;
                final List list3 = list;
                final ᛲᲁᲇᛱ r8 = r6;
                final ᛳᲇᲁᛱ r9 = r0;
                final ᲇᲇᛱᛱ r11 = r10;
                final ᲇᲇᛱᛱ r14 = r5;
                final ᛶᲀᛳᛲ r15 = r12;
                final ᛶᲀᛳᛲ r16 = r13;
                final ᛶᲀᛳᛲ r17 = r4;
                handler2.post(new Runnable() { // from class: yyds.ᛷᲇᛲᛸ
                    @Override // java.lang.Runnable
                    public final void run() {
                        ᲇᲇᛱᛱ r18 = r11;
                        if (r18.ᛴᛱᛲᛵ) {
                            return;
                        }
                        ᛶᲀᛳᛲ r19 = r15;
                        Runnable runnable = (Runnable) r19.ᛴᛱᛲᛵ;
                        if (runnable != null) {
                            handler2.removeCallbacks(runnable);
                        }
                        r19.ᛴᛱᛲᛵ = null;
                        ᛳᛷᲁᲈ.ᲀᛵᛵᲁ(r16, r8, r18, r17, r14, r9, textView8, customRecyclerView2, textView9, list3, linkedHashSet2, true);
                    }
                });
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            }
        };
        r3.getClass();
        ᲀᛸᛵ r8 = ᛵᛸᛶᛳ.ᛵᛸᛵᛴ(r7);
        ᲀᛵᛵᲁ(r13, r6, r10, r4, r5, r0, textView5, customRecyclerView, textView3, list, linkedHashSet, false);
        ᛵᛸᛶᛳ.ᛷᲀᛴᛱ(false);
        Runnable runnable = (Runnable) r12.ᛴᛱᛲᛵ;
        if (runnable != null) {
            handler.removeCallbacks(runnable);
        }
        ᲈᲇᛶᲁ r9 = new ᲈᲇᛶᲁ(r12, r10, r13, r6, r4, r5, r0, textView5, customRecyclerView, textView3, list, linkedHashSet);
        handler.postDelayed(r9, 8000L);
        r12.ᛴᛱᛲᛵ = r9;
        customRecyclerView.ᛸᛳᛱᛷ(new ᲁᲇᛷᛳ(r0, gridLayoutManager, new ᲀᛴᛳᛷ(), r12, handler, r10, r13, r6, r4, r5, textView5, customRecyclerView, textView3, list, linkedHashSet));
        dialog.setOnDismissListener(new ᛳᲀᲇ(r10, r8, r12, handler, r6));
    }

    public static final void ᲀᛵᛵᲁ(ᛶᲀᛳᛲ r14, ᛲᲁᲇᛱ r15, ᲇᲇᛱᛱ r16, ᛶᲀᛳᛲ r17, ᲇᲇᛱᛱ r18, ᛳᲇᲁᛱ r19, TextView textView, CustomRecyclerView customRecyclerView, TextView textView2, List list, LinkedHashSet linkedHashSet, boolean z) {
        ᛵᛳᛵᛶ r0 = (ᛵᛳᛵᛶ) r14.ᛴᛱᛲᛵ;
        if (r0 != null) {
            r0.ᲇᛲᛲᛳ(null);
        }
        r14.ᛴᛱᛲᛵ = ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, r15, new ᛳᛳᛷᛶ(r16, z, r17, r18, r19, textView, customRecyclerView, textView2, list, linkedHashSet, null));
    }

    public static final void ᲁᲈᛳᛸ(TextView textView, TextView textView2, Integer num, int i) {
        String str;
        textView.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-340582861377536L) + i + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-340600041246720L));
        if (num == null || num.intValue() != 1 || i <= 0) {
            str = (num == null || num.intValue() != 1) ? ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-340651580854272L)), i, (char) 65289) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-340638695952384L);
        } else {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-340612926148608L);
        }
        textView2.setText(str);
    }

    public static final void ᲁᲈᲁᛶ(ᲁᲀᛵᲇ r8, ᛶᲀᛳᛲ r9) {
        String str;
        String str2;
        TextView textView = r8.ᲁᛵᛵᛶ;
        if (((List) r9.ᛴᛱᛲᛵ).isEmpty()) {
            str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-337134002638848L);
        } else {
            ᛵᛶᛴᛱ r0 = ᛵᛶᛴᛱ.ᛶᛴᛵᲁ;
            Iterator it = ((Iterable) r9.ᛴᛱᛲᛵ).iterator();
            long j = 0;
            while (it.hasNext()) {
                j += ((ᛷᲇᲁᲇ) it.next()).ᛸᛲᛵᲁ();
            }
            r0.getClass();
            if (j <= 0) {
                str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-949407360487424L);
            } else {
                double d = j / 1024.0d;
                if (d < 1024.0d) {
                    str = String.format(Locale.ROOT, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-949411655454720L), Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-949441720225792L);
                } else {
                    str = String.format(Locale.ROOT, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-949493259833344L), Arrays.copyOf(new Object[]{Double.valueOf(d / 1024.0d)}, 1));
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-949523324604416L);
                }
            }
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
                str = null;
            }
            String str3 = str != null ? ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-337155477475328L)), str, (char) 65289) : null;
            if (str3 == null) {
                str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-337172657344512L);
            }
            StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-337176952311808L));
            sb.append(((List) r9.ᛴᛱᛲᛵ).size());
            sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-337194132180992L));
            sb.append(str3);
            str2 = ᲁᛴᛸᛱ.ᛶᛲᲁᲀ(-337207017082880L, sb);
        }
        textView.setText(str2);
    }

    public static void ᲇᛲᛲᛳ(Context context, ᲀᛷᛶᛳ r46, ᛷᛲᲁᛶ r47) {
        Button button;
        TextView textView;
        TextView textView2;
        View viewInflate = ᲁᛸᛵᛴ.ᛸᛲᛵᲁ(ᛴᲁᲀᛱ.ᛶᛴᛵᲁ, context, context).inflate(1712062539, (ViewGroup) new RelativeLayout(context), false);
        int i = 1711866093;
        Button button2 = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866093);
        if (button2 != null) {
            i = 1711866101;
            Button button3 = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866101);
            if (button3 != null) {
                i = 1711866140;
                Button button4 = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866140);
                if (button4 != null) {
                    i = 1711866384;
                    EditText editText = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866384);
                    if (editText != null) {
                        i = 1711866385;
                        EditText editText2 = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866385);
                        if (editText2 != null) {
                            i = 1711866390;
                            EditText editText3 = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866390);
                            if (editText3 != null) {
                                i = 1711866392;
                                EditText editText4 = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866392);
                                if (editText4 != null) {
                                    i = 1711866401;
                                    EditText editText5 = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866401);
                                    if (editText5 != null) {
                                        i = 1711866406;
                                        EditText editText6 = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866406);
                                        if (editText6 != null) {
                                            i = 1711866408;
                                            EditText editText7 = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866408);
                                            if (editText7 != null) {
                                                i = 1711866409;
                                                EditText editText8 = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866409);
                                                if (editText8 != null) {
                                                    i = 1711866631;
                                                    LinearLayout linearLayout = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866631);
                                                    if (linearLayout != null) {
                                                        i = 1711866640;
                                                        LinearLayout linearLayout2 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866640);
                                                        if (linearLayout2 != null) {
                                                            i = 1711866641;
                                                            LinearLayout linearLayout3 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866641);
                                                            if (linearLayout3 != null) {
                                                                i = 1711866643;
                                                                LinearLayout linearLayout4 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866643);
                                                                if (linearLayout4 != null) {
                                                                    i = 1711866910;
                                                                    HorizontalScrollView horizontalScrollView = (HorizontalScrollView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866910);
                                                                    if (horizontalScrollView != null) {
                                                                        i = 1711867058;
                                                                        Switch r23 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867058);
                                                                        if (r23 != null) {
                                                                            i = 1711867060;
                                                                            Switch r24 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867060);
                                                                            if (r24 != null) {
                                                                                i = 1711867266;
                                                                                TextView textView3 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867266);
                                                                                if (textView3 != null) {
                                                                                    i = 1711867270;
                                                                                    TextView textView4 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867270);
                                                                                    if (textView4 != null) {
                                                                                        i = 1711867283;
                                                                                        TextView textView5 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867283);
                                                                                        if (textView5 != null) {
                                                                                            i = 1711867287;
                                                                                            TextView textView6 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867287);
                                                                                            if (textView6 != null) {
                                                                                                i = 1711867288;
                                                                                                TextView textView7 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867288);
                                                                                                if (textView7 != null) {
                                                                                                    i = 1711867322;
                                                                                                    TextView textView8 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867322);
                                                                                                    if (textView8 != null) {
                                                                                                        i = 1711867323;
                                                                                                        TextView textView9 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867323);
                                                                                                        if (textView9 != null) {
                                                                                                            LinearLayout linearLayout5 = (LinearLayout) viewInflate;
                                                                                                            ᲁᲀᛵᲇ r3 = new ᲁᲀᛵᲇ(linearLayout5, button2, button3, button4, editText, editText2, editText3, editText4, editText5, editText6, editText7, editText8, linearLayout, linearLayout2, linearLayout3, linearLayout4, horizontalScrollView, r23, r24, textView3, textView4, textView5, textView6, textView7, textView8, textView9);
                                                                                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335553454673920L);
                                                                                                            Dialog dialog = new Dialog(context, R.style.Theme.Translucent.NoTitleBar);
                                                                                                            dialog.setContentView(linearLayout5);
                                                                                                            Window window = dialog.getWindow();
                                                                                                            if (window != null) {
                                                                                                                window.setGravity(80);
                                                                                                                window.setLayout(-1, (int) (((double) context.getResources().getDisplayMetrics().heightPixels) * 0.85d));
                                                                                                                window.setWindowAnimations(R.style.Animation.InputMethod);
                                                                                                            }
                                                                                                            dialog.setCancelable(true);
                                                                                                            Window window2 = dialog.getWindow();
                                                                                                            if (window2 != null) {
                                                                                                                window2.setBackgroundDrawableResource(R.color.transparent);
                                                                                                            }
                                                                                                            Map map = ᛲᲈᛴᛵ.ᲁᲈᛳᛸ(new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335609289248768L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335617879183360L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335630764085248L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335639354019840L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335652238921728L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335660828856320L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335673713758208L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335682303692800L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335695188594688L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335703778529280L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335716663431168L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335725253365760L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335746728202240L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335755318136832L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335768203038720L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335776792973312L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335789677875200L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335798267809792L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335811152711680L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335819742646272L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335836922515456L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335845512450048L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335858397351936L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335866987286528L)));
                                                                                                            ᛶᲀᛳᛲ r1 = new ᛶᲀᛳᛲ();
                                                                                                            r1.ᛴᛱᛲᛵ = new ArrayList();
                                                                                                            ᛶᲀᛳᛲ r2 = new ᛶᲀᛳᛲ();
                                                                                                            ᲀᛴᛶᛴ r4 = ᲀᛴᛶᛴ.ᲁᲈᲁᛶ;
                                                                                                            r2.ᛴᛱᛲᛵ = r4;
                                                                                                            ᛶᲀᛳᛲ r5 = new ᛶᲀᛳᛲ();
                                                                                                            ᲁᲇᛵᛱ r21 = ᲁᲇᛵᛱ.ᛶᛴᛵᲁ;
                                                                                                            String str = r46 != null ? r46.ᲈᛵᲇᛶ() : null;
                                                                                                            r21.getClass();
                                                                                                            r5.ᛴᛱᛲᛵ = ᲁᲇᛵᛱ.ᲈᛵᲇᛶ(str);
                                                                                                            ᛶᲀᛳᛲ r8 = new ᛶᲀᛳᛲ();
                                                                                                            List list = r46 != null ? r46.ᲇᛸᛵᛶ() : null;
                                                                                                            ᛶᛳᛲᲇ r25 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                                                                                                            r8.ᛴᛱᛲᛵ = new ArrayList(list == null ? r25 : list);
                                                                                                            ᛶᲀᛳᛲ r6 = new ᛶᲀᛳᛲ();
                                                                                                            List list2 = r46 != null ? r46.ᛷᲈᛸᲀ() : null;
                                                                                                            if (list2 == null) {
                                                                                                                list2 = r25;
                                                                                                            }
                                                                                                            r6.ᛴᛱᛲᛵ = new ArrayList(list2);
                                                                                                            if (r46 != null) {
                                                                                                                editText3.setText(r46.ᲁᲈᛳᛸ());
                                                                                                                editText2.setText(String.valueOf(r46.ᛸᛲᛵᲁ()));
                                                                                                                editText.setText(String.valueOf(r46.ᲇᛲᛲᛳ()));
                                                                                                                List list3 = r46.ᛶᛲᲁᲀ();
                                                                                                                editText5.setText(list3 != null ? ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(list3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335884167155712L), null, null, null, 62) : null);
                                                                                                                Boolean bool = r46.ᲁᛱᲇᛳ();
                                                                                                                Boolean bool2 = Boolean.TRUE;
                                                                                                                r24.setChecked(ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool, bool2));
                                                                                                                String str2 = r46.ᛲᛴᲁᛷ();
                                                                                                                if (str2 == null) {
                                                                                                                    str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335892757090304L);
                                                                                                                }
                                                                                                                editText6.setText(str2);
                                                                                                                editText6.setEnabled(ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r46.ᲁᛱᲇᛳ(), bool2));
                                                                                                                String str3 = r46.ᲇᲈᛱᛵ();
                                                                                                                if (str3 != null && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str3)) {
                                                                                                                    editText8.setText(r46.ᲇᲈᛱᛵ());
                                                                                                                }
                                                                                                                String str4 = r46.ᛴᛱᛲᛵ();
                                                                                                                if (str4 != null && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4)) {
                                                                                                                    editText7.setText(r46.ᛴᛱᛲᛵ());
                                                                                                                }
                                                                                                                Boolean bool3 = r46.ᛵᛷᛶ();
                                                                                                                r23.setChecked(bool3 != null ? bool3.booleanValue() : false);
                                                                                                                linearLayout2.setVisibility(ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r46.ᛵᛷᛶ(), bool2) ? 0 : 8);
                                                                                                                List list4 = r46.ᛲᛲᛸᲈ();
                                                                                                                r1.ᛴᛱᛲᛵ = list4 != null ? new ArrayList(list4) : new ArrayList();
                                                                                                                editText4.setText(r46.ᛸᛳᛱᛷ());
                                                                                                                ᲀᛴᛶᛴ r0 = r46.ᲁᲈᲁᛶ();
                                                                                                                if (r0 == null) {
                                                                                                                    r0 = r4;
                                                                                                                }
                                                                                                                r2.ᛴᛱᛲᛵ = r0;
                                                                                                                if (((Collection) r1.ᛴᛱᛲᛵ).isEmpty()) {
                                                                                                                    textView2 = textView5;
                                                                                                                } else {
                                                                                                                    Iterable iterable = (Iterable) r1.ᛴᛱᛲᛵ;
                                                                                                                    ArrayList arrayList = new ArrayList();
                                                                                                                    Iterator it = iterable.iterator();
                                                                                                                    while (it.hasNext()) {
                                                                                                                        String str5 = (String) map.get((String) it.next());
                                                                                                                        if (str5 != null) {
                                                                                                                            arrayList.add(str5);
                                                                                                                        }
                                                                                                                    }
                                                                                                                    textView2 = textView5;
                                                                                                                    textView2.setText(ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(arrayList, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335897052057600L), null, null, null, 62));
                                                                                                                    textView2.setTextColor(context.getResources().getColor(1711669369, null));
                                                                                                                }
                                                                                                                textView = textView3;
                                                                                                                textView.setText(((ᲀᛴᛶᛴ) r2.ᛴᛱᛲᛵ).ᛴᛱᛲᛵ);
                                                                                                                button = button3;
                                                                                                                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r46.ᲀᛵᛵᲁ(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335909936959488L))) {
                                                                                                                    button.setVisibility(0);
                                                                                                                }
                                                                                                            } else {
                                                                                                                button = button3;
                                                                                                                textView = textView3;
                                                                                                                textView2 = textView5;
                                                                                                            }
                                                                                                            ᛴᛱᛲᛵ(r5, r3, r8, r6, context);
                                                                                                            r3.ᲇᲈᛷᲈ.setOnClickListener(new ᲇᲈᛷᲈ((Object) r5, (Object) context, (Object) r3, (Object) r8, (Object) r6, (byte) 7));
                                                                                                            r3.ᲇᲀᛴᛸ.setOnClickListener(new ᲀᲀᛴᛷ(context, r8, r3));
                                                                                                            r3.ᛱᛸᛷᛸ.setOnClickListener(new ᲀᲀᛴᛷ(r6, r3, context));
                                                                                                            r3.ᛸᛴᲈᛳ.setOnCheckedChangeListener(new ᛴᛱᛲᛵ(r3, r5, (byte) 1));
                                                                                                            r3.ᲁᛱᲇᛳ.setEnabled(r24.isChecked());
                                                                                                            r24.setOnCheckedChangeListener(new ᛲᲀᛴᛷ(r3, (byte) 2));
                                                                                                            textView2.setOnClickListener(new ᛲᲈᲁᛷ(map, r1, context, r3, (byte) 10, false));
                                                                                                            textView.setOnClickListener(new ᲀᲀᛴᛷ(r2, context, r3));
                                                                                                            r3.ᛲᛲᛸᲈ.setOnClickListener(new ᛶᛱᛳᛸ(dialog, (byte) 13));
                                                                                                            button.setOnClickListener(new ᛲᲈᲁᛷ(context, (Object) r46, (Object) dialog, (Object) r47, (byte) 11));
                                                                                                            r3.ᲁᲈᲁᛶ.setOnClickListener(new ᛱᛸᲁᛷ(r3, r5, r6, r46, r1, r2, r8, context, dialog, r47));
                                                                                                            dialog.setOnShowListener(new ᛸᛴᲈᛳ(dialog, (byte) 3));
                                                                                                            dialog.setOnDismissListener(new ᲈᛴᛱᲇ(dialog, (byte) 3));
                                                                                                            dialog.show();
                                                                                                            return;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1437882580996096L).concat(viewInflate.getResources().getResourceName(i)));
    }

    public static final void ᲇᛸᛵᛶ(Context context, ᛶᲀᛳᛲ r18, ᲁᲀᛵᲇ r19) {
        LinearLayout linearLayout = r19.ᲈᛶᛱᛳ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-337378815774720L);
        linearLayout.removeAllViews();
        int i = 8;
        r19.ᛵᲇᛴᲇ.setVisibility(((List) r18.ᛴᛱᛲᛵ).isEmpty() ? 8 : 0);
        int i2 = ᛶᛴᛵᲁ(context, 76);
        for (ᛷᲇᲁᲇ r8 : (Iterable) r18.ᛴᛱᛲᛵ) {
            FrameLayout frameLayout = new FrameLayout(context);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i2, i2);
            layoutParams.setMarginEnd(ᛶᛴᛵᲁ(context, i));
            frameLayout.setLayoutParams(layoutParams);
            ImageView imageView = new ImageView(context);
            imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            ᛵᛵᛱᲈ r11 = com.bumptech.glide.ᛶᛴᛵᲁ.ᲇᛸᛵᛶ(imageView);
            File file = new File(r8.ᲇᛲᛲᛳ());
            r11.getClass();
            new ᛱᲁᛸᲇ(r11.ᛴᛱᛲᛵ, r11, Drawable.class, r11.ᛲᛲᛸᲈ).ᲇᲀᛴᛸ(file).ᛶᛴᛵᲁ(new ᲁᛸᲁᛳ().ᲁᛵᲀᛵ(new ᛸᲇᛳᲁ(new ᛲᛳᲇᛷ(), new ᲈᛳᛱᛵ(ᛶᛴᛵᲁ(context, 10))), true)).ᛳᲈᲁᛲ(imageView);
            imageView.setOnClickListener(new ᛲᛲᛸᲈ(context, r8, (byte) 16));
            TextView textView = new TextView(context);
            int i3 = ᛶᛴᛵᲁ(context, 20);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i3, i3);
            layoutParams2.gravity = 8388661;
            layoutParams2.topMargin = ᛶᛴᛵᲁ(context, 4);
            layoutParams2.setMarginEnd(ᛶᛴᛵᲁ(context, 4));
            textView.setLayoutParams(layoutParams2);
            textView.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-337456125186048L));
            textView.setTextSize(12.0f);
            textView.setGravity(17);
            textView.setTextColor(-1);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(-1728053248);
            textView.setBackground(gradientDrawable);
            textView.setOnClickListener(new ᛲᲈᲁᛷ(context, r19, r8, r18));
            frameLayout.addView(imageView);
            frameLayout.addView(textView);
            linearLayout.addView(frameLayout);
            i = 8;
        }
    }

    public static final void ᲈᛵᲇᛶ(ᛶᲀᛳᛲ r7, ᛶᲀᛳᛲ r8, ᛶᲀᛳᛲ r9, ᛶᲀᛳᛲ r10, ᛶᲀᛳᛲ r11, ᛵᲈᛸᛸ r12) {
        ᛳᛴᛶᛲ r13;
        List list = ᛵᛷᛳᛵ.ᲈᛵᲇᛶ();
        String str = (String) r8.ᛴᛱᛲᛵ;
        String str2 = (String) r9.ᛴᛱᛲᛵ;
        String str3 = (String) r10.ᛴᛱᛲᛵ;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            ᲈᛶᛶᛱ r4 = (ᲈᛶᛶᛱ) next;
            boolean z = str.length() == 0 || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(r4.ᛸᛳᛱᛷ(), str, true) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(r4.ᛷᲈᛸᲀ(), str, true);
            boolean zEquals = str2 == null ? true : r4.ᲀᛵᛵᲁ().ᛴᛱᛲᛵ.equals(str2);
            boolean z2 = str3 != null ? ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r4.ᲇᛸᛵᛶ(), str3) : true;
            if (z && zEquals && z2) {
                arrayList.add(next);
            }
        }
        r7.ᛴᛱᛲᛵ = new ArrayList(arrayList);
        Object obj = r11.ᛴᛱᛲᛵ;
        if (obj == null) {
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-336330843754496L);
            r13 = null;
        } else {
            r13 = (ᛳᛴᛶᛲ) obj;
        }
        r13.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ((List) r7.ᛴᛱᛲᛵ, null);
        boolean zIsEmpty = ((List) r7.ᛴᛱᛲᛵ).isEmpty();
        LinearLayout linearLayout = r12.ᲁᲈᛳᛸ;
        CustomRecyclerView customRecyclerView = r12.ᲁᛱᲇᛳ;
        if (zIsEmpty) {
            customRecyclerView.setVisibility(8);
            linearLayout.setVisibility(0);
        } else {
            customRecyclerView.setVisibility(0);
            linearLayout.setVisibility(8);
        }
    }
}
