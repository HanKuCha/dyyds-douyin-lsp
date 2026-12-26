package yyds;

import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲀᛶᛱᛵ {
    public static final TimeZone ᛶᛴᛵᲁ = TimeZone.getTimeZone("GMT");
    public static final String ᲈᛵᲇᛶ = ᛷᛶᲈᛳ.ᛲᛲᛱᲀ(ᛷᛶᲈᛳ.ᲇᛴᲈᲈ(ᛷᛳᛱᲁ.class.getName(), "okhttp3."), "Client");

    public static final boolean ᛲᛲᛸᲈ(ᛳᛵᛳᲁ r11, int i) {
        long jNanoTime = System.nanoTime();
        long j = r11.ᛶᛴᛵᲁ().ᲇᛸᛵᛶ() ? r11.ᛶᛴᛵᲁ().ᲇᛲᛲᛳ() - jNanoTime : Long.MAX_VALUE;
        r11.ᛶᛴᛵᲁ().ᛸᛲᛵᲁ(Math.min(j, TimeUnit.MILLISECONDS.toNanos(i)) + jNanoTime);
        try {
            ᲀᛷᛴᛴ r12 = new ᲀᛷᛴᛴ();
            while (r11.ᲈᛶᛱᛳ(8192L, r12) != -1) {
                r12.ᛸᛴᲈᛳ(r12.ᛲᛲᛸᲈ);
            }
            if (j == Long.MAX_VALUE) {
                r11.ᛶᛴᛵᲁ().ᛶᛴᛵᲁ();
                return true;
            }
            r11.ᛶᛴᛵᲁ().ᛸᛲᛵᲁ(jNanoTime + j);
            return true;
        } catch (InterruptedIOException unused) {
            if (j == Long.MAX_VALUE) {
                r11.ᛶᛴᛵᲁ().ᛶᛴᛵᲁ();
                return false;
            }
            r11.ᛶᛴᛵᲁ().ᛸᛲᛵᲁ(jNanoTime + j);
            return false;
        } catch (Throwable th) {
            if (j == Long.MAX_VALUE) {
                r11.ᛶᛴᛵᲁ().ᛶᛴᛵᲁ();
            } else {
                r11.ᛶᛴᛵᲁ().ᛸᛲᛵᲁ(jNanoTime + j);
            }
            throw th;
        }
    }

    public static final Charset ᛴᛱᛲᛵ(ᲁᛱᲁᛴ r1, Charset charset) {
        int i = r1.ᛷᲈᛸᲀ(ᛷᲇᛱᛳ.ᲈᛵᲇᛶ);
        if (i == -1) {
            return charset;
        }
        if (i == 0) {
            return ᛱᛶᛵᛷ.ᛶᛴᛵᲁ;
        }
        if (i == 1) {
            return ᛱᛶᛵᛷ.ᲈᛵᲇᛶ;
        }
        if (i == 2) {
            Charset charset2 = ᛱᛶᛵᛷ.ᛶᛴᛵᲁ;
            Charset charset3 = ᛱᛶᛵᛷ.ᛴᛱᛲᛵ;
            if (charset3 != null) {
                return charset3;
            }
            Charset charsetForName = Charset.forName("UTF-32LE");
            ᛱᛶᛵᛷ.ᛴᛱᛲᛵ = charsetForName;
            return charsetForName;
        }
        if (i == 3) {
            return ᛱᛶᛵᛷ.ᲇᛲᛲᛳ;
        }
        if (i != 4) {
            throw new AssertionError();
        }
        Charset charset4 = ᛱᛶᛵᛷ.ᛶᛴᛵᲁ;
        Charset charset5 = ᛱᛶᛵᛷ.ᛲᛲᛸᲈ;
        if (charset5 != null) {
            return charset5;
        }
        Charset charsetForName2 = Charset.forName("UTF-32BE");
        ᛱᛶᛵᛷ.ᛲᛲᛸᲈ = charsetForName2;
        return charsetForName2;
    }

    public static final boolean ᛶᛴᛵᲁ(ᲀᛳᛱᲈ r2, ᲀᛳᛱᲈ r3) {
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r2.ᛸᛲᛵᲁ, r3.ᛸᛲᛵᲁ) && r2.ᲇᛸᛵᛶ == r3.ᲇᛸᛵᛶ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r2.ᛶᛴᛵᲁ, r3.ᛶᛴᛵᲁ);
    }

    public static final List ᛷᲈᛸᲀ(Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            return ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        }
        return objArr.length == 1 ? Collections.singletonList(objArr[0]) : Collections.unmodifiableList(Arrays.asList((Object[]) objArr.clone()));
    }

    public static final String ᛸᛲᛵᲁ(String str, Object... objArr) {
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    public static final String ᛸᛳᛱᛷ(ᲀᛳᛱᲈ r4, boolean z) {
        int i;
        int i2 = r4.ᲇᛸᛵᛶ;
        String str = r4.ᛸᛲᛵᲁ;
        if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, ":", false)) {
            str = "[" + str + ']';
        }
        if (!z) {
            String str2 = r4.ᛶᛴᛵᲁ;
            if (str2.equals("http")) {
                i = 80;
            } else {
                i = str2.equals("https") ? 443 : -1;
            }
            if (i2 == i) {
                return str;
            }
        }
        return str + ':' + i2;
    }

    public static final List ᲀᛵᛵᲁ(List list) {
        if (list.isEmpty()) {
            return ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        }
        return list.size() == 1 ? Collections.singletonList(list.get(0)) : Collections.unmodifiableList(Arrays.asList(list.toArray()));
    }

    public static final ᛱᛳᛸᲈ ᲁᲈᲁᛶ(List list) {
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ᲇᛷᲇᛸ r1 = (ᲇᛷᲇᛸ) it.next();
            ᲈᲇᛱᲈ r2 = r1.ᛶᛴᛵᲁ;
            ᲈᲇᛱᲈ r3 = r1.ᲈᛵᲇᛶ;
            String str = r2.ᛷᲈᛸᲀ();
            String str2 = r3.ᛷᲈᛸᲀ();
            arrayList.add(str);
            arrayList.add(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str2).toString());
        }
        return new ᛱᛳᛸᲈ((String[]) arrayList.toArray(new String[0]));
    }

    public static final void ᲇᛲᛲᛳ(Socket socket) {
        try {
            socket.close();
        } catch (AssertionError e) {
            throw e;
        } catch (RuntimeException e2) {
            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(e2.getMessage(), "bio == null")) {
                throw e2;
            }
        } catch (Exception unused) {
        }
    }

    public static final long ᲇᛸᛵᛶ(ᛸᲈᛸᛷ r3) {
        String str = r3.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ("Content-Length");
        if (str == null) {
            return -1L;
        }
        byte[] bArr = ᛷᲇᛱᛳ.ᛶᛴᛵᲁ;
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static final int ᲈᛵᲇᛶ(long j) {
        if (j < 0) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("timeout < 0");
            return 0;
        }
        long millis = TimeUnit.SECONDS.toMillis(j);
        if (millis > 2147483647L) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("timeout too large");
            return 0;
        }
        if (millis != 0 || j <= 0) {
            return (int) millis;
        }
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("timeout too small");
        return 0;
    }
}
