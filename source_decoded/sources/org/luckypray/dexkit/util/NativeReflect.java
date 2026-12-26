package org.luckypray.dexkit.util;

import java.lang.reflect.Field;
import java.lang.reflect.Member;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class NativeReflect {
    public static final native Field getReflectedField(Class<?> cls, String str, String str2, Boolean bool);

    public static final native Member getReflectedMethod(Class<?> cls, String str, String str2, Boolean bool);
}
