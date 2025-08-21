package com.chad.library.adapter.base.viewholder.multiselect;

import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.view.a;
/* loaded from: classes2.dex */
public abstract class ModalMultiSelectorCallback implements a.InterfaceC0002a {
    private static final String TAG = "modalMultiSelectorCallback";
    private boolean mClearOnPrepare = true;
    private MultiSelector mMultiSelector;

    public ModalMultiSelectorCallback(MultiSelector multiSelector) {
        this.mMultiSelector = multiSelector;
    }

    public MultiSelector getMultiSelector() {
        return this.mMultiSelector;
    }

    @Override // androidx.appcompat.view.a.InterfaceC0002a
    public abstract /* synthetic */ boolean onActionItemClicked(a aVar, MenuItem menuItem);

    @Override // androidx.appcompat.view.a.InterfaceC0002a
    public boolean onCreateActionMode(a aVar, Menu menu) {
        if (this.mClearOnPrepare) {
            this.mMultiSelector.clearSelections();
        }
        this.mMultiSelector.setSelectable(true);
        return false;
    }

    @Override // androidx.appcompat.view.a.InterfaceC0002a
    public void onDestroyActionMode(a aVar) {
        this.mMultiSelector.setSelectable(false);
    }

    @Override // androidx.appcompat.view.a.InterfaceC0002a
    public boolean onPrepareActionMode(a aVar, Menu menu) {
        return false;
    }

    public void setClearOnPrepare(boolean z) {
        this.mClearOnPrepare = z;
    }

    public void setMultiSelector(MultiSelector multiSelector) {
        this.mMultiSelector = multiSelector;
    }

    public boolean shouldClearOnPrepare() {
        return this.mClearOnPrepare;
    }
}
