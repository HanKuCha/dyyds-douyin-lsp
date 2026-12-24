package yyds;

import android.app.Dialog;
import android.content.Context;
import android.os.Trace;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛴᛲᲁᲈ implements Runnable {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᛷᲈᛸᲀ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᛴᛲᲁᲈ(ᛲᛷᛷᲈ r2, String str, Object obj, ᛶᛲᛲᛸ r5, String str2) {
        this.ᛴᛱᛲᛵ = (byte) 1;
        this.ᲁᲈᲁᛶ = r2;
        this.ᛲᛲᛸᲈ = str;
        this.ᛸᛳᛱᛷ = obj;
        this.ᲀᛵᛵᲁ = r5;
        this.ᛷᲈᛸᲀ = str2;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0080  */
    /* JADX WARN: Code duplicated, block: B:201:0x009e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0084  */
    /* JADX WARN: Code duplicated, block: B:23:0x008e  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:79:0x02a9  */
    @Override // java.lang.Runnable
    public final void run() {
        ᛷᲁᛷᛳ r2;
        boolean z;
        String string;
        ᲀᛳᛱᲈ r0;
        ᲀᛳᛱᲈ r10;
        Integer num;
        UrlModel urlModel;
        List list;
        Iterator it;
        Object next;
        String str;
        String str2;
        boolean zBooleanValue = false;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛵᛶᲀᛶ r1 = (ᛵᛶᲀᛶ) this.ᲁᲈᲁᛶ;
                ᲀᲈᲈᲁ r3 = (ᲀᲈᲈᲁ) this.ᛸᛳᛱᛷ;
                String str3 = (String) this.ᛲᛲᛸᲈ;
                ᛵᲇᛳᲀ r11 = (ᛵᲇᛳᲀ) this.ᲀᛵᛵᲁ;
                ᲈᲁᛶ r12 = (ᲈᲁᛶ) this.ᛷᲈᛸᲀ;
                Trace.beginSection("BackgroundTextMeasurement");
                try {
                    ᛷᛳᲇᛲ r4 = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ();
                    ᛷᲁᛷᛳ r5 = r4 instanceof ᛷᲁᛷᛳ ? (ᛷᲁᛷᛳ) r4 : null;
                    if (r5 == null || (r2 = r5.ᲇᲀᛴᛸ(null, null)) == null) {
                        throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                    }
                    try {
                        ᛷᛳᲇᛲ r6 = r2.ᲀᛵᛵᲁ();
                        try {
                            ᛵᛶᲀᛶ r7 = ᛷᛴᛱᲀ.ᛳᲈᲁᛲ(r1, r3);
                            ᛶᛳᛲᲇ r8 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                            ᛴᛶᛳᲈ r9 = new ᛴᛶᛳᲈ(str3, r7, r8, r8, r12, r11);
                            r9.ᛸᛳᛱᛷ.ᲇᛲᛲᛳ();
                            r9.ᲈᛵᲇᛶ();
                            ᛷᛳᲇᛲ.ᛵᛷᛶ(r6);
                            r2.ᲈᛴᛱᲇ().ᛸᛳᛱᛷ();
                            r2.ᲇᛲᛲᛳ();
                            Trace.endSection();
                            return;
                        } catch (Throwable th) {
                            ᛷᛳᲇᛲ.ᛵᛷᛶ(r6);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            r2.ᲇᛲᛲᛳ();
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    Trace.endSection();
                    throw th4;
                }
            case 1:
                ᛲᛷᛷᲈ r13 = (ᛲᛷᛷᲈ) this.ᲁᲈᲁᛶ;
                String str4 = (String) this.ᛲᛲᛸᲈ;
                Object obj = this.ᛸᛳᛱᛷ;
                ᛶᛲᛲᛸ r14 = (ᛶᛲᛲᛸ) this.ᲀᛵᛵᲁ;
                String str5 = (String) this.ᛷᲈᛸᲀ;
                try {
                    synchronized (r13) {
                        z = ((LinkedHashMap) r13.ᛸᛳᛱᛷ).get(str4) == obj;
                    }
                    if (z) {
                        long j = r14.ᲈᛵᲇᛶ;
                        Long lValueOf = j > 0 ? Long.valueOf(j) : null;
                        zBooleanValue = ((Boolean) ((ᛴᛲᛴᛲ) r13.ᲁᲈᲁᛶ).ᲀᛵᛵᲁ(str4, str5, r14.ᛶᛴᛵᲁ, Long.valueOf(Math.min(lValueOf != null ? lValueOf.longValue() : 4194304L, 4194304L)))).booleanValue();
                    }
                    r13.ᲈᛵᲇᛶ(obj, str4, zBooleanValue);
                    return;
                } catch (Throwable th5) {
                    r13.ᲈᛵᲇᛶ(obj, str4, false);
                    throw th5;
                }
            default:
                ViewGroup viewGroup = (ViewGroup) this.ᲁᲈᲁᛶ;
                ᛶᲀᛳᛲ r15 = (ᛶᲀᛳᛲ) this.ᛸᛳᛱᛷ;
                ᛲᛷᛷᲈ r16 = (ᛲᛷᛷᲈ) this.ᛲᛲᛸᲈ;
                Dialog dialog = (Dialog) this.ᲀᛵᛵᲁ;
                Context context = (Context) this.ᛷᲈᛸᲀ;
                ((LinearLayout) viewGroup.findViewById(1711866737)).setOnClickListener(new ᛵᛷᛳᛲ(dialog, context, r15, (byte) 0));
                Map map = ᛷᛱᛱ.ᛶᛴᛵᲁ;
                Aweme aweme = (Aweme) r15.ᛴᛱᛲᛵ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-622586119065600L);
                Music music = aweme.music;
                if (music == null || (urlModel = music.playUrl) == null) {
                    string = null;
                } else {
                    ᛴᲁᲀᛱ r17 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                    String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-622611888869376L);
                    r17.getClass();
                    String str7 = ᛴᲁᲀᛱ.ᛸᛳᛶᲁ(urlModel, str6);
                    if (str7 == null) {
                        str7 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(urlModel, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-622629068738560L));
                    }
                    if (str7 == null || (string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str7).toString()) == null) {
                        list = urlModel.urlList;
                        if (list != null) {
                            it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    str2 = (String) next;
                                    if (str2 != null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
                                    }
                                } else {
                                    next = null;
                                }
                            }
                            str = (String) next;
                            if (str != null) {
                                string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str).toString();
                            } else {
                                string = null;
                            }
                        } else {
                            string = null;
                        }
                    } else {
                        if (string.length() <= 0) {
                            string = null;
                        }
                        if (string == null) {
                            list = urlModel.urlList;
                            if (list != null) {
                                it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        str2 = (String) next;
                                        if (str2 != null) {
                                        }
                                    } else {
                                        next = null;
                                    }
                                }
                                str = (String) next;
                                if (str != null) {
                                    string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str).toString();
                                } else {
                                    string = null;
                                }
                            } else {
                                string = null;
                            }
                        }
                    }
                }
                LinearLayout linearLayout = (LinearLayout) r16.ᛸᛳᛱᛷ;
                LinearLayout linearLayout2 = (LinearLayout) r16.ᛷᲈᛸᲀ;
                if (string == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string)) {
                    linearLayout.setVisibility(8);
                } else {
                    linearLayout.setVisibility(0);
                    linearLayout.setOnClickListener(new ᛷᲁᛲᲈ(dialog, string, context, (byte) 2));
                }
                LinearLayout linearLayout3 = (LinearLayout) viewGroup.findViewById(1711867424);
                Aweme aweme2 = (Aweme) r15.ᛴᛱᛲᛵ;
                if (aweme2.awemeType == 68 || (num = aweme2.duration) == null || num.intValue() <= 0) {
                    linearLayout3.setVisibility(8);
                } else {
                    linearLayout3.setVisibility(0);
                    linearLayout3.setOnClickListener(new ᛵᛷᛳᛲ(dialog, context, r15, (byte) 3));
                }
                LinearLayout linearLayout4 = (LinearLayout) viewGroup.findViewById(1711866512);
                linearLayout4.setOnClickListener(new ᛵᛷᛳᛲ(dialog, context, r15));
                LinearLayout linearLayout5 = (LinearLayout) viewGroup.findViewById(1711866532);
                linearLayout5.setOnClickListener(new ᛵᛷᛳᛲ(dialog, context, r15, (byte) 5));
                linearLayout5.setOnLongClickListener(new ᲀᛵᲈᛵ(dialog, context, r15));
                ((TextView) viewGroup.findViewById(1711867399)).setText(String.valueOf(((Aweme) r15.ᛴᛱᛲᛵ).awemeType));
                List list2 = ((Aweme) r15.ᛴᛱᛲᛵ).images;
                if (list2 == null || list2.isEmpty()) {
                    linearLayout4.setVisibility(8);
                } else {
                    ((TextView) linearLayout4.findViewById(1711866510)).setText(String.valueOf(((Aweme) r15.ᛴᛱᛲᛵ).images.size()));
                    linearLayout4.setVisibility(0);
                }
                ᲀᛸᛴᛶ r18 = ᲀᛸᛴᛶ.ᛶᛴᛵᲁ;
                Aweme aweme3 = (Aweme) r15.ᛴᛱᛲᛵ;
                r18.getClass();
                List list3 = ᲀᛸᛴᛶ.ᲈᛵᲇᛶ(aweme3);
                LinearLayout linearLayout6 = (LinearLayout) viewGroup.findViewById(1711865973);
                linearLayout6.setVisibility(list3.isEmpty() ? 8 : 0);
                linearLayout6.setOnClickListener(new ᛲᲈᲁᛷ(context, list3, dialog, r15));
                ((TextView) linearLayout6.findViewById(1711865972)).setText(String.valueOf(list3.size()));
                ((LinearLayout) viewGroup.findViewById(1711866963)).setOnClickListener(new ᛴᛸᛲᛵ(dialog, context, (byte) 3));
                LinearLayout linearLayout7 = (LinearLayout) viewGroup.findViewById(1711867453);
                ᛸᛴᲇ r19 = ᛸᛴᲇ.ᲈᛶᛱᛳ.ᲇᛸᛵᛶ(context);
                String str8 = ((Aweme) r15.ᛴᛱᛲᛵ).aid;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1157313842384896L);
                boolean z2 = r19.ᲁᛵᛵᛶ(str8, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1157331022254080L));
                ((TextView) linearLayout7.findViewById(1711867452)).setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(z2 ? -1157343907155968L : -1157365381992448L));
                ImageView imageView = (ImageView) viewGroup.findViewById(1711867448);
                if (z2) {
                    imageView.setImageResource(1711800578);
                } else {
                    imageView.setImageResource(1711800579);
                }
                linearLayout7.setOnClickListener(new ᲈᛲᲀᛶ(dialog, context, r15, z2, (byte) 2));
                ((LinearLayout) viewGroup.findViewById(1711867451)).setOnClickListener(new ᛴᛸᛲᛵ(dialog, context, (byte) 4));
                ᛴᲁᲀᛱ r20 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                Object obj2 = r15.ᛴᛱᛲᛵ;
                String str9 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1157386856828928L);
                r20.getClass();
                String str10 = ᛴᲁᲀᛱ.ᛸᛳᛶᲁ(obj2, str9);
                LinearLayout linearLayout8 = (LinearLayout) viewGroup.findViewById(1711866975);
                if (str10 == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str10)) {
                    linearLayout8.setVisibility(8);
                } else {
                    linearLayout8.setOnClickListener(new ᛷᲁᛲᲈ(dialog, str10, context, (byte) 1));
                }
                LinearLayout linearLayout9 = (LinearLayout) viewGroup.findViewById(1711867417);
                if (str10 != null) {
                    try {
                        ᲁᛳᲇ r21 = new ᲁᛳᲇ();
                        r21.ᲇᛸᛵᛶ(null, str10);
                        r0 = r21.ᲈᛵᲇᛶ();
                    } catch (IllegalArgumentException unused) {
                        r0 = null;
                    }
                    if (r0 != null) {
                        ᲁᛳᲇ r22 = r0.ᛴᛱᛲᛵ();
                        r22.ᛸᛳᛱᛷ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-604633155768320L));
                        r22.ᛴᛱᛲᛵ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-604637450735616L));
                        r22.ᛸᛳᛱᛷ = null;
                        r22.ᛲᛲᛸᲈ = null;
                        r10 = r22.ᲈᛵᲇᛶ();
                    } else {
                        r10 = null;
                    }
                    break;
                } else {
                    r10 = null;
                }
                if (r10 != null) {
                    linearLayout9.setVisibility(0);
                    linearLayout9.setOnClickListener(new ᛲᲈᲁᛷ((Object) dialog, (Object) context, (Object) r15, (Object) r10, (byte) 19));
                } else {
                    linearLayout9.setVisibility(8);
                }
                Integer num2 = ((Aweme) r15.ᛴᛱᛲᛵ).duration;
                if (num2 == null || num2.intValue() <= 0 || ((Aweme) r15.ᛴᛱᛲᛵ).awemeType != 0) {
                    linearLayout2.setVisibility(8);
                } else {
                    linearLayout2.setVisibility(0);
                    linearLayout2.setOnClickListener(new ᛵᛷᛳᛲ(dialog, r15, context, (byte) 1));
                }
                ((LinearLayout) r16.ᲁᲈᲁᛶ).setOnClickListener(new ᛵᛷᛳᛲ(dialog, r15, context, (byte) 2));
                List list4 = ᲁᲇᲇᛴ.ᛶᛴᛵᲁ;
                LinearLayout linearLayout10 = (LinearLayout) r16.ᲀᛵᛵᲁ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1157425511534592L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-673223783485440L);
                List<ᲀᛲᲇᛸ> list5 = ᲁᲇᲇᛴ.ᛶᛴᛵᲁ;
                ArrayList arrayList = new ArrayList();
                for (ᲀᛲᲇᛸ r23 : list5) {
                    View viewFindViewById = linearLayout10.findViewById(r23.ᲇᛲᛲᛳ);
                    ᲇᲀᛶᛲ r24 = viewFindViewById != null ? new ᲇᲀᛶᛲ(r23.ᛶᛴᛵᲁ, viewFindViewById) : null;
                    if (r24 != null) {
                        arrayList.add(r24);
                    }
                }
                Map map2 = ᛲᲈᛴᛵ.ᲈᛴᛱᲇ(arrayList);
                LinkedHashMap linkedHashMap = new LinkedHashMap(ᛲᲈᛴᛵ.ᛷᲈᛸᲀ(map2.size()));
                for (Map.Entry entry : map2.entrySet()) {
                    linkedHashMap.put(entry.getKey(), Boolean.valueOf(((View) entry.getValue()).getVisibility() == 0));
                }
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                Set set = ᛷᛸᛵᛴ.ᛲᲈᛳᲀ();
                Iterator it2 = map2.values().iterator();
                while (it2.hasNext()) {
                    linearLayout10.removeView((View) it2.next());
                }
                Iterator it3 = ᲁᲇᲇᛴ.ᛶᛴᛵᲁ().iterator();
                while (it3.hasNext()) {
                    String str11 = ((ᲀᛲᲇᛸ) it3.next()).ᛶᛴᛵᲁ;
                    View view = (View) map2.get(str11);
                    if (view != null) {
                        linearLayout10.addView(view);
                        view.setVisibility((set.contains(str11) || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(linkedHashMap.get(str11), Boolean.TRUE)) ? 8 : 0);
                    }
                }
                return;
        }
    }

    public /* synthetic */ ᛴᛲᲁᲈ(Object obj, Serializable serializable, Object obj2, Object obj3, Object obj4, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᲁᲈᲁᛶ = obj;
        this.ᛸᛳᛱᛷ = serializable;
        this.ᛲᛲᛸᲈ = obj2;
        this.ᲀᛵᛵᲁ = obj3;
        this.ᛷᲈᛸᲀ = obj4;
    }
}
