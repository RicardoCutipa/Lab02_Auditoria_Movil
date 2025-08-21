package com.snaptube.premium.fragment;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.snaptube.base.BaseFragment;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.bo6;
import o.bw2;
import o.cr3;
import o.nf1;
import o.yv6;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000e2\u00020\u00012\u00020\u0002:\u0001\u000fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/snaptube/premium/fragment/GCSWebViewWrapperFragment;", "Lcom/snaptube/base/BaseFragment;", "Lo/yv6;", "<init>", "()V", "", "F2", "()I", "", "isVisibleToUser", "Lo/dd8;", "setUserVisibleHint", "(Z)V", "T0", f.c, "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nGCSWebViewWrapperFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GCSWebViewWrapperFragment.kt\ncom/snaptube/premium/fragment/GCSWebViewWrapperFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,62:1\n1855#2,2:63\n766#2:65\n857#2,2:66\n1855#2,2:68\n*S KotlinDebug\n*F\n+ 1 GCSWebViewWrapperFragment.kt\ncom/snaptube/premium/fragment/GCSWebViewWrapperFragment\n*L\n27#1:63,2\n56#1:65\n56#1:66,2\n57#1:68,2\n*E\n"})
/* loaded from: classes4.dex */
public final class GCSWebViewWrapperFragment extends BaseFragment implements yv6 {
    public static final a f = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final Bundle a(String str) {
            Bundle bundle = new Bundle();
            bundle.putString("phoenix.intent.extra.SEARCH_QUERY", str);
            return bundle;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final Bundle L2(String str) {
        return f.a(str);
    }

    @Override // com.snaptube.base.BaseFragment
    public int F2() {
        return R.layout.fragment_search_site;
    }

    @Override // o.yv6
    public void T0() {
        bw2.l("/search/web/wrapper");
        bo6.K().h("/search/web/wrapper", null);
        List<Fragment> fragments = getChildFragmentManager().getFragments();
        cr3.e(fragments, "childFragmentManager.fragments");
        ArrayList<Fragment> arrayList = new ArrayList();
        for (Object obj : fragments) {
            if (((Fragment) obj) instanceof yv6) {
                arrayList.add(obj);
            }
        }
        for (Fragment fragment : arrayList) {
            cr3.d(fragment, "null cannot be cast to non-null type com.snaptube.mixed_list.ScreenViewReporter");
            ((yv6) fragment).T0();
        }
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (isAdded()) {
            List<Fragment> fragments = getChildFragmentManager().getFragments();
            cr3.e(fragments, "childFragmentManager.fragments");
            for (Fragment fragment : fragments) {
                fragment.setUserVisibleHint(z);
            }
            if (getChildFragmentManager().findFragmentByTag("GCSWebViewWrapperFragment") == null) {
                GCSWebViewFragment gCSWebViewFragment = new GCSWebViewFragment();
                gCSWebViewFragment.setArguments(getArguments());
                getChildFragmentManager().beginTransaction().replace(R.id.search_site_container, gCSWebViewFragment, "GCSWebViewWrapperFragment").commitNowAllowingStateLoss();
            }
        }
    }
}
