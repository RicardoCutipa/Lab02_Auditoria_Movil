package com.wandoujia.base.services;

import android.app.AlarmManager;
import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.snaptube.base.BaseService;
import com.snaptube.util.ProductionEnv;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import o.o18;
import o.yn5;
/* loaded from: classes4.dex */
public abstract class AlarmService extends BaseService {
    public static List g;
    public CountDownTimer a;
    public Thread b;
    public int c;
    public String d;
    public boolean e = false;
    public final Handler f = new a();

    /* loaded from: classes4.dex */
    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1000) {
                AlarmService alarmService = AlarmService.this;
                alarmService.c--;
                if (AlarmService.this.c == 0) {
                    AlarmService.this.stopSelf();
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b extends CountDownTimer {
        public b(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            AlarmService.this.e = true;
            ProductionEnv.d("AlarmService", "scheduleCheck completed");
            AlarmService.this.stopSelf();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            if (!AlarmService.this.e && AlarmService.this.c == 0) {
                cancel();
                onFinish();
            }
        }
    }

    /* loaded from: classes4.dex */
    public class c implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ Class b;
        public final /* synthetic */ String c;
        public final /* synthetic */ long d;

        public c(Context context, Class cls, String str, long j) {
            this.a = context;
            this.b = cls;
            this.c = str;
            this.d = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Intent intent = new Intent(this.a, this.b);
                intent.setAction(this.c);
                ((AlarmManager) this.a.getSystemService(NotificationCompat.CATEGORY_ALARM)).set(2, SystemClock.elapsedRealtime() + this.d, yn5.h(this.a, 0, intent, 134217728));
            } catch (Exception e) {
                ProductionEnv.logException("StartAlarmServiceException", e);
            }
        }
    }

    /* loaded from: classes4.dex */
    public interface d {
        void onCompleted();
    }

    /* loaded from: classes4.dex */
    public static class e implements d {
        public WeakReference a;

        public e(AlarmService alarmService) {
            this.a = new WeakReference(alarmService);
        }

        @Override // com.wandoujia.base.services.AlarmService.d
        public void onCompleted() {
            AlarmService alarmService = (AlarmService) this.a.get();
            if (alarmService == null) {
                ProductionEnv.d("AlarmService", "alarmService has destroyed.");
            } else {
                alarmService.f.sendEmptyMessage(1000);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class f extends Thread {
        public f() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            AlarmService.this.i();
        }
    }

    /* loaded from: classes4.dex */
    public interface g {
        void a(Context context, d dVar);
    }

    private void j(Intent intent) {
        if (intent == null) {
            ProductionEnv.d("AlarmService", "start alarm service for intent is null");
            stopSelf();
            return;
        }
        String action = intent.getAction();
        this.d = action;
        if (TextUtils.isEmpty(action)) {
            ProductionEnv.d("AlarmService", "start alarm service from null action");
            stopSelf();
            return;
        }
        ProductionEnv.d("AlarmService", "start alarm service from action " + this.d);
        if (this.a == null && this.b == null) {
            this.c = g.size();
            f fVar = new f();
            this.b = fVar;
            fVar.start();
            b bVar = new b(TTAdConstant.AD_MAX_EVENT_TIME, 10000L);
            this.a = bVar;
            bVar.start();
            return;
        }
        ProductionEnv.d("AlarmService", "service is running now by action from " + this.d);
    }

    public static boolean k(Context context, Class cls) {
        Intent intent = new Intent(context, cls);
        intent.setAction("ALARM_ACTION");
        if (yn5.h(context, 0, intent, 536870912) == null) {
            return false;
        }
        return true;
    }

    public static void m(Context context, String str, Class cls) {
        if (context == null) {
            return;
        }
        try {
            if (k(context, cls)) {
                ProductionEnv.d("AlarmService", "Alarm has been set");
                return;
            }
            o(context, ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS, str, cls);
            ProductionEnv.d("AlarmService", "Alarm will start after one minute");
        } catch (Exception e2) {
            ProductionEnv.logException("scheduleAlarmException", e2);
        }
    }

    public static void o(Context context, long j, String str, Class cls) {
        o18.i(new c(context, cls, str, j));
    }

    public final void i() {
        e eVar = new e(this);
        for (g gVar : g) {
            gVar.a(this, eVar);
        }
    }

    public abstract List l();

    public final void n() {
        o(this, 3600000L, "ALARM_ACTION", getClass());
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        ProductionEnv.d("AlarmService", "on Create");
        List l = l();
        g = l;
        if (l == null) {
            g = new ArrayList();
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        if (!k(this, getClass())) {
            n();
        }
        if (this.a != null) {
            this.a = null;
        }
        Thread thread = this.b;
        if (thread != null && thread.isAlive()) {
            this.b.interrupt();
        }
        this.b = null;
        ProductionEnv.d("AlarmService", "alarm service destroy");
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ProductionEnv.d("AlarmService", "on Start");
        n();
        j(intent);
        return 1;
    }
}
