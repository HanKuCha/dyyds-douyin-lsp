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
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᲇᛸᲇ {
    public static final ᛶᲇᛸᲇ ᛶᛴᛵᲁ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-931252533727232L);
        ᛶᛴᛵᲁ = new ᛶᲇᛸᲇ();
    }

    public static final int ᛲᛲᛸᲈ(MediaCodec mediaCodec, MediaCodec.BufferInfo bufferInfo, ᲇᲇᛱᛱ r6, ᛷᛷᛳᛸ r7, MediaMuxer mediaMuxer, ᲇᲇᛱᛱ r9) {
        for (int i = 0; i < 500; i++) {
            int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(10000L);
            if (iDequeueInputBuffer >= 0) {
                return iDequeueInputBuffer;
            }
            ᛴᛱᛲᛵ(mediaCodec, bufferInfo, r6, r7, mediaMuxer, r9);
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-931132274642944L));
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
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-931059260198912L));
                        return false;
                    }
                    if (bufferInfo.size > 0 && (bufferInfo.flags & 2) == 0) {
                        if (!r8.ᛴᛱᛲᛵ) {
                            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-931097914904576L));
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
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-931012015558656L));
                    return false;
                }
                r9.ᛴᛱᛲᛵ = mediaMuxer.addTrack(mediaCodec.getOutputFormat());
                mediaMuxer.start();
                r8.ᛴᛱᛲᛵ = true;
            }
            z = true;
        }
    }

    public static File ᛶᛴᛵᲁ(Context context) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-929534546808832L);
        return new File(context.getCacheDir(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-929568906547200L) + System.currentTimeMillis() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-929633331056640L));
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
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-931170929348608L));
                return;
            }
            inputBuffer.clear();
            int iMin = (Math.min(i5, inputBuffer.capacity()) / i) * i;
            if (iMin <= 0) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-931209584054272L));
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

    public static ᛳᛴᛸ ᲇᛲᛲᛳ(File file) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-929319798444032L);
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
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-929341273280512L);
                String string = trackFormat.getString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-929427172626432L));
                if (string == null) {
                    return null;
                }
                String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-929448647462912L);
                Long lValueOf = trackFormat.containsKey(str) ? Long.valueOf(trackFormat.getLong(str)) : null;
                long jLongValue = lValueOf != null ? lValueOf.longValue() / 1000 : ᛸᛲᛵᲁ(file);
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
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str2, e);
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 17811. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static yyds.ᛳᛴᛵᛴ ᲇᛸᛵᛶ(yyds.ᛶᲇᛸᲇ r36, java.io.File r37, java.io.File r38, long r39, long r41, int r43) {
        /*
            Method dump skipped, instruction units count: 1781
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
            String string = mediaExtractor.getTrackFormat(((Number) next).intValue()).getString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-930960475951104L));
            if (string != null && ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(string, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-930981950787584L), false)) {
                break;
            }
        }
        return (Integer) next;
    }
}
