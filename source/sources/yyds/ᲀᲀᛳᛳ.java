package yyds;

import android.os.SystemClock;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲀᲀᛳᛳ {
    public static final ᲀᲀᛳᛳ ᛶᛴᛵᲁ;
    public static final LinkedHashSet ᛸᛲᛵᲁ;
    public static final LinkedHashMap ᲇᛲᛲᛳ;
    public static final AtomicInteger ᲇᛸᛵᛶ;
    public static final ᛲᛷᛷᲈ ᲈᛵᲇᛶ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1164997538877440L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1165074848288768L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1165143567765504L);
        ᲀᲀᛳᛳ r4 = new ᲀᲀᛳᛳ();
        ᛶᛴᛵᲁ = r4;
        ᲈᛵᲇᛶ = new ᛲᛷᛷᲈ(new ᛶᛴᛱᛳ(1, r4, ᲀᲀᛳᛳ.class, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1213736827752448L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1213766892523520L), 0, (byte) 2), new ᛶᛴᛱᛳ(1, r4, ᲀᲀᛳᛳ.class, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1305211041222656L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1305245400961024L), 0, (byte) 3));
        ᲇᛲᛲᛳ = new LinkedHashMap(128, 0.75f, true);
        ᛸᛲᛵᲁ = new LinkedHashSet();
        ᲇᛸᛵᛶ = new AtomicInteger();
    }

    public static String ᛲᛲᛸᲈ(String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1162716911243264L);
        String string = new URL(ᲁᛴᛸᛱ.ᲇᲈᛱᛵ(new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1162751270981632L)), str, -1162970314313728L)).toString();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1163305321762816L);
        return string;
    }

    public static boolean ᛸᛲᛵᲁ(String str) {
        return (ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1163490005356544L), false) || ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1163666099015680L), false)) && ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1163837897707520L), false) && ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1163880847380480L), false);
    }

    public static Long ᲇᛲᛲᛳ(String str) {
        Object path;
        String str2;
        int length;
        Long l;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1164039761170432L);
        try {
            path = new URL(str).getPath();
        } catch (Throwable th) {
            path = new ᛴᲇᛴᛶ(th);
        }
        if (path instanceof ᛴᲇᛴᛶ) {
            path = null;
        }
        String str3 = (String) path;
        if (str3 != null && (str2 = (String) ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(2, ᛷᛶᲈᛳ.ᛱᲀᛲᲀ(str3, new char[]{'/'}))) != null && 8 <= (length = str2.length()) && length < 13 && (l = ᲇᛱᛴᛱ.ᛶᛵ(16, str2)) != null) {
            long jLongValue = l.longValue() - (System.currentTimeMillis() / 1000);
            if (Math.abs(jLongValue) <= 604800) {
                long j = (jLongValue * 1000) - 60000;
                if (j < 0) {
                    j = 0;
                }
                return Long.valueOf(j);
            }
        }
        return null;
    }

    public static String ᲇᛸᛵᛶ(String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1163365451304960L);
        return str.concat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1163399811043328L));
    }

    public static ᛶᛲᛲᛸ ᲈᛵᲇᛶ(String str) throws IOException {
        long jElapsedRealtime = SystemClock.elapsedRealtime() + 5000;
        int i = 0;
        while (true) {
            if (i >= 4) {
                break;
            }
            long jElapsedRealtime2 = jElapsedRealtime - SystemClock.elapsedRealtime();
            long jLongValue = 0;
            if (jElapsedRealtime2 <= 0) {
                break;
            }
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1164056941039616L);
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setConnectTimeout((int) Math.min(2000L, jElapsedRealtime2));
            httpURLConnection.setReadTimeout((int) Math.min(2000L, jElapsedRealtime2));
            httpURLConnection.setRequestMethod(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1164331818946560L));
            httpURLConnection.setRequestProperty(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1164348998815744L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1164374768619520L));
            httpURLConnection.setRequestProperty(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1164417718292480L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1164486437769216L));
            try {
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                if (300 <= responseCode && responseCode < 400) {
                    String headerField = httpURLConnection.getHeaderField(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1164525092474880L));
                    if (headerField != null) {
                        str = new URL(new URL(str), headerField).toString();
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1164563747180544L);
                        httpURLConnection.disconnect();
                        i++;
                    }
                } else if (200 <= responseCode && responseCode < 300) {
                    String string = httpURLConnection.getURL().toString();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1164623876722688L);
                    String headerField2 = httpURLConnection.getHeaderField(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1164684006264832L));
                    Long l = headerField2 != null ? ᲇᛱᛴᛱ.ᛶᛵ(10, ᛷᛶᲈᛳ.ᛶᛱᲇᛶ(headerField2, '/', headerField2)) : null;
                    if (l == null || l.longValue() <= 0) {
                        long headerFieldLong = httpURLConnection.getHeaderFieldLong(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1164744135806976L), 0L);
                        if (headerFieldLong > 0 && httpURLConnection.getResponseCode() == 200) {
                            jLongValue = headerFieldLong;
                        }
                    } else {
                        jLongValue = l.longValue();
                    }
                    ᛶᛲᛲᛸ r0 = new ᛶᛲᛲᛸ(jLongValue, string);
                    httpURLConnection.disconnect();
                    return r0;
                }
                httpURLConnection.disconnect();
                return null;
            } catch (Throwable th) {
                httpURLConnection.disconnect();
                throw th;
            }
        }
        return null;
    }

    public final boolean ᛴᛱᛲᛵ(String str, ᛶᛲᛲᛸ r9) {
        Long l = ᲇᛲᛲᛳ(r9.ᛶᛴᛵᲁ);
        long jLongValue = l != null ? l.longValue() : 600000L;
        int i = 0;
        if (jLongValue == 0) {
            return false;
        }
        synchronized (this) {
            LinkedHashMap linkedHashMap = ᲇᛲᛲᛳ;
            linkedHashMap.put(str, new ᛱᲀᛳᲁ(r9, SystemClock.elapsedRealtime() + jLongValue));
            if (linkedHashMap.size() > 128) {
                Set setKeySet = linkedHashMap.keySet();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1164808560316416L);
                linkedHashMap.remove(ᲈᛴᛱᛵ.ᛲᲁᛷᛶ(setKeySet));
            }
            LinkedHashSet linkedHashSet = ᛸᛲᛵᲁ;
            linkedHashSet.add(r9.ᛶᛴᛵᲁ);
            if (linkedHashSet.size() > 256) {
                linkedHashSet.remove(ᲈᛴᛱᛵ.ᛲᲁᛷᛶ(linkedHashSet));
            }
        }
        AtomicInteger atomicInteger = ᲇᛸᛵᛶ;
        if (atomicInteger.getAndIncrement() >= 8 && atomicInteger.get() % 32 != 0) {
            return true;
        }
        String str2 = ᲁᛸᛵᛴ.ᛸᛳᛱᛷ(new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1164877279793152L)), jLongValue / 1000, 's');
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940701461778432L);
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        if (!ᛷᛸᛵᛴ.ᛶᛱᛳᛸ()) {
            return true;
        }
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
        if (str2.length() == 0) {
            return true;
        }
        int length = str2.length();
        while (i < length) {
            int i2 = i + 2000;
            if (i2 > length) {
                i2 = length;
            }
            String strSubstring = str2.substring(i, i2);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
            i = i2;
        }
        return true;
    }

    public final synchronized ᛶᛲᛲᛸ ᛶᛴᛵᲁ(String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1163455645618176L);
        LinkedHashMap linkedHashMap = ᲇᛲᛲᛳ;
        ᛱᲀᛳᲁ r1 = (ᛱᲀᛳᲁ) linkedHashMap.get(str);
        if (r1 == null) {
            return null;
        }
        if (r1.ᲈᛵᲇᛶ <= SystemClock.elapsedRealtime()) {
            linkedHashMap.remove(str, r1);
            return null;
        }
        return r1.ᛶᛴᛵᲁ;
    }
}
