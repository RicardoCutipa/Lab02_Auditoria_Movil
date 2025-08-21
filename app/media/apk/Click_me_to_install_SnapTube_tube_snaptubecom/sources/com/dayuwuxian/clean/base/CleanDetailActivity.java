package com.dayuwuxian.clean.base;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.NavGraph;
import androidx.navigation.fragment.NavHostFragment;
import com.dayuwuxian.clean.R$anim;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.R$navigation;
import com.dayuwuxian.clean.ui.photo.PhotoResultFragment;
import com.snaptube.base.BaseCleanActivity;
import com.snaptube.player_guide.c;
import io.intercom.android.sdk.metrics.ops.OpsMetricTracker;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import o.ca8;
import o.di4;
import o.ec1;
import o.nf1;
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0005\b\u0016\u0018\u0000 \u00162\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003R.\u0010\u0011\u001a\u001c\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/dayuwuxian/clean/base/CleanDetailActivity;", "Lcom/snaptube/base/BaseCleanActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", OpsMetricTracker.FINISH, "p0", "", "", "Lkotlin/Pair;", "", "a", "Ljava/util/Map;", "GRAPH_MAP", "", "b", "[I", "animArray", c.a, "clean_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes2.dex */
public class CleanDetailActivity extends BaseCleanActivity {
    public static final a c = new a(null);
    public static final String d = PhotoResultFragment.class.getName();
    public static final int[] e = {R$anim.fragment_open_enter, R$anim.fragment_open_exit, R$anim.fragment_close_enter, R$anim.fragment_close_exit};
    public final Map a = di4.e(ca8.a(d, new Pair(Integer.valueOf(R$navigation.photo_graph), Integer.valueOf(R$id.photo_result))));
    public int[] b;

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public final String a() {
            return CleanDetailActivity.d;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        int[] iArr = this.b;
        if (iArr != null) {
            overridePendingTransition(iArr[2], iArr[3]);
        }
    }

    @Override // com.snaptube.base.BaseCleanActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int[] intArrayExtra = getIntent().getIntArrayExtra("anim_array_key");
        if (intArrayExtra != null && intArrayExtra.length == 4) {
            overridePendingTransition(intArrayExtra[0], intArrayExtra[1]);
            this.b = intArrayExtra;
        }
        super.onCreate(bundle);
        ec1.g(this, R$layout.activity_base);
        p0();
    }

    public final void p0() {
        NavHostFragment navHostFragment;
        NavController D2;
        String stringExtra = getIntent().getStringExtra("fragment_name_key");
        Bundle bundleExtra = getIntent().getBundleExtra("fragment_args_key");
        int intExtra = getIntent().getIntExtra("fragment_destination_key", -1);
        Fragment findFragmentById = getSupportFragmentManager().findFragmentById(R$id.nav_host_fragment);
        if (findFragmentById instanceof NavHostFragment) {
            navHostFragment = (NavHostFragment) findFragmentById;
        } else {
            navHostFragment = null;
        }
        Pair pair = (Pair) this.a.get(stringExtra);
        if (pair != null && navHostFragment != null && (D2 = navHostFragment.D2()) != null) {
            NavGraph b = D2.E().b(((Number) pair.getFirst()).intValue());
            if (intExtra != -1) {
                b.F(intExtra);
            } else {
                b.F(((Number) pair.getSecond()).intValue());
            }
            D2.f0(b, bundleExtra);
        }
    }
}
