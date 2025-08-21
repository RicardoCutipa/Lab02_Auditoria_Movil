package com.snaptube.premium.home;

import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.premium.search.HomeSearchView;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.cr3;
import o.ls2;
import o.tu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/lang/Runnable;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class SearchHomeFragment$viewCreatedRunnable$2 extends Lambda implements tu2 {
    final /* synthetic */ SearchHomeFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchHomeFragment$viewCreatedRunnable$2(SearchHomeFragment searchHomeFragment) {
        super(0);
        this.this$0 = searchHomeFragment;
    }

    public static final void b(SearchHomeFragment searchHomeFragment) {
        ls2 e3;
        cr3.f(searchHomeFragment, "this$0");
        if (FragmentKt.d(searchHomeFragment)) {
            e3 = searchHomeFragment.e3();
            HomeSearchView homeSearchView = e3.f;
            cr3.e(homeSearchView, "binding.searchView");
            searchHomeFragment.j3(homeSearchView);
            searchHomeFragment.n3();
        }
    }

    @Override // o.tu2
    @NotNull
    public final Runnable invoke() {
        final SearchHomeFragment searchHomeFragment = this.this$0;
        return new Runnable() { // from class: com.snaptube.premium.home.b
            @Override // java.lang.Runnable
            public final void run() {
                SearchHomeFragment$viewCreatedRunnable$2.b(SearchHomeFragment.this);
            }
        };
    }
}
