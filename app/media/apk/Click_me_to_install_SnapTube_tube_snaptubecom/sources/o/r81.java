package o;

import android.content.Context;
import android.text.TextUtils;
import com.snaptube.player_guide.IPlayerGuideConfig;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.player_guide.apkFileManager.ApkManager;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
/* loaded from: classes3.dex */
public class r81 extends n81 {

    /* renamed from: o  reason: collision with root package name */
    public boolean f648o;
    public String p;

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public final /* synthetic */ TaskInfo a;
        public final /* synthetic */ Context b;

        public a(TaskInfo taskInfo, Context context) {
            this.a = taskInfo;
            this.b = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            TaskInfo taskInfo = this.a;
            TaskInfo.TaskStatus taskStatus = taskInfo.i;
            if (taskStatus == TaskInfo.TaskStatus.ERROR) {
                new hl6(this.b, taskInfo).execute();
            } else if (taskStatus != TaskInfo.TaskStatus.RUNNING && taskStatus != TaskInfo.TaskStatus.PENDING) {
                new yk6(this.b, taskInfo).execute();
            }
        }
    }

    public r81(String str, String str2, String str3, String str4, PlayerGuideAdPos playerGuideAdPos) {
        super(str, str2, str3, str4, playerGuideAdPos);
        this.f648o = true;
    }

    @Override // o.n81, o.l81
    public boolean g() {
        if (super.g() && !TextUtils.isEmpty(this.p)) {
            return true;
        }
        return false;
    }

    @Override // o.n81, o.l81
    public boolean h(Context context) {
        if (no5.g()) {
            s(context);
            return true;
        } else if (this.f648o && w()) {
            lo5.d(context, "cta_action_silent");
            return true;
        } else {
            return true;
        }
    }

    @Override // o.n81
    public com.snaptube.taskManager.datasets.a r() {
        com.snaptube.taskManager.datasets.a r = super.r();
        r.x = false;
        r.S = true;
        r.T = m03.e(this.d);
        return r;
    }

    @Override // o.n81
    public boolean t(Context context) {
        if (!this.f648o) {
            y(context);
            return true;
        }
        co3.a(this.d);
        IPlayerGuideConfig.a p = m03.p(this.d);
        if (com.snaptube.player_guide.h.b(p, IPlayerGuideConfig.Key.BROADCAST_REFERRER_WHEN_INSTALLED.getName(), Boolean.FALSE).booleanValue()) {
            com.snaptube.player_guide.d.c(this.c, this.d, p);
        }
        if (com.snaptube.player_guide.h.b(p, IPlayerGuideConfig.Key.USE_REFERRER_PROVIDER_WHEN_INSTALLED.getName(), Boolean.TRUE).booleanValue()) {
            com.snaptube.player_guide.e.a.c(this.d, this.c);
        }
        TaskInfo B = TaskInfoDBUtils.B(q());
        if (B != null && B.i == TaskInfo.TaskStatus.FINISH && di2.v(B.i())) {
            return ho3.i(B.i(), this.i, (com.snaptube.taskManager.datasets.a) B, "manually_install");
        }
        com.snaptube.taskManager.datasets.a r = r();
        String p2 = p();
        if (di2.v(p2)) {
            TaskInfoDBUtils.j(r, null);
            return ho3.i(p2, this.i, r, "manually_install");
        }
        l("play_store_after_install_apk_failed");
        return bs5.d(context, this.p, this.c);
    }

    public final void y(Context context) {
        TaskInfo B = TaskInfoDBUtils.B(q());
        if (B == null) {
            ApkManager.b.a().k(1);
            TaskInfoDBUtils.j(r(), null);
        } else if (B.i == TaskInfo.TaskStatus.FINISH && !di2.v(B.i())) {
            TaskInfoDBUtils.h(B.a);
            ApkManager.b.a().k(1);
            TaskInfoDBUtils.j(r(), null);
        } else {
            B.x = false;
            o18.k(new a(B, context));
        }
    }

    public void z(boolean z) {
        this.f648o = z;
    }

    public r81(String str, String str2, String str3, String str4, PlayerGuideAdPos playerGuideAdPos, String str5) {
        super(str, str2, str3, str4, playerGuideAdPos);
        this.f648o = true;
        this.p = str5;
    }
}
