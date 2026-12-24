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
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᛱᛴᛶ {
    public static ᲀᲁᛸ ᛲᛲᛸᲈ;
    public static final Object ᛴᛱᛲᛵ;
    public static final ᛲᲁᛴᛸ ᲇᛸᛵᛶ;
    public final Activity ᛶᛴᛵᲁ;
    public final ᛲᲁᲇᛱ ᛸᛲᛵᲁ;
    public ᛵᲀᛲᲀ ᲇᛲᛲᛳ;
    public final ᛱᛷᲇᛸ ᲈᛵᲇᛶ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-79195446710272L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-79246986317824L);
        ᲇᛸᛵᛶ = new ᛲᲁᛴᛸ();
        ᛴᛱᛲᛵ = new Object();
    }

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
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-76386538098688L);
                                ᛱᛷᲇᛸ r14 = ᛱᛷᲇᛸ.ᲁᛳᛵᲀ(activity);
                                r14.ᛱᛸᛷᛸ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-76442372673536L);
                                r14.ᛶᛷᛷᛶ();
                                r14.ᲇᲀᛴᛸ = new ᲇᛵᛴᛸ(r5, this, b);
                                r14.ᛶᛷᛷᛶ();
                                r14.ᛶᲈᛸ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-76476732411904L);
                                r14.ᛶᛷᛷᛶ();
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-76489617313792L);
                                this.ᲈᛵᲇᛶ = r14;
                                return;
                            }
                        }
                    }
                }
            }
        }
        ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1429266876600320L).concat(viewInflate.getResources().getResourceName(i)));
        throw null;
    }

    public static ᲁᲈᲈᛴ ᛸᛲᛵᲁ(JSONObject jSONObject) {
        ᲈᛴ.ᛶᛴᛵᲁ.getClass();
        ᲁᲈᲈᛴ r6 = ᲈᛴ.ᛲᛴᲁᛷ(jSONObject);
        String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-78710115405824L);
        if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str, -940568317792256L) != 0) {
            int length = str.length();
            int i = 0;
            while (i < length) {
                int i2 = i + 2000;
                if (i2 > length) {
                    i2 = length;
                }
                String strSubstring = str.substring(i, i2);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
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
                    throw new IllegalArgumentException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-78151769657344L).toString());
                }
                if (nextEntry.isDirectory()) {
                    throw new IllegalArgumentException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-78190424363008L).toString());
                }
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(nextEntry.getName(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-78237669003264L)) && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(nextEntry.getName(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-78289208610816L))) {
                    throw new IllegalArgumentException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-78353633120256L).toString());
                }
                if (!hashSet.add(nextEntry.getName())) {
                    throw new IllegalArgumentException((ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-78405172727808L) + nextEntry.getName()).toString());
                }
                long j2 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(nextEntry.getName(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-78465302269952L)) ? 16777216L : 67108864L;
                if (nextEntry.getSize() >= 0 && nextEntry.getSize() > j2) {
                    throw new IllegalArgumentException((nextEntry.getName() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-78516841877504L)).toString());
                }
                String name = nextEntry.getName();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-78546906648576L);
                ᛳᛶᲀᛶ r9 = ᲈᛵᲇᛶ(zipInputStream, j2, name);
                JSONObject jSONObject3 = r9.ᛶᛴᛵᲁ;
                j += r9.ᲈᛵᲇᛶ;
                if (j > 83886080) {
                    throw new IllegalArgumentException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-78602741223424L).toString());
                }
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(nextEntry.getName(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-78658575798272L))) {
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
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-78993583247360L);
        }
        String string = sb.toString();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-79045122854912L);
        String string2 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(ᛷᛶᲈᛳ.ᲇᛴᲈᲈ(string, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-79105252397056L))).toString();
        if (string2.length() <= 0) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(str.concat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-79113842331648L)));
            return null;
        }
        try {
            return new ᛳᛶᲀᛶ(new JSONObject(string2), r0.ᲁᲈᲁᛶ);
        } catch (JSONException e) {
            throw new IllegalArgumentException(str.concat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-79131022200832L)), e);
        }
    }

    public final void ᛲᛲᛸᲈ(ᛴᛳᲁᛱ r9) {
        ᛲᲁᛴᛸ r0 = ᲇᛸᛵᛶ;
        ᲈᲀᛵ r1 = ᲈᲀᛵ.ᛴᛱᛲᛵ;
        r0.getClass();
        ᲀᲁᛸ r2 = ᛲᲁᛴᛸ.ᛶᛴᛵᲁ(r1, r9);
        Intent intent = new Intent(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-76562631757824L));
        intent.setType(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-76708660645888L));
        intent.putExtra(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-76725840515072L), new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-76863279468544L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-76931998945280L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-77039373127680L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-77112387571712L)});
        intent.addCategory(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-77142452342784L));
        try {
            synchronized (ᛴᛱᛲᛵ) {
                ᛲᛲᛸᲈ = r2;
            }
            this.ᛶᛴᛵᲁ.startActivityForResult(Intent.createChooser(intent, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-77284186263552L) + r9.ᛴᛱᛲᛵ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-77297071165440L)), r2.ᛴᛱᛲᛵ);
        } catch (ActivityNotFoundException e) {
            synchronized (ᛴᛱᛲᛵ) {
                if (ᛲᛲᛸᲈ == r2) {
                    ᛲᛲᛸᲈ = null;
                }
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-77309956067328L));
                String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-77348610772992L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, e);
            }
        }
    }

    public final void ᛴᛱᛲᛵ(ᛴᛳᲁᛱ r6, Context context) {
        ᛲᲁᛴᛸ r0 = ᲇᛸᛵᛶ;
        ᲈᲀᛵ r1 = ᲈᲀᛵ.ᛲᛲᛸᲈ;
        r0.getClass();
        ᲀᲁᛸ r2 = ᛲᲁᛴᛸ.ᛶᛴᛵᲁ(r1, r6);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-77387265478656L), Locale.getDefault());
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-77455984955392L));
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        sb.append(ᛴᲁᲀᛱ.ᛲᛲᛸᲈ(context));
        sb.append('_');
        sb.append(r6.ᛲᛲᛸᲈ);
        sb.append('_');
        sb.append(simpleDateFormat.format(new Date()));
        sb.append('.');
        sb.append(r6.ᲁᲈᲁᛶ);
        String string = sb.toString();
        Intent intent = new Intent(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-77486049726464L));
        intent.setType(r6.ᛸᛳᛱᛷ);
        intent.putExtra(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-77649258483712L), string);
        intent.addCategory(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-77765222600704L));
        try {
            synchronized (ᛴᛱᛲᛵ) {
                ᛲᛲᛸᲈ = r2;
            }
            this.ᛶᛴᛵᲁ.startActivityForResult(Intent.createChooser(intent, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-77906956521472L) + r6.ᛴᛱᛲᛵ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-77919841423360L)), r2.ᛴᛱᛲᛵ);
        } catch (ActivityNotFoundException e) {
            synchronized (ᛴᛱᛲᛵ) {
                if (ᛲᛲᛸᲈ == r2) {
                    ᛲᛲᛸᲈ = null;
                }
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-77932726325248L));
                String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-77971381030912L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, e);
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
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-78787424817152L));
                return null;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-78748770111488L);
        if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str, -940568317792256L) != 0) {
            int length = str.length();
            int i3 = 0;
            while (i3 < length) {
                int i4 = i3 + 2000;
                if (i4 > length) {
                    i4 = length;
                }
                String strSubstring = str.substring(i3, i4);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                i3 = i4;
            }
        }
        return r2;
    }
}
