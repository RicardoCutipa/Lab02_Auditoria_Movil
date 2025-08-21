package com.snaptube.player_guide.resAction;

import android.content.Context;
import com.snaptube.player_guide.strategy.model.AppRes;
import com.snaptube.player_guide.view.PreDownloadHelper;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.util.ProductionEnv;
import java.util.Map;
import o.cr3;
import o.di2;
import o.ho3;
import o.nf1;
/* loaded from: classes3.dex */
public final class c extends d {
    public static final a k = new a(null);
    public final AppRes i;
    public final boolean j;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AppRes appRes, Map map, boolean z) {
        super(appRes, map, z);
        cr3.f(appRes, "appRes");
        this.i = appRes;
        this.j = z;
    }

    @Override // com.snaptube.player_guide.resAction.d
    public boolean l(Context context) {
        cr3.f(context, "context");
        if (super.l(context)) {
            return true;
        }
        TaskInfo b = PreDownloadHelper.b(this.i.getBaseInfo().a);
        if (b != null && s(b)) {
            ProductionEnv.d("ApkPreferredResAction", "Install apk");
            return true;
        }
        return false;
    }

    public final boolean s(TaskInfo taskInfo) {
        if (di2.v(taskInfo.i())) {
            String i = taskInfo.i();
            String str = this.i.getGuideTask().c;
            cr3.d(taskInfo, "null cannot be cast to non-null type com.snaptube.taskManager.datasets.ApkTaskInfo");
            return ho3.i(i, str, (com.snaptube.taskManager.datasets.a) taskInfo, "manually_install");
        }
        return false;
    }
}
