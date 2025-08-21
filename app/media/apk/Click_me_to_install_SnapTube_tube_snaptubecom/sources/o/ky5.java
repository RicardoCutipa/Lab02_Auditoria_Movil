package o;

import android.content.Context;
import android.text.TextUtils;
import com.dayuwuxian.em.api.proto.PluginInfo;
import com.phoenix.download.DownloadInfo;
import com.phoenix.download.DownloadRequest;
import com.snaptube.plugin.PluginId;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.task.TaskError;
import com.snaptube.util.ProductionEnv;
import java.io.File;
/* loaded from: classes4.dex */
public class ky5 extends qs1 {
    public PluginInfo n;

    /* renamed from: o  reason: collision with root package name */
    public String f597o;

    public ky5(Context context, TaskInfo taskInfo) {
        super(context, taskInfo);
    }

    public static void M0(String str, String str2, float f, String str3) {
        if (ProductionEnv.isLoggable()) {
            ProductionEnv.v("PluginTask", "plugin : " + str + " status : " + str2 + " progress : " + ((int) f) + "% extend: " + str3);
        }
    }

    @Override // o.qs1
    public void A0() {
        File L0 = L0();
        if (!N0(this.d)) {
            ny5.c(PluginId.fromName(this.f597o), this.n.version);
            return;
        }
        try {
            if (!jx5.b(this.n, this.d.i(), L0())) {
                TaskError taskError = TaskError.PLUGIN_EXTRACT_FAILED;
                x(taskError, null);
                String str = this.f597o;
                M0(str, "download error " + taskError.getDescription(), 0.0f, "onPostDownload");
                return;
            }
            if (L0 != null) {
                File p = ny5.p(this.n);
                if (p != null) {
                    di2.q(p);
                    if (p.exists()) {
                        TaskError taskError2 = TaskError.PLUGIN_DELETE_PLUGIN_DIR_FAILED;
                        x(taskError2, null);
                        String str2 = this.f597o;
                        M0(str2, "download error " + taskError2.getDescription(), 0.0f, "onPostDownload");
                        return;
                    }
                }
                if (p == null || !L0.renameTo(p)) {
                    TaskError taskError3 = TaskError.PLUGIN_RENAME_PLUGIN_DIR_FAILED;
                    x(taskError3, null);
                    String str3 = this.f597o;
                    M0(str3, "download error " + taskError3.getDescription(), 0.0f, "onPostDownload");
                    return;
                }
            }
            super.A0();
        } catch (Exception e) {
            e.printStackTrace();
            TaskError taskError4 = TaskError.PLUGIN_EXTRACT_FAILED;
            y(taskError4, "|Exception: " + e.getMessage(), t18.c(e));
            String str4 = this.f597o;
            M0(str4, "download error |Exception: " + e.getMessage(), 0.0f, "onPostDownload");
        }
    }

    public final File L0() {
        PluginInfo pluginInfo = this.n;
        if (pluginInfo != null && pluginInfo.supported.booleanValue()) {
            return new File(PhoenixApplication.y().getCacheDir(), this.n.name + "_" + this.n.version);
        }
        return null;
    }

    public final boolean N0(TaskInfo taskInfo) {
        String str = taskInfo.v;
        String a = lg4.a(this.b, taskInfo.i());
        if (TextUtils.equals(str, a)) {
            return true;
        }
        TaskError taskError = TaskError.MD5_MISMATCH;
        x(taskError, "expect:" + str + " actual:" + a);
        return false;
    }

    @Override // o.qs1, o.gx7
    public void P() {
        super.P();
    }

    @Override // o.gx7
    public void R() {
        di2.q(L0());
        di2.s(this.d.i());
        super.R();
    }

    @Override // o.qs1, o.gx7
    public void W() {
        super.W();
    }

    @Override // o.qs1, o.gx7
    public void Y() {
        TaskError taskError;
        boolean z;
        TaskError taskError2;
        TaskError taskError3;
        TaskError taskError4;
        super.Y();
        String s = ny5.s(this.d.w);
        this.f597o = s;
        PluginId fromName = PluginId.fromName(s);
        if (fromName == null) {
            x(TaskError.PLUGIN_PARSE_IDENTITY_FAILED, null);
            M0(this.f597o, "download error " + taskError4.getDescription(), 0.0f, "onStart");
            return;
        }
        PluginInfo v = PhoenixApplication.H().v(fromName);
        this.n = v;
        if (v == null) {
            x(TaskError.PLUGIN_INFO_NOT_EXISTS, null);
            M0(this.f597o, "download error " + taskError3.getDescription(), 0.0f, "onStart");
        } else if (ny5.w(v) && this.n.supported.booleanValue()) {
            PluginInfo pluginInfo = this.n;
            if (!TextUtils.equals(this.d.w, ny5.h(pluginInfo.name, pluginInfo.version))) {
                x(TaskError.PLUGIN_IDENTITY_NOT_MATCHED, null);
                M0(this.f597o, "download error " + taskError2.getDescription(), 0.0f, "onStart");
                return;
            }
            if (((TextUtils.isEmpty(this.d.f487o) && TextUtils.isEmpty(this.d.v)) || TextUtils.equals(this.d.f487o, this.n.url)) && TextUtils.equals(this.d.v, this.n.md5)) {
                z = false;
            } else {
                z = true;
            }
            TaskInfo taskInfo = this.d;
            PluginInfo pluginInfo2 = this.n;
            taskInfo.f487o = pluginInfo2.url;
            taskInfo.v = pluginInfo2.md5;
            if (z) {
                es1.l(taskInfo);
            }
            D0();
        } else {
            String str = "identity: " + this.d.w + ", pluginInfo: ";
            if (this.n != null) {
                try {
                    str = str + d03.h(this.n);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            x(TaskError.PLUGIN_INFO_INVALID, str);
            M0(this.f597o, "download error " + taskError.getDescription(), 0.0f, "onStart");
        }
    }

    @Override // o.qs1
    public DownloadRequest x0(int i) {
        return DownloadRequest.a().w(DownloadInfo.ContentType.APP).z(String.valueOf(this.d.a)).B(this.d.k).D(this.d.f487o).y(this.d.l).E(DownloadRequest.VerifyType.MD5, this.d.v).u();
    }

    @Override // o.qs1
    public File y0(int i) {
        return new File(this.d.i());
    }

    @Override // o.qs1
    public int z0() {
        return 1;
    }
}
