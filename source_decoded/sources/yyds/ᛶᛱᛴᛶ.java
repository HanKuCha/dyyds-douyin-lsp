package yyds;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛱᛴᛶ {
    public static ᲀᲁᛸ ᛲᛲᛸᲈ;
    public final Activity ᛶᛴᛵᲁ;
    public final ᛲᲁᲇᛱ ᛸᛲᛵᲁ;
    public ᛵᲀᛲᲀ ᲇᛲᛲᛳ;
    public final ᛱᛷᲇᛸ ᲈᛵᲇᛶ;
    public static final ᛲᲁᛴᛸ ᲇᛸᛵᛶ = new ᛲᲁᛴᛸ();
    public static final Object ᛴᛱᛲᛵ = new Object();

    public ᛶᛱᛴᛶ(Activity activity) {
        this.ᛶᛴᛵᲁ = activity;
        ᛳᛶᲈᲇ r0 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
        ᛶᛴᛴᲇ r1 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
        ᛶᛸᛳ r2 = new ᛶᛸᛳ(null);
        r1.getClass();
        this.ᛸᛲᛵᲁ = ᲀᛷᛷᛱ.ᛶᛴᛵᲁ(ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(r1, r2));
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(activity);
        byte b = 0;
        View viewInflate = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(activity).inflate(1712062527, (ViewGroup) null, false);
        int i = 1711866106;
        TextView textView = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866106);
        if (textView != null) {
            i = 1711866107;
            TextView textView2 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866107);
            if (textView2 != null) {
                i = 1711866108;
                TextView textView3 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866108);
                if (textView3 != null) {
                    i = 1711866121;
                    TextView textView4 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866121);
                    if (textView4 != null) {
                        i = 1711866122;
                        TextView textView5 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866122);
                        if (textView5 != null) {
                            i = 1711866123;
                            TextView textView6 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866123);
                            if (textView6 != null) {
                                ᲈᲈᛳᲁ r5 = new ᲈᲈᛳᲁ((ScrollView) viewInflate, textView, textView2, textView3, textView4, textView5, textView6);
                                ᛱᛷᲇᛸ r14 = ᛱᛷᲇᛸ.ᲁᛳᛵᲀ(activity);
                                r14.ᛱᛸᛷᛸ = "数据备份与恢复";
                                r14.ᛶᛷᛷᛶ();
                                r14.ᲇᲀᛴᛸ = new ᲇᛵᛴᛸ(r5, this, b);
                                r14.ᛶᛷᛷᛶ();
                                r14.ᛶᲈᛸ = "关闭";
                                r14.ᛶᛷᛷᛶ();
                                this.ᲈᛵᲇᛶ = r14;
                                return;
                            }
                        }
                    }
                }
            }
        }
        ᛱᛶᲁᛸ.ᛶᛲᲁᲀ("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        throw null;
    }

    public static ᲁᲈᲈᛴ ᛸᛲᛵᲁ(JSONObject jSONObject) {
        ᲈᛴ.ᛶᛴᛵᲁ.getClass();
        ᲁᲈᲈᛴ r6 = ᲈᛴ.ᛲᛴᲁᛷ(jSONObject);
        if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, "配置数据恢复完成", -940568317792256L) != 0) {
            int length = "配置数据恢复完成".length();
            int i = 0;
            while (i < length) {
                int i2 = i + 2000;
                if (i2 > length) {
                    i2 = length;
                }
                String strSubstring = "配置数据恢复完成".substring(i, i2);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                i = i2;
            }
        }
        return r6;
    }

    public static void ᛸᛳᛱᛷ(OutputStream outputStream, JSONObject jSONObject, long j, String str) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new ᛱᛸᛱᛶ(outputStream, j, str), ᛱᛶᛵᛷ.ᛶᛴᛵᲁ);
        outputStreamWriter.write(jSONObject.toString());
        outputStreamWriter.flush();
    }

    public static ᲇᲁᛱᛱ ᲇᛲᛲᛳ(BufferedInputStream bufferedInputStream) throws IOException {
        HashSet hashSet = new HashSet();
        ZipInputStream zipInputStream = new ZipInputStream(bufferedInputStream);
        try {
            JSONObject jSONObject = null;
            int i = 0;
            long j = 0;
            JSONObject jSONObject2 = null;
            for (ZipEntry nextEntry = zipInputStream.getNextEntry(); nextEntry != null; nextEntry = zipInputStream.getNextEntry()) {
                i++;
                if (i > 4) {
                    throw new IllegalArgumentException("ZIP 条目过多".toString());
                }
                if (nextEntry.isDirectory()) {
                    throw new IllegalArgumentException("ZIP 中不允许目录".toString());
                }
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(nextEntry.getName(), "config.json") && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(nextEntry.getName(), "ward_data.json")) {
                    throw new IllegalArgumentException("ZIP 中包含未知文件".toString());
                }
                if (!hashSet.add(nextEntry.getName())) {
                    throw new IllegalArgumentException(("ZIP 中包含重复文件: " + nextEntry.getName()).toString());
                }
                long j2 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(nextEntry.getName(), "config.json") ? 16777216L : 67108864L;
                if (nextEntry.getSize() >= 0 && nextEntry.getSize() > j2) {
                    throw new IllegalArgumentException((nextEntry.getName() + " 解压后过大").toString());
                }
                ᛳᛶᲀᛶ r9 = ᲈᛵᲇᛶ(zipInputStream, j2, nextEntry.getName());
                JSONObject jSONObject3 = r9.ᛶᛴᛵᲁ;
                j += r9.ᲈᛵᲇᛶ;
                if (j > 83886080) {
                    throw new IllegalArgumentException("ZIP 解压数据总量过大".toString());
                }
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(nextEntry.getName(), "config.json")) {
                    jSONObject = jSONObject3;
                } else {
                    jSONObject2 = jSONObject3;
                }
                zipInputStream.closeEntry();
            }
            zipInputStream.close();
            return new ᲇᲁᛱᛱ(jSONObject, jSONObject2);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(zipInputStream, th);
                throw th2;
            }
        }
    }

    public static ᛳᛶᲀᛶ ᲈᛵᲇᛶ(FilterInputStream filterInputStream, long j, String str) throws IOException {
        ᛷᲇᲁᲁ r0 = new ᛷᲇᲁᲁ(filterInputStream, j, str);
        InputStreamReader inputStreamReader = new InputStreamReader(r0, ᛱᛶᛵᛷ.ᛶᛴᛵᲁ);
        StringBuilder sb = new StringBuilder();
        char[] cArr = new char[8192];
        while (true) {
            int i = inputStreamReader.read(cArr);
            if (i < 0) {
                break;
            }
            sb.append(cArr, 0, i);
        }
        String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(ᛷᛶᲈᛳ.ᲇᛴᲈᲈ(sb.toString(), "\ufeff")).toString();
        if (string.length() <= 0) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(str.concat(" 为空"));
            return null;
        }
        try {
            return new ᛳᛶᲀᛶ(new JSONObject(string), r0.ᲁᲈᲁᛶ);
        } catch (JSONException e) {
            throw new IllegalArgumentException(str.concat(" 不是有效的 JSON 文件"), e);
        }
    }

    public final void ᛲᛲᛸᲈ(ᛴᛳᲁᛱ r9) {
        ᛲᲁᛴᛸ r0 = ᲇᛸᛵᛶ;
        ᲈᲀᛵ r1 = ᲈᲀᛵ.ᛴᛱᛲᛵ;
        r0.getClass();
        ᲀᲁᛸ r2 = ᛲᲁᛴᛸ.ᛶᛴᛵᲁ(r1, r9);
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("*/*");
        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/zip", "application/octet-stream", "application/json", "text/*"});
        intent.addCategory("android.intent.category.OPENABLE");
        try {
            synchronized (ᛴᛱᛲᛵ) {
                ᛲᛲᛸᲈ = r2;
            }
            this.ᛶᛴᛵᲁ.startActivityForResult(Intent.createChooser(intent, "选择" + r9.ᛴᛱᛲᛵ + "文件"), r2.ᛴᛱᛲᛵ);
        } catch (ActivityNotFoundException e) {
            synchronized (ᛴᛱᛲᛵ) {
                if (ᛲᛲᛸᲈ == r2) {
                    ᛲᛲᛸᲈ = null;
                }
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("请安装文件管理器");
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("文件管理器未找到", e);
            }
        }
    }

    public final void ᛴᛱᛲᛵ(ᛴᛳᲁᛱ r6, Context context) {
        ᛲᲁᛴᛸ r0 = ᲇᛸᛵᛶ;
        ᲈᲀᛵ r1 = ᲈᲀᛵ.ᛲᛲᛸᲈ;
        r0.getClass();
        ᲀᲁᛸ r2 = ᛲᲁᛴᛸ.ᛶᛴᛵᲁ(r1, r6);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault());
        StringBuilder sb = new StringBuilder("Dyyds_");
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        sb.append(ᛴᲁᲀᛱ.ᛲᛲᛸᲈ(context));
        sb.append('_');
        sb.append(r6.ᛲᛲᛸᲈ);
        sb.append('_');
        sb.append(simpleDateFormat.format(new Date()));
        sb.append('.');
        sb.append(r6.ᲁᲈᲁᛶ);
        String string = sb.toString();
        Intent intent = new Intent("android.intent.action.CREATE_DOCUMENT");
        intent.setType(r6.ᛸᛳᛱᛷ);
        intent.putExtra("android.intent.extra.TITLE", string);
        intent.addCategory("android.intent.category.OPENABLE");
        try {
            synchronized (ᛴᛱᛲᛵ) {
                ᛲᛲᛸᲈ = r2;
            }
            this.ᛶᛴᛵᲁ.startActivityForResult(Intent.createChooser(intent, "保存" + r6.ᛴᛱᛲᛵ + "文件"), r2.ᛴᛱᛲᛵ);
        } catch (ActivityNotFoundException e) {
            synchronized (ᛴᛱᛲᛵ) {
                if (ᛲᛲᛸᲈ == r2) {
                    ᛲᛲᛸᲈ = null;
                }
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("请安装文件管理器");
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("文件管理器未找到", e);
            }
        }
    }

    public final void ᛶᛴᛵᲁ() {
        this.ᛶᛴᛵᲁ.runOnUiThread(new ᲀᛱᛶ(this, (byte) 20));
    }

    public final void ᲁᲈᲁᛶ(String str) {
        this.ᛶᛴᛵᲁ.runOnUiThread(new ᲈᲁᛲᲀ(this, str, (byte) 1));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ᲇᛸᛵᛶ(Activity activity, JSONObject jSONObject, ᲀᛶᛲᲀ r7) {
        ᲀᛷᛴᛶ r0;
        if (r7 instanceof ᲀᛷᛴᛶ) {
            r0 = (ᲀᛷᛴᛶ) r7;
            int i = r0.ᛷᲈᛸᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᛷᲈᛸᲀ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᲀᛷᛴᛶ(this, r7);
            }
        } else {
            r0 = new ᲀᛷᛴᛶ(this, r7);
        }
        Object obj = r0.ᛸᛳᛱᛷ;
        int i2 = r0.ᛷᲈᛸᲀ;
        ᛲᛱᛴᲀ r2 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᲈᛴ r4 = ᲈᛴ.ᛶᛴᛵᲁ;
            r0.ᛷᲈᛸᲀ = 1;
            r4.getClass();
            ᛳᛶᲈᲇ r5 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            Object obj2 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(ᛷᲀᛸᛱ.ᛲᛲᛸᲈ, new ᲈᲀᛳᛱ(jSONObject, activity, null), r0);
            ᛱᲇᛶ r6 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (obj2 != r6) {
                obj2 = r2;
            }
            if (obj2 == r6) {
                return r6;
            }
        } else {
            if (i2 != 1) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, "插眼数据恢复完成", -940568317792256L) != 0) {
            int length = "插眼数据恢复完成".length();
            int i3 = 0;
            while (i3 < length) {
                int i4 = i3 + 2000;
                if (i4 > length) {
                    i4 = length;
                }
                String strSubstring = "插眼数据恢复完成".substring(i3, i4);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                i3 = i4;
            }
        }
        return r2;
    }
}
