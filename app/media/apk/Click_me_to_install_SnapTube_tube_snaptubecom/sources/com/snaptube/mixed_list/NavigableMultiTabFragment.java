package com.snaptube.mixed_list;

import android.os.Bundle;
import android.view.View;
import com.phoenix.extensions.PagerSlidingTabStrip;
import com.snaptube.mixed_list.fragment.MultiTabFragment;
import java.util.List;
import kotlin.Metadata;
import o.cd3;
import o.cr3;
import o.vu0;
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0016\u001a\u00020\u00052\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0015\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001eR\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00130\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/snaptube/mixed_list/NavigableMultiTabFragment;", "Lcom/snaptube/mixed_list/fragment/MultiTabFragment;", "Lo/cd3;", "<init>", "()V", "Lo/dd8;", "V2", "Landroid/os/Bundle;", "savedInstanceState", "onViewStateRestored", "(Landroid/os/Bundle;)V", "onDestroyView", "", "P2", "()I", "", "F", "()Z", "", "Lo/qw7;", "delegates", "selectedTabIndex", "A3", "(Ljava/util/List;I)V", "", "c2", "()Ljava/util/List;", "E", "I", "defaultTabPosition", "Z", "isViewDestroyed", "G", "Ljava/util/List;", "tabs", "mixed_list_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public class NavigableMultiTabFragment extends MultiTabFragment implements cd3 {
    public int E;
    public boolean F;
    public List G = vu0.j();

    @Override // com.snaptube.mixed_list.fragment.AbstractMultiTabFragment
    public void A3(List list, int i) {
        cr3.f(list, "delegates");
        super.A3(list, i);
        this.G = list;
    }

    @Override // o.cd3
    public boolean F() {
        return this.F;
    }

    @Override // com.snaptube.mixed_list.fragment.AbstractMultiTabFragment, com.snaptube.premium.fragment.TabHostFragment
    public int P2() {
        return this.E;
    }

    @Override // com.snaptube.premium.fragment.TabHostFragment
    public void V2() {
        PagerSlidingTabStrip pagerSlidingTabStrip;
        View view = getView();
        if (view != null) {
            pagerSlidingTabStrip = (PagerSlidingTabStrip) view.findViewById(com.wandoujia.base.R$id.tabs);
        } else {
            pagerSlidingTabStrip = null;
        }
        this.f = pagerSlidingTabStrip;
    }

    @Override // o.cd3
    public List c2() {
        return this.G;
    }

    @Override // com.snaptube.mixed_list.fragment.AbstractMultiTabFragment, com.snaptube.premium.fragment.TabHostFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.E = O2();
        this.F = true;
        super.onDestroyView();
    }

    @Override // com.snaptube.premium.fragment.TabHostFragment, androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
        this.E = 0;
        this.F = false;
    }
}
