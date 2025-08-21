package com.snaptube.mixed_list.fragment;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.snaptube.premium.fragment.TabHostFragment;
import com.snaptube.premium.fragment.b;
/* loaded from: classes3.dex */
public class ViewPagerMultiTabFragment extends AbstractMultiTabFragment implements b.e, TabHostFragment.c {
    public com.snaptube.premium.fragment.b E;

    @Override // com.snaptube.premium.fragment.TabHostFragment.c
    public void L1() {
        Fragment N2 = N2();
        if (N2 instanceof TabHostFragment.c) {
            ((TabHostFragment.c) N2).L1();
        }
    }

    @Override // com.snaptube.premium.fragment.b.e
    public final void N1() {
        w3();
    }

    @Override // com.snaptube.mixed_list.fragment.AbstractMultiTabFragment, com.snaptube.premium.fragment.TabHostFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.E = new com.snaptube.premium.fragment.b(this, this);
    }

    @Override // com.snaptube.mixed_list.fragment.AbstractMultiTabFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.E.b();
        this.E = null;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        if (getUserVisibleHint()) {
            v3();
        }
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (getUserVisibleHint()) {
            w3();
        }
    }

    @Override // com.snaptube.premium.fragment.b.e
    public final void p0() {
        v3();
    }
}
