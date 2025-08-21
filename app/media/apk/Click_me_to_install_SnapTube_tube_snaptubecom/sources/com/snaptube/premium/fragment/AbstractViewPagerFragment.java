package com.snaptube.premium.fragment;

import android.os.Bundle;
import com.snaptube.base.BaseFragment;
import com.snaptube.premium.fragment.b;
/* loaded from: classes4.dex */
public abstract class AbstractViewPagerFragment extends BaseFragment implements b.e {
    public b f;

    public void L2() {
        b.c(this);
    }

    public void M2() {
        b.d(this);
    }

    @Override // com.snaptube.premium.fragment.b.e
    public void N1() {
        M2();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f = new b(this, this);
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f.b();
        this.f = null;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        if (getUserVisibleHint()) {
            L2();
        }
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (getUserVisibleHint()) {
            M2();
        }
    }

    @Override // com.snaptube.premium.fragment.b.e
    public void p0() {
        L2();
    }
}
