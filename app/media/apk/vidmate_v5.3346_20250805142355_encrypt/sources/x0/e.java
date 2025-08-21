package x0;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Message;
import android.util.Log;
import android.util.TypedValue;
import com.video.fun.app.R;
import java.lang.reflect.Modifier;
import m.a;
/* loaded from: classes.dex */
public final class e extends f {

    /* renamed from: c  reason: collision with root package name */
    public static final Object f4644c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public static final e f4645d = new e();

    @SuppressLint({"HandlerLeak"})
    /* loaded from: classes.dex */
    public class a extends k1.b {

        /* renamed from: a  reason: collision with root package name */
        public final Context f4646a;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public a(android.content.Context r2) {
            /*
                r0 = this;
                x0.e.this = r1
                android.os.Looper r1 = android.os.Looper.myLooper()
                if (r1 != 0) goto Ld
                android.os.Looper r1 = android.os.Looper.getMainLooper()
                goto L11
            Ld:
                android.os.Looper r1 = android.os.Looper.myLooper()
            L11:
                r0.<init>(r1)
                android.content.Context r1 = r2.getApplicationContext()
                r0.f4646a = r1
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: x0.e.a.<init>(x0.e, android.content.Context):void");
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            PendingIntent activity;
            int i6 = message.what;
            boolean z5 = true;
            if (i6 != 1) {
                StringBuilder sb = new StringBuilder(50);
                sb.append("Don't know how to handle this message: ");
                sb.append(i6);
                Log.w("GoogleApiAvailability", sb.toString());
                return;
            }
            int c6 = e.this.c(this.f4646a);
            e.this.getClass();
            boolean z6 = i.f4650a;
            if (c6 != 1 && c6 != 2 && c6 != 3 && c6 != 9) {
                z5 = false;
            }
            if (z5) {
                e eVar = e.this;
                Context context = this.f4646a;
                Intent a6 = eVar.a(c6, context, "n");
                if (a6 == null) {
                    activity = null;
                } else {
                    activity = PendingIntent.getActivity(context, 0, a6, 134217728);
                }
                eVar.e(context, c6, activity);
            }
        }
    }

    @Override // x0.f
    public final Intent a(int i6, Context context, String str) {
        return super.a(i6, context, str);
    }

    @Override // x0.f
    public final int b(Context context, int i6) {
        return super.b(context, i6);
    }

    public final int c(Context context) {
        return super.b(context, f.f4648a);
    }

    public final void d(Activity activity, int i6, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog.Builder builder;
        String string;
        AlertDialog create;
        a1.q qVar = new a1.q(activity, super.a(i6, activity, "d"));
        if (i6 == 0) {
            create = null;
        } else {
            TypedValue typedValue = new TypedValue();
            activity.getTheme().resolveAttribute(16843529, typedValue, true);
            if ("Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId))) {
                builder = new AlertDialog.Builder(activity, 5);
            } else {
                builder = null;
            }
            if (builder == null) {
                builder = new AlertDialog.Builder(activity);
            }
            builder.setMessage(a1.c.b(activity, i6));
            if (onCancelListener != null) {
                builder.setOnCancelListener(onCancelListener);
            }
            Resources resources = activity.getResources();
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        string = resources.getString(17039370);
                    } else {
                        string = resources.getString(R.string.common_google_play_services_enable_button);
                    }
                } else {
                    string = resources.getString(R.string.common_google_play_services_update_button);
                }
            } else {
                string = resources.getString(R.string.common_google_play_services_install_button);
            }
            if (string != null) {
                builder.setPositiveButton(string, qVar);
            }
            String c6 = a1.c.c(activity, i6);
            if (c6 != null) {
                builder.setTitle(c6);
            }
            create = builder.create();
        }
        if (create == null) {
            return;
        }
        if (activity instanceof m.e) {
            m.g gVar = ((m.f) ((m.e) activity).f2343c.f96b).f2355d;
            k kVar = new k();
            create.setOnCancelListener(null);
            create.setOnDismissListener(null);
            kVar.Z = create;
            if (onCancelListener != null) {
                kVar.f4656a0 = onCancelListener;
            }
            kVar.X = false;
            kVar.Y = true;
            gVar.getClass();
            m.a aVar = new m.a(gVar);
            int modifiers = k.class.getModifiers();
            if (!k.class.isAnonymousClass() && Modifier.isPublic(modifiers) && (!k.class.isMemberClass() || Modifier.isStatic(modifiers))) {
                kVar.f2323q = aVar.f2274a;
                String str = kVar.f2331y;
                if (str != null && !"GooglePlayServicesErrorDialog".equals(str)) {
                    throw new IllegalStateException("Can't change tag of fragment " + kVar + ": was " + kVar.f2331y + " now GooglePlayServicesErrorDialog");
                }
                kVar.f2331y = "GooglePlayServicesErrorDialog";
                aVar.w(new a.C0038a(1, kVar));
                aVar.y(false);
                return;
            }
            StringBuilder c7 = c.b.c("Fragment ");
            c7.append(k.class.getCanonicalName());
            c7.append(" must be a public static class to be  properly recreated from");
            c7.append(" instance state.");
            throw new IllegalStateException(c7.toString());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        c cVar = new c();
        create.setOnCancelListener(null);
        create.setOnDismissListener(null);
        cVar.f4639a = create;
        if (onCancelListener != null) {
            cVar.f4640b = onCancelListener;
        }
        cVar.show(fragmentManager, "GooglePlayServicesErrorDialog");
    }

    @TargetApi(20)
    public final void e(Context context, int i6, PendingIntent pendingIntent) {
        String c6;
        String b6;
        int i7;
        if (i6 == 18) {
            new a(context).sendEmptyMessageDelayed(1, 120000L);
        } else if (pendingIntent == null) {
            if (i6 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
            }
        } else {
            if (i6 == 6) {
                c6 = a1.c.d(context, "common_google_play_services_resolution_required_title");
            } else {
                c6 = a1.c.c(context, i6);
            }
            if (c6 == null) {
                c6 = context.getResources().getString(R.string.common_google_play_services_notification_ticker);
            }
            if (i6 == 6) {
                b6 = a1.c.e(context, "common_google_play_services_resolution_required_text", a1.c.a(context));
            } else {
                b6 = a1.c.b(context, i6);
            }
            Resources resources = context.getResources();
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            f.h hVar = new f.h(context, null);
            hVar.f1267m = true;
            hVar.f1273s.flags |= 16;
            hVar.e = f.h.b(c6);
            f.g gVar = new f.g();
            gVar.f1255b = f.h.b(b6);
            hVar.d(gVar);
            PackageManager packageManager = context.getPackageManager();
            if (e1.d.f1181a == null) {
                e1.d.f1181a = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
            }
            if (e1.d.f1181a.booleanValue()) {
                hVar.f1273s.icon = context.getApplicationInfo().icon;
                hVar.f1264j = 2;
                if (e1.d.a(context)) {
                    hVar.f1257b.add(new f.e(resources.getString(R.string.common_open_on_phone), pendingIntent));
                } else {
                    hVar.f1261g = pendingIntent;
                }
            } else {
                hVar.f1273s.icon = 17301642;
                hVar.f1273s.tickerText = f.h.b(resources.getString(R.string.common_google_play_services_notification_ticker));
                hVar.f1273s.when = System.currentTimeMillis();
                hVar.f1261g = pendingIntent;
                hVar.f1260f = f.h.b(b6);
            }
            if (e1.e.a()) {
                if (e1.e.a()) {
                    synchronized (f4644c) {
                    }
                    NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
                    String string = context.getResources().getString(R.string.common_google_play_services_notification_channel_name);
                    if (notificationChannel == null) {
                        notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
                    } else if (!string.contentEquals(notificationChannel.getName())) {
                        notificationChannel.setName(string);
                        notificationManager.createNotificationChannel(notificationChannel);
                    }
                    hVar.f1271q = "com.google.android.gms.availability";
                } else {
                    throw new IllegalStateException();
                }
            }
            Notification a6 = hVar.a();
            if (i6 != 1 && i6 != 2 && i6 != 3) {
                i7 = 39789;
            } else {
                i7 = 10436;
                i.f4652c.set(false);
            }
            notificationManager.notify(i7, a6);
        }
    }
}
