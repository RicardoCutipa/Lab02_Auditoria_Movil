package o;

import android.app.ApplicationExitInfo;
import android.os.Build;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.log.ReportPropertyBuilder;
import net.pubnative.library.request.PubnativeAsset;
import o.sz;
/* loaded from: classes4.dex */
public final class co implements sz {
    public final boolean a(ApplicationExitInfo applicationExitInfo, long j) {
        long j2;
        if (j <= 0) {
            return false;
        }
        if (applicationExitInfo != null) {
            j2 = applicationExitInfo.getTimestamp();
        } else {
            j2 = Long.MIN_VALUE;
        }
        if (j2 <= j) {
            return false;
        }
        return true;
    }

    public final String b(ApplicationExitInfo applicationExitInfo) {
        int definingUid;
        String description;
        int importance;
        int packageUid;
        int pid;
        String processName;
        long pss;
        int realUid;
        int reason;
        long rss;
        int status;
        long timestamp;
        nv3 nv3Var = new nv3();
        definingUid = applicationExitInfo.getDefiningUid();
        nv3Var.s("definingUid", Integer.valueOf(definingUid));
        description = applicationExitInfo.getDescription();
        nv3Var.t(PubnativeAsset.DESCRIPTION, description);
        importance = applicationExitInfo.getImportance();
        nv3Var.s("importance", Integer.valueOf(importance));
        packageUid = applicationExitInfo.getPackageUid();
        nv3Var.s("packageUid", Integer.valueOf(packageUid));
        pid = applicationExitInfo.getPid();
        nv3Var.s("pid", Integer.valueOf(pid));
        processName = applicationExitInfo.getProcessName();
        nv3Var.t("processName", processName);
        pss = applicationExitInfo.getPss();
        nv3Var.s("pss", Long.valueOf(pss));
        realUid = applicationExitInfo.getRealUid();
        nv3Var.s("realUid", Integer.valueOf(realUid));
        reason = applicationExitInfo.getReason();
        nv3Var.s("reason", Integer.valueOf(reason));
        rss = applicationExitInfo.getRss();
        nv3Var.s("rss", Long.valueOf(rss));
        status = applicationExitInfo.getStatus();
        nv3Var.s("status", Integer.valueOf(status));
        timestamp = applicationExitInfo.getTimestamp();
        nv3Var.s(CampaignEx.JSON_KEY_TIMESTAMP, Long.valueOf(timestamp));
        String av3Var = nv3Var.toString();
        cr3.e(av3Var, "JsonObject().apply {\n   …timestamp)\n  }.toString()");
        return av3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        int reason;
        long timestamp;
        if (Build.VERSION.SDK_INT < 30) {
            return;
        }
        ApplicationExitInfo a = wn.a.a();
        long r0 = Config.r0();
        if (a(a, r0)) {
            nf3 e = ReportPropertyBuilder.e();
            cr3.e(e, "this");
            e.setEventName("TimeStatistics");
            e.setAction("app_exit_info");
            cr3.c(a);
            reason = a.getReason();
            e.setProperty("arg2", Integer.valueOf(reason));
            e.setProperty("arg3", b(a));
            timestamp = a.getTimestamp();
            e.setProperty(IntentUtil.DURATION, Long.valueOf(timestamp - r0));
            e.reportEvent();
        }
        Config.J5(System.currentTimeMillis());
    }

    @Override // o.vg3
    public String tag() {
        return "AppExitInfoReportTask";
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
