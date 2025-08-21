package o;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.snaptube.mixed_list.R$string;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.LinkedHashMap;
import java.util.Map;
/* loaded from: classes3.dex */
public final class qs5 implements Handler.Callback {
    public static final qs5 a;
    public static final Map b;
    public static final Handler c;

    static {
        qs5 qs5Var = new qs5();
        a = qs5Var;
        b = new LinkedHashMap();
        c = new Handler(Looper.getMainLooper(), qs5Var);
    }

    public static final sa3 d(Fragment fragment, boolean z) {
        if (fragment == null || !fragment.isAdded()) {
            return null;
        }
        if (fragment instanceof ae3) {
            if (z) {
                return ((ae3) fragment).y0();
            }
            return ((ae3) fragment).L0();
        }
        qs5 qs5Var = a;
        FragmentActivity requireActivity = fragment.requireActivity();
        cr3.e(requireActivity, "fragment.requireActivity()");
        FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        cr3.e(childFragmentManager, "fragment.childFragmentManager");
        sa3 c2 = qs5Var.c(requireActivity, childFragmentManager, z);
        if (c2 == null) {
            sa3 f = f(fragment.getParentFragment(), false, 2, null);
            if (f == null) {
                return e(fragment.getActivity());
            }
            return f;
        }
        return c2;
    }

    public static final sa3 e(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null && !fragmentActivity.isFinishing() && fragmentActivity.getLifecycle().b() != Lifecycle.State.DESTROYED) {
            qs5 qs5Var = a;
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            cr3.e(supportFragmentManager, "activity.supportFragmentManager");
            return qs5Var.c(fragmentActivity, supportFragmentManager, false);
        }
        return null;
    }

    public static /* synthetic */ sa3 f(Fragment fragment, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return d(fragment, z);
    }

    public final boolean a(FragmentManager fragmentManager) {
        cr3.f(fragmentManager, "fm");
        if (b.get(fragmentManager) != null) {
            return true;
        }
        return false;
    }

    public final boolean b() {
        if (ProductionEnv.isLoggable()) {
            return true;
        }
        return GlobalConfig.getAppContext().getSharedPreferences("pref.switches", 0).getBoolean("key.is_feed_playback_enabled", true);
    }

    public final sa3 c(Context context, FragmentManager fragmentManager, boolean z) {
        if (!b()) {
            return null;
        }
        Fragment findFragmentByTag = fragmentManager.findFragmentByTag(context.getString(R$string.fragment_playback_holder));
        if (findFragmentByTag == null) {
            findFragmentByTag = (Fragment) b.get(fragmentManager);
        }
        if (!(findFragmentByTag instanceof ae3)) {
            return null;
        }
        if (z) {
            return ((ae3) findFragmentByTag).y0();
        }
        return ((ae3) findFragmentByTag).L0();
    }

    public final void g(FragmentManager fragmentManager, Fragment fragment) {
        cr3.f(fragmentManager, "fm");
        cr3.f(fragment, "fragment");
        b.put(fragmentManager, fragment);
        c.obtainMessage(0, fragmentManager).sendToTarget();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        cr3.f(message, "msg");
        if (message.what == 0) {
            Map map = b;
            Object obj = message.obj;
            cr3.d(obj, "null cannot be cast to non-null type androidx.fragment.app.FragmentManager");
            map.remove((FragmentManager) obj);
            return true;
        }
        return true;
    }
}
