package com.snaptube.premium.movie.ui.base;

import android.os.Bundle;
import com.snaptube.premium.fragment.b;
import kotlin.Metadata;
import o.cr3;
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0005R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/snaptube/premium/movie/ui/base/CommonViewPagerFragment;", "Lcom/snaptube/premium/movie/ui/base/BaseListFragment;", "Lcom/snaptube/premium/fragment/b$e;", "", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "onResume", "onPause", "y3", "x3", "N1", "p0", "Lcom/snaptube/premium/fragment/b;", "s", "Lcom/snaptube/premium/fragment/b;", "mVisibilityDelegate", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public abstract class CommonViewPagerFragment extends BaseListFragment implements b.e {
    public com.snaptube.premium.fragment.b s;

    @Override // com.snaptube.premium.fragment.b.e
    public void N1() {
        y3();
    }

    @Override // com.snaptube.premium.movie.ui.base.BaseListFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.s = new com.snaptube.premium.fragment.b(this, this);
    }

    @Override // com.snaptube.premium.movie.ui.base.BaseListFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        com.snaptube.premium.fragment.b bVar = this.s;
        cr3.c(bVar);
        bVar.b();
        this.s = null;
    }

    @Override // com.snaptube.premium.movie.ui.base.BaseListFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (getUserVisibleHint()) {
            x3();
        }
    }

    @Override // com.snaptube.premium.movie.ui.base.BaseListFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (getUserVisibleHint()) {
            y3();
        }
    }

    @Override // com.snaptube.premium.fragment.b.e
    public void p0() {
        x3();
    }

    public void x3() {
        com.snaptube.premium.fragment.b.c(this);
    }

    public void y3() {
        com.snaptube.premium.fragment.b.d(this);
    }
}
