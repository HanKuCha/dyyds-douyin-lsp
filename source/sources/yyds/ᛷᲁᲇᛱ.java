package yyds;

import android.app.Dialog;
import android.view.ViewGroup;
import com.bytedance.im.core.model.Message;
import com.thegrizzlylabs.sardineandroid.model.Allprop;
import com.thegrizzlylabs.sardineandroid.model.Propfind;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛷᲁᲇᛱ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ Object ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛷᲁᲇᛱ(Object obj, ᛲᛲᛷ r2, byte b) {
        super(2, r2);
        this.ᲀᛵᛵᲁ = b;
        this.ᛷᲈᛸᲀ = obj;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) throws IOException {
        Object obj2;
        ᛱᛷᲀᲇ r3;
        byte b = this.ᲀᛵᛵᲁ;
        ᛱᛷᲀᲇ r1 = null;
        ᛶᛳᛲᲇ r4 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        int i = 0;
        ᛲᛱᛴᲀ r5 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Object obj3 = this.ᛷᲈᛸᲀ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-104746207154176L));
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                sb.append(ᛷᛸᛵᛴ.ᛵᛸᲈᲀ());
                String string = sb.toString();
                String string2 = ᲈᛶᲇᛷ.ᛶᛴᛵᲁ().getString(string, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-104840696434688L));
                if (string2 == null) {
                    string2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-104844991401984L);
                }
                if (string2.length() > 0) {
                    try {
                        return ᲁᛸᛲᛶ.ᛲᛲᛸᲈ(string2);
                    } catch (Exception e) {
                        String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-104849286369280L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, e);
                    }
                }
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                String str2 = ᛷᛸᛵᛴ.ᛵᛸᲈᲀ() == 2 ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-104900825976832L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-105064034734080L);
                ᛲᛷᛷᲈ r0 = new ᛲᛷᛷᲈ((byte) 8);
                r0.ᲁᛱᲇᛳ(str2);
                ᛵᛳᛴᛳ r12 = new ᛵᛳᛴᛳ(r0);
                ᲇᲈᲀᛸ r2 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                ᛷᛳᛱᲁ r6 = ᲇᲈᲀᛸ.ᛴᛱᛲᛵ();
                r6.getClass();
                ᛸᲈᛸᛷ r13 = new ᛸᛸᲇᛴ(r6, r12).ᛸᛲᛵᲁ();
                try {
                    if (!r13.ᛵᲇᛴᲇ) {
                        throw new Exception(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-105201473687552L) + r13.ᛸᛳᛱᛷ);
                    }
                    String str3 = r13.ᲁᲈᛳᛸ.ᛴᛱᛲᛵ();
                    if (str3.length() > 0) {
                        ArrayList arrayList = ᲁᛸᛲᛶ.ᛲᛲᛸᲈ(str3);
                        if (!arrayList.isEmpty()) {
                            ᲈᛶᲇᛷ.ᛶᛴᛵᲁ().putString(string, str3);
                        }
                        r13.close();
                        obj2 = arrayList;
                    } else {
                        r13.close();
                        obj2 = r4;
                    }
                    return obj2;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(r13, th);
                        throw th2;
                    }
                }
            case 1:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᛴᲁᲀᛱ r14 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                ᛸᛳᛳ r7 = ᛸᛳᛳ.ᛶᛴᛵᲁ;
                StringBuilder sb2 = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1094177823133696L));
                Message message = (Message) obj3;
                sb2.append(message.getMsgId());
                String string3 = sb2.toString();
                String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1094216477839360L);
                r7.getClass();
                String str5 = ᛸᛳᛳ.ᛷᲈᛸᲀ(string3, str4);
                r14.getClass();
                File file = ᛴᲁᲀᛱ.ᛷᲈᛸᲀ(str5);
                if (!file.exists()) {
                    AtomicLong atomicLong = ᛷᛴᛸᛴ.ᛶᛴᛵᲁ;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-425502954754048L);
                    ᲁᲇᲈᛷ.ᛶᲈᛸ(file, ᲁᲇᲇᛵ.ᛶᛴᛵᲁ().ᛴᛱᛲᛵ(message));
                }
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1094237952675840L));
                return r5;
            case 2:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ((ᲀᛲᲁᛸ) obj3);
                return r5;
            case 3:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-136580504752128L);
                String message2 = ((Throwable) obj3).getMessage();
                if (message2 == null) {
                    message2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-136610569523200L);
                }
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(str6.concat(message2));
                return r5;
            case 4:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ((ᛵᲀᛲᲀ) obj3).ᛴᛸᲁᛷ();
                return r5;
            case 5:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-876547535278080L) + ((File) obj3).getAbsolutePath());
                return r5;
            case 6:
                List list = (List) obj3;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                try {
                    StringBuilder sb3 = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-726721896124416L));
                    if (!list.isEmpty()) {
                        sb3.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-726824975339520L));
                        for (Object obj4 : list) {
                            int i2 = i + 1;
                            if (i < 0) {
                                ᛸᲁᛴᛵ.ᛵᛱᛲᛴ();
                                throw null;
                            }
                            String str7 = (String) obj4;
                            if (i > 0) {
                                sb3.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-726833565274112L));
                            }
                            sb3.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-726842155208704L) + str7);
                            i = i2;
                        }
                    }
                    URL url = new URL(sb3.toString());
                    ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-726855040110592L) + url);
                    URLConnection uRLConnectionOpenConnection = url.openConnection();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-726897989783552L);
                    HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    httpURLConnection.setRequestMethod(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-727172867690496L));
                    httpURLConnection.setConnectTimeout(5000);
                    httpURLConnection.setReadTimeout(5000);
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode != 200) {
                        ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-727258767036416L) + responseCode);
                        return null;
                    }
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-727190047559680L)));
                    try {
                        String str8 = ᛸᲁᛴᛵ.ᲀᲈᛳᲁ(bufferedReader);
                        bufferedReader.close();
                        ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-727215817363456L) + str8);
                        return (ᛸᲈᲈᛵ) ᲇᲈᛳᛵ.ᲈᛵᲇᛶ.ᛶᛴᛵᲁ(ᛸᲈᲈᛵ.class, str8);
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(bufferedReader, th3);
                            throw th4;
                        }
                    }
                } catch (Exception e2) {
                    String str9 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-727327486513152L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str9, e2);
                    return null;
                }
            case 7:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ((ViewGroup) obj3).setVisibility(8);
                return r5;
            case 8:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                Dialog dialog = ((ᛷᛳᛳᲀ) obj3).ᛸᛲᛵᲁ;
                try {
                    if (dialog.isShowing()) {
                        dialog.dismiss();
                    }
                    break;
                } catch (Throwable unused) {
                }
                return r5;
            case 9:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᛲᲁᛴᛸ r11 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                ᲈᛴ.ᛶᛴᛵᲁ.getClass();
                return ᲈᛴ.ᲁᲈᲁᛶ();
            case 10:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ((ᛲᛳᛱ) obj3).ᲁᲈᲁᛶ(Boolean.FALSE);
                return r5;
            case 11:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ((ᛱᲇᲇᲀ) obj3).ᲁᲈᲁᛶ(Boolean.FALSE);
                return r5;
            case 12:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ((ᲁᛲᲁᲀ) obj3).ᲁᲈᲁᛶ(r4);
                return r5;
            case 13:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ((ᲀᲇᛳᛳ) obj3).ᲁᲈᲁᛶ(r4);
                return r5;
            case 14:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ((ᲁᛵᲇᛳ) obj3).ᲁᲈᲁᛶ(new Integer(0));
                return r5;
            case 15:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ((ᛵᛶᛸᲈ) obj3).ᲁᲈᲁᛶ(new Integer(0));
                return r5;
            case 16:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ((ᲁᛲᲁᲀ) obj3).ᲁᲈᲁᛶ(new ᲈᛶᲈᲇ(0, 0, 0, 0));
                return r5;
            case 17:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ((ᛴᲁᛱᛳ) obj3).ᲁᲈᲁᛶ(r4);
                return r5;
            case 18:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ((ᛷᛱᲁᛳ) obj3).ᛴᛱᛲᛵ(Boolean.FALSE, new Integer(0));
                return r5;
            case 19:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ((ᲀᛸᲁᛱ) obj3).ᲁᲈᲁᛶ(r4);
                return r5;
            case 20:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ((ᛳᲈᲁᛲ) obj3).ᲁᲈᲁᛶ(Boolean.FALSE);
                return r5;
            default:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᲇᛱᛳᛶ r15 = (ᲇᛱᛳᛶ) obj3;
                String str10 = ᲇᛱᛳᛶ.ᛶᛱᛳᛸ(((ᲈᛳᲁᲀ) r15.ᛲᛲᛸᲈ).ᛶᛴᛵᲁ, true);
                String str11 = ᲁᛸᛵᛴ.ᲇᛸᛵᛶ(-668275981160448L, str10, -940667102040064L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                if (str11.length() != 0) {
                    int length = str11.length();
                    while (i < length) {
                        int i3 = i + 2000;
                        if (i3 > length) {
                            i3 = length;
                        }
                        String strSubstring = str11.substring(i, i3);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                        i = i3;
                    }
                }
                ᲁᛴᛷᛳ r16 = r15.ᛳᲈᲁᛲ();
                r16.getClass();
                Propfind propfind = new Propfind();
                propfind.setAllprop(new Allprop());
                ᛵᛶᛱᛱ r8 = ᛱᛷᲀᲇ.ᲇᛲᛲᛳ;
                try {
                    r3 = ᛴᛵᲈᛷ.ᛲᛲᛸᲈ("text/xml");
                } catch (IllegalArgumentException unused2) {
                    r3 = null;
                }
                String[] strArr = ᛵᲁᛵᛵ.ᛶᛴᛵᲁ;
                StringWriter stringWriter = new StringWriter();
                try {
                    ᛵᲁᛵᛵ.ᛶᛴᛵᲁ().write(propfind, stringWriter);
                    String string4 = stringWriter.toString();
                    Charset charset = ᛱᛶᛵᛷ.ᛶᛴᛵᲁ;
                    if (r3 != null) {
                        Charset charset2 = ᛱᛷᲀᲇ.ᛶᛴᛵᲁ(r3);
                        if (charset2 == null) {
                            try {
                                r1 = ᛴᛵᲈᛷ.ᛲᛲᛸᲈ(r3 + "; charset=utf-8");
                                break;
                            } catch (IllegalArgumentException unused3) {
                            }
                            r3 = r1;
                        } else {
                            charset = charset2;
                        }
                    }
                    byte[] bytes = string4.getBytes(charset);
                    int length2 = bytes.length;
                    ᛷᲇᛱᛳ.ᛶᛴᛵᲁ(bytes.length, 0L, length2);
                    ᛴᲇᛸᲇ r9 = new ᛴᲇᛸᲇ(r3, length2, bytes);
                    ᛲᛷᛷᲈ r10 = new ᛲᛷᛷᲈ((byte) 8);
                    r10.ᲁᛱᲇᛳ(str10);
                    ((ᲇᛳᛵᛶ) r10.ᛸᛳᛱᛷ).ᛴᛱᛲᛵ("Depth", "1");
                    r10.ᛸᛳᛱᛷ("PROPFIND", r9);
                    ᛵᛳᛴᛳ r17 = new ᛵᛳᛴᛳ(r10);
                    ᲁᛷᛱᲀ r18 = new ᲁᛷᛱᲀ((byte) 13);
                    ᛷᛳᛱᲁ r19 = r16.ᛶᛴᛵᲁ;
                    r19.getClass();
                    return (List) r18.ᛴᛱᛲᛵ(new ᛸᛸᲇᛴ(r19, r17).ᛸᛲᛵᲁ());
                } catch (Exception e3) {
                    throw new RuntimeException(e3.getMessage(), e3);
                }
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
                return ((ᛷᲁᲇᛱ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
            case 1:
                ((ᛷᲁᲇᛱ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                return r1;
            case 2:
                ((ᛷᲁᲇᛱ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                return r1;
            case 3:
                ((ᛷᲁᲇᛱ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                return r1;
            case 4:
                ((ᛷᲁᲇᛱ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                return r1;
            case 5:
                ((ᛷᲁᲇᛱ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                return r1;
            case 6:
                return ((ᛷᲁᲇᛱ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
            case 7:
                ((ᛷᲁᲇᛱ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                return r1;
            case 8:
                ((ᛷᲁᲇᛱ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                return r1;
            case 9:
                return ((ᛷᲁᲇᛱ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
            case 10:
                ((ᛷᲁᲇᛱ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                return r1;
            case 11:
                ((ᛷᲁᲇᛱ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                return r1;
            case 12:
                ((ᛷᲁᲇᛱ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                return r1;
            case 13:
                ((ᛷᲁᲇᛱ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                return r1;
            case 14:
                ((ᛷᲁᲇᛱ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                return r1;
            case 15:
                ((ᛷᲁᲇᛱ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                return r1;
            case 16:
                ((ᛷᲁᲇᛱ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                return r1;
            case 17:
                ((ᛷᲁᲇᛱ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                return r1;
            case 18:
                ((ᛷᲁᲇᛱ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                return r1;
            case 19:
                ((ᛷᲁᲇᛱ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                return r1;
            case 20:
                ((ᛷᲁᲇᛱ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                return r1;
            default:
                return ((ᛷᲁᲇᛱ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
        }
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r3) {
        byte b = this.ᲀᛵᛵᲁ;
        Object obj2 = this.ᛷᲈᛸᲀ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛷᲁᲇᛱ((ᲁᛸᛲᛶ) obj2, r3, (byte) 0);
            case 1:
                return new ᛷᲁᲇᛱ((Message) obj2, r3, (byte) 1);
            case 2:
                return new ᛷᲁᲇᛱ((ᲀᛲᲁᛸ) obj2, r3, (byte) 2);
            case 3:
                return new ᛷᲁᲇᛱ((Throwable) obj2, r3, (byte) 3);
            case 4:
                return new ᛷᲁᲇᛱ((ᛵᲀᛲᲀ) obj2, r3, (byte) 4);
            case 5:
                return new ᛷᲁᲇᛱ((File) obj2, r3, (byte) 5);
            case 6:
                return new ᛷᲁᲇᛱ((List) obj2, r3, (byte) 6);
            case 7:
                return new ᛷᲁᲇᛱ((ViewGroup) obj2, r3, (byte) 7);
            case 8:
                return new ᛷᲁᲇᛱ((ᛷᛳᛳᲀ) obj2, r3, (byte) 8);
            case 9:
                return new ᛷᲁᲇᛱ((ᛶᛱᛴᛶ) obj2, r3, (byte) 9);
            case 10:
                return new ᛷᲁᲇᛱ((ᛲᛳᛱ) obj2, r3, (byte) 10);
            case 11:
                return new ᛷᲁᲇᛱ((ᛱᲇᲇᲀ) obj2, r3, (byte) 11);
            case 12:
                return new ᛷᲁᲇᛱ((ᲁᛲᲁᲀ) obj2, r3, (byte) 12);
            case 13:
                return new ᛷᲁᲇᛱ((ᲀᲇᛳᛳ) obj2, r3, (byte) 13);
            case 14:
                return new ᛷᲁᲇᛱ((ᲁᛵᲇᛳ) obj2, r3, (byte) 14);
            case 15:
                return new ᛷᲁᲇᛱ((ᛵᛶᛸᲈ) obj2, r3, (byte) 15);
            case 16:
                return new ᛷᲁᲇᛱ((ᲁᛲᲁᲀ) obj2, r3, (byte) 16);
            case 17:
                return new ᛷᲁᲇᛱ((ᛴᲁᛱᛳ) obj2, r3, (byte) 17);
            case 18:
                return new ᛷᲁᲇᛱ((ᛷᛱᲁᛳ) obj2, r3, (byte) 18);
            case 19:
                return new ᛷᲁᲇᛱ((ᲀᛸᲁᛱ) obj2, r3, (byte) 19);
            case 20:
                return new ᛷᲁᲇᛱ((ᛳᲈᲁᛲ) obj2, r3, (byte) 20);
            default:
                return new ᛷᲁᲇᛱ((ᲇᛱᛳᛶ) obj2, r3, (byte) 21);
        }
    }
}
