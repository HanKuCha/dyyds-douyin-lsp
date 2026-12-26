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
import org.simpleframework.xml.strategy.Name;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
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
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("没有可导出的插眼数据");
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
        jSONObject.put("exportType", str);
        jSONObject.put("exportTypeName", str2);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(Name.MARK, str3);
        jSONObject2.put("name", str4);
        jSONObject.put("exportTarget", jSONObject2);
        jSONObject.put("partialExport", true);
        jSONObject.put("categories", jSONArray);
        String str5 = (String) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(arrayList6);
        if (str5 == null) {
            str5 = "";
        }
        jSONObject.put("lastSelectedCategory", str5);
        jSONObject.put("wardItems", jSONArray2);
        jSONObject.put("wardItemsCount", list.size());
        jSONObject.put("exportTime", jCurrentTimeMillis);
        jSONObject.put("backupTime", jCurrentTimeMillis);
        jSONObject.put("backupVersion", "261223130608");
        return new ᛱᛲᛴᛸ(jSONObject, list.size(), arrayList6.size());
    }

    public static void ᲈᛵᲇᛶ(Activity activity, ᛵᲈᛷ r8) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault());
        StringBuilder sb = new StringBuilder("Dyyds_");
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        sb.append(ᛴᲁᲀᛱ.ᛲᛲᛸᲈ(activity));
        sb.append("_ward_");
        sb.append(r8.ᛶᛴᛵᲁ);
        sb.append('_');
        String str = r8.ᛸᛲᛵᲁ;
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
            str = "unknown";
        }
        String str2 = ᛷᛶᲈᛳ.ᛳᛶᲇᛵ(40, ᛷᛶᲈᛳ.ᛲᛸᛱᛷ(Pattern.compile("_+").matcher(Pattern.compile("[\\\\/:*?\"<>|\\s]+").matcher(str).replaceAll("_")).replaceAll("_"), '_'));
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
            str2 = "unknown";
        }
        sb.append(str2);
        sb.append('_');
        sb.append(simpleDateFormat.format(new Date()));
        String str3 = ᲁᛴᛸᛱ.ᛶᛲᲁᲀ(-905113362763776L, sb);
        Intent intent = new Intent("android.intent.action.CREATE_DOCUMENT");
        intent.setType("application/json");
        intent.putExtra("android.intent.extra.TITLE", str3);
        intent.addCategory("android.intent.category.OPENABLE");
        try {
            ᲇᛲᛲᛳ = r8;
            activity.startActivityForResult(Intent.createChooser(intent, "保存" + r8.ᲈᛵᲇᛶ + "插眼数据"), 6607);
        } catch (ActivityNotFoundException e) {
            ᲇᛲᛲᛳ = null;
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("请安装文件管理器");
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("文件管理器未找到", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00ca  */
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
            if (str.equals("category")) {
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
                if (!str.equals("user")) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("未知导出类型");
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
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r1 = r7.ᛷᲈᛸᲀ;
            uri4 = r7.ᲀᛵᛵᲁ;
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        return new ᛸᲀᲁ(uri4, r1.ᲈᛵᲇᛶ, r1.ᲇᛲᛲᛳ);
    }
}
