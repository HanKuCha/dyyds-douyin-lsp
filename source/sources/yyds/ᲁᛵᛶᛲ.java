package yyds;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᲁᛵᛶᛲ implements ᛷᛲᲁᛶ {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᲁᛵᛶᛲ(Activity activity, String str, ᲁᛷᛷᛴ r4, ᛷᲀᛴᛱ r5) {
        this.ᛴᛱᛲᛵ = (byte) 0;
        this.ᛲᛲᛸᲈ = activity;
        this.ᲁᲈᲁᛶ = str;
        this.ᛸᛳᛱᛷ = r4;
        this.ᲀᛵᛵᲁ = r5;
    }

    /* JADX WARN: Code duplicated, block: B:85:0x0243  */
    /* JADX WARN: Code duplicated, block: B:87:0x025a  */
    /* JADX WARN: Code duplicated, block: B:88:0x025e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0260  */
    /* JADX WARN: Code duplicated, block: B:93:0x026d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0270  */
    @Override // yyds.ᛷᛲᲁᛶ
    public final Object ᲈᛵᲇᛶ() {
        ᛱᲈᲁᲀ r2;
        ᛸᲁᛱᲇ r16;
        Object obj;
        ᛸᲁᛱᲇ r3;
        Throwable th;
        boolean zBooleanValue;
        byte b = this.ᛴᛱᛲᛵ;
        boolean z = false;
        ᛲᛱᛴᲀ r4 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        byte b2 = 3;
        Object obj2 = this.ᲀᛵᛵᲁ;
        Object obj3 = this.ᛸᛳᛱᛷ;
        Object obj4 = this.ᲁᲈᲁᛶ;
        Object obj5 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Activity activity = (Activity) obj5;
                String str = (String) obj4;
                ᲁᛷᛷᛴ r7 = (ᲁᛷᛷᛴ) obj3;
                ᛷᲀᛴᛱ r6 = (ᛷᲀᛴᛱ) obj2;
                ᛶᛴᛶᛳ r0 = ᛶᛴᛶᛳ.ᛶᛴᛵᲁ;
                r0.getClass();
                if (activity.isFinishing() ? false : !activity.isDestroyed()) {
                    Window window = activity.getWindow();
                    View decorView = window != null ? window.getDecorView() : null;
                    ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
                    if (viewGroup == null) {
                        zBooleanValue = false;
                    } else {
                        WeakHashMap weakHashMap = ᛶᛴᛶᛳ.ᲈᛵᲇᛶ;
                        Map map = (Map) weakHashMap.get(activity);
                        ᛸᲁᛱᲇ r11 = map != null ? (ᛸᲁᛱᲇ) map.get(str) : null;
                        if (r11 != null) {
                            r11.ᛶᛴᛵᲁ();
                        }
                        try {
                            WeakHashMap weakHashMap2 = ᛶᛴᛶᛳ.ᲇᛲᛲᛳ;
                            Object obj6 = weakHashMap2.get(activity);
                            if (obj6 == null) {
                                obj6 = ᲈᛳᛷᛷ.ᛸᛳᛱᛷ(activity, viewGroup);
                                weakHashMap2.put(activity, obj6);
                            }
                            ᛱᲈᲁᲀ r12 = (ᛱᲈᲁᲀ) obj6;
                            if (r12.ᛸᛲᛵᲁ) {
                                throw new IllegalStateException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-245230292439040L).toString());
                            }
                            r12.ᲇᛲᛲᛳ++;
                            try {
                                ᛱᲈᲁᲀ r13 = (ᛱᲈᲁᲀ) obj6;
                                ᛱᛶᛶᲈ r14 = new ᛱᛶᛶᲈ(activity);
                                r14.setBackgroundColor(0);
                                r14.setClickable(false);
                                r14.setFocusable(false);
                                r14.setImportantForAccessibility(2);
                                r14.setViewCompositionStrategy(ᛱᲇᛵ.ᛵᛷᛶ);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-245367731392512L);
                                ᛴᛳᛵᛲ r15 = r13.ᲈᛵᲇᛶ;
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-288618052063232L);
                                r14.setTag(1711867431, r15.ᲈᛵᲇᛶ);
                                r14.setTag(1711867435, r15.ᲇᛲᛲᛳ);
                                r14.setTag(1711867434, r15.ᛸᛲᛵᲁ);
                                r14.setTag(1711867432, r15.ᲇᛸᛵᛶ);
                                r3 = new ᛸᲁᛱᲇ(activity, str, r14, r13);
                                try {
                                    r14.setContent(new ᲁᛷᛷᛴ(-1709638190, true, new ᛶᛱᲇᲇ(r13, r7, new ᛸᛱᛵᛲ(new ᲀᛶᛱᲀ(r0, activity, str)), b2)));
                                    Object linkedHashMap = weakHashMap.get(activity);
                                    if (linkedHashMap == null) {
                                        linkedHashMap = new LinkedHashMap();
                                        weakHashMap.put(activity, linkedHashMap);
                                    }
                                    ((Map) linkedHashMap).put(str, r3);
                                    viewGroup.addView(r14, new FrameLayout.LayoutParams(0, 0, 8388659));
                                    obj = Boolean.TRUE;
                                } catch (Throwable th2) {
                                    th = th2;
                                    r16 = r3;
                                    r2 = r12;
                                    r12 = r2;
                                    obj = new ᛴᲇᛴᛶ(th);
                                    r3 = r16;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                r2 = r12;
                                r16 = null;
                                r12 = r2;
                                obj = new ᛴᲇᛴᛶ(th);
                                r3 = r16;
                                th = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
                                if (th != null) {
                                    Log.e(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-172731244482560L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-172761309253632L), th);
                                    if (r3 != null) {
                                        r3.ᛶᛴᛵᲁ();
                                    } else if (r12 != null) {
                                        ᛶᛴᛶᛳ.ᛸᛲᛵᲁ(r12, activity);
                                    }
                                    obj = Boolean.FALSE;
                                }
                                zBooleanValue = ((Boolean) obj).booleanValue();
                                if (zBooleanValue) {
                                    z = true;
                                }
                                if (!z) {
                                    ᛶᛴᛶᛳ.ᲈᛵᲇᛶ(r6);
                                }
                                return Boolean.valueOf(z);
                            }
                            th = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
                            if (th != null) {
                                Log.e(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-172731244482560L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-172761309253632L), th);
                                if (r3 != null) {
                                    r3.ᛶᛴᛵᲁ();
                                } else if (r12 != null) {
                                    ᛶᛴᛶᛳ.ᛸᛲᛵᲁ(r12, activity);
                                }
                                obj = Boolean.FALSE;
                            }
                            zBooleanValue = ((Boolean) obj).booleanValue();
                        } catch (Throwable th4) {
                            th = th4;
                            r2 = null;
                        }
                    }
                    if (zBooleanValue) {
                        z = true;
                    }
                    break;
                }
                if (!z) {
                    ᛶᛴᛶᛳ.ᲈᛵᲇᛶ(r6);
                }
                return Boolean.valueOf(z);
            case 1:
                ᛷᛲᲁᛶ r1 = (ᛷᛲᲁᛶ) obj5;
                ᲀᛸᲁᛱ r8 = (ᲀᛸᲁᛱ) obj4;
                ᛶᛴᛶᛵ r9 = (ᛶᛴᛶᛵ) obj3;
                ᛶᛴᛶᛵ r10 = (ᛶᛴᛶᛵ) obj2;
                if (!((Boolean) r9.getValue()).booleanValue()) {
                    r9.setValue(Boolean.TRUE);
                    r1.ᲈᛵᲇᛶ();
                    r8.ᲁᲈᲁᛶ((Integer) r10.getValue());
                }
                return r4;
            case 2:
                Context context = (Context) obj4;
                Aweme aweme = (Aweme) obj3;
                ᛱᲈᲇᛳ r17 = (ᛱᲈᲇᛳ) obj2;
                ((ᛱᛷᲇᛸ) obj5).ᛶᛵ();
                if (r17 instanceof ᲇᲁᲁᲈ) {
                    ᛸᛴᛵᲈ r5 = ((ᲇᲁᲁᲈ) r17).ᛶᛴᛵᲁ;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-97865669545984L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-97900029284352L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-97930094055424L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context);
                    ArrayList arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(r5, 10));
                    ListIterator listIterator = r5.listIterator(0);
                    while (true) {
                        ᲇᛵᲈᛸ r18 = (ᲇᛵᲈᛸ) listIterator;
                        if (r18.hasNext()) {
                            ᛲᛶᛵᲁ r19 = (ᛲᛶᛵᲁ) r18.next();
                            String str2 = r19.ᛶᛴᛵᲁ;
                            List listSingletonList = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                            List listSingletonList2 = str2 != null ? Collections.singletonList(str2) : listSingletonList;
                            String str3 = r19.ᲈᛵᲇᛶ;
                            if (str3 != null) {
                                listSingletonList = Collections.singletonList(str3);
                            }
                            arrayList.add(new ᲇᲈᛸᛱ(listSingletonList2, listSingletonList, 4));
                        } else {
                            ᛴᛳᛳᛵ.ᛸᛲᛱᲀ(context, arrayList, aweme, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-97955863859200L));
                        }
                    }
                } else {
                    ᛲᛲᛷ r110 = null;
                    if (r17 instanceof ᛳᲁᛱᛸ) {
                        ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᲀᛴᛲᲈ(context, r17, aweme, null));
                    } else if (r17 instanceof ᲀᛳᲇᛴ) {
                        ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᲀᛴᛲᲈ(context, aweme, r17, r110, (byte) 1));
                    } else {
                        if (!(r17 instanceof ᲀᛱᛱᛱ)) {
                            ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                            return null;
                        }
                        ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᲀᛴᛲᲈ(context, aweme, r17, r110, (byte) 2));
                    }
                }
                return r4;
            default:
                ᛸᛴᲇ r111 = (ᛸᛴᲇ) obj5;
                String str4 = ((ᛲᲁᛶᛱ) obj4).ᛶᛴᛵᲁ;
                ᛲᛳᛱ r112 = new ᛲᛳᛱ((Context) obj3, (ᛶᲈᲇᛸ) obj2, (byte) 14);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1331758234079232L);
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, (ᛲᲁᲇᛱ) r111.ᲁᲈᲁᛶ, new ᛶᛴᛷᲀ(r111, str4, r112, null, (byte) 7));
                return r4;
        }
    }

    public /* synthetic */ ᲁᛵᛶᛲ(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
        this.ᛸᛳᛱᛷ = obj3;
        this.ᲀᛵᛵᲁ = obj4;
    }
}
