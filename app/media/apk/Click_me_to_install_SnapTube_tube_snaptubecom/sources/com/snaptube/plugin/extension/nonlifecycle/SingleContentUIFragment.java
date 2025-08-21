package com.snaptube.plugin.extension.nonlifecycle;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.plugin.extension.ins.view.DownloadButton;
import com.snaptube.premium.R;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cc7;
import o.cr3;
import o.do0;
import o.i14;
import o.nf1;
import o.tu2;
import o.xn0;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/snaptube/plugin/extension/nonlifecycle/SingleContentUIFragment;", "Lcom/snaptube/plugin/extension/nonlifecycle/BaseSingleContentUIFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lo/dd8;", "onResume", "l3", "", "k3", "()Z", "isFromPermissionRequest", "q3", "(Z)V", "Lo/xn0;", "C", "Lo/i14;", "G3", "()Lo/xn0;", "rootBinding", "D", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSingleContentUIFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleContentUIFragment.kt\ncom/snaptube/plugin/extension/nonlifecycle/SingleContentUIFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,71:1\n262#2,2:72\n262#2,2:74\n*S KotlinDebug\n*F\n+ 1 SingleContentUIFragment.kt\ncom/snaptube/plugin/extension/nonlifecycle/SingleContentUIFragment\n*L\n44#1:72,2\n49#1:74,2\n*E\n"})
/* loaded from: classes3.dex */
public final class SingleContentUIFragment extends BaseSingleContentUIFragment {
    public static final a D = new a(null);
    public final i14 C = kotlin.b.b(new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.SingleContentUIFragment$rootBinding$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final xn0 invoke() {
            return xn0.c(SingleContentUIFragment.this.getLayoutInflater());
        }
    });

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public final xn0 G3() {
        return (xn0) this.C.getValue();
    }

    @Override // com.snaptube.plugin.extension.nonlifecycle.BaseSingleContentUIFragment
    public boolean k3() {
        return true;
    }

    @Override // com.snaptube.plugin.extension.nonlifecycle.BaseSingleContentUIFragment
    public void l3() {
        DownloadButton downloadButton;
        View view;
        RecyclerView recyclerView = G3().e;
        cr3.e(recyclerView, "rootBinding.formatListview");
        u3(recyclerView);
        DownloadButton downloadButton2 = null;
        g3().setItemAnimator(null);
        if (getParentFragment() == null) {
            downloadButton = G3().d;
            cr3.e(downloadButton, "initView$lambda$0");
            downloadButton.setVisibility(0);
            cr3.e(downloadButton, "{\n      rootBinding.down…ible = true\n      }\n    }");
        } else {
            Fragment parentFragment = getParentFragment();
            if (parentFragment != null && (view = parentFragment.getView()) != null) {
                downloadButton2 = (DownloadButton) view.findViewById(R.id.download_button);
            }
            if (downloadButton2 == null) {
                downloadButton = G3().d;
                cr3.e(downloadButton, "initView$lambda$1");
                downloadButton.setVisibility(0);
                cr3.e(downloadButton, "rootBinding.downloadButt…sVisible = true\n        }");
            } else {
                downloadButton = downloadButton2;
            }
        }
        x3(downloadButton);
        y3(G3().h);
        w3(G3().g);
        t3(G3().c);
        v3(G3().f);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        FrameLayout b = G3().b();
        cr3.e(b, "rootBinding.root");
        return b;
    }

    @Override // com.snaptube.plugin.extension.nonlifecycle.BaseSingleContentUIFragment, com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        r3();
    }

    @Override // com.snaptube.plugin.extension.nonlifecycle.BaseSingleContentUIFragment
    public void q3(boolean z) {
        do0.a(f3(), getContext(), z);
        cc7.a.s(false);
    }
}
