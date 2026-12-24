package yyds;

import android.graphics.Rect;
import android.media.Image;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᛵᲀᛴ {
    public static final ᛶᛵᲀᛴ ᛶᛴᛵᲁ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1425929687011328L);
        ᛶᛴᛵᲁ = new ᛶᛵᲀᛴ();
    }

    public static byte[] ᛶᛴᛵᲁ(int i, byte[] bArr) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1425289736884224L);
        if (bArr.length == 0 || 1 > i || i >= 5) {
            return null;
        }
        long j = 0;
        int i2 = 0;
        int i3 = 0;
        while (i2 < bArr.length) {
            i3++;
            if (i3 > 100000 || i2 > bArr.length - i) {
                return null;
            }
            long j2 = 0;
            int i4 = 0;
            while (i4 < i) {
                j2 = (j2 << 8) | (((long) bArr[i2]) & 255);
                i4++;
                i2++;
            }
            if (j2 <= 0 || j2 > bArr.length - i2 || j > 16777212 - j2) {
                return null;
            }
            j += 4 + j2;
            i2 += (int) j2;
        }
        if (i2 != bArr.length || j > 2147483647L) {
            return null;
        }
        byte[] bArr2 = new byte[(int) j];
        int i5 = 0;
        int i6 = 0;
        while (i5 < bArr.length) {
            int i7 = 0;
            int i8 = 0;
            while (i7 < i) {
                i8 = (i8 << 8) | (bArr[i5] & 255);
                i7++;
                i5++;
            }
            bArr2[i6] = 0;
            bArr2[i6 + 1] = 0;
            int i9 = i6 + 3;
            bArr2[i6 + 2] = 0;
            int i10 = i6 + 4;
            bArr2[i9] = 1;
            int i11 = i5 + i8;
            ᲁᲇᲁᲈ.ᲇᛱᲈᛵ(bArr, bArr2, i10, i5, i11);
            i6 = i10 + i8;
            i5 = i11;
        }
        return bArr2;
    }

    public static ᲁᲁᲁᲈ ᛸᛲᛵᲁ(Image image, int i, int i2, int i3) {
        if (image.getFormat() != 35) {
            return null;
        }
        Image.Plane[] planes = image.getPlanes();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1425865262501888L);
        if (planes.length == 0) {
            return null;
        }
        Rect cropRect = image.getCropRect();
        if (cropRect.left < 0 || cropRect.top < 0 || cropRect.right > image.getWidth() || cropRect.bottom > image.getHeight() || cropRect.width() != i || cropRect.height() != i2) {
            return null;
        }
        int i4 = 0;
        Image.Plane plane = image.getPlanes()[0];
        ByteBuffer buffer = plane.getBuffer();
        int iPosition = buffer.position();
        int iLimit = buffer.limit();
        int rowStride = plane.getRowStride();
        int pixelStride = plane.getPixelStride();
        if (rowStride <= 0 || pixelStride <= 0) {
            return null;
        }
        byte[] bArr = new byte[i * i2];
        int i5 = 0;
        int i6 = 0;
        while (i5 < i2) {
            int i7 = cropRect.top + i5;
            int i8 = i4;
            while (i8 < i) {
                ByteBuffer byteBuffer = buffer;
                long j = (((long) pixelStride) * ((long) (cropRect.left + i8))) + (((long) rowStride) * ((long) i7));
                Rect rect = cropRect;
                int i9 = pixelStride;
                long j2 = iPosition;
                long j3 = j + j2;
                if (j3 >= iLimit || j2 > j3) {
                    return null;
                }
                bArr[i6] = byteBuffer.get((int) j3);
                i8++;
                i6++;
                cropRect = rect;
                buffer = byteBuffer;
                pixelStride = i9;
            }
            i5++;
            i4 = 0;
        }
        return new ᲁᲁᲁᲈ(i, i2, i3, bArr);
    }

    public static ᲁᲁᲁᲈ ᲇᛲᛲᛳ(byte[] bArr, byte[] bArr2, int i, int i2, Boolean bool) throws Throwable {
        boolean z;
        boolean z2;
        Image outputImage;
        ᲁᲁᲁᲈ r14;
        int iDequeueInputBuffer;
        MediaCodec mediaCodec = null;
        Image image = null;
        if (bArr.length != 0 && bArr2.length != 0) {
            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1425319801655296L), i, i2);
            mediaFormatCreateVideoFormat.setInteger(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1425367046295552L), 2135033992);
            mediaFormatCreateVideoFormat.setInteger(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1425422880870400L), bArr.length);
            mediaFormatCreateVideoFormat.setInteger(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1425487305379840L), 1);
            mediaFormatCreateVideoFormat.setByteBuffer(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1425534550020096L), ByteBuffer.wrap(bArr2));
            if (bool != null) {
                mediaFormatCreateVideoFormat.setInteger(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1425560319823872L), bool.booleanValue() ? 1 : 2);
            }
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1425611859431424L);
            try {
                MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1425659104071680L));
                try {
                    mediaCodecCreateDecoderByType.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 0);
                    mediaCodecCreateDecoderByType.start();
                    try {
                        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                        long j = 10000;
                        long jElapsedRealtime = SystemClock.elapsedRealtime() + 10000;
                        int i3 = 0;
                        boolean z3 = false;
                        boolean z4 = false;
                        int i4 = 0;
                        while (true) {
                            if (i3 > 500 || SystemClock.elapsedRealtime() > jElapsedRealtime) {
                                Log.w(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1425706348711936L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1425792248057856L));
                                break;
                            }
                            if (z3 || (iDequeueInputBuffer = mediaCodecCreateDecoderByType.dequeueInputBuffer(j)) < 0) {
                                j = j;
                                z2 = false;
                            } else if (z4) {
                                j = j;
                                mediaCodecCreateDecoderByType.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                                z2 = true;
                                z3 = true;
                            } else {
                                ByteBuffer inputBuffer = mediaCodecCreateDecoderByType.getInputBuffer(iDequeueInputBuffer);
                                if (inputBuffer == null || inputBuffer.capacity() < bArr.length) {
                                    break;
                                }
                                inputBuffer.clear();
                                inputBuffer.put(bArr);
                                j = j;
                                mediaCodecCreateDecoderByType.queueInputBuffer(iDequeueInputBuffer, 0, bArr.length, 0L, 1);
                                z2 = true;
                                z4 = true;
                            }
                            int iDequeueOutputBuffer = mediaCodecCreateDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                            if (iDequeueOutputBuffer == -2) {
                                z2 = true;
                            } else if (iDequeueOutputBuffer >= 0) {
                                int i5 = i4 + 1;
                                if (i5 > 8) {
                                    mediaCodecCreateDecoderByType.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                    break;
                                }
                                try {
                                    if (bufferInfo.size <= 0 || (bufferInfo.flags & 2) != 0) {
                                        outputImage = null;
                                        r14 = null;
                                    } else {
                                        outputImage = mediaCodecCreateDecoderByType.getOutputImage(iDequeueOutputBuffer);
                                        if (outputImage != null) {
                                            try {
                                                r14 = ᛸᛲᛵᲁ(outputImage, i, i2, ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool, Boolean.TRUE) ? 0 : 16);
                                            } catch (Throwable th) {
                                                th = th;
                                                image = outputImage;
                                                if (image != null) {
                                                    image.close();
                                                }
                                                mediaCodecCreateDecoderByType.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                                throw th;
                                            }
                                        } else {
                                            r14 = null;
                                        }
                                    }
                                    if (outputImage != null) {
                                        outputImage.close();
                                    }
                                    mediaCodecCreateDecoderByType.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                    if (r14 == null) {
                                        if ((bufferInfo.flags & 4) != 0) {
                                            break;
                                        }
                                        i4 = i5;
                                        z2 = true;
                                    } else {
                                        try {
                                            mediaCodecCreateDecoderByType.stop();
                                        } catch (Throwable unused) {
                                        }
                                        try {
                                            mediaCodecCreateDecoderByType.release();
                                        } catch (Throwable unused2) {
                                        }
                                        return r14;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                            i3 = z2 ? 0 : i3 + 1;
                        }
                        try {
                            mediaCodecCreateDecoderByType.stop();
                        } catch (Throwable unused3) {
                        }
                        try {
                            mediaCodecCreateDecoderByType.release();
                        } catch (Throwable unused4) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        mediaCodec = mediaCodecCreateDecoderByType;
                        z = true;
                        if (mediaCodec != null) {
                            if (z) {
                                try {
                                    mediaCodec.stop();
                                } catch (Throwable unused5) {
                                }
                            }
                            try {
                                mediaCodec.release();
                            } catch (Throwable unused6) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    z = false;
                    mediaCodec = mediaCodecCreateDecoderByType;
                }
            } catch (Throwable th5) {
                th = th5;
                z = false;
            }
        }
        return null;
    }

    public static byte[] ᲇᛸᛵᛶ(File file, ArrayList arrayList, int i) throws IOException {
        if (arrayList.isEmpty() || i <= 0) {
            return null;
        }
        Iterator it = arrayList.iterator();
        long j = 0;
        while (it.hasNext()) {
            ᲇᲀᛳᛳ r5 = (ᲇᲀᛳᛳ) it.next();
            long j2 = r5.ᛶᛴᛵᲁ;
            long j3 = r5.ᲈᛵᲇᛶ;
            if (j2 < 0 || j3 <= 0 || j2 > file.length() - j3 || j > ((long) i) - j3) {
                return null;
            }
            j += j3;
        }
        if (j <= 0 || j > i) {
            return null;
        }
        byte[] bArr = new byte[(int) j];
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1425281146949632L));
        try {
            Iterator it2 = arrayList.iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                ᲇᲀᛳᛳ r1 = (ᲇᲀᛳᛳ) it2.next();
                int i3 = (int) r1.ᲈᛵᲇᛶ;
                randomAccessFile.seek(r1.ᛶᛴᛵᲁ);
                randomAccessFile.readFully(bArr, i2, i3);
                i2 += i3;
            }
            randomAccessFile.close();
            return bArr;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(randomAccessFile, th);
                throw th2;
            }
        }
    }

    public static ᲁᲁᲁᲈ ᲈᛵᲇᛶ(File file, ᲇᛸᛳᲀ r13, int i, int i2) {
        byte[] bArr;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1425036333813760L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1425074988519424L);
        if (file.isFile() && i > 0 && i2 > 0 && r13.ᲇᛲᛲᛳ == i && r13.ᛸᛲᛵᲁ == i2) {
            long j = ((long) i) * ((long) i2);
            if (j <= 16000000) {
                try {
                    byte[] bArr2 = ᲇᛸᛵᛶ(file, r13.ᲈᛵᲇᛶ, (int) ᛲᛸᛸᛲ.ᲇᛸᛵᛶ((j << 2) + 65536, 262144L, 16777216L));
                    if (bArr2 != null && (bArr = ᛶᛴᛵᲁ(r13.ᲇᛸᛵᛶ, bArr2)) != null) {
                        return ᲇᛲᛲᛳ(bArr, r13.ᛴᛱᛲᛵ, i, i2, r13.ᛲᛲᛸᲈ);
                    }
                } catch (Throwable th) {
                    Log.w(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1425113643225088L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1425199542571008L), th);
                }
            }
        }
        return null;
    }
}
