package yyds;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaScannerConnection;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲈᲀᛸ {
    public static final ᲇᲈᲀᛸ ᛶᛴᛵᲁ = new ᲇᲈᲀᛸ();
    public static final ᛷᲀᛲᛶ ᲈᛵᲇᛶ = new ᛷᲀᛲᛶ(new ᛸᛴᛴᲁ(18));

    public static void ᛲᛴᲁᛷ(ᛵᲀᛵᲈ r8, File file) throws IOException {
        if (r8.ᲇᛲᛲᛳ() > 134217728) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("图片文件超过 128MB");
            return;
        }
        InputStream inputStream = r8.ᲈᛵᲇᛶ();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[65536];
                long j = 0;
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i < 0) {
                        fileOutputStream.close();
                        inputStream.close();
                        return;
                    } else {
                        j += (long) i;
                        if (j > 134217728) {
                            throw new IllegalStateException("图片文件超过 128MB");
                        }
                        fileOutputStream.write(bArr, 0, i);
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
    }

    public static ᛷᛳᛱᲁ ᛴᛱᛲᛵ() {
        return (ᛷᛳᛱᲁ) ᲈᛵᲇᛶ.getValue();
    }

    public static void ᛶᛴᛵᲁ(File file, File file2) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                ᛲᛸᛸᛲ.ᛸᛳᛱᛷ(fileInputStream, fileOutputStream, 65536);
                fileOutputStream.close();
                fileInputStream.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(fileInputStream, th3);
                throw th4;
            }
        }
    }

    public static Object ᛸᛳᛱᛷ(Context context, String str, Aweme aweme, Comment comment, Integer num, ᛲᛲᛷ r16, int i) {
        Aweme aweme2 = (i & 4) != 0 ? null : aweme;
        Comment comment2 = (i & 8) != 0 ? null : comment;
        boolean z = (i & 16) != 0;
        boolean z2 = (i & 32) == 0;
        Integer num2 = (i & 64) != 0 ? null : num;
        ᛲᛱᛴᲀ r13 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        if (str == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("获取链接失败");
            return r13;
        }
        ᛳᛶᲈᲇ r14 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
        Object obj = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(ᛷᲀᛸᛱ.ᛲᛲᛸᲈ, new ᛲᛳᛸᲇ(str, aweme2, comment2, num2, context, z, z2, null), r16);
        return obj == ᛱᲇᛶ.ᛴᛱᛲᛵ ? obj : r13;
    }

    public static byte[] ᲁᲈᲁᛶ(File file) throws IOException {
        int iMin = (int) Math.min(file.length(), 262144L);
        int i = 0;
        if (iMin <= 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[iMin];
        FileInputStream fileInputStream = new FileInputStream(file);
        while (i < iMin) {
            try {
                int i2 = fileInputStream.read(bArr, i, iMin - i);
                if (i2 < 0) {
                    break;
                }
                i += i2;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(fileInputStream, th);
                    throw th2;
                }
            }
        }
        fileInputStream.close();
        return i == iMin ? bArr : Arrays.copyOf(bArr, i);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object ᛲᛲᛸᲈ(Context context, String str, Aweme aweme, Comment comment, Integer num, boolean z, ᲀᛶᛲᲀ r19) {
        ᛲᛸᛲᲁ r1;
        Object obj;
        if (r19 instanceof ᛲᛸᛲᲁ) {
            r1 = (ᛲᛸᛲᲁ) r19;
            int i = r1.ᛶᛲᲁᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r1.ᛶᛲᲁᲀ = i - Integer.MIN_VALUE;
            } else {
                r1 = new ᛲᛸᛲᲁ(this, r19);
            }
        } else {
            r1 = new ᛲᛸᛲᲁ(this, r19);
        }
        Object obj2 = r1.ᛷᲈᛸᲀ;
        int i2 = r1.ᛶᛲᲁᲀ;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj2);
            String str2 = ᛴᛳᛳᛵ.ᛲᲀᛳᛶ(str, aweme, comment, num);
            r1.ᛸᛳᛱᛷ = context;
            r1.ᲀᛵᛵᲁ = str;
            r1.ᛶᛲᲁᲀ = 1;
            Object obj3 = str2;
            if (z) {
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                obj3 = str2;
                if (ᛷᛸᛵᛴ.ᲈᛴᛱᲇ()) {
                    File file = new File(str2);
                    String parent = file.getParent();
                    if (parent == null) {
                        parent = "";
                    }
                    String str3 = parent;
                    String name = file.getName();
                    String str4 = ᛷᛶᲈᛳ.ᛶᛱᲇᛶ(file.getName(), '.', "");
                    ᛳᛶᲈᲇ r12 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    obj3 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(ᛲᲀᛷᛲ.ᛶᛴᛵᲁ, new ᛱᲀᛸᲈ(context, str3, name, str4, null, (byte) 6), r1);
                }
            }
            ᛱᲇᛶ r0 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            obj = obj3;
            if (obj3 == r0) {
                return r0;
            }
        } else {
            if (i2 != 1) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = r1.ᲀᛵᛵᲁ;
            context = r1.ᛸᛳᛱᛷ;
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj2);
            obj = obj2;
        }
        String str5 = (String) obj;
        if (str5 == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            if (Character.isLetterOrDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String str6 = ᛷᛶᲈᛳ.ᛳᛶᲇᛵ(16, sb.toString());
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6)) {
            str6 = "tmp";
        }
        File cacheDir = context.getCacheDir();
        StringBuilder sb2 = new StringBuilder("_dy_image_output_");
        long jNanoTime = System.nanoTime();
        ᛶᛸᛵᛶ.ᲀᛵᛵᲁ(36);
        sb2.append(Long.toString(jNanoTime, 36));
        sb2.append('.');
        sb2.append(str6);
        return new ᛱᛶᛳᛱ(new File(cacheDir, sb2.toString()), str5);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a9 A[Catch: all -> 0x0107, TryCatch #3 {all -> 0x0107, blocks: (B:14:0x0033, B:30:0x00a5, B:32:0x00a9, B:33:0x00b2, B:41:0x00cd, B:43:0x00d3, B:44:0x00dd, B:46:0x00ec, B:47:0x00f8, B:40:0x00c7, B:34:0x00b4, B:36:0x00ba), top: B:64:0x0033, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b2 A[Catch: all -> 0x0107, TRY_LEAVE, TryCatch #3 {all -> 0x0107, blocks: (B:14:0x0033, B:30:0x00a5, B:32:0x00a9, B:33:0x00b2, B:41:0x00cd, B:43:0x00d3, B:44:0x00dd, B:46:0x00ec, B:47:0x00f8, B:40:0x00c7, B:34:0x00b4, B:36:0x00ba), top: B:64:0x0033, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00ba A[Catch: all -> 0x00c6, TRY_LEAVE, TryCatch #1 {all -> 0x00c6, blocks: (B:34:0x00b4, B:36:0x00ba), top: B:60:0x00b4, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d3 A[Catch: all -> 0x0107, TryCatch #3 {all -> 0x0107, blocks: (B:14:0x0033, B:30:0x00a5, B:32:0x00a9, B:33:0x00b2, B:41:0x00cd, B:43:0x00d3, B:44:0x00dd, B:46:0x00ec, B:47:0x00f8, B:40:0x00c7, B:34:0x00b4, B:36:0x00ba), top: B:64:0x0033, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ec A[Catch: all -> 0x0107, TryCatch #3 {all -> 0x0107, blocks: (B:14:0x0033, B:30:0x00a5, B:32:0x00a9, B:33:0x00b2, B:41:0x00cd, B:43:0x00d3, B:44:0x00dd, B:46:0x00ec, B:47:0x00f8, B:40:0x00c7, B:34:0x00b4, B:36:0x00ba), top: B:64:0x0033, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00f8 A[Catch: all -> 0x0107, TRY_LEAVE, TryCatch #3 {all -> 0x0107, blocks: (B:14:0x0033, B:30:0x00a5, B:32:0x00a9, B:33:0x00b2, B:41:0x00cd, B:43:0x00d3, B:44:0x00dd, B:46:0x00ec, B:47:0x00f8, B:40:0x00c7, B:34:0x00b4, B:36:0x00ba), top: B:64:0x0033, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Serializable ᲁᛱᲇᛳ(Context context, String str, Aweme aweme, Comment comment, Integer num, boolean z, ᛶᲀᲇᲁ r20, ᲀᛶᛲᲀ r21) throws Throwable {
        ᛸᲈᛱᛳ r1;
        Context context2;
        Aweme aweme2;
        Comment comment2;
        boolean z2;
        ᛶᲀᲇᲁ r2;
        ᛱᛶᛳᛱ r3;
        Comment comment3;
        Aweme aweme3;
        Context context3;
        String str2;
        File file;
        Object obj;
        Throwable th;
        File file2;
        String str3;
        ᛵᲈᛲᛷ r4;
        ᛴᛲᲀᲈ r5;
        if (r21 instanceof ᛸᲈᛱᛳ) {
            r1 = (ᛸᲈᛱᛳ) r21;
            int i = r1.ᛵᛷᛶ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r1.ᛵᛷᛶ = i - Integer.MIN_VALUE;
            } else {
                r1 = new ᛸᲈᛱᛳ(this, r21);
            }
        } else {
            r1 = new ᛸᲈᛱᛳ(this, r21);
        }
        ᛸᲈᛱᛳ r9 = r1;
        Object obj2 = r9.ᛲᛴᲁᛷ;
        int i2 = r9.ᛵᛷᛶ;
        ᛱᲇᛶ r12 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj2);
            r9.ᛸᛳᛱᛷ = context;
            r9.ᲀᛵᛵᲁ = aweme;
            r9.ᛷᲈᛸᲀ = comment;
            r9.ᲁᲈᛳᛸ = (ᛸᛶᛶᛳ) r20;
            r9.ᲁᛱᲇᛳ = z;
            r9.ᛵᛷᛶ = 1;
            obj2 = ᛲᛲᛸᲈ(context, str, aweme, comment, num, z, r9);
            if (obj2 != r12) {
                context2 = context;
                aweme2 = aweme;
                comment2 = comment;
                z2 = z;
                r2 = r20;
            }
            return r12;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r3 = r9.ᛶᛲᲁᲀ;
            comment3 = r9.ᛷᲈᛸᲀ;
            aweme3 = r9.ᲀᛵᛵᲁ;
            context3 = r9.ᛸᛳᛱᛷ;
            try {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj2);
                str2 = (String) obj2;
                if (str2 != null) {
                    r4 = new ᛵᲈᛲᛷ(Boolean.FALSE, str2, null);
                } else {
                    file = r3.ᲈᛵᲇᛶ;
                    try {
                        r5 = ᲀᛷᲇᛵ.ᲈᛴᛱᲇ(aweme3, comment3);
                        if (r5 != null) {
                            ᲈᲁ.ᛶᛴᛵᲁ.getClass();
                            obj = ᲈᲁ.ᲀᛵᛵᲁ(file, r5);
                        } else {
                            obj = null;
                        }
                    } catch (Throwable th2) {
                        obj = new ᛴᲇᛴᛶ(th2);
                    }
                    th = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
                    if (th != null) {
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("写入图片 XMP 元数据失败", th);
                    }
                    ᛸᛳᛳ r0 = ᛸᛳᛳ.ᛶᛴᛵᲁ;
                    file2 = r3.ᲈᛵᲇᛶ;
                    str3 = r3.ᛶᛴᛵᲁ;
                    r0.getClass();
                    if (ᛸᛳᛳ.ᲇᛲᛲᛳ(context3, file2, str3)) {
                        r4 = new ᛵᲈᛲᛷ(Boolean.TRUE, "", r3.ᛶᛴᛵᲁ);
                    } else {
                        r4 = new ᛵᲈᛲᛷ(Boolean.FALSE, "写入文件失败", null);
                    }
                }
                try {
                    r3.ᲈᛵᲇᛶ.delete();
                } catch (Throwable unused) {
                }
                return r4;
            } catch (Throwable th3) {
                th = th3;
                try {
                    r3.ᲈᛵᲇᛶ.delete();
                } catch (Throwable unused2) {
                }
                throw th;
            }
        }
        z2 = r9.ᲁᛱᲇᛳ;
        ᛶᲀᲇᲁ r6 = (ᛶᲀᲇᲁ) r9.ᲁᲈᛳᛸ;
        comment2 = r9.ᛷᲈᛸᲀ;
        aweme2 = r9.ᲀᛵᛵᲁ;
        context2 = r9.ᛸᛳᛱᛷ;
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj2);
        r2 = r6;
        ᛱᛶᛳᛱ r7 = (ᛱᛶᛳᛱ) obj2;
        if (r7 == null) {
            return new ᛵᲈᛲᛷ(Boolean.FALSE, "已取消", null);
        }
        try {
            Object obj3 = r7.ᲈᛵᲇᛶ;
            r9.ᛸᛳᛱᛷ = context2;
            r9.ᲀᛵᛵᲁ = aweme2;
            r9.ᛷᲈᛸᲀ = comment2;
            r9.ᲁᲈᛳᛸ = null;
            r9.ᛶᛲᲁᲀ = r7;
            r9.ᲁᛱᲇᛳ = z2;
            r9.ᛵᛷᛶ = 2;
            obj2 = r2.ᛴᛱᛲᛵ(obj3, r9);
            if (obj2 != r12) {
                comment3 = comment2;
                aweme3 = aweme2;
                context3 = context2;
                r3 = r7;
                str2 = (String) obj2;
                if (str2 != null) {
                    r4 = new ᛵᲈᛲᛷ(Boolean.FALSE, str2, null);
                } else {
                    file = r3.ᲈᛵᲇᛶ;
                    r5 = ᲀᛷᲇᛵ.ᲈᛴᛱᲇ(aweme3, comment3);
                    if (r5 != null) {
                        ᲈᲁ.ᛶᛴᛵᲁ.getClass();
                        obj = ᲈᲁ.ᲀᛵᛵᲁ(file, r5);
                    } else {
                        obj = null;
                    }
                    th = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
                    if (th != null) {
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("写入图片 XMP 元数据失败", th);
                    }
                    ᛸᛳᛳ r8 = ᛸᛳᛳ.ᛶᛴᛵᲁ;
                    file2 = r3.ᲈᛵᲇᛶ;
                    str3 = r3.ᛶᛴᛵᲁ;
                    r8.getClass();
                    if (ᛸᛳᛳ.ᲇᛲᛲᛳ(context3, file2, str3)) {
                        r4 = new ᛵᲈᛲᛷ(Boolean.TRUE, "", r3.ᛶᛴᛵᲁ);
                    } else {
                        r4 = new ᛵᲈᛲᛷ(Boolean.FALSE, "写入文件失败", null);
                    }
                }
                r3.ᲈᛵᲇᛶ.delete();
                return r4;
            }
            return r12;
        } catch (Throwable th4) {
            th = th4;
            r3 = r7;
            r3.ᲈᛵᲇᛶ.delete();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:143:0x0341  */
    /* JADX WARN: Code duplicated, block: B:146:0x036c  */
    /* JADX WARN: Code duplicated, block: B:152:0x038b  */
    /* JADX WARN: Code duplicated, block: B:156:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:189:0x045d A[Catch: all -> 0x049c, TryCatch #35 {all -> 0x049c, blocks: (B:14:0x0033, B:179:0x040c, B:187:0x0442, B:189:0x045d, B:191:0x0463, B:194:0x0468, B:195:0x0476, B:17:0x003c, B:23:0x0050, B:26:0x0059, B:29:0x0062), top: B:284:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:191:0x0463 A[Catch: all -> 0x049c, TryCatch #35 {all -> 0x049c, blocks: (B:14:0x0033, B:179:0x040c, B:187:0x0442, B:189:0x045d, B:191:0x0463, B:194:0x0468, B:195:0x0476, B:17:0x003c, B:23:0x0050, B:26:0x0059, B:29:0x0062), top: B:284:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:193:0x0467  */
    /* JADX WARN: Code duplicated, block: B:254:0x04b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x0438 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:0x0339 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x02be A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x01be A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:0x0383 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x0209 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:280:0x03cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:0x0494 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:0x0468 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [yyds.ᛶᲀᛳᛲ] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v4, types: [yyds.ᛶᲀᛳᛲ] */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v7, types: [yyds.ᛶᲀᛳᛲ] */
    /* JADX WARN: Type inference failed for: r2v1, types: [yyds.ᲇᲈᲀᛸ] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r2v60 */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r2v75 */
    /* JADX WARN: Type inference failed for: r2v76 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.io.File] */
    public final Object ᲈᛵᲇᛶ(String str, Aweme aweme, Comment comment, Integer num, Context context, boolean z, boolean z2, ᲀᛶᛲᲀ r24) throws Throwable {
        ᛷᛱᲁᛷ r1;
        ?? r2;
        String str2;
        int length;
        int i;
        ᛶᲀᛳᛲ r13;
        String str3;
        File file;
        ᛶᲀᛳᛲ r3;
        File file2;
        ᛶᲀᛳᛲ r4;
        File file3;
        ᛶᲀᛳᛲ r5;
        Bitmap bitmap;
        File file4;
        ᛶᲀᛳᛲ r6;
        File file5;
        ᛶᲀᛳᛲ r7;
        String str4;
        File file6;
        ᛶᲀᛳᛲ r8;
        if (r24 instanceof ᛷᛱᲁᛷ) {
            r1 = (ᛷᛱᲁᛷ) r24;
            int i2 = r1.ᲁᛱᲇᛳ;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                r1.ᲁᛱᲇᛳ = i2 - Integer.MIN_VALUE;
                r2 = this;
            } else {
                ᲇᲈᲀᛸ r9 = this;
                r1 = new ᛷᛱᲁᛷ(r9, r24);
                r2 = r9;
            }
        } else {
            ᲇᲈᲀᛸ r10 = this;
            r1 = new ᛷᛱᲁᛷ(r10, r24);
            r2 = r10;
        }
        ᛷᛱᲁᛷ r11 = r1;
        Object obj = r11.ᲁᲈᛳᛸ;
        ?? r12 = r11.ᲁᛱᲇᛳ;
        int i3 = 0;
        boolean z3 = false;
        ᛲᛲᛷ r14 = null;
        try {
            try {
                switch (r12) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        File cacheDir = context.getCacheDir();
                        StringBuilder sb = new StringBuilder("_dy_image_download_");
                        long jNanoTime = System.nanoTime();
                        ᛶᛸᛵᛶ.ᲀᛵᛵᲁ(36);
                        sb.append(Long.toString(jNanoTime, 36));
                        File file7 = new File(cacheDir, ᲁᛴᛸᛱ.ᛶᛲᲁᲀ(-615276084727808L, sb));
                        r13 = new ᛶᲀᛳᛲ();
                        r13.ᛴᛱᛲᛵ = file7;
                        try {
                            ᛲᛷᛷᲈ r0 = new ᛲᛷᛷᲈ((byte) 8);
                            r0.ᲁᛱᲇᛳ(str);
                            ᛸᲈᛸᛷ r15 = ᛴᛱᛲᛵ().ᛶᛴᛵᲁ(new ᛵᛳᛴᛳ(r0)).ᛸᛲᛵᲁ();
                            try {
                                if (!r15.ᛵᲇᛴᲇ) {
                                    throw new Exception("HTTP error: " + r15.ᛸᛳᛱᛷ);
                                }
                                String str5 = r15.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ("Content-Type");
                                if (str5 == null) {
                                    str5 = null;
                                }
                                if (str5 != null) {
                                    ᛸᛳᛳ.ᛶᛴᛵᲁ.getClass();
                                    str3 = ᛸᛳᛳ.ᲁᲈᛳᛸ(str5);
                                } else {
                                    str3 = null;
                                }
                                ᛲᛴᲁᛷ(r15.ᲁᲈᛳᛸ, file7);
                                ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(r15, null);
                                ᲈᲈᛸᛲ r16 = ᛱᛶᲀᲁ.ᛷᲈᛸᲀ(ᲁᲈᲁᛶ(file7));
                                String str6 = r16.ᛴᛱᛲᛵ;
                                String str7 = r16.ᛴᛱᛲᛵ;
                                StringBuilder sb2 = new StringBuilder();
                                int length2 = str6.length();
                                for (int i4 = 0; i4 < length2; i4++) {
                                    char cCharAt = str6.charAt(i4);
                                    if (Character.isLetterOrDigit(cCharAt)) {
                                        sb2.append(cCharAt);
                                    }
                                }
                                String str8 = ᛷᛶᲈᛳ.ᛳᛶᲇᛵ(16, sb2.toString());
                                if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str8)) {
                                    File cacheDir2 = context.getCacheDir();
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append("_dy_image_source_");
                                    long jNanoTime2 = System.nanoTime();
                                    ᛶᛸᛵᛶ.ᲀᛵᛵᲁ(36);
                                    sb3.append(Long.toString(jNanoTime2, 36));
                                    sb3.append('.');
                                    sb3.append(str8);
                                    File file8 = new File(cacheDir2, sb3.toString());
                                    if (file7.renameTo(file8)) {
                                        r13.ᛴᛱᛲᛵ = file8;
                                    }
                                }
                                ᲀᛵᛴᛶ.ᲁᲈᛳᛸ("检测到图片类型: " + r16.ᛲᛲᛸᲈ);
                                int iOrdinal = r16.ordinal();
                                byte b = 2;
                                byte b2 = 1;
                                ᛱᲇᛶ r17 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                                if (iOrdinal == 0) {
                                    ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-615696991522816L));
                                    ᛸᛴ r18 = new ᛸᛴ(r13, r14, b2);
                                    r11.ᛸᛳᛱᛷ = file7;
                                    r11.ᲀᛵᛵᲁ = r13;
                                    r11.ᲁᛱᲇᛳ = 2;
                                    obj = ᲁᛱᲇᛳ(context, "png", aweme, comment, num, z, r18, r11);
                                    if (obj != r17) {
                                        file = file7;
                                        r3 = r13;
                                        try {
                                            file.delete();
                                            break;
                                        } catch (Throwable unused) {
                                        }
                                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((File) r3.ᛴᛱᛲᛵ).getAbsolutePath(), file.getAbsolutePath())) {
                                            try {
                                                ((File) r3.ᛴᛱᛲᛵ).delete();
                                                break;
                                            } catch (Throwable unused2) {
                                            }
                                        }
                                        return obj;
                                    }
                                } else if (iOrdinal == 1) {
                                    ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-615589617340416L));
                                    ᛸᛴ r19 = new ᛸᛴ(r13, r14, z3 ? 1 : 0);
                                    r11.ᛸᛳᛱᛷ = file7;
                                    r11.ᲀᛵᛵᲁ = r13;
                                    r11.ᲁᛱᲇᛳ = 1;
                                    obj = ᲁᛱᲇᛳ(context, "gif", aweme, comment, num, z, r19, r11);
                                    if (obj != r17) {
                                        file2 = file7;
                                        r4 = r13;
                                        try {
                                            file2.delete();
                                            break;
                                        } catch (Throwable unused3) {
                                        }
                                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((File) r4.ᛴᛱᛲᛵ).getAbsolutePath(), file2.getAbsolutePath())) {
                                            try {
                                                ((File) r4.ᛴᛱᛲᛵ).delete();
                                                break;
                                            } catch (Throwable unused4) {
                                            }
                                        }
                                        return obj;
                                    }
                                } else if (iOrdinal != 2) {
                                    byte b3 = 3;
                                    if (iOrdinal != 3) {
                                        byte b4 = 4;
                                        if (iOrdinal != 6) {
                                            if (iOrdinal != 7) {
                                                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str7)) {
                                                    if (str3 == null) {
                                                        str3 = "png";
                                                    }
                                                    str4 = str3;
                                                } else {
                                                    str4 = str7;
                                                }
                                                ᛸᛴ r20 = new ᛸᛴ(r13, r14, b4);
                                                r11.ᛸᛳᛱᛷ = file7;
                                                r11.ᲀᛵᛵᲁ = r13;
                                                r11.ᲁᛱᲇᛳ = 6;
                                                obj = r2.ᲁᛱᲇᛳ(context, str4, aweme, comment, num, z, r20, r11);
                                                if (obj != r17) {
                                                    file6 = file7;
                                                    r8 = r13;
                                                    try {
                                                        file6.delete();
                                                        break;
                                                    } catch (Throwable unused5) {
                                                    }
                                                    if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((File) r8.ᛴᛱᛲᛵ).getAbsolutePath(), file6.getAbsolutePath())) {
                                                        try {
                                                            ((File) r8.ᛴᛱᛲᛵ).delete();
                                                            break;
                                                        } catch (Throwable unused6) {
                                                        }
                                                    }
                                                    return obj;
                                                }
                                            } else {
                                                ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-615808660672512L));
                                                ᛸᛴ r21 = new ᛸᛴ(r13, r14, b);
                                                r11.ᛸᛳᛱᛷ = file7;
                                                r11.ᲀᛵᛵᲁ = r13;
                                                r11.ᲁᛱᲇᛳ = 3;
                                                obj = ᲁᛱᲇᛳ(context, "gif", aweme, comment, num, z, r21, r11);
                                                if (obj != r17) {
                                                    file5 = file7;
                                                    r7 = r13;
                                                    try {
                                                        file5.delete();
                                                        break;
                                                    } catch (Throwable unused7) {
                                                    }
                                                    if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((File) r7.ᛴᛱᛲᛵ).getAbsolutePath(), file5.getAbsolutePath())) {
                                                        try {
                                                            ((File) r7.ᛴᛱᛲᛵ).delete();
                                                            break;
                                                        } catch (Throwable unused8) {
                                                        }
                                                    }
                                                    return obj;
                                                }
                                            }
                                        } else if (z2) {
                                            ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-615924624789504L));
                                            BitmapFactory.Options options = new BitmapFactory.Options();
                                            options.inJustDecodeBounds = true;
                                            BitmapFactory.decodeFile(((File) r13.ᛴᛱᛲᛵ).getAbsolutePath(), options);
                                            int i5 = options.outWidth;
                                            int i6 = options.outHeight;
                                            long j = ((long) i5) * ((long) i6);
                                            if (i5 <= 0 || i6 <= 0 || j > 32000000) {
                                                ᛵᲈᛲᛷ r22 = new ᛵᲈᛲᛷ(Boolean.FALSE, "图片分辨率过大或无法识别", null);
                                                try {
                                                    file7.delete();
                                                    break;
                                                } catch (Throwable unused9) {
                                                }
                                                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((File) r13.ᛴᛱᛲᛵ).getAbsolutePath(), file7.getAbsolutePath())) {
                                                    try {
                                                        ((File) r13.ᛴᛱᛲᛵ).delete();
                                                        break;
                                                    } catch (Throwable unused10) {
                                                    }
                                                }
                                                return r22;
                                            }
                                            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(((File) r13.ᛴᛱᛲᛵ).getAbsolutePath());
                                            if (bitmapDecodeFile == null) {
                                                ᛵᲈᛲᛷ r23 = new ᛵᲈᛲᛷ(Boolean.FALSE, "WebP 解码失败", null);
                                                try {
                                                    file7.delete();
                                                    break;
                                                } catch (Throwable unused11) {
                                                }
                                                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((File) r13.ᛴᛱᛲᛵ).getAbsolutePath(), file7.getAbsolutePath())) {
                                                    try {
                                                        ((File) r13.ᛴᛱᛲᛵ).delete();
                                                        break;
                                                    } catch (Throwable unused12) {
                                                    }
                                                }
                                                return r23;
                                            }
                                            try {
                                                String str9 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-616092128514048L);
                                                ᛷᲁᛷᛷ r25 = new ᛷᲁᛷᛷ(bitmapDecodeFile, null, (byte) 9);
                                                r11.ᛸᛳᛱᛷ = file7;
                                                r11.ᲀᛵᛵᲁ = r13;
                                                r11.ᛷᲈᛸᲀ = bitmapDecodeFile;
                                                r11.ᲁᛱᲇᛳ = 4;
                                                obj = ᲁᛱᲇᛳ(context, str9, aweme, comment, num, z, r25, r11);
                                                if (obj != r17) {
                                                    file4 = file7;
                                                    r6 = r13;
                                                    bitmap = bitmapDecodeFile;
                                                    ᛵᲈᛲᛷ r26 = (ᛵᲈᛲᛷ) obj;
                                                    try {
                                                        bitmap.recycle();
                                                        break;
                                                    } catch (Throwable unused13) {
                                                    }
                                                    try {
                                                        file4.delete();
                                                        break;
                                                    } catch (Throwable unused14) {
                                                    }
                                                    if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((File) r6.ᛴᛱᛲᛵ).getAbsolutePath(), file4.getAbsolutePath())) {
                                                        try {
                                                            ((File) r6.ᛴᛱᛲᛵ).delete();
                                                            break;
                                                        } catch (Throwable unused15) {
                                                        }
                                                    }
                                                    return r26;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                r2 = file7;
                                                bitmap = bitmapDecodeFile;
                                                try {
                                                    bitmap.recycle();
                                                    break;
                                                } catch (Throwable unused16) {
                                                }
                                                try {
                                                    throw th;
                                                } catch (Exception e) {
                                                    e = e;
                                                    r12 = r13;
                                                    String str10 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-616311171846144L);
                                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str10, e);
                                                    ᛵᲈᛲᛷ r27 = new ᛵᲈᛲᛷ(Boolean.FALSE, e.getMessage(), null);
                                                    try {
                                                        r2.delete();
                                                        break;
                                                    } catch (Throwable unused17) {
                                                    }
                                                    if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((File) r12.ᛴᛱᛲᛵ).getAbsolutePath(), r2.getAbsolutePath())) {
                                                        try {
                                                            ((File) r12.ᛴᛱᛲᛵ).delete();
                                                            break;
                                                        } catch (Throwable unused18) {
                                                        }
                                                    }
                                                    return r27;
                                                } catch (OutOfMemoryError e2) {
                                                    e = e2;
                                                    r12 = r13;
                                                    str2 = "downloadImage out of memory: " + e.getMessage();
                                                    if (str2.length() != 0) {
                                                        length = str2.length();
                                                        while (i3 < length) {
                                                            i = i3 + 2000;
                                                            if (i > length) {
                                                                i = length;
                                                            }
                                                            String strSubstring = str2.substring(i3, i);
                                                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                                                            i3 = i;
                                                        }
                                                    }
                                                    ᛵᲈᛲᛷ r28 = new ᛵᲈᛲᛷ(Boolean.FALSE, "图片分辨率过大或内存不足", null);
                                                    try {
                                                        r2.delete();
                                                        break;
                                                    } catch (Throwable unused19) {
                                                    }
                                                    if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((File) r12.ᛴᛱᛲᛵ).getAbsolutePath(), r2.getAbsolutePath())) {
                                                        try {
                                                            ((File) r12.ᛴᛱᛲᛵ).delete();
                                                            break;
                                                        } catch (Throwable unused20) {
                                                        }
                                                    }
                                                    return r28;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    r12 = r13;
                                                    try {
                                                        r2.delete();
                                                        break;
                                                    } catch (Throwable unused21) {
                                                    }
                                                    if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((File) r12.ᛴᛱᛲᛵ).getAbsolutePath(), r2.getAbsolutePath())) {
                                                        throw th;
                                                    }
                                                    try {
                                                        ((File) r12.ᛴᛱᛲᛵ).delete();
                                                        throw th;
                                                    } catch (Throwable unused22) {
                                                        throw th;
                                                    }
                                                }
                                            }
                                        } else {
                                            ᛸᛴ r29 = new ᛸᛴ(r13, r14, b3);
                                            r11.ᛸᛳᛱᛷ = file7;
                                            r11.ᲀᛵᛵᲁ = r13;
                                            r11.ᲁᛱᲇᛳ = 5;
                                            obj = ᲁᛱᲇᛳ(context, str7, aweme, comment, num, z, r29, r11);
                                            if (obj != r17) {
                                                file3 = file7;
                                                r5 = r13;
                                                try {
                                                    file3.delete();
                                                    break;
                                                } catch (Throwable unused23) {
                                                }
                                                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((File) r5.ᛴᛱᛲᛵ).getAbsolutePath(), file3.getAbsolutePath())) {
                                                    try {
                                                        ((File) r5.ᛴᛱᛲᛵ).delete();
                                                        break;
                                                    } catch (Throwable unused24) {
                                                    }
                                                }
                                                return obj;
                                            }
                                        }
                                    } else {
                                        ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-615589617340416L));
                                        ᛸᛴ r110 = new ᛸᛴ(r13, r14, z3 ? 1 : 0);
                                        r11.ᛸᛳᛱᛷ = file7;
                                        r11.ᲀᛵᛵᲁ = r13;
                                        r11.ᲁᛱᲇᛳ = 1;
                                        obj = ᲁᛱᲇᛳ(context, "gif", aweme, comment, num, z, r110, r11);
                                        if (obj != r17) {
                                            file2 = file7;
                                            r4 = r13;
                                            file2.delete();
                                            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((File) r4.ᛴᛱᛲᛵ).getAbsolutePath(), file2.getAbsolutePath())) {
                                                ((File) r4.ᛴᛱᛲᛵ).delete();
                                                break;
                                            }
                                            return obj;
                                        }
                                    }
                                } else {
                                    ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-615696991522816L));
                                    ᛸᛴ r111 = new ᛸᛴ(r13, r14, b2);
                                    r11.ᛸᛳᛱᛷ = file7;
                                    r11.ᲀᛵᛵᲁ = r13;
                                    r11.ᲁᛱᲇᛳ = 2;
                                    obj = ᲁᛱᲇᛳ(context, "png", aweme, comment, num, z, r111, r11);
                                    if (obj != r17) {
                                        file = file7;
                                        r3 = r13;
                                        file.delete();
                                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((File) r3.ᛴᛱᛲᛵ).getAbsolutePath(), file.getAbsolutePath())) {
                                            ((File) r3.ᛴᛱᛲᛵ).delete();
                                            break;
                                        }
                                        return obj;
                                    }
                                }
                                return r17;
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(r15, th3);
                                    throw th4;
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                            r2 = file7;
                            r12 = r13;
                            String str11 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-616311171846144L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str11, e);
                            ᛵᲈᛲᛷ r210 = new ᛵᲈᛲᛷ(Boolean.FALSE, e.getMessage(), null);
                            r2.delete();
                            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((File) r12.ᛴᛱᛲᛵ).getAbsolutePath(), r2.getAbsolutePath())) {
                                ((File) r12.ᛴᛱᛲᛵ).delete();
                                break;
                            }
                            return r210;
                        } catch (OutOfMemoryError e4) {
                            e = e4;
                            r2 = file7;
                            r12 = r13;
                            str2 = "downloadImage out of memory: " + e.getMessage();
                            if (str2.length() != 0) {
                                length = str2.length();
                                while (i3 < length) {
                                    i = i3 + 2000;
                                    if (i > length) {
                                        i = length;
                                    }
                                    String strSubstring2 = str2.substring(i3, i);
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                                    i3 = i;
                                }
                            }
                            ᛵᲈᛲᛷ r211 = new ᛵᲈᛲᛷ(Boolean.FALSE, "图片分辨率过大或内存不足", null);
                            r2.delete();
                            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((File) r12.ᛴᛱᛲᛵ).getAbsolutePath(), r2.getAbsolutePath())) {
                                ((File) r12.ᛴᛱᛲᛵ).delete();
                                break;
                            }
                            return r211;
                        } catch (Throwable th5) {
                            th = th5;
                            r2 = file7;
                            r12 = r13;
                            r2.delete();
                            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((File) r12.ᛴᛱᛲᛵ).getAbsolutePath(), r2.getAbsolutePath())) {
                                throw th;
                            }
                            ((File) r12.ᛴᛱᛲᛵ).delete();
                            throw th;
                        }
                    case 1:
                        r4 = r11.ᲀᛵᛵᲁ;
                        file2 = r11.ᛸᛳᛱᛷ;
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        file2.delete();
                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((File) r4.ᛴᛱᛲᛵ).getAbsolutePath(), file2.getAbsolutePath())) {
                            ((File) r4.ᛴᛱᛲᛵ).delete();
                            break;
                        }
                        return obj;
                    case 2:
                        r3 = r11.ᲀᛵᛵᲁ;
                        file = r11.ᛸᛳᛱᛷ;
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        file.delete();
                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((File) r3.ᛴᛱᛲᛵ).getAbsolutePath(), file.getAbsolutePath())) {
                            ((File) r3.ᛴᛱᛲᛵ).delete();
                            break;
                        }
                        return obj;
                    case 3:
                        r7 = r11.ᲀᛵᛵᲁ;
                        file5 = r11.ᛸᛳᛱᛷ;
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        file5.delete();
                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((File) r7.ᛴᛱᛲᛵ).getAbsolutePath(), file5.getAbsolutePath())) {
                            ((File) r7.ᛴᛱᛲᛵ).delete();
                            break;
                        }
                        return obj;
                    case 4:
                        bitmap = r11.ᛷᲈᛸᲀ;
                        r6 = r11.ᲀᛵᛵᲁ;
                        file4 = r11.ᛸᛳᛱᛷ;
                        try {
                            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                            ᛵᲈᛲᛷ r212 = (ᛵᲈᛲᛷ) obj;
                            bitmap.recycle();
                            file4.delete();
                            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((File) r6.ᛴᛱᛲᛵ).getAbsolutePath(), file4.getAbsolutePath())) {
                                ((File) r6.ᛴᛱᛲᛵ).delete();
                                break;
                            }
                            return r212;
                        } catch (Throwable th6) {
                            th = th6;
                            r13 = r6;
                            r2 = file4;
                            bitmap.recycle();
                            throw th;
                        }
                    case 5:
                        r5 = r11.ᲀᛵᛵᲁ;
                        file3 = r11.ᛸᛳᛱᛷ;
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        file3.delete();
                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((File) r5.ᛴᛱᛲᛵ).getAbsolutePath(), file3.getAbsolutePath())) {
                            ((File) r5.ᛴᛱᛲᛵ).delete();
                            break;
                        }
                        return obj;
                    case 6:
                        r8 = r11.ᲀᛵᛵᲁ;
                        file6 = r11.ᛸᛳᛱᛷ;
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        file6.delete();
                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((File) r8.ᛴᛱᛲᛵ).getAbsolutePath(), file6.getAbsolutePath())) {
                            ((File) r8.ᛴᛱᛲᛵ).delete();
                            break;
                        }
                        return obj;
                    default:
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Exception e5) {
            e = e5;
        } catch (OutOfMemoryError e6) {
            e = e6;
        }
    }

    public static void ᛶᛲᲁᲀ(Context context) {
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        if (!ᛷᛸᛵᛴ.ᲈᛷᛵᛱ()) {
            return;
        }
        ((Vibrator) context.getSystemService(Vibrator.class)).vibrate(VibrationEffect.createOneShot(100L, -1));
    }

    public static void ᛷᲈᛸᲀ(Context context, String str) {
        if (str != null) {
            try {
                if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
                    ᲁᲈᛳᛸ(context, Collections.singletonList(str));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static String ᛸᛲᛵᲁ(List list) {
        Object next;
        String str;
        Iterator it = list.iterator();
        do {
            if (it.hasNext()) {
                next = it.next();
                str = (String) next;
                if (ᲇᛱᛴᛱ.ᲁᛱᲀᲈ(str, ".jpeg", true) || ᲇᛱᛴᛱ.ᲁᛱᲀᲈ(str, ".jpg", true) || ᲇᛱᛴᛱ.ᲁᛱᲀᲈ(str, ".png", true)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        } while (!ᲇᛱᛴᛱ.ᲁᛱᲀᲈ(str, ".webp", true));
        String str2 = (String) next;
        if (str2 == null) {
            return (String) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(list);
        }
        return str2;
    }

    public static void ᲀᛵᛵᲁ(Context context, String str, String str2, Aweme aweme, Integer num) {
        ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᲈᛷᲈᛶ(context, str, str2, aweme, num, null, (byte) 0));
    }

    public static String ᲇᛸᛵᛶ(String str) {
        String str2;
        try {
            LinkedHashMap linkedHashMap = ᛳᛱᛷᲁ.ᲇᛲᛲᛳ;
            if (linkedHashMap.isEmpty() && (str2 = ᛳᛱᛷᲁ.ᛶᛴᛵᲁ("city_codes")) != null) {
                for (ᲈᲁᛱᛷ r2 : (List) new ᛷᛷᛶᛶ().ᲈᛵᲇᛶ(str2, new ᛲᛳᛴᛲ().ᲈᛵᲇᛶ)) {
                    String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(r2.ᲇᛲᛲᛳ()).toString();
                    String string2 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(r2.ᲈᛵᲇᛶ()).toString();
                    if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string2)) {
                        if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string) && !ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(string2, string, false)) {
                            string = string + ' ' + string2;
                        } else {
                            string = string2;
                        }
                    }
                    if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string) && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(r2.ᛶᛴᛵᲁ())) {
                        linkedHashMap.put(r2.ᛶᛴᛵᲁ(), string);
                    }
                }
            }
        } catch (Exception e) {
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("init city codes error", e);
        }
        return (String) ᛳᛱᛷᲁ.ᲇᛲᛲᛳ.get(str);
    }

    public static void ᲁᲈᛳᛸ(Context context, List list) {
        try {
            MediaScannerConnection.scanFile(context, (String[]) list.toArray(new String[0]), null, new ᲇᛸᛷᛱ());
        } catch (Throwable unused) {
        }
    }
}
