package yyds;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.media.MediaMuxer;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᲇᛸᲇ {
    public static final ᛶᲇᛸᲇ ᛶᛴᛵᲁ = new ᛶᲇᛸᲇ();

    public static final int ᛲᛲᛸᲈ(MediaCodec mediaCodec, MediaCodec.BufferInfo bufferInfo, ᲇᲇᛱᛱ r6, ᛷᛷᛳᛸ r7, MediaMuxer mediaMuxer, ᲇᲇᛱᛱ r9) {
        for (int i = 0; i < 500; i++) {
            int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(10000L);
            if (iDequeueInputBuffer >= 0) {
                return iDequeueInputBuffer;
            }
            ᛴᛱᛲᛵ(mediaCodec, bufferInfo, r6, r7, mediaMuxer, r9);
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("音频编码器无响应");
        return 0;
    }

    public static final boolean ᛴᛱᛲᛵ(MediaCodec mediaCodec, MediaCodec.BufferInfo bufferInfo, ᲇᲇᛱᛱ r8, ᛷᛷᛳᛸ r9, MediaMuxer mediaMuxer, ᲇᲇᛱᛱ r11) {
        boolean z = false;
        while (true) {
            int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer != -2) {
                if (iDequeueOutputBuffer == -1) {
                    return z;
                }
                if (iDequeueOutputBuffer < 0) {
                    continue;
                } else {
                    ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(iDequeueOutputBuffer);
                    if (outputBuffer == null) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("无法读取编码输出");
                        return false;
                    }
                    if (bufferInfo.size > 0 && (bufferInfo.flags & 2) == 0) {
                        if (!r8.ᛴᛱᛲᛵ) {
                            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("复用器尚未启动");
                            return false;
                        }
                        outputBuffer.position(bufferInfo.offset);
                        outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                        mediaMuxer.writeSampleData(r9.ᛴᛱᛲᛵ, outputBuffer, bufferInfo);
                    }
                    if ((bufferInfo.flags & 4) != 0) {
                        r11.ᛴᛱᛲᛵ = true;
                    }
                    mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                }
            } else {
                if (r8.ᛴᛱᛲᛵ) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("编码输出格式重复变更");
                    return false;
                }
                r9.ᛴᛱᛲᛵ = mediaMuxer.addTrack(mediaCodec.getOutputFormat());
                mediaMuxer.start();
                r8.ᛴᛱᛲᛵ = true;
            }
            z = true;
        }
    }

    public static long ᛸᛲᛵᲁ(File file) {
        Long l;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
            return (strExtractMetadata == null || (l = ᲇᛱᛴᛱ.ᛶᛵ(10, strExtractMetadata)) == null) ? 0L : l.longValue();
        } finally {
            try {
                mediaMetadataRetriever.release();
            } catch (Throwable unused) {
            }
        }
    }

    public static final void ᲁᲈᲁᛶ(int i, ᲀᛴᛳᛷ r16, MediaCodec mediaCodec, int i2, MediaCodec.BufferInfo bufferInfo, ᲇᲇᛱᛱ r20, ᛷᛷᛳᛸ r21, MediaMuxer mediaMuxer, ᲇᲇᛱᛱ r23, ByteBuffer byteBuffer, int i3, int i4, long j) {
        long jMax = Math.max(r16.ᛴᛱᛲᛵ, j);
        int i5 = i4 - (i4 % i);
        int i6 = i3;
        while (i5 > 0) {
            int i7 = ᛲᛲᛸᲈ(mediaCodec, bufferInfo, r20, r21, mediaMuxer, r23);
            ByteBuffer inputBuffer = mediaCodec.getInputBuffer(i7);
            if (inputBuffer == null) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("无法读取编码输入");
                return;
            }
            inputBuffer.clear();
            int iMin = (Math.min(i5, inputBuffer.capacity()) / i) * i;
            if (iMin <= 0) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("编码输入缓冲区无效");
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            byteBufferDuplicate.position(i6);
            i6 += iMin;
            byteBufferDuplicate.limit(i6);
            inputBuffer.put(byteBufferDuplicate);
            mediaCodec.queueInputBuffer(i7, 0, iMin, jMax, 0);
            jMax += (((long) (iMin / i)) * 1000000) / ((long) i2);
            r16.ᛴᛱᛲᛵ = jMax;
            i5 -= iMin;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 16451. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static yyds.ᛳᛴᛵᛴ ᲇᛸᛵᛶ(yyds.ᛶᲇᛸᲇ r36, java.io.File r37, java.io.File r38, long r39, long r41, int r43) {
        /*
            Method dump skipped, instruction units count: 1645
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yyds.ᛶᲇᛸᲇ.ᲇᛸᛵᛶ(yyds.ᛶᲇᛸᲇ, java.io.File, java.io.File, long, long, int):yyds.ᛳᛴᛵᛴ");
    }

    public static Integer ᲈᛵᲇᛶ(MediaExtractor mediaExtractor) {
        Object next;
        Iterator it = ᛲᛸᛸᛲ.ᛸᛴᲈᛳ(0, mediaExtractor.getTrackCount()).iterator();
        while (true) {
            ᲈᲈᛵᛱ r2 = (ᲈᲈᛵᛱ) it;
            if (!r2.ᲁᲈᲁᛶ) {
                next = null;
                break;
            }
            next = r2.next();
            String string = mediaExtractor.getTrackFormat(((Number) next).intValue()).getString("mime");
            if (string != null && ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(string, "audio/", false)) {
                break;
            }
        }
        return (Integer) next;
    }

    public static File ᛶᛴᛵᲁ(Context context) {
        return new File(context.getCacheDir(), "comment_audio_" + System.currentTimeMillis() + ".m4a");
    }

    public static ᛳᛴᛸ ᲇᛲᛲᛳ(File file) {
        Long lValueOf;
        long jLongValue;
        ᛳᛴᛸ r1 = null;
        if (!file.isFile() || !file.canRead()) {
            return null;
        }
        MediaExtractor mediaExtractor = new MediaExtractor();
        try {
            try {
                mediaExtractor.setDataSource(file.getAbsolutePath());
                Integer num = ᲈᛵᲇᛶ(mediaExtractor);
                if (num == null) {
                    return null;
                }
                MediaFormat trackFormat = mediaExtractor.getTrackFormat(num.intValue());
                String string = trackFormat.getString("mime");
                if (string == null) {
                    return null;
                }
                String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-929448647462912L);
                if (trackFormat.containsKey(str)) {
                    lValueOf = Long.valueOf(trackFormat.getLong(str));
                } else {
                    lValueOf = null;
                }
                if (lValueOf != null) {
                    jLongValue = lValueOf.longValue() / 1000;
                } else {
                    jLongValue = ᛸᛲᛵᲁ(file);
                }
                if (jLongValue > 0) {
                    r1 = new ᛳᛴᛸ(jLongValue, string);
                }
                return r1;
            } finally {
                try {
                    mediaExtractor.release();
                } catch (Throwable unused) {
                }
            }
        } catch (Exception e) {
            String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-929495892103168L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str2, e);
        }
    }
}
