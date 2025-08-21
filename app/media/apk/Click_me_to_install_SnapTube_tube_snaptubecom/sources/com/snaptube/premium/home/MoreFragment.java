package com.snaptube.premium.home;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.d;
import androidx.lifecycle.n;
import androidx.recyclerview.widget.BaseViewHolder;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseBinderAdapter;
import com.chad.library.adapter.base.binder.BaseItemBinder;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.snaptube.base.BaseFragment;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.permission.a;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.home.MoreFragment;
import com.snaptube.premium.home.social.SocialGuideAdActivity;
import com.snaptube.premium.home.viewmodel.MoreViewModel;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.navigator.LaunchFlag;
import com.snaptube.premium.navigator.STNavigator;
import com.snaptube.premium.whatsapp.WhatsAppHelpFragment;
import com.snaptube.util.ViewExtKt;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineDispatcher;
import o.bo6;
import o.c61;
import o.cr3;
import o.dd8;
import o.dh7;
import o.dr3;
import o.i14;
import o.ib7;
import o.jv2;
import o.k24;
import o.lo5;
import o.mp3;
import o.mt8;
import o.mv2;
import o.nf3;
import o.nn1;
import o.no5;
import o.nt8;
import o.rd5;
import o.rr2;
import o.tu2;
import o.uv2;
import o.v45;
import o.ve6;
import o.vu2;
import o.wc3;
import o.wr3;
import o.xd0;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u00039:;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u001f\u0010,\u001a\u00060(R\u00020\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u001c\u001a\u0004\b*\u0010+R\"\u00104\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0016\u00108\u001a\u0004\u0018\u0001058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u0006<"}, d2 = {"Lcom/snaptube/premium/home/MoreFragment;", "Lcom/snaptube/base/BaseFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lo/dd8;", "S2", "args", "T2", "(Landroid/os/Bundle;)V", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "I2", "(Landroid/view/View;)V", "onResume", "", "type", "U2", "(I)I", "Lo/rr2;", f.c, "Lo/i14;", "O2", "()Lo/rr2;", "binding", "Lcom/snaptube/premium/home/viewmodel/MoreViewModel;", "g", "R2", "()Lcom/snaptube/premium/home/viewmodel/MoreViewModel;", "viewModel", h.a, "Landroid/os/Bundle;", "extraBundle", "Lcom/snaptube/premium/home/MoreFragment$a;", "i", "Q2", "()Lcom/snaptube/premium/home/MoreFragment$a;", "socialGuideAdapter", "Lo/wc3;", "j", "Lo/wc3;", "getMixedListDelegate", "()Lo/wc3;", "setMixedListDelegate", "(Lo/wc3;)V", "mixedListDelegate", "", "P2", "()Ljava/lang/String;", "positionSource", "a", "b", "SocialGuideViewHolder", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nMoreFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoreFragment.kt\ncom/snaptube/premium/home/MoreFragment\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,248:1\n24#2:249\n56#3,10:250\n*S KotlinDebug\n*F\n+ 1 MoreFragment.kt\ncom/snaptube/premium/home/MoreFragment\n*L\n59#1:249\n60#1:250,10\n*E\n"})
/* loaded from: classes4.dex */
public final class MoreFragment extends BaseFragment {
    public final i14 f = kotlin.b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.premium.home.MoreFragment$special$$inlined$viewBinding$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final rr2 invoke() {
            Object invoke = rr2.class.getDeclaredMethod(c.a, LayoutInflater.class).invoke(null, Fragment.this.getLayoutInflater());
            if (invoke != null) {
                return (rr2) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.snaptube.premium.databinding.FragmentMoreBinding");
        }
    });
    public final i14 g;
    public Bundle h;
    public final i14 i;
    @Inject
    public wc3 j;

    /* loaded from: classes4.dex */
    public final class SocialGuideViewHolder extends BaseViewHolder {
        public final wr3 a;
        public final /* synthetic */ MoreFragment b;

        /* loaded from: classes4.dex */
        public static final class a extends ib7 {
            public final /* synthetic */ MoreFragment a;
            public final /* synthetic */ String b;
            public final /* synthetic */ tu2 c;

            public a(MoreFragment moreFragment, String str, tu2 tu2Var) {
                this.a = moreFragment;
                this.b = str;
                this.c = tu2Var;
            }

            @Override // o.ib7
            public void d() {
                if (FragmentKt.d(this.a) && no5.k(this.b)) {
                    this.c.invoke();
                }
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public SocialGuideViewHolder(@org.jetbrains.annotations.NotNull com.snaptube.premium.home.MoreFragment r2, o.wr3 r3) {
            /*
                r1 = this;
                java.lang.String r0 = "binding"
                o.cr3.f(r3, r0)
                r1.b = r2
                androidx.cardview.widget.CardView r2 = r3.b()
                java.lang.String r0 = "binding.root"
                o.cr3.e(r2, r0)
                r1.<init>(r2)
                r1.a = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.home.MoreFragment.SocialGuideViewHolder.<init>(com.snaptube.premium.home.MoreFragment, o.wr3):void");
        }

        public static final void Q(SocialGuideViewHolder socialGuideViewHolder, MoreViewModel.c cVar, final MoreFragment moreFragment, Context context, View view) {
            cr3.f(socialGuideViewHolder, "this$0");
            cr3.f(cVar, "$data");
            cr3.f(moreFragment, "this$1");
            cr3.f(context, "$context");
            socialGuideViewHolder.S(dh7.a.a(cVar.c()));
            int e = cVar.e();
            if (e != 0 && e != 1 && e != 2) {
                if (e != 3) {
                    if (e != 4 && e != 5) {
                        return;
                    }
                } else {
                    V(socialGuideViewHolder, null, "wa_status", new tu2() { // from class: com.snaptube.premium.home.MoreFragment$SocialGuideViewHolder$bind$3$2$2

                        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
                        @DebugMetadata(c = "com.snaptube.premium.home.MoreFragment$SocialGuideViewHolder$bind$3$2$2$1", f = "MoreFragment.kt", i = {}, l = {176}, m = "invokeSuspend", n = {}, s = {})
                        /* renamed from: com.snaptube.premium.home.MoreFragment$SocialGuideViewHolder$bind$3$2$2$1  reason: invalid class name */
                        /* loaded from: classes4.dex */
                        public static final class AnonymousClass1 extends SuspendLambda implements jv2 {
                            int label;
                            final /* synthetic */ MoreFragment this$0;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(MoreFragment moreFragment, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.this$0 = moreFragment;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            @NotNull
                            public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                                return new AnonymousClass1(this.this$0, continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            @Nullable
                            public final Object invokeSuspend(@NotNull Object obj) {
                                Object f = dr3.f();
                                int i = this.label;
                                if (i != 0) {
                                    if (i == 1) {
                                        kotlin.c.b(obj);
                                    } else {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                } else {
                                    kotlin.c.b(obj);
                                    CoroutineDispatcher b = nn1.b();
                                    MoreFragment$SocialGuideViewHolder$bind$3$2$2$1$fileList$1 moreFragment$SocialGuideViewHolder$bind$3$2$2$1$fileList$1 = new MoreFragment$SocialGuideViewHolder$bind$3$2$2$1$fileList$1(null);
                                    this.label = 1;
                                    obj = xd0.g(b, moreFragment$SocialGuideViewHolder$bind$3$2$2$1$fileList$1, this);
                                    if (obj == f) {
                                        return f;
                                    }
                                }
                                List list = (List) obj;
                                FragmentActivity activity = this.this$0.getActivity();
                                if (activity != null) {
                                    MoreFragment moreFragment = this.this$0;
                                    if (list.isEmpty()) {
                                        WhatsAppHelpFragment.a aVar = WhatsAppHelpFragment.i;
                                        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
                                        cr3.e(supportFragmentManager, "it.supportFragmentManager");
                                        aVar.c(supportFragmentManager, true);
                                    } else {
                                        STNavigator sTNavigator = STNavigator.a;
                                        Context requireContext = moreFragment.requireContext();
                                        cr3.e(requireContext, "requireContext()");
                                        Bundle bundle = new Bundle();
                                        bundle.putString(IntentUtil.POS, "home_downloaders");
                                        dd8 dd8Var = dd8.a;
                                        sTNavigator.a(requireContext, "/whatsapp_download", bundle, LaunchFlag.SINGLE_TOP);
                                    }
                                }
                                return dd8.a;
                            }

                            @Override // o.jv2
                            @Nullable
                            public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
                                return ((AnonymousClass1) create(c61Var, continuation)).invokeSuspend(dd8.a);
                            }
                        }

                        {
                            super(0);
                        }

                        @Override // o.tu2
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m143invoke();
                            return dd8.a;
                        }

                        /* renamed from: invoke  reason: collision with other method in class */
                        public final void m143invoke() {
                            zd0.d(k24.a(MoreFragment.this), null, null, new AnonymousClass1(MoreFragment.this, null), 3, null);
                        }
                    }, 1, null);
                    return;
                }
            }
            int U2 = moreFragment.U2(cVar.e());
            SocialGuideAdActivity.a aVar = SocialGuideAdActivity.j;
            Map R = socialGuideViewHolder.R();
            R.put("site_name", cVar.c());
            R.put("title", cVar.d());
            dd8 dd8Var = dd8.a;
            aVar.a(context, U2, R);
        }

        private final void S(String str) {
            nf3 eventName = new ReportPropertyBuilder().setEventName("Click");
            String P2 = this.b.P2();
            if (P2 == null) {
                P2 = "/downloaders";
            }
            eventName.setProperty("position_source", P2).setAction(str).reportEvent();
        }

        private final void U(String str, String str2, tu2 tu2Var) {
            if (no5.k(str)) {
                tu2Var.invoke();
                return;
            }
            com.snaptube.permission.a a2 = new a.C0382a().g(str).d(1).h(new a(this.b, str, tu2Var)).b(true).i(str2).e(R.string.allow_files_access_to_view_and_download_status).a();
            cr3.e(a2, "class MoreFragment : Bas…nt, request)\n    }\n  }\n\n}");
            lo5.a().f(this.b, a2);
        }

        public static /* synthetic */ void V(SocialGuideViewHolder socialGuideViewHolder, String str, String str2, tu2 tu2Var, int i, Object obj) {
            if ((i & 1) != 0) {
                str = no5.e();
                cr3.e(str, "getExternalStoragePermissionName()");
            }
            socialGuideViewHolder.U(str, str2, tu2Var);
        }

        public final void P(final MoreViewModel.c cVar) {
            cr3.f(cVar, "data");
            final Context context = this.a.c.getContext();
            if (context == null) {
                return;
            }
            ImageView imageView = this.a.e;
            cr3.e(imageView, "binding.ivMask");
            ViewExtKt.g(imageView, v45.b(context));
            ImageView imageView2 = this.a.d;
            int a2 = (int) mp3.a(cVar.a().e());
            cr3.e(imageView2, "bind$lambda$1");
            ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = a2;
                layoutParams.width = a2;
                imageView2.setLayoutParams(layoutParams);
                imageView2.setImageDrawable(ContextCompat.getDrawable(context, cVar.b()));
                TextView textView = this.a.g;
                textView.setText(cVar.d());
                TextViewCompat.o(textView, cVar.a().f());
                CardView cardView = this.a.b;
                final MoreFragment moreFragment = this.b;
                cr3.e(cardView, "bind$lambda$6");
                ViewGroup.LayoutParams layoutParams2 = cardView.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = (int) mp3.a(cVar.a().d());
                    cardView.setLayoutParams(layoutParams2);
                    cardView.setOnClickListener(new View.OnClickListener() { // from class: o.iv4
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            MoreFragment.SocialGuideViewHolder.Q(MoreFragment.SocialGuideViewHolder.this, cVar, moreFragment, context, view);
                        }
                    });
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }

        public final Map R() {
            HashMap hashMap = new HashMap();
            MoreFragment moreFragment = this.b;
            hashMap.put("position_source", "home_downloaders");
            if (moreFragment.P2() != null) {
                String P2 = moreFragment.P2();
                cr3.c(P2);
                hashMap.put("from", P2);
            }
            return hashMap;
        }
    }

    /* loaded from: classes4.dex */
    public final class a extends BaseBinderAdapter {
        public a() {
            super(null, 1, null);
            addItemBinder(0, MoreViewModel.c.class, new b(), null);
        }
    }

    /* loaded from: classes4.dex */
    public final class b extends BaseItemBinder {
        public b() {
        }

        @Override // com.chad.library.adapter.base.binder.BaseItemBinder
        /* renamed from: a */
        public void convert(SocialGuideViewHolder socialGuideViewHolder, MoreViewModel.c cVar) {
            cr3.f(socialGuideViewHolder, "holder");
            cr3.f(cVar, "data");
            socialGuideViewHolder.P(cVar);
        }

        @Override // com.chad.library.adapter.base.binder.BaseItemBinder
        /* renamed from: b */
        public SocialGuideViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            cr3.f(viewGroup, "parent");
            MoreFragment moreFragment = MoreFragment.this;
            wr3 c = wr3.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            cr3.e(c, "inflate(\n          Layou…          false\n        )");
            return new SocialGuideViewHolder(moreFragment, c);
        }
    }

    /* loaded from: classes4.dex */
    public static final class c implements rd5, uv2 {
        public final /* synthetic */ vu2 a;

        public c(vu2 vu2Var) {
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

    public MoreFragment() {
        final tu2 tu2Var = new tu2() { // from class: com.snaptube.premium.home.MoreFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.g = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(MoreViewModel.class), new tu2() { // from class: com.snaptube.premium.home.MoreFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final mt8 invoke() {
                mt8 viewModelStore = ((nt8) tu2.this.invoke()).getViewModelStore();
                cr3.e(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, new tu2() { // from class: com.snaptube.premium.home.MoreFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final n.b invoke() {
                Object invoke = tu2.this.invoke();
                d dVar = invoke instanceof d ? (d) invoke : null;
                n.b defaultViewModelProviderFactory = dVar != null ? dVar.getDefaultViewModelProviderFactory() : null;
                if (defaultViewModelProviderFactory == null) {
                    defaultViewModelProviderFactory = this.getDefaultViewModelProviderFactory();
                }
                cr3.e(defaultViewModelProviderFactory, "(ownerProducer() as? Has…tViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
        this.i = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.home.MoreFragment$socialGuideAdapter$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final MoreFragment.a invoke() {
                return new MoreFragment.a();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String P2() {
        Bundle bundle = this.h;
        if (bundle != null) {
            return bundle.getString("position_source");
        }
        return null;
    }

    @Override // com.snaptube.base.BaseFragment
    public void I2(View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.I2(view);
        RecyclerView recyclerView = O2().b;
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setAdapter(Q2());
        R2().N().i(this, new c(new vu2() { // from class: com.snaptube.premium.home.MoreFragment$initViews$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List) obj);
                return dd8.a;
            }

            public final void invoke(List<MoreViewModel.c> list) {
                MoreFragment.a Q2;
                Q2 = MoreFragment.this.Q2();
                Q2.setList(list);
            }
        }));
        R2().T();
    }

    public final rr2 O2() {
        return (rr2) this.f.getValue();
    }

    public final a Q2() {
        return (a) this.i.getValue();
    }

    public final MoreViewModel R2() {
        return (MoreViewModel) this.g.getValue();
    }

    public final void S2() {
        Bundle bundle = this.h;
        if (bundle != null) {
            bundle.remove("position_source");
        }
    }

    public final void T2(Bundle bundle) {
        this.h = bundle;
    }

    public final int U2(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return i != 4 ? 5 : 4;
                }
                return 3;
            }
            return 2;
        }
        return 1;
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        FrameLayout b2 = O2().b();
        cr3.e(b2, "binding.root");
        return b2;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        bo6.K().h("/downloaders", null);
    }
}
