package yyds;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲇᛸᲈ implements ᛷᲀᲁ {
    public static final ᛶᲀᛸᛱ ᲇᛸᛵᛶ = new ᛶᲀᛸᛱ((byte) 8);
    public final Context ᛶᛴᛵᲁ;
    public final ᛸᛴᲇ ᛸᛲᛵᲁ;
    public final ᛶᲀᛸᛱ ᲇᛲᛲᛳ = ᲇᛸᛵᛶ;
    public final ArrayList ᲈᛵᲇᛶ;

    public ᛳᲇᛸᲈ(Context context, ArrayList arrayList, ᲇᛷᛴᛴ r3, ᛶᛸᲀᲀ r4) {
        this.ᛶᛴᛵᲁ = context.getApplicationContext();
        this.ᲈᛵᲇᛶ = arrayList;
        this.ᛸᛲᛵᲁ = new ᛸᛴᲇ(r3, r4, (byte) 26);
    }

    public static int ᛸᛲᛵᲁ(ᛸᲁᛴᲈ r4, int i, int i2) {
        int iMin = Math.min(r4.ᛲᛲᛸᲈ / i2, r4.ᛴᛱᛲᛵ / i);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + iMax + ", target dimens: [" + i + "x" + i2 + "], actual dimens: [" + r4.ᛴᛱᛲᛵ + "x" + r4.ᛲᛲᛸᲈ + "]");
        }
        return iMax;
    }

    @Override // yyds.ᛷᲀᲁ
    public final boolean ᛶᛴᛵᲁ(Object obj, ᛲᛷᛴᛶ r3) {
        return !((Boolean) r3.ᲇᛲᛲᛳ(ᛱᛳᛴᛸ.ᲈᛵᲇᛶ)).booleanValue() && ᲁᛲᲇᛳ.ᲇᲈᛱᛵ(this.ᲈᛵᲇᛶ, (ByteBuffer) obj) == ImageHeaderParser$ImageType.GIF;
    }

    /* JADX WARN: Undo finally extract visitor
    java.lang.NullPointerException: Cannot invoke "Object.hashCode()" because "this.second" is null
    	at jadx.core.utils.Pair.hashCode(Pair.java:35)
    	at java.base/java.util.HashMap.hash(HashMap.java:338)
    	at java.base/java.util.HashMap.getNode(HashMap.java:576)
    	at java.base/java.util.HashMap.containsKey(HashMap.java:602)
    	at jadx.core.dex.visitors.finaly.traverser.state.TraverserGlobalCommonState.hasBlocksBeenCached(TraverserGlobalCommonState.java:35)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.MergePathActivePathTraverserHandler.handle(MergePathActivePathTraverserHandler.java:174)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.AbstractActivePathTraverserHandler.process(AbstractActivePathTraverserHandler.java:19)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.processHandlerImplementations(TraverserController.java:43)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.advance(TraverserController.java:156)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.process(TraverserController.java:79)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.findCommonInsns(MarkFinallyVisitor.java:404)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.extractFinally(MarkFinallyVisitor.java:284)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.processTryBlock(MarkFinallyVisitor.java:202)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.visit(MarkFinallyVisitor.java:135)
     */
    public final ᲈᛳᲁᛸ ᲇᛲᛲᛳ(ByteBuffer byteBuffer, int i, int i2, ᛴᲇᛴᛵ r18, ᛲᛷᛴᛶ r19) {
        StringBuilder sb;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            ᛸᲁᛴᲈ r0 = r18.ᲈᛵᲇᛶ();
            if (r0.ᲇᛲᛲᛳ <= 0 || r0.ᲈᛵᲇᛶ) {
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    sb = new StringBuilder("Decoded GIF from stream in ");
                    sb.append(ᛸᲁᛴᛵ.ᛲᛴᲁᛷ(jElapsedRealtimeNanos));
                    Log.v("BufferGifDecoder", sb.toString());
                    return null;
                }
                return null;
            }
            Bitmap.Config config = r19.ᲇᛲᛲᛳ(ᛱᛳᛴᛸ.ᛶᛴᛵᲁ) == ᛴᲈᛲᛳ.ᛲᛲᛸᲈ ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
            ᲁᛸᛸᛶ r10 = new ᲁᛸᛸᛶ(this.ᛸᛲᛵᲁ, r0, byteBuffer, ᛸᛲᛵᲁ(r0, i, i2));
            r10.ᲇᛲᛲᛳ(config);
            r10.ᛷᲈᛸᲀ = (r10.ᛷᲈᛸᲀ + 1) % r10.ᲁᲈᛳᛸ.ᲇᛲᛲᛳ;
            Bitmap bitmap = r10.ᲈᛵᲇᛶ();
            if (bitmap == null) {
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    sb = new StringBuilder("Decoded GIF from stream in ");
                    sb.append(ᛸᲁᛴᛵ.ᛲᛴᲁᛷ(jElapsedRealtimeNanos));
                    Log.v("BufferGifDecoder", sb.toString());
                    return null;
                }
                return null;
            }
            ᲈᛳᲁᛸ r14 = new ᲈᛳᲁᛸ(new ᛵᲁᲈᛴ(new ᛵᲁᛳᛶ(new ᛸᛱᛸᛶ(com.bumptech.glide.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ), r10, i, i2, bitmap))), (byte) 0);
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + ᛸᲁᛴᛵ.ᛲᛴᲁᛷ(jElapsedRealtimeNanos));
            }
            return r14;
        } catch (Throwable th) {
            if (!Log.isLoggable("BufferGifDecoder", 2)) {
                throw th;
            }
            Log.v("BufferGifDecoder", "Decoded GIF from stream in " + ᛸᲁᛴᛵ.ᛲᛴᲁᛷ(jElapsedRealtimeNanos));
            throw th;
        }
    }

    @Override // yyds.ᛷᲀᲁ
    public final ᛳᛶᛴᲁ ᲈᛵᲇᛶ(Object obj, int i, int i2, ᛲᛷᛴᛶ r11) {
        ᛴᲇᛴᛵ r5;
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        ᛶᲀᛸᛱ r8 = this.ᲇᛲᛲᛳ;
        synchronized (r8) {
            ᛴᲇᛴᛵ r0 = (ᛴᲇᛴᛵ) ((ArrayDeque) r8.ᛲᛲᛸᲈ).poll();
            if (r0 == null) {
                r0 = new ᛴᲇᛴᛵ();
            }
            r5 = r0;
            r5.ᲈᛵᲇᛶ = null;
            Arrays.fill(r5.ᛶᛴᛵᲁ, (byte) 0);
            r5.ᲇᛲᛲᛳ = new ᛸᲁᛴᲈ();
            r5.ᛸᛲᛵᲁ = 0;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            r5.ᲈᛵᲇᛶ = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            r5.ᲈᛵᲇᛶ.order(ByteOrder.LITTLE_ENDIAN);
        }
        try {
            return ᲇᛲᛲᛳ(byteBuffer, i, i2, r5, r11);
        } finally {
            this.ᲇᛲᛲᛳ.ᛶᛱᛳᛸ(r5);
        }
    }
}
