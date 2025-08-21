package f;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.app.RemoteInput;
import android.content.Context;
import android.content.LocusId;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import f.m;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: NotificationCompatBuilder.java */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final Context f1276a;

    /* renamed from: b  reason: collision with root package name */
    public final Notification.Builder f1277b;

    /* renamed from: c  reason: collision with root package name */
    public final f.h f1278c;

    /* renamed from: d  reason: collision with root package name */
    public final Bundle f1279d;

    /* compiled from: NotificationCompatBuilder.java */
    /* loaded from: classes.dex */
    public static class a {
        public static Notification a(Notification.Builder builder) {
            return builder.build();
        }

        public static Notification.Builder b(Notification.Builder builder, int i6) {
            return builder.setPriority(i6);
        }

        public static Notification.Builder c(Notification.Builder builder, CharSequence charSequence) {
            return builder.setSubText(charSequence);
        }

        public static Notification.Builder d(Notification.Builder builder, boolean z5) {
            return builder.setUsesChronometer(z5);
        }
    }

    /* compiled from: NotificationCompatBuilder.java */
    /* loaded from: classes.dex */
    public static class b {
        public static Notification.Builder a(Notification.Builder builder, boolean z5) {
            return builder.setShowWhen(z5);
        }
    }

    /* compiled from: NotificationCompatBuilder.java */
    /* loaded from: classes.dex */
    public static class c {
        public static Notification.Builder a(Notification.Builder builder, Bundle bundle) {
            return builder.setExtras(bundle);
        }
    }

    /* compiled from: NotificationCompatBuilder.java */
    /* loaded from: classes.dex */
    public static class d {
        public static Notification.Builder a(Notification.Builder builder, Notification.Action action) {
            return builder.addAction(action);
        }

        public static Notification.Action.Builder b(Notification.Action.Builder builder, Bundle bundle) {
            return builder.addExtras(bundle);
        }

        public static Notification.Action.Builder c(Notification.Action.Builder builder, RemoteInput remoteInput) {
            return builder.addRemoteInput(remoteInput);
        }

        public static Notification.Action d(Notification.Action.Builder builder) {
            return builder.build();
        }

        public static Notification.Action.Builder e(int i6, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(i6, charSequence, pendingIntent);
        }

        public static String f(Notification notification) {
            return notification.getGroup();
        }

        public static Notification.Builder g(Notification.Builder builder, String str) {
            return builder.setGroup(str);
        }

        public static Notification.Builder h(Notification.Builder builder, boolean z5) {
            return builder.setGroupSummary(z5);
        }

        public static Notification.Builder i(Notification.Builder builder, boolean z5) {
            return builder.setLocalOnly(z5);
        }

        public static Notification.Builder j(Notification.Builder builder, String str) {
            return builder.setSortKey(str);
        }
    }

    /* compiled from: NotificationCompatBuilder.java */
    /* loaded from: classes.dex */
    public static class e {
        public static Notification.Builder a(Notification.Builder builder, String str) {
            return builder.addPerson(str);
        }

        public static Notification.Builder b(Notification.Builder builder, String str) {
            return builder.setCategory(str);
        }

        public static Notification.Builder c(Notification.Builder builder, int i6) {
            return builder.setColor(i6);
        }

        public static Notification.Builder d(Notification.Builder builder, Notification notification) {
            return builder.setPublicVersion(notification);
        }

        public static Notification.Builder e(Notification.Builder builder, Uri uri, Object obj) {
            return builder.setSound(uri, (AudioAttributes) obj);
        }

        public static Notification.Builder f(Notification.Builder builder, int i6) {
            return builder.setVisibility(i6);
        }
    }

    /* compiled from: NotificationCompatBuilder.java */
    /* loaded from: classes.dex */
    public static class f {
        public static Notification.Action.Builder a(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(icon, charSequence, pendingIntent);
        }

        public static Notification.Builder b(Notification.Builder builder, Object obj) {
            return builder.setSmallIcon((Icon) obj);
        }
    }

    /* compiled from: NotificationCompatBuilder.java */
    /* loaded from: classes.dex */
    public static class g {
        public static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z5) {
            return builder.setAllowGeneratedReplies(z5);
        }

        public static Notification.Builder b(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomBigContentView(remoteViews);
        }

        public static Notification.Builder c(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomContentView(remoteViews);
        }

        public static Notification.Builder d(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomHeadsUpContentView(remoteViews);
        }

        public static Notification.Builder e(Notification.Builder builder, CharSequence[] charSequenceArr) {
            return builder.setRemoteInputHistory(charSequenceArr);
        }
    }

    /* compiled from: NotificationCompatBuilder.java */
    /* loaded from: classes.dex */
    public static class h {
        public static Notification.Builder a(Context context, String str) {
            return new Notification.Builder(context, str);
        }

        public static Notification.Builder b(Notification.Builder builder, int i6) {
            return builder.setBadgeIconType(i6);
        }

        public static Notification.Builder c(Notification.Builder builder, boolean z5) {
            return builder.setColorized(z5);
        }

        public static Notification.Builder d(Notification.Builder builder, int i6) {
            return builder.setGroupAlertBehavior(i6);
        }

        public static Notification.Builder e(Notification.Builder builder, CharSequence charSequence) {
            return builder.setSettingsText(charSequence);
        }

        public static Notification.Builder f(Notification.Builder builder, String str) {
            return builder.setShortcutId(str);
        }

        public static Notification.Builder g(Notification.Builder builder, long j6) {
            return builder.setTimeoutAfter(j6);
        }
    }

    /* compiled from: NotificationCompatBuilder.java */
    /* loaded from: classes.dex */
    public static class i {
        public static Notification.Builder a(Notification.Builder builder, Person person) {
            return builder.addPerson(person);
        }

        public static Notification.Action.Builder b(Notification.Action.Builder builder, int i6) {
            return builder.setSemanticAction(i6);
        }
    }

    /* compiled from: NotificationCompatBuilder.java */
    /* renamed from: f.j$j  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0019j {
        public static Notification.Builder a(Notification.Builder builder, boolean z5) {
            return builder.setAllowSystemGeneratedContextualActions(z5);
        }

        public static Notification.Builder b(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
            return builder.setBubbleMetadata(bubbleMetadata);
        }

        public static Notification.Action.Builder c(Notification.Action.Builder builder, boolean z5) {
            return builder.setContextual(z5);
        }

        public static Notification.Builder d(Notification.Builder builder, Object obj) {
            return builder.setLocusId((LocusId) obj);
        }
    }

    /* compiled from: NotificationCompatBuilder.java */
    /* loaded from: classes.dex */
    public static class k {
        public static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z5) {
            return builder.setAuthenticationRequired(z5);
        }

        public static Notification.Builder b(Notification.Builder builder, int i6) {
            return builder.setForegroundServiceBehavior(i6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41, types: [java.lang.CharSequence, android.net.Uri, java.lang.String, long[]] */
    /* JADX WARN: Type inference failed for: r2v44 */
    public j(f.h hVar) {
        boolean z5;
        boolean z6;
        boolean z7;
        ArrayList<String> arrayList;
        ?? r22;
        int i6;
        Bundle bundle;
        int i7;
        int i8;
        Notification.Action.Builder e6;
        Bundle bundle2;
        Icon icon;
        int i9;
        new ArrayList();
        this.f1279d = new Bundle();
        this.f1278c = hVar;
        Context context = hVar.f1256a;
        this.f1276a = context;
        if (Build.VERSION.SDK_INT >= 26) {
            this.f1277b = h.a(context, hVar.f1271q);
        } else {
            this.f1277b = new Notification.Builder(hVar.f1256a);
        }
        Notification notification = hVar.f1273s;
        Bundle[] bundleArr = null;
        Notification.Builder lights = this.f1277b.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS);
        if ((notification.flags & 2) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        Notification.Builder ongoing = lights.setOngoing(z5);
        if ((notification.flags & 8) != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        Notification.Builder onlyAlertOnce = ongoing.setOnlyAlertOnce(z6);
        if ((notification.flags & 16) != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        onlyAlertOnce.setAutoCancel(z7).setDefaults(notification.defaults).setContentTitle(hVar.e).setContentText(hVar.f1260f).setContentInfo(null).setContentIntent(hVar.f1261g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setLargeIcon(hVar.f1262h).setNumber(hVar.f1263i).setProgress(0, 0, false);
        a.b(a.d(a.c(this.f1277b, null), false), hVar.f1264j);
        Iterator<f.e> it = hVar.f1257b.iterator();
        while (it.hasNext()) {
            f.e next = it.next();
            int i10 = Build.VERSION.SDK_INT;
            if (next.f1243b == null && (i9 = next.f1248h) != 0) {
                next.f1243b = IconCompat.b("", i9);
            }
            IconCompat iconCompat = next.f1243b;
            if (i10 >= 23) {
                if (iconCompat != null) {
                    icon = iconCompat.g(null);
                } else {
                    icon = null;
                }
                e6 = f.a(icon, next.f1249i, next.f1250j);
            } else {
                if (iconCompat != null) {
                    i8 = iconCompat.d();
                } else {
                    i8 = 0;
                }
                e6 = d.e(i8, next.f1249i, next.f1250j);
            }
            n[] nVarArr = next.f1244c;
            if (nVarArr != null) {
                int length = nVarArr.length;
                RemoteInput[] remoteInputArr = new RemoteInput[length];
                if (nVarArr.length <= 0) {
                    for (int i11 = 0; i11 < length; i11++) {
                        d.c(e6, remoteInputArr[i11]);
                    }
                } else {
                    n nVar = nVarArr[0];
                    throw null;
                }
            }
            if (next.f1242a != null) {
                bundle2 = new Bundle(next.f1242a);
            } else {
                bundle2 = new Bundle();
            }
            bundle2.putBoolean("android.support.allowGeneratedReplies", next.f1245d);
            int i12 = Build.VERSION.SDK_INT;
            if (i12 >= 24) {
                g.a(e6, next.f1245d);
            }
            bundle2.putInt("android.support.action.semanticAction", next.f1246f);
            if (i12 >= 28) {
                i.b(e6, next.f1246f);
            }
            if (i12 >= 29) {
                C0019j.c(e6, next.f1247g);
            }
            if (i12 >= 31) {
                k.a(e6, next.f1251k);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", next.e);
            d.b(e6, bundle2);
            d.a(this.f1277b, d.d(e6));
        }
        Bundle bundle3 = hVar.f1268n;
        if (bundle3 != null) {
            this.f1279d.putAll(bundle3);
        }
        int i13 = Build.VERSION.SDK_INT;
        b.a(this.f1277b, hVar.f1265k);
        d.i(this.f1277b, hVar.f1267m);
        d.g(this.f1277b, null);
        d.j(this.f1277b, null);
        d.h(this.f1277b, false);
        e.b(this.f1277b, null);
        e.c(this.f1277b, hVar.f1269o);
        e.f(this.f1277b, hVar.f1270p);
        e.d(this.f1277b, null);
        e.e(this.f1277b, notification.sound, notification.audioAttributes);
        if (i13 < 28) {
            ArrayList<m> arrayList2 = hVar.f1258c;
            if (arrayList2 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList<>(arrayList2.size());
                Iterator<m> it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    m next2 = it2.next();
                    String str = next2.f1284c;
                    if (str == null) {
                        if (next2.f1282a == null) {
                            str = "";
                        } else {
                            StringBuilder c6 = c.b.c("name:");
                            c6.append((Object) next2.f1282a);
                            str = c6.toString();
                        }
                    }
                    arrayList.add(str);
                }
            }
            ArrayList<String> arrayList3 = hVar.f1274t;
            if (arrayList == null) {
                arrayList = arrayList3;
            } else if (arrayList3 != null) {
                d.d dVar = new d.d(arrayList3.size() + arrayList.size());
                dVar.addAll(arrayList);
                dVar.addAll(arrayList3);
                arrayList = new ArrayList<>(dVar);
            }
        } else {
            arrayList = hVar.f1274t;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            for (String str2 : arrayList) {
                e.a(this.f1277b, str2);
            }
        }
        if (hVar.f1259d.size() > 0) {
            if (hVar.f1268n == null) {
                hVar.f1268n = new Bundle();
            }
            Bundle bundle4 = hVar.f1268n.getBundle("android.car.EXTENSIONS");
            bundle4 = bundle4 == null ? new Bundle() : bundle4;
            Bundle bundle5 = new Bundle(bundle4);
            Bundle bundle6 = new Bundle();
            int i14 = 0;
            while (i14 < hVar.f1259d.size()) {
                String num = Integer.toString(i14);
                f.e eVar = hVar.f1259d.get(i14);
                Object obj = f.k.f1280a;
                Bundle bundle7 = new Bundle();
                if (eVar.f1243b == null && (i7 = eVar.f1248h) != 0) {
                    eVar.f1243b = IconCompat.b("", i7);
                }
                IconCompat iconCompat2 = eVar.f1243b;
                if (iconCompat2 != null) {
                    i6 = iconCompat2.d();
                } else {
                    i6 = 0;
                }
                bundle7.putInt("icon", i6);
                bundle7.putCharSequence("title", eVar.f1249i);
                bundle7.putParcelable("actionIntent", eVar.f1250j);
                if (eVar.f1242a != null) {
                    bundle = new Bundle(eVar.f1242a);
                } else {
                    bundle = new Bundle();
                }
                bundle.putBoolean("android.support.allowGeneratedReplies", eVar.f1245d);
                bundle7.putBundle("extras", bundle);
                n[] nVarArr2 = eVar.f1244c;
                if (nVarArr2 != null) {
                    bundleArr = new Bundle[nVarArr2.length];
                    if (nVarArr2.length > 0) {
                        n nVar2 = nVarArr2[0];
                        new Bundle();
                        throw null;
                    }
                }
                bundle7.putParcelableArray("remoteInputs", bundleArr);
                bundle7.putBoolean("showsUserInterface", eVar.e);
                bundle7.putInt("semanticAction", eVar.f1246f);
                bundle6.putBundle(num, bundle7);
                i14++;
                bundleArr = null;
            }
            bundle4.putBundle("invisible_actions", bundle6);
            bundle5.putBundle("invisible_actions", bundle6);
            if (hVar.f1268n == null) {
                hVar.f1268n = new Bundle();
            }
            hVar.f1268n.putBundle("android.car.EXTENSIONS", bundle4);
            this.f1279d.putBundle("android.car.EXTENSIONS", bundle5);
        }
        int i15 = Build.VERSION.SDK_INT;
        if (i15 >= 24) {
            c.a(this.f1277b, hVar.f1268n);
            r22 = 0;
            g.e(this.f1277b, null);
        } else {
            r22 = 0;
        }
        if (i15 >= 26) {
            h.b(this.f1277b, 0);
            h.e(this.f1277b, r22);
            h.f(this.f1277b, r22);
            h.g(this.f1277b, 0L);
            h.d(this.f1277b, 0);
            if (!TextUtils.isEmpty(hVar.f1271q)) {
                this.f1277b.setSound(r22).setDefaults(0).setLights(0, 0, 0).setVibrate(r22);
            }
        }
        if (i15 >= 28) {
            Iterator<m> it3 = hVar.f1258c.iterator();
            while (it3.hasNext()) {
                m next3 = it3.next();
                Notification.Builder builder = this.f1277b;
                next3.getClass();
                i.a(builder, m.a.b(next3));
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            C0019j.a(this.f1277b, hVar.f1272r);
            C0019j.b(this.f1277b, null);
        }
    }
}
