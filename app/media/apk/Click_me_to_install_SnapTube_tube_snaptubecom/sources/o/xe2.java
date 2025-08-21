package o;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.snaptube.premium.R;
import com.snaptube.premium.playback.feed.PlaybackHolderFragment;
/* loaded from: classes4.dex */
public final class xe2 {
    public static final xe2 a = new xe2();

    public static final void e(Fragment fragment) {
        AppCompatActivity appCompatActivity;
        cr3.f(fragment, "fragment");
        FragmentActivity activity = fragment.getActivity();
        if (activity instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) activity;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity == null) {
            return;
        }
        a.c(appCompatActivity);
    }

    public final FrameLayout a(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setId(R.id.playback_holder);
        return frameLayout;
    }

    public final void b(AppCompatActivity appCompatActivity) {
        View findViewById = appCompatActivity.findViewById(16908290);
        cr3.e(findViewById, "activity.findViewById(android.R.id.content)");
        ViewGroup viewGroup = (ViewGroup) findViewById;
        for (View view : us8.b(viewGroup)) {
            if (view.getId() == R.id.playback_holder) {
                return;
            }
        }
        viewGroup.addView(a(appCompatActivity));
    }

    public final void c(AppCompatActivity appCompatActivity) {
        cr3.f(appCompatActivity, "activity");
        d(appCompatActivity, PlaybackHolderFragment.class);
    }

    public final void d(AppCompatActivity appCompatActivity, Class cls) {
        cr3.f(appCompatActivity, "activity");
        cr3.f(cls, "clazz");
        if (!appCompatActivity.isFinishing() && appCompatActivity.getLifecycle().b() != Lifecycle.State.DESTROYED) {
            qs5 qs5Var = qs5.a;
            if (!qs5Var.b()) {
                return;
            }
            b(appCompatActivity);
            String string = appCompatActivity.getString(R.string.fragment_playback_holder);
            cr3.e(string, "activity.getString(com.s…fragment_playback_holder)");
            if (appCompatActivity.getSupportFragmentManager().findFragmentByTag(string) != null) {
                return;
            }
            FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
            cr3.e(supportFragmentManager, "activity.supportFragmentManager");
            if (qs5Var.a(supportFragmentManager)) {
                return;
            }
            PlaybackHolderFragment playbackHolderFragment = (PlaybackHolderFragment) cls.newInstance();
            playbackHolderFragment.R2(appCompatActivity);
            appCompatActivity.getSupportFragmentManager().beginTransaction().replace(R.id.playback_holder, playbackHolderFragment, string).commitAllowingStateLoss();
            FragmentManager supportFragmentManager2 = appCompatActivity.getSupportFragmentManager();
            cr3.e(supportFragmentManager2, "activity.supportFragmentManager");
            cr3.e(playbackHolderFragment, "current");
            qs5Var.g(supportFragmentManager2, playbackHolderFragment);
        }
    }
}
