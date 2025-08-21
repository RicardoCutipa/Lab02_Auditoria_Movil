package com.snaptube.premium.clean;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.dayuwuxian.clean.CleanModule;
import com.dayuwuxian.clean.util.AppUtil;
import com.snaptube.player_guide.f;
import com.snaptube.premium.clean.CleanReceiver;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import o.cr3;
import o.o18;
import o.zi7;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0003R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/snaptube/premium/clean/CleanReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Lo/dd8;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "b", "(Landroid/content/Context;)V", "d", f.c, "e", "", "a", "J", "lastBackgroundWorkTime", "backgroundWorkInterval", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class CleanReceiver extends BroadcastReceiver {
    public long a;
    public final long b = TimeUnit.MINUTES.toMillis(30);

    public static final void c(Context context, CleanReceiver cleanReceiver) {
        cr3.f(context, "$context");
        cr3.f(cleanReceiver, "this$0");
        if (AppUtil.U(context)) {
            cleanReceiver.e();
            cleanReceiver.f();
            cleanReceiver.d(context);
        }
    }

    public final void b(final Context context) {
        o18.i(new Runnable() { // from class: o.gr0
            @Override // java.lang.Runnable
            public final void run() {
                CleanReceiver.c(context, this);
            }
        });
    }

    public final void d(Context context) {
        CleanJunkStatusManager.a.z(context, true, "receiver");
    }

    public final void e() {
        if (!CleanModule.shouldScanOnBackground$default(CleanModule.SELDOM_APP, 0L, 1, null)) {
            return;
        }
        AppUtil.o0(true);
    }

    public final void f() {
        if (!CleanModule.shouldScanOnBackground$default(CleanModule.SPECIAL_APP, 0L, 1, null)) {
            return;
        }
        zi7.a.e();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action;
        if (context != null && intent != null && intent.getAction() != null && (action = intent.getAction()) != null) {
            switch (action.hashCode()) {
                case -2128145023:
                    if (action.equals("android.intent.action.SCREEN_OFF")) {
                        long currentTimeMillis = System.currentTimeMillis();
                        if (this.a + this.b > currentTimeMillis) {
                            return;
                        }
                        this.a = currentTimeMillis;
                        b(context);
                        return;
                    }
                    return;
                case -1886648615:
                    if (action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                        ToolNotificationHelper.a.x();
                        return;
                    }
                    return;
                case -1454123155:
                    if (action.equals("android.intent.action.SCREEN_ON")) {
                        ToolNotificationHelper.a.k();
                        return;
                    }
                    return;
                case 1019184907:
                    if (action.equals("android.intent.action.ACTION_POWER_CONNECTED")) {
                        ToolNotificationHelper.a.w();
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }
}
