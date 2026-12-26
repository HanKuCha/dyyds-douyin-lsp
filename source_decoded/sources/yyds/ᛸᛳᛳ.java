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
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛳᛳ {
    public static final ᛸᛳᛳ ᛶᛴᛵᲁ = new ᛸᛳᛳ();
    public static ᛶᛸᲇᛵ ᲇᛲᛲᛳ;
    public static volatile boolean ᲈᛵᲇᛶ;

    public static void ᛴᛱᛲᛵ(Context context, File file, boolean z) {
        try {
            if (!z) {
                file.delete();
                return;
            }
            ᛸᛸᲁᲀ r4 = ᛸᛸᲁᲀ.ᛶᛴᛵᲁ;
            String absolutePath = file.getAbsolutePath();
            r4.getClass();
            ᛸᛸᲁᲀ.ᲇᛲᛲᛳ(context, absolutePath);
        } catch (Exception e) {
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("删除未完成文件失败", e);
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
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("写入下载 XMP 元数据失败", th2);
                    return;
                }
                return;
            }
            if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, "SAF 保存目录跳过 XMP 元数据", -940568317792256L) != 0) {
                int length = "SAF 保存目录跳过 XMP 元数据".length();
                int i = 0;
                while (i < length) {
                    int i2 = i + 2000;
                    if (i2 > length) {
                        i2 = length;
                    }
                    String strSubstring = "SAF 保存目录跳过 XMP 元数据".substring(i, i2);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                    i = i2;
                }
            }
        }
    }

    public static void ᛶᛴᛵᲁ(Context context, File file, File file2, boolean z) throws IOException {
        if (z) {
            ᛸᛸᲁᲀ.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(context, file.getAbsolutePath(), file2.getAbsolutePath());
            return;
        }
        try {
            Files.move(file.toPath(), file2.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (AtomicMoveNotSupportedException unused) {
            Files.move(file.toPath(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING);
        }
    }

    public static File ᛸᛲᛵᲁ(File file) {
        String strSubstring;
        String name = file.getName();
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(name)) {
            name = "download";
        }
        int i = ᛷᛶᲈᛳ.ᲀᛷᛲᲈ(name, '.', 0, 6);
        long jNanoTime = System.nanoTime();
        ᛶᛸᛵᛶ.ᲀᛵᛵᲁ(36);
        String string = Long.toString(jNanoTime, 36);
        if (i <= 0 || i >= ᛷᛶᲈᛳ.ᛶᛷᛷᛶ(name)) {
            strSubstring = "";
        } else {
            strSubstring = name.substring(i);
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
                strSubstring = "";
            }
        }
        return new File(file.getAbsoluteFile().getParentFile(), ᲁᛸᛵᛴ.ᲀᛵᛵᲁ(new StringBuilder(".download-"), string, strSubstring));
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
            return "";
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

    public static void ᲈᛵᲇᛶ(ᛸᛳᛳ r2, String str, String str2) {
        r2.getClass();
        try {
            Files.copy(new File(str).toPath(), new File(str2).toPath(), StandardCopyOption.REPLACE_EXISTING);
        } catch (Exception e) {
            String str3 = "复制文件失败: " + e.getMessage();
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str3, e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0379 A[Catch: all -> 0x0657, Exception -> 0x065c, TRY_ENTER, TRY_LEAVE, TryCatch #52 {Exception -> 0x065c, all -> 0x0657, blocks: (B:59:0x01e7, B:62:0x0201, B:64:0x0209, B:73:0x0246, B:76:0x02a8, B:79:0x02bd, B:81:0x02e6, B:105:0x0379, B:71:0x0234), top: B:407:0x01e7 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x039e A[Catch: all -> 0x03ba, Exception -> 0x03bc, TryCatch #50 {Exception -> 0x03bc, all -> 0x03ba, blocks: (B:109:0x0387, B:111:0x039e, B:112:0x03a5), top: B:412:0x0387 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x03e1 A[Catch: all -> 0x04e2, Exception -> 0x0601, TryCatch #27 {Exception -> 0x0601, blocks: (B:125:0x03d5, B:127:0x03d9, B:129:0x03e1, B:131:0x03e8, B:134:0x03ed, B:135:0x03fb, B:156:0x045a, B:158:0x046c, B:169:0x04e4), top: B:366:0x03d5 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x03e8 A[Catch: all -> 0x04e2, Exception -> 0x0601, TryCatch #27 {Exception -> 0x0601, blocks: (B:125:0x03d5, B:127:0x03d9, B:129:0x03e1, B:131:0x03e8, B:134:0x03ed, B:135:0x03fb, B:156:0x045a, B:158:0x046c, B:169:0x04e4), top: B:366:0x03d5 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:143:0x041c A[Catch: Exception -> 0x0420, TRY_LEAVE, TryCatch #39 {Exception -> 0x0420, blocks: (B:141:0x0416, B:143:0x041c), top: B:378:0x0416 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x0438 A[Catch: Exception -> 0x043f, TRY_LEAVE, TryCatch #48 {Exception -> 0x043f, blocks: (B:148:0x0434, B:150:0x0438), top: B:389:0x0434 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x0459  */
    /* JADX WARN: Code duplicated, block: B:172:0x04ee A[Catch: all -> 0x0537, Exception -> 0x0543, TRY_ENTER, TRY_LEAVE, TryCatch #51 {Exception -> 0x0543, all -> 0x0537, blocks: (B:136:0x03fe, B:172:0x04ee), top: B:410:0x03d3 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x050c A[Catch: Exception -> 0x0510, TRY_LEAVE, TryCatch #15 {Exception -> 0x0510, blocks: (B:177:0x0506, B:179:0x050c), top: B:352:0x0506 }] */
    /* JADX WARN: Code duplicated, block: B:186:0x0528 A[Catch: Exception -> 0x052f, TRY_LEAVE, TryCatch #28 {Exception -> 0x052f, blocks: (B:184:0x0524, B:186:0x0528), top: B:367:0x0524 }] */
    /* JADX WARN: Code duplicated, block: B:196:0x054f  */
    /* JADX WARN: Code duplicated, block: B:206:0x0585 A[EDGE_INSN: B:206:0x0585->B:207:0x058b BREAK  A[LOOP:0: B:122:0x03cc->B:424:0x03cc]] */
    /* JADX WARN: Code duplicated, block: B:214:0x05a8 A[Catch: Exception -> 0x05ac, TRY_LEAVE, TryCatch #35 {Exception -> 0x05ac, blocks: (B:212:0x05a2, B:214:0x05a8), top: B:374:0x05a2 }] */
    /* JADX WARN: Code duplicated, block: B:219:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:222:0x05c6 A[Catch: Exception -> 0x05cd, TRY_LEAVE, TryCatch #45 {Exception -> 0x05cd, blocks: (B:220:0x05c2, B:222:0x05c6), top: B:386:0x05c2 }] */
    /* JADX WARN: Code duplicated, block: B:261:0x063b  */
    /* JADX WARN: Code duplicated, block: B:278:0x0667 A[Catch: all -> 0x071f, TRY_LEAVE, TryCatch #55 {all -> 0x071f, blocks: (B:276:0x0663, B:278:0x0667), top: B:397:0x0663 }] */
    /* JADX WARN: Code duplicated, block: B:281:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:296:0x06f2 A[Catch: Exception -> 0x06f6, TRY_LEAVE, TryCatch #4 {Exception -> 0x06f6, blocks: (B:294:0x06ec, B:296:0x06f2), top: B:340:0x06ec }] */
    /* JADX WARN: Code duplicated, block: B:301:0x0709  */
    /* JADX WARN: Code duplicated, block: B:304:0x0710 A[Catch: Exception -> 0x0716, TRY_LEAVE, TryCatch #18 {Exception -> 0x0716, blocks: (B:302:0x070c, B:304:0x0710), top: B:356:0x070c }] */
    /* JADX WARN: Code duplicated, block: B:323:0x0755 A[Catch: Exception -> 0x0759, TRY_LEAVE, TryCatch #11 {Exception -> 0x0759, blocks: (B:321:0x074f, B:323:0x0755), top: B:346:0x074f }] */
    /* JADX WARN: Code duplicated, block: B:328:0x076c  */
    /* JADX WARN: Code duplicated, block: B:331:0x0773 A[Catch: Exception -> 0x0779, TRY_LEAVE, TryCatch #23 {Exception -> 0x0779, blocks: (B:329:0x076f, B:331:0x0773), top: B:360:0x076f }] */
    /* JADX WARN: Code duplicated, block: B:336:0x02fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:344:0x06d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:358:0x058d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:366:0x03d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:380:0x03be A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:382:0x0723 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:391:0x073a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:395:0x06c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:407:0x01e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:412:0x0387 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:420:0x04e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:421:0x04de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:422:0x03d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:423:0x046c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:429:0x03ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:432:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:433:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:436:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0201 A[Catch: all -> 0x0657, Exception -> 0x065c, TRY_ENTER, TRY_LEAVE, TryCatch #52 {Exception -> 0x065c, all -> 0x0657, blocks: (B:59:0x01e7, B:62:0x0201, B:64:0x0209, B:73:0x0246, B:76:0x02a8, B:79:0x02bd, B:81:0x02e6, B:105:0x0379, B:71:0x0234), top: B:407:0x01e7 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0228 A[Catch: Exception -> 0x022e, all -> 0x0362, TRY_LEAVE, TryCatch #31 {all -> 0x0362, blocks: (B:65:0x0224, B:67:0x0228, B:83:0x02fa), top: B:370:0x0224 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x031f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0329 A[Catch: Exception -> 0x032d, TRY_LEAVE, TryCatch #33 {Exception -> 0x032d, blocks: (B:86:0x0323, B:88:0x0329), top: B:372:0x0323 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0340  */
    /* JADX WARN: Code duplicated, block: B:96:0x0347 A[Catch: Exception -> 0x0350, TRY_LEAVE, TryCatch #44 {Exception -> 0x0350, blocks: (B:94:0x0343, B:96:0x0347), top: B:384:0x0343 }] */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01af, code lost:
    
        if (yyds.ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r3, r6, r8) == r9) goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01e3, code lost:
    
        if (yyds.ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r3, r6, r8) == r9) goto L280;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:278:0x0667, please report this as an issue */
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
    /* JADX WARN: Type inference failed for: r1v68 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r5v37, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r5v41, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v57 */
    /* JADX WARN: Type inference failed for: r5v58 */
    /* JADX WARN: Type inference failed for: r5v59 */
    /* JADX WARN: Type inference failed for: r5v60 */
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
        ᛲᛲᛷ r10;
        Object obj4;
        boolean z3;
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
                    throw new IllegalArgumentException("请先登录抖音");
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
                            throw new IllegalStateException("无法写入选择的文件夹");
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
                                if ("检测到取消请求，停止下载".length() != 0) {
                                    length = "检测到取消请求，停止下载".length();
                                    i2 = 0;
                                    while (i2 < length) {
                                        i3 = i2 + 2000;
                                        if (i3 > length) {
                                            i3 = length;
                                        }
                                        String strSubstring = "检测到取消请求，停止下载".substring(i2, i3);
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
                                String str3 = String.format(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-871715697070080L), Arrays.copyOf(new Object[]{ᛲᲈᛴᛵ.ᲇᛸᛵᛶ(i6)}, 1));
                                r12.ᲁᲈᲁᛶ = (byte) 100;
                                r12.ᛸᛳᛱᛷ = i6;
                                r12.ᛴᛱᛲᛵ = ᛲᛴᲈᛴ.ᲇᛲᛲᛳ("下载中: " + str3 + '%');
                                notificationManager.notify(1001, r12.ᲈᛵᲇᛶ());
                                j4 = jCurrentTimeMillis;
                                bArr = bArr2;
                                j3 = j6;
                            }
                        }
                        obj3 = outputStream;
                        r9 = r35;
                        obj = inputStream2;
                        r6 = r113;
                        file = file3;
                        z = false;
                        r47 = obj3;
                        r32 = r9;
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
                                    throw new IllegalArgumentException("请先登录抖音");
                                } catch (Exception e) {
                                    e = e;
                                    r48 = r11;
                                    r8 = r11;
                                    obj2 = r48;
                                    obj4 = r48;
                                    r10 = r8;
                                    r6 = r113;
                                    file = file3;
                                    z3 = false;
                                    obj8 = obj4;
                                    r14 = r10;
                                    r13 = obj2;
                                    r37 = obj8;
                                    r36 = r14;
                                    r112 = r13;
                                    if (!ᲈᛵᲇᛶ) {
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("下载异常: " + str, e);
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
                                    obj3 = r46;
                                    r9 = r7;
                                    r6 = r113;
                                    file = file3;
                                    z = false;
                                    r47 = obj3;
                                    r32 = r9;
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
                                String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-870495926358016L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str4, e2);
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
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("下载异常: " + str, e);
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
                                                throw new IllegalStateException("无法写入选择的文件夹");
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
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("下载异常: " + str, e);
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
                                                obj4 = r35;
                                                r10 = r35;
                                                obj2 = inputStream2;
                                                r6 = r113;
                                                file = file3;
                                                z3 = false;
                                                obj8 = obj4;
                                                r14 = r10;
                                                r13 = obj2;
                                                r37 = obj8;
                                                r36 = r14;
                                                r112 = r13;
                                                if (!ᲈᛵᲇᛶ) {
                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("下载异常: " + str, e);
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
                                            r9 = null;
                                            z2 = z2;
                                            th = th5;
                                            obj3 = null;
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
                                                                    if ("检测到取消请求，停止下载".length() != 0) {
                                                                        length = "检测到取消请求，停止下载".length();
                                                                        i2 = 0;
                                                                        while (i2 < length) {
                                                                            i3 = i2 + 2000;
                                                                            if (i3 > length) {
                                                                                i3 = length;
                                                                            }
                                                                            String strSubstring2 = "检测到取消请求，停止下载".substring(i2, i3);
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
                                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("关闭输入流异常", e6);
                                                                    }
                                                                    try {
                                                                        r23 = (ᛸᲈᛸᛷ) r113.ᛴᛱᛲᛵ;
                                                                        if (r23 != null) {
                                                                            r23.close();
                                                                        }
                                                                    } catch (Exception e7) {
                                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("关闭响应异常", e7);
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
                                                                        String str5 = String.format(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-871715697070080L), Arrays.copyOf(new Object[]{ᛲᲈᛴᛵ.ᲇᛸᛵᛶ(i7)}, 1));
                                                                        r12.ᲁᲈᲁᛶ = (byte) 100;
                                                                        r12.ᛸᛳᛱᛷ = i7;
                                                                        r12.ᛴᛱᛲᛵ = ᛲᛴᲈᛴ.ᲇᛲᛲᛳ("下载中: " + str5 + '%');
                                                                        notificationManager.notify(1001, r12.ᲈᛵᲇᛶ());
                                                                        j4 = jCurrentTimeMillis;
                                                                        bArr = bArr3;
                                                                        j3 = j7;
                                                                    }
                                                                }
                                                            } catch (Exception e9) {
                                                                e = e9;
                                                                obj4 = outputStream;
                                                                r10 = r35;
                                                                obj2 = inputStream2;
                                                                r6 = r113;
                                                                file = file3;
                                                                z3 = false;
                                                                obj8 = obj4;
                                                                r14 = r10;
                                                                r13 = obj2;
                                                                r37 = obj8;
                                                                r36 = r14;
                                                                r112 = r13;
                                                                if (!ᲈᛵᲇᛶ) {
                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("下载异常: " + str, e);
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
                                                        } catch (Throwable th6) {
                                                            th = th6;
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
                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("关闭输入流异常", e10);
                                                                }
                                                                try {
                                                                    r21 = (ᛸᲈᛸᛷ) r113.ᛴᛱᛲᛵ;
                                                                    if (r21 != null) {
                                                                        r21.close();
                                                                    }
                                                                } catch (Exception e11) {
                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("关闭响应异常", e11);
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
                                                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                                                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("下载异常: " + str, e);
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
                                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                                                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("下载异常: " + str, e);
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
                                                            obj4 = r35;
                                                            r10 = r35;
                                                            obj2 = inputStream2;
                                                            r6 = r113;
                                                            file = file3;
                                                            z3 = false;
                                                            obj8 = obj4;
                                                            r14 = r10;
                                                            r13 = obj2;
                                                            r37 = obj8;
                                                            r36 = r14;
                                                            r112 = r13;
                                                            if (!ᲈᛵᲇᛶ) {
                                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("下载异常: " + str, e);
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
                                                obj3 = outputStream;
                                                r9 = r35;
                                                obj = inputStream2;
                                                r6 = r113;
                                                file = file3;
                                                z = false;
                                                r47 = obj3;
                                                r32 = r9;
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
                                    obj4 = r48;
                                    r10 = r8;
                                    r6 = r113;
                                    file = file3;
                                    z3 = false;
                                    obj8 = obj4;
                                    r14 = r10;
                                    r13 = obj2;
                                    r37 = obj8;
                                    r36 = r14;
                                    r112 = r13;
                                    if (!ᲈᛵᲇᛶ) {
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("下载异常: " + str, e);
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
                                    obj3 = r46;
                                    r9 = r7;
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
                            obj4 = r48;
                            r10 = r8;
                            r6 = r113;
                            file = file3;
                            z3 = false;
                            obj8 = obj4;
                            r14 = r10;
                            r13 = obj2;
                            r37 = obj8;
                            r36 = r14;
                            r112 = r13;
                            if (!ᲈᛵᲇᛶ) {
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("下载异常: " + str, e);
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
                            obj3 = r46;
                            r9 = r7;
                            r6 = r113;
                            file = file3;
                            z = false;
                            r47 = obj3;
                            r32 = r9;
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
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("创建目录异常", e);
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
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("创建目录异常", e);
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
                    String str6 = r44.ᲀᛵᛵᲁ;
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
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("关闭输入流异常", e25);
                            }
                        }
                        try {
                            r31 = (ᛸᲈᛸᛷ) r6.ᛴᛱᛲᛵ;
                            if (r31 != null) {
                                r31.close();
                            }
                        } catch (Exception e26) {
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("关闭响应异常", e26);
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
                        str = str6;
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
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("下载异常: " + str, e);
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
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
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
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("关闭输出流异常", e29);
                            }
                        }
                        if (r112 != 0) {
                            try {
                                r112.close();
                            } catch (Exception e30) {
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("关闭输入流异常", e30);
                            }
                        }
                        try {
                            r41 = (ᛸᲈᛸᛷ) r6.ᛴᛱᛲᛵ;
                            if (r41 != null) {
                                r41.close();
                            }
                        } catch (Exception e31) {
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("关闭响应异常", e31);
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
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("关闭输出流异常", e33);
                    }
                }
                if (r111 != 0) {
                    try {
                        r111.close();
                    } catch (Exception e34) {
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("关闭输入流异常", e34);
                    }
                }
                try {
                    r34 = (ᛸᲈᛸᛷ) r6.ᛴᛱᛲᛵ;
                    if (r34 != null) {
                        r34.close();
                    }
                } catch (Exception e35) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("关闭响应异常", e35);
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
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("注销 receiver 异常", e36);
                    throw th;
                }
            }
            z4 = r44.ᛵᛷᛶ;
            z5 = r44.ᲇᲈᛱᛵ;
            file = (File) r44.ᛶᛲᲁᲀ;
            r6 = r44.ᛷᲈᛸᲀ;
            String str7 = r44.ᲀᛵᛵᲁ;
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
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("关闭响应异常", e37);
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
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("注销 receiver 异常", e38);
                }
                return r43;
            } catch (Exception e39) {
                e = e39;
                z2 = z5;
                str = str7;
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
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("下载异常: " + str, e);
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
        String str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j5);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str8, e);
        return r43;
    }

    public static String ᲁᲈᛳᛸ(String str) {
        if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, "png", false)) {
            return "png";
        }
        if (!ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, "jpeg", false) && !ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, "jpg", false)) {
            if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, "gif", false)) {
                return "gif";
            }
            if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, "webp", false)) {
                return "webp";
            }
            if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, "heif", false)) {
                return "heif";
            }
            if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, "heic", false)) {
                return "heic";
            }
            return "jpg";
        }
        return "jpg";
    }

    public static void ᲇᛸᛵᛶ(Context context) {
        NotificationChannel notificationChannel = new NotificationChannel("download_channel", "Dyyds下载", 2);
        notificationChannel.setDescription("显示文件下载进度");
        ((NotificationManager) context.getSystemService("notification")).createNotificationChannel(notificationChannel);
    }

    public static boolean ᛲᛲᛸᲈ(File file, String str, long j) {
        try {
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                String str2 = "创建目录失败: " + parentFile.getAbsolutePath();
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
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("创建目录失败: " + parentFile.getAbsolutePath());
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
                    throw new IllegalStateException("下载文件超过大小限制");
                }
                InputStream inputStream = r4.ᲈᛵᲇᛶ();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        byte[] bArr = new byte[65536];
                        while (true) {
                            int i3 = inputStream.read(bArr);
                            if (i3 >= 0) {
                                j3 += (long) i3;
                                if (j > 0 && j3 > j) {
                                    throw new IllegalStateException("下载文件超过大小限制");
                                }
                                fileOutputStream.write(bArr, 0, i3);
                            } else {
                                fileOutputStream.close();
                                inputStream.close();
                                r12.close();
                                return true;
                            }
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
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("下载文件失败", e);
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("下载失败: " + e.getMessage());
            return false;
        } catch (Exception e) {
            file.delete();
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("下载文件失败", e);
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("下载失败: " + e.getMessage());
            return false;
        }
    }

    public static String ᛷᲈᛸᲀ(String str, String str2) {
        return str + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()) + '.' + str2;
    }

    public static boolean ᲇᛲᛲᛳ(Context context, File file, String str) {
        OutputStream fileOutputStream;
        if (!file.isFile()) {
            String str2 = "待提交文件不存在: " + file.getAbsolutePath();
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
            return false;
        }
        File file2 = new File(str);
        File file3 = ᛸᛲᛵᲁ(file2);
        ᛸᛸᲁᲀ r3 = ᛸᛸᲁᲀ.ᛶᛴᛵᲁ;
        String absolutePath = file2.getAbsolutePath();
        r3.getClass();
        boolean z = ᛸᛸᲁᲀ.ᛶᛴᛵᲁ(absolutePath);
        if (!z) {
            try {
                File parentFile = file2.getParentFile();
                if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                    throw new IllegalStateException("创建目录失败: " + parentFile.getAbsolutePath());
                }
            } catch (Exception e) {
                String str3 = ᲁᛸᛵᛴ.ᲇᛸᛵᛶ(-869426479501312L, str, -940770181255168L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str3, e);
                ᛴᛱᛲᛵ(context, file3, z);
                return false;
            }
        }
        if (z) {
            fileOutputStream = ᛸᛸᲁᲀ.ᲁᲈᛳᛸ(context, file3.getAbsolutePath());
            if (fileOutputStream == null) {
                throw new IllegalStateException("无法写入选择的文件夹");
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
}
