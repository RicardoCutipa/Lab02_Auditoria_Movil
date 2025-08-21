package o;

import com.phoenix.download.DownloadInfo;
import com.snaptube.taskManager.datasets.TaskInfo;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
/* loaded from: classes4.dex */
public class ml3 extends TaskInfo implements hh3 {
    public String A0;
    public String B0;
    public String C0;
    public long D0;
    public long E0;
    public String F0;
    public String G0;
    public String r0;
    public String s0;
    public String t0;
    public int u0;
    public String v0;
    public String w0;
    public String x0;
    public int y0;
    public long z0;

    public ml3() {
        this(-1L);
        this.r = DownloadInfo.ContentType.PATCH;
    }

    public static String a0(ml3 ml3Var) {
        String str = ml3Var.getPackageName() + "-" + ml3Var.getVersion() + "-" + ml3Var.v + "-" + ml3Var.f487o + "-" + ml3Var.x0 + "-" + ml3Var.w0;
        try {
            str = ng4.e(str);
        } catch (NoSuchAlgorithmException unused) {
        }
        return "patchtask_" + str;
    }

    @Override // com.snaptube.taskManager.datasets.TaskInfo
    public void G(Map map) {
        super.G(map);
        String str = (String) map.get("packageName");
        this.r0 = str;
        if (str == null) {
            this.r0 = "";
        }
        String str2 = (String) map.get("version");
        this.s0 = str2;
        if (str2 == null) {
            this.s0 = "";
        }
        String str3 = (String) map.get("cacheDir");
        this.v0 = str3;
        if (str3 == null) {
            this.v0 = "";
        }
        String str4 = (String) map.get("baseVersion");
        this.t0 = str4;
        if (str4 == null) {
            this.t0 = "";
        }
        this.u0 = lc5.d((String) map.get("patchFailedTimes"), 0);
        String str5 = (String) map.get("fullUrl");
        this.w0 = str5;
        if (str5 == null) {
            this.w0 = "";
        }
        String str6 = (String) map.get("fullMD5");
        this.x0 = str6;
        if (str6 == null) {
            this.x0 = "";
        }
        this.y0 = lc5.d((String) map.get("upgradeType"), 0);
        this.C0 = (String) map.get("config_result");
        this.B0 = (String) map.get("config_type");
        this.D0 = lc5.f((String) map.get("file_size"), 0L);
        this.E0 = lc5.f((String) map.get("downloaded_time"), 0L);
        this.A0 = (String) map.get("check_config_trigger_tag");
        this.F0 = (String) map.get("pop_trigger_scene");
        this.G0 = (String) map.get("trigger_pos");
    }

    @Override // com.snaptube.taskManager.datasets.TaskInfo
    public Map H() {
        Map H = super.H();
        if (H == null) {
            H = new mt();
        }
        H.put("packageName", this.r0);
        H.put("version", this.s0);
        H.put("cacheDir", this.v0);
        H.put("baseVersion", this.t0);
        H.put("patchFailedTimes", String.valueOf(this.u0));
        H.put("fullUrl", this.w0);
        H.put("fullMD5", this.x0);
        H.put("upgradeType", String.valueOf(this.y0));
        H.put("config_type", this.B0);
        H.put("config_result", this.C0);
        H.put("file_size", String.valueOf(this.D0));
        H.put("check_config_trigger_tag", this.A0);
        H.put("downloaded_time", String.valueOf(this.E0));
        H.put("pop_trigger_scene", this.F0);
        H.put("trigger_pos", this.G0);
        return H;
    }

    public String U() {
        return this.A0;
    }

    public String V() {
        return this.C0;
    }

    public String W() {
        return this.B0;
    }

    public long X() {
        return this.E0;
    }

    public long Y() {
        return this.D0;
    }

    public String Z() {
        return this.F0;
    }

    public String b0() {
        return this.G0;
    }

    public void c0(String str) {
        this.A0 = str;
    }

    public void d0(String str) {
        this.C0 = str;
    }

    public void e0(String str) {
        this.B0 = str;
    }

    public void f0(long j) {
        this.E0 = j;
    }

    public void g0(long j) {
        this.D0 = j;
    }

    @Override // o.hh3
    public String getPackageName() {
        return this.r0;
    }

    @Override // o.hh3
    public String getVersion() {
        return this.s0;
    }

    public void h0(String str) {
        this.r0 = str;
    }

    public void i0(String str) {
        this.F0 = str;
    }

    public void j0(String str) {
        this.G0 = str;
    }

    public void k0(String str) {
        this.s0 = str;
    }

    public ml3(long j) {
        super(TaskInfo.TaskType.TASK_PATCH, j);
        this.y0 = 0;
    }
}
