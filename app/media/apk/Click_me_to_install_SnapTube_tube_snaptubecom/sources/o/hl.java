package o;

import android.content.Context;
import android.text.TextUtils;
import com.phoenix.download.DownloadInfo;
import com.phoenix.download.DownloadRequest;
import com.snaptube.ads_log_v2.AdLogAttributionCache;
import com.snaptube.ads_log_v2.AdLogV2Action;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.taskManager.task.TaskError;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.download.rpc.DownloadConstants;
import com.wandoujia.download.utils.StorageUtil;
/* loaded from: classes4.dex */
public class hl extends qm1 {
    public com.snaptube.taskManager.datasets.a n;

    public hl(Context context, com.snaptube.taskManager.datasets.a aVar) {
        super(context, aVar);
        this.n = aVar;
    }

    @Override // o.gx7
    public void O(nf3 nf3Var) {
        super.O(nf3Var);
        if (TextUtils.equals(nf3Var.getAction(), "ok")) {
            nf3Var.setProperty("app_package", this.n.getPackageName());
            nf3Var.setProperty("file_path", this.n.i());
            AdLogV2Event l = AdLogAttributionCache.j().l(this.n.getPackageName());
            if (l != null) {
                l.setAction(AdLogV2Action.AD_DOWNLOAD_END);
                com.snaptube.ads_log_v2.b.g().j(l);
                h27.b(l.getOriginalAdString());
            }
        }
        nf3Var.addAllProperties(this.n.y);
        nf3Var.setProperty("guide_app_installed", Boolean.valueOf(ho3.k(PhoenixApplication.y(), this.n.getPackageName())));
    }

    @Override // o.qs1, o.gx7
    public void V(DownloadInfo downloadInfo) {
        if (downloadInfo.getStatus() == DownloadInfo.Status.SUCCESS && !this.b.getPackageName().equalsIgnoreCase(this.n.getPackageName())) {
            com.snaptube.taskManager.datasets.a aVar = this.n;
            if (aVar.x) {
                AdLogV2Event l = AdLogAttributionCache.j().l(this.n.getPackageName());
                String str = null;
                if (l != null && l.getAppRes() != null && l.getAppRes().getGuideTask() != null) {
                    str = l.getAppRes().getGuideTask().i;
                }
                if (!TextUtils.isEmpty(str)) {
                    q48.h(GlobalConfig.getAppContext(), str);
                }
                ho3.i(this.n.i(), this.n.U(), this.n, "auto_install");
                q54.b(this.b).d(la4.a("log.apk.downloaded", this.n.getPackageName()));
            } else if (aVar.T) {
                aVar.x = true;
                TaskInfoDBUtils.v(aVar.a, true);
            }
        }
        super.V(downloadInfo);
    }

    @Override // o.qm1, o.qs1, o.gx7
    public void Y() {
        if (!ai.c() && !no5.c()) {
            x(TaskError.NO_STORAGE_PERMISSION, "Fail to start task due to permission issue.");
            return;
        }
        if (TextUtils.isEmpty(this.n.i())) {
            try {
                String packageName = this.n.getPackageName();
                com.snaptube.taskManager.datasets.a aVar = this.n;
                h0(StorageUtil.a(packageName, aVar.f487o, null, null, DownloadConstants.ResourceType.APP, 0L, aVar.getVersion()));
            } catch (StorageUtil.GenerateSaveFileException e) {
                y(TaskError.GENERATE_SAVE_FILE_FAILED, e.getMessage(), t18.c(e));
                return;
            }
        }
        D0();
    }

    @Override // o.qm1, o.qs1
    public DownloadRequest x0(int i) {
        return DownloadRequest.a().w(DownloadInfo.ContentType.APP).z(String.valueOf(this.n.a)).B(this.n.k).D(this.n.f487o).y(this.n.l).E(DownloadRequest.VerifyType.MD5, this.n.v).u();
    }
}
