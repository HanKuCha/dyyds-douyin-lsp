package yyds;

import android.R;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛴᲈᛴ {
    public int ᛲᛲᛸᲈ;
    public CharSequence ᛴᛱᛲᛵ;
    public final ArrayList ᛶᛲᲁᲀ;
    public final Context ᛶᛴᛵᲁ;
    public final String ᛷᲈᛸᲀ;
    public int ᛸᛳᛱᛷ;
    public Bundle ᲀᛵᛵᲁ;
    public final Notification ᲁᲈᛳᛸ;
    public byte ᲁᲈᲁᛶ;
    public CharSequence ᲇᛸᛵᛶ;
    public final ArrayList ᲈᛵᲇᛶ = new ArrayList();
    public final ArrayList ᲇᛲᛲᛳ = new ArrayList();
    public final ArrayList ᛸᛲᛵᲁ = new ArrayList();

    public ᛲᛴᲈᛴ(Context context, String str) {
        Notification notification = new Notification();
        this.ᲁᲈᛳᛸ = notification;
        this.ᛶᛴᛵᲁ = context;
        this.ᛷᲈᛸᲀ = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.ᛲᛲᛸᲈ = 0;
        this.ᛶᛲᲁᲀ = new ArrayList();
    }

    public static CharSequence ᲇᛲᛲᛳ(String str) {
        return str.length() > 5120 ? str.subSequence(0, 5120) : str;
    }

    public final void ᛶᛴᛵᲁ(String str, PendingIntent pendingIntent) {
        this.ᲈᛵᲇᛶ.add(new ᲀᲈᛸᛴ(str, pendingIntent));
    }

    public final void ᛸᛲᛵᲁ(String str) {
        this.ᲇᛸᛵᛶ = ᲇᛲᛲᛳ(str);
    }

    public final void ᲇᛸᛵᛶ() {
        this.ᲁᲈᛳᛸ.icon = R.drawable.stat_sys_download;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x016e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0177  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [android.app.Notification, java.lang.String] */
    public final Notification ᲈᛵᲇᛶ() {
        int i;
        Notification notification;
        boolean z;
        Icon icon;
        String resPackage;
        Icon iconCreateWithBitmap;
        ColorStateList colorStateList;
        PorterDuff.Mode mode;
        Icon iconCreateWithContentUri;
        Uri uri;
        int i2;
        Bundle bundle = new Bundle();
        Context context = this.ᛶᛴᛵᲁ;
        String str = this.ᛷᲈᛸᲀ;
        Notification.Builder builder = new Notification.Builder(context, str);
        Notification notification2 = this.ᲁᲈᛳᛸ;
        Notification notification3 = null;
        boolean z2 = false;
        builder.setWhen(notification2.when).setSmallIcon(notification2.icon, notification2.iconLevel).setContent(notification2.contentView).setTicker(notification2.tickerText, null).setVibrate(notification2.vibrate).setLights(notification2.ledARGB, notification2.ledOnMS, notification2.ledOffMS).setOngoing((notification2.flags & 2) != 0).setOnlyAlertOnce((notification2.flags & 8) != 0).setAutoCancel((notification2.flags & 16) != 0).setDefaults(notification2.defaults).setContentTitle(this.ᲇᛸᛵᛶ).setContentText(this.ᛴᛱᛲᛵ).setContentInfo(null).setContentIntent(null).setDeleteIntent(notification2.deleteIntent).setFullScreenIntent(null, (notification2.flags & 128) != 0).setNumber(0).setProgress(this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ, false);
        builder.setLargeIcon((Icon) null);
        builder.setSubText(null).setUsesChronometer(false).setPriority(this.ᛲᛲᛸᲈ);
        for (ᲀᲈᛸᛴ r6 : this.ᲈᛵᲇᛶ) {
            IconCompat iconCompat = r6.ᲈᛵᲇᛶ;
            if (iconCompat == null && (i2 = r6.ᛸᛲᛵᲁ) != 0) {
                iconCompat = IconCompat.ᛶᛴᛵᲁ(i2);
                r6.ᲈᛵᲇᛶ = iconCompat;
            }
            Bundle bundle2 = r6.ᛶᛴᛵᲁ;
            if (iconCompat != null) {
                int i3 = iconCompat.ᛶᛴᛵᲁ;
                Notification notification4 = notification3;
                switch (i3) {
                    case -1:
                        z = z2;
                        icon = (Icon) iconCompat.ᲈᛵᲇᛶ;
                        notification = notification4;
                        break;
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                    default:
                        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Unknown type");
                        return notification4;
                    case 1:
                        z = z2;
                        iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.ᲈᛵᲇᛶ);
                        colorStateList = iconCompat.ᛲᛲᛸᲈ;
                        if (colorStateList != null) {
                            iconCreateWithBitmap.setTintList(colorStateList);
                        }
                        mode = iconCompat.ᲁᲈᲁᛶ;
                        icon = iconCreateWithBitmap;
                        notification = notification4;
                        if (mode != IconCompat.ᛷᲈᛸᲀ) {
                            iconCreateWithBitmap.setTintMode(mode);
                            icon = iconCreateWithBitmap;
                            notification = notification4;
                        }
                        break;
                    case 2:
                        z = z2;
                        if (i3 == -1) {
                            resPackage = ((Icon) iconCompat.ᲈᛵᲇᛶ).getResPackage();
                        } else {
                            if (i3 != 2) {
                                ᛶᲀᲁᛲ.ᛵᲇᛴᲇ(iconCompat, "called getResPackage() on ");
                                return notification4;
                            }
                            String str2 = iconCompat.ᲀᛵᛵᲁ;
                            resPackage = (str2 == null || TextUtils.isEmpty(str2)) ? ((String) iconCompat.ᲈᛵᲇᛶ).split(":", -1)[z ? 1 : 0] : iconCompat.ᲀᛵᛵᲁ;
                        }
                        iconCreateWithBitmap = Icon.createWithResource(resPackage, iconCompat.ᲇᛸᛵᛶ);
                        colorStateList = iconCompat.ᛲᛲᛸᲈ;
                        if (colorStateList != null) {
                            iconCreateWithBitmap.setTintList(colorStateList);
                        }
                        mode = iconCompat.ᲁᲈᲁᛶ;
                        icon = iconCreateWithBitmap;
                        notification = notification4;
                        if (mode != IconCompat.ᛷᲈᛸᲀ) {
                            iconCreateWithBitmap.setTintMode(mode);
                            icon = iconCreateWithBitmap;
                            notification = notification4;
                        }
                        break;
                    case 3:
                        z = z2;
                        iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.ᲈᛵᲇᛶ, iconCompat.ᲇᛸᛵᛶ, iconCompat.ᛴᛱᛲᛵ);
                        colorStateList = iconCompat.ᛲᛲᛸᲈ;
                        if (colorStateList != null) {
                            iconCreateWithBitmap.setTintList(colorStateList);
                        }
                        mode = iconCompat.ᲁᲈᲁᛶ;
                        icon = iconCreateWithBitmap;
                        notification = notification4;
                        if (mode != IconCompat.ᛷᲈᛸᲀ) {
                            iconCreateWithBitmap.setTintMode(mode);
                            icon = iconCreateWithBitmap;
                            notification = notification4;
                        }
                        break;
                    case 4:
                        iconCreateWithContentUri = Icon.createWithContentUri((String) iconCompat.ᲈᛵᲇᛶ);
                        z = z2;
                        iconCreateWithBitmap = iconCreateWithContentUri;
                        colorStateList = iconCompat.ᛲᛲᛸᲈ;
                        if (colorStateList != null) {
                            iconCreateWithBitmap.setTintList(colorStateList);
                        }
                        mode = iconCompat.ᲁᲈᲁᛶ;
                        icon = iconCreateWithBitmap;
                        notification = notification4;
                        if (mode != IconCompat.ᛷᲈᛸᲀ) {
                            iconCreateWithBitmap.setTintMode(mode);
                            icon = iconCreateWithBitmap;
                            notification = notification4;
                        }
                        break;
                    case 5:
                        iconCreateWithContentUri = Icon.createWithAdaptiveBitmap((Bitmap) iconCompat.ᲈᛵᲇᛶ);
                        z = z2;
                        iconCreateWithBitmap = iconCreateWithContentUri;
                        colorStateList = iconCompat.ᛲᛲᛸᲈ;
                        if (colorStateList != null) {
                            iconCreateWithBitmap.setTintList(colorStateList);
                        }
                        mode = iconCompat.ᲁᲈᲁᛶ;
                        icon = iconCreateWithBitmap;
                        notification = notification4;
                        if (mode != IconCompat.ᛷᲈᛸᲀ) {
                            iconCreateWithBitmap.setTintMode(mode);
                            icon = iconCreateWithBitmap;
                            notification = notification4;
                        }
                        break;
                    case 6:
                        if (i3 == -1) {
                            uri = ((Icon) iconCompat.ᲈᛵᲇᛶ).getUri();
                        } else {
                            if (i3 != 4 && i3 != 6) {
                                ᛶᲀᲁᛲ.ᛵᲇᛴᲇ(iconCompat, "called getUri() on ");
                                return notification4;
                            }
                            uri = Uri.parse((String) iconCompat.ᲈᛵᲇᛶ);
                        }
                        iconCreateWithContentUri = Icon.createWithAdaptiveBitmapContentUri(uri);
                        z = z2;
                        iconCreateWithBitmap = iconCreateWithContentUri;
                        colorStateList = iconCompat.ᛲᛲᛸᲈ;
                        if (colorStateList != null) {
                            iconCreateWithBitmap.setTintList(colorStateList);
                        }
                        mode = iconCompat.ᲁᲈᲁᛶ;
                        icon = iconCreateWithBitmap;
                        notification = notification4;
                        if (mode != IconCompat.ᛷᲈᛸᲀ) {
                            iconCreateWithBitmap.setTintMode(mode);
                            icon = iconCreateWithBitmap;
                            notification = notification4;
                        }
                        break;
                }
            } else {
                notification = notification3;
                z = z2;
                icon = notification3;
            }
            Notification.Action.Builder builder2 = new Notification.Action.Builder(icon, r6.ᲇᛸᛵᛶ, r6.ᛴᛱᛲᛵ);
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putBoolean("android.support.allowGeneratedReplies", true);
            builder2.setAllowGeneratedReplies(true);
            boolean z3 = z;
            bundle3.putInt("android.support.action.semanticAction", z3 ? 1 : 0);
            builder2.setSemanticAction(z3 ? 1 : 0);
            builder2.setContextual(z3);
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 31) {
                ᲇᲇᛲᛱ.ᛸᛲᛵᲁ(builder2);
            }
            if (i4 >= 37) {
                ᲇᛴᲀᛵ.ᛶᛴᛵᲁ(builder2);
                ᲇᛴᲀᛵ.ᲈᛵᲇᛶ(builder2);
            }
            bundle3.putBoolean("android.support.action.showsUserInterface", r6.ᲇᛲᛲᛳ);
            builder2.addExtras(bundle3);
            builder.addAction(builder2.build());
            notification3 = notification;
            z2 = false;
        }
        ?? r16 = notification3;
        Bundle bundle4 = this.ᲀᛵᛵᲁ;
        if (bundle4 != null) {
            bundle.putAll(bundle4);
        }
        builder.setShowWhen(true);
        builder.setLocalOnly(false);
        builder.setGroup(r16);
        builder.setSortKey(r16);
        builder.setGroupSummary(false);
        builder.setCategory(r16);
        builder.setColor(0);
        builder.setVisibility(0);
        builder.setPublicVersion(r16);
        builder.setSound(notification2.sound, notification2.audioAttributes);
        ArrayList arrayList = this.ᛶᛲᲁᲀ;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                builder.addPerson((String) it.next());
            }
        }
        ArrayList arrayList2 = this.ᛸᛲᛵᲁ;
        if (arrayList2.size() > 0) {
            Bundle bundle5 = this.ᲀᛵᛵᲁ;
            if (bundle5 == null) {
                bundle5 = new Bundle();
                this.ᲀᛵᛵᲁ = bundle5;
            }
            Bundle bundle6 = bundle5.getBundle("android.car.EXTENSIONS");
            if (bundle6 == null) {
                bundle6 = new Bundle();
            }
            Bundle bundle7 = new Bundle(bundle6);
            Bundle bundle8 = new Bundle();
            int i5 = 0;
            while (i5 < arrayList2.size()) {
                String string = Integer.toString(i5);
                ᲀᲈᛸᛴ r13 = (ᲀᲈᛸᛴ) arrayList2.get(i5);
                Bundle bundle9 = new Bundle();
                IconCompat iconCompat2 = r13.ᲈᛵᲇᛶ;
                if (iconCompat2 == null && (i = r13.ᛸᛲᛵᲁ) != 0) {
                    iconCompat2 = IconCompat.ᛶᛴᛵᲁ(i);
                    r13.ᲈᛵᲇᛶ = iconCompat2;
                }
                Bundle bundle10 = r13.ᛶᛴᛵᲁ;
                ArrayList arrayList3 = arrayList2;
                bundle9.putInt("icon", iconCompat2 != null ? iconCompat2.ᲈᛵᲇᛶ() : 0);
                bundle9.putCharSequence("title", r13.ᲇᛸᛵᛶ);
                bundle9.putParcelable("actionIntent", r13.ᛴᛱᛲᛵ);
                Bundle bundle11 = new Bundle(bundle10);
                bundle11.putBoolean("android.support.allowGeneratedReplies", true);
                bundle9.putBundle("extras", bundle11);
                bundle9.putParcelableArray("remoteInputs", null);
                bundle9.putBoolean("showsUserInterface", r13.ᲇᛲᛲᛳ);
                bundle9.putInt("semanticAction", 0);
                bundle8.putBundle(string, bundle9);
                i5++;
                arrayList2 = arrayList3;
            }
            bundle6.putBundle("invisible_actions", bundle8);
            bundle7.putBundle("invisible_actions", bundle8);
            Bundle bundle12 = this.ᲀᛵᛵᲁ;
            if (bundle12 == null) {
                bundle12 = new Bundle();
                this.ᲀᛵᛵᲁ = bundle12;
            }
            bundle12.putBundle("android.car.EXTENSIONS", bundle6);
            bundle.putBundle("android.car.EXTENSIONS", bundle7);
        }
        builder.setExtras(this.ᲀᛵᛵᲁ);
        builder.setRemoteInputHistory(null);
        builder.setBadgeIconType(0);
        builder.setSettingsText(null);
        builder.setShortcutId(null);
        builder.setTimeoutAfter(0L);
        builder.setGroupAlertBehavior(0);
        if (!TextUtils.isEmpty(str)) {
            builder.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        Iterator it2 = this.ᲇᛲᛲᛳ.iterator();
        if (it2.hasNext()) {
            it2.next().getClass();
            ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
            return null;
        }
        builder.setAllowSystemGeneratedContextualActions(true);
        builder.setBubbleMetadata(null);
        if (Build.VERSION.SDK_INT >= 36) {
            ᛲᛱᛴᛸ.ᲇᛸᛵᛶ(builder);
        }
        return builder.build();
    }
}
