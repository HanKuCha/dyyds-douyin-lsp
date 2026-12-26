package yyds;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.util.Log;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲈᛲᲇ implements ᛷᲀᲁ {
    public final ᛱᲁᛴᲇ ᛶᛴᛵᲁ;
    public final ᲁᛳᲀᛸ ᲇᛲᛲᛳ = ᛴᛱᛲᛵ;
    public final ᲇᛷᛴᛴ ᲈᛵᲇᛶ;
    public static final ᛸᲈᛴᛸ ᛸᛲᛵᲁ = new ᛸᲈᛴᛸ("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new ᲁᲀᛵᲀ((byte) 16));
    public static final ᛸᲈᛴᛸ ᲇᛸᛵᛶ = new ᛸᲈᛴᛸ("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new ᛴᛱᛲᛳ());
    public static final ᲁᛳᲀᛸ ᛴᛱᛲᛵ = new ᲁᛳᲀᛸ((byte) 19);
    public static final List ᛲᛲᛸᲈ = Collections.unmodifiableList(Arrays.asList("TP1A", "TD1A.220804.031"));

    public ᛱᲈᛲᲇ(ᲇᛷᛴᛴ r1, ᛱᲁᛴᲇ r2) {
        this.ᲈᛵᲇᛶ = r1;
        this.ᛶᛴᛵᲁ = r2;
    }

    @Override // yyds.ᛷᲀᲁ
    public final boolean ᛶᛴᛵᲁ(Object obj, ᛲᛷᛴᛶ r2) {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x009f  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:59:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:64:0x0116 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x0118 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:71:0x0130  */
    /* JADX WARN: Code duplicated, block: B:77:0x0175 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x0176  */
    public final Bitmap ᲇᛲᛲᛳ(Object obj, MediaMetadataRetriever mediaMetadataRetriever, long j, int i, int i2, int i3, ᲁᛲᛷᲇ r21) {
        int i4;
        int i5;
        int i6;
        int i7;
        MediaExtractor mediaExtractor;
        String str = Build.DEVICE;
        Bitmap bitmapCreateBitmap = null;
        if (str != null && str.matches(".+_cheets|cheets_.+")) {
            try {
                if ("video/webm".equals(mediaMetadataRetriever.extractMetadata(12))) {
                    mediaExtractor = new MediaExtractor();
                    try {
                        this.ᛶᛴᛵᲁ.ᲈᛶᛱᛳ(mediaExtractor, obj);
                        int trackCount = mediaExtractor.getTrackCount();
                        for (int i8 = 0; i8 < trackCount; i8++) {
                            if ("video/x-vnd.on2.vp8".equals(mediaExtractor.getTrackFormat(i8).getString("mime"))) {
                                mediaExtractor.release();
                                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Cannot decode VP8 video on CrOS.");
                                return null;
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            if (Log.isLoggable("VideoDecoder", 3)) {
                                Log.d("VideoDecoder", "Exception trying to extract track info for a webm video on CrOS.", th);
                            }
                            if (mediaExtractor != null) {
                            }
                            if (i2 != Integer.MIN_VALUE) {
                                try {
                                    i5 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
                                    i6 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
                                    i7 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
                                    if (i7 != 90) {
                                        i6 = i5;
                                        i5 = i6;
                                    } else {
                                        i6 = i5;
                                        i5 = i6;
                                    }
                                    float f = r21.ᲈᛵᲇᛶ(i5, i6, i2, i3);
                                    bitmapCreateBitmap = mediaMetadataRetriever.getScaledFrameAtTime(j, i, Math.round(i5 * f), Math.round(f * i6));
                                } catch (Throwable th2) {
                                    if (Log.isLoggable("VideoDecoder", 3)) {
                                        Log.d("VideoDecoder", "Exception trying to decode a scaled frame on oreo+, falling back to a fullsize frame", th2);
                                    }
                                }
                            }
                            if (bitmapCreateBitmap == null) {
                                bitmapCreateBitmap = mediaMetadataRetriever.getFrameAtTime(j, i);
                            }
                            if (!Build.MODEL.startsWith("Pixel")) {
                                if (Build.VERSION.SDK_INT < 33) {
                                    try {
                                        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(36);
                                        String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(35);
                                        i4 = Integer.parseInt(strExtractMetadata);
                                        int i9 = Integer.parseInt(strExtractMetadata2);
                                        if (i4 != 7) {
                                            if (Log.isLoggable("VideoDecoder", 3)) {
                                                Log.d("VideoDecoder", "Applying HDR 180 deg thumbnail correction");
                                            }
                                            Matrix matrix = new Matrix();
                                            matrix.postRotate(180.0f, bitmapCreateBitmap.getWidth() / 2.0f, bitmapCreateBitmap.getHeight() / 2.0f);
                                            bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix, true);
                                        } else {
                                            if (Log.isLoggable("VideoDecoder", 3)) {
                                                Log.d("VideoDecoder", "Applying HDR 180 deg thumbnail correction");
                                            }
                                            Matrix matrix2 = new Matrix();
                                            matrix2.postRotate(180.0f, bitmapCreateBitmap.getWidth() / 2.0f, bitmapCreateBitmap.getHeight() / 2.0f);
                                            bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix2, true);
                                        }
                                    } catch (NumberFormatException unused) {
                                        if (Log.isLoggable("VideoDecoder", 3)) {
                                            Log.d("VideoDecoder", "Exception trying to extract HDR transfer function or rotation");
                                        }
                                    }
                                }
                            } else if (Build.VERSION.SDK_INT < 33) {
                                String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(36);
                                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(35);
                                i4 = Integer.parseInt(strExtractMetadata3);
                                int i10 = Integer.parseInt(strExtractMetadata4);
                                if (i4 != 7) {
                                    if (Log.isLoggable("VideoDecoder", 3)) {
                                        Log.d("VideoDecoder", "Applying HDR 180 deg thumbnail correction");
                                    }
                                    Matrix matrix3 = new Matrix();
                                    matrix3.postRotate(180.0f, bitmapCreateBitmap.getWidth() / 2.0f, bitmapCreateBitmap.getHeight() / 2.0f);
                                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix3, true);
                                } else {
                                    if (Log.isLoggable("VideoDecoder", 3)) {
                                        Log.d("VideoDecoder", "Applying HDR 180 deg thumbnail correction");
                                    }
                                    Matrix matrix4 = new Matrix();
                                    matrix4.postRotate(180.0f, bitmapCreateBitmap.getWidth() / 2.0f, bitmapCreateBitmap.getHeight() / 2.0f);
                                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix4, true);
                                }
                            }
                            if (bitmapCreateBitmap != null) {
                                return bitmapCreateBitmap;
                            }
                            throw new ᲀᛸᛳᲀ("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
                        } catch (Throwable th3) {
                            if (mediaExtractor != null) {
                                mediaExtractor.release();
                            }
                            throw th3;
                        }
                    }
                    mediaExtractor.release();
                }
            } catch (Throwable th4) {
                th = th4;
                mediaExtractor = null;
            }
        }
        if (i2 != Integer.MIN_VALUE && i3 != Integer.MIN_VALUE && r21 != ᲁᛲᛷᲇ.ᲇᛸᛵᛶ) {
            i5 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            i6 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            i7 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (i7 != 90 || i7 == 270) {
                i6 = i5;
                i5 = i6;
            }
            float f2 = r21.ᲈᛵᲇᛶ(i5, i6, i2, i3);
            bitmapCreateBitmap = mediaMetadataRetriever.getScaledFrameAtTime(j, i, Math.round(i5 * f2), Math.round(f2 * i6));
        }
        if (bitmapCreateBitmap == null) {
            bitmapCreateBitmap = mediaMetadataRetriever.getFrameAtTime(j, i);
        }
        if (!Build.MODEL.startsWith("Pixel") && Build.VERSION.SDK_INT == 33) {
            Iterator it = ᛲᛲᛸᲈ.iterator();
            do {
                if (it.hasNext()) {
                }
            } while (!Build.ID.startsWith((String) it.next()));
            String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(36);
            String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(35);
            i4 = Integer.parseInt(strExtractMetadata5);
            int i11 = Integer.parseInt(strExtractMetadata6);
            if (i4 != 7) {
                if (Log.isLoggable("VideoDecoder", 3)) {
                    Log.d("VideoDecoder", "Applying HDR 180 deg thumbnail correction");
                }
                Matrix matrix5 = new Matrix();
                matrix5.postRotate(180.0f, bitmapCreateBitmap.getWidth() / 2.0f, bitmapCreateBitmap.getHeight() / 2.0f);
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix5, true);
            } else {
                if (Log.isLoggable("VideoDecoder", 3)) {
                    Log.d("VideoDecoder", "Applying HDR 180 deg thumbnail correction");
                }
                Matrix matrix6 = new Matrix();
                matrix6.postRotate(180.0f, bitmapCreateBitmap.getWidth() / 2.0f, bitmapCreateBitmap.getHeight() / 2.0f);
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix6, true);
            }
        } else if (Build.VERSION.SDK_INT < 33) {
            String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(36);
            String strExtractMetadata8 = mediaMetadataRetriever.extractMetadata(35);
            i4 = Integer.parseInt(strExtractMetadata7);
            int i12 = Integer.parseInt(strExtractMetadata8);
            if ((i4 != 7 || i4 == 6) && i12 == 6 && Math.abs(Integer.parseInt(mediaMetadataRetriever.extractMetadata(24))) == 180) {
                if (Log.isLoggable("VideoDecoder", 3)) {
                    Log.d("VideoDecoder", "Applying HDR 180 deg thumbnail correction");
                }
                Matrix matrix7 = new Matrix();
                matrix7.postRotate(180.0f, bitmapCreateBitmap.getWidth() / 2.0f, bitmapCreateBitmap.getHeight() / 2.0f);
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix7, true);
            }
        }
        if (bitmapCreateBitmap != null) {
            return bitmapCreateBitmap;
        }
        throw new ᲀᛸᛳᲀ("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
    }

    @Override // yyds.ᛷᲀᲁ
    public final ᛳᛶᛴᲁ ᲈᛵᲇᛶ(Object obj, int i, int i2, ᛲᛷᛴᛶ r14) throws IOException {
        long jLongValue = ((Long) r14.ᲇᛲᛲᛳ(ᛸᛲᛵᲁ)).longValue();
        if (jLongValue < 0 && jLongValue != -1) {
            throw new IllegalArgumentException("Requested frame must be non-negative, or DEFAULT_FRAME, given: " + jLongValue);
        }
        Integer num = (Integer) r14.ᲇᛲᛲᛳ(ᲇᛸᛵᛶ);
        if (num == null) {
            num = 2;
        }
        ᲁᛲᛷᲇ r15 = (ᲁᛲᛷᲇ) r14.ᲇᛲᛲᛳ(ᲁᛲᛷᲇ.ᛲᛲᛸᲈ);
        if (r15 == null) {
            r15 = ᲁᛲᛷᲇ.ᛴᛱᛲᛵ;
        }
        ᲁᛲᛷᲇ r9 = r15;
        this.ᲇᛲᛲᛳ.getClass();
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            this.ᛶᛴᛵᲁ.ᛵᛷᛶ(mediaMetadataRetriever, obj);
            return ᛷᛸᲇᲇ.ᲇᛲᛲᛳ(ᲇᛲᛲᛳ(obj, mediaMetadataRetriever, jLongValue, num.intValue(), i, i2, r9), this.ᲈᛵᲇᛶ);
        } finally {
            mediaMetadataRetriever.close();
        }
    }
}
