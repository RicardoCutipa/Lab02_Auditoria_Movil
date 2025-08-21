package com.snaptube.mixed_list.fragment;
/* loaded from: classes3.dex */
public class MultiTabFragment extends AbstractMultiTabFragment {
    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        v3();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        w3();
    }
}
