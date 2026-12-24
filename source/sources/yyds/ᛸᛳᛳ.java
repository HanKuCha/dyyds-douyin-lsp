package yyds;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛸᛳᛳ {
    public static final ᛸᛳᛳ ᛶᛴᛵᲁ;
    public static ᛶᛸᲇᛵ ᲇᛲᛲᛳ;
    public static volatile boolean ᲈᛵᲇᛶ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-874623389929472L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-875035706789888L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-875108721233920L);
        ᛶᛴᛵᲁ = new ᛸᛳᛳ();
    }

    public static boolean ᛲᛲᛸᲈ(File file, String str, long j) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-868576075976704L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-868614730682368L);
        try {
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-868631910551552L) + parentFile.getAbsolutePath();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                if (str2.length() != 0) {
                    int length = str2.length();
                    int i = 0;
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
                }
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-868670565257216L) + parentFile.getAbsolutePath());
                return false;
            }
            file.delete();
            ᛲᛷᛷᲈ r1 = new ᛲᛷᛷᲈ((byte) 8);
            r1.ᲁᛱᲇᛳ(str);
            ᛵᛳᛴᛳ r11 = new ᛵᛳᛴᛳ(r1);
            ᲇᲈᲀᛸ r2 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
            ᛷᛳᛱᲁ r3 = ᲇᲈᲀᛸ.ᛴᛱᛲᛵ();
            r3.getClass();
            ᛸᲈᛸᛷ r12 = new ᛸᛸᲇᛴ(r3, r11).ᛸᛲᛵᲁ();
            try {
                if (!r12.ᛵᲇᛴᲇ) {
                    r12.close();
                    return false;
                }
                ᛵᲀᛵᲈ r4 = r12.ᲁᲈᛳᛸ;
                long j2 = r4.ᲇᛲᛲᛳ();
                long j3 = 0;
                if (j > 0 && j2 > j) {
                    throw new IllegalStateException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-868709219962880L));
                }
                InputStream inputStream = r4.ᲈᛵᲇᛶ();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        byte[] bArr = new byte[65536];
                        while (true) {
                            int i3 = inputStream.read(bArr);
                            if (i3 < 0) {
                                fileOutputStream.close();
                                inputStream.close();
                                r12.close();
                                return true;
                            }
                            j3 += (long) i3;
                            if (j > 0 && j3 > j) {
                                throw new IllegalStateException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-868756464603136L));
                            }
                            fileOutputStream.write(bArr, 0, i3);
                            try {
                                throw th;
                            } catch (Throwable th) {
                                ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(inputStream, th);
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(fileOutputStream, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(r12, th5);
                    throw th6;
                }
            }
            try {
                file.delete();
            } catch (Throwable unused) {
            }
            String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-868803709243392L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str3, e);
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-868833774014464L) + e.getMessage());
            return false;
        } catch (Exception e) {
            file.delete();
            String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-868803709243392L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str4, e);
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-868833774014464L) + e.getMessage());
            return false;
        }
    }

    public static void ᛴᛱᛲᛵ(Context context, File file, boolean z) {
        try {
            if (!z) {
                file.delete();
                return;
            }
            ᛸᛸᲁᲀ r4 = ᛸᛸᲁᲀ.ᛶᛴᛵᲁ;
            String absolutePath = file.getAbsolutePath();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-868442931990528L);
            r4.getClass();
            ᛸᛸᲁᲀ.ᲇᛲᛲᛳ(context, absolutePath);
        } catch (Exception e) {
            String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-868533126303744L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, e);
        }
    }

    public static void ᛶᛲᲁᲀ(File file, ᛴᛲᲀᲈ r4, boolean z) {
        Object obj;
        if (r4 != null) {
            if (!z) {
                try {
                    ᲈᲁ.ᛶᛴᛵᲁ.getClass();
                    obj = ᲈᲁ.ᲀᛵᛵᲁ(file, r4);
                } catch (Throwable th) {
                    obj = new ᛴᲇᛴᛶ(th);
                }
                Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
                if (th2 != null) {
                    String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-867979075522560L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, th2);
                    return;
                }
                return;
            }
            String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-867897471143936L);
            if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str2, -940568317792256L) != 0) {
                int length = str2.length();
                int i = 0;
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
            }
        }
    }

    public static void ᛶᛴᛵᲁ(Context context, File file, File file2, boolean z) throws IOException {
        if (!z) {
            try {
                Files.move(file.toPath(), file2.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException unused) {
                Files.move(file.toPath(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING);
            }
        } else {
            ᛸᛸᲁᲀ r7 = ᛸᛸᲁᲀ.ᛶᛴᛵᲁ;
            String absolutePath = file.getAbsolutePath();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-868262543364096L);
            String absolutePath2 = file2.getAbsolutePath();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-868352737677312L);
            r7.ᲈᛵᲇᛶ(context, absolutePath, absolutePath2);
        }
    }

    public static String ᛷᲈᛸᲀ(String str, String str2) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-866484426903552L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-866514491674624L);
        return str + new SimpleDateFormat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-866544556445696L)).format(new Date()) + '.' + str2;
    }

    public static File ᛸᛲᛵᲁ(File file) {
        String strSubstring;
        String name = file.getName();
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(name)) {
            name = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-868043500032000L);
        }
        int i = ᛷᛶᲈᛳ.ᲀᛷᛲᲈ(name, '.', 0, 6);
        long jNanoTime = System.nanoTime();
        ᛶᛸᛵᛶ.ᲀᛵᛵᲁ(36);
        String string = Long.toString(jNanoTime, 36);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-868082154737664L);
        if (i <= 0 || i >= ᛷᛶᲈᛳ.ᛶᛷᛷᛶ(name)) {
            strSubstring = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-868211003756544L);
        } else {
            strSubstring = name.substring(i);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-868142284279808L);
            if (strSubstring.length() > 17) {
                strSubstring = null;
                break;
            }
            String str = ᛷᛶᲈᛳ.ᛶᛱᛸᛲ(1, strSubstring);
            for (int i2 = 0; i2 < str.length(); i2++) {
                if (!Character.isLetterOrDigit(str.charAt(i2))) {
                    strSubstring = null;
                    break;
                }
            }
            if (strSubstring == null) {
                strSubstring = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-868206708789248L);
            }
        }
        return new File(file.getAbsoluteFile().getParentFile(), ᲁᛸᛵᛴ.ᲀᛵᛵᲁ(new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-868215298723840L)), string, strSubstring));
    }

    public static Object ᛸᛳᛱᛷ(ᛸᛳᛳ r8, Context context, String str, String str2, ᛴᛲᲀᲈ r12, ᲀᛶᛲᲀ r13) {
        ᛶᛴᲁᲇ r4 = new ᛶᛴᲁᲇ();
        ᛵᲁᛵᲈ r5 = new ᛵᲁᛵᲈ(2, null, (byte) 5);
        r8.getClass();
        ᛳᛶᲈᲇ r9 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
        return ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(ᛷᲀᛸᛱ.ᛲᛲᛸᲈ, new ᛴᲀᛷᲀ(str, context, str2, r4, r5, r12, null), r13);
    }

    public static String ᲀᛵᛵᲁ(Integer num) {
        if (num.intValue() <= 0) {
            return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-867893176176640L);
        }
        int iIntValue = num.intValue() / 1000;
        int i = iIntValue / 60;
        int i2 = iIntValue % 60;
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i);
            sb2.append((char) 20998);
            sb.append(sb2.toString());
        }
        if (i2 > 0) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(i2);
            sb3.append((char) 31186);
            sb.append(sb3.toString());
        }
        return sb.toString();
    }

    public static String ᲁᲈᛳᛸ(String str) {
        if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872707834515456L), false)) {
            return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872725014384640L);
        }
        if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872742194253824L), false) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872763669090304L), false)) {
            return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872780848959488L);
        }
        if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872798028828672L), false)) {
            return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872815208697856L);
        }
        if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872832388567040L), false)) {
            return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872853863403520L);
        }
        if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872875338240000L), false)) {
            return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872896813076480L);
        }
        return ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872918287912960L), false) ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872939762749440L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872961237585920L);
    }

    public static boolean ᲇᛲᛲᛳ(Context context, File file, String str) {
        OutputStream fileOutputStream;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-868988392837120L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-869022752575488L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-869069997215744L);
        if (!file.isFile()) {
            String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-869112946888704L) + file.getAbsolutePath();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
            if (str2.length() != 0) {
                int length = str2.length();
                int i = 0;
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
            }
            return false;
        }
        File file2 = new File(str);
        File file3 = ᛸᛲᛵᲁ(file2);
        ᛸᛸᲁᲀ r3 = ᛸᛸᲁᲀ.ᛶᛴᛵᲁ;
        String absolutePath = file2.getAbsolutePath();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-869160191528960L);
        r3.getClass();
        boolean z = ᛸᛸᲁᲀ.ᛶᛴᛵᲁ(absolutePath);
        if (!z) {
            try {
                File parentFile = file2.getParentFile();
                if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                    throw new IllegalStateException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-869250385842176L) + parentFile.getAbsolutePath());
                }
            } catch (Exception e) {
                String str3 = ᲁᛸᛵᛴ.ᲇᛸᛵᛶ(-869426479501312L, str, -940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str3, e);
                ᛴᛱᛲᛵ(context, file3, z);
                return false;
            }
        }
        if (z) {
            String absolutePath2 = file3.getAbsolutePath();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-869289040547840L);
            fileOutputStream = ᛸᛸᲁᲀ.ᲁᲈᛳᛸ(context, absolutePath2);
            if (fileOutputStream == null) {
                throw new IllegalStateException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-869379234861056L));
            }
        } else {
            fileOutputStream = new FileOutputStream(file3);
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                ᛲᛸᛸᛲ.ᛸᛳᛱᛷ(fileInputStream, fileOutputStream, 8192);
                fileInputStream.close();
                fileOutputStream.close();
                ᛶᛴᛵᲁ(context, file3, file2, z);
                return true;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(fileInputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(fileOutputStream, th3);
                throw th4;
            }
        }
    }

    public static void ᲇᛸᛵᛶ(Context context) {
        String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-869495198978048L);
        String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-869529558716416L);
        NotificationChannel notificationChannel = new NotificationChannel(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-869568213422080L), str, 2);
        notificationChannel.setDescription(str2);
        Object systemService = context.getSystemService(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-869641227866112L));
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-869697062440960L);
        ((NotificationManager) systemService).createNotificationChannel(notificationChannel);
    }

    public static void ᲈᛵᲇᛶ(ᛸᛳᛳ r2, String str, String str2) {
        r2.getClass();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-868863838785536L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-868911083425792L);
        try {
            Files.copy(new File(str).toPath(), new File(str2).toPath(), StandardCopyOption.REPLACE_EXISTING);
        } catch (Exception e) {
            String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-868949738131456L) + e.getMessage();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str3, e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0395 A[Catch: all -> 0x06d9, Exception -> 0x06de, TRY_ENTER, TRY_LEAVE, TryCatch #51 {Exception -> 0x06de, all -> 0x06d9, blocks: (B:59:0x01f5, B:62:0x020f, B:64:0x0217, B:73:0x0254, B:76:0x02b6, B:79:0x02cb, B:81:0x02f4, B:105:0x0395, B:71:0x0242), top: B:410:0x01f5 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x03ba A[Catch: all -> 0x03dd, Exception -> 0x03df, TryCatch #52 {Exception -> 0x03df, all -> 0x03dd, blocks: (B:109:0x03a3, B:111:0x03ba, B:112:0x03c8), top: B:408:0x03a3 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x041b A[Catch: all -> 0x0541, Exception -> 0x067c, TryCatch #16 {all -> 0x0541, blocks: (B:125:0x03f8, B:127:0x03fc, B:129:0x041b, B:131:0x0422, B:134:0x0427, B:135:0x043d, B:156:0x04aa, B:158:0x04bc), top: B:356:0x03f8 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x0422 A[Catch: all -> 0x0541, Exception -> 0x067c, TryCatch #16 {all -> 0x0541, blocks: (B:125:0x03f8, B:127:0x03fc, B:129:0x041b, B:131:0x0422, B:134:0x0427, B:135:0x043d, B:156:0x04aa, B:158:0x04bc), top: B:356:0x03f8 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0426  */
    /* JADX WARN: Code duplicated, block: B:143:0x0465 A[Catch: Exception -> 0x0469, TRY_LEAVE, TryCatch #4 {Exception -> 0x0469, blocks: (B:141:0x045f, B:143:0x0465), top: B:338:0x045f }] */
    /* JADX WARN: Code duplicated, block: B:150:0x0488 A[Catch: Exception -> 0x048f, TRY_LEAVE, TryCatch #15 {Exception -> 0x048f, blocks: (B:148:0x0484, B:150:0x0488), top: B:354:0x0484 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:172:0x054d A[Catch: all -> 0x05a4, Exception -> 0x05b0, TRY_ENTER, TRY_LEAVE, TryCatch #54 {Exception -> 0x05b0, all -> 0x05a4, blocks: (B:136:0x0440, B:172:0x054d), top: B:404:0x03f6 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x0572 A[Catch: Exception -> 0x0576, TRY_LEAVE, TryCatch #6 {Exception -> 0x0576, blocks: (B:177:0x056c, B:179:0x0572), top: B:340:0x056c }] */
    /* JADX WARN: Code duplicated, block: B:186:0x0595 A[Catch: Exception -> 0x059c, TRY_LEAVE, TryCatch #38 {Exception -> 0x059c, blocks: (B:184:0x0591, B:186:0x0595), top: B:378:0x0591 }] */
    /* JADX WARN: Code duplicated, block: B:196:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:206:0x05f2 A[EDGE_INSN: B:206:0x05f2->B:207:0x05f8 BREAK  A[LOOP:0: B:122:0x03ef->B:424:0x03ef]] */
    /* JADX WARN: Code duplicated, block: B:214:0x061c A[Catch: Exception -> 0x0620, TRY_LEAVE, TryCatch #37 {Exception -> 0x0620, blocks: (B:212:0x0616, B:214:0x061c), top: B:376:0x0616 }] */
    /* JADX WARN: Code duplicated, block: B:219:0x063a  */
    /* JADX WARN: Code duplicated, block: B:222:0x0641 A[Catch: Exception -> 0x0648, TRY_LEAVE, TryCatch #52 {Exception -> 0x0648, blocks: (B:220:0x063d, B:222:0x0641), top: B:391:0x063d }] */
    /* JADX WARN: Code duplicated, block: B:261:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:278:0x06e9 A[Catch: all -> 0x07bd, TRY_LEAVE, TryCatch #12 {all -> 0x07bd, blocks: (B:276:0x06e5, B:278:0x06e9), top: B:348:0x06e5 }] */
    /* JADX WARN: Code duplicated, block: B:281:0x0735  */
    /* JADX WARN: Code duplicated, block: B:296:0x0789 A[Catch: Exception -> 0x078d, TRY_LEAVE, TryCatch #18 {Exception -> 0x078d, blocks: (B:294:0x0783, B:296:0x0789), top: B:358:0x0783 }] */
    /* JADX WARN: Code duplicated, block: B:301:0x07a7  */
    /* JADX WARN: Code duplicated, block: B:304:0x07ae A[Catch: Exception -> 0x07b4, TRY_LEAVE, TryCatch #36 {Exception -> 0x07b4, blocks: (B:302:0x07aa, B:304:0x07ae), top: B:374:0x07aa }] */
    /* JADX WARN: Code duplicated, block: B:323:0x0801 A[Catch: Exception -> 0x0805, TRY_LEAVE, TryCatch #28 {Exception -> 0x0805, blocks: (B:321:0x07fb, B:323:0x0801), top: B:368:0x07fb }] */
    /* JADX WARN: Code duplicated, block: B:328:0x081f  */
    /* JADX WARN: Code duplicated, block: B:331:0x0826 A[Catch: Exception -> 0x082c, TRY_LEAVE, TryCatch #33 {Exception -> 0x082c, blocks: (B:329:0x0822, B:331:0x0826), top: B:372:0x0822 }] */
    /* JADX WARN: Code duplicated, block: B:336:0x0767 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:350:0x07df A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:356:0x03f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:0x0308 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:362:0x03e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:364:0x05fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:382:0x0749 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:395:0x07c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:408:0x03a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:410:0x01f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:420:0x0543 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:421:0x053d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:422:0x03fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:423:0x04bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:429:0x0427 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:432:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:433:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:436:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x020f A[Catch: all -> 0x06d9, Exception -> 0x06de, TRY_ENTER, TRY_LEAVE, TryCatch #51 {Exception -> 0x06de, all -> 0x06d9, blocks: (B:59:0x01f5, B:62:0x020f, B:64:0x0217, B:73:0x0254, B:76:0x02b6, B:79:0x02cb, B:81:0x02f4, B:105:0x0395, B:71:0x0242), top: B:410:0x01f5 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0236 A[Catch: Exception -> 0x023c, all -> 0x037e, TRY_LEAVE, TryCatch #40 {all -> 0x037e, blocks: (B:65:0x0232, B:67:0x0236, B:83:0x0308), top: B:380:0x0232 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x032d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0337 A[Catch: Exception -> 0x033b, TRY_LEAVE, TryCatch #50 {Exception -> 0x033b, blocks: (B:86:0x0331, B:88:0x0337), top: B:387:0x0331 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0355  */
    /* JADX WARN: Code duplicated, block: B:96:0x035c A[Catch: Exception -> 0x0365, TRY_LEAVE, TryCatch #11 {Exception -> 0x0365, blocks: (B:94:0x0358, B:96:0x035c), top: B:346:0x0358 }] */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01b6, code lost:
    
        if (yyds.ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r3, r6, r8) == r9) goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01f1, code lost:
    
        if (yyds.ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r3, r6, r8) == r9) goto L280;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:278:0x06e9, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v19, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r12v22, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r12v23, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v41 */
    /* JADX WARN: Type inference failed for: r1v69 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r5v38, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r5v42, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v58 */
    /* JADX WARN: Type inference failed for: r5v59 */
    /* JADX WARN: Type inference failed for: r5v60 */
    /* JADX WARN: Type inference failed for: r5v61 */
    /* JADX WARN: Type inference failed for: r5v62 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v47, types: [java.io.File, java.lang.String, yyds.ᛲᛲᛷ] */
    /* JADX WARN: Type inference failed for: r7v49, types: [yyds.ᛶᛸᲇᛵ] */
    /* JADX WARN: Type inference failed for: r7v50, types: [yyds.ᛶᛸᲇᛵ] */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v53 */
    /* JADX WARN: Type inference failed for: r7v54 */
    /* JADX WARN: Type inference failed for: r7v55 */
    /* JADX WARN: Type inference failed for: r7v57 */
    /* JADX WARN: Type inference failed for: r7v58 */
    /* JADX WARN: Type inference failed for: r7v59 */
    /* JADX WARN: Type inference failed for: r7v60 */
    /* JADX WARN: Type inference failed for: r7v61 */
    /* JADX WARN: Type inference failed for: r7v62 */
    /* JADX WARN: Type inference failed for: r7v63 */
    /* JADX WARN: Type inference failed for: r7v64 */
    /* JADX WARN: Type inference failed for: r7v65 */
    /* JADX WARN: Type inference failed for: r7v67 */
    /* JADX WARN: Type inference failed for: r7v68 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ᲁᲈᲁᛶ(Context context, String str, String str2, ᛴᛲᲀᲈ r39, ᲀᛶᛲᲀ r40) throws Throwable {
        ᛷᛴᲈᛳ r1;
        boolean z;
        long j;
        long j2;
        boolean z2;
        ᛲᛲᛷ r7;
        Throwable th;
        ᛲᛲᛷ r8;
        Object obj;
        Object obj2;
        ᛲᛲᛷ r9;
        Object obj3;
        ᛶᲀᛳᛲ r6;
        File file;
        boolean z3;
        ᛲᛲᛷ r10;
        Object obj4;
        ᛲᛲᛷ r11;
        NotificationManager notificationManager;
        Object obj5;
        InputStream inputStream;
        ᛲᛴᲈᛴ r12;
        ᛸᲈᛸᛷ r0;
        ?? r13;
        ?? r14;
        ᛶᛴᛴᲇ r2;
        ᛷᲁᛷᛷ r15;
        boolean z4;
        boolean z5;
        ᛲᛲᛷ r35;
        long j3;
        InputStream inputStream2;
        OutputStream fileOutputStream;
        OutputStream outputStream;
        byte[] bArr;
        float f;
        long j4;
        int i;
        ᛶᛸᲇᛵ r5;
        ᛶᛸᲇᛵ r16;
        ᛶᛸᲇᛵ r17;
        ᛶᛸᲇᛵ r18;
        boolean z6;
        ᛶᛸᲇᛵ r19;
        ᛶᛴᛴᲇ r20;
        ᛱᲀᛸᲈ r3;
        Context context2;
        boolean z7;
        InputStream inputStream3;
        boolean z8;
        long j5;
        ᛶᛸᲇᛵ r4;
        ᛸᲈᛸᛷ r21;
        String str3;
        ᛶᛸᲇᛵ r22;
        ᛸᲈᛸᛷ r23;
        int length;
        int i2;
        int i3;
        long jCurrentTimeMillis;
        ᛶᛸᲇᛵ r24;
        ᛶᛸᲇᛵ r25;
        ᛸᲈᛸᛷ r26;
        ᛶᛴᛴᲇ r27;
        ᛷᲁᛷᛷ r110;
        boolean z9;
        ?? r28;
        Context context3;
        Object obj6;
        boolean z10;
        ᛶᛸᲇᛵ r29;
        ᛶᛸᲇᛵ r30;
        ᛸᲈᛸᛷ r31;
        ?? r111;
        ?? r32;
        ᛶᛸᲇᛵ r33;
        ᛸᲈᛸᛷ r34;
        ?? r112;
        ?? r36;
        ?? r37;
        ᛶᛸᲇᛵ r38;
        ᛸᲈᛸᛷ r41;
        ?? r42;
        Context context4 = context;
        ᛲᛱᛴᲀ r43 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        if (r40 instanceof ᛷᛴᲈᛳ) {
            r1 = (ᛷᛴᲈᛳ) r40;
            int i4 = r1.ᲈᛶᛱᛳ;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                r1.ᲈᛶᛱᛳ = i4 - Integer.MIN_VALUE;
            } else {
                r1 = new ᛷᛴᲈᛳ(this, r40);
            }
        } else {
            r1 = new ᛷᛴᲈᛳ(this, r40);
        }
        ᛷᛴᲈᛳ r44 = r1;
        Object obj7 = r44.ᛸᛳᛶᲁ;
        ᛱᲇᛶ r45 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        int i5 = r44.ᲈᛶᛱᛳ;
        byte b = 5;
        byte b2 = 1;
        ᛲᛲᛷ r46 = null;
        obj = null;
         = 0;
        obj = null;
        ?? r47 = 0;
        Object obj8 = null;
        Object obj9 = null;
        ᛲᛲᛷ r48 = null;
        if (i5 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj7);
            z = false;
            ᲈᛵᲇᛶ = false;
            j = -940804540993536L;
            ᛶᲀᛳᛲ r113 = new ᛶᲀᛳᛲ();
            File file2 = new File(str);
            j2 = -940770181255168L;
            File file3 = ᛸᛲᛵᲁ(file2);
            ᛸᛸᲁᲀ r49 = ᛸᛸᲁᲀ.ᛶᛴᛵᲁ;
            String absolutePath = file2.getAbsolutePath();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-869993415184384L);
            r49.getClass();
            z2 = ᛸᛸᲁᲀ.ᛶᛴᛵᲁ(absolutePath);
            if (z2) {
                ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
                if (!ᛵᛸᛶᛳ.ᲁᛱᲇᛳ().equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-832700214153216L))) {
                    z2 = z2;
                    str = str;
                    r11 = null;
                    throw new IllegalArgumentException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-870113674268672L));
                }
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context4);
                ᲇᛸᛵᛶ(context4);
                Object systemService = context4.getSystemService(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-870143739039744L));
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-870199573614592L);
                notificationManager = (NotificationManager) systemService;
                r24 = ᲇᛲᛲᛳ;
                if (r24 != null) {
                    context4.unregisterReceiver(r24);
                    ᲇᛲᛲᛳ = null;
                }
                ᲇᛲᛲᛳ = new ᛶᛸᲇᛵ(notificationManager, b2);
                context4.registerReceiver(ᲇᛲᛲᛳ, new IntentFilter(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-870564645834752L)), 4);
                Intent intent = new Intent(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-870775099232256L));
                intent.setPackage(context4.getPackageName());
                PendingIntent broadcast = PendingIntent.getBroadcast(context4, 0, intent, 201326592);
                r12 = new ᛲᛴᲈᛴ(context4, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-870985552629760L));
                r12.ᲇᛸᛵᛶ();
                r12.ᛸᛲᛵᲁ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-871058567073792L));
                r12.ᛴᛱᛲᛵ = ᛲᛴᲈᛴ.ᲇᛲᛲᛳ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-871075746942976L));
                r12.ᛲᛲᛸᲈ = -1;
                r12.ᲁᲈᛳᛸ.flags |= 2;
                r12.ᲁᲈᲁᛶ = (byte) 100;
                r12.ᛸᛳᛱᛷ = 0;
                r12.ᛶᛴᛵᲁ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-871110106681344L), broadcast);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-871131581517824L);
                notificationManager.notify(1001, r12.ᲈᛵᲇᛶ());
                ᛲᛷᛷᲈ r50 = new ᛲᛷᛷᲈ((byte) 8);
                r50.ᲁᛱᲇᛳ(str2);
                ᛵᛳᛴᛳ r114 = new ᛵᛳᛴᛳ(r50);
                ᲇᲈᲀᛸ r51 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                r0 = ᲇᲈᲀᛸ.ᛴᛱᛲᛵ().ᛶᛴᛵᲁ(r114).ᛸᛲᛵᲁ();
                r113.ᛴᛱᛲᛵ = r0;
                if (r0.ᛵᲇᛴᲇ) {
                    ᛵᲀᛵᲈ r52 = r0.ᲁᲈᛳᛸ;
                    r35 = null;
                    j3 = r52.ᲇᛲᛲᛳ();
                    inputStream2 = r52.ᲈᛵᲇᛶ();
                    if (z2) {
                        ᛸᛸᲁᲀ r53 = ᛸᛸᲁᲀ.ᛶᛴᛵᲁ;
                        String absolutePath2 = file3.getAbsolutePath();
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-871359214784512L);
                        r53.getClass();
                        fileOutputStream = ᛸᛸᲁᲀ.ᲁᲈᛳᛸ(context4, absolutePath2);
                        if (fileOutputStream == null) {
                            throw new IllegalStateException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-871449409097728L));
                        }
                    } else {
                        fileOutputStream = new FileOutputStream(file3);
                    }
                    outputStream = fileOutputStream;
                    bArr = new byte[65536];
                    f = 0.0f;
                    j4 = 0;
                    while (true) {
                        i = inputStream2.read(bArr);
                        r43 = r43;
                        if (i == -1) {
                            outputStream.flush();
                            outputStream.close();
                            if (!ᲈᛵᲇᛶ) {
                                ᛶᛲᲁᲀ(file3, r39, z2);
                                ᛶᛴᛵᲁ(context4, file3, file2, z2);
                                ᛳᛶᲈᲇ r54 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                                r20 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                                r19 = null;
                                z2 = z2;
                                r3 = new ᛱᲀᛸᲈ(r12, notificationManager, context4, file2, (ᛲᛲᛷ) null);
                                r44.ᛸᛳᛱᛷ = context4;
                                str = str;
                                r44.ᲀᛵᛵᲁ = str;
                                r44.ᛷᲈᛸᲀ = r113;
                                r44.ᲁᲈᛳᛸ = inputStream2;
                                r44.ᛶᛲᲁᲀ = null;
                                r44.ᲁᛱᲇᛳ = file3;
                                r44.ᛲᛴᲁᛷ = null;
                                r44.ᲇᲈᛱᛵ = z2;
                                z6 = true;
                                r44.ᛵᛷᛶ = true;
                                r44.ᲈᛶᛱᛳ = 4;
                                if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r20, r3, r44) != r45) {
                                    context2 = context4;
                                    z7 = z2;
                                    inputStream3 = inputStream2;
                                    r6 = r113;
                                    file = file3;
                                    z8 = true;
                                    r29 = r19;
                                    break;
                                }
                            } else {
                                ᛴᛱᛲᛵ(context4, file3, z2);
                                inputStream2.close();
                                r21 = (ᛸᲈᛸᛷ) r113.ᛴᛱᛲᛵ;
                                if (r21 != null) {
                                    r21.close();
                                }
                                ᛴᛱᛲᛵ(context4, file3, z2);
                                r4 = ᲇᛲᛲᛳ;
                                if (r4 != null) {
                                    context4.unregisterReceiver(r4);
                                    ᲇᛲᛲᛳ = null;
                                }
                                return r43;
                            }
                        } else {
                            if (ᲈᛵᲇᛶ) {
                                str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-871496653737984L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                                if (str3.length() != 0) {
                                    length = str3.length();
                                    i2 = 0;
                                    while (i2 < length) {
                                        i3 = i2 + 2000;
                                        if (i3 > length) {
                                            i3 = length;
                                        }
                                        String strSubstring = str3.substring(i2, i3);
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                                        i2 = i3;
                                    }
                                }
                                outputStream.close();
                                ᛴᛱᛲᛵ(context4, file3, z2);
                                inputStream2.close();
                                r23 = (ᛸᲈᛸᛷ) r113.ᛴᛱᛲᛵ;
                                if (r23 != null) {
                                    r23.close();
                                }
                                ᛴᛱᛲᛵ(context4, file3, z2);
                                r22 = ᲇᛲᛲᛳ;
                                if (r22 != null) {
                                    context4.unregisterReceiver(r22);
                                    ᲇᛲᛲᛳ = null;
                                }
                                return r43;
                            }
                            outputStream.write(bArr, 0, i);
                            f += i;
                            jCurrentTimeMillis = System.currentTimeMillis();
                            if (jCurrentTimeMillis - j4 >= 200) {
                                int i6 = (int) ((f / j3) * 100.0f);
                                byte[] bArr2 = bArr;
                                long j6 = j3;
                                String str4 = String.format(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-871715697070080L), Arrays.copyOf(new Object[]{ᛲᲈᛴᛵ.ᲇᛸᛵᛶ(i6)}, 1));
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-871737171906560L);
                                r12.ᲁᲈᲁᛶ = (byte) 100;
                                r12.ᛸᛳᛱᛷ = i6;
                                r12.ᛴᛱᛲᛵ = ᛲᛴᲈᛴ.ᲇᛲᛲᛳ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-871788711514112L) + str4 + '%');
                                notificationManager.notify(1001, r12.ᲈᛵᲇᛶ());
                                j4 = jCurrentTimeMillis;
                                bArr = bArr2;
                                j3 = j6;
                            }
                        }
                        obj4 = outputStream;
                        r10 = r35;
                        obj = inputStream2;
                        r6 = r113;
                        file = file3;
                        z = false;
                        r47 = obj4;
                        r32 = r10;
                        r111 = obj;
                        if (r47 != 0) {
                            r47.close();
                        }
                        if (r111 != 0) {
                            r111.close();
                        }
                        r34 = (ᛸᲈᛸᛷ) r6.ᛴᛱᛲᛵ;
                        if (r34 != null) {
                            r34.close();
                        }
                        if (!z) {
                            ᛴᛱᛲᛵ(context4, file, z2);
                        }
                        r33 = ᲇᛲᛲᛳ;
                        if (r33 == null) {
                            throw th;
                        }
                        context4.unregisterReceiver(r33);
                        ᲇᛲᛲᛳ = r32;
                        throw th;
                    }
                    if (inputStream3 != null) {
                        inputStream3.close();
                    }
                    r31 = (ᛸᲈᛸᛷ) r6.ᛴᛱᛲᛵ;
                    if (r31 != null) {
                        r31.close();
                    }
                    if (!z8) {
                        ᛴᛱᛲᛵ(context2, file, z7);
                    }
                    r30 = ᲇᛲᛲᛳ;
                    if (r30 == null) {
                        return r43;
                    }
                    context2.unregisterReceiver(r30);
                    ᲇᛲᛲᛳ = r29;
                    return r43;
                }
                ᛳᛶᲈᲇ r55 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                r2 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                r15 = new ᛷᲁᛷᛷ(r113, notificationManager, null, (byte) 6);
                r44.ᛸᛳᛱᛷ = context4;
                r44.ᲀᛵᛵᲁ = str;
                r44.ᛷᲈᛸᲀ = r113;
                r44.ᲁᲈᛳᛸ = null;
                r44.ᛶᛲᲁᲀ = file3;
                r44.ᲁᛱᲇᛳ = null;
                r44.ᛲᛴᲁᛷ = null;
                r44.ᲇᲈᛱᛵ = z2;
                r44.ᛵᛷᛶ = false;
                r44.ᲈᛶᛱᛳ = 3;
                if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r2, r15, r44) != r45) {
                    z4 = false;
                    z5 = z2;
                    r6 = r113;
                    file = file3;
                    r26 = (ᛸᲈᛸᛷ) r6.ᛴᛱᛲᛵ;
                    if (r26 != null) {
                        r26.close();
                    }
                    if (!z4) {
                        ᛴᛱᛲᛵ(context4, file, z5);
                    }
                    r25 = ᲇᛲᛲᛳ;
                    if (r25 != null) {
                        context4.unregisterReceiver(r25);
                        ᲇᛲᛲᛳ = null;
                    }
                    return r43;
                }
                return r45;
            }
            try {
                File parentFile = file2.getParentFile();
                if (parentFile == null || parentFile.exists() || parentFile.mkdirs()) {
                    try {
                        try {
                            ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
                            if (!ᛵᛸᛶᛳ.ᲁᛱᲇᛳ().equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-832700214153216L))) {
                                z2 = z2;
                                str = str;
                                r11 = null;
                                try {
                                    throw new IllegalArgumentException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-870113674268672L));
                                } catch (Exception e) {
                                    e = e;
                                    r48 = r11;
                                    r8 = r11;
                                    obj2 = r48;
                                    obj3 = r48;
                                    r9 = r8;
                                    r6 = r113;
                                    file = file3;
                                    z3 = false;
                                    obj8 = obj3;
                                    r14 = r9;
                                    r13 = obj2;
                                    r37 = obj8;
                                    r36 = r14;
                                    r112 = r13;
                                    if (!ᲈᛵᲇᛶ) {
                                        String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872140898832384L) + str;
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str5, e);
                                        ᛳᛶᲈᲇ r56 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                                        r27 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                                        r110 = new ᛷᲁᛷᛷ(context4, e, r14, (byte) 7);
                                        r44.ᛸᛳᛱᛷ = context4;
                                        r44.ᲀᛵᛵᲁ = r14;
                                        r44.ᛷᲈᛸᲀ = r6;
                                        r44.ᲁᲈᛳᛸ = r13;
                                        r44.ᛶᛲᲁᲀ = obj8;
                                        r44.ᲁᛱᲇᛳ = r14;
                                        r44.ᛲᛴᲁᛷ = file;
                                        r44.ᲇᲈᛱᛵ = z2;
                                        r44.ᛵᛷᛶ = z3;
                                        r44.ᲈᛶᛱᛳ = 5;
                                        if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r27, r110, r44) != r45) {
                                            ?? r57 = r13;
                                            z9 = z3;
                                            r28 = r57;
                                            context3 = context4;
                                            obj6 = obj8;
                                            z10 = z2;
                                            r42 = r14;
                                            boolean z11 = z9;
                                            r112 = r28;
                                            z3 = z11;
                                            z2 = z10;
                                            r37 = obj6;
                                            context4 = context3;
                                            r36 = r42;
                                        }
                                        return r45;
                                    }
                                    if (r37 != 0) {
                                        r37.close();
                                    }
                                    if (r112 != 0) {
                                        r112.close();
                                    }
                                    r41 = (ᛸᲈᛸᛷ) r6.ᛴᛱᛲᛵ;
                                    if (r41 != null) {
                                        r41.close();
                                    }
                                    if (!z3) {
                                        ᛴᛱᛲᛵ(context4, file, z2);
                                    }
                                    r38 = ᲇᛲᛲᛳ;
                                    if (r38 == null) {
                                        return r43;
                                    }
                                    context4.unregisterReceiver(r38);
                                    ᲇᛲᛲᛳ = r36;
                                    return r43;
                                } catch (Throwable th2) {
                                    th = th2;
                                    th = th;
                                    r46 = r11;
                                    r7 = r11;
                                    obj = r46;
                                    obj4 = r46;
                                    r10 = r7;
                                    r6 = r113;
                                    file = file3;
                                    z = false;
                                    r47 = obj4;
                                    r32 = r10;
                                    r111 = obj;
                                    if (r47 != 0) {
                                        r47.close();
                                    }
                                    if (r111 != 0) {
                                        r111.close();
                                    }
                                    r34 = (ᛸᲈᛸᛷ) r6.ᛴᛱᛲᛵ;
                                    if (r34 != null) {
                                        r34.close();
                                    }
                                    if (!z) {
                                        ᛴᛱᛲᛵ(context4, file, z2);
                                    }
                                    r33 = ᲇᛲᛲᛳ;
                                    if (r33 == null) {
                                        throw th;
                                    }
                                    context4.unregisterReceiver(r33);
                                    ᲇᛲᛲᛳ = r32;
                                    throw th;
                                }
                            }
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context4);
                            ᲇᛸᛵᛶ(context4);
                            Object systemService2 = context4.getSystemService(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-870143739039744L));
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-870199573614592L);
                            notificationManager = (NotificationManager) systemService2;
                            try {
                                try {
                                    r24 = ᲇᛲᛲᛳ;
                                    if (r24 != null) {
                                        context4.unregisterReceiver(r24);
                                        ᲇᛲᛲᛳ = null;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    obj5 = null;
                                    inputStream = null;
                                    r6 = r113;
                                    file = file3;
                                    th = th;
                                    r47 = obj9;
                                    r32 = obj5;
                                    r111 = inputStream;
                                    if (r47 != 0) {
                                        r47.close();
                                    }
                                    if (r111 != 0) {
                                        r111.close();
                                    }
                                    r34 = (ᛸᲈᛸᛷ) r6.ᛴᛱᛲᛵ;
                                    if (r34 != null) {
                                        r34.close();
                                    }
                                    if (!z) {
                                        ᛴᛱᛲᛵ(context4, file, z2);
                                    }
                                    r33 = ᲇᛲᛲᛳ;
                                    if (r33 == null) {
                                        throw th;
                                    }
                                    context4.unregisterReceiver(r33);
                                    ᲇᛲᛲᛳ = r32;
                                    throw th;
                                }
                            } catch (Exception e2) {
                                String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-870495926358016L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str6, e2);
                            }
                            ᲇᛲᛲᛳ = new ᛶᛸᲇᛵ(notificationManager, b2);
                            context4.registerReceiver(ᲇᛲᛲᛳ, new IntentFilter(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-870564645834752L)), 4);
                            Intent intent2 = new Intent(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-870775099232256L));
                            intent2.setPackage(context4.getPackageName());
                            PendingIntent broadcast2 = PendingIntent.getBroadcast(context4, 0, intent2, 201326592);
                            r12 = new ᛲᛴᲈᛴ(context4, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-870985552629760L));
                            r12.ᲇᛸᛵᛶ();
                            r12.ᛸᛲᛵᲁ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-871058567073792L));
                            r12.ᛴᛱᛲᛵ = ᛲᛴᲈᛴ.ᲇᛲᛲᛳ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-871075746942976L));
                            r12.ᛲᛲᛸᲈ = -1;
                            r12.ᲁᲈᛳᛸ.flags |= 2;
                            r12.ᲁᲈᲁᛶ = (byte) 100;
                            r12.ᛸᛳᛱᛷ = 0;
                            r12.ᛶᛴᛵᲁ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-871110106681344L), broadcast2);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-871131581517824L);
                            notificationManager.notify(1001, r12.ᲈᛵᲇᛶ());
                            ᛲᛷᛷᲈ r58 = new ᛲᛷᛷᲈ((byte) 8);
                            r58.ᲁᛱᲇᛳ(str2);
                            ᛵᛳᛴᛳ r115 = new ᛵᛳᛴᛳ(r58);
                            ᲇᲈᲀᛸ r59 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                            r0 = ᲇᲈᲀᛸ.ᛴᛱᛲᛵ().ᛶᛴᛵᲁ(r115).ᛸᛲᛵᲁ();
                            r113.ᛴᛱᛲᛵ = r0;
                            if (r0.ᛵᲇᛴᲇ) {
                                try {
                                    ᛳᛶᲈᲇ r510 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                                    r2 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                                    r15 = new ᛷᲁᛷᛷ(r113, notificationManager, null, (byte) 6);
                                    r44.ᛸᛳᛱᛷ = context4;
                                    r44.ᲀᛵᛵᲁ = str;
                                    r44.ᛷᲈᛸᲀ = r113;
                                    r44.ᲁᲈᛳᛸ = null;
                                    r44.ᛶᛲᲁᲀ = file3;
                                    r44.ᲁᛱᲇᛳ = null;
                                    r44.ᛲᛴᲁᛷ = null;
                                    r44.ᲇᲈᛱᛵ = z2;
                                    r44.ᛵᛷᛶ = false;
                                    r44.ᲈᛶᛱᛳ = 3;
                                    if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r2, r15, r44) != r45) {
                                        z4 = false;
                                        z5 = z2;
                                        r6 = r113;
                                        file = file3;
                                        r26 = (ᛸᲈᛸᛷ) r6.ᛴᛱᛲᛵ;
                                        if (r26 != null) {
                                            r26.close();
                                        }
                                        if (!z4) {
                                            ᛴᛱᛲᛵ(context4, file, z5);
                                        }
                                        r25 = ᲇᛲᛲᛳ;
                                        if (r25 != null) {
                                            context4.unregisterReceiver(r25);
                                            ᲇᛲᛲᛳ = null;
                                        }
                                        return r43;
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    z3 = false;
                                    z2 = z2;
                                    r13 = 0;
                                    str = str;
                                    r43 = r43;
                                    r6 = r113;
                                    file = file3;
                                    r14 = 0;
                                    r37 = obj8;
                                    r36 = r14;
                                    r112 = r13;
                                    if (!ᲈᛵᲇᛶ) {
                                        String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872140898832384L) + str;
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str7, e);
                                        ᛳᛶᲈᲇ r511 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                                        r27 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                                        r110 = new ᛷᲁᛷᛷ(context4, e, r14, (byte) 7);
                                        r44.ᛸᛳᛱᛷ = context4;
                                        r44.ᲀᛵᛵᲁ = r14;
                                        r44.ᛷᲈᛸᲀ = r6;
                                        r44.ᲁᲈᛳᛸ = r13;
                                        r44.ᛶᛲᲁᲀ = obj8;
                                        r44.ᲁᛱᲇᛳ = r14;
                                        r44.ᛲᛴᲁᛷ = file;
                                        r44.ᲇᲈᛱᛵ = z2;
                                        r44.ᛵᛷᛶ = z3;
                                        r44.ᲈᛶᛱᛳ = 5;
                                        if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r27, r110, r44) != r45) {
                                            ?? r512 = r13;
                                            z9 = z3;
                                            r28 = r512;
                                            context3 = context4;
                                            obj6 = obj8;
                                            z10 = z2;
                                            r42 = r14;
                                            boolean z12 = z9;
                                            r112 = r28;
                                            z3 = z12;
                                            z2 = z10;
                                            r37 = obj6;
                                            context4 = context3;
                                            r36 = r42;
                                        }
                                    }
                                    if (r37 != 0) {
                                        r37.close();
                                    }
                                    if (r112 != 0) {
                                        r112.close();
                                    }
                                    r41 = (ᛸᲈᛸᛷ) r6.ᛴᛱᛲᛵ;
                                    if (r41 != null) {
                                        r41.close();
                                    }
                                    if (!z3) {
                                        ᛴᛱᛲᛵ(context4, file, z2);
                                    }
                                    r38 = ᲇᛲᛲᛳ;
                                    if (r38 == null) {
                                        return r43;
                                    }
                                    context4.unregisterReceiver(r38);
                                    ᲇᛲᛲᛳ = r36;
                                    return r43;
                                }
                            } else {
                                ᛵᲀᛵᲈ r513 = r0.ᲁᲈᛳᛸ;
                                r35 = null;
                                try {
                                    j3 = r513.ᲇᛲᛲᛳ();
                                    inputStream2 = r513.ᲈᛵᲇᛶ();
                                    if (z2) {
                                        try {
                                            ᛸᛸᲁᲀ r514 = ᛸᛸᲁᲀ.ᛶᛴᛵᲁ;
                                            String absolutePath3 = file3.getAbsolutePath();
                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-871359214784512L);
                                            r514.getClass();
                                            fileOutputStream = ᛸᛸᲁᲀ.ᲁᲈᛳᛸ(context4, absolutePath3);
                                            if (fileOutputStream == null) {
                                                throw new IllegalStateException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-871449409097728L));
                                            }
                                        } catch (Exception e4) {
                                            e = e4;
                                            obj8 = null;
                                            z3 = false;
                                            z2 = z2;
                                            r43 = r43;
                                            r6 = r113;
                                            file = file3;
                                            r14 = 0;
                                            str = str;
                                            r13 = inputStream2;
                                            r37 = obj8;
                                            r36 = r14;
                                            r112 = r13;
                                            if (!ᲈᛵᲇᛶ) {
                                                String str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872140898832384L) + str;
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str8, e);
                                                ᛳᛶᲈᲇ r515 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                                                r27 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                                                r110 = new ᛷᲁᛷᛷ(context4, e, r14, (byte) 7);
                                                r44.ᛸᛳᛱᛷ = context4;
                                                r44.ᲀᛵᛵᲁ = r14;
                                                r44.ᛷᲈᛸᲀ = r6;
                                                r44.ᲁᲈᛳᛸ = r13;
                                                r44.ᛶᛲᲁᲀ = obj8;
                                                r44.ᲁᛱᲇᛳ = r14;
                                                r44.ᛲᛴᲁᛷ = file;
                                                r44.ᲇᲈᛱᛵ = z2;
                                                r44.ᛵᛷᛶ = z3;
                                                r44.ᲈᛶᛱᛳ = 5;
                                                if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r27, r110, r44) != r45) {
                                                    ?? r516 = r13;
                                                    z9 = z3;
                                                    r28 = r516;
                                                    context3 = context4;
                                                    obj6 = obj8;
                                                    z10 = z2;
                                                    r42 = r14;
                                                    boolean z13 = z9;
                                                    r112 = r28;
                                                    z3 = z13;
                                                    z2 = z10;
                                                    r37 = obj6;
                                                    context4 = context3;
                                                    r36 = r42;
                                                }
                                                return r45;
                                            }
                                            if (r37 != 0) {
                                                r37.close();
                                            }
                                            if (r112 != 0) {
                                                r112.close();
                                            }
                                            r41 = (ᛸᲈᛸᛷ) r6.ᛴᛱᛲᛵ;
                                            if (r41 != null) {
                                                r41.close();
                                            }
                                            if (!z3) {
                                                ᛴᛱᛲᛵ(context4, file, z2);
                                            }
                                            r38 = ᲇᛲᛲᛳ;
                                            if (r38 == null) {
                                                return r43;
                                            }
                                            context4.unregisterReceiver(r38);
                                            ᲇᛲᛲᛳ = r36;
                                            return r43;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            obj9 = null;
                                            obj5 = null;
                                            inputStream = inputStream2;
                                            r6 = r113;
                                            file = file3;
                                            th = th;
                                            r47 = obj9;
                                            r32 = obj5;
                                            r111 = inputStream;
                                        }
                                    } else {
                                        try {
                                            try {
                                                fileOutputStream = new FileOutputStream(file3);
                                            } catch (Exception e5) {
                                                e = e5;
                                                r43 = r43;
                                                obj3 = r35;
                                                r9 = r35;
                                                obj2 = inputStream2;
                                                r6 = r113;
                                                file = file3;
                                                z3 = false;
                                                obj8 = obj3;
                                                r14 = r9;
                                                r13 = obj2;
                                                r37 = obj8;
                                                r36 = r14;
                                                r112 = r13;
                                                if (!ᲈᛵᲇᛶ) {
                                                    String str9 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872140898832384L) + str;
                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str9, e);
                                                    ᛳᛶᲈᲇ r517 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                                                    r27 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                                                    r110 = new ᛷᲁᛷᛷ(context4, e, r14, (byte) 7);
                                                    r44.ᛸᛳᛱᛷ = context4;
                                                    r44.ᲀᛵᛵᲁ = r14;
                                                    r44.ᛷᲈᛸᲀ = r6;
                                                    r44.ᲁᲈᛳᛸ = r13;
                                                    r44.ᛶᛲᲁᲀ = obj8;
                                                    r44.ᲁᛱᲇᛳ = r14;
                                                    r44.ᛲᛴᲁᛷ = file;
                                                    r44.ᲇᲈᛱᛵ = z2;
                                                    r44.ᛵᛷᛶ = z3;
                                                    r44.ᲈᛶᛱᛳ = 5;
                                                    if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r27, r110, r44) != r45) {
                                                        ?? r518 = r13;
                                                        z9 = z3;
                                                        r28 = r518;
                                                        context3 = context4;
                                                        obj6 = obj8;
                                                        z10 = z2;
                                                        r42 = r14;
                                                        boolean z14 = z9;
                                                        r112 = r28;
                                                        z3 = z14;
                                                        z2 = z10;
                                                        r37 = obj6;
                                                        context4 = context3;
                                                        r36 = r42;
                                                    }
                                                    return r45;
                                                }
                                                if (r37 != 0) {
                                                    r37.close();
                                                }
                                                if (r112 != 0) {
                                                    r112.close();
                                                }
                                                r41 = (ᛸᲈᛸᛷ) r6.ᛴᛱᛲᛵ;
                                                if (r41 != null) {
                                                    r41.close();
                                                }
                                                if (!z3) {
                                                    ᛴᛱᛲᛵ(context4, file, z2);
                                                }
                                                r38 = ᲇᛲᛲᛳ;
                                                if (r38 == null) {
                                                    return r43;
                                                }
                                                context4.unregisterReceiver(r38);
                                                ᲇᛲᛲᛳ = r36;
                                                return r43;
                                            }
                                        } catch (Throwable th5) {
                                            r10 = null;
                                            z2 = z2;
                                            th = th5;
                                            obj4 = null;
                                            obj = inputStream2;
                                        }
                                    }
                                    outputStream = fileOutputStream;
                                    try {
                                        try {
                                            bArr = new byte[65536];
                                            f = 0.0f;
                                            j4 = 0;
                                            while (true) {
                                                i = inputStream2.read(bArr);
                                                r43 = r43;
                                                try {
                                                    if (i == -1) {
                                                        try {
                                                            try {
                                                                if (ᲈᛵᲇᛶ) {
                                                                    str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-871496653737984L);
                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                                                                    if (str3.length() != 0) {
                                                                        length = str3.length();
                                                                        i2 = 0;
                                                                        while (i2 < length) {
                                                                            i3 = i2 + 2000;
                                                                            if (i3 > length) {
                                                                                i3 = length;
                                                                            }
                                                                            String strSubstring2 = str3.substring(i2, i3);
                                                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                                                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                                                                            i2 = i3;
                                                                        }
                                                                    }
                                                                    outputStream.close();
                                                                    ᛴᛱᛲᛵ(context4, file3, z2);
                                                                    try {
                                                                        inputStream2.close();
                                                                    } catch (Exception e6) {
                                                                        String str10 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-871586848051200L);
                                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str10, e6);
                                                                    }
                                                                    try {
                                                                        r23 = (ᛸᲈᛸᛷ) r113.ᛴᛱᛲᛵ;
                                                                        if (r23 != null) {
                                                                            r23.close();
                                                                        }
                                                                    } catch (Exception e7) {
                                                                        String str11 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-871621207789568L);
                                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str11, e7);
                                                                    }
                                                                    ᛴᛱᛲᛵ(context4, file3, z2);
                                                                    try {
                                                                        r22 = ᲇᛲᛲᛳ;
                                                                        if (r22 != null) {
                                                                            context4.unregisterReceiver(r22);
                                                                            ᲇᛲᛲᛳ = null;
                                                                        }
                                                                        return r43;
                                                                    } catch (Exception e8) {
                                                                        e = e8;
                                                                        j5 = -871651272560640L;
                                                                    }
                                                                } else {
                                                                    outputStream.write(bArr, 0, i);
                                                                    f += i;
                                                                    jCurrentTimeMillis = System.currentTimeMillis();
                                                                    if (jCurrentTimeMillis - j4 >= 200) {
                                                                        int i7 = (int) ((f / j3) * 100.0f);
                                                                        byte[] bArr3 = bArr;
                                                                        long j7 = j3;
                                                                        String str12 = String.format(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-871715697070080L), Arrays.copyOf(new Object[]{ᛲᲈᛴᛵ.ᲇᛸᛵᛶ(i7)}, 1));
                                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-871737171906560L);
                                                                        r12.ᲁᲈᲁᛶ = (byte) 100;
                                                                        r12.ᛸᛳᛱᛷ = i7;
                                                                        r12.ᛴᛱᛲᛵ = ᛲᛴᲈᛴ.ᲇᛲᛲᛳ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-871788711514112L) + str12 + '%');
                                                                        notificationManager.notify(1001, r12.ᲈᛵᲇᛶ());
                                                                        j4 = jCurrentTimeMillis;
                                                                        bArr = bArr3;
                                                                        j3 = j7;
                                                                    }
                                                                }
                                                            } catch (Throwable th6) {
                                                                th = th6;
                                                            }
                                                        } catch (Exception e9) {
                                                            e = e9;
                                                            obj3 = outputStream;
                                                            r9 = r35;
                                                            obj2 = inputStream2;
                                                            r6 = r113;
                                                            file = file3;
                                                            z3 = false;
                                                            obj8 = obj3;
                                                            r14 = r9;
                                                            r13 = obj2;
                                                            r37 = obj8;
                                                            r36 = r14;
                                                            r112 = r13;
                                                            if (!ᲈᛵᲇᛶ) {
                                                                String str13 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872140898832384L) + str;
                                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str13, e);
                                                                ᛳᛶᲈᲇ r519 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                                                                r27 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                                                                r110 = new ᛷᲁᛷᛷ(context4, e, r14, (byte) 7);
                                                                r44.ᛸᛳᛱᛷ = context4;
                                                                r44.ᲀᛵᛵᲁ = r14;
                                                                r44.ᛷᲈᛸᲀ = r6;
                                                                r44.ᲁᲈᛳᛸ = r13;
                                                                r44.ᛶᛲᲁᲀ = obj8;
                                                                r44.ᲁᛱᲇᛳ = r14;
                                                                r44.ᛲᛴᲁᛷ = file;
                                                                r44.ᲇᲈᛱᛵ = z2;
                                                                r44.ᛵᛷᛶ = z3;
                                                                r44.ᲈᛶᛱᛳ = 5;
                                                                if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r27, r110, r44) != r45) {
                                                                    ?? r5110 = r13;
                                                                    z9 = z3;
                                                                    r28 = r5110;
                                                                    context3 = context4;
                                                                    obj6 = obj8;
                                                                    z10 = z2;
                                                                    r42 = r14;
                                                                    boolean z15 = z9;
                                                                    r112 = r28;
                                                                    z3 = z15;
                                                                    z2 = z10;
                                                                    r37 = obj6;
                                                                    context4 = context3;
                                                                    r36 = r42;
                                                                }
                                                                return r45;
                                                            }
                                                            if (r37 != 0) {
                                                                r37.close();
                                                            }
                                                            if (r112 != 0) {
                                                                r112.close();
                                                            }
                                                            r41 = (ᛸᲈᛸᛷ) r6.ᛴᛱᛲᛵ;
                                                            if (r41 != null) {
                                                                r41.close();
                                                            }
                                                            if (!z3) {
                                                                ᛴᛱᛲᛵ(context4, file, z2);
                                                            }
                                                            r38 = ᲇᛲᛲᛳ;
                                                            if (r38 == null) {
                                                                return r43;
                                                            }
                                                            context4.unregisterReceiver(r38);
                                                            ᲇᛲᛲᛳ = r36;
                                                            return r43;
                                                        }
                                                    } else {
                                                        outputStream.flush();
                                                        outputStream.close();
                                                        try {
                                                            if (!ᲈᛵᲇᛶ) {
                                                                ᛴᛱᛲᛵ(context4, file3, z2);
                                                                try {
                                                                    inputStream2.close();
                                                                } catch (Exception e10) {
                                                                    String str14 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-871848841056256L);
                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str14, e10);
                                                                }
                                                                try {
                                                                    r21 = (ᛸᲈᛸᛷ) r113.ᛴᛱᛲᛵ;
                                                                    if (r21 != null) {
                                                                        r21.close();
                                                                    }
                                                                } catch (Exception e11) {
                                                                    String str15 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-871883200794624L);
                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str15, e11);
                                                                }
                                                                ᛴᛱᛲᛵ(context4, file3, z2);
                                                                try {
                                                                    r4 = ᲇᛲᛲᛳ;
                                                                    if (r4 != null) {
                                                                        context4.unregisterReceiver(r4);
                                                                        ᲇᛲᛲᛳ = null;
                                                                    }
                                                                    return r43;
                                                                } catch (Exception e12) {
                                                                    e = e12;
                                                                    j5 = -871913265565696L;
                                                                }
                                                            } else {
                                                                ᛶᛲᲁᲀ(file3, r39, z2);
                                                                ᛶᛴᛵᲁ(context4, file3, file2, z2);
                                                                try {
                                                                    ᛳᛶᲈᲇ r520 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                                                                    r20 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                                                                    r19 = null;
                                                                    z2 = z2;
                                                                    try {
                                                                        try {
                                                                            r3 = new ᛱᲀᛸᲈ(r12, notificationManager, context4, file2, (ᛲᛲᛷ) null);
                                                                            r44.ᛸᛳᛱᛷ = context4;
                                                                            str = str;
                                                                            try {
                                                                                r44.ᲀᛵᛵᲁ = str;
                                                                                r44.ᛷᲈᛸᲀ = r113;
                                                                                r44.ᲁᲈᛳᛸ = inputStream2;
                                                                                r44.ᛶᛲᲁᲀ = null;
                                                                                r44.ᲁᛱᲇᛳ = file3;
                                                                                r44.ᛲᛴᲁᛷ = null;
                                                                                r44.ᲇᲈᛱᛵ = z2;
                                                                                z6 = true;
                                                                                try {
                                                                                    r44.ᛵᛷᛶ = true;
                                                                                    r44.ᲈᛶᛱᛳ = 4;
                                                                                    if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r20, r3, r44) != r45) {
                                                                                        context2 = context4;
                                                                                        z7 = z2;
                                                                                        inputStream3 = inputStream2;
                                                                                        r6 = r113;
                                                                                        file = file3;
                                                                                        z8 = true;
                                                                                        r29 = r19;
                                                                                        break;
                                                                                    }
                                                                                } catch (Exception e13) {
                                                                                    e = e13;
                                                                                    z3 = z6;
                                                                                    r17 = r19;
                                                                                    r18 = r19;
                                                                                    r6 = r113;
                                                                                    file = file3;
                                                                                    obj8 = r17;
                                                                                    r14 = r18;
                                                                                    r13 = inputStream2;
                                                                                    r37 = obj8;
                                                                                    r36 = r14;
                                                                                    r112 = r13;
                                                                                    if (!ᲈᛵᲇᛶ) {
                                                                                        String str16 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872140898832384L) + str;
                                                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                                                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str16, e);
                                                                                        ᛳᛶᲈᲇ r5111 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                                                                                        r27 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                                                                                        r110 = new ᛷᲁᛷᛷ(context4, e, r14, (byte) 7);
                                                                                        r44.ᛸᛳᛱᛷ = context4;
                                                                                        r44.ᲀᛵᛵᲁ = r14;
                                                                                        r44.ᛷᲈᛸᲀ = r6;
                                                                                        r44.ᲁᲈᛳᛸ = r13;
                                                                                        r44.ᛶᛲᲁᲀ = obj8;
                                                                                        r44.ᲁᛱᲇᛳ = r14;
                                                                                        r44.ᛲᛴᲁᛷ = file;
                                                                                        r44.ᲇᲈᛱᛵ = z2;
                                                                                        r44.ᛵᛷᛶ = z3;
                                                                                        r44.ᲈᛶᛱᛳ = 5;
                                                                                        if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r27, r110, r44) != r45) {
                                                                                            ?? r5112 = r13;
                                                                                            z9 = z3;
                                                                                            r28 = r5112;
                                                                                            context3 = context4;
                                                                                            obj6 = obj8;
                                                                                            z10 = z2;
                                                                                            r42 = r14;
                                                                                            boolean z16 = z9;
                                                                                            r112 = r28;
                                                                                            z3 = z16;
                                                                                            z2 = z10;
                                                                                            r37 = obj6;
                                                                                            context4 = context3;
                                                                                            r36 = r42;
                                                                                        }
                                                                                    }
                                                                                    if (r37 != 0) {
                                                                                        r37.close();
                                                                                    }
                                                                                    if (r112 != 0) {
                                                                                        r112.close();
                                                                                    }
                                                                                    r41 = (ᛸᲈᛸᛷ) r6.ᛴᛱᛲᛵ;
                                                                                    if (r41 != null) {
                                                                                        r41.close();
                                                                                    }
                                                                                    if (!z3) {
                                                                                        ᛴᛱᛲᛵ(context4, file, z2);
                                                                                    }
                                                                                    r38 = ᲇᛲᛲᛳ;
                                                                                    if (r38 == null) {
                                                                                        return r43;
                                                                                    }
                                                                                    context4.unregisterReceiver(r38);
                                                                                    ᲇᛲᛲᛳ = r36;
                                                                                    return r43;
                                                                                } catch (Throwable th7) {
                                                                                    th = th7;
                                                                                    th = th;
                                                                                    z = z6;
                                                                                    r5 = r19;
                                                                                    r16 = r19;
                                                                                    r6 = r113;
                                                                                    file = file3;
                                                                                    r47 = r5;
                                                                                    r32 = r16;
                                                                                    r111 = inputStream2;
                                                                                    if (r47 != 0) {
                                                                                        r47.close();
                                                                                    }
                                                                                    if (r111 != 0) {
                                                                                        r111.close();
                                                                                    }
                                                                                    r34 = (ᛸᲈᛸᛷ) r6.ᛴᛱᛲᛵ;
                                                                                    if (r34 != null) {
                                                                                        r34.close();
                                                                                    }
                                                                                    if (!z) {
                                                                                        ᛴᛱᛲᛵ(context4, file, z2);
                                                                                    }
                                                                                    r33 = ᲇᛲᛲᛳ;
                                                                                    if (r33 == null) {
                                                                                        throw th;
                                                                                    }
                                                                                    context4.unregisterReceiver(r33);
                                                                                    ᲇᛲᛲᛳ = r32;
                                                                                    throw th;
                                                                                }
                                                                            } catch (Exception e14) {
                                                                                e = e14;
                                                                                z6 = true;
                                                                                z3 = z6;
                                                                                r17 = r19;
                                                                                r18 = r19;
                                                                                r6 = r113;
                                                                                file = file3;
                                                                                obj8 = r17;
                                                                                r14 = r18;
                                                                                r13 = inputStream2;
                                                                                r37 = obj8;
                                                                                r36 = r14;
                                                                                r112 = r13;
                                                                                if (!ᲈᛵᲇᛶ) {
                                                                                    String str17 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872140898832384L) + str;
                                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                                                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str17, e);
                                                                                    ᛳᛶᲈᲇ r5113 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                                                                                    r27 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                                                                                    r110 = new ᛷᲁᛷᛷ(context4, e, r14, (byte) 7);
                                                                                    r44.ᛸᛳᛱᛷ = context4;
                                                                                    r44.ᲀᛵᛵᲁ = r14;
                                                                                    r44.ᛷᲈᛸᲀ = r6;
                                                                                    r44.ᲁᲈᛳᛸ = r13;
                                                                                    r44.ᛶᛲᲁᲀ = obj8;
                                                                                    r44.ᲁᛱᲇᛳ = r14;
                                                                                    r44.ᛲᛴᲁᛷ = file;
                                                                                    r44.ᲇᲈᛱᛵ = z2;
                                                                                    r44.ᛵᛷᛶ = z3;
                                                                                    r44.ᲈᛶᛱᛳ = 5;
                                                                                    if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r27, r110, r44) != r45) {
                                                                                        ?? r5114 = r13;
                                                                                        z9 = z3;
                                                                                        r28 = r5114;
                                                                                        context3 = context4;
                                                                                        obj6 = obj8;
                                                                                        z10 = z2;
                                                                                        r42 = r14;
                                                                                        boolean z17 = z9;
                                                                                        r112 = r28;
                                                                                        z3 = z17;
                                                                                        z2 = z10;
                                                                                        r37 = obj6;
                                                                                        context4 = context3;
                                                                                        r36 = r42;
                                                                                    }
                                                                                    return r45;
                                                                                }
                                                                                if (r37 != 0) {
                                                                                    r37.close();
                                                                                }
                                                                                if (r112 != 0) {
                                                                                    r112.close();
                                                                                }
                                                                                r41 = (ᛸᲈᛸᛷ) r6.ᛴᛱᛲᛵ;
                                                                                if (r41 != null) {
                                                                                    r41.close();
                                                                                }
                                                                                if (!z3) {
                                                                                    ᛴᛱᛲᛵ(context4, file, z2);
                                                                                }
                                                                                r38 = ᲇᛲᛲᛳ;
                                                                                if (r38 == null) {
                                                                                    return r43;
                                                                                }
                                                                                context4.unregisterReceiver(r38);
                                                                                ᲇᛲᛲᛳ = r36;
                                                                                return r43;
                                                                            }
                                                                        } catch (Exception e15) {
                                                                            e = e15;
                                                                            str = str;
                                                                        }
                                                                    } catch (Throwable th8) {
                                                                        th = th8;
                                                                        z6 = true;
                                                                    }
                                                                } catch (Exception e16) {
                                                                    e = e16;
                                                                    r19 = null;
                                                                    str = str;
                                                                    z2 = z2;
                                                                } catch (Throwable th9) {
                                                                    th = th9;
                                                                    z6 = true;
                                                                    r19 = null;
                                                                    z2 = z2;
                                                                }
                                                            }
                                                        } catch (Exception e17) {
                                                            e = e17;
                                                            obj3 = r35;
                                                            r9 = r35;
                                                            obj2 = inputStream2;
                                                            r6 = r113;
                                                            file = file3;
                                                            z3 = false;
                                                            obj8 = obj3;
                                                            r14 = r9;
                                                            r13 = obj2;
                                                            r37 = obj8;
                                                            r36 = r14;
                                                            r112 = r13;
                                                            if (!ᲈᛵᲇᛶ) {
                                                                String str18 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872140898832384L) + str;
                                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str18, e);
                                                                ᛳᛶᲈᲇ r5115 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                                                                r27 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                                                                r110 = new ᛷᲁᛷᛷ(context4, e, r14, (byte) 7);
                                                                r44.ᛸᛳᛱᛷ = context4;
                                                                r44.ᲀᛵᛵᲁ = r14;
                                                                r44.ᛷᲈᛸᲀ = r6;
                                                                r44.ᲁᲈᛳᛸ = r13;
                                                                r44.ᛶᛲᲁᲀ = obj8;
                                                                r44.ᲁᛱᲇᛳ = r14;
                                                                r44.ᛲᛴᲁᛷ = file;
                                                                r44.ᲇᲈᛱᛵ = z2;
                                                                r44.ᛵᛷᛶ = z3;
                                                                r44.ᲈᛶᛱᛳ = 5;
                                                                if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r27, r110, r44) != r45) {
                                                                    ?? r5116 = r13;
                                                                    z9 = z3;
                                                                    r28 = r5116;
                                                                    context3 = context4;
                                                                    obj6 = obj8;
                                                                    z10 = z2;
                                                                    r42 = r14;
                                                                    boolean z18 = z9;
                                                                    r112 = r28;
                                                                    z3 = z18;
                                                                    z2 = z10;
                                                                    r37 = obj6;
                                                                    context4 = context3;
                                                                    r36 = r42;
                                                                }
                                                            }
                                                            if (r37 != 0) {
                                                                r37.close();
                                                            }
                                                            if (r112 != 0) {
                                                                r112.close();
                                                            }
                                                            r41 = (ᛸᲈᛸᛷ) r6.ᛴᛱᛲᛵ;
                                                            if (r41 != null) {
                                                                r41.close();
                                                            }
                                                            if (!z3) {
                                                                ᛴᛱᛲᛵ(context4, file, z2);
                                                            }
                                                            r38 = ᲇᛲᛲᛳ;
                                                            if (r38 == null) {
                                                                return r43;
                                                            }
                                                            context4.unregisterReceiver(r38);
                                                            ᲇᛲᛲᛳ = r36;
                                                            return r43;
                                                        }
                                                    }
                                                } catch (Exception e18) {
                                                    e = e18;
                                                    z3 = false;
                                                    r17 = null;
                                                    r18 = null;
                                                    str = str;
                                                    z2 = z2;
                                                } catch (Throwable th10) {
                                                    z = false;
                                                    r5 = null;
                                                    r16 = null;
                                                    th = th10;
                                                    z2 = z2;
                                                }
                                                obj4 = outputStream;
                                                r10 = r35;
                                                obj = inputStream2;
                                                r6 = r113;
                                                file = file3;
                                                z = false;
                                                r47 = obj4;
                                                r32 = r10;
                                                r111 = obj;
                                                if (r47 != 0) {
                                                    r47.close();
                                                }
                                                if (r111 != 0) {
                                                    r111.close();
                                                }
                                                r34 = (ᛸᲈᛸᛷ) r6.ᛴᛱᛲᛵ;
                                                if (r34 != null) {
                                                    r34.close();
                                                }
                                                if (!z) {
                                                    ᛴᛱᛲᛵ(context4, file, z2);
                                                }
                                                r33 = ᲇᛲᛲᛳ;
                                                if (r33 == null) {
                                                    throw th;
                                                }
                                                context4.unregisterReceiver(r33);
                                                ᲇᛲᛲᛳ = r32;
                                                throw th;
                                            }
                                            if (inputStream3 != null) {
                                                inputStream3.close();
                                            }
                                            r31 = (ᛸᲈᛸᛷ) r6.ᛴᛱᛲᛵ;
                                            if (r31 != null) {
                                                r31.close();
                                            }
                                            if (!z8) {
                                                ᛴᛱᛲᛵ(context2, file, z7);
                                            }
                                            r30 = ᲇᛲᛲᛳ;
                                            if (r30 == null) {
                                                return r43;
                                            }
                                            context2.unregisterReceiver(r30);
                                            ᲇᛲᛲᛳ = r29;
                                            return r43;
                                        } catch (Exception e19) {
                                            e = e19;
                                            r43 = r43;
                                        }
                                    } catch (Throwable th11) {
                                        th = th11;
                                    }
                                } catch (Exception e20) {
                                    e = e20;
                                    str = str;
                                    z2 = z2;
                                    r11 = null;
                                    r48 = r11;
                                    r8 = r11;
                                    obj2 = r48;
                                    obj3 = r48;
                                    r9 = r8;
                                    r6 = r113;
                                    file = file3;
                                    z3 = false;
                                    obj8 = obj3;
                                    r14 = r9;
                                    r13 = obj2;
                                    r37 = obj8;
                                    r36 = r14;
                                    r112 = r13;
                                    if (!ᲈᛵᲇᛶ) {
                                        String str19 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872140898832384L) + str;
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str19, e);
                                        ᛳᛶᲈᲇ r5117 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                                        r27 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                                        r110 = new ᛷᲁᛷᛷ(context4, e, r14, (byte) 7);
                                        r44.ᛸᛳᛱᛷ = context4;
                                        r44.ᲀᛵᛵᲁ = r14;
                                        r44.ᛷᲈᛸᲀ = r6;
                                        r44.ᲁᲈᛳᛸ = r13;
                                        r44.ᛶᛲᲁᲀ = obj8;
                                        r44.ᲁᛱᲇᛳ = r14;
                                        r44.ᛲᛴᲁᛷ = file;
                                        r44.ᲇᲈᛱᛵ = z2;
                                        r44.ᛵᛷᛶ = z3;
                                        r44.ᲈᛶᛱᛳ = 5;
                                        if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r27, r110, r44) != r45) {
                                            ?? r5118 = r13;
                                            z9 = z3;
                                            r28 = r5118;
                                            context3 = context4;
                                            obj6 = obj8;
                                            z10 = z2;
                                            r42 = r14;
                                            boolean z19 = z9;
                                            r112 = r28;
                                            z3 = z19;
                                            z2 = z10;
                                            r37 = obj6;
                                            context4 = context3;
                                            r36 = r42;
                                        }
                                        return r45;
                                    }
                                    if (r37 != 0) {
                                        r37.close();
                                    }
                                    if (r112 != 0) {
                                        r112.close();
                                    }
                                    r41 = (ᛸᲈᛸᛷ) r6.ᛴᛱᛲᛵ;
                                    if (r41 != null) {
                                        r41.close();
                                    }
                                    if (!z3) {
                                        ᛴᛱᛲᛵ(context4, file, z2);
                                    }
                                    r38 = ᲇᛲᛲᛳ;
                                    if (r38 == null) {
                                        return r43;
                                    }
                                    context4.unregisterReceiver(r38);
                                    ᲇᛲᛲᛳ = r36;
                                    return r43;
                                } catch (Throwable th12) {
                                    th = th12;
                                    r11 = null;
                                    z2 = z2;
                                    th = th;
                                    r46 = r11;
                                    r7 = r11;
                                    obj = r46;
                                    obj4 = r46;
                                    r10 = r7;
                                }
                            }
                        } catch (Exception e21) {
                            e = e21;
                            z2 = z2;
                            str = str;
                            r11 = null;
                            r48 = r11;
                            r8 = r11;
                            obj2 = r48;
                            obj3 = r48;
                            r9 = r8;
                            r6 = r113;
                            file = file3;
                            z3 = false;
                            obj8 = obj3;
                            r14 = r9;
                            r13 = obj2;
                            r37 = obj8;
                            r36 = r14;
                            r112 = r13;
                            if (!ᲈᛵᲇᛶ) {
                                String str110 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872140898832384L) + str;
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str110, e);
                                ᛳᛶᲈᲇ r5119 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                                r27 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                                r110 = new ᛷᲁᛷᛷ(context4, e, r14, (byte) 7);
                                r44.ᛸᛳᛱᛷ = context4;
                                r44.ᲀᛵᛵᲁ = r14;
                                r44.ᛷᲈᛸᲀ = r6;
                                r44.ᲁᲈᛳᛸ = r13;
                                r44.ᛶᛲᲁᲀ = obj8;
                                r44.ᲁᛱᲇᛳ = r14;
                                r44.ᛲᛴᲁᛷ = file;
                                r44.ᲇᲈᛱᛵ = z2;
                                r44.ᛵᛷᛶ = z3;
                                r44.ᲈᛶᛱᛳ = 5;
                                if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r27, r110, r44) != r45) {
                                    ?? r51110 = r13;
                                    z9 = z3;
                                    r28 = r51110;
                                    context3 = context4;
                                    obj6 = obj8;
                                    z10 = z2;
                                    r42 = r14;
                                    boolean z110 = z9;
                                    r112 = r28;
                                    z3 = z110;
                                    z2 = z10;
                                    r37 = obj6;
                                    context4 = context3;
                                    r36 = r42;
                                }
                                return r45;
                            }
                            if (r37 != 0) {
                                r37.close();
                            }
                            if (r112 != 0) {
                                r112.close();
                            }
                            r41 = (ᛸᲈᛸᛷ) r6.ᛴᛱᛲᛵ;
                            if (r41 != null) {
                                r41.close();
                            }
                            if (!z3) {
                                ᛴᛱᛲᛵ(context4, file, z2);
                            }
                            r38 = ᲇᛲᛲᛳ;
                            if (r38 == null) {
                                return r43;
                            }
                            context4.unregisterReceiver(r38);
                            ᲇᛲᛲᛳ = r36;
                            return r43;
                        } catch (Throwable th13) {
                            th = th13;
                            z2 = z2;
                            r11 = null;
                            th = th;
                            r46 = r11;
                            r7 = r11;
                            obj = r46;
                            obj4 = r46;
                            r10 = r7;
                            r6 = r113;
                            file = file3;
                            z = false;
                            r47 = obj4;
                            r32 = r10;
                            r111 = obj;
                            if (r47 != 0) {
                                r47.close();
                            }
                            if (r111 != 0) {
                                r111.close();
                            }
                            r34 = (ᛸᲈᛸᛷ) r6.ᛴᛱᛲᛵ;
                            if (r34 != null) {
                                r34.close();
                            }
                            if (!z) {
                                ᛴᛱᛲᛵ(context4, file, z2);
                            }
                            r33 = ᲇᛲᛲᛳ;
                            if (r33 == null) {
                                throw th;
                            }
                            context4.unregisterReceiver(r33);
                            ᲇᛲᛲᛳ = r32;
                            throw th;
                        }
                    } catch (Exception e22) {
                        e = e22;
                        z2 = z2;
                        str = str;
                        r43 = r43;
                        r8 = null;
                    } catch (Throwable th14) {
                        z2 = z2;
                        r7 = null;
                        th = th14;
                    }
                } else {
                    ᛳᛶᲈᲇ r60 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    ᛶᛴᛴᲇ r61 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                    ᛷᲁᲇᛱ r62 = new ᛷᲁᲇᛱ(parentFile, r46, b);
                    r44.ᛸᛳᛱᛷ = null;
                    r44.ᲀᛵᛵᲁ = null;
                    r44.ᛷᲈᛸᲀ = null;
                    r44.ᲁᲈᛳᛸ = null;
                    r44.ᛶᛲᲁᲀ = null;
                    r44.ᲁᛱᲇᛳ = null;
                    r44.ᲇᲈᛱᛵ = z2;
                    r44.ᛵᛷᛶ = false;
                    r44.ᲈᛶᛱᛳ = 1;
                }
            } catch (Exception e23) {
                e = e23;
                String str20 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-870083609497600L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str20, e);
                ᛳᛶᲈᲇ r63 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                ᛶᛴᛴᲇ r64 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                ᲁᛸᛸᲁ r65 = new ᲁᛸᛸᲁ(e, r46, b2);
                r44.ᛸᛳᛱᛷ = null;
                r44.ᲀᛵᛵᲁ = null;
                r44.ᛷᲈᛸᲀ = null;
                r44.ᲁᲈᛳᛸ = null;
                r44.ᛶᛲᲁᲀ = null;
                r44.ᲁᛱᲇᛳ = null;
                r44.ᲇᲈᛱᛵ = z2;
                r44.ᛵᛷᛶ = z;
                r44.ᲈᛶᛱᛳ = 2;
            }
            return r45;
        }
        if (i5 == 1) {
            z = r44.ᛵᛷᛶ;
            z2 = r44.ᲇᲈᛱᛵ;
            try {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj7);
                return r43;
            } catch (Exception e24) {
                e = e24;
                j = -940804540993536L;
                j2 = -940770181255168L;
                String str21 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-870083609497600L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str21, e);
                ᛳᛶᲈᲇ r66 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                ᛶᛴᛴᲇ r67 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                ᲁᛸᛸᲁ r68 = new ᲁᛸᛸᲁ(e, r46, b2);
                r44.ᛸᛳᛱᛷ = null;
                r44.ᲀᛵᛵᲁ = null;
                r44.ᛷᲈᛸᲀ = null;
                r44.ᲁᲈᛳᛸ = null;
                r44.ᛶᛲᲁᲀ = null;
                r44.ᲁᛱᲇᛳ = null;
                r44.ᲇᲈᛱᛵ = z2;
                r44.ᛵᛷᛶ = z;
                r44.ᲈᛶᛱᛳ = 2;
            }
        } else {
            if (i5 == 2) {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj7);
                return r43;
            }
            if (i5 != 3) {
                if (i5 == 4) {
                    z8 = r44.ᛵᛷᛶ;
                    z7 = r44.ᲇᲈᛱᛵ;
                    file = r44.ᲁᛱᲇᛳ;
                    InputStream inputStream4 = r44.ᲁᲈᛳᛸ;
                    r6 = r44.ᛷᲈᛸᲀ;
                    String str22 = r44.ᲀᛵᛵᲁ;
                    context2 = r44.ᛸᛳᛱᛷ;
                    try {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj7);
                        r43 = r43;
                        j = -940804540993536L;
                        j2 = -940770181255168L;
                        r29 = null;
                        inputStream3 = inputStream4;
                        if (inputStream3 != null) {
                            try {
                                inputStream3.close();
                            } catch (Exception e25) {
                                String str23 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872012049813504L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str23, e25);
                            }
                        }
                        try {
                            r31 = (ᛸᲈᛸᛷ) r6.ᛴᛱᛲᛵ;
                            if (r31 != null) {
                                r31.close();
                            }
                        } catch (Exception e26) {
                            String str24 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872046409551872L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str24, e26);
                        }
                        if (!z8) {
                            ᛴᛱᛲᛵ(context2, file, z7);
                        }
                        try {
                            r30 = ᲇᛲᛲᛳ;
                            if (r30 == null) {
                                return r43;
                            }
                            context2.unregisterReceiver(r30);
                            ᲇᛲᛲᛳ = r29;
                            return r43;
                        } catch (Exception e27) {
                            e = e27;
                            j5 = -872076474322944L;
                        }
                    } catch (Exception e28) {
                        e = e28;
                        z2 = z7;
                        str = str22;
                        r43 = r43;
                        z3 = z8;
                        j = -940804540993536L;
                        j2 = -940770181255168L;
                        r13 = inputStream4;
                        r14 = 0;
                        context4 = context2;
                        try {
                            r37 = obj8;
                            r36 = r14;
                            r112 = r13;
                            if (!ᲈᛵᲇᛶ) {
                                String str111 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872140898832384L) + str;
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str111, e);
                                ᛳᛶᲈᲇ r51111 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                                r27 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                                r110 = new ᛷᲁᛷᛷ(context4, e, r14, (byte) 7);
                                r44.ᛸᛳᛱᛷ = context4;
                                r44.ᲀᛵᛵᲁ = r14;
                                r44.ᛷᲈᛸᲀ = r6;
                                r44.ᲁᲈᛳᛸ = r13;
                                r44.ᛶᛲᲁᲀ = obj8;
                                r44.ᲁᛱᲇᛳ = r14;
                                r44.ᛲᛴᲁᛷ = file;
                                r44.ᲇᲈᛱᛵ = z2;
                                r44.ᛵᛷᛶ = z3;
                                r44.ᲈᛶᛱᛳ = 5;
                                if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r27, r110, r44) != r45) {
                                    ?? r51112 = r13;
                                    z9 = z3;
                                    r28 = r51112;
                                    context3 = context4;
                                    obj6 = obj8;
                                    z10 = z2;
                                    r42 = r14;
                                    boolean z111 = z9;
                                    r112 = r28;
                                    z3 = z111;
                                    z2 = z10;
                                    r37 = obj6;
                                    context4 = context3;
                                    r36 = r42;
                                }
                                return r45;
                            }
                            if (r37 != 0) {
                                r37.close();
                            }
                            if (r112 != 0) {
                                r112.close();
                            }
                            r41 = (ᛸᲈᛸᛷ) r6.ᛴᛱᛲᛵ;
                            if (r41 != null) {
                                r41.close();
                            }
                            if (!z3) {
                                ᛴᛱᛲᛵ(context4, file, z2);
                            }
                            r38 = ᲇᛲᛲᛳ;
                            if (r38 == null) {
                                return r43;
                            }
                            context4.unregisterReceiver(r38);
                            ᲇᛲᛲᛳ = r36;
                            return r43;
                        } catch (Throwable th15) {
                            th = th15;
                            z = z3;
                            r47 = obj8;
                            r32 = r14;
                            r111 = r13;
                        }
                    } catch (Throwable th16) {
                        z2 = z7;
                        r32 = 0;
                        z = z8;
                        j = -940804540993536L;
                        j2 = -940770181255168L;
                        th = th16;
                        r111 = inputStream4;
                        context4 = context2;
                    }
                } else {
                    if (i5 != 5) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872497381117952L));
                        return null;
                    }
                    z9 = r44.ᛵᛷᛶ;
                    z10 = r44.ᲇᲈᛱᛵ;
                    file = r44.ᛲᛴᲁᛷ;
                    OutputStream outputStream2 = (OutputStream) r44.ᛶᛲᲁᲀ;
                    InputStream inputStream5 = r44.ᲁᲈᛳᛸ;
                    r6 = r44.ᛷᲈᛸᲀ;
                    context3 = r44.ᛸᛳᛱᛷ;
                    try {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj7);
                        r43 = r43;
                        j = -940804540993536L;
                        j2 = -940770181255168L;
                        r42 = 0;
                        obj6 = outputStream2;
                        r28 = inputStream5;
                        boolean z112 = z9;
                        r112 = r28;
                        z3 = z112;
                        z2 = z10;
                        r37 = obj6;
                        context4 = context3;
                        r36 = r42;
                        if (r37 != 0) {
                            try {
                                r37.close();
                            } catch (Exception e29) {
                                String str25 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872170963603456L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str25, e29);
                            }
                        }
                        if (r112 != 0) {
                            try {
                                r112.close();
                            } catch (Exception e30) {
                                String str26 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872205323341824L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str26, e30);
                            }
                        }
                        try {
                            r41 = (ᛸᲈᛸᛷ) r6.ᛴᛱᛲᛵ;
                            if (r41 != null) {
                                r41.close();
                            }
                        } catch (Exception e31) {
                            String str27 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872239683080192L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str27, e31);
                        }
                        if (!z3) {
                            ᛴᛱᛲᛵ(context4, file, z2);
                        }
                        try {
                            r38 = ᲇᛲᛲᛳ;
                            if (r38 == null) {
                                return r43;
                            }
                            context4.unregisterReceiver(r38);
                            ᲇᛲᛲᛳ = r36;
                            return r43;
                        } catch (Exception e32) {
                            e = e32;
                            j5 = -872269747851264L;
                        }
                    } catch (Throwable th17) {
                        z2 = z10;
                        r32 = 0;
                        z = z9;
                        j = -940804540993536L;
                        j2 = -940770181255168L;
                        th = th17;
                        r47 = outputStream2;
                        r111 = inputStream5;
                        context4 = context3;
                    }
                }
                if (r47 != 0) {
                    try {
                        r47.close();
                    } catch (Exception e33) {
                        String str28 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872334172360704L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str28, e33);
                    }
                }
                if (r111 != 0) {
                    try {
                        r111.close();
                    } catch (Exception e34) {
                        String str29 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872368532099072L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str29, e34);
                    }
                }
                try {
                    r34 = (ᛸᲈᛸᛷ) r6.ᛴᛱᛲᛵ;
                    if (r34 != null) {
                        r34.close();
                    }
                } catch (Exception e35) {
                    String str30 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872402891837440L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str30, e35);
                }
                if (!z) {
                    ᛴᛱᛲᛵ(context4, file, z2);
                }
                try {
                    r33 = ᲇᛲᛲᛳ;
                    if (r33 == null) {
                        throw th;
                    }
                    context4.unregisterReceiver(r33);
                    ᲇᛲᛲᛳ = r32;
                    throw th;
                } catch (Exception e36) {
                    String str31 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872432956608512L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str31, e36);
                    throw th;
                }
            }
            z4 = r44.ᛵᛷᛶ;
            z5 = r44.ᲇᲈᛱᛵ;
            file = (File) r44.ᛶᛲᲁᲀ;
            r6 = r44.ᛷᲈᛸᲀ;
            String str32 = r44.ᲀᛵᛵᲁ;
            Context context5 = r44.ᛸᛳᛱᛷ;
            try {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj7);
                context4 = context5;
                j = -940804540993536L;
                j2 = -940770181255168L;
                try {
                    r26 = (ᛸᲈᛸᛷ) r6.ᛴᛱᛲᛵ;
                    if (r26 != null) {
                        r26.close();
                    }
                } catch (Exception e37) {
                    String str33 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-871264725504000L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str33, e37);
                }
                if (!z4) {
                    ᛴᛱᛲᛵ(context4, file, z5);
                }
                try {
                    r25 = ᲇᛲᛲᛳ;
                    if (r25 != null) {
                        context4.unregisterReceiver(r25);
                        ᲇᛲᛲᛳ = null;
                    }
                } catch (Exception e38) {
                    String str34 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-871294790275072L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str34, e38);
                }
                return r43;
            } catch (Exception e39) {
                e = e39;
                z2 = z5;
                str = str32;
                context4 = context5;
                r43 = r43;
                z3 = z4;
                j = -940804540993536L;
                j2 = -940770181255168L;
                r14 = 0;
                r13 = 0;
                r37 = obj8;
                r36 = r14;
                r112 = r13;
                if (!ᲈᛵᲇᛶ) {
                    String str112 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-872140898832384L) + str;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str112, e);
                    ᛳᛶᲈᲇ r51113 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    r27 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                    r110 = new ᛷᲁᛷᛷ(context4, e, r14, (byte) 7);
                    r44.ᛸᛳᛱᛷ = context4;
                    r44.ᲀᛵᛵᲁ = r14;
                    r44.ᛷᲈᛸᲀ = r6;
                    r44.ᲁᲈᛳᛸ = r13;
                    r44.ᛶᛲᲁᲀ = obj8;
                    r44.ᲁᛱᲇᛳ = r14;
                    r44.ᛲᛴᲁᛷ = file;
                    r44.ᲇᲈᛱᛵ = z2;
                    r44.ᛵᛷᛶ = z3;
                    r44.ᲈᛶᛱᛳ = 5;
                    if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r27, r110, r44) != r45) {
                        ?? r51114 = r13;
                        z9 = z3;
                        r28 = r51114;
                        context3 = context4;
                        obj6 = obj8;
                        z10 = z2;
                        r42 = r14;
                        boolean z113 = z9;
                        r112 = r28;
                        z3 = z113;
                        z2 = z10;
                        r37 = obj6;
                        context4 = context3;
                        r36 = r42;
                    }
                    return r45;
                }
                if (r37 != 0) {
                    r37.close();
                }
                if (r112 != 0) {
                    r112.close();
                }
                r41 = (ᛸᲈᛸᛷ) r6.ᛴᛱᛲᛵ;
                if (r41 != null) {
                    r41.close();
                }
                if (!z3) {
                    ᛴᛱᛲᛵ(context4, file, z2);
                }
                r38 = ᲇᛲᛲᛳ;
                if (r38 == null) {
                    return r43;
                }
                context4.unregisterReceiver(r38);
                ᲇᛲᛲᛳ = r36;
                return r43;
            } catch (Throwable th18) {
                z2 = z5;
                context4 = context5;
                r32 = 0;
                z = z4;
                j = -940804540993536L;
                j2 = -940770181255168L;
                th = th18;
                r111 = 0;
            }
        }
        String str35 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j5);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str35, e);
        return r43;
    }
}
