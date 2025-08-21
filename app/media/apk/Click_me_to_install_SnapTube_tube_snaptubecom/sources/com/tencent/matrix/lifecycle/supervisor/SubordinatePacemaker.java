package com.tencent.matrix.lifecycle.supervisor;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.snaptube.player_guide.c;
import com.tencent.matrix.lifecycle.MatrixLifecycleThread;
import kotlin.Metadata;
import kotlin.b;
import o.cr3;
import o.dd8;
import o.hj4;
import o.i14;
import o.ij4;
import o.tu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/tencent/matrix/lifecycle/supervisor/SubordinatePacemaker;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Lo/dd8;", "d", "(Landroid/content/Context;)V", "Landroid/content/Intent;", "intent", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "", "a", "Ljava/lang/String;", "packageName", "b", "Lo/i14;", c.a, "()Ljava/lang/String;", "permission", "Lkotlin/Function0;", "Lo/tu2;", "callback", "lib_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes4.dex */
public final class SubordinatePacemaker extends BroadcastReceiver {
    public static String a;
    public static tu2 c;
    public static final SubordinatePacemaker d = new SubordinatePacemaker();
    public static final i14 b = b.b(new tu2() { // from class: com.tencent.matrix.lifecycle.supervisor.SubordinatePacemaker$permission$2
        @Override // o.tu2
        @NotNull
        public final String invoke() {
            String str;
            StringBuilder sb = new StringBuilder();
            SubordinatePacemaker subordinatePacemaker = SubordinatePacemaker.d;
            str = SubordinatePacemaker.a;
            cr3.c(str);
            sb.append(str);
            sb.append(".matrix.permission.PROCESS_SUPERVISOR");
            return sb.toString();
        }
    });

    /* loaded from: classes4.dex */
    public static final class a implements Runnable {
        public static final a a = new a();

        @Override // java.lang.Runnable
        public final void run() {
            hj4.c(ProcessSupervisor.j.f(), "SubordinatePacemaker: callback when supervisor installed", new Object[0]);
            tu2 a2 = SubordinatePacemaker.a(SubordinatePacemaker.d);
            if (a2 != null) {
                dd8 dd8Var = (dd8) a2.invoke();
            }
        }
    }

    private SubordinatePacemaker() {
    }

    public static final /* synthetic */ tu2 a(SubordinatePacemaker subordinatePacemaker) {
        return c;
    }

    public final String c() {
        return (String) b.getValue();
    }

    public final void d(Context context) {
        a = ij4.a(context);
        Intent intent = new Intent("SUPERVISOR_INSTALLED");
        if (context != null) {
            context.sendBroadcast(intent, d.c());
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String str;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        if (str != null && str.hashCode() == 465198915 && str.equals("SUPERVISOR_INSTALLED")) {
            MatrixLifecycleThread.f.h().post(a.a);
        }
    }
}
