package com.tencent.mmkv;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.Process;
import android.util.Log;
import dalvik.annotation.optimization.FastNative;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import yyds.ᛱᛴᲇᛶ;
import yyds.ᛱᛶᲁᛸ;
import yyds.ᛱᲈᲀᛵ;
import yyds.ᲀᛷᲀᛳ;
import yyds.ᲀᛸᛳᲀ;
import yyds.ᲁᛸᛵᛴ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class MMKV implements SharedPreferences, SharedPreferences.Editor {
    public static boolean ᛲᛲᛸᲈ;
    public static String ᛴᛱᛲᛵ;
    public static final EnumMap ᛶᛴᛵᲁ;
    public static final HashSet ᛸᛲᛵᲁ;
    public static final boolean ᲁᲈᲁᛶ;
    public static final ᲀᛷᲀᛳ[] ᲇᛲᛲᛳ;
    public static boolean ᲇᛸᛵᛶ;
    public static final EnumMap ᲈᛵᲇᛶ;
    private volatile long nativeHandle;

    static {
        EnumMap enumMap = new EnumMap(ᛱᲈᲀᛵ.class);
        ᛶᛴᛵᲁ = enumMap;
        enumMap.put(ᛱᲈᲀᛵ.ᛴᛱᛲᛵ, 0);
        enumMap.put(ᛱᲈᲀᛵ.ᛲᛲᛸᲈ, 1);
        EnumMap enumMap2 = new EnumMap(ᲀᛷᲀᛳ.class);
        ᲈᛵᲇᛶ = enumMap2;
        ᲀᛷᲀᛳ r5 = ᲀᛷᲀᛳ.ᛴᛱᛲᛵ;
        enumMap2.put(r5, 0);
        ᲀᛷᲀᛳ r2 = ᲀᛷᲀᛳ.ᛲᛲᛸᲈ;
        enumMap2.put(r2, 1);
        ᲀᛷᲀᛳ r6 = ᲀᛷᲀᛳ.ᲁᲈᲁᛶ;
        enumMap2.put(r6, 2);
        ᲀᛷᲀᛳ r7 = ᲀᛷᲀᛳ.ᛸᛳᛱᛷ;
        enumMap2.put(r7, 3);
        ᲀᛷᲀᛳ r8 = ᲀᛷᲀᛳ.ᲀᛵᛵᲁ;
        enumMap2.put(r8, 4);
        ᲇᛲᛲᛳ = new ᲀᛷᲀᛳ[]{r5, r2, r6, r7, r8};
        ᛸᛲᛵᲁ = new HashSet();
        ᲇᛸᛵᛶ = false;
        ᛴᛱᛲᛵ = null;
        ᛲᛲᛸᲈ = true;
        ᲁᲈᲁᛶ = false;
    }

    public MMKV(long j) {
        this.nativeHandle = j;
    }

    private native long actualSize(long j);

    private native String[] allKeys(long j, boolean z);

    public static native long backupAllToDirectory(String str);

    public static native boolean backupOneToDirectory(String str, String str2, String str3);

    public static native boolean checkExist(String str, String str2);

    private static native boolean checkProcessMode(long j);

    private static native void close(long j);

    private native boolean containsKey(long j, String str);

    private native long count(long j, boolean z);

    private static native long createNB(int i);

    private native boolean decodeBool(long j, String str, boolean z);

    private native byte[] decodeBytes(long j, String str);

    private native double decodeDouble(long j, String str, double d);

    private native float decodeFloat(long j, String str, float f);

    private native int decodeInt(long j, String str, int i);

    private native long decodeLong(long j, String str, long j2);

    private native String decodeString(long j, String str, String str2);

    private native String[] decodeStringSet(long j, String str);

    private static native void destroyNB(long j, int i);

    private native void doCheckReSetCryptKey(String str, boolean z);

    private native boolean doReKey(String str, boolean z);

    private static native void enableDisableProcessMode(boolean z);

    private native boolean encodeBool(long j, String str, boolean z);

    private native boolean encodeBool_2(long j, String str, boolean z, int i);

    private native boolean encodeBytes(long j, String str, byte[] bArr);

    private native boolean encodeBytes_2(long j, String str, byte[] bArr, int i);

    private native boolean encodeDouble(long j, String str, double d);

    private native boolean encodeDouble_2(long j, String str, double d, int i);

    private native boolean encodeFloat(long j, String str, float f);

    private native boolean encodeFloat_2(long j, String str, float f, int i);

    private native boolean encodeInt(long j, String str, int i);

    private native boolean encodeInt_2(long j, String str, int i, int i2);

    private native boolean encodeLong(long j, String str, long j2);

    private native boolean encodeLong_2(long j, String str, long j2, int i);

    private native boolean encodeSet(long j, String str, String[] strArr);

    private native boolean encodeSet_2(long j, String str, String[] strArr, int i);

    private native boolean encodeString(long j, String str, String str2);

    private native boolean encodeString_2(long j, String str, String str2, int i);

    private static native long getDefaultMMKV(int i, String str, long j, boolean z, int i2, int i3, boolean z2, int i4, int i5);

    private static native long getMMKVWithAshmemFD(String str, int i, int i2, String str2, boolean z);

    public static native long getMMKVWithID(String str, int i, String str2, String str3, long j, boolean z, int i2, int i3, boolean z2, int i4, int i5);

    private static native boolean getNameSpace(String str);

    private native long importFrom(long j, long j2);

    public static native boolean isFileValid(String str, String str2);

    private static native void jniInitialize(String str, String str2, int i, boolean z, boolean z2, long j);

    private static void mmkvLogImp(int i, String str, int i2, String str2, String str3) {
        int iOrdinal = ᲇᛲᛲᛳ[i].ordinal();
        if (iOrdinal == 0) {
            Log.d("MMKV", str3);
            return;
        }
        if (iOrdinal == 1) {
            Log.i("MMKV", str3);
        } else if (iOrdinal == 2) {
            Log.w("MMKV", str3);
        } else {
            if (iOrdinal != 3) {
                return;
            }
            Log.e("MMKV", str3);
        }
    }

    @FastNative
    private native void nativeEnableCompareBeforeSet();

    private static void onContentChangedByOuterProcess(String str) {
    }

    public static native void onExit();

    private static int onMMKVCRCCheckFail(String str) {
        StringBuilder sb = new StringBuilder("Recover strategic for ");
        sb.append(str);
        sb.append(" is ");
        ᛱᲈᲀᛵ r2 = ᛱᲈᲀᛵ.ᛴᛱᛲᛵ;
        sb.append(r2);
        ᲇᛲᛲᛳ(sb.toString());
        Integer num = (Integer) ᛶᛴᛵᲁ.get(r2);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    private static void onMMKVContentLoadSuccessfully(String str) {
    }

    private static int onMMKVFileLengthError(String str) {
        StringBuilder sb = new StringBuilder("Recover strategic for ");
        sb.append(str);
        sb.append(" is ");
        ᛱᲈᲀᛵ r2 = ᛱᲈᲀᛵ.ᛴᛱᛲᛵ;
        sb.append(r2);
        ᲇᛲᛲᛳ(sb.toString());
        Integer num = (Integer) ᛶᛴᛵᲁ.get(r2);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static native int pageSize();

    private static native void readNB(long j, byte[] bArr, int i);

    public static native boolean removeStorage(String str, String str2);

    private native void removeValueForKey(long j, String str);

    public static native long restoreAllFromDirectory(String str);

    public static native boolean restoreOneMMKVFromDirectory(String str, String str2, String str3);

    private static native void setCallbackHandler(boolean z, boolean z2, long j);

    private static native void setLogLevel(int i);

    private static native void setWantsContentChangeNotify(boolean z);

    private native void sync(boolean z);

    private native long totalSize(long j);

    private native int valueSize(long j, String str, boolean z);

    public static native String version();

    private native int writeValueToNB(long j, String str, long j2, int i);

    public static void ᛶᛴᛵᲁ(Application application, String str) {
        if (!Process.is64Bit()) {
            throw new ᲀᛸᛳᲀ("MMKV 2.0+ requires 64-bit App, use 1.3.x instead.");
        }
        String absolutePath = application.getCacheDir().getAbsolutePath();
        boolean z = ᲁᲈᲁᛶ;
        if (!ᲇᛸᛵᛶ) {
            System.loadLibrary("mmkv");
            ᲇᛸᛵᛶ = true;
        }
        jniInitialize(str, absolutePath, 1, z, false, 0L);
        ᛴᛱᛲᛵ = str;
        int i = application.getApplicationInfo().flags & 2;
        HashSet hashSet = ᛸᛲᛵᲁ;
        if (i == 0) {
            synchronized (hashSet) {
                ᛲᛲᛸᲈ = false;
            }
            enableDisableProcessMode(false);
            Log.i("MMKV", "Disable checkProcessMode()");
            return;
        }
        synchronized (hashSet) {
            ᛲᛲᛸᲈ = true;
        }
        enableDisableProcessMode(true);
        Log.i("MMKV", "Enable checkProcessMode()");
    }

    public static void ᲇᛲᛲᛳ(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        StackTraceElement stackTraceElement = stackTrace[stackTrace.length - 1];
        Integer num = (Integer) ᲈᛵᲇᛶ.get(ᲀᛷᲀᛳ.ᛲᛲᛸᲈ);
        mmkvLogImp(num == null ? 0 : num.intValue(), stackTraceElement.getFileName(), stackTraceElement.getLineNumber(), stackTraceElement.getMethodName(), str);
    }

    public static MMKV ᲈᛵᲇᛶ(String str, ᛱᛴᲇᛶ r14) {
        String strConcat;
        if (ᛴᛱᛲᛵ == null) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("You should Call MMKV.initialize() first.");
            return null;
        }
        Integer num = (Integer) ᛶᛴᛵᲁ.get(null);
        long mMKVWithID = getMMKVWithID(str, r14.ᛶᛴᛵᲁ, r14.ᲈᛵᲇᛶ, null, 0L, false, -1, 0, false, num == null ? -1 : num.intValue(), 0);
        byte b = r14.ᛶᛴᛵᲁ;
        if (mMKVWithID == 0) {
            throw new RuntimeException(ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("Fail to create an MMKV instance [", str, "] in JNI"));
        }
        if (!ᛲᛲᛸᲈ) {
            return new MMKV(mMKVWithID);
        }
        HashSet hashSet = ᛸᛲᛵᲁ;
        synchronized (hashSet) {
            if (!hashSet.contains(Long.valueOf(mMKVWithID))) {
                if (!checkProcessMode(mMKVWithID)) {
                    if (b == 1) {
                        strConcat = "Opening a multi-process MMKV instance [" + str + "] with SINGLE_PROCESS_MODE!";
                    } else {
                        strConcat = ("Opening an MMKV instance [" + str + "] with MULTI_PROCESS_MODE, ").concat("while it's already been opened with SINGLE_PROCESS_MODE by someone somewhere else!");
                    }
                    throw new IllegalArgumentException(strConcat);
                }
                hashSet.add(Long.valueOf(mMKVWithID));
            }
        }
        return new MMKV(mMKVWithID);
    }

    @Override // android.content.SharedPreferences.Editor
    public final void apply() {
        sync(false);
    }

    public native int ashmemFD();

    public native int ashmemMetaFD();

    public native void checkContentChangedByOuterProcess();

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor clear() {
        clearAll();
        return this;
    }

    public native void clearAll();

    public native void clearAllWithKeepingSpace();

    public native void clearMemoryCache();

    @Override // android.content.SharedPreferences.Editor
    public final boolean commit() {
        sync(true);
        return true;
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String str) {
        return containsKey(this.nativeHandle, str);
    }

    public native String cryptKey();

    public native boolean disableAutoKeyExpire();

    public native void disableCompareBeforeSet();

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        return this;
    }

    public native boolean enableAutoKeyExpire(int i);

    @Override // android.content.SharedPreferences
    public final Map getAll() {
        throw new UnsupportedOperationException("Intentionally Not Supported. Use allKeys() instead, getAll() not implement because type-erasure inside mmkv");
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z) {
        return decodeBool(this.nativeHandle, str, z);
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f) {
        return decodeFloat(this.nativeHandle, str, f);
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i) {
        return decodeInt(this.nativeHandle, str, i);
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j) {
        return decodeLong(this.nativeHandle, str, j);
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        return decodeString(this.nativeHandle, str, str2);
    }

    @Override // android.content.SharedPreferences
    public final Set getStringSet(String str, Set set) {
        String[] strArrDecodeStringSet = decodeStringSet(this.nativeHandle, str);
        if (strArrDecodeStringSet != null) {
            try {
                Set set2 = (Set) HashSet.class.newInstance();
                set2.addAll(Arrays.asList(strArrDecodeStringSet));
                return set2;
            } catch (IllegalAccessException | InstantiationException unused) {
            }
        }
        return set;
    }

    public native boolean isCompareBeforeSetEnabled();

    @FastNative
    public native boolean isEncryptionEnabled();

    @FastNative
    public native boolean isExpirationEnabled();

    public native boolean isMultiProcess();

    public native boolean isReadOnly();

    public native void lock();

    public native String mmapID();

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putBoolean(String str, boolean z) {
        encodeBool(this.nativeHandle, str, z);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putFloat(String str, float f) {
        encodeFloat(this.nativeHandle, str, f);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putInt(String str, int i) {
        encodeInt(this.nativeHandle, str, i);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putLong(String str, long j) {
        encodeLong(this.nativeHandle, str, j);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putString(String str, String str2) {
        encodeString(this.nativeHandle, str, str2);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putStringSet(String str, Set set) {
        encodeSet(this.nativeHandle, str, set == null ? null : (String[]) set.toArray(new String[0]));
        return this;
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException("Intentionally Not implement in MMKV");
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor remove(String str) {
        removeValueForKey(this.nativeHandle, str);
        return this;
    }

    public native void removeValuesForKeys(String[] strArr);

    public native void trim();

    public native boolean tryLock();

    public native void unlock();

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException("Intentionally Not implement in MMKV");
    }
}
