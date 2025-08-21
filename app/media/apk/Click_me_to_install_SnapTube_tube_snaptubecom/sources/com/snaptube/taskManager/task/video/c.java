package com.snaptube.taskManager.task.video;

import android.content.Context;
import android.text.TextUtils;
import com.phoenix.download.DownloadInfo;
import com.phoenix.download.DownloadRequest;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.task.TaskError;
import com.snaptube.taskManager.task.video.g;
import java.io.File;
import o.di2;
import o.nf3;
import o.qs1;
/* loaded from: classes4.dex */
public class c extends qs1 {
    public g.c n;

    public c(Context context, TaskInfo taskInfo) {
        super(context, taskInfo);
        this.n = new b(context, this, taskInfo);
    }

    @Override // o.qs1
    public void A0() {
        this.n.a();
    }

    @Override // o.qs1
    public void D0() {
        A0();
    }

    @Override // o.gx7
    public void O(nf3 nf3Var) {
        if (this.d != null && TextUtils.equals(nf3Var.getAction(), "ok")) {
            nf3Var.setProperty("meta_details", MetaInfoHelper.y(this.d.i(), this.d.z()));
        }
    }

    @Override // o.qs1, o.gx7
    public void Q() {
        super.Q();
        this.n.e();
    }

    @Override // o.gx7
    public void R() {
        super.R();
        this.n.b();
    }

    @Override // o.gx7
    public void T() {
        super.T();
        this.n.onDestroy();
    }

    @Override // o.qs1, o.gx7
    public void V(DownloadInfo downloadInfo) {
    }

    @Override // o.qs1, o.gx7
    public void Y() {
        super.Y();
        if (!di2.v(this.d.f487o)) {
            x(TaskError.INVALID_MEDIA_FILE, "Video file not exist.");
            return;
        }
        this.n.g(null, null);
        D0();
    }

    @Override // o.qs1
    public DownloadRequest x0(int i) {
        return null;
    }

    @Override // o.qs1
    public File y0(int i) {
        return this.n.c(i);
    }

    @Override // o.qs1
    public int z0() {
        return this.n.f();
    }
}
