package com.snaptube.permission.view;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.n;
import com.mbridge.msdk.c.h;
import com.snaptube.base.BaseFragment;
import com.snaptube.player_guide.f;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.i14;
import o.mt8;
import o.nf1;
import o.po5;
import o.rd3;
import o.tu2;
import o.ve6;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \"2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0019\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010!\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lcom/snaptube/permission/view/PermissionFragment;", "Lcom/snaptube/base/BaseFragment;", "<init>", "()V", "Lo/po5;", f.c, "Lo/i14;", "M2", "()Lo/po5;", "viewModel", "", "g", "Z", "getWillRemoved", "()Z", "P2", "(Z)V", "willRemoved", "Lcom/snaptube/permission/a;", h.a, "Lcom/snaptube/permission/a;", "getPermissionRequest", "()Lcom/snaptube/permission/a;", "O2", "(Lcom/snaptube/permission/a;)V", "permissionRequest", "Lo/rd3;", "i", "Lo/rd3;", "L2", "()Lo/rd3;", "N2", "(Lo/rd3;)V", "permissionHandler", "j", "a", "base_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nPermissionFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PermissionFragment.kt\ncom/snaptube/permission/view/PermissionFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,185:1\n84#2,6:186\n*S KotlinDebug\n*F\n+ 1 PermissionFragment.kt\ncom/snaptube/permission/view/PermissionFragment\n*L\n28#1:186,6\n*E\n"})
/* loaded from: classes3.dex */
public final class PermissionFragment extends BaseFragment {
    public static final a j = new a(null);
    public final i14 f = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(po5.class), new tu2() { // from class: com.snaptube.permission.view.PermissionFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final mt8 invoke() {
            mt8 viewModelStore = Fragment.this.requireActivity().getViewModelStore();
            cr3.e(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }, new tu2() { // from class: com.snaptube.permission.view.PermissionFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final n.b invoke() {
            n.b defaultViewModelProviderFactory = Fragment.this.requireActivity().getDefaultViewModelProviderFactory();
            cr3.e(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    });
    public boolean g;
    public com.snaptube.permission.a h;
    public rd3 i;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final PermissionFragment a(com.snaptube.permission.a aVar) {
            PermissionFragment permissionFragment = new PermissionFragment();
            permissionFragment.O2(aVar);
            permissionFragment.N2(PermissionFragmentKt.b(permissionFragment, aVar));
            return permissionFragment;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public final rd3 L2() {
        return this.i;
    }

    public final po5 M2() {
        return (po5) this.f.getValue();
    }

    public final void N2(rd3 rd3Var) {
        this.i = rd3Var;
    }

    public final void O2(com.snaptube.permission.a aVar) {
        this.h = aVar;
    }

    public final void P2(boolean z) {
        this.g = z;
    }
}
