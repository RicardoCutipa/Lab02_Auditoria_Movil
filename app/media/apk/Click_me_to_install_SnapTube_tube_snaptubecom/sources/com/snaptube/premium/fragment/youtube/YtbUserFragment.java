package com.snaptube.premium.fragment.youtube;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.snaptube.base.BaseFragment;
import com.snaptube.base.ktx.ObservableKt;
import com.snaptube.mixed_list.view.FABBatchDownload;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.batch_download.a;
import com.snaptube.premium.fragment.youtube.YtbUserFragment;
import com.snaptube.premium.navigator.LaunchFlag;
import com.snaptube.premium.navigator.STNavigator;
import com.trello.rxlifecycle.android.FragmentEvent;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;
import o.cr3;
import o.dd3;
import o.dd8;
import o.el;
import o.ht2;
import o.i14;
import o.ik3;
import o.io7;
import o.jk1;
import o.lr7;
import o.mv2;
import o.nf1;
import o.rd5;
import o.ri0;
import o.tu2;
import o.uc9;
import o.uv2;
import o.vu2;
import o.ws;
import o.yh;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 @2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001AB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0005J\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010\u0005J\u0019\u0010(\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b(\u0010\fJ\u000f\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010\u0005J\u000f\u0010*\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010\u0005J\u0019\u0010-\u001a\u00020\u00062\b\u0010,\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b-\u0010.J\u0019\u00101\u001a\u0002002\b\u0010/\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b1\u00102R\u0018\u00105\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u001b\u0010?\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>¨\u0006B"}, d2 = {"Lcom/snaptube/premium/fragment/youtube/YtbUserFragment;", "Lcom/snaptube/base/BaseFragment;", "Lcom/snaptube/premium/batch_download/a$a;", "Landroidx/appcompat/widget/Toolbar$h;", "<init>", "()V", "Lo/dd8;", "W2", "Y2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroy", "onResume", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "(Landroid/view/Menu;Landroid/view/MenuInflater;)V", "Lcom/snaptube/mixed_list/view/FABBatchDownload;", "z1", "()Lcom/snaptube/mixed_list/view/FABBatchDownload;", "Landroid/view/MenuItem;", "item", "", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "R2", "args", "X2", "U2", "S2", "Lcom/wandoujia/em/common/protomodel/Card;", "card", "Z2", "(Lcom/wandoujia/em/common/protomodel/Card;)V", "bundle", "", "P2", "(Landroid/os/Bundle;)Ljava/lang/String;", f.c, "Ljava/lang/String;", "url", "Lo/ht2;", "g", "Lo/ht2;", "binding", "Lo/uc9$b;", h.a, "Lo/i14;", "Q2", "()Lo/uc9$b;", "viewModel", "i", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class YtbUserFragment extends BaseFragment implements a.InterfaceC0403a, Toolbar.h {
    public static final a i = new a(null);
    public String f;
    public ht2 g;
    public final i14 h = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.fragment.youtube.YtbUserFragment$viewModel$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final uc9.b invoke() {
            uc9.a aVar = uc9.a;
            FragmentActivity requireActivity = YtbUserFragment.this.requireActivity();
            cr3.e(requireActivity, "requireActivity()");
            return aVar.a(requireActivity);
        }
    });

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements rd5, uv2 {
        public final /* synthetic */ vu2 a;

        public b(vu2 vu2Var) {
            cr3.f(vu2Var, "function");
            this.a = vu2Var;
        }

        @Override // o.uv2
        public final mv2 a() {
            return this.a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof rd5) && (obj instanceof uv2)) {
                return cr3.a(a(), ((uv2) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }

        @Override // o.rd5
        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    public static final void T2(YtbUserFragment ytbUserFragment, View view) {
        cr3.f(ytbUserFragment, "this$0");
        lr7.d(ytbUserFragment.getContext(), new Intent("phoenix.intent.action.SUBSCRIBE"), (Card) ytbUserFragment.Q2().t(ytbUserFragment.hashCode()).f());
    }

    public static final void V2(YtbUserFragment ytbUserFragment, View view) {
        cr3.f(ytbUserFragment, "this$0");
        FragmentActivity activity = ytbUserFragment.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    private final void W2() {
        View view = getView();
        if (view != null) {
            io7.f(view, true, false, false, 2, null);
        }
        U2();
        Y2();
        S2();
    }

    private final void Y2() {
        rx.c W = RxBus.d().c(1069, 1070).g(B2(FragmentEvent.DESTROY_VIEW)).W(yh.c());
        cr3.e(W, "getInstance()\n      .fil…dSchedulers.mainThread())");
        ObservableKt.i(W, new vu2() { // from class: com.snaptube.premium.fragment.youtube.YtbUserFragment$setupSubscription$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                uc9.b Q2;
                uc9.b Q22;
                if (dVar == null || dVar.b == 0) {
                    return;
                }
                Object obj = dVar.d;
                if (obj instanceof Card) {
                    cr3.d(obj, "null cannot be cast to non-null type com.wandoujia.em.common.protomodel.Card");
                    Q2 = YtbUserFragment.this.Q2();
                    if (ri0.J((Card) obj, (Card) Q2.t(YtbUserFragment.this.hashCode()).f()) && (dVar.e instanceof Card)) {
                        Q22 = YtbUserFragment.this.Q2();
                        int hashCode = YtbUserFragment.this.hashCode();
                        Object obj2 = dVar.e;
                        cr3.d(obj2, "null cannot be cast to non-null type com.wandoujia.em.common.protomodel.Card");
                        Q22.y(hashCode, (Card) obj2);
                    }
                }
            }
        });
    }

    public final String P2(Bundle bundle) {
        String str;
        if (bundle != null) {
            str = bundle.getString("title");
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            String string = getString(R.string.app_name);
            cr3.e(string, "{\n      getString(R.string.app_name)\n    }");
            return string;
        }
        cr3.c(str);
        return str;
    }

    public final uc9.b Q2() {
        return (uc9.b) this.h.getValue();
    }

    public final void R2() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f = el.a(Uri.parse(arguments.getString("data")));
        }
    }

    public final void S2() {
        Q2().t(hashCode()).i(getViewLifecycleOwner(), new b(new vu2() { // from class: com.snaptube.premium.fragment.youtube.YtbUserFragment$initSubscribeIcon$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Card) obj);
                return dd8.a;
            }

            public final void invoke(@Nullable Card card) {
                YtbUserFragment.this.Z2(card);
            }
        }));
        ht2 ht2Var = this.g;
        if (ht2Var == null) {
            cr3.w("binding");
            ht2Var = null;
        }
        ht2Var.d.setOnClickListener(new View.OnClickListener() { // from class: o.vc9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                YtbUserFragment.T2(YtbUserFragment.this, view);
            }
        });
    }

    public final void U2() {
        ht2 ht2Var = this.g;
        ht2 ht2Var2 = null;
        if (ht2Var == null) {
            cr3.w("binding");
            ht2Var = null;
        }
        ht2Var.e.setOnMenuItemClickListener(this);
        ht2 ht2Var3 = this.g;
        if (ht2Var3 == null) {
            cr3.w("binding");
            ht2Var3 = null;
        }
        ht2Var3.e.setNavigationIcon(R.drawable.ic_left);
        ht2 ht2Var4 = this.g;
        if (ht2Var4 == null) {
            cr3.w("binding");
            ht2Var4 = null;
        }
        ht2Var4.e.setNavigationOnClickListener(new View.OnClickListener() { // from class: o.wc9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                YtbUserFragment.V2(YtbUserFragment.this, view);
            }
        });
        ht2 ht2Var5 = this.g;
        if (ht2Var5 == null) {
            cr3.w("binding");
            ht2Var5 = null;
        }
        ht2Var5.e.setContentInsetsRelative(jk1.b(getContext(), 16), 0);
        ht2 ht2Var6 = this.g;
        if (ht2Var6 == null) {
            cr3.w("binding");
        } else {
            ht2Var2 = ht2Var6;
        }
        ht2Var2.e.setTitle(P2(getArguments()));
    }

    public final void X2(Bundle bundle) {
        YtbUserMultiTabFragment ytbUserMultiTabFragment = new YtbUserMultiTabFragment();
        ytbUserMultiTabFragment.setArguments(bundle);
        ytbUserMultiTabFragment.H3(this.f);
        getChildFragmentManager().beginTransaction().replace(R.id.content_fragment, ytbUserMultiTabFragment).commit();
    }

    public final void Z2(Card card) {
        boolean z;
        Integer num;
        CardAnnotation c = ri0.c(card, 20040);
        boolean z2 = true;
        int i2 = 0;
        if (c != null && ((num = c.intValue) == null || num.intValue() != 0)) {
            z = true;
        } else {
            z = false;
        }
        ht2 ht2Var = null;
        if (c != null) {
            CardAnnotation c2 = ri0.c(card, 20055);
            z2 = (c2 == null || TextUtils.isEmpty(c2.stringValue)) ? false : false;
            ht2 ht2Var2 = this.g;
            if (ht2Var2 == null) {
                cr3.w("binding");
                ht2Var2 = null;
            }
            ImageView imageView = ht2Var2.d;
            if (!z2) {
                i2 = 8;
            }
            imageView.setVisibility(i2);
            ht2 ht2Var3 = this.g;
            if (ht2Var3 == null) {
                cr3.w("binding");
                ht2Var3 = null;
            }
            if (ht2Var3.d.getVisibility() != 0) {
                return;
            }
            if (z) {
                ht2 ht2Var4 = this.g;
                if (ht2Var4 == null) {
                    cr3.w("binding");
                } else {
                    ht2Var = ht2Var4;
                }
                ImageView imageView2 = ht2Var.d;
                cr3.e(imageView2, "binding.ivSubscribe");
                ik3.b(imageView2, R.drawable.ic_followed, R.color.content_weak);
                return;
            }
            ht2 ht2Var5 = this.g;
            if (ht2Var5 == null) {
                cr3.w("binding");
            } else {
                ht2Var = ht2Var5;
            }
            ImageView imageView3 = ht2Var.d;
            cr3.e(imageView3, "binding.ivSubscribe");
            ik3.b(imageView3, R.drawable.ic_follow, R.color.content_main);
            return;
        }
        ht2 ht2Var6 = this.g;
        if (ht2Var6 == null) {
            cr3.w("binding");
        } else {
            ht2Var = ht2Var6;
        }
        ht2Var.d.setVisibility(8);
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
        R2();
        X2(getArguments());
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        cr3.f(menu, "menu");
        cr3.f(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        String str = this.f;
        int i2 = 0;
        if (str != null && StringsKt__StringsKt.R(str, "tab/specials", false, 2, null)) {
            i2 = R.menu.menu_curator;
        } else {
            String str2 = this.f;
            if (str2 == null || !StringsKt__StringsKt.R(str2, "tab/youtube/channel", false, 2, null)) {
                i2 = R.menu.menu_back_to_home;
            }
        }
        if (i2 != 0) {
            menuInflater.inflate(i2, menu);
        }
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        ht2 c = ht2.c(layoutInflater);
        cr3.e(c, "inflate(inflater)");
        this.g = c;
        if (c == null) {
            cr3.w("binding");
            c = null;
        }
        ConstraintLayout b2 = c.b();
        cr3.e(b2, "binding.root");
        return b2;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        Q2().s(hashCode());
        super.onDestroy();
    }

    @Override // androidx.appcompat.widget.Toolbar.h
    public boolean onMenuItemClick(MenuItem menuItem) {
        cr3.f(menuItem, "item");
        int itemId = menuItem.getItemId();
        if (itemId != 16908332) {
            if (itemId != R.id.apply_curator) {
                if (itemId != R.id.back_to_home) {
                    return false;
                }
                STNavigator sTNavigator = STNavigator.a;
                Context requireContext = requireContext();
                cr3.e(requireContext, "requireContext()");
                dd3.a.a(sTNavigator, requireContext, "/search_home", null, LaunchFlag.SINGLE_TASK, 4, null);
                return true;
            }
            new ws(getContext()).h();
            return true;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
        return true;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        com.snaptube.premium.minibar.c.d(com.snaptube.premium.minibar.c.a, getActivity(), 0.0f, 2, null);
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        W2();
    }

    @Override // com.snaptube.premium.batch_download.a.InterfaceC0403a
    public FABBatchDownload z1() {
        ht2 ht2Var;
        ht2 ht2Var2 = null;
        if (getView() == null || (ht2Var = this.g) == null) {
            return null;
        }
        if (ht2Var == null) {
            cr3.w("binding");
        } else {
            ht2Var2 = ht2Var;
        }
        return ht2Var2.c;
    }
}
