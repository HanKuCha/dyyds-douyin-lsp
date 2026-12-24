package yyds;

import android.app.ActivityManager;
import android.content.Context;
import com.ss.android.ugc.awemes.WardDatabase;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲁᛳᲀᛸ implements ᛶᲁᲀ, ᛱᲁᲀᛵ, ᛱᛶᛸᲀ, ᛳᛶᛲ, ᛲᲈᲈᛸ, ᛷᲇᛷᲈ, ᛱᲇᛷᛷ {
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public ᲁᛳᲀᛸ(ᲇᛴᲀᛲ r1) {
        this.ᛴᛱᛲᛵ = (byte) 2;
    }

    public static WardDatabase ᛶᛴᛵᲁ(Context context) {
        String name;
        ᛵᛴᛸᛴ r2;
        boolean zContainsKey;
        Context applicationContext = context.getApplicationContext();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1385917771681792L);
        String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1386033735798784L);
        ᛸᛳᛴᛲ r12 = null;
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
            return null;
        }
        if (str.equals(":memory:")) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        byte b = 2;
        ᛳᲀᲈᛵ r4 = new ᛳᲀᲈᛵ((byte) 2);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ArrayList arrayList3 = new ArrayList();
        ᛱᛲᛸᲁ r13 = ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(WardDatabase.class);
        ᲈᲁᛲᛱ[] r6 = {WardDatabase.ᛶᛲᲁᲀ, WardDatabase.ᲁᛱᲇᛳ, WardDatabase.ᛲᛴᲁᛷ};
        for (int i = 0; i < 3; i++) {
            ᲈᲁᛲᛱ r8 = r6[i];
            linkedHashSet2.add(Integer.valueOf(r8.ᛶᛴᛵᲁ));
            linkedHashSet2.add(Integer.valueOf(r8.ᲈᛵᲇᛶ));
        }
        for (ᲈᲁᛲᛱ r0 : (ᲈᲁᛲᛱ[]) Arrays.copyOf(r6, 3)) {
            r4.ᛶᛴᛵᲁ(r0);
        }
        ᛴᛱᛴᲇ r7 = ᛶᛷᲇᛸ.ᲁᲈᲁᛶ;
        if (!linkedHashSet2.isEmpty()) {
            Iterator it = linkedHashSet2.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (linkedHashSet.contains(Integer.valueOf(iIntValue))) {
                    ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(iIntValue, "Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: "));
                    return null;
                }
            }
        }
        ᛲᛸᛲᲈ r3 = new ᛲᛸᛲᲈ(b);
        int i2 = 2;
        Object systemService = applicationContext.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager != null && !activityManager.isLowRamDevice()) {
            i2 = 3;
        }
        ᛵᛵᛷᲀ r1 = new ᛵᛵᛷᲀ(applicationContext, str, r3, r4, arrayList, i2, r7, r7, linkedHashSet, arrayList2, arrayList3);
        Class cls = r13.ᛶᛴᛵᲁ();
        Package r5 = cls.getPackage();
        if (r5 == null || (name = r5.getName()) == null) {
            name = "";
        }
        String canonicalName = cls.getCanonicalName();
        if (name.length() != 0) {
            canonicalName = canonicalName.substring(name.length() + 1);
        }
        String strConcat = canonicalName.replace('.', '_').concat("_Impl");
        try {
            WardDatabase wardDatabase = (WardDatabase) Class.forName(name.length() == 0 ? strConcat : name + '.' + strConcat, true, cls.getClassLoader()).getDeclaredConstructor(null).newInstance(null);
            wardDatabase.ᲀᛵᛵᲁ = true;
            try {
                r2 = wardDatabase.ᛸᛲᛵᲁ();
            } catch (ᛶᛳᛵᛵ unused) {
                r2 = null;
            }
            if (r2 == null) {
                new ᲈᲇᛱᲁ(r1, new ᛵᲈᛵᛷ(wardDatabase), new ᲀᛷᛳᛲ(2, wardDatabase, ᲈᲀᛳᛷ.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1, (byte) 6));
                throw null;
            }
            wardDatabase.ᲇᛸᛵᛶ = new ᲈᲇᛱᲁ(r1, r2, new ᲀᛷᛳᛲ(2, wardDatabase, ᲈᲀᛳᛷ.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1, (byte) 7));
            wardDatabase.ᛴᛱᛲᛵ = wardDatabase.ᲇᛲᛲᛳ();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Set set = wardDatabase.ᛴᛱᛲᛵ();
            List list = r1.ᛸᛳᛱᛷ;
            int size = list.size();
            boolean[] zArr = new boolean[size];
            Iterator it2 = set.iterator();
            while (true) {
                int i3 = -1;
                if (!it2.hasNext()) {
                    int size2 = list.size() - 1;
                    if (size2 >= 0) {
                        while (true) {
                            int i4 = size2 - 1;
                            if (size2 >= size || !zArr[size2]) {
                                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                                return null;
                            }
                            if (i4 < 0) {
                                break;
                            }
                            size2 = i4;
                        }
                    }
                    for (ᲈᲁᛲᛱ r9 : wardDatabase.ᲈᛵᲇᛶ(linkedHashMap)) {
                        byte b2 = r9.ᛶᛴᛵᲁ;
                        byte b3 = r9.ᲈᛵᲇᛶ;
                        ᛳᲀᲈᛵ r10 = r1.ᲇᛲᛲᛳ;
                        LinkedHashMap linkedHashMap2 = r10.ᲈᛵᲇᛶ;
                        if (linkedHashMap2.containsKey(Integer.valueOf(b2))) {
                            Map map = (Map) linkedHashMap2.get(Integer.valueOf(b2));
                            if (map == null) {
                                map = ᛶᲇᛵᲈ.ᛴᛱᛲᛵ;
                            }
                            zContainsKey = map.containsKey(Integer.valueOf(b3));
                        } else {
                            zContainsKey = false;
                        }
                        if (!zContainsKey) {
                            r10.ᛶᛴᛵᲁ(r9);
                        }
                    }
                    LinkedHashMap linkedHashMap3 = wardDatabase.ᛲᛲᛸᲈ();
                    List list2 = r1.ᲁᲈᲁᛶ;
                    boolean[] zArr2 = new boolean[list2.size()];
                    for (Map.Entry entry : linkedHashMap3.entrySet()) {
                        ᛱᛲᛸᲁ r11 = (ᛱᛲᛸᲁ) entry.getKey();
                        for (ᛱᛲᛸᲁ r14 : (List) entry.getValue()) {
                            int size3 = list2.size() - 1;
                            if (size3 < 0) {
                                size3 = -1;
                                break;
                            }
                            while (true) {
                                int i5 = size3 - 1;
                                if (r14.ᛸᛲᛵᲁ(list2.get(size3))) {
                                    zArr2[size3] = true;
                                    break;
                                }
                                if (i5 < 0) {
                                    size3 = -1;
                                    break;
                                }
                                size3 = i5;
                            }
                            if (size3 < 0) {
                                ᛶᲀᲁᛲ.ᲁᲈᛳᛸ("A required type converter (", r14.ᲈᛵᲇᛶ(), ") for ", r11.ᲈᛵᲇᛶ(), " is missing in the database configuration.");
                                return null;
                            }
                            wardDatabase.ᛸᛳᛱᛷ.put(r14, list2.get(size3));
                        }
                    }
                    int size4 = list2.size() - 1;
                    if (size4 >= 0) {
                        while (true) {
                            int i6 = size4 - 1;
                            if (!zArr2[size4]) {
                                ᛶᲀᲁᛲ.ᛸᛳᛶᲁ(list2.get(size4), "Unexpected type converter ", ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                                return null;
                            }
                            if (i6 < 0) {
                                break;
                            }
                            size4 = i6;
                        }
                    }
                    wardDatabase.ᲇᛲᛲᛳ = r1.ᛴᛱᛲᛵ;
                    wardDatabase.ᛸᛲᛵᲁ = new ᛴᛸᛲᛶ(r1.ᛲᛲᛸᲈ);
                    Executor executor = wardDatabase.ᲇᛲᛲᛳ;
                    if (executor == null) {
                        executor = null;
                    }
                    ᛲᲁᲇᛱ r15 = ᲀᛷᛷᛱ.ᛶᛴᛵᲁ(ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(new ᛸᛷᲈᛲ(executor), ᲈᛳᛷᛷ.ᛸᛲᛵᲁ()));
                    wardDatabase.ᛶᛴᛵᲁ = r15;
                    ᲁᲇᛷᛱ r16 = r15.ᛴᛱᛲᛵ;
                    ᛴᛸᛲᛶ r17 = wardDatabase.ᛸᛲᛵᲁ;
                    if (r17 == null) {
                        r17 = null;
                    }
                    wardDatabase.ᲈᛵᲇᛶ = r16.ᲇᲀᛴᛸ(new ᛸᛷᲈᛲ(r17));
                    ᲈᲇᛱᲁ r18 = wardDatabase.ᲇᛸᛵᛶ;
                    if (r18 == null) {
                        r18 = null;
                    }
                    ᛸᛳᛴᛲ r19 = (ᛸᛳᛴᛲ) r18.ᛷᲈᛸᲀ;
                    if (r19 == null) {
                        r19 = null;
                        break;
                    }
                    while (!(r19 instanceof ᛴᲇᛱᛴ)) {
                        if (!(r19 instanceof ᛴᲁᲇᲈ)) {
                            r19 = null;
                            break;
                        }
                        r19 = ((ᛴᲁᲇᲈ) r19).ᲈᛵᲇᛶ();
                    }
                    ᲈᲇᛱᲁ r20 = wardDatabase.ᲇᛸᛵᛶ;
                    if (r20 == null) {
                        r20 = null;
                    }
                    ᛸᛳᛴᛲ r21 = (ᛸᛳᛴᛲ) r20.ᛷᲈᛸᲀ;
                    if (r21 != null) {
                        while (!(r21 instanceof ᛸᛲᛷᛳ)) {
                            if (r21 instanceof ᛴᲁᲇᲈ) {
                                r21 = ((ᛴᲁᲇᲈ) r21).ᲈᛵᲇᛶ();
                            }
                        }
                        r12 = r21;
                    }
                    return wardDatabase;
                }
                ᛱᛲᛸᲁ r22 = (ᛱᛲᛸᲁ) it2.next();
                int size5 = list.size() - 1;
                if (size5 >= 0) {
                    while (true) {
                        int i7 = size5 - 1;
                        if (r22.ᛸᛲᛵᲁ(list.get(size5))) {
                            zArr[size5] = true;
                            i3 = size5;
                            break;
                        }
                        if (i7 < 0) {
                            break;
                        }
                        size5 = i7;
                    }
                }
                if (i3 < 0) {
                    ᛶᲀᲁᛲ.ᛸᛴᲈᛳ(r22.ᲈᛵᲇᛶ(), "A required auto migration spec (", ") is missing in the database configuration.");
                    return null;
                }
                linkedHashMap.put(r22, list.get(i3));
            }
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Cannot find implementation for " + cls.getCanonicalName() + ". " + strConcat + " does not exist. Is Room annotation processor correctly configured?", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Cannot access the constructor " + cls.getCanonicalName(), e2);
        } catch (InstantiationException e3) {
            throw new RuntimeException("Failed to create an instance of " + cls.getCanonicalName(), e3);
        }
    }

    public final String toString() {
        switch (this.ᛴᛱᛲᛵ) {
            case 15:
                return "SharingStarted.Lazily";
            case 16:
                return "ReusedSlotId";
            case 20:
                int iHashCode = hashCode();
                ᛶᛸᛵᛶ.ᲀᛵᛵᲁ(16);
                return "CreationExtras.Key@" + Integer.toString(iHashCode, 16) + "<" + ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(String.class).ᲇᛲᛲᛳ() + ">";
            default:
                return super.toString();
        }
    }

    @Override // yyds.ᛲᲈᲈᛸ
    public final boolean ᛲᛴᲁᛷ(Object obj) {
        return false;
    }

    @Override // yyds.ᛱᲁᲀᛵ
    public final boolean ᛸᛳᛱᛷ(String str) {
        if (str == null) {
            return false;
        }
        int length = str.length();
        if (length == 0 || str.trim() != str) {
            return true;
        }
        char cCharAt = str.charAt(0);
        if ((cCharAt >= '0' && cCharAt <= '9') || cCharAt == '-') {
            return true;
        }
        for (int i = 0; i < length; i++) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 == '\r' || cCharAt2 == '\n' || cCharAt2 == '\t' || cCharAt2 == ' ' || ᛶᛸᛵᛶ.ᲁᛵᛵᛶ(cCharAt2) || cCharAt2 == '\b' || cCharAt2 == '\f' || cCharAt2 == '\n' || ᛶᛸᛵᛶ.ᲇᲀᛴᛸ(cCharAt2)) {
                return true;
            }
        }
        return ᛶᛸᛵᛶ.ᛳᲈᲁᛲ(str);
    }

    @Override // yyds.ᛶᲁᲀ
    public final ᛳᛶᛴᲁ ᲀᛵᛵᲁ(ᛳᛶᛴᲁ r1, ᛲᛷᛴᛶ r2) {
        return new ᲀᲁᲈᲇ(ᛲᛱᛱᲀ.ᛸᛲᛵᲁ(((ᛵᲁᲈᛴ) r1.get()).ᛴᛱᛲᛵ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ.asReadOnlyBuffer()));
    }

    @Override // yyds.ᛱᲇᛷᛷ
    public final ᛲᲇᛶᛲ ᲁᛱᲇᛳ(ᛸᲀᲈᛷ r3) {
        return new ᛵᛶᲁ(r3.ᛲᛲᛸᲈ(ᲀᲈᛷᲇ.class, InputStream.class));
    }

    @Override // yyds.ᛳᛶᛲ
    public final Object ᲁᲈᲁᛶ() {
        try {
            return new ᲀᛳᛳᲈ(MessageDigest.getInstance("SHA-256"));
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public final WardDatabase ᲈᛵᲇᛶ(Context context) {
        WardDatabase wardDatabase;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1385883411943424L);
        WardDatabase wardDatabase2 = WardDatabase.ᲁᲈᛳᛸ;
        if (wardDatabase2 != null) {
            return wardDatabase2;
        }
        synchronized (this) {
            wardDatabase = WardDatabase.ᲁᲈᛳᛸ;
            if (wardDatabase == null) {
                WardDatabase.ᛷᲈᛸᲀ.getClass();
                wardDatabase = ᛶᛴᛵᲁ(context);
                WardDatabase.ᲁᲈᛳᛸ = wardDatabase;
            }
        }
        return wardDatabase;
    }

    public /* synthetic */ ᲁᛳᲀᛸ(byte b) {
        this.ᛴᛱᛲᛵ = b;
    }
}
