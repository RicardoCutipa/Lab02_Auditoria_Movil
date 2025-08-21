package com.dayuwuxian.clean.ui.battery;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.dayuwuxian.clean.ui.base.BaseCleanFragment;
import com.dayuwuxian.clean.util.BatteryUtil;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import o.cr3;
import o.nf1;
import o.u80;
import o.vc0;
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/dayuwuxian/clean/ui/battery/BaseBatteryFragment;", "Lcom/dayuwuxian/clean/ui/base/BaseCleanFragment;", "<init>", "()V", "Lo/dd8;", "Y2", "", "Q2", "()I", "onStart", "onStop", "Lo/u80;", "batteryInfo", "w3", "(Lo/u80;)V", "x3", "y3", "", "v3", "()Z", "", "n", "J", "lastUpdateTime", "Landroid/content/BroadcastReceiver;", o.a, "Landroid/content/BroadcastReceiver;", "batteryChangeReceiver", TtmlNode.TAG_P, "a", "clean_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes2.dex */
public abstract class BaseBatteryFragment extends BaseCleanFragment {
    public static final a p = new a(null);
    public long n;

    /* renamed from: o  reason: collision with root package name */
    public BroadcastReceiver f92o = new BroadcastReceiver() { // from class: com.dayuwuxian.clean.ui.battery.BaseBatteryFragment$batteryChangeReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean v3;
            boolean z;
            cr3.f(context, "context");
            cr3.f(intent, "intent");
            if (TextUtils.equals(intent.getAction(), "android.intent.action.BATTERY_CHANGED")) {
                v3 = BaseBatteryFragment.this.v3();
                if (v3) {
                    u80 u80Var = new u80();
                    BaseBatteryFragment.this.n = System.currentTimeMillis();
                    if (intent.getIntExtra("plugged", -1) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    u80Var.h(z);
                    u80Var.l(intent.getIntExtra("voltage", -1));
                    u80Var.i(intent.getIntExtra("level", 0));
                    u80Var.k(intent.getIntExtra("temperature", 0));
                    u80Var.j(intent.getIntExtra("scale", 0));
                    u80Var.g(BatteryUtil.a.j(context));
                    BaseBatteryFragment.this.w3(u80Var);
                }
            }
        }
    };

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public int Q2() {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public void Y2() {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        x3();
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        y3();
    }

    public final boolean v3() {
        if (System.currentTimeMillis() - this.n > 120000) {
            return true;
        }
        return false;
    }

    public abstract void w3(u80 u80Var);

    public final void x3() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
        vc0.a(getActivity(), this.f92o, intentFilter, 2);
    }

    public final void y3() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.unregisterReceiver(this.f92o);
        }
    }
}
