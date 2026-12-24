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
/* JADX INFO: loaded from: classes.dex */
public final class ᲇᲈᲀᛸ {
    public static final ᲇᲈᲀᛸ ᛶᛴᛵᲁ = new ᲇᲈᲀᛸ();
    public static final ᛷᲀᛲᛶ ᲈᛵᲇᛶ = new ᛷᲀᛲᛶ(new ᛸᛴᛴᲁ(18));

    public static void ᛲᛴᲁᛷ(ᛵᲀᛵᲈ r8, File file) throws IOException {
        if (r8.ᲇᛲᛲᛳ() > 134217728) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-616603229622272L));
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
                            throw new IllegalStateException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-616659064197120L));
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

    public static void ᛶᛲᲁᲀ(Context context) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-615065631330304L);
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        if (ᛷᛸᛵᛴ.ᲈᛷᛵᛱ()) {
            ((Vibrator) context.getSystemService(Vibrator.class)).vibrate(VibrationEffect.createOneShot(100L, -1));
        }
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

    public static void ᛷᲈᛸᲀ(Context context, String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-617505172754432L);
        if (str != null) {
            try {
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
                    return;
                }
                ᲁᲈᛳᛸ(context, Collections.singletonList(str));
            } catch (Throwable unused) {
            }
        }
    }

    public static String ᛸᛲᛵᲁ(List list) {
        Object next;
        String str;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-617556712361984L);
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            str = (String) next;
            if (ᲇᛱᛴᛱ.ᲁᛱᲀᲈ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-617586777133056L), true) || ᲇᛱᛴᛱ.ᲁᛱᲀᲈ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-617612546936832L), true) || ᲇᛱᛴᛱ.ᲁᛱᲀᲈ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-617634021773312L), true)) {
                break;
            }
        } while (!ᲇᛱᛴᛱ.ᲁᛱᲀᲈ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-617655496609792L), true));
        String str2 = (String) next;
        return str2 == null ? (String) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(list) : str2;
    }

    public static Object ᛸᛳᛱᛷ(Context context, String str, Aweme aweme, Comment comment, Integer num, ᛲᛲᛷ r16, int i) {
        Aweme aweme2 = (i & 4) != 0 ? null : aweme;
        Comment comment2 = (i & 8) != 0 ? null : comment;
        boolean z = (i & 16) != 0;
        boolean z2 = (i & 32) == 0;
        Integer num2 = (i & 64) != 0 ? null : num;
        ᛲᛱᛴᲀ r13 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        if (str == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-615099991068672L));
            return r13;
        }
        ᛳᛶᲈᲇ r14 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
        Object obj = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(ᛷᲀᛸᛱ.ᛲᛲᛸᲈ, new ᛲᛳᛸᲇ(str, aweme2, comment2, num2, context, z, z2, null), r16);
        return obj == ᛱᲇᛶ.ᛴᛱᛲᛵ ? obj : r13;
    }

    public static void ᲀᛵᛵᲁ(Context context, String str, String str2, Aweme aweme, Integer num) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-617681266413568L);
        ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᲈᛷᲈᛶ(context, str, str2, aweme, num, null, (byte) 0));
    }

    public static void ᲁᲈᛳᛸ(Context context, List list) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-617449338179584L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-617479402950656L);
        try {
            MediaScannerConnection.scanFile(context, (String[]) list.toArray(new String[0]), null, new ᲇᛸᛷᛱ());
        } catch (Throwable unused) {
        }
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
        if (i == iMin) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-616714898771968L);
        return bArrCopyOf;
    }

    public static String ᲇᛸᛵᛶ(String str) {
        String str2;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-617535237525504L);
        try {
            LinkedHashMap linkedHashMap = ᛳᛱᛷᲁ.ᲇᛲᛲᛳ;
            if (linkedHashMap.isEmpty() && (str2 = ᛳᛱᛷᲁ.ᛶᛴᛵᲁ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-731008273485824L))) != null) {
                Object obj = new ᛷᛷᛶᛶ().ᲈᛵᲇᛶ(str2, new ᛲᛳᛴᛲ().ᲈᛵᲇᛶ);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-731055518126080L);
                for (ᲈᲁᛱᛷ r2 : (List) obj) {
                    String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(r2.ᲇᛲᛲᛳ()).toString();
                    String string2 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(r2.ᲈᛵᲇᛶ()).toString();
                    if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string2)) {
                        string = (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(string2, string, false)) ? string2 : string + ' ' + string2;
                    }
                    if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string) && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(r2.ᛶᛴᛵᲁ())) {
                        linkedHashMap.put(r2.ᛶᛴᛵᲁ(), string);
                    }
                }
            }
        } catch (Exception e) {
            String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-731115647668224L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str3, e);
        }
        return (String) ᛳᛱᛷᲁ.ᲇᛲᛲᛳ.get(str);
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
                        parent = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-668099887501312L);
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
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-617243179749376L));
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
            str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-617088560926720L);
        }
        File cacheDir = context.getCacheDir();
        StringBuilder sb2 = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-617105740795904L));
        long jNanoTime = System.nanoTime();
        ᛶᛸᛵᛶ.ᲀᛵᛵᲁ(36);
        String string = Long.toString(jNanoTime, 36);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-617183050207232L);
        sb2.append(string);
        sb2.append('.');
        sb2.append(str6);
        return new ᛱᛶᛳᛱ(new File(cacheDir, sb2.toString()), str5);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b7 A[Catch: all -> 0x013a, TryCatch #3 {all -> 0x013a, blocks: (B:14:0x0033, B:30:0x00b3, B:32:0x00b7, B:33:0x00c0, B:41:0x00db, B:43:0x00e1, B:44:0x0102, B:46:0x0111, B:47:0x0124, B:40:0x00d5, B:34:0x00c2, B:36:0x00c8), top: B:64:0x0033, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00c0 A[Catch: all -> 0x013a, TRY_LEAVE, TryCatch #3 {all -> 0x013a, blocks: (B:14:0x0033, B:30:0x00b3, B:32:0x00b7, B:33:0x00c0, B:41:0x00db, B:43:0x00e1, B:44:0x0102, B:46:0x0111, B:47:0x0124, B:40:0x00d5, B:34:0x00c2, B:36:0x00c8), top: B:64:0x0033, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c8 A[Catch: all -> 0x00d4, TRY_LEAVE, TryCatch #1 {all -> 0x00d4, blocks: (B:34:0x00c2, B:36:0x00c8), top: B:60:0x00c2, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e1 A[Catch: all -> 0x013a, TryCatch #3 {all -> 0x013a, blocks: (B:14:0x0033, B:30:0x00b3, B:32:0x00b7, B:33:0x00c0, B:41:0x00db, B:43:0x00e1, B:44:0x0102, B:46:0x0111, B:47:0x0124, B:40:0x00d5, B:34:0x00c2, B:36:0x00c8), top: B:64:0x0033, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0111 A[Catch: all -> 0x013a, TryCatch #3 {all -> 0x013a, blocks: (B:14:0x0033, B:30:0x00b3, B:32:0x00b7, B:33:0x00c0, B:41:0x00db, B:43:0x00e1, B:44:0x0102, B:46:0x0111, B:47:0x0124, B:40:0x00d5, B:34:0x00c2, B:36:0x00c8), top: B:64:0x0033, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0124 A[Catch: all -> 0x013a, TRY_LEAVE, TryCatch #3 {all -> 0x013a, blocks: (B:14:0x0033, B:30:0x00b3, B:32:0x00b7, B:33:0x00c0, B:41:0x00db, B:43:0x00e1, B:44:0x0102, B:46:0x0111, B:47:0x0124, B:40:0x00d5, B:34:0x00c2, B:36:0x00c8), top: B:64:0x0033, inners: #1 }] */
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
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-616817977987072L));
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
                        String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-617024136417280L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str4, th);
                    }
                    ᛸᛳᛳ r0 = ᛸᛳᛳ.ᛶᛴᛵᲁ;
                    file2 = r3.ᲈᛵᲇᛶ;
                    str3 = r3.ᛶᛴᛵᲁ;
                    r0.getClass();
                    if (ᛸᛳᛳ.ᲇᛲᛲᛳ(context3, file2, str3)) {
                        r4 = new ᛵᲈᛲᛷ(Boolean.TRUE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-616783618248704L), r3.ᛶᛴᛵᲁ);
                    } else {
                        r4 = new ᛵᲈᛲᛷ(Boolean.FALSE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-616787913216000L), null);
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
            return new ᛵᲈᛲᛷ(Boolean.FALSE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-616766438379520L), null);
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
                        String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-617024136417280L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str5, th);
                    }
                    ᛸᛳᛳ r8 = ᛸᛳᛳ.ᛶᛴᛵᲁ;
                    file2 = r3.ᲈᛵᲇᛶ;
                    str3 = r3.ᛶᛴᛵᲁ;
                    r8.getClass();
                    if (ᛸᛳᛳ.ᲇᛲᛲᛳ(context3, file2, str3)) {
                        r4 = new ᛵᲈᛲᛷ(Boolean.TRUE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-616783618248704L), r3.ᛶᛴᛵᲁ);
                    } else {
                        r4 = new ᛵᲈᛲᛷ(Boolean.FALSE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-616787913216000L), null);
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

    /* JADX WARN: Code duplicated, block: B:143:0x0390  */
    /* JADX WARN: Code duplicated, block: B:146:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:152:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:156:0x0415  */
    /* JADX WARN: Code duplicated, block: B:189:0x04e8 A[Catch: all -> 0x0536, TryCatch #14 {all -> 0x0536, blocks: (B:14:0x003a, B:179:0x0470, B:187:0x04b6, B:189:0x04e8, B:191:0x04ee, B:194:0x04f3, B:195:0x0509, B:17:0x0043, B:23:0x0057, B:26:0x0060, B:29:0x0069), top: B:249:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:191:0x04ee A[Catch: all -> 0x0536, TryCatch #14 {all -> 0x0536, blocks: (B:14:0x003a, B:179:0x0470, B:187:0x04b6, B:189:0x04e8, B:191:0x04ee, B:194:0x04f3, B:195:0x0509, B:17:0x0043, B:23:0x0057, B:26:0x0060, B:29:0x0069), top: B:249:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:193:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:231:0x03d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x042c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x04ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x052e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x01f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:0x0306 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x0388 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x024a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:0x054c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:0x04f3 A[SYNTHETIC] */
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
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r2v60 */
    /* JADX WARN: Type inference failed for: r2v61 */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r2v63 */
    /* JADX WARN: Type inference failed for: r2v65 */
    /* JADX WARN: Type inference failed for: r2v78 */
    /* JADX WARN: Type inference failed for: r2v79 */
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
                        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-615130055839744L));
                        long jNanoTime = System.nanoTime();
                        ᛶᛸᛵᛶ.ᲀᛵᛵᲁ(36);
                        String string = Long.toString(jNanoTime, 36);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-615215955185664L);
                        sb.append(string);
                        File file7 = new File(cacheDir, ᲁᛴᛸᛱ.ᛶᛲᲁᲀ(-615276084727808L, sb));
                        r13 = new ᛶᲀᛳᛲ();
                        r13.ᛴᛱᛲᛵ = file7;
                        try {
                            ᛲᛷᛷᲈ r0 = new ᛲᛷᛷᲈ((byte) 8);
                            r0.ᲁᛱᲇᛳ(str);
                            ᛸᲈᛸᛷ r15 = ᛴᛱᛲᛵ().ᛶᛴᛵᲁ(new ᛵᛳᛴᛳ(r0)).ᛸᛲᛵᲁ();
                            try {
                                if (!r15.ᛵᲇᛴᲇ) {
                                    throw new Exception(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-615297559564288L) + r15.ᛸᛳᛱᛷ);
                                }
                                String str5 = r15.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-615353394139136L));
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
                                    sb3.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-615409228713984L));
                                    long jNanoTime2 = System.nanoTime();
                                    ᛶᛸᛵᛶ.ᲀᛵᛵᲁ(36);
                                    String string2 = Long.toString(jNanoTime2, 36);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-615486538125312L);
                                    sb3.append(string2);
                                    sb3.append('.');
                                    sb3.append(str8);
                                    File file8 = new File(cacheDir2, sb3.toString());
                                    if (file7.renameTo(file8)) {
                                        r13.ᛴᛱᛲᛵ = file8;
                                    }
                                }
                                ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-615546667667456L) + r16.ᛲᛲᛸᲈ);
                                int iOrdinal = r16.ordinal();
                                byte b = 2;
                                byte b2 = 1;
                                ᛱᲇᛶ r17 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                                if (iOrdinal == 0) {
                                    ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-615696991522816L));
                                    String str9 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-615791480803328L);
                                    ᛸᛴ r18 = new ᛸᛴ(r13, r14, b2);
                                    r11.ᛸᛳᛱᛷ = file7;
                                    r11.ᲀᛵᛵᲁ = r13;
                                    r11.ᲁᛱᲇᛳ = 2;
                                    obj = ᲁᛱᲇᛳ(context, str9, aweme, comment, num, z, r18, r11);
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
                                    String str10 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-615679811653632L);
                                    ᛸᛴ r19 = new ᛸᛴ(r13, r14, z3 ? 1 : 0);
                                    r11.ᛸᛳᛱᛷ = file7;
                                    r11.ᲀᛵᛵᲁ = r13;
                                    r11.ᲁᛱᲇᛳ = 1;
                                    obj = ᲁᛱᲇᛳ(context, str10, aweme, comment, num, z, r19, r11);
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
                                                        str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-616109308383232L);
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
                                                String str11 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-615907444920320L);
                                                ᛸᛴ r21 = new ᛸᛴ(r13, r14, b);
                                                r11.ᛸᛳᛱᛷ = file7;
                                                r11.ᲀᛵᛵᲁ = r13;
                                                r11.ᲁᛱᲇᛳ = 3;
                                                obj = ᲁᛱᲇᛳ(context, str11, aweme, comment, num, z, r21, r11);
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
                                                ᛵᲈᛲᛷ r22 = new ᛵᲈᛲᛷ(Boolean.FALSE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-615993344266240L), null);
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
                                                ᛵᲈᛲᛷ r23 = new ᛵᲈᛲᛷ(Boolean.FALSE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-616049178841088L), null);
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
                                                String str12 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-616092128514048L);
                                                ᛷᲁᛷᛷ r25 = new ᛷᲁᛷᛷ(bitmapDecodeFile, null, (byte) 9);
                                                r11.ᛸᛳᛱᛷ = file7;
                                                r11.ᲀᛵᛵᲁ = r13;
                                                r11.ᛷᲈᛸᲀ = bitmapDecodeFile;
                                                r11.ᲁᛱᲇᛳ = 4;
                                                obj = ᲁᛱᲇᛳ(context, str12, aweme, comment, num, z, r25, r11);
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
                                                    String str13 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-616311171846144L);
                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str13, e);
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
                                                    str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-616126488252416L) + e.getMessage();
                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                                                    if (str2.length() != 0) {
                                                        length = str2.length();
                                                        while (i3 < length) {
                                                            i = i3 + 2000;
                                                            if (i > length) {
                                                                i = length;
                                                            }
                                                            String strSubstring = str2.substring(i3, i);
                                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                                                            i3 = i;
                                                        }
                                                    }
                                                    ᛵᲈᛲᛷ r28 = new ᛵᲈᛲᛷ(Boolean.FALSE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-616255337271296L), null);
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
                                        String str14 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-615679811653632L);
                                        ᛸᛴ r110 = new ᛸᛴ(r13, r14, z3 ? 1 : 0);
                                        r11.ᛸᛳᛱᛷ = file7;
                                        r11.ᲀᛵᛵᲁ = r13;
                                        r11.ᲁᛱᲇᛳ = 1;
                                        obj = ᲁᛱᲇᛳ(context, str14, aweme, comment, num, z, r110, r11);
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
                                    String str15 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-615791480803328L);
                                    ᛸᛴ r111 = new ᛸᛴ(r13, r14, b2);
                                    r11.ᛸᛳᛱᛷ = file7;
                                    r11.ᲀᛵᛵᲁ = r13;
                                    r11.ᲁᛱᲇᛳ = 2;
                                    obj = ᲁᛱᲇᛳ(context, str15, aweme, comment, num, z, r111, r11);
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
                            String str16 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-616311171846144L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str16, e);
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
                            str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-616126488252416L) + e.getMessage();
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                            if (str2.length() != 0) {
                                length = str2.length();
                                while (i3 < length) {
                                    i = i3 + 2000;
                                    if (i > length) {
                                        i = length;
                                    }
                                    String strSubstring2 = str2.substring(i3, i);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                                    i3 = i;
                                }
                            }
                            ᛵᲈᛲᛷ r211 = new ᛵᲈᛲᛷ(Boolean.FALSE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-616255337271296L), null);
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
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-616397071192064L));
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
}
