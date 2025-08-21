package com.snaptube.taskManager.datasets;

import android.text.TextUtils;
import com.phoenix.download.DownloadInfo;
import com.snaptube.taskManager.datasets.TaskInfo;
import java.util.Map;
import o.hh3;
import o.mt;
import o.pd1;
/* loaded from: classes4.dex */
public class a extends TaskInfo implements hh3 {
    public String r0;
    public String s0;
    public String t0;
    public String u0;
    public int v0;

    public a() {
        this(-1L);
        this.r = DownloadInfo.ContentType.APP;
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
        this.t0 = (String) map.get("installer");
        this.u0 = (String) map.get("cleanExpireDate");
        try {
            this.v0 = Integer.parseInt((String) map.get("cleanExpireDays"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.snaptube.taskManager.datasets.TaskInfo
    public Map H() {
        Map H = super.H();
        if (H == null) {
            H = new mt();
        }
        H.put("packageName", this.r0);
        H.put("version", this.s0);
        H.put("installer", this.t0);
        H.put("cleanExpireDate", this.u0);
        H.put("cleanExpireDays", String.valueOf(this.v0));
        return H;
    }

    public String U() {
        return this.t0;
    }

    public boolean V() {
        return pd1.g(this.u0, "yyyy/MM/dd");
    }

    public boolean W() {
        return pd1.h(this.v0, this.m + this.O);
    }

    public void X(String str) {
        this.u0 = str;
    }

    public void Y(int i) {
        this.v0 = i;
    }

    public void Z(String str) {
        this.t0 = str;
    }

    public void a0(String str) {
        this.r0 = str;
    }

    @Override // com.snaptube.taskManager.datasets.TaskInfo
    public String g() {
        if (!TextUtils.isEmpty(this.k)) {
            return this.k;
        }
        return super.g();
    }

    @Override // o.hh3
    public String getPackageName() {
        return this.r0;
    }

    @Override // o.hh3
    public String getVersion() {
        return this.s0;
    }

    public a(long j) {
        super(TaskInfo.TaskType.TASK_APK, j);
    }
}
