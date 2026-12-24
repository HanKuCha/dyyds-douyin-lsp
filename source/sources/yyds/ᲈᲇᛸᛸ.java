package yyds;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲈᲇᛸᛸ {
    public static final ᲈᲇᛸᛸ ᛶᛴᛵᲁ = new ᲈᲇᛸᛸ();
    public static volatile ᛵᲈᛷ ᲇᛲᛲᛳ;
    public static final ᛲᲁᲇᛱ ᲈᛵᲇᛶ;

    static {
        ᛳᛶᲈᲇ r0 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
        ᛶᛴᛴᲇ r1 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
        ᛸᛶᲇᲇ r2 = ᲈᛳᛷᛷ.ᛸᛲᛵᲁ();
        r1.getClass();
        ᲈᛵᲇᛶ = ᲀᛷᛷᛱ.ᛶᛴᛵᲁ(ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(r1, r2));
    }

    public static ᛱᛲᛴᛸ ᛶᛴᛵᲁ(Context context, String str, String str2, String str3, String str4, List list) throws JSONException {
        if (list.isEmpty()) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-904215714598912L));
            return null;
        }
        ArrayList arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ᛲᲁᛶᛱ) it.next()).ᲈᛵᲇᛶ);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ((String) obj)) {
                arrayList2.add(obj);
            }
        }
        List list2 = ᲈᛴᛱᛵ.ᛳᛱᲈᛳ(arrayList2);
        ᲈᛶᛸᛱ.ᛶᛴᛵᲁ.getClass();
        ArrayList arrayList3 = ᲈᛶᛸᛱ.ᲈᛵᲇᛶ(context);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (list2.contains((String) obj2)) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : list2) {
            if (!arrayList3.contains((String) obj3)) {
                arrayList5.add(obj3);
            }
        }
        ArrayList arrayList6 = ᲈᛴᛱᛵ.ᲈᛵᛷᛶ(arrayList4, arrayList5);
        JSONArray jSONArray = new JSONArray();
        Iterator it2 = arrayList6.iterator();
        while (it2.hasNext()) {
            jSONArray.put((String) it2.next());
        }
        JSONArray jSONArray2 = new JSONArray();
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            jSONArray2.put(((ᛲᲁᛶᛱ) it3.next()).ᛶᛴᛵᲁ());
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-904262959239168L), str);
        jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-904310203879424L), str2);
        String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-904374628388864L);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-904430462963712L), str3);
        jSONObject2.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-904443347865600L), str4);
        jSONObject.put(str5, jSONObject2);
        jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-904464822702080L), true);
        jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-904524952244224L), jSONArray);
        String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-904572196884480L);
        String str7 = (String) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(arrayList6);
        if (str7 == null) {
            str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-904662391197696L);
        }
        jSONObject.put(str6, str7);
        jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-904666686164992L), jSONArray2);
        jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-904709635837952L), list.size());
        jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-904774060347392L), jCurrentTimeMillis);
        jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-904821304987648L), jCurrentTimeMillis);
        jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-904868549627904L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-904928679170048L));
        return new ᛱᛲᛴᛸ(jSONObject, list.size(), arrayList6.size());
    }

    public static void ᲈᛵᲇᛶ(Activity activity, ᛵᲈᛷ r8) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-904984513744896L), Locale.getDefault());
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-905053233221632L));
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        sb.append(ᛴᲁᲀᛱ.ᛲᛲᛸᲈ(activity));
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-905083297992704L));
        sb.append(r8.ᛶᛴᛵᲁ);
        sb.append('_');
        String str = r8.ᛸᛲᛵᲁ;
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-905139132567552L);
        }
        String str2 = ᛷᛶᲈᛳ.ᛳᛶᲇᛵ(40, ᛷᛶᲈᛳ.ᛲᛸᛱᛷ(Pattern.compile(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-905250801717248L)).matcher(Pattern.compile(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-905173492305920L)).matcher(str).replaceAll(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-905242211782656L))).replaceAll(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-905263686619136L)), '_'));
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
            str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-905272276553728L);
        }
        sb.append(str2);
        sb.append('_');
        sb.append(simpleDateFormat.format(new Date()));
        String str3 = ᲁᛴᛸᛱ.ᛶᛲᲁᲀ(-905113362763776L, sb);
        Intent intent = new Intent(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-903313771466752L));
        intent.setType(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-903476980224000L));
        intent.putExtra(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-903549994668032L), str3);
        intent.addCategory(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-903665958785024L));
        try {
            ᲇᛲᛲᛳ = r8;
            activity.startActivityForResult(Intent.createChooser(intent, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-903807692705792L) + r8.ᲈᛵᲇᛶ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-903820577607680L)), 6607);
        } catch (ActivityNotFoundException e) {
            ᲇᛲᛲᛳ = null;
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-903842052444160L));
            String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-903880707149824L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str4, e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00df  */
    /* JADX WARN: Code duplicated, block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object ᲇᛲᛲᛳ(Context context, Uri uri, ᛵᲈᛷ r19, ᲀᛶᛲᲀ r20) {
        ᲁᛸᲈᲀ r3;
        Uri uri2;
        ᛱᛲᛴᛸ r2;
        Uri uri3;
        ᛱᛲᛴᛸ r13;
        ᛷᲀᛸᛱ r0;
        ᛶᛵᛱᛶ r10;
        Uri uri4;
        ᛱᛲᛴᛸ r1;
        Context context2 = context;
        if (r20 instanceof ᲁᛸᲈᲀ) {
            r3 = (ᲁᛸᲈᲀ) r20;
            int i = r3.ᲁᛱᲇᛳ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r3.ᲁᛱᲇᛳ = i - Integer.MIN_VALUE;
            } else {
                r3 = new ᲁᛸᲈᲀ(this, r20);
            }
        } else {
            r3 = new ᲁᛸᲈᲀ(this, r20);
        }
        ᲁᛸᲈᲀ r7 = r3;
        Object obj = r7.ᲁᲈᛳᛸ;
        int i2 = r7.ᲁᛱᲇᛳ;
        ᛲᛲᛷ r14 = null;
        ᛱᲇᛶ r11 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            String str = r19.ᛶᛴᛵᲁ;
            String str2 = r19.ᲇᛲᛲᛳ;
            if (str.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-903919361855488L))) {
                r7.ᛸᛳᛱᛷ = context2;
                r7.ᲀᛵᛵᲁ = uri;
                r7.ᲁᛱᲇᛳ = 1;
                ᛳᛶᲈᲇ r4 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                obj = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(ᛷᲀᛸᛱ.ᛲᛲᛸᲈ, new ᛵᛱᛲᛴ(context2, str2, r14, (byte) 17), r7);
                if (obj != r11) {
                    uri2 = uri;
                    r2 = (ᛱᛲᛴᛸ) obj;
                    uri3 = uri2;
                    Context context3 = context2;
                    r13 = r2;
                    ᛳᛶᲈᲇ r5 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    r0 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
                    r10 = new ᛶᛵᛱᛶ(context3, uri3, r13, r14, (byte) 7);
                    r7.ᛸᛳᛱᛷ = null;
                    r7.ᲀᛵᛵᲁ = uri3;
                    r7.ᛷᲈᛸᲀ = r13;
                    r7.ᲁᛱᲇᛳ = 3;
                    if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r0, r10, r7) == r11) {
                        return r11;
                    }
                    uri4 = uri3;
                    r1 = r13;
                }
            } else {
                if (!str.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-903958016561152L))) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-903979491397632L));
                    return null;
                }
                String str3 = r19.ᛸᛲᛵᲁ;
                r7.ᛸᛳᛱᛷ = context2;
                r7.ᲀᛵᛵᲁ = uri;
                r7.ᲁᛱᲇᛳ = 2;
                ᛳᛶᲈᲇ r6 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                obj = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(ᛷᲀᛸᛱ.ᛲᛲᛸᲈ, new ᲇᛱᲈᛵ((Object) context2, (Object) str2, (Object) str3, r14, (byte) 17), r7);
                if (obj != r11) {
                    context2 = context;
                    uri2 = uri;
                    r2 = (ᛱᛲᛴᛸ) obj;
                    uri3 = uri2;
                    Context context4 = context2;
                    r13 = r2;
                    ᛳᛶᲈᲇ r8 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    r0 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
                    r10 = new ᛶᛵᛱᛶ(context4, uri3, r13, r14, (byte) 7);
                    r7.ᛸᛳᛱᛷ = null;
                    r7.ᲀᛵᛵᲁ = uri3;
                    r7.ᛷᲈᛸᲀ = r13;
                    r7.ᲁᛱᲇᛳ = 3;
                    if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r0, r10, r7) == r11) {
                        return r11;
                    }
                    uri4 = uri3;
                    r1 = r13;
                }
            }
            return r11;
        }
        if (i2 == 1) {
            uri2 = r7.ᲀᛵᛵᲁ;
            context2 = r7.ᛸᛳᛱᛷ;
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            r2 = (ᛱᛲᛴᛸ) obj;
            uri3 = uri2;
            Context context5 = context2;
            r13 = r2;
            ᛳᛶᲈᲇ r9 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            r0 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
            r10 = new ᛶᛵᛱᛶ(context5, uri3, r13, r14, (byte) 7);
            r7.ᛸᛳᛱᛷ = null;
            r7.ᲀᛵᛵᲁ = uri3;
            r7.ᛷᲈᛸᲀ = r13;
            r7.ᲁᛱᲇᛳ = 3;
            if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r0, r10, r7) == r11) {
                return r11;
            }
            uri4 = uri3;
            r1 = r13;
        } else if (i2 == 2) {
            uri2 = r7.ᲀᛵᛵᲁ;
            context2 = r7.ᛸᛳᛱᛷ;
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            r2 = (ᛱᛲᛴᛸ) obj;
            uri3 = uri2;
            Context context6 = context2;
            r13 = r2;
            ᛳᛶᲈᲇ r12 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            r0 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
            r10 = new ᛶᛵᛱᛶ(context6, uri3, r13, r14, (byte) 7);
            r7.ᛸᛳᛱᛷ = null;
            r7.ᲀᛵᛵᲁ = uri3;
            r7.ᛷᲈᛸᲀ = r13;
            r7.ᲁᛱᲇᛳ = 3;
            if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r0, r10, r7) == r11) {
                return r11;
            }
            uri4 = uri3;
            r1 = r13;
        } else {
            if (i2 != 3) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-904009556168704L));
                return null;
            }
            r1 = r7.ᛷᲈᛸᲀ;
            uri4 = r7.ᲀᛵᛵᲁ;
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        return new ᛸᲀᲁ(uri4, r1.ᲈᛵᲇᛶ, r1.ᲇᛲᛲᛳ);
    }
}
