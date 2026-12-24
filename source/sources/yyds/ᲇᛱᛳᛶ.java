package yyds;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.IBinder;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲇᛱᛳᛶ implements ᛴᛴᲀᛳ, ᛱᛷᛵᛱ, ᲁᲈᛶᛷ, ᛲᲈᲈᛸ, ᲁᛴᲁᛱ, ᛳᛳᛵᛴ, ᛲᛲᛱᛶ {
    public Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public Object ᲁᲈᲁᛶ;

    /* JADX WARN: Type inference failed for: r6v27, types: [int, short] */
    public ᲇᛱᛳᛶ(String str, String str2, String str3) {
        this.ᛴᛱᛲᛵ = (byte) 29;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-897726019014656L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-897747493851136L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-897786148556800L);
        ᲈᛳᲁᲀ r0 = new ᲈᛳᲁᲀ(str, str2, str3);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-897695954243584L);
        this.ᛲᛲᛸᲈ = r0;
        this.ᲁᲈᲁᛶ = new ᛷᲀᛲᛶ(new ᲈᲇᲀᛶ((byte) 4));
        ᲁᛴᛷᛳ r3 = ᛳᲈᲁᛲ();
        ᛷᛳᛱᲁ r4 = r3.ᛶᛴᛵᲁ;
        r4.getClass();
        ᛸᛴᛶᲇ r5 = new ᛸᛴᛶᲇ();
        r5.ᛶᛴᛵᲁ = r4.ᛶᛴᛵᲁ;
        r5.ᲈᛵᲇᛶ = r4.ᲇᲀᛴᛸ;
        ᲁᛱᛶᛶ.ᛳᲁᲇ(r4.ᲈᛵᲇᛶ, r5.ᲇᛲᛲᛳ);
        ᲁᛱᛶᛶ.ᛳᲁᲇ(r4.ᲇᛲᛲᛳ, r5.ᛸᛲᛵᲁ);
        r5.ᲇᛸᛵᛶ = r4.ᛸᛲᛵᲁ;
        r5.ᛴᛱᛲᛵ = r4.ᲇᛸᛵᛶ;
        r5.ᛲᛲᛸᲈ = r4.ᛴᛱᛲᛵ;
        r5.ᛸᛳᛱᛷ = r4.ᲁᲈᲁᛶ;
        r5.ᲀᛵᛵᲁ = r4.ᛸᛳᛱᛷ;
        r5.ᛷᲈᛸᲀ = r4.ᲀᛵᛵᲁ;
        r5.ᲁᲈᛳᛸ = r4.ᛷᲈᛸᲀ;
        r5.ᛶᛲᲁᲀ = r4.ᲁᲈᛳᛸ;
        r5.ᲁᛱᲇᛳ = r4.ᛶᛲᲁᲀ;
        r5.ᛲᛴᲁᛷ = r4.ᲁᛱᲇᛳ;
        r5.ᲇᲈᛱᛵ = r4.ᛲᛴᲁᛷ;
        r5.ᛵᛷᛶ = r4.ᲇᲈᛱᛵ;
        r5.ᛸᛳᛶᲁ = r4.ᛵᛷᛶ;
        r5.ᲁᛵᲀᛵ = r4.ᛸᛳᛶᲁ;
        r5.ᲈᛶᛱᛳ = r4.ᲁᛵᲀᛵ;
        r5.ᛵᲇᛴᲇ = r4.ᲈᛶᛱᛳ;
        r5.ᛸᛴᲈᛳ = r4.ᛵᲇᛴᲇ;
        r5.ᲈᛴᛱᲇ = r4.ᛸᛴᲈᛳ;
        r5.ᛶᛱᛳᛸ = r4.ᲈᛴᛱᲇ;
        r5.ᲇᲈᛷᲈ = r4.ᛶᛱᛳᛸ;
        r5.ᛳᲈᲁᛲ = r4.ᲇᲈᛷᲈ;
        r5.ᛲᲀᛳᛶ = r4.ᛳᲈᲁᛲ;
        r5.ᲁᛵᛵᛶ = r4.ᛲᲀᛳᛶ;
        r5.ᲇᲀᛴᛸ = r4.ᲁᛵᛵᛶ;
        ᛸᛴᲇ r6 = new ᛸᛴᲇ((byte) 9, false);
        r6.ᛲᛲᛸᲈ = r0.ᲈᛵᲇᛶ;
        r6.ᲁᲈᲁᛶ = r0.ᲇᛲᛲᛳ;
        r5.ᲁᲈᲁᛶ = r6;
        r3.ᛶᛴᛵᲁ = new ᛷᛳᛱᲁ(r5);
    }

    public native ᲇᛱᛳᛶ(ᛱᛴᛴᛵ r1);

    public static final void ᛵᛱᛲᛴ(ᛶᲀᛳᛲ r22, ᲈᲁᛴᛳ r23, ᛶᲀᛳᛲ r24, Context context, int i) {
        ViewOverlay overlay;
        Window window;
        View decorView;
        ᲈᲁᛴᛳ r3 = r23;
        ᛶᲀᛳᛲ r1 = new ᛶᲀᛳᛲ();
        Activity topActivity = ActivityStack.getTopActivity();
        IBinder windowToken = (topActivity == null || (window = topActivity.getWindow()) == null || (decorView = window.getDecorView()) == null) ? null : decorView.getWindowToken();
        ᛵᛸᛶᛳ r8 = ᛵᛸᛶᛳ.ᛶᛴᛵᲁ;
        ᲁᛱᲀᲈ r9 = new ᲁᛱᲀᲈ((Object) r1, (Object) windowToken, (byte) 10);
        r8.getClass();
        ᛵᛸᛶᛳ.ᛲᛴᲁᛷ(r9);
        ViewGroup viewGroup = (ViewGroup) r1.ᛴᛱᛲᛵ;
        if (viewGroup == null) {
            viewGroup = null;
        } else {
            ViewGroup viewGroup2 = ᛴᛵᛲᲈ.ᛷᲈᛸᲀ(viewGroup);
            if (viewGroup2 != null) {
                viewGroup = viewGroup2;
            }
        }
        byte b = 1;
        byte b2 = 0;
        boolean z = viewGroup != null;
        List listSingletonList = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        if (z) {
            ᲀᛷᛳᛷ.ᛶᛴᛵᲁ.getClass();
            ᛶᲁᛵᛷ r12 = new ᛶᲁᛵᛷ(new ᲇᲈᲇᛴ(ᲇᛸᛴᲇ.ᲁᛳᛵᲀ(new ᛵᛴᛲᛷ(ᲈᛵᛵᲇ.ᛸᛸᛶᲈ, b), new ᛳᛱᲈᛴ((byte) 3)), new ᛳᛱᲈᛴ((byte) 4), b2), new ᛳᛱᲈᛴ((byte) 5));
            ᲇᛴᲇᛵ r6 = new ᲇᛴᲇᛵ((byte) 5);
            ArrayList arrayList = ᲇᛸᛴᲇ.ᛲᲁᛷᛶ(r12);
            ᲁᛷᛲᛴ.ᛴᛸᲁᛷ(arrayList, r6);
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                if (it.hasNext()) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(next);
                    while (it.hasNext()) {
                        arrayList2.add(it.next());
                    }
                    listSingletonList = arrayList2;
                } else {
                    listSingletonList = Collections.singletonList(next);
                }
            }
        }
        r22.ᛴᛱᛲᛵ = listSingletonList;
        boolean zIsEmpty = listSingletonList.isEmpty();
        ScrollView scrollView = (ScrollView) r3.ᲇᲈᛱᛵ;
        LinearLayout linearLayout = (LinearLayout) r3.ᲁᲈᲁᛶ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-359442062774272L);
        scrollView.setVisibility(!zIsEmpty ? 0 : 8);
        LinearLayout linearLayout2 = (LinearLayout) r3.ᛲᛲᛸᲈ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-359510782251008L);
        linearLayout2.setVisibility(zIsEmpty ? 0 : 8);
        ((TextView) r3.ᛶᛲᲁᲀ).setText(z ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-359562321858560L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-359596681596928L));
        ((TextView) r3.ᲁᲈᛳᛸ).setText(z ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-359643926237184L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-359716940681216L));
        if (!zIsEmpty) {
            Iterable iterable = (Iterable) r22.ᛴᛱᛲᛵ;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it2 = iterable.iterator();
                do {
                    if (!it2.hasNext()) {
                        r24.ᛴᛱᛲᛵ = null;
                        break;
                    }
                } while (!((ᛱᛱᛷᲀ) it2.next()).ᲇᛸᛵᛶ.equals(r24.ᛴᛱᛲᛵ));
            } else {
                r24.ᛴᛱᛲᛵ = null;
                break;
            }
        } else {
            r24.ᛴᛱᛲᛵ = null;
            linearLayout.removeAllViews();
            GradientDrawable gradientDrawable = ᛸᲁᲇᛱ.ᛴᛱᛲᛵ;
            if (gradientDrawable != null) {
                View view = ᛸᲁᲇᛱ.ᲇᛸᛵᛶ;
                if (view != null && (overlay = view.getOverlay()) != null) {
                    overlay.remove(gradientDrawable);
                }
                ᛸᲁᲇᛱ.ᛴᛱᛲᛵ = null;
                ᛸᲁᲇᛱ.ᲇᛸᛵᛶ = null;
            }
        }
        linearLayout.removeAllViews();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        for (ᛱᛱᛷᲀ r0 : (Iterable) r22.ᛴᛱᛲᛵ) {
            View viewInflate = layoutInflaterFrom.inflate(1712062597, (ViewGroup) linearLayout, false);
            int i2 = 1711866153;
            TextView textView = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866153);
            if (textView != null) {
                i2 = 1711866645;
                if (((LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866645)) != null) {
                    i2 = 1711866939;
                    SeekBar seekBar = (SeekBar) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866939);
                    if (seekBar != null) {
                        i2 = 1711867215;
                        TextView textView2 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867215);
                        if (textView2 != null) {
                            i2 = 1711867292;
                            TextView textView3 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867292);
                            if (textView3 != null) {
                                i2 = 1711867293;
                                TextView textView4 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867293);
                                if (textView4 != null) {
                                    i2 = 1711867294;
                                    TextView textView5 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867294);
                                    if (textView5 != null) {
                                        i2 = 1711867295;
                                        TextView textView6 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867295);
                                        if (textView6 != null) {
                                            TextView textView7 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867296);
                                            if (textView7 != null) {
                                                RelativeLayout relativeLayout = (RelativeLayout) viewInflate;
                                                ᛷᛳᛸᛳ r13 = new ᛷᛳᛸᛳ(relativeLayout, textView, seekBar, textView2, textView3, textView4, textView5, textView6, textView7);
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-359386228199424L);
                                                relativeLayout.setTag(r0);
                                                relativeLayout.setTag(1711867295, r13);
                                                ᲀᛷᛳᛷ r2 = ᲀᛷᛳᛷ.ᛶᛴᛵᲁ;
                                                boolean zEquals = r0.ᲇᛸᛵᛶ.equals(r24.ᛴᛱᛲᛵ);
                                                r2.getClass();
                                                ᲀᛷᛳᛷ.ᛶᛴᛵᲁ(r13, r0, zEquals, i);
                                                relativeLayout.setOnClickListener(new ᛷᛶᛲᛲ(r24, r3, context, i));
                                                textView.setOnClickListener(new ᛵᲇᛳ(r13, r24, r3, context, i));
                                                seekBar.setOnSeekBarChangeListener(new ᛶᛸᛸᲈ(r13, context, r24, i));
                                                linearLayout.addView(relativeLayout);
                                                r3 = r23;
                                            } else {
                                                i2 = 1711867296;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1430778705088512L).concat(viewInflate.getResources().getResourceName(i2)));
            return;
        }
    }

    public static String ᛶᛱᛳᛸ(String str, boolean z) {
        String str2 = ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-898937199792128L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-898945789726720L)), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-898962969595904L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-898971559530496L)), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-898988739399680L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-898997329334272L)), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-899014509203456L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-899023099138048L)), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-899040279007232L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-899048868941824L)), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-899066048811008L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-899074638745600L)), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-899091818614784L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-899100408549376L));
        String str3 = ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(Pattern.compile(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-899117588418560L)).matcher(str2).replaceAll(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-899143358222336L)), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-899151948156928L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-899164833058816L));
        return z ? ᛷᛶᲈᛳ.ᛲᛲᛱᲀ(str3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-899182012928000L)).concat("/") : ᛷᛶᲈᛳ.ᛲᛲᛱᲀ(str3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-899190602862592L));
    }

    public static ᛳᛷᲈᛵ ᛶᛲᲁᲀ(String str, ᛶᲈᛷᛴ... r6) {
        try {
            ᲁᛷᛸᛸ r1 = new ᲁᛷᛸᛸ(str);
            r1.ᛲᲀᛳᛶ();
            boolean z = false;
            if (str.charAt(0) != '$' && str.charAt(0) != '@') {
                r1 = new ᲁᛷᛸᛸ("$.".concat(str));
                r1.ᛲᲀᛳᛶ();
            }
            if (r1.ᛵᲇᛴᲇ('.')) {
                ᛸᛴᲈᛳ("Path must not end with a '.' or '..'");
                throw null;
            }
            return new ᲇᛱᛳᛶ((byte) 7, (Object) r1, (Object) new LinkedList(Arrays.asList(r6)), z).ᲀᛵᛵᲁ();
        } catch (Exception e) {
            if (e instanceof ᲁᛸᲇᛶ) {
                throw ((ᲁᛸᲇᛶ) e);
            }
            throw new ᲁᛸᲇᛶ(e);
        }
    }

    public static final void ᛶᛲᲈᲈ(ᛶᲀᛳᛲ r6, ᛶᲀᛳᛲ r7, ᲈᲁᛴᛳ r8, int i, int i2) {
        if (((List) r6.ᛴᛱᛲᛵ).isEmpty()) {
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-359253084213248L));
            return;
        }
        Iterator it = ((List) r6.ᛴᛱᛲᛵ).iterator();
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                i3 = -1;
                break;
            } else if (((ᛱᛱᛷᲀ) it.next()).ᲇᛸᛵᛶ.equals(r7.ᛴᛱᛲᛵ)) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 == -1) {
            ᛷᲀᛴᛱ(r7, r8, i, (ᛱᛱᛷᲀ) ((List) r6.ᛴᛱᛲᛵ).get(i2 < 0 ? ᛸᲁᛴᛵ.ᛵᛷᛶ((List) r6.ᛴᛱᛲᛵ) : 0));
            return;
        }
        int i4 = i3 + i2;
        if (i4 < 0) {
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-359287443951616L));
        } else if (i4 > ᛸᲁᛴᛵ.ᛵᛷᛶ((List) r6.ᛴᛱᛲᛵ)) {
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-359317508722688L));
        } else {
            ᛷᲀᛴᛱ(r7, r8, i, (ᛱᛱᛷᲀ) ((List) r6.ᛴᛱᛲᛵ).get(i4));
        }
    }

    public static final void ᛷᲀᛴᛱ(ᛶᲀᛳᛲ r8, ᲈᲁᛴᛳ r9, int i, ᛱᛱᛷᲀ r11) {
        Window window;
        View decorView;
        ViewOverlay overlay;
        Activity topActivity = ActivityStack.getTopActivity();
        int i2 = r11.ᛸᛲᛵᲁ;
        String str = r11.ᲇᛲᛲᛳ;
        View view = ᛸᲁᲇᛱ.ᲀᛵᛵᲁ(i2);
        if (topActivity == null || view == null) {
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-359188659703808L).concat(str));
            return;
        }
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-351444833669120L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-351483488374784L);
        if (view.isAttachedToWindow() && view.getWidth() > 0 && view.getHeight() > 0 && (window = topActivity.getWindow()) != null && (decorView = window.getDecorView()) != null) {
            Rect rect = new Rect();
            Rect rect2 = new Rect();
            if (view.getGlobalVisibleRect(rect) && !rect.isEmpty() && decorView.getGlobalVisibleRect(rect2)) {
                int color = topActivity.getColor(1711669384);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(8));
                gradientDrawable.setColor((16777215 & color) | 436207616);
                gradientDrawable.setStroke(ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(2), color);
                int i3 = rect.left;
                int i4 = rect2.left;
                int i5 = rect.top;
                int i6 = rect2.top;
                gradientDrawable.setBounds(i3 - i4, i5 - i6, rect.right - i4, rect.bottom - i6);
                GradientDrawable gradientDrawable2 = ᛸᲁᲇᛱ.ᛴᛱᛲᛵ;
                if (gradientDrawable2 != null) {
                    View view2 = ᛸᲁᲇᛱ.ᲇᛸᛵᛶ;
                    if (view2 != null && (overlay = view2.getOverlay()) != null) {
                        overlay.remove(gradientDrawable2);
                    }
                    ᛸᲁᲇᛱ.ᛴᛱᛲᛵ = null;
                    ᛸᲁᲇᛱ.ᲇᛸᛵᛶ = null;
                }
                decorView.getOverlay().add(gradientDrawable);
                ᛸᲁᲇᛱ.ᲇᛸᛵᛶ = decorView;
                ᛸᲁᲇᛱ.ᛴᛱᛲᛵ = gradientDrawable;
                r8.ᛴᛱᛲᛵ = r11.ᲇᛸᛵᛶ;
                ᲇᛱᲈᛵ(r9, r8, i);
                return;
            }
        }
        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-359223019442176L).concat(str));
    }

    public static void ᛸᛴᲈᛳ(String str) {
        throw new ᲁᛸᲇᛶ(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    public static void ᲁᛵᲀᛵ(ᲀᛷᲈᲁ r10) {
        if (r10.ᛶᛵ > 0) {
            if (r10.ᛵᛸᛵᛴ.ᛸᛲᛵᲁ == 5 && !r10.ᲁᛱᲇᛳ() && !r10.ᛲᛴᲁᛷ() && !r10.ᛴᛸᲁᛷ && r10.ᲀᲈᛳᲁ()) {
                ᲁᛱᛵᲁ r0 = (ᲁᛱᛵᲁ) r10.ᛶᲈᛸ.ᛷᲈᛸᲀ;
                if ((r0.ᛸᛳᛱᛷ & 256) != 0) {
                    while (r0 != null) {
                        if ((r0.ᲁᲈᲁᛶ & 256) != 0) {
                            ?? r4 = r0;
                            ?? r5 = 0;
                            while (r4 != 0) {
                                if (r4 instanceof ᲁᛷᛷᲈ) {
                                    ᲁᛷᛷᲈ r6 = (ᲁᛷᛷᲈ) r4;
                                    r6.ᛷᲈᛸᲀ(ᛴᛵᲈᛷ.ᛶᛲᲁᲀ(r6, 256));
                                } else if ((r4.ᲁᲈᲁᛶ & 256) != 0 && (r4 instanceof ᛵᛶᛴ)) {
                                    ᲁᛱᛵᲁ r7 = ((ᛵᛶᛴ) r4).ᛵᲇᛴᲇ;
                                    int i = 0;
                                    r4 = r4;
                                    r5 = r5;
                                    while (r7 != null) {
                                        if ((r7.ᲁᲈᲁᛶ & 256) != 0) {
                                            i++;
                                            r5 = r5;
                                            if (i == 1) {
                                                r4 = r7;
                                            } else {
                                                if (r5 == 0) {
                                                    r5 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                                }
                                                if (r4 != 0) {
                                                    r5.ᲈᛵᲇᛶ(r4);
                                                    r4 = 0;
                                                }
                                                r5.ᲈᛵᲇᛶ(r7);
                                            }
                                        }
                                        r7 = r7.ᛷᲈᛸᲀ;
                                        r4 = r4;
                                        r5 = r5;
                                    }
                                    if (i != 1) {
                                    }
                                }
                                r4 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r5);
                            }
                        }
                        if ((r0.ᛸᛳᛱᛷ & 256) == 0) {
                            break;
                        } else {
                            r0 = r0.ᛷᲈᛸᲀ;
                        }
                    }
                }
            }
            r10.ᲁᛳᛵᲀ = false;
            ᛵᲈᛴᛳ r11 = r10.ᲈᛴᛱᲇ();
            Object[] objArr = r11.ᛴᛱᛲᛵ;
            int i2 = r11.ᲁᲈᲁᛶ;
            for (int i3 = 0; i3 < i2; i3++) {
                ᲁᛵᲀᛵ((ᲀᛷᲈᲁ) objArr[i3]);
            }
        }
    }

    public static final void ᲇᛱᲈᛵ(ᲈᲁᛴᛳ r7, ᛶᲀᛳᛲ r8, int i) {
        LinearLayout linearLayout = (LinearLayout) r7.ᲁᲈᲁᛶ;
        int childCount = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = linearLayout.getChildAt(i2);
            Object tag = childAt.getTag(1711867295);
            ᛷᛳᛸᛳ r3 = tag instanceof ᛷᛳᛸᛳ ? (ᛷᛳᛸᛳ) tag : null;
            if (r3 != null) {
                Object tag2 = childAt.getTag();
                ᛱᛱᛷᲀ r5 = tag2 instanceof ᛱᛱᛷᲀ ? (ᛱᛱᛷᲀ) tag2 : null;
                if (r5 != null) {
                    ᲀᛷᛳᛷ r2 = ᲀᛷᛳᛷ.ᛶᛴᛵᲁ;
                    boolean zEquals = r5.ᲇᛸᛵᛶ.equals(r8.ᛴᛱᛲᛵ);
                    r2.getClass();
                    ᲀᛷᛳᛷ.ᛶᛴᛵᲁ(r3, r5, zEquals, i);
                }
            }
        }
    }

    @Override // yyds.ᛴᛴᲀᛳ
    public final void cancel() {
        if (((ᲁᛳᛸᛷ) this.ᲁᲈᲁᛶ).compareAndSet(1, 1)) {
            return;
        }
        ((ᛱᛴᛴᛵ) this.ᛲᛲᛸᲈ).ᲈᛵᲇᛶ();
    }

    public final String toString() {
        switch (this.ᛴᛱᛲᛵ) {
            case 10:
                String str = "[ ";
                if (((ᛸᲈᛴᲁ) this.ᛲᛲᛸᲈ) != null) {
                    for (int i = 0; i < 9; i++) {
                        str = str + ((ᛸᲈᛴᲁ) this.ᛲᛲᛸᲈ).ᛶᛲᲁᲀ[i] + " ";
                    }
                }
                return str + "] " + ((ᛸᲈᛴᲁ) this.ᛲᛲᛸᲈ);
            default:
                return super.toString();
        }
    }

    public final ᛲᲈᛶᲁ ᛱᛸᛷᛸ(String str) {
        ᛲᲈᛶᲁ r1;
        ᲇᲀᛲᛱ r2 = (ᲇᲀᛲᛱ) this.ᛲᛲᛸᲈ;
        synchronized (r2.ᲇᛲᛲᛳ) {
            r1 = (ᛲᲈᛶᲁ) r2.ᛸᛲᛵᲁ.ᛲᛲᛸᲈ(str);
        }
        return r1;
    }

    @Override // yyds.ᛱᛷᛵᛱ
    public final List ᛲᛲᛸᲈ(Integer num) {
        List list = ((ᛱᛷᛵᛱ) this.ᛲᛲᛸᲈ).ᛲᛲᛸᲈ(null);
        ᛱᛵᲇᛱ r3 = (ᛱᛵᲇᛱ) this.ᲁᲈᲁᛶ;
        int i = r3.ᛸᛴᲈᛳ;
        return i < 0 ? list : ᲈᛴᛱᛵ.ᲈᛵᛷᛶ(ᛳᲁᛲᲁ.ᲁᲈᲁᛶ(r3, num, i, Integer.valueOf(r3.ᛱᛸᛷᛸ(r3.ᲈᛵᲇᛶ, i))), list);
    }

    @Override // yyds.ᛲᲈᲈᛸ
    public final boolean ᛲᛴᲁᛷ(Object obj) {
        switch (this.ᛴᛱᛲᛵ) {
            case 17:
                ᲇᛸᲈᛴ r0 = (ᲇᛸᲈᛴ) this.ᲁᲈᲁᛶ;
                ᛱᛵᛵᛵ r3 = (ᛱᛵᛵᛵ) this.ᛲᛲᛸᲈ;
                return r0.ᲀᛵᛵᲁ(obj, r3.ᲇᛸᛵᛶ, r3.ᛶᛴᛵᲁ, r3);
            default:
                ᛲᛷᲈ r1 = (ᛲᛷᲈ) this.ᲁᲈᲁᛶ;
                ᛷᛷᛴᲈ r4 = ((ᛱᛵᛵᛵ) this.ᛲᛲᛸᲈ).ᛶᛴᛵᲁ;
                ᛶᲀᛸᛱ r2 = r4.ᛶᛴᛵᲁ;
                if (!(obj instanceof Map)) {
                    return false;
                }
                if (!r1.ᛲᛲᛸᲈ() || (r1.ᲇᛸᛵᛶ() && r4.ᲇᛲᛲᛳ.contains(ᲀᲇᛷᛷ.ᛴᛱᛲᛵ))) {
                    return true;
                }
                return r4.ᛶᛴᛵᲁ.ᲁᛵᲀᛵ(obj).containsAll(r1.ᛴᛱᛲᛵ);
        }
    }

    public final synchronized List ᛲᲀᛳᛶ(String str) {
        List arrayList;
        if (!((ArrayList) this.ᛲᛲᛸᲈ).contains(str)) {
            ((ArrayList) this.ᛲᛲᛸᲈ).add(str);
        }
        arrayList = (List) ((HashMap) this.ᲁᲈᲁᛶ).get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            ((HashMap) this.ᲁᲈᲁᛶ).put(str, arrayList);
        }
        return arrayList;
    }

    public final void ᛳᛱᲈᛳ(ᲀᛳᲇᲁ r15) {
        ᛴᲀᛶᛷ r0 = (ᛴᲀᛶᛷ) this.ᛲᛲᛸᲈ;
        Object obj = ((ᛴᲀᛶᛷ) this.ᲁᲈᲁᛶ).ᛲᛲᛸᲈ(r15);
        if (obj != null) {
            if (!(obj instanceof ᛸᛱᛴᛸ)) {
                ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                return;
            }
            ᛸᛱᛴᛸ r14 = (ᛸᛱᛴᛸ) obj;
            Object[] objArr = r14.ᛶᛴᛵᲁ;
            int i = r14.ᲈᛵᲇᛶ;
            for (int i2 = 0; i2 < i; i2++) {
                if (objArr[i2] != null) {
                    ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                    return;
                }
                ᲀᲁᛳᛷ r4 = new ᲀᲁᛳᛷ(r15);
                Object obj2 = r0.ᛲᛲᛸᲈ(null);
                if (obj2 != null) {
                    if (obj2 instanceof ᛸᛱᛴᛸ) {
                        ᛸᛱᛴᛸ r6 = (ᛸᛱᛴᛸ) obj2;
                        int i3 = r6.ᲈᛵᲇᛶ;
                        Object[] objArr2 = r6.ᛶᛴᛵᲁ;
                        ᲁᛴᛲᲇ r9 = ᛲᛸᛸᛲ.ᛸᛴᲈᛳ(0, i3);
                        int i4 = r9.ᛴᛱᛲᛵ;
                        int i5 = r9.ᛲᛲᛸᲈ;
                        int i6 = 0;
                        if (i4 <= i5) {
                            while (true) {
                                objArr2[i4 - i6] = objArr2[i4];
                                if (((Boolean) r4.ᲁᲈᲁᛶ(objArr2[i4])).booleanValue()) {
                                    i6++;
                                }
                                if (i4 == i5) {
                                    break;
                                } else {
                                    i4++;
                                }
                            }
                        }
                        Arrays.fill(objArr2, i3 - i6, i3, (Object) null);
                        r6.ᲈᛵᲇᛶ -= i6;
                        if (r6.ᲁᲈᲁᛶ()) {
                            r0.ᲀᛵᛵᲁ(null);
                        }
                        if (r6.ᲈᛵᲇᛶ == 1) {
                            r0.ᲁᲈᛳᛸ(null, r6.ᲇᛸᛵᛶ());
                        }
                    } else if (((Boolean) r4.ᲁᲈᲁᛶ(obj2)).booleanValue()) {
                        r0.ᲀᛵᛵᲁ(null);
                    }
                }
            }
        }
    }

    public final boolean ᛳᲁᲇ(ᲁᲀᛵᲀ r6) {
        ᲁᛷᛸᛸ r0 = (ᲁᛷᛸᛸ) this.ᲁᲈᲁᛶ;
        boolean z = r0.ᛷᲈᛸᲀ('[');
        if (z && !r0.ᛶᛱᛳᛸ('*', r0.ᛲᛲᛸᲈ)) {
            return false;
        }
        if (!r0.ᛷᲈᛸᲀ('*') && r0.ᲈᛶᛱᛳ(r0.ᛲᛲᛸᲈ + 1)) {
            return false;
        }
        if (z) {
            int i = r0.ᛸᛳᛶᲁ('*', r0.ᛲᛲᛸᲈ);
            if (!r0.ᛶᛱᛳᛸ(']', i)) {
                throw new ᲁᛸᲇᛶ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i + 1, "Expected wildcard token to end with ']' on position "));
            }
            r0.ᛲᛲᛸᲈ = r0.ᛸᛳᛶᲁ(']', i) + 1;
        } else {
            r0.ᲇᲈᛱᛵ(1);
        }
        r6.ᛲᲀᛳᛶ(new ᲁᲇᲀᲈ());
        if (!r0.ᲁᲈᛳᛸ()) {
            ᛴᛸᲁᛷ(r6);
        }
        return true;
    }

    public final ᲁᛴᛷᛳ ᛳᲈᲁᛲ() {
        return (ᲁᛴᛷᛳ) ((ᛷᲀᛲᛶ) this.ᲁᲈᲁᛶ).getValue();
    }

    @Override // yyds.ᲁᛴᲁᛱ
    public final void ᛴᛱᛲᛵ(Object obj) {
        ᛸᛶᛶᛷ r0 = (ᛸᛶᛶᛷ) this.ᲁᲈᲁᛶ;
        ᲀᛱᛸᛷ r1 = (ᲀᛱᛸᛷ) this.ᛲᛲᛸᲈ;
        ᲀᛱᛸᛷ r2 = r0.ᛷᲈᛸᲀ;
        if (r2 == null || r2 != r1) {
            return;
        }
        ᛸᛶᛶᛷ r3 = (ᛸᛶᛶᛷ) this.ᲁᲈᲁᛶ;
        ᲀᛱᛸᛷ r6 = (ᲀᛱᛸᛷ) this.ᛲᛲᛸᲈ;
        ᲇᛲᛲᛵ r4 = r3.ᛴᛱᛲᛵ.ᲇᲈᛱᛵ;
        if (obj == null || !r4.ᛶᛴᛵᲁ(r6.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ())) {
            ᛱᛴᛶᛲ r5 = r3.ᛲᛲᛸᲈ;
            ᲀᛱᲀᲀ r7 = r6.ᛶᛴᛵᲁ;
            ᛴᛴᲁᛲ r8 = r6.ᲈᛵᲇᛶ;
            r5.ᲈᛵᲇᛶ(r7, obj, r8, r8.ᲇᛸᛵᛶ(), r3.ᲁᲈᛳᛸ);
            return;
        }
        r3.ᲀᛵᛵᲁ = obj;
        ᛱᛴᛶᛲ r9 = r3.ᛲᛲᛸᲈ;
        r9.ᛵᛱᛲᛴ = 2;
        ᛸᛷᛱᛸ r10 = r9.ᛵᲇᛴᲇ;
        (r10.ᛵᛷᛶ ? r10.ᛶᛲᲁᲀ : r10.ᲁᲈᛳᛸ).execute(r9);
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0181  */
    /* JADX WARN: Code duplicated, block: B:122:0x0184 A[DONT_INVERT, PHI: r13
  0x0184: PHI (r13v34 int) = (r13v33 int), (r13v38 int) binds: [B:121:0x0182, B:119:0x017f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:123:0x0186  */
    /* JADX WARN: Code duplicated, block: B:124:0x0189  */
    /* JADX WARN: Code duplicated, block: B:126:0x018d  */
    /* JADX WARN: Code duplicated, block: B:128:0x0193 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x0195  */
    /* JADX WARN: Code duplicated, block: B:130:0x019c  */
    /* JADX WARN: Code duplicated, block: B:131:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:133:0x01da  */
    /* JADX WARN: Code duplicated, block: B:165:0x025f  */
    /* JADX WARN: Code duplicated, block: B:166:0x0268  */
    /* JADX WARN: Code duplicated, block: B:169:0x027c  */
    /* JADX WARN: Code duplicated, block: B:419:0x075c A[ORIG_RETURN, RETURN] */
    public final void ᛴᛸᲁᛷ(ᲁᲀᛵᲀ r29) {
        int i;
        int i2;
        int i3;
        int i4;
        char c;
        int i5;
        char c2;
        int i6;
        char c3;
        int i7;
        boolean z;
        ArrayList arrayList;
        String string;
        int i8;
        int i9;
        int i10;
        int i11;
        ᲇᛱᛳᛲ r0;
        ᲁᛷᛸᛸ r2 = (ᲁᛷᛸᛸ) this.ᲁᲈᲁᛶ;
        String str = (String) r2.ᛸᛳᛱᛷ;
        char c4 = r2.ᲇᛸᛵᛶ();
        if (c4 == '*') {
            if (ᛳᲁᲇ(r29)) {
                return;
            }
            ᛸᛴᲈᛳ("Could not parse token starting at position " + r2.ᛲᛲᛸᲈ);
            throw null;
        }
        int i12 = 1;
        if (c4 == '.') {
            if (r2.ᛷᲈᛸᲀ('.') && r2.ᛲᛴᲁᛷ(r2.ᛲᛲᛸᲈ + 1) && str.charAt(r2.ᛲᛲᛸᲈ + 1) == '.') {
                r29.ᛲᲀᛳᛶ(new ᛱᛳᲈᛳ());
                r2.ᲇᲈᛱᛵ(2);
            } else {
                if (!r2.ᛲᛴᲁᛷ(r2.ᛲᛲᛸᲈ + 1)) {
                    throw new ᲁᛸᲇᛶ("Path must not end with a '.");
                }
                r2.ᲇᲈᛱᛵ(1);
            }
            if (r2.ᛷᲈᛸᲀ('.')) {
                throw new ᲁᛸᲇᛶ(ᲁᛴᛸᛱ.ᲁᛱᲇᛳ("Character '.' on position ", r2.ᛲᛲᛸᲈ, " is not valid."));
            }
            ᛴᛸᲁᛷ(r29);
            return;
        }
        char c5 = '\"';
        char c6 = ' ';
        if (c4 != '[') {
            if (r2.ᛷᲈᛸᲀ('[') || r2.ᛷᲈᛸᲀ('*') || r2.ᛷᲈᛸᲀ('.') || r2.ᛷᲈᛸᲀ(' ')) {
                ᛸᛴᲈᛳ("Could not parse token starting at position " + r2.ᛲᛲᛸᲈ);
                throw null;
            }
            int i13 = r2.ᛲᛲᛸᲈ;
            int i14 = i13;
            while (true) {
                if (r2.ᛲᛴᲁᛷ(i14)) {
                    char cCharAt = str.charAt(i14);
                    if (cCharAt == ' ') {
                        throw new ᲁᛸᲇᛶ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(r2.ᛲᛲᛸᲈ, "Use bracket notion ['my prop'] if your property contains blank characters. position: "));
                    }
                    if (cCharAt == '.' || cCharAt == '[') {
                        i7 = i14;
                    } else {
                        if (cCharAt == '(') {
                            i7 = i14;
                            z = true;
                            break;
                        }
                        i14++;
                    }
                } else {
                    i7 = 0;
                }
                z = false;
                break;
            }
            if (i7 == 0) {
                i7 = r2.ᲁᲈᲁᛶ + 1;
            }
            if (z) {
                int i15 = i14 + 1;
                int i16 = 1;
                for (int i17 = i15; i17 < r2.ᲁᲈᲁᛶ + 1; i17++) {
                    if (str.charAt(i17) == ')') {
                        i16--;
                    } else if (str.charAt(i17) == '(') {
                        i16++;
                    }
                    if (i16 == 0) {
                        break;
                    }
                }
                if (i16 != 0) {
                    throw new ᲁᛸᲇᛶ(ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("Arguments to function: '", str.subSequence(i13, i7).toString(), "' are not closed properly."));
                }
                if (r2.ᛲᛴᲁᛷ(i15)) {
                    if (str.charAt(i15) != ')') {
                        r2.ᛲᛲᛸᲈ = i7 + 1;
                        String string2 = str.subSequence(i13, i7).toString();
                        ArrayList arrayList2 = new ArrayList();
                        StringBuilder sb = new StringBuilder();
                        int i18 = 1;
                        int i19 = 0;
                        int i20 = 0;
                        int i21 = 0;
                        int i22 = 0;
                        int i23 = 0;
                        char c7 = 0;
                        while (r2.ᛲᛴᲁᛷ(r2.ᛲᛲᛸᲈ) && i20 == 0) {
                            char c8 = r2.ᲇᛸᛵᛶ();
                            r2.ᲇᲈᛱᛵ(i12);
                            if (i19 == 0) {
                                if (c8 == c6 || c8 == '\t' || c8 == '\n' || c8 == '\r') {
                                    i12 = 1;
                                    c6 = ' ';
                                } else if (c8 == '{' || Character.isDigit(c8) || c5 == c8 || '-' == c8) {
                                    i19 = 1;
                                } else if (c8 == '$' || c8 == '@') {
                                    i19 = 2;
                                }
                            }
                            if (c8 != c5) {
                                if (c8 == ',') {
                                    i9 = i18;
                                    if (i23 == 0 && i21 == 0 && i22 == 0) {
                                        if (i9 == 0 || ')' != c8) {
                                            i10 = 1;
                                            if (1 == i9) {
                                            }
                                        } else {
                                            i10 = 1;
                                        }
                                        if (i9 == 0) {
                                            i20 = i10;
                                        } else {
                                            i20 = 0;
                                        }
                                        if (i19 != 0) {
                                            i11 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i19);
                                            if (i11 == 0) {
                                                r0 = new ᲇᛱᛳᛲ();
                                                r0.ᛸᛲᛵᲁ = Boolean.FALSE;
                                                r0.ᛶᛴᛵᲁ = 1;
                                            } else if (i11 != i10) {
                                                r0 = null;
                                            } else {
                                                ᛳᛷᲈᛵ r9 = new ᲇᛱᛳᛶ((byte) 7, (Object) new ᲁᛷᛸᛸ(sb.toString()), (Object) new LinkedList(), false).ᲀᛵᛵᲁ();
                                                r0 = new ᲇᛱᛳᛲ();
                                                r0.ᛸᛲᛵᲁ = Boolean.FALSE;
                                                r0.ᲈᛵᲇᛶ = r9;
                                                r0.ᛶᛴᛵᲁ = 2;
                                            }
                                            if (r0 != null) {
                                                arrayList2.add(r0);
                                            }
                                            sb.delete(0, sb.length());
                                            i8 = i9;
                                            i19 = 0;
                                        }
                                    }
                                    z = z;
                                    i18 = i9;
                                } else {
                                    if (c8 == '[') {
                                        i22++;
                                    } else if (c8 == ']') {
                                        if (i22 == 0) {
                                            throw new ᲁᛸᲇᛶ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(r2.ᛲᛲᛸᲈ, "Unexpected close bracket ']' at character position: "));
                                        }
                                        i22--;
                                    } else if (c8 == '{') {
                                        i21++;
                                    } else if (c8 == '}') {
                                        if (i21 == 0) {
                                            throw new ᲁᛸᲇᛶ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(r2.ᛲᛲᛸᲈ, "Unexpected close brace '}' at character position: "));
                                        }
                                        i21--;
                                    } else if (c8 == '(') {
                                        i18++;
                                    } else if (c8 == ')') {
                                        i18--;
                                        if (i18 < 0 || c7 == '(') {
                                            sb.append(c8);
                                        }
                                        i9 = i18;
                                        if (i23 == 0) {
                                            if (i9 == 0) {
                                                i10 = 1;
                                                if (1 == i9) {
                                                    if (i9 == 0) {
                                                        i20 = i10;
                                                    } else {
                                                        i20 = 0;
                                                    }
                                                    if (i19 != 0) {
                                                        i11 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i19);
                                                        if (i11 == 0) {
                                                            r0 = new ᲇᛱᛳᛲ();
                                                            r0.ᛸᛲᛵᲁ = Boolean.FALSE;
                                                            r0.ᛶᛴᛵᲁ = 1;
                                                        } else if (i11 != i10) {
                                                            r0 = null;
                                                        } else {
                                                            ᛳᛷᲈᛵ r10 = new ᲇᛱᛳᛶ((byte) 7, (Object) new ᲁᛷᛸᛸ(sb.toString()), (Object) new LinkedList(), false).ᲀᛵᛵᲁ();
                                                            r0 = new ᲇᛱᛳᛲ();
                                                            r0.ᛸᛲᛵᲁ = Boolean.FALSE;
                                                            r0.ᲈᛵᲇᛶ = r10;
                                                            r0.ᛶᛴᛵᲁ = 2;
                                                        }
                                                        if (r0 != null) {
                                                            arrayList2.add(r0);
                                                        }
                                                        sb.delete(0, sb.length());
                                                        i8 = i9;
                                                        i19 = 0;
                                                    }
                                                }
                                            } else {
                                                i10 = 1;
                                                if (1 == i9) {
                                                    if (i9 == 0) {
                                                        i20 = i10;
                                                    } else {
                                                        i20 = 0;
                                                    }
                                                    if (i19 != 0) {
                                                        i11 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i19);
                                                        if (i11 == 0) {
                                                            r0 = new ᲇᛱᛳᛲ();
                                                            r0.ᛸᛲᛵᲁ = Boolean.FALSE;
                                                            r0.ᛶᛴᛵᲁ = 1;
                                                        } else if (i11 != i10) {
                                                            r0 = null;
                                                        } else {
                                                            ᛳᛷᲈᛵ r11 = new ᲇᛱᛳᛶ((byte) 7, (Object) new ᲁᛷᛸᛸ(sb.toString()), (Object) new LinkedList(), false).ᲀᛵᛵᲁ();
                                                            r0 = new ᲇᛱᛳᛲ();
                                                            r0.ᛸᛲᛵᲁ = Boolean.FALSE;
                                                            r0.ᲈᛵᲇᛶ = r11;
                                                            r0.ᛶᛴᛵᲁ = 2;
                                                        }
                                                        if (r0 != null) {
                                                            arrayList2.add(r0);
                                                        }
                                                        sb.delete(0, sb.length());
                                                        i8 = i9;
                                                        i19 = 0;
                                                    }
                                                }
                                            }
                                        }
                                        z = z;
                                        i18 = i9;
                                    }
                                    z = z;
                                }
                                if (i19 != 0 && (c8 != ',' || i21 != 0 || i22 != 0 || 1 != i8)) {
                                    sb.append(c8);
                                }
                                i12 = 1;
                                c6 = ' ';
                                c5 = '\"';
                                i18 = i8;
                                c7 = c8;
                                z = z;
                            } else {
                                z = z;
                                i23 = (c7 == '\\' || i23 <= 0) ? i23 + 1 : i23 - 1;
                            }
                            i8 = i18;
                            if (i19 != 0) {
                                sb.append(c8);
                            }
                            i12 = 1;
                            c6 = ' ';
                            c5 = '\"';
                            i18 = i8;
                            c7 = c8;
                            z = z;
                        }
                        z = z;
                        if (i21 != 0 || i18 != 0 || i22 != 0) {
                            throw new ᲁᛸᲇᛶ(ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("Arguments to function: '", string2, "' are not closed properly."));
                        }
                        arrayList = arrayList2;
                    } else {
                        r2.ᛲᛲᛸᲈ = i15;
                    }
                    string = str.subSequence(i13, i7).toString();
                    if (z) {
                        r29.ᛲᲀᛳᛶ(new ᛳᲀᛳᲈ(string, arrayList));
                    } else {
                        r29.ᛲᲀᛳᛶ(new ᛲᛷᲈ(Collections.singletonList(string), '\''));
                    }
                    if (r2.ᲁᲈᛳᛸ()) {
                        return;
                    }
                    ᛴᛸᲁᛷ(r29);
                    return;
                }
                r2.ᛲᛲᛸᲈ = i14;
            } else {
                r2.ᛲᛲᛸᲈ = i7;
            }
            arrayList = null;
            string = str.subSequence(i13, i7).toString();
            if (z) {
                r29.ᛲᲀᛳᛶ(new ᛳᲀᛳᲈ(string, arrayList));
            } else {
                r29.ᛲᲀᛳᛶ(new ᛲᛷᲈ(Collections.singletonList(string), '\''));
            }
            if (r2.ᲁᲈᛳᛸ()) {
                ᛴᛸᲁᛷ(r29);
                return;
            }
            return;
        }
        if (r2.ᛷᲈᛸᲀ('[') && ((c3 = r2.ᲈᛴᛱᲇ(r2.ᛲᛲᛸᲈ)) == '\'' || c3 == '\"')) {
            ArrayList arrayList3 = new ArrayList();
            int i24 = r2.ᛲᛲᛸᲈ + 1;
            int i25 = i24;
            int i26 = 0;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            while (r2.ᛲᛴᲁᛷ(i24)) {
                char cCharAt2 = str.charAt(i24);
                if (z2) {
                    z2 = false;
                } else if ('\\' != cCharAt2) {
                    if (cCharAt2 == ']' && !z3) {
                        if (!z4) {
                            break;
                        }
                        ᛸᛴᲈᛳ("Found empty property at index " + i24);
                        throw null;
                    }
                    if (cCharAt2 == c3) {
                        if (z3) {
                            char c9 = r2.ᲈᛴᛱᲇ(i24);
                            if (c9 != ']' && c9 != ',') {
                                ᛸᛴᲈᛳ("Property must be separated by comma or Property must be terminated close square bracket at index " + i24);
                                throw null;
                            }
                            arrayList3.add(ᛵᛳᲁᲈ.ᛱᛸᛷᛸ(str.subSequence(i25, i24).toString()));
                            i26 = i24;
                            z3 = false;
                        } else {
                            i25 = i24 + 1;
                            z4 = false;
                            z3 = true;
                        }
                    } else if (cCharAt2 == ',' && !z3) {
                        if (z4) {
                            ᛸᛴᲈᛳ("Found empty property at index " + i24);
                            throw null;
                        }
                        z4 = true;
                    }
                } else {
                    z2 = true;
                }
                i24++;
            }
            if (z3) {
                ᛸᛴᲈᛳ("Property has not been closed - missing closing " + c3);
                throw null;
            }
            int i27 = r2.ᛸᛳᛶᲁ(']', i26);
            if (i27 == -1) {
                ᛸᛴᲈᛳ("Property has not been closed - missing closing ]");
                throw null;
            }
            r2.ᛲᛲᛸᲈ = i27 + 1;
            r29.ᛲᲀᛳᛶ(new ᛲᛷᲈ(arrayList3, c3));
            if (r2.ᲁᲈᛳᛸ()) {
                return;
            }
            ᛴᛸᲁᛷ(r29);
            return;
        }
        if (r2.ᛷᲈᛸᲀ('[')) {
            char c10 = r2.ᲈᛴᛱᲇ(r2.ᛲᛲᛸᲈ);
            if (Character.isDigit(c10) || c10 == '-' || c10 == ':') {
                int i28 = r2.ᛲᛲᛸᲈ + 1;
                int i29 = i28;
                while (true) {
                    if (r2.ᲈᛶᛱᛳ(i29)) {
                        i29 = -1;
                        break;
                    } else if (str.charAt(i29) == ']') {
                        break;
                    } else {
                        i29++;
                    }
                }
                if (i29 != -1) {
                    String strTrim = str.subSequence(i28, i29).toString().trim();
                    if (!"*".equals(strTrim)) {
                        int i30 = 0;
                        while (true) {
                            if (i30 >= strTrim.length()) {
                                if (strTrim.contains(":")) {
                                    for (int i31 = 0; i31 < strTrim.length(); i31++) {
                                        char cCharAt3 = strTrim.charAt(i31);
                                        if (!Character.isDigit(cCharAt3) && cCharAt3 != '-' && cCharAt3 != ':') {
                                            throw new ᲁᛸᲇᛶ("Failed to parse SliceOperation: ".concat(strTrim));
                                        }
                                    }
                                    String[] strArrSplit = strTrim.split(":");
                                    Integer numValueOf = (strArrSplit.length <= 0 || strArrSplit[0].equals("")) ? null : Integer.valueOf(Integer.parseInt(strArrSplit[0]));
                                    Integer numValueOf2 = (strArrSplit.length <= 1 || strArrSplit[1].equals("")) ? null : Integer.valueOf(Integer.parseInt(strArrSplit[1]));
                                    if (numValueOf != null) {
                                        i6 = numValueOf2 == null ? 1 : 3;
                                    } else {
                                        if (numValueOf2 == null) {
                                            throw new ᲁᛸᲇᛶ("Failed to parse SliceOperation: ".concat(strTrim));
                                        }
                                        i6 = 2;
                                    }
                                    r29.ᛲᲀᛳᛶ(new ᛴᛲᛲ(new ᛲᛸᛱᲇ(numValueOf, numValueOf2, i6)));
                                } else {
                                    Pattern pattern = ᲈᛶᛲᛴ.ᲈᛵᲇᛶ;
                                    for (int i32 = 0; i32 < strTrim.length(); i32++) {
                                        char cCharAt4 = strTrim.charAt(i32);
                                        if (!Character.isDigit(cCharAt4) && cCharAt4 != ',' && cCharAt4 != ' ' && cCharAt4 != '-') {
                                            throw new ᲁᛸᲇᛶ("Failed to parse ArrayIndexOperation: ".concat(strTrim));
                                        }
                                    }
                                    String[] strArrSplit2 = ᲈᛶᛲᛴ.ᲈᛵᲇᛶ.split(strTrim, -1);
                                    ArrayList arrayList4 = new ArrayList(strArrSplit2.length);
                                    for (String str2 : strArrSplit2) {
                                        try {
                                            arrayList4.add(Integer.valueOf(Integer.parseInt(str2)));
                                        } catch (Exception e) {
                                            throw new ᲁᛸᲇᛶ("Failed to parse token in ArrayIndexOperation: " + str2, e);
                                        }
                                    }
                                    r29.ᛲᲀᛳᛶ(new ᛴᛵᲀ(new ᲈᛶᛲᛴ(arrayList4)));
                                }
                                r2.ᛲᛲᛸᲈ = i29 + 1;
                                if (r2.ᲁᲈᛳᛸ()) {
                                    return;
                                }
                                ᛴᛸᲁᛷ(r29);
                                return;
                            }
                            char cCharAt5 = strTrim.charAt(i30);
                            if (!Character.isDigit(cCharAt5) && cCharAt5 != ',' && cCharAt5 != '-' && cCharAt5 != ':' && cCharAt5 != ' ') {
                                break;
                            } else {
                                i30++;
                            }
                        }
                    }
                }
            }
        }
        if (ᛳᲁᲇ(r29)) {
            return;
        }
        if (!(r2.ᛷᲈᛸᲀ('[') || r2.ᛶᛱᛳᛸ('?', r2.ᛲᛲᛸᲈ)) || (i2 = r2.ᛸᛳᛶᲁ('?', (i = r2.ᛲᛲᛸᲈ))) == -1 || (i3 = r2.ᛸᛳᛶᲁ('(', i2)) == -1 || (i4 = r2.ᛵᛷᛶ(i3, '(', ')', true)) == -1) {
            c = ']';
        } else {
            c = ']';
            if (r2.ᛶᛱᛳᛸ(']', i4)) {
                int i33 = r2.ᛸᛳᛶᲁ(']', i4) + 1;
                String string3 = str.subSequence(i, i33).toString();
                ᛲᲈᛲᛸ r3 = new ᛲᲈᛲᛸ();
                ᲁᛷᛸᛸ r5 = new ᲁᛷᛸᛸ(string3);
                r3.ᛶᛴᛵᲁ = r5;
                r5.ᛲᲀᛳᛶ();
                if (!r5.ᛷᲈᛸᲀ('[') || !r5.ᛵᲇᛴᲇ(']')) {
                    throw new ᲁᛸᲇᛶ("Filter must start with '[' and end with ']'. ".concat(string3));
                }
                r5.ᲇᲈᛱᛵ(1);
                r5.ᲁᲈᲁᛶ--;
                r5.ᛲᲀᛳᛶ();
                if (!r5.ᛷᲈᛸᲀ('?')) {
                    throw new ᲁᛸᲇᛶ("Filter must start with '[?' and end with ']'. ".concat(string3));
                }
                r5.ᲇᲈᛱᛵ(1);
                r5.ᛲᲀᛳᛶ();
                if (!r5.ᛷᲈᛸᲀ('(') || !r5.ᛵᲇᛴᲇ(')')) {
                    throw new ᲁᛸᲇᛶ("Filter must start with '[?(' and end with ')]'. ".concat(string3));
                }
                try {
                    ᛲᛶᛴᲇ r4 = r3.ᛴᛱᛲᛵ();
                    r5.ᛳᲈᲁᛲ();
                    if (r5.ᛲᛴᲁᛷ(r5.ᛲᛲᛸᲈ)) {
                        throw new ᲁᛸᲇᛶ(String.format("Expected end of filter expression instead of: %s", string3.subSequence(r5.ᛲᛲᛸᲈ, r5.ᲁᲈᲁᛶ + 1)));
                    }
                    r29.ᛲᲀᛳᛶ(new ᲇᛸᲈᛴ(new ᛱᲈᛲᛶ(r4)));
                    r2.ᛲᛲᛸᲈ = i33;
                    if (r2.ᲁᲈᛳᛸ()) {
                        return;
                    }
                    ᛴᛸᲁᛷ(r29);
                    return;
                } catch (ᲁᛸᲇᛶ e2) {
                    throw e2;
                } catch (Exception unused) {
                    throw new ᲁᛸᲇᛶ("Failed to parse filter: " + r5 + ", error on position: " + r5.ᛲᛲᛸᲈ + ", char: " + r5.ᲇᛸᛵᛶ());
                }
            }
        }
        LinkedList linkedList = (LinkedList) this.ᛲᛲᛸᲈ;
        if (r2.ᛷᲈᛸᲀ('[') && (i5 = r2.ᛸᛳᛶᲁ('?', r2.ᛲᛲᛸᲈ)) != -1 && ((c2 = r2.ᲈᛴᛱᲇ(i5)) == c || c2 == ',')) {
            int i34 = r2.ᛲᛲᛸᲈ + 1;
            int i35 = i34;
            while (true) {
                if (r2.ᲈᛶᛱᛳ(i35)) {
                    i35 = -1;
                    break;
                }
                if (str.charAt(i35) == c) {
                    break;
                }
                i35++;
                c = ']';
            }
            if (i35 != -1) {
                String string4 = str.subSequence(i34, i35).toString();
                String[] strArrSplit3 = string4.split(",");
                if (linkedList.size() < strArrSplit3.length) {
                    throw new ᲁᛸᲇᛶ("Not enough predicates supplied for filter [" + string4 + "] at position " + r2.ᛲᛲᛸᲈ);
                }
                ArrayList arrayList5 = new ArrayList();
                int length = strArrSplit3.length;
                for (int i36 = 0; i36 < length; i36++) {
                    String str3 = strArrSplit3[i36];
                    String strTrim2 = str3 != null ? str3.trim() : null;
                    if (!"?".equals(strTrim2 == null ? "" : strTrim2)) {
                        ᛱᛶᲁᛸ.ᲁᲈᲁᛶ(strTrim2, "Expected '?' but found ");
                        return;
                    }
                    arrayList5.add((ᛶᲈᛷᛴ) linkedList.pop());
                }
                r29.ᛲᲀᛳᛶ(new ᲇᛸᲈᛴ(arrayList5));
                r2.ᛲᛲᛸᲈ = i35 + 1;
                if (r2.ᲁᲈᛳᛸ()) {
                    return;
                }
                ᛴᛸᲁᛷ(r29);
                return;
            }
        }
        ᛸᛴᲈᛳ("Could not parse token starting at position " + r2.ᛲᛲᛸᲈ + ". Expected ?, ', 0-9, * ");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ᛵᛷᛶ(String str, String str2, ᲀᛶᛲᲀ r15) throws ᛵᛷᛳᲇ {
        ᲀᲇᲁᛳ r0;
        if (r15 instanceof ᲀᲇᲁᛳ) {
            r0 = (ᲀᲇᲁᛳ) r15;
            int i = r0.ᛶᛲᲁᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᛶᛲᲁᲀ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᲀᲇᲁᛳ(this, r15);
            }
        } else {
            r0 = new ᲀᲇᲁᛳ(this, r15);
        }
        Object obj = r0.ᛷᲈᛸᲀ;
        int i2 = r0.ᛶᛲᲁᲀ;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            r0.ᛸᛳᛱᛷ = str;
            r0.ᲀᛵᛵᲁ = str2;
            r0.ᛶᛲᲁᲀ = 1;
            obj = ᛵᲇᛴᲇ(str, str2, true, r0);
            Object obj2 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (obj == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-898297249665024L));
                return null;
            }
            str2 = r0.ᲀᛵᛵᲁ;
            str = r0.ᛸᛳᛱᛷ;
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        if (!zBooleanValue) {
            String str3 = ᛶᛱᛳᛸ(((ᲈᛳᲁᲀ) this.ᛲᛲᛸᲈ).ᛶᛴᛵᲁ + '/' + str2 + '/' + str + '/', true);
            String str4 = ᲁᛸᛵᛴ.ᲇᛸᛵᛶ(-898134040907776L, str3, -940667102040064L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
            int i3 = 0;
            if (str4.length() != 0) {
                int length = str4.length();
                int i4 = 0;
                while (i4 < length) {
                    int i5 = i4 + 2000;
                    if (i5 > length) {
                        i5 = length;
                    }
                    String strSubstring = str4.substring(i4, i5);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                    i4 = i5;
                }
            }
            try {
                ᲁᛴᛷᛳ r12 = ᛳᲈᲁᛲ();
                r12.getClass();
                ᛲᛷᛷᲈ r14 = new ᛲᛷᛷᲈ((byte) 8);
                r14.ᲁᛱᲇᛳ(str3);
                r14.ᛸᛳᛱᛷ("MKCOL", null);
                ᛵᛳᛴᛳ r16 = new ᛵᛳᛴᛳ(r14);
                ᛷᛳᛱᲁ r13 = r12.ᛶᛴᛵᲁ;
                r13.getClass();
                ᲁᛱᛶᛷ.ᛶᲈᛸ(new ᛸᛸᲇᛴ(r13, r16).ᛸᛲᛵᲁ());
                return r1;
            } catch (ᛵᛷᛳᲇ e) {
                if (e.ᛴᛱᛲᛵ != 405) {
                    throw e;
                }
                String str5 = ᲁᛸᛵᛴ.ᲇᛸᛵᛶ(-898181285548032L, str3, -940667102040064L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                if (str5.length() != 0) {
                    int length2 = str5.length();
                    while (i3 < length2) {
                        int i6 = i3 + 2000;
                        if (i6 > length2) {
                            i6 = length2;
                        }
                        String strSubstring2 = str5.substring(i3, i6);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                        i3 = i6;
                    }
                }
            }
        }
        return r1;
    }

    public final void ᛵᛸᛵᛴ(int i, int i2) {
        int[] iArr = (int[]) this.ᛲᛲᛸᲈ;
        if (iArr == null || i >= iArr.length) {
            return;
        }
        int i3 = i + i2;
        ᲈᛶᛱᛳ(i3);
        int[] iArr2 = (int[]) this.ᛲᛲᛸᲈ;
        System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
        Arrays.fill((int[]) this.ᛲᛲᛸᲈ, i, i3, -1);
        ArrayList arrayList = (ArrayList) this.ᲁᲈᲁᛶ;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ᛱᲁᲁ r1 = (ᛱᲁᲁ) ((ArrayList) this.ᲁᲈᲁᛶ).get(size);
                int i4 = r1.ᛴᛱᛲᛵ;
                if (i4 >= i) {
                    r1.ᛴᛱᛲᛵ = i4 + i2;
                }
            }
        }
    }

    public final Object ᛵᲇᛴᲇ(String str, String str2, boolean z, ᲀᛶᛲᲀ r11) {
        ᛳᛶᲈᲇ r0 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
        return ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(ᛷᲀᛸᛱ.ᛲᛲᛸᲈ, new ᲇᛱᲈᛵ(this, str2, str, z, (ᛲᛲᛷ) null), r11);
    }

    public final void ᛶᛱᛸᛲ(String str, ᛲᲈᛶᲁ r4) {
        ᲇᲀᛲᛱ r2 = (ᲇᲀᛲᛱ) this.ᛲᛲᛸᲈ;
        synchronized (r2.ᲇᛲᛲᛳ) {
            if (r2.ᛸᛲᛵᲁ.ᲈᛵᲇᛶ(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            r2.ᛸᛲᛵᲁ.ᲁᲈᛳᛸ(str, r4);
        }
    }

    @Override // yyds.ᲁᲈᛶᛷ
    public final Object ᛶᛴᛵᲁ(ᲀᲁᛷᛳ r1, Object obj) {
        return ((ᛶᲀᲇᲁ) this.ᛲᛲᛸᲈ).ᛴᛱᛲᛵ(r1, obj);
    }

    public final ᛸᛸᛳᛶ ᛶᛵ(ᛳᛵᲁᲈ r5, int i) {
        ᛷᛱᲀᛷ r1;
        ᛸᛸᛳᛶ r6;
        ᛶᲀᲈᛳ r4 = (ᛶᲀᲈᛳ) this.ᛲᛲᛸᲈ;
        int i2 = r4.ᛸᛲᛵᲁ(r5);
        if (i2 >= 0 && (r1 = (ᛷᛱᲀᛷ) r4.ᲀᛵᛵᲁ(i2)) != null) {
            int i3 = r1.ᛶᛴᛵᲁ;
            if ((i3 & i) != 0) {
                int i4 = i3 & (~i);
                r1.ᛶᛴᛵᲁ = i4;
                if (i == 4) {
                    r6 = r1.ᲈᛵᲇᛶ;
                } else if (i == 8) {
                    r6 = r1.ᲇᛲᛲᛳ;
                } else {
                    ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Must provide flag PRE or POST");
                }
                if ((i4 & 12) == 0) {
                    r4.ᲁᲈᲁᛶ(i2);
                    r1.ᛶᛴᛵᲁ = 0;
                    r1.ᲈᛵᲇᛶ = null;
                    r1.ᲇᛲᛲᛳ = null;
                    ᛷᛱᲀᛷ.ᛸᛲᛵᲁ.ᲇᛲᛲᛳ(r1);
                }
                return r6;
            }
        }
        return null;
    }

    public final void ᛶᛷᛷᛶ(ᛳᛵᲁᲈ r7) {
        ᛴᛳᛵᛵ r0 = (ᛴᛳᛵᛵ) this.ᲁᲈᲁᛶ;
        for (int i = r0.ᛴᛱᛲᛵ() - 1; i >= 0; i--) {
            if (r7 == r0.ᛲᛲᛸᲈ(i)) {
                Object[] objArr = r0.ᲁᲈᲁᛶ;
                Object obj = objArr[i];
                Object obj2 = ᛸᲁᛴᛵ.ᲀᛵᛵᲁ;
                if (obj == obj2) {
                    break;
                }
                objArr[i] = obj2;
                r0.ᛴᛱᛲᛵ = true;
                break;
            }
        }
        ᛷᛱᲀᛷ r6 = (ᛷᛱᲀᛷ) ((ᛶᲀᲈᛳ) this.ᛲᛲᛸᲈ).remove(r7);
        if (r6 != null) {
            r6.ᛶᛴᛵᲁ = 0;
            r6.ᲈᛵᲇᛶ = null;
            r6.ᲇᛲᛲᛳ = null;
            ᛷᛱᲀᛷ.ᛸᛲᛵᲁ.ᲇᛲᛲᛳ(r6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ᛶᲈᛸ(ᲀᛶᛲᲀ r6) {
        ᲈᲈᛷᛲ r0;
        if (r6 instanceof ᲈᲈᛷᛲ) {
            r0 = (ᲈᲈᛷᛲ) r6;
            int i = r0.ᛷᲈᛸᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᛷᲈᛸᲀ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᲈᲈᛷᛲ(this, r6);
            }
        } else {
            r0 = new ᲈᲈᛷᛲ(this, r6);
        }
        Object obj = r0.ᛸᛳᛱᛷ;
        int i2 = r0.ᛷᲈᛸᲀ;
        ᛲᛲᛷ r2 = null;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᛳᛶᲈᲇ r7 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛷᲀᛸᛱ r8 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
            ᛷᲁᲇᛱ r1 = new ᛷᲁᲇᛱ(this, r2, (byte) 21);
            r0.ᛷᲈᛸᲀ = 1;
            obj = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r8, r1, r0);
            ᛱᲇᛶ r5 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (obj == r5) {
                return r5;
            }
        } else {
            if (i2 != 1) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-897910702608384L));
                return null;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-897837688164352L);
        return obj;
    }

    @Override // yyds.ᛲᛲᛱᛶ
    public final void ᛷᲈᛸᲀ(ᛷᛷᲈᛸ r18) {
        final ᲈᲁᛴᛳ r5 = (ᲈᲁᛴᛳ) this.ᲁᲈᲁᛶ;
        Context context = (Context) this.ᛲᛲᛸᲈ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-358991091208192L);
        View view = r18.ᲇᛲᛲᛳ();
        if (view != null) {
            ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.ᲁᲈᛳᛸ(view);
        }
        final ᛶᲀᛳᛲ r12 = new ᛶᲀᛳᛲ();
        r12.ᛴᛱᛲᛵ = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        final ᛶᲀᛳᛲ r13 = new ᛶᲀᛳᛲ();
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        WindowManager.LayoutParams layoutParams = r18.ᲇᛸᛵᛶ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-359021155979264L);
        final int color = context.getColor(1711669384);
        ((LinearLayout) r5.ᛴᛱᛲᛵ).post(new ᲈᲈᲁᲀ(r5, r18, (byte) 24));
        ((FrameLayout) r5.ᲁᛱᲇᛳ).setOnTouchListener(new ᛷᛶᲈᲈ(r5, new ᲁᛱᛲ(), new ᲁᛱᛲ(), new ᛷᛷᛳᛸ(), layoutParams, new ᛷᛷᛳᛸ(), displayMetrics, r18, (byte) 1));
        ((ImageView) r5.ᛲᛴᲁᛷ).setOnClickListener(new ᛸᲈᲀᛳ(r18, (byte) 2));
        ((TextView) r5.ᛷᲈᛸᲀ).setOnClickListener(new ᛱᲁᛲᛵ(r12, r5, r13, (Context) this.ᛲᛲᛸᲈ, color));
        TextView textView = (TextView) r5.ᲀᛵᛵᲁ;
        final Context context2 = (Context) this.ᛲᛲᛸᲈ;
        final byte b = 0;
        textView.setOnClickListener(new View.OnClickListener(r12, r13, r5, context2, color, b) { // from class: yyds.ᛷᲈᛵᲈ
            public final /* synthetic */ ᛶᲀᛳᛲ ᛲᛲᛸᲈ;
            public final /* synthetic */ byte ᛴᛱᛲᛵ;
            public final /* synthetic */ ᲈᲁᛴᛳ ᛸᛳᛱᛷ;
            public final /* synthetic */ int ᲀᛵᛵᲁ;
            public final /* synthetic */ ᛶᲀᛳᛲ ᲁᲈᲁᛶ;

            {
                this.ᛴᛱᛲᛵ = b;
                this.ᲀᛵᛵᲁ = color;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b2 = this.ᛴᛱᛲᛵ;
                int i = this.ᲀᛵᛵᲁ;
                ᲈᲁᛴᛳ r1 = this.ᛸᛳᛱᛷ;
                ᛶᲀᛳᛲ r2 = this.ᲁᲈᲁᛶ;
                ᛶᲀᛳᛲ r3 = this.ᛲᛲᛸᲈ;
                switch (b2) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        ᲇᛱᛳᛶ.ᛶᛲᲈᲈ(r3, r2, r1, i, -1);
                        break;
                    default:
                        ᲇᛱᛳᛶ.ᛶᛲᲈᲈ(r3, r2, r1, i, 1);
                        break;
                }
            }
        });
        TextView textView2 = (TextView) r5.ᛸᛳᛱᛷ;
        final Context context3 = (Context) this.ᛲᛲᛸᲈ;
        final byte b2 = 1;
        textView2.setOnClickListener(new View.OnClickListener(r12, r13, r5, context3, color, b2) { // from class: yyds.ᛷᲈᛵᲈ
            public final /* synthetic */ ᛶᲀᛳᛲ ᛲᛲᛸᲈ;
            public final /* synthetic */ byte ᛴᛱᛲᛵ;
            public final /* synthetic */ ᲈᲁᛴᛳ ᛸᛳᛱᛷ;
            public final /* synthetic */ int ᲀᛵᛵᲁ;
            public final /* synthetic */ ᛶᲀᛳᛲ ᲁᲈᲁᛶ;

            {
                this.ᛴᛱᛲᛵ = b2;
                this.ᲀᛵᛵᲁ = color;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = this.ᛴᛱᛲᛵ;
                int i = this.ᲀᛵᛵᲁ;
                ᲈᲁᛴᛳ r1 = this.ᛸᛳᛱᛷ;
                ᛶᲀᛳᛲ r2 = this.ᲁᲈᲁᛶ;
                ᛶᲀᛳᛲ r3 = this.ᛲᛲᛸᲈ;
                switch (b3) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        ᲇᛱᛳᛶ.ᛶᛲᲈᲈ(r3, r2, r1, i, -1);
                        break;
                    default:
                        ᲇᛱᛳᛶ.ᛶᛲᲈᲈ(r3, r2, r1, i, 1);
                        break;
                }
            }
        });
        ᛵᛱᛲᛴ(r12, r5, r13, context, color);
    }

    public final void ᛸᛲᛵᲁ() {
        int[] iArr = (int[]) this.ᛲᛲᛸᲈ;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        this.ᲁᲈᲁᛶ = null;
    }

    public final void ᛸᛲᲁᲀ(ᛳᛵᲁᲈ r1) {
        ᛷᛱᲀᛷ r0 = (ᛷᛱᲀᛷ) ((ᛶᲀᲈᛳ) this.ᛲᛲᛸᲈ).get(r1);
        if (r0 == null) {
            return;
        }
        r0.ᛶᛴᛵᲁ &= -2;
    }

    @Override // yyds.ᛳᛳᛵᛴ
    public final void ᛸᛳᛱᛷ(Bitmap bitmap, ᲇᛷᛴᛴ r2) throws IOException {
        IOException iOException = ((ᛵᛶᛲᲀ) this.ᲁᲈᲁᛶ).ᛲᛲᛸᲈ;
        if (iOException != null) {
            if (bitmap == null) {
                throw iOException;
            }
            r2.ᲇᛸᛵᛶ(bitmap);
            throw iOException;
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void ᛸᛳᛶᲁ() {
        Object[] objArr;
        ᛵᲈᛴᛳ r0 = (ᛵᲈᛴᛳ) this.ᛲᛲᛸᲈ;
        Arrays.sort(r0.ᛴᛱᛲᛵ, 0, r0.ᲁᲈᲁᛶ, ᲁᛶᛳᲈ.ᛸᛲᛵᲁ);
        int i = r0.ᲁᲈᲁᛶ;
        ᲀᛷᲈᲁ[] r2 = (ᲀᛷᲈᲁ[]) this.ᲁᲈᲁᛶ;
        if (r2 != null) {
            int length = r2.length;
            objArr = r2;
            if (length < i) {
                objArr = new ᲀᛷᲈᲁ[Math.max(16, i)];
            }
        } else {
            objArr = new ᲀᛷᲈᲁ[Math.max(16, i)];
        }
        this.ᲁᲈᲁᛶ = null;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = r0.ᛴᛱᛲᛵ[i2];
        }
        r0.ᛲᛲᛸᲈ();
        while (true) {
            i--;
            if (-1 >= i) {
                this.ᲁᲈᲁᛶ = objArr;
                return;
            }
            ᲀᛷᲈᲁ r1 = objArr[i];
            if (r1.ᲁᛳᛵᲀ) {
                ᲁᛵᲀᛵ(r1);
            }
            objArr[i] = 0;
        }
    }

    public final void ᲀᛱᛶ() {
        if (!((ᲇᲀᛲᛱ) this.ᛲᛲᛸᲈ).ᲁᲈᲁᛶ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Can not perform this action after onSaveInstanceState");
            return;
        }
        ᛶᲈᲁᛶ r1 = (ᛶᲈᲁᛶ) this.ᲁᲈᲁᛶ;
        if (r1 == null) {
            r1 = new ᛶᲈᲁᛶ(this);
        }
        this.ᲁᲈᲁᛶ = r1;
        try {
            ᲈᛷᛱᛶ.class.getDeclaredConstructor(null);
            ᛶᲈᲁᛶ r4 = (ᛶᲈᲁᛶ) this.ᲁᲈᲁᛶ;
            if (r4 != null) {
                r4.ᛶᛴᛵᲁ.add(ᲈᛷᛱᛶ.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + ᲈᛷᛱᛶ.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public final ᛳᛷᲈᛵ ᲀᛵᛵᲁ() {
        char c;
        ᲁᛷᛸᛸ r0 = (ᲁᛷᛸᛸ) this.ᲁᲈᲁᛶ;
        while (r0.ᛲᛴᲁᛷ(r0.ᛲᛲᛸᲈ) && ((c = r0.ᲇᛸᛵᛶ()) == ' ' || c == '\t' || c == '\n' || c == '\r')) {
            r0.ᲇᲈᛱᛵ(1);
        }
        char c2 = r0.ᲇᛸᛵᛶ();
        boolean z = false;
        if (!(c2 == '$' || c2 == '@')) {
            throw new ᲁᛸᲇᛶ("Path must start with '$' or '@'");
        }
        ᛴᲇᛸᲁ r3 = new ᛴᲇᛸᲁ(r0.ᲇᛸᛵᛶ());
        if (!r0.ᲁᲈᛳᛸ()) {
            r0.ᲇᲈᛱᛵ(1);
            if (r0.ᲇᛸᛵᛶ() != '.' && r0.ᲇᛸᛵᛶ() != '[') {
                ᛸᛴᲈᛳ("Illegal character at position " + r0.ᛲᛲᛸᲈ + " expected '.' or '['");
                throw null;
            }
            ᛴᛸᲁᛷ(new ᲁᲀᛵᲀ(r3, z));
        }
        return new ᛳᛷᲈᛵ(r3, r3.ᛲᛲᛸᲈ.equals("$"));
    }

    public final boolean ᲀᲈᛳᲁ(View view) {
        ᛵᛵᲁᲈ r0 = (ᛵᛵᲁᲈ) this.ᲁᲈᲁᛶ;
        ᲇᲁᛵᛸ r4 = (ᲇᲁᛵᛸ) this.ᛲᛲᛸᲈ;
        int i = r4.ᛵᛷᛶ();
        int i2 = r4.ᲇᛸᛵᛶ();
        int i3 = r4.ᛸᛳᛱᛷ(view);
        int i4 = r4.ᲈᛶᛱᛳ(view);
        r0.ᲈᛵᲇᛶ = i;
        r0.ᲇᛲᛲᛳ = i2;
        r0.ᛸᛲᛵᲁ = i3;
        r0.ᲇᛸᛵᛶ = i4;
        r0.ᛶᛴᛵᲁ = 24579;
        return r0.ᛶᛴᛵᲁ();
    }

    public final void ᲁᛱᲀᲈ(int i, int i2) {
        int[] iArr = (int[]) this.ᛲᛲᛸᲈ;
        if (iArr == null || i >= iArr.length) {
            return;
        }
        int i3 = i + i2;
        ᲈᛶᛱᛳ(i3);
        int[] iArr2 = (int[]) this.ᛲᛲᛸᲈ;
        System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
        int[] iArr3 = (int[]) this.ᛲᛲᛸᲈ;
        Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
        ArrayList arrayList = (ArrayList) this.ᲁᲈᲁᛶ;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ᛱᲁᲁ r2 = (ᛱᲁᲁ) ((ArrayList) this.ᲁᲈᲁᛶ).get(size);
                int i4 = r2.ᛴᛱᛲᛵ;
                if (i4 >= i) {
                    if (i4 < i3) {
                        ((ArrayList) this.ᲁᲈᲁᛶ).remove(size);
                    } else {
                        r2.ᛴᛱᛲᛵ = i4 - i2;
                    }
                }
            }
        }
    }

    public final Bundle ᲁᛱᲇᛳ(String str) {
        ᲇᲀᛲᛱ r3 = (ᲇᲀᛲᛱ) this.ᛲᛲᛸᲈ;
        if (!r3.ᛲᛲᛸᲈ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
            return null;
        }
        Bundle bundle = r3.ᛴᛱᛲᛵ;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.containsKey(str) ? ᲀᛷᛷᛱ.ᲇᲈᛷᲈ(bundle, str) : null;
        bundle.remove(str);
        if (bundle.isEmpty()) {
            r3.ᛴᛱᛲᛵ = null;
        }
        return bundle2;
    }

    public final void ᲁᛳᛵᲀ(Bundle bundle) {
        ᲇᲀᛲᛱ r3 = (ᲇᲀᛲᛱ) this.ᛲᛲᛸᲈ;
        ᲇᲇᲈᲀ r0 = r3.ᛶᛴᛵᲁ;
        if (!r3.ᲇᛸᛵᛶ) {
            r3.ᛶᛴᛵᲁ();
        }
        if (r0.ᲇᛸᛵᛶ().ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(ᲀᲈᛳᛸ.ᛸᛳᛱᛷ)) {
            ᛶᲀᲁᛲ.ᛶᛱᛳᛸ(r0.ᲇᛸᛵᛶ().ᛲᛲᛸᲈ, "performRestore cannot be called when owner is ");
            return;
        }
        if (r3.ᛲᛲᛸᲈ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("SavedStateRegistry was already restored.");
            return;
        }
        Bundle bundle2 = null;
        if (bundle != null && bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) {
            bundle2 = ᲀᛷᛷᛱ.ᲇᲈᛷᲈ(bundle, "androidx.lifecycle.BundlableSavedStateRegistry.key");
        }
        r3.ᛴᛱᛲᛵ = bundle2;
        r3.ᛲᛲᛸᲈ = true;
    }

    public final synchronized ArrayList ᲁᛵᛵᛶ(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.ᛲᛲᛸᲈ).iterator();
        while (it.hasNext()) {
            List<ᲁᛲᛷᲀ> list = (List) ((HashMap) this.ᲁᲈᲁᛶ).get((String) it.next());
            if (list != null) {
                for (ᲁᛲᛷᲀ r3 : list) {
                    if ((r3.ᛶᛴᛵᲁ.isAssignableFrom(cls) && cls2.isAssignableFrom(r3.ᲈᛵᲇᛶ)) && !arrayList.contains(r3.ᲈᛵᲇᛶ)) {
                        arrayList.add(r3.ᲈᛵᲇᛶ);
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // yyds.ᛲᛲᛱᛶ
    public final void ᲁᲈᛳᛸ(ᛷᛷᲈᛸ r3) {
        ViewOverlay overlay;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-359158594932736L);
        GradientDrawable gradientDrawable = ᛸᲁᲇᛱ.ᛴᛱᛲᛵ;
        if (gradientDrawable != null) {
            View view = ᛸᲁᲇᛱ.ᲇᛸᛵᛶ;
            if (view != null && (overlay = view.getOverlay()) != null) {
                overlay.remove(gradientDrawable);
            }
            ᛸᲁᲇᛱ.ᛴᛱᛲᛵ = null;
            ᛸᲁᲇᛱ.ᲇᛸᛵᛶ = null;
        }
        View view2 = r3.ᲇᛲᛲᛳ();
        if (view2 != null) {
            ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.getClass();
            ᛲᛲᛸᛴ.ᛵᛷᛶ(view2);
        }
    }

    @Override // yyds.ᛱᛷᛵᛱ
    public final boolean ᲁᲈᲁᛶ() {
        return ((ᛱᛷᛵᛱ) this.ᛲᛲᛸᲈ).ᲁᲈᲁᛶ();
    }

    @Override // yyds.ᲁᛴᲁᛱ
    public final void ᲇᛲᛲᛳ(Exception exc) {
        ᛸᛶᛶᛷ r0 = (ᛸᛶᛶᛷ) this.ᲁᲈᲁᛶ;
        ᲀᛱᛸᛷ r1 = (ᲀᛱᛸᛷ) this.ᛲᛲᛸᲈ;
        ᲀᛱᛸᛷ r2 = r0.ᛷᲈᛸᲀ;
        if (r2 == null || r2 != r1) {
            return;
        }
        ᛸᛶᛶᛷ r3 = (ᛸᛶᛶᛷ) this.ᲁᲈᲁᛶ;
        ᲀᛱᛸᛷ r4 = (ᲀᛱᛸᛷ) this.ᛲᛲᛸᲈ;
        ᛱᛴᛶᛲ r5 = r3.ᛲᛲᛸᲈ;
        ᛵᲇᛸᲁ r6 = r3.ᲁᲈᛳᛸ;
        ᛴᛴᲁᛲ r7 = r4.ᲈᛵᲇᛶ;
        r5.ᛶᛴᛵᲁ(r6, exc, r7, r7.ᲇᛸᛵᛶ());
    }

    public final LinearLayoutManager ᲇᛵᲀᛷ() {
        ᛵᛷᲇᛶ layoutManager = ((ᛶᲇᛸᛵ) this.ᛲᛲᛸᲈ).getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            if (linearLayoutManager.ᲇᲈᛱᛵ == 1) {
                return linearLayoutManager;
            }
        }
        return null;
    }

    @Override // yyds.ᛲᛲᛱᛶ
    public final void ᲇᛸᛵᛶ() {
        ViewOverlay overlay;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-359111350292480L);
        GradientDrawable gradientDrawable = ᛸᲁᲇᛱ.ᛴᛱᛲᛵ;
        if (gradientDrawable == null) {
            return;
        }
        View view = ᛸᲁᲇᛱ.ᲇᛸᛵᛶ;
        if (view != null && (overlay = view.getOverlay()) != null) {
            overlay.remove(gradientDrawable);
        }
        ᛸᲁᲇᛱ.ᛴᛱᛲᛵ = null;
        ᛸᲁᲇᛱ.ᲇᛸᛵᛶ = null;
    }

    public final String ᲇᲀᛴᛸ(ᲀᛱᲀᲀ r9) {
        String str;
        synchronized (((ᲈᛱᛱᛶ) this.ᛲᛲᛸᲈ)) {
            str = (String) ((ᲈᛱᛱᛶ) this.ᛲᛲᛸᲈ).ᛶᛴᛵᲁ(r9);
        }
        if (str == null) {
            ᲀᛳᛳᲈ r0 = (ᲀᛳᛳᲈ) ((ᛸᲀᲈᛷ) this.ᲁᲈᲁᛶ).ᛶᛴᛵᲁ();
            try {
                r9.ᲈᛵᲇᛶ(r0.ᛴᛱᛲᛵ);
                byte[] bArrDigest = r0.ᛴᛱᛲᛵ.digest();
                char[] cArr = ᲀᛵᛴᛶ.ᲈᛵᲇᛶ;
                synchronized (cArr) {
                    for (int i = 0; i < bArrDigest.length; i++) {
                        byte b = bArrDigest[i];
                        int i2 = i << 1;
                        char[] cArr2 = ᲀᛵᛴᛶ.ᛶᛴᛵᲁ;
                        cArr[i2] = cArr2[(b & 255) >>> 4];
                        cArr[i2 + 1] = cArr2[b & 15];
                    }
                    str = new String(cArr);
                }
                ((ᛸᲀᲈᛷ) this.ᲁᲈᲁᛶ).ᲇᛵᲀᛷ(r0);
            } catch (Throwable th) {
                ((ᛸᲀᲈᛷ) this.ᲁᲈᲁᛶ).ᲇᛵᲀᛷ(r0);
                throw th;
            }
        }
        synchronized (((ᲈᛱᛱᛶ) this.ᛲᛲᛸᲈ)) {
            ((ᲈᛱᛱᛶ) this.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ(r9, str);
        }
        return str;
    }

    @Override // yyds.ᛳᛳᛵᛴ
    public final void ᲇᲈᛱᛵ() {
        ᛸᛵᲀᛷ r1 = (ᛸᛵᲀᛷ) this.ᛲᛲᛸᲈ;
        synchronized (r1) {
            r1.ᲁᲈᲁᛶ = r1.ᛴᛱᛲᛵ.length;
        }
    }

    public final int ᲇᲈᛷᲈ() {
        Rect rect = (Rect) this.ᲁᲈᲁᛶ;
        ᛶᲇᛸᛵ r3 = (ᛶᲇᛸᛵ) this.ᛲᛲᛸᲈ;
        if (r3.getChildCount() == 0) {
            return 0;
        }
        ᛶᲇᛸᛵ.ᲇᛱᲈᛵ(rect, r3.getChildAt(0));
        return rect.height();
    }

    public final View ᲈᛴᛱᲇ(int i, int i2, int i3, int i4) {
        ᛵᛵᲁᲈ r0 = (ᛵᛵᲁᲈ) this.ᲁᲈᲁᛶ;
        ᲇᲁᛵᛸ r8 = (ᲇᲁᛵᛸ) this.ᛲᛲᛸᲈ;
        int i5 = r8.ᛵᛷᛶ();
        int i6 = r8.ᲇᛸᛵᛶ();
        int i7 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View view2 = r8.ᲇᲈᛱᛵ(i);
            int i8 = r8.ᛸᛳᛱᛷ(view2);
            int i9 = r8.ᲈᛶᛱᛳ(view2);
            r0.ᲈᛵᲇᛶ = i5;
            r0.ᲇᛲᛲᛳ = i6;
            r0.ᛸᛲᛵᲁ = i8;
            r0.ᲇᛸᛵᛶ = i9;
            if (i3 != 0) {
                r0.ᛶᛴᛵᲁ = i3;
                if (r0.ᛶᛴᛵᲁ()) {
                    return view2;
                }
            }
            if (i4 != 0) {
                r0.ᛶᛴᛵᲁ = i4;
                if (r0.ᛶᛴᛵᲁ()) {
                    view = view2;
                }
            }
            i += i7;
        }
        return view;
    }

    public final void ᲈᛵᲇᛶ(ᛳᛵᲁᲈ r2, ᛸᛸᛳᛶ r3) {
        ᛶᲀᲈᛳ r1 = (ᛶᲀᲈᛳ) this.ᛲᛲᛸᲈ;
        ᛷᛱᲀᛷ r0 = (ᛷᛱᲀᛷ) r1.get(r2);
        if (r0 == null) {
            r0 = ᛷᛱᲀᛷ.ᛶᛴᛵᲁ();
            r1.put(r2, r0);
        }
        r0.ᲇᛲᛲᛳ = r3;
        r0.ᛶᛴᛵᲁ |= 8;
    }

    public final void ᲈᛶᛱᛳ(int i) {
        int[] iArr = (int[]) this.ᛲᛲᛸᲈ;
        if (iArr == null) {
            int[] iArr2 = new int[Math.max(i, 10) + 1];
            this.ᛲᛲᛸᲈ = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i >= iArr.length) {
            int length = iArr.length;
            while (length <= i) {
                length <<= 1;
            }
            int[] iArr3 = new int[length];
            this.ᛲᛲᛸᲈ = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            int[] iArr4 = (int[]) this.ᛲᛲᛸᲈ;
            Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
        }
    }

    public /* synthetic */ ᲇᛱᛳᛶ(Object obj, Object obj2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
    }

    public ᲇᛱᛳᛶ(byte b) {
        this.ᛴᛱᛲᛵ = b;
        switch (b) {
            case 3:
                this.ᛲᛲᛸᲈ = new ᛴᲀᛶᛷ();
                this.ᲁᲈᲁᛶ = new ᛴᲀᛶᛷ();
                break;
            case 4:
                this.ᛲᛲᛸᲈ = new ᛵᲈᛴᛳ(new ᲀᛷᲈᲁ[16]);
                break;
            case 12:
                this.ᛲᛲᛸᲈ = new ArrayList();
                this.ᲁᲈᲁᛶ = new HashMap();
                break;
            case 13:
                this.ᛲᛲᛸᲈ = new ᲈᛱᛱᛶ(1000L);
                this.ᲁᲈᲁᛶ = ᛳᲁᛲᲁ.ᲁᛵᛵᛶ(10, new ᲁᛳᲀᛸ((byte) 13));
                break;
            case 22:
                break;
            case 24:
                this.ᛲᛲᛸᲈ = new ᲁᛷᛱᲀ((byte) 17);
                this.ᲁᲈᲁᛶ = new ᛵᛳᛲᛵ(16);
                break;
            case 27:
                this.ᛲᛲᛸᲈ = new ᛶᲀᲈᛳ(0);
                this.ᲁᲈᲁᛶ = new ᛴᛳᛵᛵ((Object) null);
                break;
            case 28:
                this.ᛲᛲᛸᲈ = new ᛵᲈᛴᛳ(new Reference[16]);
                this.ᲁᲈᲁᛶ = new ReferenceQueue();
                break;
            default:
                this.ᛲᛲᛸᲈ = new AtomicReference();
                this.ᲁᲈᲁᛶ = new ᛷᛲᛴᛲ(0);
                break;
        }
    }

    public ᲇᛱᛳᛶ(ᲇᲀᛲᛱ r2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        switch (b) {
            case 15:
                this.ᛲᛲᛸᲈ = r2;
                this.ᲁᲈᲁᛶ = new ᲇᛱᛳᛶ(r2, (byte) 14);
                break;
            default:
                this.ᛲᛲᛸᲈ = r2;
                break;
        }
    }

    public /* synthetic */ ᲇᛱᛳᛶ(byte b, Object obj, Object obj2, boolean z) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj2;
        this.ᲁᲈᲁᛶ = obj;
    }

    public ᲇᛱᛳᛶ(ᛸᲀᲈᛷ r3) {
        this.ᛴᛱᛲᛵ = (byte) 0;
        ᛸᲀᲈᛷ r0 = new ᛸᲀᲈᛷ(r3);
        this.ᲁᲈᲁᛶ = new ᛴᛱᛴᛳ((byte) 1);
        this.ᛲᛲᛸᲈ = r0;
    }

    public ᲇᛱᛳᛶ(ᛴᛳᛶᛲ r2) {
        this.ᛴᛱᛲᛵ = (byte) 10;
        this.ᲁᲈᲁᛶ = r2;
    }

    public ᲇᛱᛳᛶ(ᛶᲇᛸᛵ r2) {
        this.ᛴᛱᛲᛵ = (byte) 11;
        this.ᲁᲈᲁᛶ = new Rect();
        this.ᛲᛲᛸᲈ = r2;
    }

    public ᲇᛱᛳᛶ(View view) {
        this.ᛴᛱᛲᛵ = (byte) 20;
        this.ᛲᛲᛸᲈ = view;
        this.ᲁᲈᲁᛶ = view;
    }

    public ᲇᛱᛳᛶ(ᲇᲁᛵᛸ r2) {
        this.ᛴᛱᛲᛵ = (byte) 26;
        this.ᛲᛲᛸᲈ = r2;
        ᛵᛵᲁᲈ r3 = new ᛵᛵᲁᲈ();
        r3.ᛶᛴᛵᲁ = 0;
        this.ᲁᲈᲁᛶ = r3;
    }

    public ᲇᛱᛳᛶ(ᛴᛳᛳᛵ r1, Activity activity, List list, ᛶᲈᛴᛳ r4) {
        this.ᛴᛱᛲᛵ = (byte) 8;
        this.ᛲᛲᛸᲈ = r1;
        this.ᲁᲈᲁᛶ = r4;
    }
}
