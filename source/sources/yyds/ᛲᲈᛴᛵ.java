package yyds;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import com.android.NativeUtil;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.io.IOException;
import java.io.StringReader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ᛲᲈᛴᛵ {
    public static WeakReference ᲇᛸᛵᛶ;
    public static ExecutorService ᲈᛵᲇᛶ;
    public static final Object ᛶᛴᛵᲁ = new Object();
    public static final ᛷᛲᛴᲇ ᲇᛲᛲᛳ = new ᛷᛲᛴᲇ(1.0f, 1.0f);
    public static final Object ᛸᛲᛵᲁ = new Object();

    public static Object ᛲᛲᛸᲈ(HashMap map, Object obj) {
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static ᛷᛳᲈᛲ ᛲᛴᲁᛷ(ᛳᛷᛳᛱ r5) {
        int i = r5.ᲈᛶᛱᛳ;
        if (i == 2) {
            r5.ᲈᛶᛱᛳ = 1;
        }
        try {
            try {
                ᛷᛳᲈᛲ r0 = ᛴᛵᲈᛷ.ᲀᛵᛵᲁ(r5);
                r5.ᲈᛶᛱᛳ = i;
                return r0;
            } catch (OutOfMemoryError | StackOverflowError e) {
                throw new ᲀᛸᛳᲀ("Failed parsing JSON source: " + r5 + " to Json", e);
            }
        } catch (Throwable th) {
            r5.ᲈᛶᛱᛳ = i;
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object ᛲᲀᛳᛶ(long j, ᛶᲀᲇᲁ r8, ᲀᛶᛲᲀ r9) {
        ᲈᲁᛲᛶ r0;
        ᛶᲀᛳᛲ r6;
        if (r9 instanceof ᲈᲁᛲᛶ) {
            r0 = (ᲈᲁᛲᛶ) r9;
            int i = r0.ᛷᲈᛸᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᛷᲈᛸᲀ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᲈᲁᛲᛶ(r9);
            }
        } else {
            r0 = new ᲈᲁᛲᛶ(r9);
        }
        Object obj = r0.ᲀᛵᛵᲁ;
        int i2 = r0.ᛷᲈᛸᲀ;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            if (j > 0) {
                ᛶᲀᛳᛲ r10 = new ᛶᲀᛳᛲ();
                try {
                    r0.ᛸᛳᛱᛷ = r10;
                    r0.ᛷᲈᛸᲀ = 1;
                    ᲈᛱᛱᛴ r1 = new ᲈᛱᛱᛴ(j, r0);
                    r10.ᛴᛱᛲᛵ = r1;
                    Object obj2 = ᲁᛵᲀᛵ(r1, r8);
                    ᛱᲇᛶ r7 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                    return obj2 == r7 ? r7 : obj2;
                } catch (ᛲᛲᛸᛱ e) {
                    e = e;
                    r6 = r10;
                }
            }
            return null;
        }
        if (i2 != 1) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        r6 = r0.ᛸᛳᛱᛷ;
        try {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            return obj;
        } catch (ᛲᛲᛸᛱ e2) {
            e = e2;
        }
        if (e.ᛴᛱᛲᛵ != r6.ᛴᛱᛲᛵ) {
            throw e;
        }
        return null;
    }

    public static final void ᛳᲈᲁᛲ() {
        throw new UnsupportedOperationException();
    }

    public static final Object ᛴᛱᛲᛵ(ᛶᛸᛷᲈ r2, int i) {
        Object obj;
        int i2 = ᛵᛳᲁᲈ.ᛶᛴᛵᲁ(r2.ᲁᲈᲁᛶ, i, r2.ᛴᛱᛲᛵ);
        if (i2 < 0 || (obj = r2.ᛲᛲᛸᲈ[i2]) == ᛸᛲᛵᲁ) {
            return null;
        }
        return obj;
    }

    public static final ᛶᛱᛱᲈ ᛵᛷᛶ(boolean z, ᛶᲁᲀᲁ r84) {
        ᲈᛸᛴᲈ r0;
        ᲈᛸᛴᲈ r25;
        long j;
        r84.ᛷᲀᛸᛶ(1238673096);
        Context context = (Context) r84.ᲀᛵᛵᲁ(ᲁᛳᛶᲀ.ᲈᛵᲇᛶ);
        int i = Build.VERSION.SDK_INT;
        ᲁᲇᛵᛶ r6 = ᲁᲇᛵᛶ.ᛴᛱᛲᛵ;
        byte b = 0;
        if (i >= 33) {
            ᛵᛳᛵᲀ r5 = null;
            try {
                String string = Settings.Secure.getString(context.getContentResolver(), "theme_customization_overlay_packages");
                if (string != null) {
                    JSONObject jSONObject = new JSONObject(string);
                    String strOptString = jSONObject.optString("android.theme.customization.system_palette", "");
                    if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(strOptString)) {
                        j = ᛸᛴᲈᛳ(context, R.color.system_accent1_500);
                    } else {
                        if (!ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(strOptString, "#", false)) {
                            strOptString = "#".concat(strOptString);
                        }
                        j = ᛴᛸᛳᛶ.ᲈᛵᲇᛶ(Color.parseColor(strOptString));
                    }
                    r5 = new ᛵᛳᛵᲀ(j, ᲀᛵᛵᲁ(jSONObject.optString("android.theme.customization.theme_style", "TONAL_SPOT")), i >= 36 ? ᲁᲇᛵᛶ.ᛲᛲᛸᲈ : r6);
                }
            } catch (Exception unused) {
            }
            Log.d("DynamicColors", "System palette info: " + r5);
            if (r5 != null) {
                ᛶᛱᛱᲈ r1 = ᛴᛸᛶᛵ.ᛶᛴᛵᲁ(r5.ᛶᛴᛵᲁ, r5.ᲇᛲᛲᛳ, r5.ᲈᛵᲇᛶ, z);
                r84.ᲇᲈᛱᛵ(false);
                return r1;
            }
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 31) {
            ᲈᲈᲀ r2 = ᛴᛸᛶᛵ.ᛶᛴᛵᲁ;
            ᛶᛱᛱᲈ r3 = ᛴᛸᛶᛵ.ᛶᛴᛵᲁ(ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4284960932L), r6, ᲀᛶᛱᛳ.ᛴᛱᛲᛵ, z);
            r84.ᲇᲈᛱᛵ(false);
            return r3;
        }
        ᛴᲇᛴᛳ r13 = new ᛴᲇᛴᛳ(context, b);
        ᛴᲇᛴᛳ r14 = new ᛴᲇᛴᛳ(context, (byte) 1);
        ᛴᲇᛴᛳ r15 = new ᛴᲇᛴᛳ(context, (byte) 2);
        ᛴᲇᛴᛳ r7 = new ᛴᲇᛴᛳ(context, (byte) 3);
        ᛴᲇᛴᛳ r4 = new ᛴᲇᛴᛳ(context, (byte) 4);
        boolean z2 = i2 >= 34;
        if (z) {
            if (z2) {
                r25 = new ᲈᛸᛴᲈ(((ᲀᛷᛳᲇ) r13.ᲁᲈᲁᛶ(200)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r13.ᲁᲈᲁᛶ(800)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r13.ᲁᲈᲁᛶ(200)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r13.ᲁᲈᲁᛶ(800)).ᛶᛴᛵᲁ, ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4289930782L), ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4294967295L), ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4287372568L), ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4294565596L), ((ᲀᛷᛳᲇ) r13.ᲁᲈᲁᛶ(700)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r13.ᲁᲈᲁᛶ(100)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r14.ᲁᲈᲁᛶ(200)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r14.ᲁᲈᲁᛶ(800)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r14.ᲁᲈᲁᛶ(700)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r14.ᲁᲈᲁᛶ(100)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r15.ᲁᲈᲁᛶ(700)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r15.ᲁᲈᲁᛶ(100)).ᛶᛴᛵᲁ, ᲇᲈᛷᲈ(((ᲀᛷᛳᲇ) r7.ᲁᲈᲁᛶ(10)).ᛶᛴᛵᲁ, 6.0d), ᲇᲈᛷᲈ(((ᲀᛷᛳᲇ) r7.ᲁᲈᲁᛶ(10)).ᛶᛴᛵᲁ, 90.0d), ᲇᲈᛷᲈ(((ᲀᛷᛳᲇ) r7.ᲁᲈᲁᛶ(10)).ᛶᛴᛵᲁ, 6.0d), ᲇᲈᛷᲈ(((ᲀᛷᛳᲇ) r7.ᲁᲈᲁᛶ(10)).ᛶᛴᛵᲁ, 90.0d), ᲇᲈᛷᲈ(((ᲀᛷᛳᲇ) r4.ᲁᲈᲁᛶ(700)).ᛶᛴᛵᲁ, 30.0d), ᲇᲈᛷᲈ(((ᲀᛷᛳᲇ) r7.ᲁᲈᲁᛶ(10)).ᛶᛴᛵᲁ, 12.0d), ᲇᲈᛷᲈ(((ᲀᛷᛳᲇ) r7.ᲁᲈᲁᛶ(10)).ᛶᛴᛵᲁ, 17.0d), ᲇᲈᛷᲈ(((ᲀᛷᛳᲇ) r7.ᲁᲈᲁᛶ(10)).ᛶᛴᛵᲁ, 22.0d), ᲇᲈᛷᲈ(((ᲀᛷᛳᲇ) r4.ᲁᲈᲁᛶ(700)).ᛶᛴᛵᲁ, 60.0d), ᲇᲈᛷᲈ(((ᲀᛷᛳᲇ) r4.ᲁᲈᲁᛶ(700)).ᛶᛴᛵᲁ, 30.0d), ᲇᲈᛷᲈ(((ᲀᛷᛳᲇ) r4.ᲁᲈᲁᛶ(700)).ᛶᛴᛵᲁ, 80.0d));
            } else {
                long j2 = ((ᲀᛷᛳᲇ) r4.ᲁᲈᲁᛶ(600)).ᛶᛴᛵᲁ;
                long j3 = ᲇᲈᛷᲈ(j2, 6.0d);
                long j4 = ᲇᲈᛷᲈ(j2, 12.0d);
                long j5 = ᲇᲈᛷᲈ(j2, 17.0d);
                long j6 = ᲇᲈᛷᲈ(j2, 22.0d);
                long j7 = ((ᲀᛷᛳᲇ) r4.ᲁᲈᲁᛶ(100)).ᛶᛴᛵᲁ;
                r0 = new ᲈᛸᛴᲈ(((ᲀᛷᛳᲇ) r13.ᲁᲈᲁᛶ(200)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r13.ᲁᲈᲁᛶ(800)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r13.ᲁᲈᲁᛶ(200)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r13.ᲁᲈᲁᛶ(800)).ᛶᛴᛵᲁ, ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4289930782L), ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4294967295L), ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4287372568L), ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4294565596L), ((ᲀᛷᛳᲇ) r13.ᲁᲈᲁᛶ(700)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r13.ᲁᲈᲁᛶ(100)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r14.ᲁᲈᲁᛶ(200)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r14.ᲁᲈᲁᛶ(800)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r14.ᲁᲈᲁᛶ(700)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r14.ᲁᲈᲁᛶ(100)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r15.ᲁᲈᲁᛶ(700)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r15.ᲁᲈᲁᛶ(100)).ᛶᛴᛵᲁ, j3, j7, j3, j7, ((ᲀᛷᛳᲇ) r4.ᲁᲈᲁᛶ(700)).ᛶᛴᛵᲁ, j4, j5, j6, ((ᲀᛷᛳᲇ) r4.ᲁᲈᲁᛶ(400)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᲁᲈᲁᛶ(700)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᲁᲈᲁᛶ(200)).ᛶᛴᛵᲁ);
            }
            ᛶᛱᛱᲈ r8 = ᲈᲀᛳᛷ.ᛵᲇᛴᲇ(r0, z);
            r84.ᲇᲈᛱᛵ(false);
            return r8;
        }
        if (z2) {
            r25 = new ᲈᛸᛴᲈ(((ᲀᛷᛳᲇ) r13.ᲁᲈᲁᛶ(600)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r13.ᲁᲈᲁᛶ(0)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r13.ᲁᲈᲁᛶ(200)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r13.ᲁᲈᲁᛶ(0)).ᛶᛴᛵᲁ, ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4289930782L), ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4294967295L), ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4294565596L), ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4282453515L), ((ᲀᛷᛳᲇ) r13.ᲁᲈᲁᛶ(100)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r13.ᲁᲈᲁᛶ(900)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r14.ᲁᲈᲁᛶ(600)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r14.ᲁᲈᲁᛶ(0)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r14.ᲁᲈᲁᛶ(100)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r14.ᲁᲈᲁᛶ(900)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r15.ᲁᲈᲁᛶ(100)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r15.ᲁᲈᲁᛶ(900)).ᛶᛴᛵᲁ, ᲇᲈᛷᲈ(((ᲀᛷᛳᲇ) r7.ᲁᲈᲁᛶ(100)).ᛶᛴᛵᲁ, 98.0d), ᲇᲈᛷᲈ(((ᲀᛷᛳᲇ) r7.ᲁᲈᲁᛶ(100)).ᛶᛴᛵᲁ, 10.0d), ᲇᲈᛷᲈ(((ᲀᛷᛳᲇ) r7.ᲁᲈᲁᛶ(100)).ᛶᛴᛵᲁ, 98.0d), ᲇᲈᛷᲈ(((ᲀᛷᛳᲇ) r7.ᲁᲈᲁᛶ(100)).ᛶᛴᛵᲁ, 10.0d), ᲇᲈᛷᲈ(((ᲀᛷᛳᲇ) r4.ᲁᲈᲁᛶ(200)).ᛶᛴᛵᲁ, 90.0d), ᲇᲈᛷᲈ(((ᲀᛷᛳᲇ) r7.ᲁᲈᲁᛶ(100)).ᛶᛴᛵᲁ, 94.0d), ᲇᲈᛷᲈ(((ᲀᛷᛳᲇ) r7.ᲁᲈᲁᛶ(100)).ᛶᛴᛵᲁ, 92.0d), ᲇᲈᛷᲈ(((ᲀᛷᛳᲇ) r7.ᲁᲈᲁᛶ(100)).ᛶᛴᛵᲁ, 90.0d), ᲇᲈᛷᲈ(((ᲀᛷᛳᲇ) r4.ᲁᲈᲁᛶ(200)).ᛶᛴᛵᲁ, 50.0d), ᲇᲈᛷᲈ(((ᲀᛷᛳᲇ) r4.ᲁᲈᲁᛶ(200)).ᛶᛴᛵᲁ, 80.0d), ᲇᲈᛷᲈ(((ᲀᛷᛳᲇ) r4.ᲁᲈᲁᛶ(200)).ᛶᛴᛵᲁ, 30.0d));
        } else {
            long j8 = ((ᲀᛷᛳᲇ) r4.ᲁᲈᲁᛶ(600)).ᛶᛴᛵᲁ;
            long j9 = ᲇᲈᛷᲈ(j8, 98.0d);
            long j10 = ᲇᲈᛷᲈ(j8, 94.0d);
            long j11 = ᲇᲈᛷᲈ(j8, 92.0d);
            long j12 = ((ᲀᛷᛳᲇ) r4.ᲁᲈᲁᛶ(900)).ᛶᛴᛵᲁ;
            r25 = new ᲈᛸᛴᲈ(((ᲀᛷᛳᲇ) r13.ᲁᲈᲁᛶ(600)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r13.ᲁᲈᲁᛶ(0)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r13.ᲁᲈᲁᛶ(200)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r13.ᲁᲈᲁᛶ(0)).ᛶᛴᛵᲁ, ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4289930782L), ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4294967295L), ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4294565596L), ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4282453515L), ((ᲀᛷᛳᲇ) r13.ᲁᲈᲁᛶ(100)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r13.ᲁᲈᲁᛶ(900)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r14.ᲁᲈᲁᛶ(600)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r14.ᲁᲈᲁᛶ(0)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r14.ᲁᲈᲁᛶ(100)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r14.ᲁᲈᲁᛶ(900)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r15.ᲁᲈᲁᛶ(100)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r15.ᲁᲈᲁᛶ(900)).ᛶᛴᛵᲁ, j9, j12, j9, j12, ((ᲀᛷᛳᲇ) r4.ᲁᲈᲁᛶ(100)).ᛶᛴᛵᲁ, j10, j11, ((ᲀᛷᛳᲇ) r4.ᲁᲈᲁᛶ(100)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᲁᲈᲁᛶ(500)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᲁᲈᲁᛶ(200)).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᲁᲈᲁᛶ(700)).ᛶᛴᛵᲁ);
        }
        r0 = r25;
        ᛶᛱᛱᲈ r9 = ᲈᲀᛳᛷ.ᛵᲇᛴᲇ(r0, z);
        r84.ᲇᲈᛱᛵ(false);
        return r9;
    }

    public static void ᛵᲇᛴᲇ(Context context, Aweme aweme) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-365863038881792L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-365897398620160L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-308258937507840L);
        ᛴᲁᲀᛱ r2 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
        r2.getClass();
        boolean z = ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context);
        Context topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            topActivity = context;
        }
        byte b = 1;
        byte b2 = 0;
        boolean z2 = topActivity == context || ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(topActivity);
        if (!z || !z2) {
            Toast.makeText(topActivity, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-308293297246208L), 0).show();
            topActivity = null;
        }
        if (topActivity == null) {
            return;
        }
        int i = ᛴᛶᛲᲀ.ᛵᲇᛴᲇ();
        View viewInflate = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(topActivity).inflate(1712062645, (ViewGroup) new RelativeLayout(topActivity), false);
        int i2 = 1711866099;
        Button button = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866099);
        if (button != null) {
            i2 = 1711866100;
            Button button2 = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866100);
            if (button2 != null) {
                i2 = 1711866154;
                Button button3 = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866154);
                if (button3 != null) {
                    i2 = 1711866259;
                    Button button4 = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866259);
                    if (button4 != null) {
                        i2 = 1711866262;
                        LinearLayout linearLayout = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866262);
                        if (linearLayout != null) {
                            i2 = 1711866263;
                            View view = ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866263);
                            if (view != null) {
                                i2 = 1711866266;
                                Button button5 = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866266);
                                if (button5 != null) {
                                    i2 = 1711866267;
                                    ImageView imageView = (ImageView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866267);
                                    if (imageView != null) {
                                        i2 = 1711866268;
                                        LinearLayout linearLayout2 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866268);
                                        if (linearLayout2 != null) {
                                            i2 = 1711866269;
                                            TextView textView = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866269);
                                            if (textView != null) {
                                                i2 = 1711866270;
                                                View view2 = ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866270);
                                                if (view2 != null) {
                                                    i2 = 1711866327;
                                                    View view3 = ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866327);
                                                    if (view3 != null) {
                                                        i2 = 1711866328;
                                                        View view4 = ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866328);
                                                        if (view4 != null) {
                                                            i2 = 1711866329;
                                                            View view5 = ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866329);
                                                            if (view5 != null) {
                                                                i2 = 1711866330;
                                                                View view6 = ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866330);
                                                                if (view6 != null) {
                                                                    i2 = 1711866514;
                                                                    ImageView imageView2 = (ImageView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866514);
                                                                    if (imageView2 != null) {
                                                                        i2 = 1711866543;
                                                                        LinearLayout linearLayout3 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866543);
                                                                        if (linearLayout3 != null) {
                                                                            i2 = 1711866544;
                                                                            LinearLayout linearLayout4 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866544);
                                                                            if (linearLayout4 != null) {
                                                                                i2 = 1711866545;
                                                                                LinearLayout linearLayout5 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866545);
                                                                                if (linearLayout5 != null) {
                                                                                    i2 = 1711866546;
                                                                                    LinearLayout linearLayout6 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866546);
                                                                                    if (linearLayout6 != null) {
                                                                                        i2 = 1711866547;
                                                                                        LinearLayout linearLayout7 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866547);
                                                                                        if (linearLayout7 != null) {
                                                                                            i2 = 1711866548;
                                                                                            LinearLayout linearLayout8 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866548);
                                                                                            if (linearLayout8 != null) {
                                                                                                i2 = 1711866549;
                                                                                                View view7 = ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866549);
                                                                                                if (view7 != null) {
                                                                                                    i2 = 1711866604;
                                                                                                    if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866604)) != null) {
                                                                                                        i2 = 1711866605;
                                                                                                        if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866605)) != null) {
                                                                                                            i2 = 1711866606;
                                                                                                            if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866606)) != null) {
                                                                                                                i2 = 1711866607;
                                                                                                                if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866607)) != null) {
                                                                                                                    i2 = 1711866608;
                                                                                                                    if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866608)) != null) {
                                                                                                                        LinearLayout linearLayout9 = (LinearLayout) viewInflate;
                                                                                                                        i2 = 1711867104;
                                                                                                                        TextView textView2 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867104);
                                                                                                                        if (textView2 != null) {
                                                                                                                            i2 = 1711867105;
                                                                                                                            TextView textView3 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867105);
                                                                                                                            if (textView3 != null) {
                                                                                                                                i2 = 1711867107;
                                                                                                                                TextView textView4 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867107);
                                                                                                                                if (textView4 != null) {
                                                                                                                                    i2 = 1711867108;
                                                                                                                                    TextView textView5 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867108);
                                                                                                                                    if (textView5 != null) {
                                                                                                                                        i2 = 1711867109;
                                                                                                                                        TextView textView6 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867109);
                                                                                                                                        if (textView6 != null) {
                                                                                                                                            i2 = 1711867110;
                                                                                                                                            TextView textView7 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867110);
                                                                                                                                            if (textView7 != null) {
                                                                                                                                                i2 = 1711867111;
                                                                                                                                                TextView textView8 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867111);
                                                                                                                                                if (textView8 != null) {
                                                                                                                                                    i2 = 1711867112;
                                                                                                                                                    TextView textView9 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867112);
                                                                                                                                                    if (textView9 != null) {
                                                                                                                                                        ᲇᛵᲁᛵ r9 = new ᲇᛵᲁᛵ(linearLayout9, button, button2, button3, button4, linearLayout, view, button5, imageView, linearLayout2, textView, view2, view3, view4, view5, view6, imageView2, linearLayout3, linearLayout4, linearLayout5, linearLayout6, linearLayout7, linearLayout8, view7, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9);
                                                                                                                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-365923168423936L);
                                                                                                                                                        r2.getClass();
                                                                                                                                                        ᛴᲁᲀᛱ.ᛵᲇᛴᲇ(linearLayout9);
                                                                                                                                                        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                                                                                                                                                        if (((Number) ᛷᛸᛵᛴ.ᛱᲁᛲᛱ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[223])).intValue() == 0) {
                                                                                                                                                            ᛳᲇᲇᛶ r3 = ᛳᲇᲇᛶ.ᲁᛳᛵᲀ(context);
                                                                                                                                                            r3.ᲁᛱᲀᲈ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-365979002998784L);
                                                                                                                                                            r3.ᛶᛱᛸᛲ();
                                                                                                                                                            r3.ᲈᛴᛱᲇ = i;
                                                                                                                                                            r3.ᛱᛸᛷᛸ = new ᛴᛵᛵᛶ(r9, context, aweme, b2);
                                                                                                                                                            r3.ᛶᛱᛸᛲ();
                                                                                                                                                            r3.ᛳᛱᲈᛳ = 1;
                                                                                                                                                            r3.ᛶᛱᛸᛲ();
                                                                                                                                                            r3.ᲀᛵᛵᲁ = new ᲀᛳᛱᛴ((byte) 16);
                                                                                                                                                            r3.ᲀᛱᛶ(context);
                                                                                                                                                            return;
                                                                                                                                                        }
                                                                                                                                                        ᛱᛷᲇᛸ r4 = ᛱᛷᲇᛸ.ᲁᛳᛵᲀ(context);
                                                                                                                                                        r4.ᛱᛸᛷᛸ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-366000477835264L);
                                                                                                                                                        r4.ᛶᛷᛷᛶ();
                                                                                                                                                        r4.ᲈᛴᛱᲇ = i;
                                                                                                                                                        r4.ᲇᲀᛴᛸ = new ᛴᛵᛵᛶ(r9, context, aweme, b);
                                                                                                                                                        r4.ᛶᛷᛷᛶ();
                                                                                                                                                        r4.ᛳᛱᲈᛳ = 1;
                                                                                                                                                        r4.ᛶᛷᛷᛶ();
                                                                                                                                                        r4.ᲀᛵᛵᲁ = new ᲀᛳᛱᛴ((byte) 17);
                                                                                                                                                        r4.ᛷᲀᛸᛶ(context);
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
        ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1437431609430016L).concat(viewInflate.getResources().getResourceName(i2)));
    }

    public static Map ᛶᛱᛳᛸ(Map map) {
        int size = map.size();
        if (size == 0) {
            return ᛶᲇᛵᲈ.ᛴᛱᛲᛵ;
        }
        if (size != 1) {
            return new LinkedHashMap(map);
        }
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        return Collections.singletonMap(entry.getKey(), entry.getValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void ᛶᛲᲁᲀ(ᲁᛱᛵᲁ r2, ᛷᛲᲁᛶ r3) {
        ᛷᛲᛶᛶ r0 = r2.ᲁᲈᛳᛸ;
        if (r0 == null) {
            r0 = new ᛷᛲᛶᛶ((ᲇᛳᛵᛲ) r2);
            r2.ᲁᲈᛳᛸ = r0;
        }
        ᛱᲀᛶᲈ snapshotObserver = ᛴᛵᲈᛷ.ᲇᲈᛱᛵ(r2).getSnapshotObserver();
        snapshotObserver.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(r0, ᲀᛷᛱᲁ.ᛱᛸᛷᛸ, r3);
    }

    public static final ᲁᛸᛶᛵ ᛶᛴᛵᲁ(Context context) {
        float f = context.getResources().getConfiguration().fontScale;
        float f2 = context.getResources().getDisplayMetrics().density;
        ᲀᛷᛱᛵ r2 = ᛵᲈᲀᛳ.ᛶᛴᛵᲁ(f);
        if (r2 == null) {
            r2 = new ᛷᛲᲀᲈ(f);
        }
        return new ᲁᛸᛶᛵ(f2, f, r2);
    }

    public static int ᛷᲈᛸᲀ(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static final void ᛸᛲᛵᲁ(boolean z, View... viewArr) {
        for (View view : viewArr) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    public static float ᛸᛳᛱᛷ(float f, float[] fArr, float[] fArr2) {
        float f2;
        float f3;
        float f4;
        float f5;
        float fAbs = Math.abs(f);
        float fSignum = Math.signum(f);
        int iBinarySearch = Arrays.binarySearch(fArr, fAbs);
        if (iBinarySearch >= 0) {
            return fSignum * fArr2[iBinarySearch];
        }
        int i = -(iBinarySearch + 1);
        int i2 = i - 1;
        if (i2 >= fArr.length - 1) {
            float f6 = fArr[fArr.length - 1];
            float f7 = fArr2[fArr.length - 1];
            if (f6 == 0.0f) {
                return 0.0f;
            }
            return (f7 / f6) * f;
        }
        if (i2 == -1) {
            float f8 = fArr[0];
            f4 = fArr2[0];
            f5 = f8;
            f3 = 0.0f;
            f2 = 0.0f;
        } else {
            float f9 = fArr[i2];
            float f10 = fArr[i];
            f2 = fArr2[i2];
            f3 = f9;
            f4 = fArr2[i];
            f5 = f10;
        }
        return (((f4 - f2) * Math.max(0.0f, Math.min(1.0f, f3 == f5 ? 0.0f : (fAbs - f3) / (f5 - f3)))) + f2) * fSignum;
    }

    public static final void ᛸᛳᛶᲁ(HashMap map, ᲇᲀᛶᛲ[] r5) {
        for (ᲇᲀᛶᛲ r2 : r5) {
            map.put(r2.ᛴᛱᛲᛵ, r2.ᛲᛲᛸᲈ);
        }
    }

    public static final long ᛸᛴᲈᛳ(Context context, int i) {
        return ᛴᛸᛳᛶ.ᲈᛵᲇᛶ(context.getResources().getColor(i, context.getTheme()));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:42:0x007f A[RETURN] */
    public static final ᲀᛶᛱᛳ ᲀᛵᛵᲁ(String str) {
        String upperCase = str.toUpperCase(Locale.ROOT);
        int iHashCode = upperCase.hashCode();
        ᲀᛶᛱᛳ r1 = ᲀᛶᛱᛳ.ᛴᛱᛲᛵ;
        ᲀᛶᛱᛳ r2 = ᲀᛶᛱᛳ.ᛲᛲᛸᲈ;
        ᲀᛶᛱᛳ r3 = ᲀᛶᛱᛳ.ᲁᲈᛳᛸ;
        switch (iHashCode) {
            case -2057695229:
                upperCase.equals("TONAL_SPOT");
                return r1;
            case -1842350374:
                if (upperCase.equals("SPRITZ")) {
                    return r2;
                }
                return r1;
            case -1732662873:
                if (upperCase.equals("NEUTRAL")) {
                    return r2;
                }
                return r1;
            case -1420885219:
                if (upperCase.equals("MONOCHROME")) {
                    return r3;
                }
                return r1;
            case -1310359704:
                if (upperCase.equals("EXPRESSIVE")) {
                    return ᲀᛶᛱᛳ.ᛸᛳᛱᛷ;
                }
                return r1;
            case -766121898:
                if (upperCase.equals("FRUIT_SALAD")) {
                    return ᲀᛶᛱᛳ.ᛷᲈᛸᲀ;
                }
                return r1;
            case -181226682:
                if (upperCase.equals("FIDELITY")) {
                    return ᲀᛶᛱᛳ.ᛶᛲᲁᲀ;
                }
                return r1;
            case 1169293476:
                if (upperCase.equals("VIBRANT")) {
                    return ᲀᛶᛱᛳ.ᲁᲈᲁᛶ;
                }
                return r1;
            case 1606074037:
                if (upperCase.equals("MONOCHROMATIC")) {
                    return r3;
                }
                return r1;
            case 1669513305:
                if (upperCase.equals("CONTENT")) {
                    return ᲀᛶᛱᛳ.ᲁᛱᲇᛳ;
                }
                return r1;
            case 1691559318:
                if (upperCase.equals("RAINBOW")) {
                    return ᲀᛶᛱᛳ.ᲀᛵᛵᲁ;
                }
                return r1;
            default:
                return r1;
        }
    }

    public static final ᛶᲁᛵᛸ ᲁᛱᲇᛳ(ᛶᲁᛵᛸ r1, ᲀᛸᲁᛱ r2) {
        return r1.ᲇᛲᛲᛳ(new ᲇᲈᛵᲈ(r2));
    }

    public static final Object ᲁᛵᲀᛵ(ᲈᛱᛱᛴ r4, ᛶᲀᲇᲁ r5) throws Throwable {
        Object obj;
        Object obj2;
        ᛳᛲᛵᲁ.ᲇᲈᛱᛵ(r4, true, new ᲁᲀᛸᲈ(ᛱᲈᛳᛲ.ᲁᛱᲇᛳ(r4.ᛸᛳᛱᛷ.ᛶᛴᛵᲁ()).ᛸᛴᲈᛳ(r4.ᲀᛵᛵᲁ, r4, r4.ᲁᲈᲁᛶ)));
        try {
            if (r5 == null) {
                obj = ᛷᛴᛱᲀ.ᛵᛱᛲᛴ(r5, r4, r4);
            } else {
                ᛶᛸᛵᛶ.ᛴᛱᛲᛵ(2, r5);
                obj = r5.ᛴᛱᛲᛵ(r4, r4);
            }
        } catch (Throwable th) {
            obj = new ᲈᛸᛷᛶ(th, false);
        }
        ᛱᲇᛶ r0 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        if (obj == r0 || (obj2 = r4.ᛶᛷᛷᛶ(obj)) == ᛵᛳᲁᲈ.ᛲᛲᛸᲈ) {
            return r0;
        }
        if (obj2 instanceof ᲈᛸᛷᛶ) {
            Throwable th2 = ((ᲈᛸᛷᛶ) obj2).ᛶᛴᛵᲁ;
            if (!(th2 instanceof ᛲᛲᛸᛱ) || ((ᛲᛲᛸᛱ) th2).ᛴᛱᛲᛵ != r4) {
                throw th2;
            }
            if (obj instanceof ᲈᛸᛷᛶ) {
                throw ((ᲈᛸᛷᛶ) obj).ᛶᛴᛵᲁ;
            }
        } else {
            obj = ᛵᛳᲁᲈ.ᲇᲀᛴᛸ(obj2);
        }
        return obj;
    }

    public static Map ᲁᲈᛳᛸ(ᲇᲀᛶᛲ... r2) {
        if (r2.length <= 0) {
            return ᛶᲇᛵᲈ.ᛴᛱᛲᛵ;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ᛷᲈᛸᲀ(r2.length));
        ᛸᛳᛶᲁ(linkedHashMap, r2);
        return linkedHashMap;
    }

    public static final void ᲁᲈᲁᛶ(Throwable th, ᲁᲇᛷᛱ r4) {
        try {
            ᛴᲈᲁᲈ r0 = (ᛴᲈᲁᲈ) r4.ᛳᲈᲁᛲ(ᛶᲀᲇᛶ.ᲈᛴᛱᲇ);
            if (r0 != null) {
                r0.ᲀᛵᛵᲁ(th, r4);
            } else {
                ᛳᛲᛵᲁ.ᛲᛴᲁᛷ(th, r4);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                ᛷᛵᛷᛳ.ᲇᛸᛵᛶ(runtimeException, th);
                th = runtimeException;
            }
            ᛳᛲᛵᲁ.ᛲᛴᲁᛷ(th, r4);
        }
    }

    public static void ᲇᛲᛲᛳ(final Context context, Aweme aweme, ᲇᛵᲁᛵ r26) {
        String str;
        UrlModel urlModel;
        String str2;
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        Set set = (Set) ᛷᛸᛵᛴ.ᛲᲀᲁᲇ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[222]);
        boolean zContains = set.contains(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-366021952671744L));
        LinearLayout linearLayout = r26.ᲇᲈᛷᲈ;
        Button button = r26.ᲁᲈᲁᛶ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-366060607377408L);
        View view = r26.ᲁᛵᲀᛵ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-366116441952256L);
        final byte b = 1;
        ᛸᛲᛵᲁ(zContains, linearLayout, view);
        boolean zContains2 = set.contains(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-366185161428992L));
        LinearLayout linearLayout2 = r26.ᛳᲈᲁᛲ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-366240996003840L);
        ᛸᛲᛵᲁ(zContains2, linearLayout2);
        boolean zContains3 = set.contains(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-366309715480576L));
        View view2 = r26.ᲇᲀᛴᛸ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-366348370186240L);
        LinearLayout linearLayout3 = r26.ᲁᛵᛵᛶ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-366404204761088L);
        View view3 = r26.ᛸᛳᛶᲁ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-366442859466752L);
        ᛸᛲᛵᲁ(zContains3, view2, linearLayout3, view3);
        boolean zContains4 = set.contains(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-366511578943488L));
        LinearLayout linearLayout4 = r26.ᛲᲀᛳᛶ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-366558823583744L);
        View view4 = r26.ᛵᲇᛴᲇ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-366623248093184L);
        ᛸᛲᛵᲁ(zContains4, linearLayout4, view4);
        boolean zContains5 = set.contains(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-366700557504512L));
        LinearLayout linearLayout5 = r26.ᛶᛱᛳᛸ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-366726327308288L);
        ᛸᛲᛵᲁ(zContains5, linearLayout5);
        View view5 = r26.ᲁᲈᛳᛸ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-366786456850432L);
        LinearLayout linearLayout6 = r26.ᛷᲈᛸᲀ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-366829406523392L);
        ᛸᛲᛵᲁ(false, view5, linearLayout6);
        View view6 = r26.ᛵᛷᛶ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-366863766261760L);
        LinearLayout linearLayout7 = r26.ᛲᛴᲁᛷ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-366915305869312L);
        ᛸᛲᛵᲁ(false, view6, linearLayout7);
        boolean zContains6 = set.contains(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-366958255542272L));
        LinearLayout linearLayout8 = r26.ᲈᛴᛱᲇ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-366984025346048L);
        View view7 = r26.ᲈᛶᛱᛳ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-367044154888192L);
        ᛸᛲᛵᲁ(zContains6, linearLayout8, view7);
        if (set.contains(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-367099989463040L))) {
            ᛴᲁᲀᛱ r12 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
            String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-367147234103296L);
            r12.getClass();
            Object obj = ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(aweme, str3);
            TextView textView = r26.ᲀᲈᛳᲁ;
            Map map = ᛷᛱᛱ.ᛶᛴᛵᲁ;
            textView.setText(ᛷᛱᛱ.ᲇᛲᛲᛳ(ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(obj, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-367194478743552L))));
            r26.ᛱᛸᛷᛸ.setText(ᛷᛱᛱ.ᲇᛲᛲᛳ(ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(obj, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-367241723383808L))));
            r26.ᲇᛵᲀᛷ.setText(ᛷᛱᛱ.ᲇᛲᛲᛳ(ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(obj, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-367301852925952L))));
            r26.ᛷᲀᛴᛱ.setText(ᛷᛱᛱ.ᲇᛲᛲᛳ(ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(obj, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-367361982468096L))));
        }
        Map map2 = ᛷᛱᛱ.ᛶᛴᛵᲁ;
        String str4 = ᛷᛱᛱ.ᲁᲈᲁᛶ(aweme);
        String str5 = ᛷᛱᛱ.ᛸᛲᛵᲁ(aweme);
        List list = null;
        if (set.contains(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-367413522075648L))) {
            r26.ᲁᛱᲀᲈ.setText(ᛷᛱᛱ.ᲈᛵᲇᛶ(aweme, null));
        }
        if (set.contains(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-367469356650496L))) {
            ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛳᲁᛱᲀ(aweme, r26, null, (byte) 3));
        }
        if (!set.contains(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-367508011356160L)) || str5 == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str5)) {
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-367533781159936L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-367593910702080L);
            ᛸᛲᛵᲁ(false, linearLayout8, view7);
        } else {
            r26.ᛲᛲᛸᲈ.setOnClickListener(new ᛲᛲᛸᲈ(context, aweme, (byte) 27));
        }
        if (set.contains(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-367649745276928L))) {
            button.setOnClickListener(new ᛴᛷᛳᲁ(str4, context, aweme));
            button.setOnLongClickListener(new ᛷᛳᛸᛲ(aweme, context, (byte) 5));
        }
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-622530284490752L);
        final String str6 = aweme.desc;
        if (str6 == null) {
            str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-622556054294528L);
        }
        if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6) && set.contains(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-367675515080704L))) {
            TextView textView2 = r26.ᛵᛸᛵᛴ;
            textView2.setVisibility(0);
            textView2.setText(str6);
        }
        if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6) && set.contains(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-367727054688256L)) && set.contains(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-367778594295808L))) {
            Button button2 = r26.ᲀᛵᛵᲁ;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-367851608739840L);
            button2.setVisibility(0);
            button2.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᲀᛷᲀᲈ
                static {
                    NativeUtil.classesInit0(122);
                }

                @Override // android.view.View.OnClickListener
                public final native void onClick(View view8);
            });
        }
        if (set.contains(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-367916033249280L))) {
            Integer num = aweme.duration;
            if (num != null) {
                ᛸᛳᛳ.ᛶᛴᛵᲁ.getClass();
                str2 = ᛸᛳᛳ.ᲀᛵᛵᲁ(num);
            } else {
                str2 = null;
            }
            if (str2 == null) {
                str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-367954687954944L);
            }
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-367958982922240L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-367997637627904L);
                ᛸᛲᛵᲁ(false, linearLayout3, view2);
            } else {
                r26.ᛵᛱᛲᛴ.setText(str2);
            }
        }
        Video video = aweme.video;
        if (video != null && (urlModel = video.cover) != null) {
            list = urlModel.urlList;
        }
        boolean zContains7 = set.contains(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-368053472202752L));
        ᲇᛲᛲᛵ r5 = ᲇᛲᛲᛵ.ᲈᛵᲇᛶ;
        if (zContains7 && list != null && !list.isEmpty()) {
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-368079242006528L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-368122191679488L);
            ᛸᛲᛵᲁ(true, view5, linearLayout6);
            ᲇᲈᲀᛸ r3 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
            String str7 = ᲇᲈᲀᛸ.ᛸᛲᛵᲁ(list);
            ImageView imageView = r26.ᛸᛴᲈᛳ;
            Context context2 = imageView.getContext();
            if (context2 == null || str7 == null) {
                String str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-678820125872128L) + context2 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-678867370512384L) + str7 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-678901730250752L) + imageView;
                if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str8, -940568317792256L) != 0) {
                    int length = str8.length();
                    int i = 0;
                    while (i < length) {
                        int i2 = i + 2000;
                        if (i2 > length) {
                            i2 = length;
                        }
                        String strSubstring = str8.substring(i, i2);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                        i = i2;
                    }
                }
            } else {
                ᛱᲁᛸᲇ r7 = (ᛱᲁᛸᲇ) com.bumptech.glide.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(context2).ᲈᛵᲇᛶ(context2).ᲇᛲᛲᛳ(str7).ᲇᛸᛵᛶ(r5);
                r7.getClass();
                ((ᛱᲁᛸᲇ) r7.ᛸᛳᛶᲁ(ᲁᛲᛷᲇ.ᛸᛲᛵᲁ, new ᛲᛳᲇᛷ())).ᛳᲈᲁᛲ(imageView);
            }
            r26.ᛸᛳᛱᛷ.setOnClickListener(new ᛴᛷᛳᲁ(context, str7, aweme));
        }
        List list2 = aweme.images;
        ᛴᲁᲀᛱ r4 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
        String str9 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-368156551417856L);
        r4.getClass();
        Integer num2 = (Integer) ᛴᲁᲀᛱ.ᲇᲈᛱᛵ(aweme, str9);
        if (!set.contains(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-368212385992704L)) || num2 == null || num2.intValue() < 0 || list2 == null || list2.isEmpty()) {
            return;
        }
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-368272515534848L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-368324055142400L);
        ᛸᛲᛵᲁ(true, view6, linearLayout7);
        int size = list2.size();
        TextView textView3 = r26.ᲇᲈᛱᛵ;
        if (size > 1) {
            textView3.setText("第" + (num2.intValue() + 1) + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-368367004815360L));
        } else {
            textView3.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-368384184684544L));
        }
        ImageUrlStruct imageUrlStruct = (ImageUrlStruct) list2.get(num2.intValue());
        List list3 = imageUrlStruct.urlList;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list3) {
            String str10 = (String) obj2;
            if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str10, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-368405659521024L), false) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str10, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-368431429324800L), false) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str10, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-368452904161280L), false)) {
                arrayList.add(obj2);
            }
        }
        if (!arrayList.isEmpty()) {
            list3 = arrayList;
        }
        if (list3.isEmpty()) {
            Map map3 = ᛷᛱᛱ.ᛶᛴᛵᲁ;
            str = ᛷᛱᛱ.ᛲᛲᛸᲈ(imageUrlStruct.video);
        } else {
            str = (String) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(list3);
        }
        ᛱᲁᛸᲇ r6 = (ᛱᲁᛸᲇ) com.bumptech.glide.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ(context).ᲇᛲᛲᛳ(str).ᲇᛸᛵᛶ(r5);
        r6.getClass();
        ((ᛱᲁᛸᲇ) r6.ᛸᛳᛶᲁ(ᲁᛲᛷᲇ.ᛸᛲᛵᲁ, new ᛲᛳᲇᛷ())).ᛳᲈᲁᛲ(r26.ᲁᛱᲇᛳ);
        r26.ᛶᛲᲁᲀ.setOnClickListener(new ᲇᛴᲁᛸ(imageUrlStruct, list2, num2, context, str, aweme));
    }

    public static final Float ᲇᛸᛵᛶ(float f) {
        return new Float(f);
    }

    public static ᛷᛳᲈᛲ ᲇᲈᛱᛵ(String str) {
        try {
            ᛳᛷᛳᛱ r2 = new ᛳᛷᛳᛱ(new StringReader(str));
            ᛷᛳᲈᛲ r0 = ᛲᛴᲁᛷ(r2);
            r0.getClass();
            if ((r0 instanceof ᛴᲈᛳᛶ) || r2.ᛷᲀᛴᛱ() == 10) {
                return r0;
            }
            throw new ᲁᛶᲇᛲ("Did not consume the entire document.");
        } catch (IOException e) {
            throw new ᲁᛶᲇᛲ(e);
        } catch (NumberFormatException | ᲇᲇᲁᲀ e2) {
            throw new ᲁᛶᲇᛲ(e2);
        }
    }

    public static final long ᲇᲈᛷᲈ(long j, double d) {
        ᛷᛷᲇᛵ r7 = new ᛷᛷᲇᛵ(ᛴᛸᛳᛶ.ᲈᛴᛱᲇ(j));
        return ᛴᛸᛳᛶ.ᲈᛵᲇᛶ(ᛳᲁᛲᲁ.ᲁᲈᛳᛸ(r7.ᲈᛵᲇᛶ, r7.ᲇᛲᛲᛳ, d).ᛶᛴᛵᲁ);
    }

    public static Map ᲈᛴᛱᲇ(List list) {
        int size = list.size();
        if (size == 0) {
            return ᛶᲇᛵᲈ.ᛴᛱᛲᛵ;
        }
        if (size == 1) {
            ᲇᲀᛶᛲ r3 = (ᲇᲀᛶᛲ) list.get(0);
            return Collections.singletonMap(r3.ᛴᛱᛲᛵ, r3.ᛲᛲᛸᲈ);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ᛷᲈᛸᲀ(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ᲇᲀᛶᛲ r1 = (ᲇᲀᛶᛲ) it.next();
            linkedHashMap.put(r1.ᛴᛱᛲᛵ, r1.ᛲᛲᛸᲈ);
        }
        return linkedHashMap;
    }

    public static void ᲈᛵᲇᛶ(View view, Switch r3, ᛶᛲᛱᲁ r4) {
        r3.setChecked(((Boolean) r4.ᛸᛳᛱᛷ()).booleanValue());
        r3.setOnCheckedChangeListener(new ᛲᲀᛴᛷ(r4, (byte) 4));
        view.setOnClickListener(new ᛳᛳᲁᲇ(r3, (byte) 0));
    }

    public static void ᲈᛶᛱᛳ(Context context, int i, ᲀᛸᲁᛱ r9) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-123128667181056L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-123163026919424L);
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context);
        ᛷᛷᛳᛸ r0 = new ᛷᛷᛳᛸ();
        r0.ᛴᛱᛲᛵ = i;
        byte b = 0;
        View viewInflate = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(context).inflate(1712062532, (ViewGroup) null, false);
        int i2 = 1711866220;
        if (((GridLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866220)) != null) {
            i2 = 1711866222;
            if (ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866222) != null) {
                i2 = 1711866852;
                if (((GridLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866852)) != null) {
                    i2 = 1711866929;
                    if (((SeekBar) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866929)) != null) {
                        i2 = 1711866930;
                        if (((SeekBar) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866930)) != null) {
                            i2 = 1711866931;
                            if (((SeekBar) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866931)) != null) {
                                i2 = 1711866932;
                                if (((SeekBar) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866932)) != null) {
                                    i2 = 1711867160;
                                    if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867160)) != null) {
                                        i2 = 1711867162;
                                        if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867162)) != null) {
                                            i2 = 1711867169;
                                            if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867169)) != null) {
                                                i2 = 1711867180;
                                                if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867180)) != null) {
                                                    i2 = 1711867191;
                                                    if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867191)) != null) {
                                                        i2 = 1711867192;
                                                        if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867192)) != null) {
                                                            ᲈᛱᛶᛷ r2 = new ᲈᛱᛶᛷ((ScrollView) viewInflate);
                                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-123231746396160L);
                                                            ᛱᛷᲇᛸ r1 = ᛱᛷᲇᛸ.ᲁᛳᛵᲀ(context);
                                                            r1.ᲁᛱᲀᲈ = false;
                                                            r1.ᛱᛸᛷᛸ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-123287580971008L);
                                                            r1.ᛶᛷᛷᛶ();
                                                            r1.ᲇᲀᛴᛸ = new ᲀᛲᛱᛱ(r2, i, context, r0);
                                                            r1.ᛶᛷᛷᛶ();
                                                            r1.ᛶᲈᛸ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-123309055807488L);
                                                            r1.ᛶᛷᛷᛶ();
                                                            r1.ᲀᲈᛳᲁ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-123321940709376L);
                                                            r1.ᛶᛷᛷᛶ();
                                                            r1.ᲀᛵᛵᲁ = new ᲀᛱᲀ(r0, r9, b);
                                                            r1.ᛷᲀᛸᛶ(context);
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
        ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1440356482158592L).concat(viewInflate.getResources().getResourceName(i2)));
    }
}
