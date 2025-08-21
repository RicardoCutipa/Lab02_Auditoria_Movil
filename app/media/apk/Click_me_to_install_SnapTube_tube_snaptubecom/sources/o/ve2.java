package o;

import android.app.Activity;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.premium.playback.detail.DeviceOrientationHelper;
import o.ce3;
/* loaded from: classes4.dex */
public final class ve2 extends DeviceOrientationHelper implements ce3 {
    public boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ve2(Activity activity, DeviceOrientationHelper.a aVar) {
        super(activity, aVar);
        cr3.f(activity, "mActivity");
        cr3.f(aVar, "callback");
    }

    @Override // o.ce3
    public void P0() {
        ce3.a.a(this);
    }

    @Override // o.ce3
    public void a(int i, int i2) {
        if (st5.a.a(i, i2)) {
            g();
        }
    }

    @Override // o.ce3
    public void b() {
        e();
    }

    @Override // o.ce3
    public void c(Exception exc) {
        ce3.a.c(this, exc);
    }

    @Override // o.ce3
    public void d(VideoInfo videoInfo) {
        ce3.a.j(this, videoInfo);
    }

    @Override // com.snaptube.premium.playback.detail.DeviceOrientationHelper
    public void e() {
        super.e();
        this.c = false;
    }

    @Override // o.ce3
    public void f(ie3 ie3Var, ie3 ie3Var2) {
        ce3.a.f(this, ie3Var, ie3Var2);
    }

    @Override // com.snaptube.premium.playback.detail.DeviceOrientationHelper
    public void g() {
        if (this.c) {
            return;
        }
        this.c = true;
        super.g();
    }

    @Override // o.ce3
    public void h(long j, long j2) {
        ce3.a.e(this, j, j2);
    }

    @Override // o.ce3
    public void j1() {
        ce3.a.b(this);
    }

    @Override // o.ce3
    public void N0() {
    }

    @Override // o.ce3
    public void c1() {
    }

    @Override // o.ce3
    public void w1() {
    }
}
