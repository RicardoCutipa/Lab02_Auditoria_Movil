package f;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.os.Build;
import android.os.Bundle;
import com.video.fun.app.R;
import f.j;
import java.util.ArrayList;
/* compiled from: NotificationCompat.java */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public Context f1256a;
    public CharSequence e;

    /* renamed from: f  reason: collision with root package name */
    public CharSequence f1260f;

    /* renamed from: g  reason: collision with root package name */
    public PendingIntent f1261g;

    /* renamed from: h  reason: collision with root package name */
    public Bitmap f1262h;

    /* renamed from: i  reason: collision with root package name */
    public int f1263i;

    /* renamed from: j  reason: collision with root package name */
    public int f1264j;

    /* renamed from: l  reason: collision with root package name */
    public i f1266l;

    /* renamed from: n  reason: collision with root package name */
    public Bundle f1268n;

    /* renamed from: q  reason: collision with root package name */
    public String f1271q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f1272r;

    /* renamed from: s  reason: collision with root package name */
    public Notification f1273s;
    @Deprecated

    /* renamed from: t  reason: collision with root package name */
    public ArrayList<String> f1274t;

    /* renamed from: b  reason: collision with root package name */
    public ArrayList<e> f1257b = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    public ArrayList<m> f1258c = new ArrayList<>();

    /* renamed from: d  reason: collision with root package name */
    public ArrayList<e> f1259d = new ArrayList<>();

    /* renamed from: k  reason: collision with root package name */
    public boolean f1265k = true;

    /* renamed from: m  reason: collision with root package name */
    public boolean f1267m = false;

    /* renamed from: o  reason: collision with root package name */
    public int f1269o = 0;

    /* renamed from: p  reason: collision with root package name */
    public int f1270p = 0;

    /* compiled from: NotificationCompat.java */
    /* loaded from: classes.dex */
    public static class a {
        public static AudioAttributes a(AudioAttributes.Builder builder) {
            return builder.build();
        }

        public static AudioAttributes.Builder b() {
            return new AudioAttributes.Builder();
        }

        public static AudioAttributes.Builder c(AudioAttributes.Builder builder, int i6) {
            return builder.setContentType(i6);
        }

        public static AudioAttributes.Builder d(AudioAttributes.Builder builder, int i6) {
            return builder.setLegacyStreamType(i6);
        }

        public static AudioAttributes.Builder e(AudioAttributes.Builder builder, int i6) {
            return builder.setUsage(i6);
        }
    }

    public h(Context context, String str) {
        Notification notification = new Notification();
        this.f1273s = notification;
        this.f1256a = context;
        this.f1271q = str;
        notification.when = System.currentTimeMillis();
        this.f1273s.audioStreamType = -1;
        this.f1264j = 0;
        this.f1274t = new ArrayList<>();
        this.f1272r = true;
    }

    public static CharSequence b(String str) {
        if (str == null) {
            return str;
        }
        if (str.length() > 5120) {
            return str.subSequence(0, 5120);
        }
        return str;
    }

    public final Notification a() {
        Notification a6;
        Bundle bundle;
        j jVar = new j(this);
        i iVar = jVar.f1278c.f1266l;
        if (iVar != null) {
            iVar.b(jVar);
        }
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 26) {
            a6 = j.a.a(jVar.f1277b);
        } else if (i6 >= 24) {
            a6 = j.a.a(jVar.f1277b);
        } else {
            j.c.a(jVar.f1277b, jVar.f1279d);
            a6 = j.a.a(jVar.f1277b);
        }
        jVar.f1278c.getClass();
        if (iVar != null) {
            jVar.f1278c.f1266l.getClass();
        }
        if (iVar != null && (bundle = a6.extras) != null) {
            iVar.a(bundle);
        }
        return a6;
    }

    public final void c(Bitmap bitmap) {
        if (bitmap != null && Build.VERSION.SDK_INT < 27) {
            Resources resources = this.f1256a.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_width);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_height);
            if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
                double min = Math.min(dimensionPixelSize / Math.max(1, bitmap.getWidth()), dimensionPixelSize2 / Math.max(1, bitmap.getHeight()));
                bitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * min), (int) Math.ceil(bitmap.getHeight() * min), true);
            }
        }
        this.f1262h = bitmap;
    }

    public final void d(i iVar) {
        if (this.f1266l != iVar) {
            this.f1266l = iVar;
            if (iVar.f1275a != this) {
                iVar.f1275a = this;
                d(iVar);
            }
        }
    }
}
