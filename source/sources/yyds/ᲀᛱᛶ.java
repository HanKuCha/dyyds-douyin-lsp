package yyds;

import android.R;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Trace;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.awemes.MainActivity;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᲀᛱᛶ implements Runnable {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᲀᛱᛶ(Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
    }

    private final void ᛶᛴᛵᲁ() {
        ᛶᛶᛱᛶ r4 = (ᛶᛶᛱᛶ) this.ᛲᛲᛸᲈ;
        synchronized (r4.ᲁᲈᲁᛶ) {
            if (r4.ᲁᲈᛳᛸ == null) {
                return;
            }
            try {
                ᛳᛳᛶ r1 = r4.ᲇᛲᛲᛳ();
                int i = r1.ᛴᛱᛲᛵ;
                if (i == 2) {
                    synchronized (r4.ᲁᲈᲁᛶ) {
                    }
                }
                if (i != 0) {
                    throw new RuntimeException("fetchFonts result is not OK. (" + i + ")");
                }
                try {
                    Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                    Typeface typeface = ᛲᲁᛸ.ᛶᛴᛵᲁ(r4.ᛴᛱᛲᛵ, new ᛳᛳᛶ[]{r1}, 0);
                    MappedByteBuffer mappedByteBuffer = ᛶᛵᲈ.ᲈᛶᛱᛳ(r4.ᛴᛱᛲᛵ, r1.ᛶᛴᛵᲁ);
                    if (mappedByteBuffer == null || typeface == null) {
                        throw new RuntimeException("Unable to open file.");
                    }
                    try {
                        Trace.beginSection("EmojiCompat.MetadataRepo.create");
                        ᛶᛴᛲᲀ r2 = new ᛶᛴᛲᲀ(typeface, ᛳᛱᛶᛸ.ᲁᛵᲀᛵ(mappedByteBuffer));
                        Trace.endSection();
                        Trace.endSection();
                        synchronized (r4.ᲁᲈᲁᛶ) {
                            ᛲᛸᛸᛲ r3 = r4.ᲁᲈᛳᛸ;
                            if (r3 != null) {
                                r3.ᲇᲈᛱᛵ(r2);
                            }
                        }
                        r4.ᛶᛴᛵᲁ();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            } catch (Throwable th3) {
                synchronized (r4.ᲁᲈᲁᛶ) {
                    ᛲᛸᛸᛲ r5 = r4.ᲁᲈᛳᛸ;
                    if (r5 != null) {
                        r5.ᛲᛴᲁᛷ(th3);
                    }
                    r4.ᛶᛴᛵᲁ();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:263:0x05d1  */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        Field field;
        Object obj;
        Class cls;
        int iWidth;
        int iHeight;
        Integer num;
        Integer num2;
        ᲀᛱᛷᛸ r4;
        ᛱᲀᛱᛳ r5;
        View viewFindViewById;
        View viewFindFocus;
        int i2 = 0;
        ᲇᲀᛶᛲ r6 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᛷᲀᛸᛶ) this.ᛲᛲᛸᲈ).ᲈᛵᲇᛶ();
                return;
            case 1:
                ((ᛸᲇᛷᛶ) this.ᛲᛲᛸᲈ).ᲈᛵᲇᛶ();
                return;
            case 2:
                ᛵᲇᛷᲁ r0 = (ᛵᲇᛷᲁ) this.ᛲᛲᛸᲈ;
                Trace.beginSection("measureAndLayout");
                try {
                    r0.ᛸᛳᛱᛷ.ᲁᛵᲀᛵ(true);
                    Trace.endSection();
                    Trace.beginSection("checkForSemanticsChanges");
                    try {
                        r0.ᛶᛲᲁᲀ();
                        Trace.endSection();
                        r0.ᛵᛱᛲᛴ = false;
                        return;
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            case 3:
                ᛴᛸᲁᛵ r1 = (ᛴᛸᲁᛵ) this.ᛲᛲᛸᲈ;
                boolean z = r1.ᲁᲈᲁᛶ();
                ᲈᛲᛵᛷ r2 = r1.ᛴᛱᛲᛵ;
                if (z) {
                    Trace.beginSection("ContentCapture:changeChecker");
                    try {
                        r2.ᲁᛵᲀᛵ(true);
                        ᛱᛲᛱᲀ r3 = r1.ᛲᛴᲁᛷ;
                        int[] iArr = r3.ᲈᛵᲇᛶ;
                        long[] jArr = r3.ᛶᛴᛵᲁ;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i3 = 0;
                            while (true) {
                                long j = jArr[i3];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                                    int i5 = i2;
                                    while (i5 < i4) {
                                        if ((255 & j) < 128) {
                                            int i6 = iArr[(i3 << 3) + i5];
                                            if (!r1.ᛲᛲᛸᲈ().ᛶᛴᛵᲁ(i6)) {
                                                r1.ᛸᛳᛱᛷ.add(new ᛷᛱᛸᛷ(i6, r1.ᲁᛱᲇᛳ, 2, null));
                                                r1.ᲁᲈᛳᛸ.ᛸᛳᛶᲁ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
                                            }
                                        }
                                        j >>= 8;
                                        i5++;
                                        i3 = i3;
                                    }
                                    int i7 = i3;
                                    if (i4 == 8) {
                                        i = i7;
                                    }
                                } else {
                                    i = i3;
                                }
                                if (i != length) {
                                    i3 = i + 1;
                                    i2 = 0;
                                }
                            }
                        }
                        Trace.beginSection("ContentCapture:sendAppearEvents");
                        try {
                            r1.ᲀᛵᛵᲁ(r2.getSemanticsOwner().ᛶᛴᛵᲁ(), r1.ᲇᲈᛱᛵ);
                            Trace.endSection();
                            r1.ᛴᛱᛲᛵ(r1.ᛲᛲᛸᲈ());
                            r1.ᛶᛲᲁᲀ();
                            r1.ᛵᛷᛶ = false;
                            return;
                        } finally {
                            Trace.endSection();
                        }
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
                return;
            case 4:
                ᛷᛷᛲᲁ r7 = (ᛷᛷᛲᲁ) this.ᛲᛲᛸᲈ;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛸᛵᛴ.ᛵᲈᛲᛴ()) {
                    ᲁᲀᛵᲀ r8 = ᲇᛸᛸᛲ.ᲈᛵᲇᛶ;
                    r8.getClass();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-958925008015360L);
                    LinkedHashSet linkedHashSet = (LinkedHashSet) r8.ᛴᛱᛲᛵ;
                    if (linkedHashSet.add(r7)) {
                        if (linkedHashSet.size() > 256) {
                            linkedHashSet.remove(ᲈᛴᛱᛵ.ᛲᲁᛷᛶ(linkedHashSet));
                        }
                        for (Map.Entry entry : ᲇᛸᛸᛲ.ᲇᛲᛲᛳ.entrySet()) {
                            ViewGroup viewGroup = (ViewGroup) entry.getKey();
                            ᛵᛷᛱᛱ r9 = (ᛵᛷᛱᛱ) entry.getValue();
                            if (r9.ᛶᛴᛵᲁ.equals(r7)) {
                                if (r9.ᲇᛲᛲᛳ) {
                                    viewGroup.requestLayout();
                                    viewGroup.invalidate();
                                } else {
                                    ᲇᛸᛸᛲ r10 = ᲇᛸᛸᛲ.ᛶᛴᛵᲁ;
                                    boolean z2 = r9.ᲈᛵᲇᛶ;
                                    r10.getClass();
                                    ᲇᛸᛸᛲ.ᲇᛲᛲᛳ(viewGroup, true, z2);
                                }
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ArrayList<ᲇᲀᛶᛲ> arrayList = (ArrayList) this.ᛲᛲᛸᲈ;
                Method method = ᛴᛲᲁᛳ.ᛸᛴᲈᛳ;
                if (method == null || (field = ᛴᛲᲁᛳ.ᲈᛴᛱᲇ) == null) {
                    return;
                }
                for (ᲇᲀᛶᛲ r11 : arrayList) {
                    Object obj2 = r11.ᛴᛱᛲᛵ;
                    ᛷᛶᲁᛶ r12 = (ᛷᛶᲁᛶ) r11.ᛲᛲᛸᲈ;
                    ᛴᛲᲁᛳ r13 = ᛴᛲᲁᛳ.ᛶᛴᛵᲁ;
                    Comment comment = ᛴᛲᲁᛳ.ᲁᛱᲇᛳ(obj2);
                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(comment != null ? ᛴᛲᲁᛳ.ᛷᲈᛸᲀ(comment.cid) : null, r12.ᛶᛴᛵᲁ)) {
                        try {
                            field.setInt(obj2, r12.ᲈᛵᲇᛶ);
                            Object obj3 = r12.ᲇᛲᛲᛳ.get();
                            Object obj4 = (obj3 == null || (cls = ᛴᛲᲁᛳ.ᛶᛲᲁᲀ) == null) ? null : ᛴᛲᲁᛳ.ᛴᛱᛲᛵ(obj3, cls);
                            if (obj3 != null && obj4 == obj2) {
                                method.invoke(obj3, Integer.valueOf(r12.ᲈᛵᲇᛶ));
                            }
                            obj = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                        } catch (Throwable th4) {
                            obj = new ᛴᲇᛴᛶ(th4);
                        }
                        Throwable th5 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
                        if (th5 != null) {
                            String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-948372273369088L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, th5);
                        }
                    }
                }
                return;
            case 6:
                ᛷᛶᛲᛴ.ᛸᛲᛵᲁ((ᛷᛶᛲᛴ) this.ᛲᛲᛸᲈ);
                return;
            case 7:
                ᛷᛷᲇᲈ r14 = (ᛷᛷᲇᲈ) this.ᛲᛲᛸᲈ;
                ᛷᛷᲈᛸ r15 = r14.ᛲᛲᛸᲈ;
                FrameLayout frameLayout = r14.ᛴᛱᛲᛵ;
                if (r15 == null || r14.ᲀᛵᛵᲁ) {
                    return;
                }
                r14.ᲀᛵᛵᲁ = true;
                int width = frameLayout.getWidth();
                if (width < 1) {
                    width = 1;
                }
                int height = frameLayout.getHeight();
                if (height < 1) {
                    height = 1;
                }
                Rect rect = r14.ᲇᛲᛲᛳ();
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ((String) ᛷᛸᛵᛴ.ᛴᛳᛶᲇ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[118])).toString();
                if (string.length() != 0) {
                    List list = ᛷᛶᲈᛳ.ᛵᛵᛴ(string, new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-378941214298112L)}, 6);
                    if (list.size() == 2 && (num = ᲇᛱᛴᛱ.ᲁᛳᛵᲀ(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ((String) list.get(0)).toString())) != null && (num2 = ᲇᛱᛴᛱ.ᲁᛳᛵᲀ(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ((String) list.get(1)).toString())) != null) {
                        r6 = new ᲇᲀᛶᛲ(num, num2);
                    }
                }
                if (r6 != null) {
                    iWidth = ((Number) r6.ᛴᛱᛲᛵ).intValue();
                    iHeight = ((Number) r6.ᛲᛲᛸᲈ).intValue();
                } else {
                    iWidth = rect.left + ((rect.width() - width) / 2);
                    iHeight = ((rect.height() - height) / 2) + rect.top;
                }
                ᲇᲀᛶᛲ r16 = r14.ᲈᛵᲇᛶ(iWidth, iHeight, width, height);
                r15.ᲀᛵᛵᲁ(((Number) r16.ᛴᛱᛲᛵ).intValue(), ((Number) r16.ᛲᛲᛸᲈ).intValue());
                return;
            case 8:
                ᲀᛱᛷᛸ r17 = (ᲀᛱᛷᛸ) this.ᛲᛲᛸᲈ;
                ᛵᲈᲁᛴ.ᛳᲈᲁᛲ.remove(r17);
                ᛵᲈᲁᛴ.ᛲᛲᛸᲈ.getClass();
                LinkedHashSet<ViewGroup> linkedHashSet2 = new LinkedHashSet();
                Map map = ᛵᲈᲁᛴ.ᲇᲈᛱᛵ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1205670879170560L);
                synchronized (map) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1205718123810816L);
                    for (Map.Entry entry2 : map.entrySet()) {
                        ViewGroup viewGroup2 = (ViewGroup) entry2.getKey();
                        if (((ᲀᛱᛷᛸ) entry2.getValue()) == r17) {
                            linkedHashSet2.add(viewGroup2);
                        }
                    }
                }
                Map map2 = ᛵᲈᲁᛴ.ᛸᛳᛶᲁ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1205765368451072L);
                synchronized (map2) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1205791138254848L);
                    for (Map.Entry entry3 : map2.entrySet()) {
                        ViewGroup viewGroup3 = (ViewGroup) entry3.getKey();
                        ᛵᛷᛱᛵ r18 = (ᛵᛷᛱᛵ) ((WeakReference) entry3.getValue()).get();
                        if (((r18 == null || (r5 = r18.ᛶᛴᛵᲁ()) == null) ? null : r5.ᲈᛵᲇᛶ) == r17) {
                            linkedHashSet2.add(viewGroup3);
                        }
                        break;
                    }
                }
                for (ViewGroup viewGroup4 : linkedHashSet2) {
                    Map map3 = ᛵᲈᲁᛴ.ᲇᲈᛱᛵ;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1205816908058624L);
                    synchronized (map3) {
                        r4 = (ᲀᛱᛷᛸ) map3.get(viewGroup4);
                    }
                    if (r4 == null) {
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1205864152698880L);
                        synchronized (map3) {
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1205911397339136L);
                            map3.put(viewGroup4, r17);
                        }
                        r4 = r17;
                    }
                    ᛵᲈᲁᛴ.ᛲᛲᛸᲈ.ᲀᲈᛳᲁ(viewGroup4, r4, true, true);
                }
                return;
            case 9:
                ((ᲈᛸᲈᛷ) this.ᛲᛲᛸᲈ).ᲈᛵᲇᛶ();
                return;
            case 10:
                ᛶᛴᛵᲁ();
                return;
            case 11:
                ((ᛸᛴᛴᲁ) this.ᛲᛲᛸᲈ).ᲈᛵᲇᛶ();
                return;
            case 12:
                ((ᲁᛵᛶᛲ) this.ᛲᛲᛸᲈ).ᲈᛵᲇᛶ();
                return;
            case 13:
                ImageView imageView = (ImageView) this.ᛲᛲᛸᲈ;
                List list2 = MainActivity.ᛴᛸᲁᛷ;
                imageView.setRotation(imageView.getRotation() % 360.0f);
                return;
            case 14:
                LinearLayout linearLayout = (LinearLayout) this.ᛲᛲᛸᲈ;
                linearLayout.setAlpha(0.0f);
                linearLayout.setScaleX(0.88f);
                linearLayout.setScaleY(0.88f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(ObjectAnimator.ofFloat(linearLayout, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-347450514083840L), 0.0f, 1.0f), ObjectAnimator.ofFloat(linearLayout, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-347476283887616L), 0.88f, 1.0f), ObjectAnimator.ofFloat(linearLayout, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-347506348658688L), 0.88f, 1.0f));
                animatorSet.setDuration(180L);
                animatorSet.setInterpolator(new DecelerateInterpolator(2.0f));
                animatorSet.start();
                return;
            case 15:
                ((HorizontalScrollView) this.ᛲᛲᛸᲈ).fullScroll(66);
                return;
            case 16:
                ᲇᲇᛳᛳ r19 = (ᲇᲇᛳᛳ) this.ᛲᛲᛸᲈ;
                ᲁᲇᛷᲀ r20 = (ᲁᲇᛷᲀ) r19.ᲇᛸᛵᛶ;
                if (!r20.isAdded() || r20.isRemoving() || ᲈᲀᛳᛷ.ᛵᛷᛶ(r20.getActivity())) {
                    return;
                }
                ᲇᛱᛳᛶ r21 = (ᲇᛱᛳᛶ) r19.ᛴᛱᛲᛵ;
                r19.ᛴᛱᛲᛵ = null;
                if (r21 != null) {
                    ((ᛴᛳᛳᛵ) r21.ᛲᛲᛸᲈ).getClass();
                    ((ᛶᲈᛴᛳ) r21.ᲁᲈᲁᛶ).run();
                }
                r19.ᲇᛲᛲᛳ = true;
                r20.ᛶᛴᛵᲁ();
                return;
            case 17:
                ((ᛲᛷᛷᲈ) this.ᛲᛲᛸᲈ).ᛴᛱᛲᛵ();
                return;
            case 18:
                ᲇᛷᛲᛶ r22 = (ᲇᛷᛲᛶ) this.ᛲᛲᛸᲈ;
                ᲀᲇᛷᛶ r23 = r22.ᛷᲈᛸᲀ;
                if (r22.ᛲᛲᛸᲈ == 0) {
                    r22.ᲁᲈᲁᛶ = true;
                    r23.ᛸᛲᛵᲁ(ᛶᛴᛳᛲ.ON_PAUSE);
                }
                if (r22.ᛴᛱᛲᛵ == 0 && r22.ᲁᲈᲁᛶ) {
                    r23.ᛸᛲᛵᲁ(ᛶᛴᛳᛲ.ON_STOP);
                    r22.ᛸᛳᛱᛷ = true;
                    return;
                }
                return;
            case 19:
                ((ᛱᛱᛵᛵ) this.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ(ᲈᛲᲈᛸ.ᛴᛱᛲᛵ, 0L);
                return;
            case 20:
                ᛶᛱᛴᛶ r24 = (ᛶᛱᛴᛶ) this.ᛲᛲᛸᲈ;
                ᛵᲀᛲᲀ r25 = r24.ᲇᛲᛲᛳ;
                if (r25 != null) {
                    r25.ᛴᛸᲁᛷ();
                }
                r24.ᲇᛲᛲᛳ = null;
                return;
            case 21:
                ᛴᛲᲈᲀ r26 = (ᛴᛲᲈᲀ) this.ᛲᛲᛸᲈ;
                r26.ᲇᛸᛵᛶ = null;
                ᛸᲀᲈᛷ r27 = r26.ᲈᛵᲇᛶ;
                ᛵᲈᛴᛳ r28 = r26.ᛸᛲᛵᲁ;
                View view = r26.ᛶᛴᛵᲁ;
                if (!view.isFocused() && (viewFindFocus = view.getRootView().findFocus()) != null && viewFindFocus.onCheckIsTextEditor()) {
                    r28.ᛲᛲᛸᲈ();
                    return;
                }
                Object[] objArr = r28.ᛴᛱᛲᛵ;
                int i8 = r28.ᲁᲈᲁᛶ;
                Boolean bool = null;
                Boolean boolValueOf = null;
                for (int i9 = 0; i9 < i8; i9++) {
                    ᲈᲀᲀᛶ r110 = (ᲈᲀᲀᛶ) objArr[i9];
                    int iOrdinal = r110.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1) {
                            bool = Boolean.FALSE;
                        } else if (iOrdinal != 2 && iOrdinal != 3) {
                            ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                            return;
                        } else if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool, Boolean.FALSE)) {
                            boolValueOf = Boolean.valueOf(r110 == ᲈᲀᲀᛶ.ᛴᛱᛲᛵ);
                        }
                    } else {
                        bool = Boolean.TRUE;
                    }
                    boolValueOf = bool;
                }
                r28.ᛲᛲᛸᲈ();
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool, Boolean.TRUE)) {
                    ((InputMethodManager) ((ᲀᛳᲈᲈ) r27.ᛲᛲᛸᲈ).getValue()).restartInput((View) r27.ᲁᲈᲁᛶ);
                }
                if (boolValueOf != null) {
                    if (boolValueOf.booleanValue()) {
                        ᲇᛱᛳᛶ r29 = (ᲇᛱᛳᛶ) ((ᛸᛴᲀᲈ) r27.ᛸᛳᛱᛷ).ᛲᛲᛸᲈ;
                        View view2 = (View) r29.ᲁᲈᲁᛶ;
                        if (view2 != null && Build.VERSION.SDK_INT < 33) {
                            ((InputMethodManager) view2.getContext().getSystemService("input_method")).isActive();
                        }
                        WindowInsetsController windowInsetsController = view2 != null ? view2.getWindowInsetsController() : null;
                        if (windowInsetsController != null) {
                            windowInsetsController.show(WindowInsets.Type.ime());
                        }
                        View view3 = (View) r29.ᛲᛲᛸᲈ;
                        if (view3 != null) {
                            if (view3.isInEditMode() || view3.onCheckIsTextEditor()) {
                                view3.requestFocus();
                                viewFindViewById = view3;
                            } else {
                                viewFindViewById = view3.getRootView().findFocus();
                            }
                            if (viewFindViewById == null) {
                                viewFindViewById = view3.getRootView().findViewById(R.id.content);
                            }
                            if (viewFindViewById != null && viewFindViewById.hasWindowFocus()) {
                                viewFindViewById.post(new ᛴᛴᛱᛳ(viewFindViewById, (byte) 3));
                            }
                        }
                    } else {
                        ᲇᛱᛳᛶ r30 = (ᲇᛱᛳᛶ) ((ᛸᛴᲀᲈ) r27.ᛸᛳᛱᛷ).ᛲᛲᛸᲈ;
                        View view4 = (View) r30.ᲁᲈᲁᛶ;
                        WindowInsetsController windowInsetsController2 = view4 != null ? view4.getWindowInsetsController() : null;
                        if (windowInsetsController2 != null) {
                            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                            WindowInsetsController.OnControllableInsetsChangedListener onControllableInsetsChangedListener = new WindowInsetsController.OnControllableInsetsChangedListener() { // from class: yyds.ᲈᲁᲇᛵ
                                @Override // android.view.WindowInsetsController.OnControllableInsetsChangedListener
                                public final void onControllableInsetsChanged(WindowInsetsController windowInsetsController3, int i10) {
                                    atomicBoolean.set((i10 & 8) != 0);
                                }
                            };
                            windowInsetsController2.addOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
                            if (!atomicBoolean.get() && view4 != null) {
                                ((InputMethodManager) view4.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view4.getWindowToken(), 0);
                            }
                            windowInsetsController2.removeOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
                            windowInsetsController2.hide(WindowInsets.Type.ime());
                        } else {
                            View view5 = (View) r30.ᛲᛲᛸᲈ;
                            if (view5 != null) {
                                ((InputMethodManager) view5.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view5.getWindowToken(), 0);
                            }
                        }
                    }
                }
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool, Boolean.FALSE)) {
                    ((InputMethodManager) ((ᲀᛳᲈᲈ) r27.ᛲᛲᛸᲈ).getValue()).restartInput((View) r27.ᲁᲈᲁᛶ);
                    return;
                }
                return;
            default:
                ((ᲀᲁᲇᲀ) this.ᛲᛲᛸᲈ).ᛲᛲᛸᲈ.ᛶᛴᛵᲁ();
                return;
        }
    }
}
