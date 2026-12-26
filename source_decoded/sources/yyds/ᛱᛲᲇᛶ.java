package yyds;

import android.graphics.Bitmap;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛲᲇᛶ implements ᲇᛷᛴᛴ {
    public static final Bitmap.Config ᲁᛱᲇᛳ = Bitmap.Config.ARGB_8888;
    public final Set ᛲᛲᛸᲈ;
    public final ᛲᛶᛶᲁ ᛴᛱᛲᛵ;
    public int ᛶᛲᲁᲀ;
    public int ᛷᲈᛸᲀ;
    public long ᛸᛳᛱᛷ;
    public int ᲀᛵᛵᲁ;
    public int ᲁᲈᛳᛸ;
    public final long ᲁᲈᲁᛶ;

    public ᛱᛲᲇᛶ(long j) {
        ᛲᛶᛶᲁ r0 = new ᛲᛶᛶᲁ();
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        hashSet.add(null);
        hashSet.remove(Bitmap.Config.HARDWARE);
        Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        this.ᲁᲈᲁᛶ = j;
        this.ᛴᛱᛲᛵ = r0;
        this.ᛲᛲᛸᲈ = setUnmodifiableSet;
    }

    @Override // yyds.ᲇᛷᛴᛴ
    public final void ᛲᛲᛸᲈ(int i) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i);
        }
        if (i >= 40 || i >= 20) {
            ᲁᲈᲁᛶ();
        } else if (i >= 20 || i == 15) {
            ᛴᛱᛲᛵ(this.ᲁᲈᲁᛶ / 2);
        }
    }

    public final synchronized void ᛴᛱᛲᛵ(long j) {
        while (this.ᛸᛳᛱᛷ > j) {
            ᛲᛶᛶᲁ r0 = this.ᛴᛱᛲᛵ;
            Bitmap bitmap = (Bitmap) r0.ᲈᛵᲇᛶ.ᲁᛳᛵᲀ();
            if (bitmap == null) {
                if (Log.isLoggable("LruBitmapPool", 5)) {
                    Log.w("LruBitmapPool", "Size mismatch, resetting");
                    ᲈᛵᲇᛶ();
                }
                this.ᛸᛳᛱᛷ = 0L;
                return;
            }
            r0.ᛶᛴᛵᲁ(Integer.valueOf(ᲀᛵᛴᛶ.ᛲᛴᲁᛷ(bitmap)), bitmap);
            this.ᛸᛳᛱᛷ -= (long) ᲀᛵᛴᛶ.ᛲᛴᲁᛷ(bitmap);
            this.ᛶᛲᲁᲀ++;
            if (Log.isLoggable("LruBitmapPool", 3)) {
                Log.d("LruBitmapPool", "Evicting bitmap=" + ᛲᛶᛶᲁ.ᲇᛲᛲᛳ(ᲀᛵᛴᛶ.ᛲᛴᲁᛷ(bitmap), bitmap.getConfig()));
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                ᲈᛵᲇᛶ();
            }
            bitmap.recycle();
        }
    }

    @Override // yyds.ᲇᛷᛴᛴ
    public final Bitmap ᛶᛴᛵᲁ(int i, int i2, Bitmap.Config config) {
        Bitmap bitmap = ᲇᛲᛲᛳ(i, i2, config);
        if (bitmap != null) {
            return bitmap;
        }
        if (config == null) {
            config = ᲁᛱᲇᛳ;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // yyds.ᲇᛷᛴᛴ
    public final Bitmap ᛸᛲᛵᲁ(int i, int i2, Bitmap.Config config) {
        Bitmap bitmap = ᲇᛲᛲᛳ(i, i2, config);
        if (bitmap != null) {
            bitmap.eraseColor(0);
            return bitmap;
        }
        if (config == null) {
            config = ᲁᛱᲇᛳ;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // yyds.ᲇᛷᛴᛴ
    public final void ᲁᲈᲁᛶ() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        ᛴᛱᛲᛵ(0L);
    }

    public final synchronized Bitmap ᲇᛲᛲᛳ(int i, int i2, Bitmap.Config config) {
        Bitmap bitmap;
        if (config == Bitmap.Config.HARDWARE) {
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
        bitmap = this.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ(i, i2, config != null ? config : ᲁᛱᲇᛳ);
        if (bitmap == null) {
            if (Log.isLoggable("LruBitmapPool", 3)) {
                Log.d("LruBitmapPool", "Missing bitmap=".concat(ᛲᛶᛶᲁ.ᲇᛲᛲᛳ(ᲀᛵᛴᛶ.ᛵᛷᛶ(config) * i * i2, config)));
            }
            this.ᛷᲈᛸᲀ++;
        } else {
            this.ᲀᛵᛵᲁ++;
            this.ᛸᛳᛱᛷ -= (long) ᲀᛵᛴᛶ.ᛲᛴᲁᛷ(bitmap);
            bitmap.setHasAlpha(true);
            bitmap.setPremultiplied(true);
        }
        if (Log.isLoggable("LruBitmapPool", 2)) {
            Log.v("LruBitmapPool", "Get bitmap=".concat(ᛲᛶᛶᲁ.ᲇᛲᛲᛳ(ᲀᛵᛴᛶ.ᛵᛷᛶ(config) * i * i2, config)));
        }
        if (Log.isLoggable("LruBitmapPool", 2)) {
            ᲈᛵᲇᛶ();
        }
        return bitmap;
    }

    @Override // yyds.ᲇᛷᛴᛴ
    public final synchronized void ᲇᛸᛵᛶ(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable() && ᲀᛵᛴᛶ.ᛲᛴᲁᛷ(bitmap) <= this.ᲁᲈᲁᛶ && this.ᛲᛲᛸᲈ.contains(bitmap.getConfig())) {
                int i = ᲀᛵᛴᛶ.ᛲᛴᲁᛷ(bitmap);
                this.ᛴᛱᛲᛵ.ᲇᛸᛵᛶ(bitmap);
                this.ᲁᲈᛳᛸ++;
                this.ᛸᛳᛱᛷ += (long) i;
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    Log.v("LruBitmapPool", "Put bitmap in pool=".concat(ᛲᛶᛶᲁ.ᲇᛲᛲᛳ(ᲀᛵᛴᛶ.ᛲᛴᲁᛷ(bitmap), bitmap.getConfig())));
                }
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    ᲈᛵᲇᛶ();
                }
                ᛴᛱᛲᛵ(this.ᲁᲈᲁᛶ);
                return;
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Reject bitmap from pool, bitmap: " + ᛲᛶᛶᲁ.ᲇᛲᛲᛳ(ᲀᛵᛴᛶ.ᛲᛴᲁᛷ(bitmap), bitmap.getConfig()) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.ᛲᛲᛸᲈ.contains(bitmap.getConfig()));
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void ᲈᛵᲇᛶ() {
        Log.v("LruBitmapPool", "Hits=" + this.ᲀᛵᛵᲁ + ", misses=" + this.ᛷᲈᛸᲀ + ", puts=" + this.ᲁᲈᛳᛸ + ", evictions=" + this.ᛶᛲᲁᲀ + ", currentSize=" + this.ᛸᛳᛱᛷ + ", maxSize=" + this.ᲁᲈᲁᛶ + "\nStrategy=" + this.ᛴᛱᛲᛵ);
    }
}
