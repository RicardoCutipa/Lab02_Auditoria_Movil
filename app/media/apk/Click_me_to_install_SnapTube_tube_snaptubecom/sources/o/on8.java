package o;

import androidx.fragment.app.Fragment;
import com.snaptube.premium.playback.detail.VideoPlaybackFragment;
/* loaded from: classes4.dex */
public final class on8 {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final Fragment a(Fragment fragment) {
            cr3.f(fragment, "fragment");
            if (fragment instanceof VideoPlaybackFragment) {
                return fragment;
            }
            for (Fragment parentFragment = fragment.getParentFragment(); parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
                if (parentFragment instanceof VideoPlaybackFragment) {
                    return parentFragment;
                }
            }
            return null;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }
}
