package yyds;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Looper;
import android.util.Base64;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.awemes.ui.ProgressParticleView;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛱᛲᛵᲀ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ Object ᛶᛲᲁᲀ;
    public /* synthetic */ Object ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᛱᲇᛳ;
    public final /* synthetic */ Object ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛱᛲᛵᲀ(TextView textView, String str, String str2, String str3, ᛲᛲᛷ r6) {
        super(2, r6);
        this.ᲀᛵᛵᲁ = (byte) 6;
        this.ᛷᲈᛸᲀ = textView;
        this.ᛶᛲᲁᲀ = str;
        this.ᲁᛱᲇᛳ = str2;
        this.ᲁᲈᛳᛸ = str3;
    }

    private final Object ᛵᛷᛶ(Object obj) {
        Object obj2;
        byte[] byteArray;
        Object obj3;
        EnumMap enumMap;
        String str;
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        ᛵᲈᲈᛷ r7 = (ᛵᲈᲈᛷ) this.ᲁᲈᛳᛸ;
        Context context = (Context) this.ᛶᛲᲁᲀ;
        Uri uri = (Uri) this.ᲁᛱᲇᛳ;
        try {
            ᲇᲈᲁᲈ r1 = (ᲇᲈᲁᲈ) r7.ᲈᛵᲇᛶ;
            ᛷᛷᛵᛶ r2 = ᛷᛷᛵᛶ.ᛶᛴᛵᲁ;
            ᛷᛷᛵᛶ.ᲀᛵᛵᲁ(r7);
            ᛷᛷᛵᛶ.ᛵᲇᛴᲇ(context, uri);
            byte[] bArr = ᛷᛷᛵᛶ.ᲈᛶᛱᛳ(context, uri);
            ᛷᛷᛵᛶ.ᲀᛵᛵᲁ(r7);
            ᛱᲁᛱᛱ r6 = ᛷᛷᛵᛶ.ᛲᛲᛸᲈ(bArr);
            ᛷᛷᛵᛶ.ᲀᛵᛵᲁ(r7);
            if (r6 instanceof ᲈᛴᛱᛸ) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    if (!((ᲈᛴᛱᛸ) r6).ᛶᛴᛵᲁ.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream)) {
                        throw new IllegalStateException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-939327072243712L).toString());
                    }
                    byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(byteArrayOutputStream, th);
                        throw th2;
                    }
                }
            } else {
                if (!(r6 instanceof ᛸᲇᲈᲈ)) {
                    throw new ᲀᛸᛳᲀ();
                }
                byteArray = ((ᛸᲇᲈᲈ) r6).ᛶᛴᛵᲁ;
            }
            int length = byteArray.length;
            if (1 > length || length >= 4194305) {
                throw new IllegalArgumentException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-939357137014784L).toString());
            }
            String strEncodeToString = Base64.encodeToString(byteArray, 2);
            if (strEncodeToString.length() > 6000000) {
                throw new IllegalArgumentException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-939460216229888L).toString());
            }
            synchronized (ᛷᛷᛵᛶ.ᲇᛲᛲᛳ[r1.ordinal()]) {
                ᛷᛷᛵᛶ.ᛷᲈᛸᲀ(r7);
                obj3 = ᛷᛷᛵᛶ.ᲈᛵᲇᛶ;
                synchronized (obj3) {
                    enumMap = ᛷᛷᛵᛶ.ᲇᛸᛵᛶ;
                    enumMap.remove(r1);
                }
                ᛷᛷᛵᛶ.ᛸᛴᲈᛳ(r1, strEncodeToString);
                str = ᛷᛷᛵᛶ.ᛵᛷᛶ();
                ᛷᛷᛵᛶ.ᲈᛴᛱᲇ(r1, str);
            }
            synchronized (obj3) {
                enumMap.put(r1, new ᛶᲈᲇᛵ(str, r6));
            }
            ᛷᲀᛴᛱ r8 = new ᛷᲀᛴᛱ(r1, (byte) 8);
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(Looper.myLooper(), Looper.getMainLooper())) {
                r8.ᲈᛵᲇᛶ();
            } else {
                ᛷᛷᛵᛶ.ᛸᛳᛱᛷ.post(new ᛵᲈᛸᛱ(r8, (byte) 1));
            }
            obj2 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        } catch (Throwable th3) {
            obj2 = new ᛴᲇᛴᛶ(th3);
        }
        return new ᲈᲈᲇᛲ(obj2);
    }

    /* JADX WARN: Code duplicated, block: B:167:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:282:0x04ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x01b7  */
    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) throws IOException {
        String str;
        Activity activity;
        int iIntValue;
        View decorView;
        Object obj2;
        boolean zBooleanValue;
        Object obj3;
        String string;
        boolean z;
        long j;
        int size;
        long j2 = -940602677530624L;
        switch (this.ᲀᛵᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                String str2 = ((ᲇᲈᛳᛲ) this.ᲁᲈᛳᛸ).ᛶᛴᛵᲁ;
                String str3 = (String) this.ᛶᛲᲁᲀ;
                String str4 = (String) this.ᲁᛱᲇᛳ;
                String strEncode = URLEncoder.encode(str3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-105416222052352L));
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                String str5 = ᛷᛸᛵᛴ.ᛵᛸᲈᲀ() == 2 ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-105441991856128L) + str2 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-105639560351744L) + strEncode + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-105669625122816L) + str4 : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-105708279828480L) + str2 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-105880078520320L) + strEncode + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-105910143291392L) + str4;
                ᛲᛷᛷᲈ r1 = new ᛲᛷᛷᲈ((byte) 8);
                r1.ᲁᛱᲇᛳ(str5);
                ᛵᛳᛴᛳ r0 = new ᛵᛳᛴᛳ(r1);
                ᲇᲈᲀᛸ r2 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                ᛷᛳᛱᲁ r3 = ᲇᲈᲀᛸ.ᛴᛱᛲᛵ();
                r3.getClass();
                ᛸᲈᛸᛷ r4 = new ᛸᛸᲇᛴ(r3, r0).ᛸᛲᛵᲁ();
                try {
                    if (!r4.ᛵᲇᛴᲇ) {
                        throw new Exception(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-105948797997056L) + r4.ᛸᛳᛱᛷ);
                    }
                    JSONObject jSONObject = new JSONObject(r4.ᲁᲈᛳᛸ.ᛴᛱᛲᛵ());
                    if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(jSONObject.optString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-105978862768128L)), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-106000337604608L))) {
                        throw new Exception(jSONObject.optString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-106017517473792L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-106051877212160L)));
                    }
                    String strOptString = jSONObject.optString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-106073352048640L));
                    if (strOptString.length() == 0) {
                        throw new Exception(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-106090531917824L));
                    }
                    r4.close();
                    return strOptString;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(r4, th);
                        throw th2;
                    }
                }
            case 1:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                Activity activity2 = (Activity) ((ᲇᛶᛱ) this.ᛷᲈᛸᲀ).ᛶᛴᛵᲁ.get();
                if (activity2 == null || activity2.isFinishing() || activity2.isDestroyed()) {
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
                ArrayList<ᲇᲀᛶᛲ> arrayList = (ArrayList) this.ᲁᲈᛳᛸ;
                Object obj4 = this.ᛶᛲᲁᲀ;
                ᲇᛶᛱ r5 = (ᲇᛶᛱ) this.ᛷᲈᛸᲀ;
                int i = 0;
                for (ᲇᲀᛶᛲ r6 : arrayList) {
                    String str6 = (String) r6.ᛴᛱᛲᛵ;
                    Object obj5 = r6.ᛲᛲᛸᲈ;
                    ᛵᛷ r15 = ᛵᛷ.ᛲᛲᛸᲈ;
                    r15.getClass();
                    long j3 = j2;
                    try {
                        Class<?> cls = Class.forName(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1224495720828928L), false, r15.ᛶᛴᛵᲁ());
                        if (cls.isInstance(obj4)) {
                            Method[] declaredMethods = cls.getDeclaredMethods();
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1224856498081792L);
                            int length = declaredMethods.length;
                            Method method = null;
                            int i2 = 0;
                            boolean z2 = false;
                            while (true) {
                                if (i2 < length) {
                                    Method method2 = declaredMethods[i2];
                                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method2.getReturnType(), Void.TYPE) && method2.getParameterTypes().length == 1 && method2.getParameterTypes()[0].isInstance(obj5)) {
                                        if (!z2) {
                                            method = method2;
                                            z2 = true;
                                        }
                                    }
                                    i2++;
                                } else if (!z2) {
                                }
                                method = null;
                            }
                            if (method != null) {
                                method.setAccessible(true);
                                method.invoke(obj4, obj5);
                                obj2 = Boolean.TRUE;
                                Throwable th3 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
                                if (th3 != null) {
                                    String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1224959577296896L);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str7, th3);
                                    obj2 = Boolean.FALSE;
                                }
                                zBooleanValue = ((Boolean) obj2).booleanValue();
                            }
                            if (!zBooleanValue) {
                                i++;
                            }
                            r5.ᲈᛵᲇᛶ.remove(str6);
                            j2 = j3;
                        }
                        zBooleanValue = false;
                    } catch (Throwable th4) {
                        obj2 = new ᛴᲇᛴᛶ(th4);
                    }
                    if (!zBooleanValue) {
                        i++;
                    }
                    r5.ᲈᛵᲇᛶ.remove(str6);
                    j2 = j3;
                }
                long j4 = j2;
                ᲇᛶᛱ r7 = (ᲇᛶᛱ) this.ᛷᲈᛸᲀ;
                r7.ᲁᲈᲁᛶ = false;
                r7.ᲁᛱᲇᛳ = null;
                ᛵᛷ r8 = ᛵᛷ.ᛲᛲᛸᲈ;
                Object obj6 = this.ᛶᛲᲁᲀ;
                int size2 = ((ArrayList) this.ᲁᲈᛳᛸ).size();
                ᲇᛶᛱ r9 = (ᲇᛶᛱ) this.ᛷᲈᛸᲀ;
                r8.getClass();
                if (size2 > 0 && (activity = (Activity) r9.ᛶᛴᛵᲁ.get()) != null) {
                    WeakHashMap weakHashMap = ᛵᛷ.ᲁᲈᲁᛶ;
                    synchronized (weakHashMap) {
                        Integer num = (Integer) weakHashMap.get(obj6);
                        iIntValue = (num != null ? num.intValue() : 0) - size2;
                        if (iIntValue < 0) {
                            iIntValue = 0;
                        }
                        weakHashMap.put(obj6, Integer.valueOf(iIntValue));
                    }
                    ᛵᛷ.ᲇᛳᛸᛱ(activity, iIntValue, ᛵᛷ.ᛴᛸᲁᛷ(obj6));
                    Window window = activity.getWindow();
                    if (window != null && (decorView = window.getDecorView()) != null) {
                        decorView.post(new ᛷᛸᛷᲀ(activity, r9, obj6, (byte) 1));
                    }
                }
                boolean zIsEmpty = ((ArrayList) this.ᲁᛱᲇᛳ).isEmpty();
                ᲇᛶᛱ r10 = (ᲇᛶᛱ) this.ᛷᲈᛸᲀ;
                if (zIsEmpty) {
                    ᛵᛷ.ᲀᛱᛶ(r10, false);
                } else {
                    ᛵᛷ.ᛷᲀᛸᛶ(r10);
                    ᛵᛷ.ᛳᲁᲇ((ᲇᛶᛱ) this.ᛷᲈᛸᲀ);
                }
                if (((ArrayList) this.ᲁᛱᲇᛳ).isEmpty() && i == 0) {
                    str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1019359492837376L) + ((ArrayList) this.ᲁᲈᛳᛸ).size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1019380967673856L);
                } else if (((ArrayList) this.ᲁᛱᲇᛳ).isEmpty()) {
                    str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1019402442510336L);
                } else if (((ArrayList) this.ᲁᲈᛳᛸ).isEmpty()) {
                    str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1019479751921664L);
                } else {
                    str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1019526996561920L) + ((ArrayList) this.ᲁᲈᛳᛸ).size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1019548471398400L) + ((ArrayList) this.ᲁᛱᲇᛳ).size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1019578536169472L);
                }
                ᛷᲀᛲᛶ r11 = ᛶᛶᛱᲇ.ᛶᛴᛵᲁ;
                ᛶᛶᛱᲇ.ᛶᛴᛵᲁ(activity2, str);
                String str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1019591421071360L) + ((ArrayList) this.ᲁᲈᛳᛸ).size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1019660140548096L) + ((ArrayList) this.ᲁᛱᲇᛳ).size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1019685910351872L) + i;
                if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str8, -940568317792256L) != 0) {
                    int length2 = str8.length();
                    int i3 = 0;
                    while (i3 < length2) {
                        int i4 = i3 + 2000;
                        if (i4 > length2) {
                            i4 = length2;
                        }
                        String strSubstring = str8.substring(i3, i4);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                        i3 = i4;
                    }
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 2:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                Context context = (Context) this.ᛷᲈᛸᲀ;
                ᛱᛷᲇᛸ r12 = ᛱᛷᲇᛸ.ᲁᛳᛵᲀ(context);
                r12.ᛱᛸᛷᛸ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-358583069315072L);
                r12.ᛶᛷᛷᛶ();
                r12.ᲇᲀᛴᛸ = new ᲈᲀᛶ((ᛴᛲᛴᛸ) this.ᲁᲈᛳᛸ, (Comment) this.ᛶᛲᲁᲀ, context, (LinearLayout) this.ᲁᛱᲇᛳ, (byte) 1);
                r12.ᛶᛷᛷᛶ();
                r12.ᛷᲀᛸᛶ(context);
                return r12;
            case 3:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᛱᛴᛳᛴ r13 = (ᛱᛴᛳᛴ) this.ᲁᲈᛳᛸ;
                Context context2 = (Context) this.ᛶᛲᲁᲀ;
                Uri uri = (Uri) this.ᲁᛱᲇᛳ;
                try {
                    ᛲᛱᲈᲁ r14 = ᛲᛱᲈᲁ.ᛶᛴᛵᲁ;
                    Object obj7 = ᛲᛱᲈᲁ.ᲈᛵᲇᛶ;
                    synchronized (obj7) {
                        ᛲᛱᲈᲁ.ᲇᛲᛲᛳ(r13);
                    }
                    ᛲᛱᲈᲁ.ᲁᲈᲁᛶ(context2, uri);
                    byte[] bArr = ᛲᛱᲈᲁ.ᛲᛲᛸᲈ(context2, uri);
                    synchronized (obj7) {
                        ᛲᛱᲈᲁ.ᲇᛲᛲᛳ(r13);
                    }
                    Bitmap bitmap = ᛲᛱᲈᲁ.ᛶᛴᛵᲁ(bArr);
                    if (bitmap == null) {
                        throw new IllegalArgumentException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-633044364431360L));
                    }
                    synchronized (obj7) {
                        ᛲᛱᲈᲁ.ᲇᛲᛲᛳ(r13);
                    }
                    String strEncodeToString = Base64.encodeToString(ᛲᛱᲈᲁ.ᲈᛵᲇᛶ(bitmap), 2);
                    if (strEncodeToString.length() > 2700000) {
                        throw new IllegalArgumentException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-633108788940800L).toString());
                    }
                    synchronized (obj7) {
                        ᛲᛱᲈᲁ.ᲇᛲᛲᛳ(r13);
                        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                        ᛷᛸᛵᛴ.ᲁᛲᲈᛶ(strEncodeToString);
                        string = UUID.randomUUID().toString();
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-650920018317312L);
                        ᛷᛸᛵᛴ.ᛶᲈᛴ(string);
                        ᛲᛱᲈᲁ.ᛸᛲᛵᲁ = new ᛳᛶᛴᛵ(bitmap, string);
                        ᛲᛱᲈᲁ.ᲇᛸᛵᛶ = null;
                    }
                    if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string)) {
                        ᛲᛱᲈᲁ.ᛴᛱᛲᛵ();
                    }
                    obj3 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                } catch (Throwable th5) {
                    obj3 = new ᛴᲇᛴᛶ(th5);
                }
                return new ᲈᲈᲇᛲ(obj3);
            case 4:
                return ᛵᛷᛶ(obj);
            case 5:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᛷᛳᛳᲀ r16 = (ᛷᛳᛳᲀ) this.ᛷᲈᛸᲀ;
                ᛴᛲᛱᲈ r17 = (ᛴᛲᛱᲈ) this.ᲁᲈᛳᛸ;
                int i5 = ((ᛷᛷᛳᛸ) this.ᛶᛲᲁᲀ).ᛴᛱᛲᛵ;
                int i6 = ((ᛷᛷᛳᛸ) this.ᲁᛱᲇᛳ).ᛴᛱᛲᛵ;
                ᛱᛸᲁᛳ r18 = r16.ᲇᛲᛲᛳ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-86904913006592L);
                long j5 = r17.ᛶᛴᛵᲁ;
                if (j5 < 0) {
                    j5 = 0;
                }
                long j6 = r17.ᲈᛵᲇᛶ;
                float f = 0.0f;
                if (j6 > 0) {
                    f = ᛲᛸᛸᛲ.ᲇᛲᛲᛳ((float) (j5 / j6), 0.0f, 1.0f);
                    ((ProgressBar) r18.ᛵᛷᛶ).setIndeterminate(false);
                    ((ProgressBar) r18.ᛵᛷᛶ).setProgress(ᛶᛵᲈ.ᲇᛵᲀᛷ(1000.0f * f), true);
                    ((ProgressParticleView) r18.ᲁᛵᲀᛵ).ᲇᛲᛲᛳ(f, false);
                    r18.ᲁᲈᛳᛸ.setText(ᛳᛲᛵᲁ.ᲀᛵᛵᲁ(f));
                    r18.ᛶᛲᲁᲀ.setText(ᛳᛲᛵᲁ.ᛸᛳᛱᛷ(j5) + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-86943567712256L) + ᛳᛲᛵᲁ.ᛸᛳᛱᛷ(j6));
                } else {
                    ((ProgressBar) r18.ᛵᛷᛶ).setIndeterminate(true);
                    ((ProgressParticleView) r18.ᲁᛵᲀᛵ).ᲇᛲᛲᛳ(0.0f, true);
                    r18.ᲁᲈᛳᛸ.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-86960747581440L));
                    r18.ᛶᛲᲁᲀ.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-86973632483328L) + ᛳᛲᛵᲁ.ᛸᛳᛱᛷ(j5) + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-86995107319808L));
                }
                r16.ᲈᛵᲇᛶ(i5, i6);
                r16.ᲇᛲᛲᛳ(i5 + f);
                if (!r16.ᲇᛸᛵᛶ) {
                    r18.ᲁᲈᲁᛶ.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-87029467058176L));
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 6:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                TextView textView = (TextView) this.ᛷᲈᛸᲀ;
                ᛵᲁᛴᛶ r19 = ᛵᲁᛴᛶ.ᛲᛲᛸᲈ;
                String str9 = (String) this.ᛶᛲᲁᲀ;
                String str10 = (String) this.ᲁᛱᲇᛳ;
                String str11 = (String) this.ᲁᲈᛳᛸ;
                r19.getClass();
                textView.setText(ᛵᲁᛴᛶ.ᛵᛱᛲᛴ(str9, str10, str11));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            default:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᛳᛱᲁᲀ r20 = ᛳᛱᲁᲀ.ᛲᛲᛸᲈ;
                Activity activity3 = (Activity) this.ᛷᲈᛸᲀ;
                Object obj8 = this.ᲁᲈᛳᛸ;
                ᛱᛴᛳᛴ r21 = (ᛱᛴᛳᛴ) this.ᛶᛲᲁᲀ;
                ArrayList arrayList2 = (ArrayList) this.ᲁᛱᲇᛳ;
                r20.getClass();
                if (!ᲁᲀᛲ.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ(activity3, r21) || activity3.isFinishing() || activity3.isDestroyed()) {
                    z = false;
                } else {
                    try {
                        List list = ᛳᛱᲁᲀ.ᲁᛱᲀᲈ(obj8);
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            String str12 = ᛳᛱᲁᲀ.ᛵᛸᛵᛴ(it.next());
                            if (str12 != null) {
                                arrayList3.add(str12);
                            }
                        }
                        HashSet hashSet = new HashSet(ᛲᲈᛴᛵ.ᛷᲈᛸᲀ(ᛶᛸᲁᲈ.ᛶᛵ(arrayList3, 12)));
                        ᲈᛴᛱᛵ.ᲈᲇᛱᲀ(arrayList3, hashSet);
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj9 : arrayList2) {
                            ᛳᛱᲁᲀ.ᛲᛲᛸᲈ.getClass();
                            j = -940770181255168L;
                            try {
                                String str13 = ᛳᛱᲁᲀ.ᛵᛸᛵᛴ(obj9);
                                if (str13 == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str13) || hashSet.add(str13)) {
                                    arrayList4.add(obj9);
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                String str14 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1052164453044224L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str14, th);
                                z = false;
                            }
                            break;
                        }
                        j = -940770181255168L;
                        if (arrayList4.isEmpty()) {
                            String str15 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1051666236837888L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                            if (str15.length() != 0) {
                                int length3 = str15.length();
                                int i7 = 0;
                                while (i7 < length3) {
                                    int i8 = i7 + 2000;
                                    if (i8 > length3) {
                                        i8 = length3;
                                    }
                                    String strSubstring2 = str15.substring(i7, i8);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                                    i7 = i8;
                                }
                            }
                            z = true;
                        } else {
                            int size3 = ᛳᛱᲁᲀ.ᲁᛱᲀᲈ(obj8).size();
                            Method method3 = ᛳᛱᲁᲀ.ᛸᛳᛱᛷ;
                            if (method3 != null) {
                                method3.setAccessible(true);
                                Object objInvoke = method3.invoke(obj8, Integer.valueOf(size3), arrayList4);
                                boolean z3 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(objInvoke instanceof Boolean ? (Boolean) objInvoke : null, Boolean.TRUE);
                                StringBuilder sb = new StringBuilder();
                                sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1051915344941056L));
                                sb.append(z3);
                                sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1052039898992640L));
                                sb.append(size3);
                                sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1052078553698304L));
                                sb.append(arrayList4.size());
                                sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1052117208403968L));
                                synchronized (ᲁᲀᛲ.ᛶᛴᛵᲁ) {
                                    size = ᲁᲀᛲ.ᲈᛵᲇᛶ.size();
                                }
                                sb.append(size);
                                String string2 = sb.toString();
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                                if (string2.length() != 0) {
                                    int length4 = string2.length();
                                    int i9 = 0;
                                    while (i9 < length4) {
                                        int i10 = i9 + 2000;
                                        if (i10 > length4) {
                                            i10 = length4;
                                        }
                                        String strSubstring3 = string2.substring(i9, i10);
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring3);
                                        i9 = i10;
                                    }
                                }
                                z = z3;
                            } else {
                                z = false;
                            }
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        j = -940770181255168L;
                    }
                }
                return Boolean.valueOf(z);
        }
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) throws IOException {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛷᲈᛱᲈ r3 = (ᛷᲈᛱᲈ) obj;
        ᛲᛲᛷ r4 = (ᛲᛲᛷ) obj2;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᛱᛲᛵᲀ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
            case 1:
                return ((ᛱᛲᛵᲀ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
            case 2:
                return ((ᛱᛲᛵᲀ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
            case 3:
                return ((ᛱᛲᛵᲀ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
            case 4:
                return ((ᛱᛲᛵᲀ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
            case 5:
                ((ᛱᛲᛵᲀ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                return r1;
            case 6:
                ((ᛱᛲᛵᲀ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                return r1;
            default:
                return ((ᛱᛲᛵᲀ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
        }
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r14) {
        byte b = this.ᲀᛵᛵᲁ;
        Object obj2 = this.ᲁᲈᛳᛸ;
        Object obj3 = this.ᛶᛲᲁᲀ;
        Object obj4 = this.ᲁᛱᲇᛳ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛱᛲᛵᲀ((ᲁᛸᛲᛶ) this.ᛷᲈᛸᲀ, (ᲇᲈᛳᛲ) obj2, (String) obj3, (String) obj4, r14, (byte) 0);
            case 1:
                return new ᛱᛲᛵᲀ((ᲇᛶᛱ) this.ᛷᲈᛸᲀ, (ArrayList) obj2, this.ᛶᛲᲁᲀ, (ArrayList) obj4, r14, (byte) 1);
            case 2:
                return new ᛱᛲᛵᲀ((Context) this.ᛷᲈᛸᲀ, (ᛴᛲᛴᛸ) obj2, (Comment) obj3, (LinearLayout) obj4, r14, (byte) 2);
            case 3:
                ᛱᛲᛵᲀ r5 = new ᛱᛲᛵᲀ(obj2, (Context) obj3, (Uri) obj4, r14, (byte) 3);
                r5.ᛷᲈᛸᲀ = obj;
                return r5;
            case 4:
                ᛱᛲᛵᲀ r6 = new ᛱᛲᛵᲀ(obj2, (Context) obj3, (Uri) obj4, r14, (byte) 4);
                r6.ᛷᲈᛸᲀ = obj;
                return r6;
            case 5:
                return new ᛱᛲᛵᲀ((ᛷᛳᛳᲀ) this.ᛷᲈᛸᲀ, (ᛴᛲᛱᲈ) obj2, (ᛷᛷᛳᛸ) obj3, (ᛷᛷᛳᛸ) obj4, r14, (byte) 5);
            case 6:
                return new ᛱᛲᛵᲀ((TextView) this.ᛷᲈᛸᲀ, (String) obj3, (String) obj4, (String) obj2, r14);
            default:
                return new ᛱᛲᛵᲀ((Activity) this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, (ᛱᛴᛳᛴ) obj3, (ArrayList) obj4, r14, (byte) 7);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛱᛲᛵᲀ(Object obj, Context context, Uri uri, ᛲᛲᛷ r4, byte b) {
        super(2, r4);
        this.ᲀᛵᛵᲁ = b;
        this.ᲁᲈᛳᛸ = obj;
        this.ᛶᛲᲁᲀ = context;
        this.ᲁᛱᲇᛳ = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛱᛲᛵᲀ(Object obj, Object obj2, Object obj3, Object obj4, ᛲᛲᛷ r5, byte b) {
        super(2, r5);
        this.ᲀᛵᛵᲁ = b;
        this.ᛷᲈᛸᲀ = obj;
        this.ᲁᲈᛳᛸ = obj2;
        this.ᛶᛲᲁᲀ = obj3;
        this.ᲁᛱᲇᛳ = obj4;
    }
}
