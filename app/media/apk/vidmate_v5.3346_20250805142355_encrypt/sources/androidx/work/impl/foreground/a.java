package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import c0.c;
import c0.d;
import f0.e;
import g0.o;
import h0.k;
import j0.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import x.h;
import y.j;
/* compiled from: SystemForegroundDispatcher.java */
/* loaded from: classes.dex */
public final class a implements c, y.a {

    /* renamed from: k  reason: collision with root package name */
    public static final /* synthetic */ int f289k = 0;

    /* renamed from: a  reason: collision with root package name */
    public Context f290a;

    /* renamed from: b  reason: collision with root package name */
    public j f291b;

    /* renamed from: c  reason: collision with root package name */
    public final j0.a f292c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f293d = new Object();
    public String e;

    /* renamed from: f  reason: collision with root package name */
    public final LinkedHashMap f294f;

    /* renamed from: g  reason: collision with root package name */
    public final HashMap f295g;

    /* renamed from: h  reason: collision with root package name */
    public final HashSet f296h;

    /* renamed from: i  reason: collision with root package name */
    public final d f297i;

    /* renamed from: j  reason: collision with root package name */
    public InterfaceC0006a f298j;

    /* compiled from: SystemForegroundDispatcher.java */
    /* renamed from: androidx.work.impl.foreground.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0006a {
    }

    static {
        h.b("SystemFgDispatcher");
    }

    public a(Context context) {
        this.f290a = context;
        j b6 = j.b(context);
        this.f291b = b6;
        j0.a aVar = b6.f4717d;
        this.f292c = aVar;
        this.e = null;
        this.f294f = new LinkedHashMap();
        this.f296h = new HashSet();
        this.f295g = new HashMap();
        this.f297i = new d(this.f290a, aVar, this);
        this.f291b.f4718f.b(this);
    }

    public static Intent b(Context context, String str, x.d dVar) {
        Intent intent = new Intent(context, SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", dVar.f4605a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", dVar.f4606b);
        intent.putExtra("KEY_NOTIFICATION", dVar.f4607c);
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent d(Context context, String str, x.d dVar) {
        Intent intent = new Intent(context, SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NOTIFICATION_ID", dVar.f4605a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", dVar.f4606b);
        intent.putExtra("KEY_NOTIFICATION", dVar.f4607c);
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    @Override // y.a
    public final void a(String str, boolean z5) {
        boolean z6;
        Map.Entry entry;
        synchronized (this.f293d) {
            try {
                o oVar = (o) this.f295g.remove(str);
                if (oVar != null) {
                    z6 = this.f296h.remove(oVar);
                } else {
                    z6 = false;
                }
                if (z6) {
                    this.f297i.b(this.f296h);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        x.d dVar = (x.d) this.f294f.remove(str);
        if (str.equals(this.e) && this.f294f.size() > 0) {
            Iterator it = this.f294f.entrySet().iterator();
            Object next = it.next();
            while (true) {
                entry = (Map.Entry) next;
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
            }
            this.e = (String) entry.getKey();
            if (this.f298j != null) {
                x.d dVar2 = (x.d) entry.getValue();
                InterfaceC0006a interfaceC0006a = this.f298j;
                SystemForegroundService systemForegroundService = (SystemForegroundService) interfaceC0006a;
                systemForegroundService.f286b.post(new f0.c(systemForegroundService, dVar2.f4605a, dVar2.f4607c, dVar2.f4606b));
                SystemForegroundService systemForegroundService2 = (SystemForegroundService) this.f298j;
                systemForegroundService2.f286b.post(new e(systemForegroundService2, dVar2.f4605a));
            }
        }
        InterfaceC0006a interfaceC0006a2 = this.f298j;
        if (dVar != null && interfaceC0006a2 != null) {
            h a6 = h.a();
            String.format("Removing Notification (id: %s, workSpecId: %s ,notificationType: %s)", Integer.valueOf(dVar.f4605a), str, Integer.valueOf(dVar.f4606b));
            a6.getClass();
            SystemForegroundService systemForegroundService3 = (SystemForegroundService) interfaceC0006a2;
            systemForegroundService3.f286b.post(new e(systemForegroundService3, dVar.f4605a));
        }
    }

    @Override // c0.c
    public final void c(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                h a6 = h.a();
                String.format("Constraints unmet for WorkSpec %s", str);
                a6.getClass();
                j jVar = this.f291b;
                ((b) jVar.f4717d).a(new k(jVar, str, true));
            }
        }
    }

    @Override // c0.c
    public final void e(List<String> list) {
    }

    public final void f(Intent intent) {
        int i6 = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        h a6 = h.a();
        String.format("Notifying with (id: %s, workSpecId: %s, notificationType: %s)", Integer.valueOf(intExtra), stringExtra, Integer.valueOf(intExtra2));
        a6.getClass();
        if (notification != null && this.f298j != null) {
            this.f294f.put(stringExtra, new x.d(intExtra, intExtra2, notification));
            if (TextUtils.isEmpty(this.e)) {
                this.e = stringExtra;
                SystemForegroundService systemForegroundService = (SystemForegroundService) this.f298j;
                systemForegroundService.f286b.post(new f0.c(systemForegroundService, intExtra, notification, intExtra2));
                return;
            }
            SystemForegroundService systemForegroundService2 = (SystemForegroundService) this.f298j;
            systemForegroundService2.f286b.post(new f0.d(systemForegroundService2, intExtra, notification));
            if (intExtra2 != 0 && Build.VERSION.SDK_INT >= 29) {
                for (Map.Entry entry : this.f294f.entrySet()) {
                    i6 |= ((x.d) entry.getValue()).f4606b;
                }
                x.d dVar = (x.d) this.f294f.get(this.e);
                if (dVar != null) {
                    SystemForegroundService systemForegroundService3 = (SystemForegroundService) this.f298j;
                    systemForegroundService3.f286b.post(new f0.c(systemForegroundService3, dVar.f4605a, dVar.f4607c, i6));
                }
            }
        }
    }
}
