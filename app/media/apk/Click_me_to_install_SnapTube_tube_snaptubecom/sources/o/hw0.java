package o;

import android.content.Context;
import android.view.View;
import com.snaptube.plugin.PluginId;
import com.snaptube.premium.R;
import com.snaptube.premium.dialog.SnaptubeDialog;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
/* loaded from: classes4.dex */
public class hw0 extends gx5 {
    public String k = "update-when-fail";
    public PluginId l;

    public hw0(PluginId pluginId) {
        this.l = pluginId;
    }

    public static /* synthetic */ void F(Throwable th) {
        ProductionEnv.throwExceptForDebugging(new IllegalStateException(th));
    }

    public boolean D(RxBus.d dVar) {
        return true;
    }

    public final /* synthetic */ void E(RxBus.d dVar) {
        if (dVar.a == 1109) {
            G(dVar.b, dVar.c);
        }
    }

    public void G(int i, int i2) {
        if (i == 7) {
            w(R.string.dialog_plugin_succ_tip);
        } else if (i == 5) {
            z(R.string.dialog_plugin_fail_tip);
        } else if (z35.B(this.i)) {
            y(this.i.getString(R.string.dialog_plugin_progress, Integer.valueOf(i2)), i2);
        } else {
            this.d.setText(this.i.getString(R.string.status_offline_wifi_excuting));
        }
    }

    @Override // o.gx5, o.aa3
    public View c(Context context, SnaptubeDialog snaptubeDialog) {
        super.c(context, snaptubeDialog);
        oh5.a.b(this.b, oh5.d);
        if (!z35.B(context)) {
            z(R.string.no_network);
            return this.e;
        }
        x(R.string.dialog_plugin_has_update);
        return this.e;
    }

    @Override // o.gx5
    public void m() {
        hx5.b(this.l, this.k);
    }

    @Override // o.gx5
    public void t() {
        RxBus.d().g(1110, this.l.getName());
    }

    @Override // o.gx5
    public void u() {
        if (!z35.B(this.i)) {
            z(R.string.dialog_plugin_fail_tip);
        } else {
            hx5.b(this.l, this.k);
        }
    }

    @Override // o.gx5
    public void v() {
        super.v();
        this.h = RxBus.d().c(1109).C(new pu2() { // from class: o.ew0
            @Override // o.pu2
            public final Object call(Object obj) {
                return Boolean.valueOf(hw0.this.D((RxBus.d) obj));
            }
        }).g(RxBus.f).s0(new w3() { // from class: o.fw0
            @Override // o.w3
            public final void call(Object obj) {
                hw0.this.E((RxBus.d) obj);
            }
        }, new w3() { // from class: o.gw0
            @Override // o.w3
            public final void call(Object obj) {
                hw0.F((Throwable) obj);
            }
        });
    }

    @Override // o.gx5
    public void l() {
    }

    @Override // o.gx5
    public void n() {
    }
}
