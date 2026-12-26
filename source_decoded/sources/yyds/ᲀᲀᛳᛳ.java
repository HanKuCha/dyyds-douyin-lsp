package yyds;

import android.os.SystemClock;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲀᛳᛳ {
    public static final ᲀᲀᛳᛳ ᛶᛴᛵᲁ;
    public static final LinkedHashSet ᛸᛲᛵᲁ;
    public static final LinkedHashMap ᲇᛲᛲᛳ;
    public static final AtomicInteger ᲇᛸᛵᛶ;
    public static final ᛲᛷᛷᲈ ᲈᛵᲇᛶ;

    public static ᛶᛲᛲᛸ ᲈᛵᲇᛶ(String str) throws ProtocolException {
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
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setConnectTimeout((int) Math.min(2000L, jElapsedRealtime2));
            httpURLConnection.setReadTimeout((int) Math.min(2000L, jElapsedRealtime2));
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setRequestProperty("Range", "bytes=0-0");
            httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
            try {
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                if (300 <= responseCode && responseCode < 400) {
                    String headerField = httpURLConnection.getHeaderField("Location");
                    if (headerField != null) {
                        str = new URL(new URL(str), headerField).toString();
                        httpURLConnection.disconnect();
                        i++;
                    }
                } else if (200 <= responseCode && responseCode < 300) {
                    String string = httpURLConnection.getURL().toString();
                    String headerField2 = httpURLConnection.getHeaderField("Content-Range");
                    Long l = headerField2 != null ? ᲇᛱᛴᛱ.ᛶᛵ(10, ᛷᛶᲈᛳ.ᛶᛱᲇᛶ(headerField2, '/', headerField2)) : null;
                    if (l == null || l.longValue() <= 0) {
                        long headerFieldLong = httpURLConnection.getHeaderFieldLong("Content-Length", 0L);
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
                linkedHashMap.remove(ᲈᛴᛱᛵ.ᛲᲁᛷᛶ(linkedHashMap.keySet()));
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
        String str2 = ᲁᛸᛵᛴ.ᛸᛳᛱᛷ(new StringBuilder("视频原画地址已解析，有效期 "), jLongValue / 1000, 's');
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        if (!ᛷᛸᛵᛴ.ᛶᛱᛳᛸ() || str2.length() == 0) {
            return true;
        }
        int length = str2.length();
        while (i < length) {
            int i2 = i + 2000;
            if (i2 > length) {
                i2 = length;
            }
            String strSubstring = str2.substring(i, i2);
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

    public static String ᛲᛲᛸᲈ(String str) {
        return new URL(ᲁᛴᛸᛱ.ᲇᲈᛱᛵ(new StringBuilder("https://www.iesdouyin.com/aweme/v1/play/?video_id="), str, -1162970314313728L)).toString();
    }

    public static boolean ᛸᛲᛵᲁ(String str) {
        if ((!ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, "https://www.iesdouyin.com/aweme/v1/play/", false) && !ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, "http://www.iesdouyin.com/aweme/v1/play/", false)) || !ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, "video_id=", false) || !ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, "ratio=default", false)) {
            return false;
        }
        return true;
    }

    public static Long ᲇᛲᛲᛳ(String str) {
        Object path;
        String str2;
        int length;
        Long l;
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
        return str.concat("yydsoriginal");
    }

    static {
        ᲀᲀᛳᛳ r4 = new ᲀᲀᛳᛳ();
        ᛶᛴᛵᲁ = r4;
        ᲈᛵᲇᛶ = new ᛲᛷᛷᲈ(new ᛶᛴᛱᛳ(1, r4, ᲀᲀᛳᛳ.class, "cached", "cached(Ljava/lang/String;)Lcom/ss/android/ugc/awemes/handle/OriginalVideoUrlResolver$Resolved;", 0, (byte) 2), new ᛶᛴᛱᛳ(1, r4, ᲀᲀᛳᛳ.class, "resolve", "resolve(Ljava/lang/String;)Lcom/ss/android/ugc/awemes/handle/OriginalVideoUrlResolver$Resolved;", 0, (byte) 3));
        ᲇᛲᛲᛳ = new LinkedHashMap(128, 0.75f, true);
        ᛸᛲᛵᲁ = new LinkedHashSet();
        ᲇᛸᛵᛶ = new AtomicInteger();
    }
}
