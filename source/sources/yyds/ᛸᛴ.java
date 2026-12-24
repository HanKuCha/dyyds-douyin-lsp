package yyds;

import android.graphics.Bitmap;
import android.media.Image;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.util.Log;
import android.view.Surface;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛸᛴ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public /* synthetic */ Object ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛸᛴ(ᛶᲀᛳᛲ r1, ᛲᛲᛷ r2, byte b) {
        super(2, r2);
        this.ᲀᛵᛵᲁ = b;
        this.ᲁᲈᛳᛸ = r1;
    }

    private final Object ᛵᛷᛶ(Object obj) {
        File file = (File) this.ᛷᲈᛸᲀ;
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        ᛶᲀᛸᛵ r6 = ᛶᲀᛸᛵ.ᛶᛴᛵᲁ;
        String absolutePath = ((File) this.ᲁᲈᛳᛸ.ᛴᛱᛲᛵ).getAbsolutePath();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-690979178287104L);
        r6.getClass();
        ᲈᲀᛲᲀ r5 = ᛶᲀᛸᛵ.ᲈᛵᲇᛶ(absolutePath);
        if (r5 == null) {
            return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-691069372600320L);
        }
        Bitmap bitmap = r5.ᛶᛴᛵᲁ;
        boolean z = r5.ᲇᛲᛲᛳ;
        if (r5.ᲈᛵᲇᛶ && !z) {
            bitmap.recycle();
            return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-691112322273280L);
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                boolean zCompress = bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                fileOutputStream.close();
                bitmap.recycle();
                String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-691193926651904L) + z;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                if (str.length() != 0) {
                    int length = str.length();
                    int i = 0;
                    while (i < length) {
                        int i2 = i + 2000;
                        if (i2 > length) {
                            i2 = length;
                        }
                        String strSubstring = str.substring(i, i2);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                        i = i2;
                    }
                }
                if (zCompress) {
                    return null;
                }
                return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-691258351161344L);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            bitmap.recycle();
            throw th3;
        }
    }

    private final Object ᛸᛳᛶᲁ(Object obj) {
        ᛲᛶᲀᛱ r3;
        File file = (File) this.ᛷᲈᛸᲀ;
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        ᲈᛷᛱᲈ r13 = new ᲈᛷᛱᲈ();
        String absolutePath = ((File) this.ᲁᲈᛳᛸ.ᛴᛱᛲᛵ).getAbsolutePath();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-653153401311232L);
        String absolutePath2 = file.getAbsolutePath();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1412748432379904L);
        File file2 = new File(absolutePath);
        if (file2.exists()) {
            if (absolutePath2 == null) {
                absolutePath2 = new File(file2.getParentFile(), ᲁᲇᲈᛷ.ᲀᲈᛳᲁ(file2).concat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1412834331725824L))).getPath();
            }
            File file3 = new File(absolutePath2);
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(file3.getAbsolutePath(), file2.getAbsolutePath())) {
                r3 = new ᛲᛶᲀᛱ(false, null, 0, 0, 0, false, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1412855806562304L) + absolutePath2, 62);
            } else {
                File parentFile = file3.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                try {
                    r3 = r13.ᛶᛴᛵᲁ(file2, file3);
                } catch (Throwable th) {
                    Log.e(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1412954590810112L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1413036195188736L), th);
                    file3.delete();
                    r3 = new ᛲᛶᲀᛱ(false, null, 0, 0, 0, false, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1413057670025216L) + th.getClass().getSimpleName() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1413087734796288L) + th.getMessage(), 62);
                }
            }
        } else {
            r3 = new ᛲᛶᲀᛱ(false, null, 0, 0, 0, false, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1412791382052864L).concat(absolutePath), 62);
        }
        if (r3.ᛶᛴᛵᲁ) {
            return null;
        }
        return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-653243595624448L) + r3.ᛲᛲᛸᲈ;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x036f A[Catch: Exception -> 0x0479, all -> 0x070a, TryCatch #26 {all -> 0x070a, blocks: (B:42:0x01a6, B:44:0x01b9, B:46:0x01c3, B:48:0x01d2, B:83:0x02f2, B:90:0x0314, B:92:0x031a, B:112:0x0369, B:114:0x036f, B:117:0x0377, B:119:0x037b, B:127:0x0393, B:130:0x0398, B:133:0x03a4, B:135:0x03aa, B:136:0x03af, B:138:0x03b5, B:126:0x038d, B:142:0x03c4, B:249:0x0622, B:102:0x0351), top: B:306:0x01a6 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0375  */
    /* JADX WARN: Code duplicated, block: B:137:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:140:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:142:0x03c4 A[Catch: Exception -> 0x0479, all -> 0x070a, TRY_LEAVE, TryCatch #26 {all -> 0x070a, blocks: (B:42:0x01a6, B:44:0x01b9, B:46:0x01c3, B:48:0x01d2, B:83:0x02f2, B:90:0x0314, B:92:0x031a, B:112:0x0369, B:114:0x036f, B:117:0x0377, B:119:0x037b, B:127:0x0393, B:130:0x0398, B:133:0x03a4, B:135:0x03aa, B:136:0x03af, B:138:0x03b5, B:126:0x038d, B:142:0x03c4, B:249:0x0622, B:102:0x0351), top: B:306:0x01a6 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0407 A[Catch: all -> 0x042d, Exception -> 0x0432, TRY_LEAVE, TryCatch #35 {Exception -> 0x0432, all -> 0x042d, blocks: (B:143:0x03fb, B:145:0x0407), top: B:360:0x03fb }] */
    /* JADX WARN: Code duplicated, block: B:148:0x040e  */
    /* JADX WARN: Code duplicated, block: B:150:0x0414  */
    /* JADX WARN: Code duplicated, block: B:159:0x043b  */
    /* JADX WARN: Code duplicated, block: B:167:0x0465 A[Catch: all -> 0x05df, Exception -> 0x05e1, LOOP:6: B:165:0x045f->B:167:0x0465, LOOP_END, TryCatch #16 {Exception -> 0x05e1, blocks: (B:162:0x0449, B:164:0x044f, B:165:0x045f, B:167:0x0465, B:151:0x0415, B:171:0x047c, B:173:0x04b0, B:175:0x04b7, B:178:0x04bc, B:179:0x04cd, B:181:0x04d3, B:186:0x04ec, B:188:0x04f5, B:190:0x04f8, B:195:0x0502, B:196:0x0507), top: B:332:0x0449 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x046f A[LOOP:5: B:86:0x0308->B:168:0x046f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:253:0x0672 A[Catch: Exception -> 0x0675, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x0675, blocks: (B:253:0x0672, B:215:0x05bd), top: B:311:0x019c }] */
    /* JADX WARN: Code duplicated, block: B:257:0x067c  */
    /* JADX WARN: Code duplicated, block: B:258:0x067e  */
    /* JADX WARN: Code duplicated, block: B:260:0x0691  */
    /* JADX WARN: Code duplicated, block: B:262:0x0698  */
    /* JADX WARN: Code duplicated, block: B:264:0x069c  */
    /* JADX WARN: Code duplicated, block: B:268:0x06b4  */
    /* JADX WARN: Code duplicated, block: B:269:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:271:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:275:0x06e8 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:277:0x06ec  */
    /* JADX WARN: Code duplicated, block: B:304:0x066d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:332:0x0449 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:333:0x070d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:343:0x0675 A[EXC_TOP_SPLITTER, PHI: r4 r17 r19
  0x0675: PHI (r4v10 java.io.File) = (r4v7 java.io.File), (r4v11 java.io.File), (r4v12 java.io.File), (r4v14 java.io.File) binds: [B:298:0x0675, B:310:0x0675, B:252:0x0670, B:239:0x05f3] A[DONT_GENERATE, DONT_INLINE]
  0x0675: PHI (r17v4 ??) = (r17v1 ??), (r17v5 ??), (r17v6 ??), (r17v8 ??) binds: [B:298:0x0675, B:310:0x0675, B:252:0x0670, B:239:0x05f3] A[DONT_GENERATE, DONT_INLINE]
  0x0675: PHI (r19v4 long) = (r19v5 long), (r19v5 long), (r19v6 long), (r19v9 long) binds: [B:298:0x0675, B:310:0x0675, B:252:0x0670, B:239:0x05f3] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:350:0x0712 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:364:0x069d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:376:0x044f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:378:0x043f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:381:0x0415 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:142:0x03c4, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v11 */
    /* JADX WARN: Type inference failed for: r17v12 */
    /* JADX WARN: Type inference failed for: r17v18, types: [java.lang.Object, yyds.ᛴᲁᲀᛱ] */
    /* JADX WARN: Type inference failed for: r17v19 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v20 */
    /* JADX WARN: Type inference failed for: r17v21 */
    /* JADX WARN: Type inference failed for: r17v22 */
    /* JADX WARN: Type inference failed for: r17v23 */
    /* JADX WARN: Type inference failed for: r17v24 */
    /* JADX WARN: Type inference failed for: r17v25 */
    /* JADX WARN: Type inference failed for: r17v26 */
    /* JADX WARN: Type inference failed for: r17v27 */
    /* JADX WARN: Type inference failed for: r17v28 */
    /* JADX WARN: Type inference failed for: r17v29 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r17v9 */
    /* JADX WARN: Type inference failed for: r9v13, types: [long] */
    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) throws Throwable {
        long j;
        long j2;
        ?? r17;
        MediaFormat trackFormat;
        ?? r18;
        MediaCodec mediaCodec;
        File file;
        boolean z;
        boolean z2;
        int iDequeueOutputBuffer;
        String str;
        int length;
        int i;
        int i2;
        Iterator it;
        Image outputImage;
        Object outputFormat;
        String str2;
        ᲀᛳᛱᛸ r0;
        String str3;
        ᲀᛳᛱᛸ r6;
        int length2;
        int i3;
        int i4;
        String str4;
        byte b = this.ᲀᛵᛵᲁ;
        ᲀᛳᛱᛸ r2 = null;
        r2 = null;
        mediaCodecCreateDecoderByType = null;
        MediaCodec mediaCodecCreateDecoderByType = null;
        ᛶᲀᛳᛲ r3 = this.ᲁᲈᛳᛸ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                File file2 = (File) this.ᛷᲈᛸᲀ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᛵᛷᛴ r1 = new ᛵᛷᛴ();
                String absolutePath = ((File) r3.ᛴᛱᛲᛵ).getAbsolutePath();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-603275946102784L);
                String absolutePath2 = file2.getAbsolutePath();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1418679782215680L);
                File file3 = new File(absolutePath);
                if (file3.exists()) {
                    if (absolutePath2 == null) {
                        absolutePath2 = new File(file3.getParentFile(), ᲁᲇᲈᛷ.ᲀᲈᛳᲁ(file3).concat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1418765681561600L))).getPath();
                    }
                    File file4 = new File(absolutePath2);
                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(file4.getAbsolutePath(), file3.getAbsolutePath())) {
                        r6 = new ᲀᛳᛱᛸ(null, 0, 6, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1418787156398080L) + absolutePath2, false);
                    } else {
                        File parentFile = file4.getParentFile();
                        if (parentFile != null) {
                            parentFile.mkdirs();
                        }
                        ArrayList arrayList = new ArrayList();
                        ᲇᛱᲀᲇ r4 = new ᛶᛴᲇᛵ(absolutePath).ᲇᛸᛵᛶ();
                        file4 = null;
                        int i5 = 0;
                        long j3 = -940667102040064L;
                        if (r4 != null) {
                            int[] iArr = (int[]) r4.ᲈᛵᲇᛶ;
                            int i6 = r4.ᛶᛴᛵᲁ;
                            j = -940602677530624L;
                            StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1419276782669824L));
                            ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, i6, -1419328322277376L);
                            sb.append(r4.ᲇᛲᛲᛳ);
                            sb.append('x');
                            ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, r4.ᛸᛲᛵᲁ, -1419349797113856L);
                            sb.append(iArr.length == 0 ? null : Integer.valueOf(iArr[0]));
                            sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1419379861884928L));
                            String string = sb.toString();
                            if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, string, -940568317792256L) != 0) {
                                int length3 = string.length();
                                int i7 = 0;
                                while (i7 < length3) {
                                    int i8 = i7 + 2000;
                                    if (i8 > length3) {
                                        i8 = length3;
                                    }
                                    String strSubstring = string.substring(i7, i8);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                    r17 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                                    r17.getClass();
                                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                                    i7 = i8;
                                }
                            }
                            MediaExtractor mediaExtractor = new MediaExtractor();
                            try {
                                try {
                                    try {
                                        mediaExtractor.setDataSource(absolutePath);
                                        int trackCount = mediaExtractor.getTrackCount();
                                        int i9 = 0;
                                        while (true) {
                                            if (i9 < trackCount) {
                                                try {
                                                    try {
                                                        trackFormat = mediaExtractor.getTrackFormat(i9);
                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1419392746786816L);
                                                        j2 = j3;
                                                        try {
                                                            String string2 = trackFormat.getString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1419478646132736L));
                                                            if (string2 == null || (!ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(string2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1419500120969216L), false) && !ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(string2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1419530185740288L), false))) {
                                                                i9++;
                                                                j3 = j2;
                                                            }
                                                        } catch (Exception e) {
                                                            e = e;
                                                            file4 = file4;
                                                            r17 = -940568317792256;
                                                        }
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                        j2 = j3;
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    if (mediaCodecCreateDecoderByType != null) {
                                                        try {
                                                            mediaCodecCreateDecoderByType.stop();
                                                            break;
                                                        } catch (Exception unused) {
                                                        }
                                                    }
                                                    if (mediaCodecCreateDecoderByType != null) {
                                                        try {
                                                            mediaCodecCreateDecoderByType.release();
                                                            break;
                                                        } catch (Exception unused2) {
                                                        }
                                                    }
                                                    try {
                                                        mediaExtractor.release();
                                                        throw th;
                                                    } catch (Exception unused3) {
                                                        throw th;
                                                    }
                                                }
                                            } else {
                                                j2 = j3;
                                                i9 = -1;
                                                trackFormat = null;
                                            }
                                        }
                                        if (i9 < 0 || trackFormat == null) {
                                            file4 = file4;
                                            r17 = -940568317792256;
                                            try {
                                                try {
                                                    ᛴᲁᲀᛱ r5 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                                                    String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1419560250511360L);
                                                    r5.getClass();
                                                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(str5);
                                                    arrayList.add(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1419607495151616L));
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    mediaCodecCreateDecoderByType = null;
                                                    r17 = r17;
                                                    Log.e(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420831560830976L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420913165209600L), e);
                                                    arrayList.add(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420981884686336L) + e.getClass().getSimpleName() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1421050604163072L) + e.getMessage());
                                                    file4.delete();
                                                    if (mediaCodecCreateDecoderByType != null) {
                                                        try {
                                                            mediaCodecCreateDecoderByType.stop();
                                                            break;
                                                        } catch (Exception unused4) {
                                                        }
                                                    }
                                                    if (mediaCodecCreateDecoderByType != null) {
                                                        mediaCodecCreateDecoderByType.release();
                                                        r17 = r17;
                                                    }
                                                    r2 = null;
                                                    r18 = r17;
                                                    if (r2 != null) {
                                                        r6 = r2;
                                                    } else {
                                                        str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1418885940645888L);
                                                        if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(j2, str2, r18) != 0) {
                                                            length2 = str2.length();
                                                            i3 = 0;
                                                            while (i3 < length2) {
                                                                i4 = i3 + 2000;
                                                                if (i4 > length2) {
                                                                    i4 = length2;
                                                                }
                                                                String strSubstring2 = str2.substring(i3, i4);
                                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                                                                i3 = i4;
                                                            }
                                                        }
                                                        r0 = r1.ᛶᛴᛵᲁ(absolutePath, file4, arrayList);
                                                        if (r0 != null) {
                                                            r6 = r0;
                                                        } else {
                                                            str3 = ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(arrayList, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1419070624239616L), null, null, null, 62);
                                                            if (str3.length() == 0) {
                                                                str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1419083509141504L);
                                                            }
                                                            r6 = new ᲀᛳᛱᛸ(null, 0, 6, str3, false);
                                                        }
                                                    }
                                                    str4 = r6.ᛸᛲᛵᲁ;
                                                    if (r6.ᛶᛴᛵᲁ) {
                                                        return null;
                                                    }
                                                    if (str4 != null) {
                                                    }
                                                }
                                                mediaExtractor.release();
                                                break;
                                            } catch (Exception unused5) {
                                            }
                                            r2 = null;
                                            r18 = r17;
                                        } else {
                                            try {
                                                String string3 = trackFormat.getString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1419706279399424L));
                                                if (string3 == null) {
                                                    try {
                                                        mediaExtractor.release();
                                                        break;
                                                    } catch (Exception unused6) {
                                                    }
                                                    file4 = file4;
                                                    r18 = -940568317792256;
                                                } else {
                                                    int integer = trackFormat.getInteger(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1419727754235904L));
                                                    int integer2 = trackFormat.getInteger(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1419753524039680L));
                                                    r17 = -940568317792256;
                                                    try {
                                                        String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1419783588810752L) + string3 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1419826538483712L) + integer + 'x' + integer2;
                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                                                        if (str6.length() != 0) {
                                                            int length4 = str6.length();
                                                            while (true) {
                                                                int i10 = i5;
                                                                if (i10 < length4) {
                                                                    i5 = i10 + 2000;
                                                                    if (i5 > length4) {
                                                                        i5 = length4;
                                                                    }
                                                                    String strSubstring3 = str6.substring(i10, i5);
                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring3);
                                                                }
                                                            }
                                                        }
                                                        if (((long) i6) * ((long) integer2) * ((long) integer) > 64000000) {
                                                            arrayList.add(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1419860898222080L) + integer + 'x' + integer2 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1419890962993152L) + i6 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1419908142862336L));
                                                            try {
                                                                mediaExtractor.release();
                                                                break;
                                                            } catch (Exception unused7) {
                                                            }
                                                            file4 = file4;
                                                        } else {
                                                            mediaExtractor.selectTrack(i9);
                                                            trackFormat.setInteger(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420006927110144L), 2135033992);
                                                            mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(string3);
                                                            try {
                                                                mediaCodecCreateDecoderByType.configure(trackFormat, (Surface) null, (MediaCrypto) null, 0);
                                                                mediaCodecCreateDecoderByType.start();
                                                                ArrayList arrayList2 = new ArrayList();
                                                                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                                                                ᛶᛷᛳᲈ r16 = null;
                                                                boolean z3 = false;
                                                                boolean z4 = false;
                                                                int i11 = 0;
                                                                while (true) {
                                                                    int i12 = 0;
                                                                    while (true) {
                                                                        if (z3) {
                                                                            mediaCodec = mediaCodecCreateDecoderByType;
                                                                            file = file4;
                                                                            String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420359114428416L) + i11 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420436423839744L);
                                                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                                                                            if (str7.length() != 0) {
                                                                                int length5 = str7.length();
                                                                                int i13 = 0;
                                                                                while (i13 < length5) {
                                                                                    int i14 = i13 + 2000;
                                                                                    if (i14 > length5) {
                                                                                        i14 = length5;
                                                                                    }
                                                                                    String strSubstring4 = str7.substring(i13, i14);
                                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                                                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring4);
                                                                                    i13 = i14;
                                                                                }
                                                                            }
                                                                            if (arrayList2.isEmpty()) {
                                                                                arrayList.add(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420449308741632L));
                                                                                mediaCodec.stop();
                                                                                mediaCodec.release();
                                                                                mediaExtractor.release();
                                                                                file4 = file;
                                                                            } else {
                                                                                int size = arrayList2.size();
                                                                                int[] iArr2 = new int[size];
                                                                                int i15 = 0;
                                                                                while (i15 < size) {
                                                                                    int i16 = i15 < iArr.length ? iArr[i15] : 0;
                                                                                    if (i16 < 20) {
                                                                                        i16 = 100;
                                                                                    }
                                                                                    iArr2[i15] = i16;
                                                                                    i15++;
                                                                                }
                                                                                int size2 = arrayList2.size();
                                                                                file4 = file;
                                                                                try {
                                                                                    try {
                                                                                        boolean z5 = r1.ᲈᛵᲇᛶ(arrayList2, iArr2, file4);
                                                                                        Iterator it2 = arrayList2.iterator();
                                                                                        while (it2.hasNext()) {
                                                                                            ((Bitmap) it2.next()).recycle();
                                                                                        }
                                                                                        if (z5 && file4.exists() && file4.length() != 0) {
                                                                                            Log.d(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420633992335360L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420715596713984L) + file4.getPath() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420762841354240L) + file4.length() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420775726256128L) + size2 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420814380961792L));
                                                                                            ᲀᛳᛱᛸ r30 = new ᲀᛳᛱᛸ(file4.getPath(), size2, 8, null, true);
                                                                                            try {
                                                                                                mediaCodec.stop();
                                                                                                break;
                                                                                            } catch (Exception unused8) {
                                                                                            }
                                                                                            try {
                                                                                                mediaCodec.release();
                                                                                                break;
                                                                                            } catch (Exception unused9) {
                                                                                            }
                                                                                            try {
                                                                                                mediaExtractor.release();
                                                                                                break;
                                                                                            } catch (Exception unused10) {
                                                                                            }
                                                                                            r2 = r30;
                                                                                            r18 = r17;
                                                                                        } else {
                                                                                            file4.delete();
                                                                                            arrayList.add(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420543798022144L));
                                                                                            try {
                                                                                                mediaCodec.stop();
                                                                                                break;
                                                                                            } catch (Exception unused11) {
                                                                                            }
                                                                                            mediaCodec.release();
                                                                                            r17 = r17;
                                                                                            mediaExtractor.release();
                                                                                        }
                                                                                    } catch (Throwable th2) {
                                                                                        Iterator it3 = arrayList2.iterator();
                                                                                        while (it3.hasNext()) {
                                                                                            ((Bitmap) it3.next()).recycle();
                                                                                        }
                                                                                        throw th2;
                                                                                    }
                                                                                } catch (Exception e4) {
                                                                                    e = e4;
                                                                                    mediaCodecCreateDecoderByType = mediaCodec;
                                                                                    r17 = r17;
                                                                                    Log.e(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420831560830976L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420913165209600L), e);
                                                                                    arrayList.add(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420981884686336L) + e.getClass().getSimpleName() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1421050604163072L) + e.getMessage());
                                                                                    file4.delete();
                                                                                    if (mediaCodecCreateDecoderByType != null) {
                                                                                        mediaCodecCreateDecoderByType.stop();
                                                                                    }
                                                                                    if (mediaCodecCreateDecoderByType != null) {
                                                                                        mediaExtractor.release();
                                                                                    } else {
                                                                                        mediaCodecCreateDecoderByType.release();
                                                                                        r17 = r17;
                                                                                    }
                                                                                    r2 = null;
                                                                                    r18 = r17;
                                                                                    if (r2 != null) {
                                                                                        r6 = r2;
                                                                                    } else {
                                                                                        str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1418885940645888L);
                                                                                        if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(j2, str2, r18) != 0) {
                                                                                            length2 = str2.length();
                                                                                            i3 = 0;
                                                                                            while (i3 < length2) {
                                                                                                i4 = i3 + 2000;
                                                                                                if (i4 > length2) {
                                                                                                    i4 = length2;
                                                                                                }
                                                                                                String strSubstring5 = str2.substring(i3, i4);
                                                                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                                                                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                                                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring5);
                                                                                                i3 = i4;
                                                                                            }
                                                                                        }
                                                                                        r0 = r1.ᛶᛴᛵᲁ(absolutePath, file4, arrayList);
                                                                                        if (r0 != null) {
                                                                                            r6 = r0;
                                                                                        } else {
                                                                                            str3 = ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(arrayList, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1419070624239616L), null, null, null, 62);
                                                                                            if (str3.length() == 0) {
                                                                                                str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1419083509141504L);
                                                                                            }
                                                                                            r6 = new ᲀᛳᛱᛸ(null, 0, 6, str3, false);
                                                                                        }
                                                                                    }
                                                                                    str4 = r6.ᛸᛲᛵᲁ;
                                                                                    if (r6.ᛶᛴᛵᲁ) {
                                                                                        return null;
                                                                                    }
                                                                                    if (str4 != null) {
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            file = file4;
                                                                            if (z4) {
                                                                                z = z3;
                                                                            } else {
                                                                                z = z3;
                                                                                try {
                                                                                    int iDequeueInputBuffer = mediaCodecCreateDecoderByType.dequeueInputBuffer(10000L);
                                                                                    if (iDequeueInputBuffer >= 0) {
                                                                                        int sampleData = mediaExtractor.readSampleData(mediaCodecCreateDecoderByType.getInputBuffer(iDequeueInputBuffer), 0);
                                                                                        if (sampleData >= 0) {
                                                                                            MediaCodec mediaCodec2 = mediaCodecCreateDecoderByType;
                                                                                            try {
                                                                                                mediaCodec2.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, mediaExtractor.getSampleTime(), 0);
                                                                                                mediaCodecCreateDecoderByType = mediaCodec2;
                                                                                                mediaExtractor.advance();
                                                                                            } catch (Exception e5) {
                                                                                                e = e5;
                                                                                                mediaCodecCreateDecoderByType = mediaCodec2;
                                                                                                file4 = file;
                                                                                                r17 = r17;
                                                                                                Log.e(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420831560830976L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420913165209600L), e);
                                                                                                arrayList.add(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420981884686336L) + e.getClass().getSimpleName() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1421050604163072L) + e.getMessage());
                                                                                                file4.delete();
                                                                                                if (mediaCodecCreateDecoderByType != null) {
                                                                                                    mediaCodecCreateDecoderByType.stop();
                                                                                                }
                                                                                                if (mediaCodecCreateDecoderByType != null) {
                                                                                                    mediaExtractor.release();
                                                                                                } else {
                                                                                                    mediaCodecCreateDecoderByType.release();
                                                                                                    r17 = r17;
                                                                                                    mediaExtractor.release();
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            MediaCodec mediaCodec3 = mediaCodecCreateDecoderByType;
                                                                                            try {
                                                                                                try {
                                                                                                    mediaCodec3.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                                                                                                    mediaCodecCreateDecoderByType = mediaCodec3;
                                                                                                    z4 = true;
                                                                                                } catch (Exception e6) {
                                                                                                    e = e6;
                                                                                                    file4 = file;
                                                                                                    mediaCodecCreateDecoderByType = mediaCodec3;
                                                                                                    r17 = r17;
                                                                                                    Log.e(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420831560830976L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420913165209600L), e);
                                                                                                    arrayList.add(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420981884686336L) + e.getClass().getSimpleName() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1421050604163072L) + e.getMessage());
                                                                                                    file4.delete();
                                                                                                    if (mediaCodecCreateDecoderByType != null) {
                                                                                                        mediaCodecCreateDecoderByType.stop();
                                                                                                    }
                                                                                                    if (mediaCodecCreateDecoderByType != null) {
                                                                                                        mediaExtractor.release();
                                                                                                    } else {
                                                                                                        mediaCodecCreateDecoderByType.release();
                                                                                                        r17 = r17;
                                                                                                        mediaExtractor.release();
                                                                                                    }
                                                                                                }
                                                                                            } catch (Throwable th3) {
                                                                                                th = th3;
                                                                                                mediaCodecCreateDecoderByType = mediaCodec3;
                                                                                                if (mediaCodecCreateDecoderByType != null) {
                                                                                                    mediaCodecCreateDecoderByType.stop();
                                                                                                    break;
                                                                                                }
                                                                                                if (mediaCodecCreateDecoderByType != null) {
                                                                                                    mediaCodecCreateDecoderByType.release();
                                                                                                    break;
                                                                                                }
                                                                                                mediaExtractor.release();
                                                                                                throw th;
                                                                                            }
                                                                                        }
                                                                                        z2 = true;
                                                                                    }
                                                                                    iDequeueOutputBuffer = mediaCodecCreateDecoderByType.dequeueOutputBuffer(bufferInfo, 10000L);
                                                                                    if (iDequeueOutputBuffer >= 0) {
                                                                                        if ((bufferInfo.flags & 4) != 0) {
                                                                                            z = true;
                                                                                        }
                                                                                        if (bufferInfo.size > 0 || (outputImage = mediaCodecCreateDecoderByType.getOutputImage(iDequeueOutputBuffer)) == null) {
                                                                                            bufferInfo = bufferInfo;
                                                                                        } else {
                                                                                            if (r16 == null) {
                                                                                                try {
                                                                                                    outputFormat = mediaCodecCreateDecoderByType.getOutputFormat();
                                                                                                } catch (Throwable th4) {
                                                                                                    outputFormat = new ᛴᲇᛴᛶ(th4);
                                                                                                }
                                                                                                if (outputFormat instanceof ᛴᲇᛴᛶ) {
                                                                                                    outputFormat = null;
                                                                                                }
                                                                                                r16 = ᛵᛷᛴ.ᲇᛸᛵᛶ((MediaFormat) outputFormat, integer, integer2);
                                                                                            } else {
                                                                                                bufferInfo = bufferInfo;
                                                                                            }
                                                                                            Bitmap bitmap = ᛵᛷᛴ.ᛸᛲᛵᲁ(outputImage, r16);
                                                                                            if (bitmap != null) {
                                                                                                arrayList2.add(bitmap);
                                                                                                i11++;
                                                                                            }
                                                                                            outputImage.close();
                                                                                        }
                                                                                        mediaCodecCreateDecoderByType.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                                                                        mediaCodec = mediaCodecCreateDecoderByType;
                                                                                    } else {
                                                                                        bufferInfo = bufferInfo;
                                                                                        if (iDequeueOutputBuffer == -2) {
                                                                                            MediaFormat outputFormat2 = mediaCodecCreateDecoderByType.getOutputFormat();
                                                                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420062761684992L);
                                                                                            ᛶᛷᛳᲈ r7 = ᛵᛷᛴ.ᲇᛸᛵᛶ(outputFormat2, integer, integer2);
                                                                                            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420152955998208L) + outputFormat2 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420191610703872L) + r7;
                                                                                            try {
                                                                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                                                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                                                                                                if (str.length() != 0) {
                                                                                                    length = str.length();
                                                                                                    i = 0;
                                                                                                    while (i < length) {
                                                                                                        MediaCodec mediaCodec4 = mediaCodecCreateDecoderByType;
                                                                                                        i2 = i + 2000;
                                                                                                        if (i2 > length) {
                                                                                                            i2 = length;
                                                                                                        }
                                                                                                        String strSubstring6 = str.substring(i, i2);
                                                                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                                                                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                                                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring6);
                                                                                                        i = i2;
                                                                                                        mediaCodecCreateDecoderByType = mediaCodec4;
                                                                                                    }
                                                                                                }
                                                                                                mediaCodec = mediaCodecCreateDecoderByType;
                                                                                                r16 = r7;
                                                                                            } catch (Exception e7) {
                                                                                                e = e7;
                                                                                                mediaCodec = mediaCodecCreateDecoderByType;
                                                                                                file4 = file;
                                                                                                mediaCodecCreateDecoderByType = mediaCodec;
                                                                                                r17 = r17;
                                                                                                Log.e(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420831560830976L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420913165209600L), e);
                                                                                                arrayList.add(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420981884686336L) + e.getClass().getSimpleName() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1421050604163072L) + e.getMessage());
                                                                                                file4.delete();
                                                                                                if (mediaCodecCreateDecoderByType != null) {
                                                                                                    mediaCodecCreateDecoderByType.stop();
                                                                                                }
                                                                                                if (mediaCodecCreateDecoderByType != null) {
                                                                                                    mediaExtractor.release();
                                                                                                } else {
                                                                                                    mediaCodecCreateDecoderByType.release();
                                                                                                    r17 = r17;
                                                                                                    mediaExtractor.release();
                                                                                                }
                                                                                                r2 = null;
                                                                                                r18 = r17;
                                                                                                if (r2 != null) {
                                                                                                    r6 = r2;
                                                                                                } else {
                                                                                                    str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1418885940645888L);
                                                                                                    if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(j2, str2, r18) != 0) {
                                                                                                        length2 = str2.length();
                                                                                                        i3 = 0;
                                                                                                        while (i3 < length2) {
                                                                                                            i4 = i3 + 2000;
                                                                                                            if (i4 > length2) {
                                                                                                                i4 = length2;
                                                                                                            }
                                                                                                            String strSubstring7 = str2.substring(i3, i4);
                                                                                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                                                                                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                                                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring7);
                                                                                                            i3 = i4;
                                                                                                        }
                                                                                                    }
                                                                                                    r0 = r1.ᛶᛴᛵᲁ(absolutePath, file4, arrayList);
                                                                                                    if (r0 != null) {
                                                                                                        r6 = r0;
                                                                                                    } else {
                                                                                                        str3 = ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(arrayList, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1419070624239616L), null, null, null, 62);
                                                                                                        if (str3.length() == 0) {
                                                                                                            str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1419083509141504L);
                                                                                                        }
                                                                                                        r6 = new ᲀᛳᛱᛸ(null, 0, 6, str3, false);
                                                                                                    }
                                                                                                }
                                                                                                str4 = r6.ᛸᛲᛵᲁ;
                                                                                                if (r6.ᛶᛴᛵᲁ) {
                                                                                                    return null;
                                                                                                }
                                                                                                if (str4 != null) {
                                                                                                }
                                                                                            } catch (Throwable th5) {
                                                                                                th = th5;
                                                                                                mediaCodec = mediaCodecCreateDecoderByType;
                                                                                                mediaCodecCreateDecoderByType = mediaCodec;
                                                                                                if (mediaCodecCreateDecoderByType != null) {
                                                                                                    mediaCodecCreateDecoderByType.stop();
                                                                                                    break;
                                                                                                }
                                                                                                if (mediaCodecCreateDecoderByType != null) {
                                                                                                    mediaCodecCreateDecoderByType.release();
                                                                                                    break;
                                                                                                }
                                                                                                mediaExtractor.release();
                                                                                                throw th;
                                                                                            }
                                                                                            break;
                                                                                        } else {
                                                                                            mediaCodec = mediaCodecCreateDecoderByType;
                                                                                            if (z2) {
                                                                                                file4 = file;
                                                                                                bufferInfo = bufferInfo;
                                                                                                mediaCodecCreateDecoderByType = mediaCodec;
                                                                                                z3 = z;
                                                                                            } else {
                                                                                                try {
                                                                                                    try {
                                                                                                        i12++;
                                                                                                        if (i12 > 500) {
                                                                                                            arrayList.add(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420247445278720L));
                                                                                                            it = arrayList2.iterator();
                                                                                                            while (it.hasNext()) {
                                                                                                                ((Bitmap) it.next()).recycle();
                                                                                                            }
                                                                                                            try {
                                                                                                                mediaCodec.stop();
                                                                                                                break;
                                                                                                            } catch (Exception unused12) {
                                                                                                            }
                                                                                                            try {
                                                                                                                mediaCodec.release();
                                                                                                                break;
                                                                                                            } catch (Exception unused13) {
                                                                                                            }
                                                                                                            try {
                                                                                                                mediaExtractor.release();
                                                                                                                break;
                                                                                                            } catch (Exception unused14) {
                                                                                                            }
                                                                                                            file4 = file;
                                                                                                        } else {
                                                                                                            file4 = file;
                                                                                                            bufferInfo = bufferInfo;
                                                                                                            mediaCodecCreateDecoderByType = mediaCodec;
                                                                                                            z3 = z;
                                                                                                        }
                                                                                                    } catch (Exception e8) {
                                                                                                        e = e8;
                                                                                                        file4 = file;
                                                                                                        mediaCodecCreateDecoderByType = mediaCodec;
                                                                                                        r17 = r17;
                                                                                                        Log.e(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420831560830976L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420913165209600L), e);
                                                                                                        arrayList.add(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420981884686336L) + e.getClass().getSimpleName() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1421050604163072L) + e.getMessage());
                                                                                                        file4.delete();
                                                                                                        if (mediaCodecCreateDecoderByType != null) {
                                                                                                            mediaCodecCreateDecoderByType.stop();
                                                                                                        }
                                                                                                        if (mediaCodecCreateDecoderByType != null) {
                                                                                                            mediaExtractor.release();
                                                                                                        } else {
                                                                                                            mediaCodecCreateDecoderByType.release();
                                                                                                            r17 = r17;
                                                                                                            mediaExtractor.release();
                                                                                                        }
                                                                                                        break;
                                                                                                    }
                                                                                                } catch (Throwable th6) {
                                                                                                    th = th6;
                                                                                                    mediaCodecCreateDecoderByType = mediaCodec;
                                                                                                    if (mediaCodecCreateDecoderByType != null) {
                                                                                                        mediaCodecCreateDecoderByType.stop();
                                                                                                        break;
                                                                                                    }
                                                                                                    if (mediaCodecCreateDecoderByType != null) {
                                                                                                        mediaCodecCreateDecoderByType.release();
                                                                                                        break;
                                                                                                    }
                                                                                                    mediaExtractor.release();
                                                                                                    throw th;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    z2 = true;
                                                                                    if (z2) {
                                                                                        file4 = file;
                                                                                        bufferInfo = bufferInfo;
                                                                                        mediaCodecCreateDecoderByType = mediaCodec;
                                                                                        z3 = z;
                                                                                    } else {
                                                                                        i12++;
                                                                                        if (i12 > 500) {
                                                                                            arrayList.add(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420247445278720L));
                                                                                            it = arrayList2.iterator();
                                                                                            while (it.hasNext()) {
                                                                                                ((Bitmap) it.next()).recycle();
                                                                                            }
                                                                                            mediaCodec.stop();
                                                                                            mediaCodec.release();
                                                                                            mediaExtractor.release();
                                                                                            file4 = file;
                                                                                        } else {
                                                                                            file4 = file;
                                                                                            bufferInfo = bufferInfo;
                                                                                            mediaCodecCreateDecoderByType = mediaCodec;
                                                                                            z3 = z;
                                                                                        }
                                                                                    }
                                                                                } catch (Exception e9) {
                                                                                    e = e9;
                                                                                }
                                                                            }
                                                                            z2 = false;
                                                                            iDequeueOutputBuffer = mediaCodecCreateDecoderByType.dequeueOutputBuffer(bufferInfo, 10000L);
                                                                            if (iDequeueOutputBuffer >= 0) {
                                                                                if ((bufferInfo.flags & 4) != 0) {
                                                                                    z = true;
                                                                                }
                                                                                if (bufferInfo.size > 0) {
                                                                                    bufferInfo = bufferInfo;
                                                                                } else {
                                                                                    bufferInfo = bufferInfo;
                                                                                }
                                                                                mediaCodecCreateDecoderByType.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                                                                mediaCodec = mediaCodecCreateDecoderByType;
                                                                            } else {
                                                                                bufferInfo = bufferInfo;
                                                                                if (iDequeueOutputBuffer == -2) {
                                                                                    MediaFormat outputFormat3 = mediaCodecCreateDecoderByType.getOutputFormat();
                                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420062761684992L);
                                                                                    ᛶᛷᛳᲈ r8 = ᛵᛷᛴ.ᲇᛸᛵᛶ(outputFormat3, integer, integer2);
                                                                                    str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420152955998208L) + outputFormat3 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420191610703872L) + r8;
                                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                                                                                    if (str.length() != 0) {
                                                                                        length = str.length();
                                                                                        i = 0;
                                                                                        while (i < length) {
                                                                                            MediaCodec mediaCodec5 = mediaCodecCreateDecoderByType;
                                                                                            i2 = i + 2000;
                                                                                            if (i2 > length) {
                                                                                                i2 = length;
                                                                                            }
                                                                                            String strSubstring8 = str.substring(i, i2);
                                                                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                                                                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring8);
                                                                                            i = i2;
                                                                                            mediaCodecCreateDecoderByType = mediaCodec5;
                                                                                        }
                                                                                    }
                                                                                    mediaCodec = mediaCodecCreateDecoderByType;
                                                                                    r16 = r8;
                                                                                } else {
                                                                                    mediaCodec = mediaCodecCreateDecoderByType;
                                                                                    if (z2) {
                                                                                        file4 = file;
                                                                                        bufferInfo = bufferInfo;
                                                                                        mediaCodecCreateDecoderByType = mediaCodec;
                                                                                        z3 = z;
                                                                                    } else {
                                                                                        i12++;
                                                                                        if (i12 > 500) {
                                                                                            arrayList.add(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420247445278720L));
                                                                                            it = arrayList2.iterator();
                                                                                            while (it.hasNext()) {
                                                                                                ((Bitmap) it.next()).recycle();
                                                                                            }
                                                                                            mediaCodec.stop();
                                                                                            mediaCodec.release();
                                                                                            mediaExtractor.release();
                                                                                            file4 = file;
                                                                                        } else {
                                                                                            file4 = file;
                                                                                            bufferInfo = bufferInfo;
                                                                                            mediaCodecCreateDecoderByType = mediaCodec;
                                                                                            z3 = z;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            z2 = true;
                                                                            if (z2) {
                                                                                file4 = file;
                                                                                bufferInfo = bufferInfo;
                                                                                mediaCodecCreateDecoderByType = mediaCodec;
                                                                                z3 = z;
                                                                            } else {
                                                                                i12++;
                                                                                if (i12 > 500) {
                                                                                    arrayList.add(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420247445278720L));
                                                                                    it = arrayList2.iterator();
                                                                                    while (it.hasNext()) {
                                                                                        ((Bitmap) it.next()).recycle();
                                                                                    }
                                                                                    mediaCodec.stop();
                                                                                    mediaCodec.release();
                                                                                    mediaExtractor.release();
                                                                                    file4 = file;
                                                                                } else {
                                                                                    file4 = file;
                                                                                    bufferInfo = bufferInfo;
                                                                                    mediaCodecCreateDecoderByType = mediaCodec;
                                                                                    z3 = z;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } catch (Exception e10) {
                                                                e = e10;
                                                                file4 = file4;
                                                                r17 = r17;
                                                            }
                                                        }
                                                    } catch (Exception e11) {
                                                        e = e11;
                                                        file4 = file4;
                                                        mediaCodecCreateDecoderByType = null;
                                                        r17 = r17;
                                                    }
                                                    r2 = null;
                                                    r18 = r17;
                                                }
                                            } catch (Exception e12) {
                                                e = e12;
                                                r17 = -940568317792256;
                                            }
                                        }
                                        break;
                                    } catch (Exception unused15) {
                                    }
                                } catch (Exception e13) {
                                    e = e13;
                                    j2 = -940667102040064L;
                                }
                                if (mediaCodecCreateDecoderByType != null) {
                                    mediaExtractor.release();
                                } else {
                                    mediaCodecCreateDecoderByType.release();
                                    r17 = r17;
                                    mediaExtractor.release();
                                }
                                r2 = null;
                                r18 = r17;
                            } catch (Throwable th7) {
                                th = th7;
                                mediaCodecCreateDecoderByType = null;
                            }
                            mediaCodecCreateDecoderByType = null;
                            r17 = r17;
                            Log.e(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420831560830976L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420913165209600L), e);
                            arrayList.add(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420981884686336L) + e.getClass().getSimpleName() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1421050604163072L) + e.getMessage());
                            file4.delete();
                            if (mediaCodecCreateDecoderByType != null) {
                                mediaCodecCreateDecoderByType.stop();
                            }
                        } else {
                            ᛴᲁᲀᛱ r9 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                            String str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1419130753781760L);
                            r9.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(str8);
                            arrayList.add(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1419173703454720L));
                            file4 = file4;
                            j2 = -940667102040064L;
                            r18 = -940568317792256;
                            j = -940602677530624L;
                        }
                        if (r2 != null) {
                            r6 = r2;
                        } else {
                            str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1418885940645888L);
                            if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(j2, str2, r18) != 0) {
                                length2 = str2.length();
                                i3 = 0;
                                while (i3 < length2) {
                                    i4 = i3 + 2000;
                                    if (i4 > length2) {
                                        i4 = length2;
                                    }
                                    String strSubstring9 = str2.substring(i3, i4);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring9);
                                    i3 = i4;
                                }
                            }
                            r0 = r1.ᛶᛴᛵᲁ(absolutePath, file4, arrayList);
                            if (r0 != null) {
                                r6 = r0;
                            } else {
                                str3 = ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(arrayList, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1419070624239616L), null, null, null, 62);
                                if (str3.length() == 0) {
                                    str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1419083509141504L);
                                }
                                r6 = new ᲀᛳᛱᛸ(null, 0, 6, str3, false);
                            }
                        }
                    }
                    break;
                } else {
                    r6 = new ᲀᛳᛱᛸ(null, 0, 6, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1418722731888640L).concat(absolutePath), false);
                }
                str4 = r6.ᛸᛲᛵᲁ;
                if (r6.ᛶᛴᛵᲁ) {
                    return null;
                }
                return (str4 != null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4)) ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-603366140416000L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-603413385056256L).concat(str4);
            case 1:
                return ᛵᛷᛶ(obj);
            case 2:
                return ᛸᛳᛶᲁ(obj);
            case 3:
                File file5 = (File) this.ᛷᲈᛸᲀ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᲇᲈᲀᛸ r10 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                ᲇᲈᲀᛸ.ᛶᛴᛵᲁ((File) r3.ᛴᛱᛲᛵ, file5);
                return null;
            default:
                File file6 = (File) this.ᛷᲈᛸᲀ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᲇᲈᲀᛸ r11 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                ᲇᲈᲀᛸ.ᛶᛴᛵᲁ((File) r3.ᛴᛱᛲᛵ, file6);
                return null;
        }
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) throws Throwable {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r2 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        File file = (File) obj;
        ᛲᛲᛷ r5 = (ᛲᛲᛷ) obj2;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᛸᛴ) ᲁᲈᛳᛸ(file, r5)).ᛲᛴᲁᛷ(r2);
            case 1:
                return ((ᛸᛴ) ᲁᲈᛳᛸ(file, r5)).ᛲᛴᲁᛷ(r2);
            case 2:
                return ((ᛸᛴ) ᲁᲈᛳᛸ(file, r5)).ᛲᛴᲁᛷ(r2);
            case 3:
                ((ᛸᛴ) ᲁᲈᛳᛸ(file, r5)).ᛲᛴᲁᛷ(r2);
                return null;
            default:
                ((ᛸᛴ) ᲁᲈᛳᛸ(file, r5)).ᛲᛴᲁᛷ(r2);
                return null;
        }
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r4) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛶᲀᛳᛲ r2 = this.ᲁᲈᛳᛸ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛸᛴ r0 = new ᛸᛴ(r2, r4, (byte) 0);
                r0.ᛷᲈᛸᲀ = obj;
                return r0;
            case 1:
                ᛸᛴ r1 = new ᛸᛴ(r2, r4, (byte) 1);
                r1.ᛷᲈᛸᲀ = obj;
                return r1;
            case 2:
                ᛸᛴ r3 = new ᛸᛴ(r2, r4, (byte) 2);
                r3.ᛷᲈᛸᲀ = obj;
                return r3;
            case 3:
                ᛸᛴ r5 = new ᛸᛴ(r2, r4, (byte) 3);
                r5.ᛷᲈᛸᲀ = obj;
                return r5;
            default:
                ᛸᛴ r6 = new ᛸᛴ(r2, r4, (byte) 4);
                r6.ᛷᲈᛸᲀ = obj;
                return r6;
        }
    }
}
