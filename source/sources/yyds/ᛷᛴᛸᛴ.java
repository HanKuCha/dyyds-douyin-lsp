package yyds;

import android.content.Context;
import java.io.BufferedWriter;
import java.io.File;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ᛷᛴᛸᛴ {
    public static final AtomicLong ᛶᛴᛵᲁ = new AtomicLong(0);

    public static String ᛶᛴᛵᲁ(String str) {
        long jNanoTime = System.nanoTime();
        ᛶᛸᛵᛶ.ᲀᛵᛵᲁ(36);
        String string = Long.toString(jNanoTime, 36);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-425936746450944L);
        String str2 = ᛷᛶᲈᛳ.ᛶᛱᲇᛶ(str, '.', ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-425996875993088L));
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2) || str2.length() > 16) {
            str2 = null;
            break;
        }
        for (int i = 0; i < str2.length(); i++) {
            if (!Character.isLetterOrDigit(str2.charAt(i))) {
                str2 = null;
                break;
            }
        }
        return ᲁᛸᛵᛴ.ᲀᛵᛵᲁ(new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-426026940764160L)), string, str2 != null ? ".".concat(str2) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-426001170960384L));
    }

    public static void ᛸᛲᛵᲁ(Object obj) {
        try {
            String str = new SimpleDateFormat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-425301091291136L)).format(new Date()) + '_' + ᛶᛴᛵᲁ.incrementAndGet();
            ᛴᲁᲀᛱ r1 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
            String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-425365515800576L) + str + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-425404170506240L);
            r1.getClass();
            ᲁᲇᲈᛷ.ᛶᲈᛸ(ᛴᲁᲀᛱ.ᛷᲈᛸᲀ(str2), ᲁᲇᲇᛵ.ᛶᛴᛵᲁ().ᛴᛱᛲᛵ(obj));
        } catch (Exception e) {
            String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-425429940310016L) + e.getMessage();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
            if (str3.length() != 0) {
                int length = str3.length();
                int i = 0;
                while (i < length) {
                    int i2 = i + 2000;
                    if (i2 > length) {
                        i2 = length;
                    }
                    String strSubstring = str3.substring(i, i2);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                    i = i2;
                }
            }
        }
    }

    public static boolean ᲇᛲᛲᛳ(Context context, String str, Object obj) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-425524429590528L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-425558789328896L);
        try {
            try {
                String str2 = ᲁᲇᲇᛵ.ᛶᛴᛵᲁ().ᛴᛱᛲᛵ(obj);
                ᛸᛸᲁᲀ r2 = ᛸᛸᲁᲀ.ᛶᛴᛵᲁ;
                r2.getClass();
                if (ᛸᛸᲁᲀ.ᛶᛴᛵᲁ(str)) {
                    String str3 = ᲈᛵᲇᛶ(str);
                    OutputStream outputStream = ᛸᛸᲁᲀ.ᲁᲈᛳᛸ(context, str3);
                    if (outputStream == null) {
                        throw new IllegalStateException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-425580264165376L));
                    }
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, ᛱᛶᛵᛷ.ᛶᛴᛵᲁ), 8192);
                    try {
                        bufferedWriter.write(str2);
                        bufferedWriter.close();
                        r2.ᲈᛵᲇᛶ(context, str3, str);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(bufferedWriter, th);
                            throw th2;
                        }
                    }
                } else {
                    File file = new File(str);
                    File parentFile = file.getParentFile();
                    if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                        throw new IllegalStateException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-425627508805632L) + parentFile.getAbsolutePath());
                    }
                    String name = file.getName();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-425666163511296L);
                    File file2 = new File(parentFile, ᛶᛴᛵᲁ(name));
                    try {
                        ᲁᲇᲈᛷ.ᛶᲈᛸ(file2, str2);
                        try {
                            Files.move(file2.toPath(), file.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                        } catch (AtomicMoveNotSupportedException unused) {
                            Files.move(file2.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING);
                        }
                        file2.delete();
                    } catch (Throwable th3) {
                        file2.delete();
                        throw th3;
                    }
                }
                return true;
            } catch (Throwable th4) {
                if (0 != 0) {
                    try {
                        ᛸᛸᲁᲀ.ᛶᛴᛵᲁ.getClass();
                        ᛸᛸᲁᲀ.ᲇᛲᛲᛳ(context, null);
                    } catch (Throwable unused2) {
                    }
                }
                throw th4;
            }
        } catch (Exception e) {
            String strConcat = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-425721998086144L).concat(str);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(strConcat, e);
            if (0 == 0) {
                return false;
            }
            try {
                ᛸᛸᲁᲀ.ᛶᛴᛵᲁ.getClass();
                ᛸᛸᲁᲀ.ᲇᛲᛲᛳ(context, null);
                return false;
            } catch (Throwable unused3) {
                return false;
            }
        }
    }

    public static String ᲈᛵᲇᛶ(String str) {
        String strSubstring;
        int i = ᛷᛶᲈᛳ.ᲀᛷᛲᲈ(str, '/', 0, 6);
        if (i >= 0) {
            int i2 = i + 1;
            strSubstring = str.substring(0, i2);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-425803602464768L);
            str = str.substring(i2);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-425872321941504L);
        } else {
            strSubstring = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-425868026974208L);
        }
        return strSubstring.concat(ᛶᛴᛵᲁ(str));
    }
}
