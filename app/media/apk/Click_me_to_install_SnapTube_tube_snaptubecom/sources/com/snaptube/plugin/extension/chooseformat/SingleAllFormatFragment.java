package com.snaptube.plugin.extension.chooseformat;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s;
import com.snaptube.plugin.extension.ins.view.DownloadButton;
import com.snaptube.plugin.extension.nonlifecycle.BaseSingleContentUIFragment;
import com.snaptube.premium.utils.LifecycleKtxKt;
import com.wandoujia.base.utils.RxBus;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import o.cr3;
import o.dd8;
import o.i14;
import o.pq2;
import o.tu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0018\u001a\u00020\r2\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001a\u0010\u0011R\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/snaptube/plugin/extension/chooseformat/SingleAllFormatFragment;", "Lcom/snaptube/plugin/extension/nonlifecycle/BaseSingleContentUIFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lo/dd8;", "l3", "", "k3", "()Z", "isFromPermissionRequest", "q3", "(Z)V", "Ljava/lang/ref/WeakReference;", "Lo/u3;", "startDownloadAction", "H3", "(Ljava/lang/ref/WeakReference;)V", "m3", "Lo/pq2;", "C", "Lo/i14;", "G3", "()Lo/pq2;", "rootBinding", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class SingleAllFormatFragment extends BaseSingleContentUIFragment {
    public final i14 C = kotlin.b.b(new tu2() { // from class: com.snaptube.plugin.extension.chooseformat.SingleAllFormatFragment$rootBinding$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final pq2 invoke() {
            return pq2.c(SingleAllFormatFragment.this.getLayoutInflater());
        }
    });

    public final pq2 G3() {
        return (pq2) this.C.getValue();
    }

    public final void H3(WeakReference weakReference) {
    }

    @Override // com.snaptube.plugin.extension.nonlifecycle.BaseSingleContentUIFragment
    public boolean k3() {
        return false;
    }

    @Override // com.snaptube.plugin.extension.nonlifecycle.BaseSingleContentUIFragment
    public void l3() {
        RecyclerView recyclerView = G3().c;
        cr3.e(recyclerView, "rootBinding.formatListview");
        u3(recyclerView);
        RecyclerView.ItemAnimator itemAnimator = g3().getItemAnimator();
        if (itemAnimator != null && (itemAnimator instanceof s)) {
            ((s) itemAnimator).W(false);
        }
        DownloadButton downloadButton = G3().b;
        cr3.e(downloadButton, "rootBinding.downloadButton");
        x3(downloadButton);
    }

    @Override // com.snaptube.plugin.extension.nonlifecycle.BaseSingleContentUIFragment
    public boolean m3() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        LinearLayout b = G3().b();
        cr3.e(b, "rootBinding.root");
        return b;
    }

    @Override // com.snaptube.plugin.extension.nonlifecycle.BaseSingleContentUIFragment
    public void q3(boolean z) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            LifecycleKtxKt.a(activity, new tu2() { // from class: com.snaptube.plugin.extension.chooseformat.SingleAllFormatFragment$onRealDownload$1
                {
                    super(0);
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m111invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m111invoke() {
                    FragmentActivity activity2 = SingleAllFormatFragment.this.getActivity();
                    if (activity2 != null) {
                        activity2.finish();
                    }
                    RxBus.d().f(1246);
                }
            });
        }
    }
}
