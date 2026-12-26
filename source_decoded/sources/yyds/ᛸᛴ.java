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
/* JADX INFO: loaded from: classes_strings_decoded.dex */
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
        r6.getClass();
        ᲈᲀᛲᲀ r5 = ᛶᲀᛸᛵ.ᲈᛵᲇᛶ(absolutePath);
        if (r5 == null) {
            return "HEIF 解码失败";
        }
        Bitmap bitmap = r5.ᛶᛴᛵᲁ;
        boolean z = r5.ᲇᛲᛲᛳ;
        if (r5.ᲈᛵᲇᛶ && !z) {
            bitmap.recycle();
            return "HEIF Alpha 辅助图解码失败";
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                boolean zCompress = bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                fileOutputStream.close();
                bitmap.recycle();
                String str = "HEIF alpha 合成=" + z;
                if (str.length() != 0) {
                    int length = str.length();
                    int i = 0;
                    while (i < length) {
                        int i2 = i + 2000;
                        if (i2 > length) {
                            i2 = length;
                        }
                        String strSubstring = str.substring(i, i2);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                        i = i2;
                    }
                }
                if (zCompress) {
                    return null;
                }
                return "HEIF 写入 PNG 失败";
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
        String absolutePath2 = file.getAbsolutePath();
        File file2 = new File(absolutePath);
        if (file2.exists()) {
            if (absolutePath2 == null) {
                absolutePath2 = new File(file2.getParentFile(), ᲁᲇᲈᛷ.ᲀᲈᛳᲁ(file2).concat(".gif")).getPath();
            }
            File file3 = new File(absolutePath2);
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(file3.getAbsolutePath(), file2.getAbsolutePath())) {
                r3 = new ᛲᛶᲀᛱ(false, null, 0, 0, 0, false, "输出路径与输入路径相同，拒绝覆盖输入文件: " + absolutePath2, 62);
            } else {
                File parentFile = file3.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                try {
                    r3 = r13.ᛶᛴᛵᲁ(file2, file3);
                } catch (Throwable th) {
                    Log.e("WebpToGifConverter", "转换异常", th);
                    file3.delete();
                    r3 = new ᛲᛶᲀᛱ(false, null, 0, 0, 0, false, "转换异常: " + th.getClass().getSimpleName() + ": " + th.getMessage(), 62);
                }
            }
        } else {
            r3 = new ᛲᛶᲀᛱ(false, null, 0, 0, 0, false, "输入文件不存在: ".concat(absolutePath), 62);
        }
        if (r3.ᛶᛴᛵᲁ) {
            return null;
        }
        return "WebP转GIF失败: " + r3.ᛲᛲᛸᲈ;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0319 A[Catch: Exception -> 0x041c, all -> 0x0628, TryCatch #6 {all -> 0x0628, blocks: (B:42:0x016c, B:44:0x017f, B:46:0x0189, B:48:0x0198, B:83:0x029c, B:90:0x02be, B:92:0x02c4, B:112:0x0313, B:114:0x0319, B:117:0x0321, B:119:0x0325, B:127:0x033d, B:130:0x0342, B:133:0x034e, B:135:0x0354, B:136:0x0359, B:138:0x035f, B:126:0x0337, B:142:0x036e, B:249:0x0578, B:102:0x02fb), top: B:316:0x016c }] */
    /* JADX WARN: Code duplicated, block: B:116:0x031f  */
    /* JADX WARN: Code duplicated, block: B:137:0x035d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0369  */
    /* JADX WARN: Code duplicated, block: B:142:0x036e A[Catch: Exception -> 0x041c, all -> 0x0628, TRY_LEAVE, TryCatch #6 {all -> 0x0628, blocks: (B:42:0x016c, B:44:0x017f, B:46:0x0189, B:48:0x0198, B:83:0x029c, B:90:0x02be, B:92:0x02c4, B:112:0x0313, B:114:0x0319, B:117:0x0321, B:119:0x0325, B:127:0x033d, B:130:0x0342, B:133:0x034e, B:135:0x0354, B:136:0x0359, B:138:0x035f, B:126:0x0337, B:142:0x036e, B:249:0x0578, B:102:0x02fb), top: B:316:0x016c }] */
    /* JADX WARN: Code duplicated, block: B:145:0x03b1 A[Catch: all -> 0x03d7, Exception -> 0x03dc, TRY_LEAVE, TryCatch #35 {Exception -> 0x03dc, all -> 0x03d7, blocks: (B:143:0x03a5, B:145:0x03b1), top: B:360:0x03a5 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:150:0x03be  */
    /* JADX WARN: Code duplicated, block: B:159:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:167:0x0408 A[Catch: all -> 0x0543, Exception -> 0x0545, LOOP:6: B:165:0x0402->B:167:0x0408, LOOP_END, TryCatch #23 {all -> 0x0543, blocks: (B:162:0x03f3, B:164:0x03f9, B:165:0x0402, B:167:0x0408, B:151:0x03bf, B:171:0x041f, B:173:0x0445, B:175:0x044c, B:178:0x0451, B:179:0x0462, B:181:0x0468, B:186:0x047a, B:188:0x0483, B:190:0x0486, B:195:0x0490, B:196:0x0495, B:199:0x049f, B:200:0x04a3, B:202:0x04a9, B:204:0x04b5, B:206:0x04bb, B:208:0x04c5, B:213:0x0516, B:218:0x0527, B:219:0x052b, B:221:0x0531, B:222:0x053b), top: B:345:0x03f3 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x0412 A[LOOP:5: B:86:0x02b2->B:168:0x0412, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:253:0x05b3 A[Catch: Exception -> 0x05b6, TRY_ENTER, TRY_LEAVE, TryCatch #7 {Exception -> 0x05b6, blocks: (B:253:0x05b3, B:215:0x0521), top: B:318:0x0162 }] */
    /* JADX WARN: Code duplicated, block: B:257:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:258:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:260:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:262:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:264:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:268:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:269:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:271:0x0601  */
    /* JADX WARN: Code duplicated, block: B:275:0x0614 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x0616  */
    /* JADX WARN: Code duplicated, block: B:277:0x0618  */
    /* JADX WARN: Code duplicated, block: B:306:0x062b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:324:0x0630 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:329:0x05ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:345:0x03f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:354:0x05b6 A[EXC_TOP_SPLITTER, PHI: r4 r17 r19
  0x05b6: PHI (r4v5 java.io.File) = (r4v4 java.io.File), (r4v10 java.io.File), (r4v11 java.io.File), (r4v12 java.io.File) binds: [B:298:0x05b6, B:317:0x05b6, B:252:0x05b1, B:239:0x0557] A[DONT_GENERATE, DONT_INLINE]
  0x05b6: PHI (r17v2 ??) = (r17v1 ??), (r17v6 ??), (r17v7 ??), (r17v8 ??) binds: [B:298:0x05b6, B:317:0x05b6, B:252:0x05b1, B:239:0x0557] A[DONT_GENERATE, DONT_INLINE]
  0x05b6: PHI (r19v1 long) = (r19v6 long), (r19v6 long), (r19v7 long), (r19v9 long) binds: [B:298:0x05b6, B:317:0x05b6, B:252:0x05b1, B:239:0x0557] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:364:0x05d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:376:0x03f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:378:0x03e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:381:0x03bf A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:142:0x036e, please report this as an issue */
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
    /* JADX WARN: Type inference failed for: r9v11, types: [long] */
    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) throws Throwable {
        long j;
        ?? r17;
        long j2;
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
        ᲀᛳᛱᛸ r0;
        String str2;
        ᲀᛳᛱᛸ r6;
        int length2;
        int i3;
        int i4;
        String str3;
        byte b = this.ᲀᛵᛵᲁ;
        ᲀᛳᛱᛸ r2 = null;
        r2 = null;
        MediaCodec mediaCodecCreateDecoderByType = null;
        MediaCodec mediaCodec2 = null;
        ᛶᲀᛳᛲ r3 = this.ᲁᲈᛳᛸ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                File file2 = (File) this.ᛷᲈᛸᲀ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᛵᛷᛴ r1 = new ᛵᛷᛴ();
                String absolutePath = ((File) r3.ᛴᛱᛲᛵ).getAbsolutePath();
                String absolutePath2 = file2.getAbsolutePath();
                File file3 = new File(absolutePath);
                if (file3.exists()) {
                    if (absolutePath2 == null) {
                        absolutePath2 = new File(file3.getParentFile(), ᲁᲇᲈᛷ.ᲀᲈᛳᲁ(file3).concat(".gif")).getPath();
                    }
                    File file4 = new File(absolutePath2);
                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(file4.getAbsolutePath(), file3.getAbsolutePath())) {
                        r6 = new ᲀᛳᛱᛸ(null, 0, 6, "输出路径与输入路径相同，拒绝覆盖输入文件: " + absolutePath2, false);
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
                        if (r4 == null) {
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ("HEIF 解析失败");
                            arrayList.add("MediaCodec: HEIF 容器解析失败");
                            file4 = file4;
                            j2 = -940667102040064L;
                            r18 = -940568317792256;
                            j = -940602677530624L;
                        } else {
                            int[] iArr = (int[]) r4.ᲈᛵᲇᛶ;
                            int i6 = r4.ᛶᛴᛵᲁ;
                            j = -940602677530624L;
                            StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1419276782669824L));
                            ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, i6, -1419328322277376L);
                            sb.append(r4.ᲇᛲᛲᛳ);
                            sb.append('x');
                            ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, r4.ᛸᛲᛵᲁ, -1419349797113856L);
                            sb.append(iArr.length == 0 ? null : Integer.valueOf(iArr[0]));
                            sb.append("ms");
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
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        if (mediaCodec2 != null) {
                                                            try {
                                                                mediaCodec2.stop();
                                                                break;
                                                            } catch (Exception unused) {
                                                            }
                                                        }
                                                        if (mediaCodec2 != null) {
                                                            try {
                                                                mediaCodec2.release();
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
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    j2 = j3;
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
                                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ("未找到视频/图片轨道");
                                                arrayList.add("MediaCodec: 未找到视频/图片轨道");
                                            } catch (Exception e3) {
                                                e = e3;
                                                mediaCodecCreateDecoderByType = null;
                                                r17 = r17;
                                                Log.e(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420831560830976L), "MediaCodec 转换异常", e);
                                                arrayList.add("MediaCodec: 异常 " + e.getClass().getSimpleName() + ": " + e.getMessage());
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
                                                    if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(j2, "MediaCodec 方案失败，回退到 MediaMetadataRetriever", r18) != 0) {
                                                        length2 = "MediaCodec 方案失败，回退到 MediaMetadataRetriever".length();
                                                        i3 = 0;
                                                        while (i3 < length2) {
                                                            i4 = i3 + 2000;
                                                            if (i4 > length2) {
                                                                i4 = length2;
                                                            }
                                                            String strSubstring2 = "MediaCodec 方案失败，回退到 MediaMetadataRetriever".substring(i3, i4);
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
                                                        str2 = ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(arrayList, "; ", null, null, null, 62);
                                                        if (str2.length() == 0) {
                                                            str2 = "转换失败（原因未知）";
                                                        }
                                                        r6 = new ᲀᛳᛱᛸ(null, 0, 6, str2, false);
                                                    }
                                                }
                                                str3 = r6.ᛸᛲᛵᲁ;
                                                if (r6.ᛶᛴᛵᲁ) {
                                                    return null;
                                                }
                                                if (str3 != null) {
                                                }
                                            }
                                            try {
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
                                                        String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1419783588810752L) + string3 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1419826538483712L) + integer + 'x' + integer2;
                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                                                        if (str4.length() != 0) {
                                                            int length4 = str4.length();
                                                            while (true) {
                                                                int i10 = i5;
                                                                if (i10 < length4) {
                                                                    i5 = i10 + 2000;
                                                                    if (i5 > length4) {
                                                                        i5 = length4;
                                                                    }
                                                                    String strSubstring3 = str4.substring(i10, i5);
                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring3);
                                                                }
                                                            }
                                                        }
                                                        if (((long) i6) * ((long) integer2) * ((long) integer) > 64000000) {
                                                            arrayList.add("图像过大: " + integer + 'x' + integer2 + " × " + i6 + " 帧，超过内存上限（64000000 像素）");
                                                            try {
                                                                mediaExtractor.release();
                                                                break;
                                                            } catch (Exception unused7) {
                                                            }
                                                            file4 = file4;
                                                        } else {
                                                            mediaExtractor.selectTrack(i9);
                                                            trackFormat.setInteger("color-format", 2135033992);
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
                                                                            String str5 = "MediaCodec 解码完成: " + i11 + " 帧";
                                                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                                                                            if (str5.length() != 0) {
                                                                                int length5 = str5.length();
                                                                                int i13 = 0;
                                                                                while (i13 < length5) {
                                                                                    int i14 = i13 + 2000;
                                                                                    if (i14 > length5) {
                                                                                        i14 = length5;
                                                                                    }
                                                                                    String strSubstring4 = str5.substring(i13, i14);
                                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                                                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring4);
                                                                                    i13 = i14;
                                                                                }
                                                                            }
                                                                            if (arrayList2.isEmpty()) {
                                                                                arrayList.add("MediaCodec: 解码结果为 0 帧");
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
                                                                                            Log.d("HeifToGifConverter", "GIF 转换成功: " + file4.getPath() + " (" + file4.length() + " bytes, " + size2 + " 帧)");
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
                                                                                            arrayList.add("MediaCodec: GIF 编码失败");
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
                                                                                    Log.e(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420831560830976L), "MediaCodec 转换异常", e);
                                                                                    arrayList.add("MediaCodec: 异常 " + e.getClass().getSimpleName() + ": " + e.getMessage());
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
                                                                                        if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(j2, "MediaCodec 方案失败，回退到 MediaMetadataRetriever", r18) != 0) {
                                                                                            length2 = "MediaCodec 方案失败，回退到 MediaMetadataRetriever".length();
                                                                                            i3 = 0;
                                                                                            while (i3 < length2) {
                                                                                                i4 = i3 + 2000;
                                                                                                if (i4 > length2) {
                                                                                                    i4 = length2;
                                                                                                }
                                                                                                String strSubstring5 = "MediaCodec 方案失败，回退到 MediaMetadataRetriever".substring(i3, i4);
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
                                                                                            str2 = ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(arrayList, "; ", null, null, null, 62);
                                                                                            if (str2.length() == 0) {
                                                                                                str2 = "转换失败（原因未知）";
                                                                                            }
                                                                                            r6 = new ᲀᛳᛱᛸ(null, 0, 6, str2, false);
                                                                                        }
                                                                                    }
                                                                                    str3 = r6.ᛸᛲᛵᲁ;
                                                                                    if (r6.ᛶᛴᛵᲁ) {
                                                                                        return null;
                                                                                    }
                                                                                    if (str3 != null) {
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
                                                                                            MediaCodec mediaCodec3 = mediaCodecCreateDecoderByType;
                                                                                            try {
                                                                                                mediaCodec3.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, mediaExtractor.getSampleTime(), 0);
                                                                                                mediaCodecCreateDecoderByType = mediaCodec3;
                                                                                                mediaExtractor.advance();
                                                                                            } catch (Exception e5) {
                                                                                                e = e5;
                                                                                                mediaCodecCreateDecoderByType = mediaCodec3;
                                                                                                file4 = file;
                                                                                                r17 = r17;
                                                                                                Log.e(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420831560830976L), "MediaCodec 转换异常", e);
                                                                                                arrayList.add("MediaCodec: 异常 " + e.getClass().getSimpleName() + ": " + e.getMessage());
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
                                                                                            MediaCodec mediaCodec4 = mediaCodecCreateDecoderByType;
                                                                                            try {
                                                                                                try {
                                                                                                    mediaCodec4.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                                                                                                    mediaCodecCreateDecoderByType = mediaCodec4;
                                                                                                    z4 = true;
                                                                                                } catch (Exception e6) {
                                                                                                    e = e6;
                                                                                                    file4 = file;
                                                                                                    mediaCodecCreateDecoderByType = mediaCodec4;
                                                                                                    r17 = r17;
                                                                                                    Log.e(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420831560830976L), "MediaCodec 转换异常", e);
                                                                                                    arrayList.add("MediaCodec: 异常 " + e.getClass().getSimpleName() + ": " + e.getMessage());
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
                                                                                                mediaCodec2 = mediaCodec4;
                                                                                                if (mediaCodec2 != null) {
                                                                                                    mediaCodec2.stop();
                                                                                                    break;
                                                                                                }
                                                                                                if (mediaCodec2 != null) {
                                                                                                    mediaCodec2.release();
                                                                                                    break;
                                                                                                }
                                                                                                mediaExtractor.release();
                                                                                                throw th;
                                                                                            }
                                                                                        }
                                                                                        z2 = true;
                                                                                    }
                                                                                    iDequeueOutputBuffer = mediaCodecCreateDecoderByType.dequeueOutputBuffer(bufferInfo, 10000L);
                                                                                    if (iDequeueOutputBuffer < 0) {
                                                                                        bufferInfo = bufferInfo;
                                                                                        if (iDequeueOutputBuffer == -2) {
                                                                                            MediaFormat outputFormat2 = mediaCodecCreateDecoderByType.getOutputFormat();
                                                                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420062761684992L);
                                                                                            ᛶᛷᛳᲈ r5 = ᛵᛷᛴ.ᲇᛸᛵᛶ(outputFormat2, integer, integer2);
                                                                                            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420152955998208L) + outputFormat2 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420191610703872L) + r5;
                                                                                            try {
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
                                                                                                        String strSubstring6 = str.substring(i, i2);
                                                                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                                                                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                                                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring6);
                                                                                                        i = i2;
                                                                                                        mediaCodecCreateDecoderByType = mediaCodec5;
                                                                                                    }
                                                                                                }
                                                                                                mediaCodec = mediaCodecCreateDecoderByType;
                                                                                                r16 = r5;
                                                                                            } catch (Exception e7) {
                                                                                                e = e7;
                                                                                                mediaCodec = mediaCodecCreateDecoderByType;
                                                                                                file4 = file;
                                                                                                mediaCodecCreateDecoderByType = mediaCodec;
                                                                                                r17 = r17;
                                                                                                Log.e(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420831560830976L), "MediaCodec 转换异常", e);
                                                                                                arrayList.add("MediaCodec: 异常 " + e.getClass().getSimpleName() + ": " + e.getMessage());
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
                                                                                                    if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(j2, "MediaCodec 方案失败，回退到 MediaMetadataRetriever", r18) != 0) {
                                                                                                        length2 = "MediaCodec 方案失败，回退到 MediaMetadataRetriever".length();
                                                                                                        i3 = 0;
                                                                                                        while (i3 < length2) {
                                                                                                            i4 = i3 + 2000;
                                                                                                            if (i4 > length2) {
                                                                                                                i4 = length2;
                                                                                                            }
                                                                                                            String strSubstring7 = "MediaCodec 方案失败，回退到 MediaMetadataRetriever".substring(i3, i4);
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
                                                                                                        str2 = ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(arrayList, "; ", null, null, null, 62);
                                                                                                        if (str2.length() == 0) {
                                                                                                            str2 = "转换失败（原因未知）";
                                                                                                        }
                                                                                                        r6 = new ᲀᛳᛱᛸ(null, 0, 6, str2, false);
                                                                                                    }
                                                                                                }
                                                                                                str3 = r6.ᛸᛲᛵᲁ;
                                                                                                if (r6.ᛶᛴᛵᲁ) {
                                                                                                    return null;
                                                                                                }
                                                                                                if (str3 != null) {
                                                                                                }
                                                                                            } catch (Throwable th4) {
                                                                                                th = th4;
                                                                                                mediaCodec = mediaCodecCreateDecoderByType;
                                                                                                mediaCodec2 = mediaCodec;
                                                                                                if (mediaCodec2 != null) {
                                                                                                    mediaCodec2.stop();
                                                                                                    break;
                                                                                                }
                                                                                                if (mediaCodec2 != null) {
                                                                                                    mediaCodec2.release();
                                                                                                    break;
                                                                                                }
                                                                                                mediaExtractor.release();
                                                                                                throw th;
                                                                                            }
                                                                                            break;
                                                                                        } else {
                                                                                            mediaCodec = mediaCodecCreateDecoderByType;
                                                                                            if (!z2) {
                                                                                                try {
                                                                                                    try {
                                                                                                        i12++;
                                                                                                        if (i12 > 500) {
                                                                                                            arrayList.add("MediaCodec: 解码器长时间无响应，已放弃");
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
                                                                                                    } catch (Throwable th5) {
                                                                                                        th = th5;
                                                                                                        mediaCodec2 = mediaCodec;
                                                                                                        if (mediaCodec2 != null) {
                                                                                                            mediaCodec2.stop();
                                                                                                            break;
                                                                                                        }
                                                                                                        if (mediaCodec2 != null) {
                                                                                                            mediaCodec2.release();
                                                                                                            break;
                                                                                                        }
                                                                                                        mediaExtractor.release();
                                                                                                        throw th;
                                                                                                    }
                                                                                                } catch (Exception e8) {
                                                                                                    e = e8;
                                                                                                    file4 = file;
                                                                                                    mediaCodecCreateDecoderByType = mediaCodec;
                                                                                                    r17 = r17;
                                                                                                    Log.e(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420831560830976L), "MediaCodec 转换异常", e);
                                                                                                    arrayList.add("MediaCodec: 异常 " + e.getClass().getSimpleName() + ": " + e.getMessage());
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
                                                                                            } else {
                                                                                                file4 = file;
                                                                                                bufferInfo = bufferInfo;
                                                                                                mediaCodecCreateDecoderByType = mediaCodec;
                                                                                                z3 = z;
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        if ((bufferInfo.flags & 4) != 0) {
                                                                                            z = true;
                                                                                        }
                                                                                        if (bufferInfo.size > 0 || (outputImage = mediaCodecCreateDecoderByType.getOutputImage(iDequeueOutputBuffer)) == null) {
                                                                                            bufferInfo = bufferInfo;
                                                                                        } else {
                                                                                            if (r16 == null) {
                                                                                                try {
                                                                                                    outputFormat = mediaCodecCreateDecoderByType.getOutputFormat();
                                                                                                } catch (Throwable th6) {
                                                                                                    outputFormat = new ᛴᲇᛴᛶ(th6);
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
                                                                                    }
                                                                                    z2 = true;
                                                                                    if (!z2) {
                                                                                        file4 = file;
                                                                                        bufferInfo = bufferInfo;
                                                                                        mediaCodecCreateDecoderByType = mediaCodec;
                                                                                        z3 = z;
                                                                                    } else {
                                                                                        i12++;
                                                                                        if (i12 > 500) {
                                                                                            arrayList.add("MediaCodec: 解码器长时间无响应，已放弃");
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
                                                                            if (iDequeueOutputBuffer < 0) {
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
                                                                                    ᛶᛷᛳᲈ r7 = ᛵᛷᛴ.ᲇᛸᛵᛶ(outputFormat3, integer, integer2);
                                                                                    str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420152955998208L) + outputFormat3 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420191610703872L) + r7;
                                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                                                                                    if (str.length() != 0) {
                                                                                        length = str.length();
                                                                                        i = 0;
                                                                                        while (i < length) {
                                                                                            MediaCodec mediaCodec6 = mediaCodecCreateDecoderByType;
                                                                                            i2 = i + 2000;
                                                                                            if (i2 > length) {
                                                                                                i2 = length;
                                                                                            }
                                                                                            String strSubstring8 = str.substring(i, i2);
                                                                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                                                                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring8);
                                                                                            i = i2;
                                                                                            mediaCodecCreateDecoderByType = mediaCodec6;
                                                                                        }
                                                                                    }
                                                                                    mediaCodec = mediaCodecCreateDecoderByType;
                                                                                    r16 = r7;
                                                                                } else {
                                                                                    mediaCodec = mediaCodecCreateDecoderByType;
                                                                                    if (!z2) {
                                                                                        file4 = file;
                                                                                        bufferInfo = bufferInfo;
                                                                                        mediaCodecCreateDecoderByType = mediaCodec;
                                                                                        z3 = z;
                                                                                    } else {
                                                                                        i12++;
                                                                                        if (i12 > 500) {
                                                                                            arrayList.add("MediaCodec: 解码器长时间无响应，已放弃");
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
                                                                            if (!z2) {
                                                                                file4 = file;
                                                                                bufferInfo = bufferInfo;
                                                                                mediaCodecCreateDecoderByType = mediaCodec;
                                                                                z3 = z;
                                                                            } else {
                                                                                i12++;
                                                                                if (i12 > 500) {
                                                                                    arrayList.add("MediaCodec: 解码器长时间无响应，已放弃");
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
                                    mediaCodec2 = null;
                                }
                                mediaCodecCreateDecoderByType = null;
                                r17 = r17;
                                Log.e(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1420831560830976L), "MediaCodec 转换异常", e);
                                arrayList.add("MediaCodec: 异常 " + e.getClass().getSimpleName() + ": " + e.getMessage());
                                file4.delete();
                                if (mediaCodecCreateDecoderByType != null) {
                                    mediaCodecCreateDecoderByType.stop();
                                }
                                break;
                            } catch (Exception unused15) {
                            }
                        }
                        if (r2 != null) {
                            r6 = r2;
                        } else {
                            if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(j2, "MediaCodec 方案失败，回退到 MediaMetadataRetriever", r18) != 0) {
                                length2 = "MediaCodec 方案失败，回退到 MediaMetadataRetriever".length();
                                i3 = 0;
                                while (i3 < length2) {
                                    i4 = i3 + 2000;
                                    if (i4 > length2) {
                                        i4 = length2;
                                    }
                                    String strSubstring9 = "MediaCodec 方案失败，回退到 MediaMetadataRetriever".substring(i3, i4);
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
                                str2 = ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(arrayList, "; ", null, null, null, 62);
                                if (str2.length() == 0) {
                                    str2 = "转换失败（原因未知）";
                                }
                                r6 = new ᲀᛳᛱᛸ(null, 0, 6, str2, false);
                            }
                        }
                    }
                } else {
                    r6 = new ᲀᛳᛱᛸ(null, 0, 6, "输入文件不存在: ".concat(absolutePath), false);
                }
                str3 = r6.ᛸᛲᛵᲁ;
                if (r6.ᛶᛴᛵᲁ) {
                    return null;
                }
                return (str3 != null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str3)) ? "HEIF转GIF失败" : "HEIF转GIF失败: ".concat(str3);
            case 1:
                return ᛵᛷᛶ(obj);
            case 2:
                return ᛸᛳᛶᲁ(obj);
            case 3:
                File file5 = (File) this.ᛷᲈᛸᲀ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᲇᲈᲀᛸ r8 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                ᲇᲈᲀᛸ.ᛶᛴᛵᲁ((File) r3.ᛴᛱᛲᛵ, file5);
                return null;
            default:
                File file6 = (File) this.ᛷᲈᛸᲀ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᲇᲈᲀᛸ r9 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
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
