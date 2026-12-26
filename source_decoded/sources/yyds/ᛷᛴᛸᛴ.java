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
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛷᛴᛸᛴ {
    public static final AtomicLong ᛶᛴᛵᲁ = new AtomicLong(0);

    public static String ᛶᛴᛵᲁ(String str) {
        long jNanoTime = System.nanoTime();
        ᛶᛸᛵᛶ.ᲀᛵᛵᲁ(36);
        String string = Long.toString(jNanoTime, 36);
        String str2 = ᛷᛶᲈᛳ.ᛶᛱᲇᛶ(str, '.', "");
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
        return ᲁᛸᛵᛴ.ᲀᛵᛵᲁ(new StringBuilder(".json-saving-"), string, str2 != null ? ".".concat(str2) : ".json");
    }

    public static void ᛸᛲᛵᲁ(Object obj) {
        try {
            String str = new SimpleDateFormat("MM-dd-HH-mm-ss").format(new Date()) + '_' + ᛶᛴᛵᲁ.incrementAndGet();
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᲁᲇᲈᛷ.ᛶᲈᛸ(ᛴᲁᲀᛱ.ᛷᲈᛸᲀ("dy_data_" + str + ".json"), ᲁᲇᲇᛵ.ᛶᛴᛵᲁ().ᛴᛱᛲᛵ(obj));
        } catch (Exception e) {
            String str2 = "writeJson error " + e.getMessage();
            if (str2.length() != 0) {
                int length = str2.length();
                int i = 0;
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
            }
        }
    }

    public static String ᲈᛵᲇᛶ(String str) {
        String strSubstring;
        int i = ᛷᛶᲈᛳ.ᲀᛷᛲᲈ(str, '/', 0, 6);
        if (i >= 0) {
            int i2 = i + 1;
            strSubstring = str.substring(0, i2);
            str = str.substring(i2);
        } else {
            strSubstring = "";
        }
        return strSubstring.concat(ᛶᛴᛵᲁ(str));
    }

    public static boolean ᲇᛲᛲᛳ(Context context, String str, Object obj) {
        try {
            try {
                String str2 = ᲁᲇᲇᛵ.ᛶᛴᛵᲁ().ᛴᛱᛲᛵ(obj);
                ᛸᛸᲁᲀ r2 = ᛸᛸᲁᲀ.ᛶᛴᛵᲁ;
                r2.getClass();
                if (ᛸᛸᲁᲀ.ᛶᛴᛵᲁ(str)) {
                    String str3 = ᲈᛵᲇᛶ(str);
                    OutputStream outputStream = ᛸᛸᲁᲀ.ᲁᲈᛳᛸ(context, str3);
                    if (outputStream != null) {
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
                        throw new IllegalStateException("无法写入选择的文件夹");
                    }
                } else {
                    File file = new File(str);
                    File parentFile = file.getParentFile();
                    if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                        throw new IllegalStateException("创建目录失败: " + parentFile.getAbsolutePath());
                    }
                    File file2 = new File(parentFile, ᛶᛴᛵᲁ(file.getName()));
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
            } catch (Exception e) {
                String strConcat = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-425721998086144L).concat(str);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(strConcat, e);
                if (0 == 0) {
                    return false;
                }
                try {
                    ᛸᛸᲁᲀ.ᛶᛴᛵᲁ.getClass();
                    ᛸᛸᲁᲀ.ᲇᛲᛲᛳ(context, null);
                    return false;
                } catch (Throwable unused2) {
                    return false;
                }
            }
        } catch (Throwable th4) {
            if (0 != 0) {
                try {
                    ᛸᛸᲁᲀ.ᛶᛴᛵᲁ.getClass();
                    ᛸᛸᲁᲀ.ᲇᛲᛲᛳ(context, null);
                } catch (Throwable unused3) {
                }
            }
            throw th4;
        }
    }
}
