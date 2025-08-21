package com.tencent.matrix.lifecycle.supervisor;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.matrix.lifecycle.supervisor.SupervisorService;
import kotlin.Metadata;
import kotlin.b;
import o.cr3;
import o.hj4;
import o.i14;
import o.tu2;
import o.ws7;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/tencent/matrix/lifecycle/supervisor/SupervisorPacemaker;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Lo/dd8;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "", "a", "Ljava/lang/String;", "packageName", "b", "Lo/i14;", "getPermission", "()Ljava/lang/String;", "permission", "lib_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes4.dex */
public final class SupervisorPacemaker extends BroadcastReceiver {
    public static String a;
    public static final SupervisorPacemaker c = new SupervisorPacemaker();
    public static final i14 b = b.b(new tu2() { // from class: com.tencent.matrix.lifecycle.supervisor.SupervisorPacemaker$permission$2
        @Override // o.tu2
        @NotNull
        public final String invoke() {
            String str;
            StringBuilder sb = new StringBuilder();
            SupervisorPacemaker supervisorPacemaker = SupervisorPacemaker.c;
            str = SupervisorPacemaker.a;
            cr3.c(str);
            sb.append(str);
            sb.append(".matrix.permission.PROCESS_SUPERVISOR");
            return sb.toString();
        }
    });

    private SupervisorPacemaker() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String str;
        cr3.f(context, "context");
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        if (str != null && str.hashCode() == -1689097108 && str.equals("TELL_SUPERVISOR_FOREGROUND")) {
            ProcessSupervisor processSupervisor = ProcessSupervisor.j;
            ws7 e = processSupervisor.e();
            if (e != null && true == e.a()) {
                if (!processSupervisor.g()) {
                    hj4.b(processSupervisor.f(), "ERROR: this is NOT supervisor process", new Object[0]);
                    return;
                }
                String stringExtra = intent.getStringExtra("KEY_PROCESS_NAME");
                int intExtra = intent.getIntExtra("KEY_PROCESS_PID", -1);
                String f = processSupervisor.f();
                hj4.c(f, "pacemaker: receive TELL_SUPERVISOR_FOREGROUND from " + intExtra + '-' + stringExtra, new Object[0]);
                SupervisorService.a aVar = SupervisorService.i;
                Context applicationContext = context.getApplicationContext();
                cr3.e(applicationContext, "context.applicationContext");
                aVar.e(applicationContext);
                return;
            }
            hj4.b(processSupervisor.f(), "supervisor was disabled", new Object[0]);
        }
    }
}
