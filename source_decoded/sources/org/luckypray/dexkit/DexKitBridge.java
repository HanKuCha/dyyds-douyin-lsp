package org.luckypray.dexkit;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class DexKitBridge implements Closeable {
    private static final native byte[] nativeBatchFindClassUsingStrings(long j, byte[] bArr);

    private static final native byte[] nativeBatchFindMethodUsingStrings(long j, byte[] bArr);

    private static final native void nativeExportDexFile(long j, String str);

    private static final native byte[] nativeFieldGetMethods(long j, long j2);

    private static final native byte[] nativeFieldPutMethods(long j, long j2);

    private static final native byte[] nativeFindClass(long j, byte[] bArr);

    private static final native byte[] nativeFindField(long j, byte[] bArr);

    private static final native byte[] nativeFindMethod(long j, byte[] bArr);

    private static final native byte[] nativeGetCallMethods(long j, long j2);

    private static final native byte[] nativeGetClassAnnotations(long j, long j2);

    private static final native byte[] nativeGetClassByIds(long j, long[] jArr);

    private static final native byte[] nativeGetClassData(long j, String str);

    private static final native int nativeGetDexNum(long j);

    private static final native byte[] nativeGetFieldAnnotations(long j, long j2);

    private static final native byte[] nativeGetFieldByIds(long j, long[] jArr);

    private static final native byte[] nativeGetFieldData(long j, String str);

    private static final native byte[] nativeGetInvokeMethods(long j, long j2);

    private static final native byte[] nativeGetMethodAnnotations(long j, long j2);

    private static final native byte[] nativeGetMethodByIds(long j, long[] jArr);

    private static final native byte[] nativeGetMethodData(long j, String str);

    private static final native int[] nativeGetMethodOpCodes(long j, long j2);

    private static final native byte[] nativeGetMethodUsingFields(long j, long j2);

    private static final native byte[] nativeGetMethodUsingNumbers(long j, long j2);

    private static final native String[] nativeGetMethodUsingStrings(long j, long j2);

    private static final native byte[] nativeGetParameterAnnotations(long j, long j2);

    private static final native String[] nativeGetParameterNames(long j, long j2);

    private static final native long nativeInitDexKit(String str);

    private static final native long nativeInitDexKitByBytesArray(byte[][] bArr);

    private static final native long nativeInitDexKitByClassLoader(ClassLoader classLoader, boolean z);

    private static final native void nativeInitFullCache(long j);

    private static final native void nativeRelease(long j);

    private static final native void nativeSetMaxConcurrentQueries(long j, int i);

    private static final native void nativeSetThreadNum(long j, int i);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw null;
    }

    public final void finalize() {
        throw null;
    }
}
