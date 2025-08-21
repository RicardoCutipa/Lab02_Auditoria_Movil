package com.snaptube.premium.search;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.phoenix.view.CommonViewPager;
import com.snaptube.premium.R;
import o.i24;
/* loaded from: classes4.dex */
public class FullscreenStubController implements i24 {
    public AppCompatActivity a;
    public boolean b;

    public FullscreenStubController(AppCompatActivity appCompatActivity) {
        this.a = appCompatActivity;
        appCompatActivity.getLifecycle().a(this);
    }

    public void a(boolean z) {
        int i;
        this.b = z;
        View findViewById = this.a.findViewById(R.id.tabs);
        if (findViewById != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            findViewById.setVisibility(i);
        }
        CommonViewPager commonViewPager = (CommonViewPager) this.a.findViewById(R.id.common_view_pager);
        if (commonViewPager != null) {
            commonViewPager.setScrollEnabled(!z);
        }
        updateActionBar();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void updateActionBar() {
        if (this.a.getSupportActionBar() == null) {
            return;
        }
        if (this.b) {
            this.a.getSupportActionBar().hide();
            return;
        }
        this.a.getSupportActionBar().hide();
        this.a.getSupportActionBar().show();
    }
}
