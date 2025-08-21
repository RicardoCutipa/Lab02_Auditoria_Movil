package com.snaptube.premium.search.local;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.n;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.snaptube.base.BaseFragment;
import com.snaptube.base.ktx.ObservableKt;
import com.snaptube.ktx.FlowKt;
import com.snaptube.media.model.IMediaFile;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.action.OpenMediaFileAction;
import com.snaptube.premium.files.downloaded.view.DownloadItemActionDialog;
import com.snaptube.premium.localplay.LocalPlayController;
import com.snaptube.premium.preview.video.LocalPlaybackViewModel;
import com.snaptube.premium.search.ActionBarSearchNewView;
import com.snaptube.premium.search.ActionBarSearchView;
import com.snaptube.premium.search.SearchConst$SearchFrom;
import com.snaptube.premium.search.local.LocalSearchFragment;
import com.snaptube.premium.service.PlayerService;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.android.FragmentEvent;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.c;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.aa2;
import o.ap4;
import o.c61;
import o.cr3;
import o.dc6;
import o.dd8;
import o.dr3;
import o.ef5;
import o.fb1;
import o.fr2;
import o.g87;
import o.gt8;
import o.i14;
import o.ik3;
import o.io7;
import o.ir2;
import o.j24;
import o.jo3;
import o.jt8;
import o.jv2;
import o.k24;
import o.lc3;
import o.mt8;
import o.mv2;
import o.nf1;
import o.pu6;
import o.rb7;
import o.rd5;
import o.rx3;
import o.ry6;
import o.tu2;
import o.uv2;
import o.ve6;
import o.vu2;
import o.x71;
import o.xm3;
import o.yb3;
import o.yh;
import o.yi1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 a2\u00020\u00012\u00020\u0002:\u0002bcB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u0017J\u000f\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010!J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b#\u0010!J\u000f\u0010$\u001a\u00020\u0007H\u0002¢\u0006\u0004\b$\u0010\u0004J\u0017\u0010'\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010-\u001a\u00020\u00072\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.R\u001b\u00102\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u0010\u0017R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010B\u001a\u00020;8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001b\u0010H\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u001b\u0010M\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010E\u001a\u0004\bK\u0010LR\u001b\u0010R\u001a\u00020N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010E\u001a\u0004\bP\u0010QR \u0010W\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020T0S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u001b\u0010\\\u001a\u00020X8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u0010E\u001a\u0004\bZ\u0010[R\u0014\u0010`\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_¨\u0006d"}, d2 = {"Lcom/snaptube/premium/search/local/LocalSearchFragment;", "Lcom/snaptube/base/BaseFragment;", "Lo/ef5;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "", "onBackPressed", "()Z", "onDestroy", "u3", "j3", "k3", "t3", "r3", "Lo/ry6$d;", "item", "n3", "(Lo/ry6$d;)V", "m3", "l3", "Z2", "Lcom/snaptube/premium/search/ActionBarSearchNewView;", "actionBarView", "X2", "(Lcom/snaptube/premium/search/ActionBarSearchNewView;)V", "", "query", "Lcom/snaptube/premium/search/SearchConst$SearchFrom;", "from", "o3", "(Ljava/lang/String;Lcom/snaptube/premium/search/SearchConst$SearchFrom;)V", f.c, "Lo/dc6;", "h3", "secret", "Lo/lc3;", "g", "Lo/lc3;", "e3", "()Lo/lc3;", "p3", "(Lo/lc3;)V", "mediaDb", "Lcom/snaptube/premium/search/local/LocalSearchViewModel;", h.a, "Lcom/snaptube/premium/search/local/LocalSearchViewModel;", "i3", "()Lcom/snaptube/premium/search/local/LocalSearchViewModel;", "q3", "(Lcom/snaptube/premium/search/local/LocalSearchViewModel;)V", "viewModel", "Lcom/snaptube/premium/search/local/LocalSearchAdapter;", "i", "Lo/i14;", "g3", "()Lcom/snaptube/premium/search/local/LocalSearchAdapter;", "searchAdapter", "Lo/ap4;", "j", "d3", "()Lo/ap4;", "helper", "Lo/ir2;", CampaignEx.JSON_KEY_AD_K, "c3", "()Lo/ir2;", "binding", "", "Lo/ry6;", "l", "Ljava/util/Map;", "playlistItemMap", "Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel;", "m", "f3", "()Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel;", "playbackViewModel", "Landroid/content/ServiceConnection;", "n", "Landroid/content/ServiceConnection;", "playServiceConn", o.a, "a", "b", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nLocalSearchFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalSearchFragment.kt\ncom/snaptube/premium/search/local/LocalSearchFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,319:1\n84#2,6:320\n1#3:326\n*S KotlinDebug\n*F\n+ 1 LocalSearchFragment.kt\ncom/snaptube/premium/search/local/LocalSearchFragment\n*L\n75#1:320,6\n*E\n"})
/* loaded from: classes4.dex */
public class LocalSearchFragment extends BaseFragment implements ef5 {
    public lc3 g;
    public LocalSearchViewModel h;
    public static final /* synthetic */ rx3[] p = {ve6.i(new PropertyReference1Impl(LocalSearchFragment.class, "secret", "getSecret()Z", 0))};

    /* renamed from: o  reason: collision with root package name */
    public static final a f462o = new a(null);
    public final dc6 f = aa2.a(this, "is_lock", Boolean.FALSE).a(this, p[0]);
    public final i14 i = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.search.local.LocalSearchFragment$searchAdapter$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final LocalSearchAdapter invoke() {
            return new LocalSearchAdapter(LocalSearchFragment.this);
        }
    });
    public final i14 j = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.search.local.LocalSearchFragment$helper$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final ap4 invoke() {
            return new ap4(LocalSearchFragment.this.h3());
        }
    });
    public final i14 k = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.search.local.LocalSearchFragment$binding$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final ir2 invoke() {
            ir2 c2 = ir2.c(LocalSearchFragment.this.getLayoutInflater());
            cr3.e(c2, "inflate(layoutInflater)");
            return c2;
        }
    });
    public final Map l = new HashMap();
    public final i14 m = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(LocalPlaybackViewModel.class), new tu2() { // from class: com.snaptube.premium.search.local.LocalSearchFragment$special$$inlined$activityViewModels$default$1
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
    }, new tu2() { // from class: com.snaptube.premium.search.local.LocalSearchFragment$special$$inlined$activityViewModels$default$2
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
    public final ServiceConnection n = new d();

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements n.b {
        public final lc3 a;
        public final boolean b;

        public b(lc3 lc3Var, boolean z) {
            cr3.f(lc3Var, "mediaDB");
            this.a = lc3Var;
            this.b = z;
        }

        @Override // androidx.lifecycle.n.b
        public /* synthetic */ gt8 create(Class cls, x71 x71Var) {
            return jt8.b(this, cls, x71Var);
        }

        @Override // androidx.lifecycle.n.b
        public gt8 create(Class cls) {
            cr3.f(cls, "modelClass");
            return new LocalSearchViewModel(this.a, this.b);
        }
    }

    /* loaded from: classes4.dex */
    public static final class c extends rb7 {
        public final /* synthetic */ IMediaFile a;
        public final /* synthetic */ LocalSearchFragment b;
        public final /* synthetic */ ry6.d c;

        public c(IMediaFile iMediaFile, LocalSearchFragment localSearchFragment, ry6.d dVar) {
            this.a = iMediaFile;
            this.b = localSearchFragment;
            this.c = dVar;
        }

        @Override // o.rb7
        /* renamed from: d */
        public void c(String str) {
            if (str == null) {
                return;
            }
            if (this.a.getMediaType() == 2) {
                this.b.l.put(str, this.c);
            }
            if (this.b.h3()) {
                if (this.c.getItemType() == 3) {
                    com.snaptube.premium.action.e.l(this.b.getContext(), "snaptube.builtin.player", this.a.z(), str, true, OpenMediaFileAction.From.VAULT_SEARCH);
                    return;
                } else {
                    com.snaptube.premium.action.e.l(this.b.getContext(), "snaptube.builtin.player", this.a.z(), str, false, OpenMediaFileAction.From.VAULT_SEARCH);
                    return;
                }
            }
            OpenMediaFileAction.b(str, "", OpenMediaFileAction.From.MYFILES_SEARCH).execute();
        }
    }

    /* loaded from: classes4.dex */
    public static final class d implements ServiceConnection {
        public d() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            yb3 j0;
            if ((iBinder instanceof PlayerService.b) && (j0 = LocalSearchFragment.this.f3().j0()) != null) {
                j0.onServiceConnected(componentName, iBinder);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            yb3 j0 = LocalSearchFragment.this.f3().j0();
            if (j0 != null) {
                j0.onServiceDisconnected(componentName);
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class e implements rd5, uv2 {
        public final /* synthetic */ vu2 a;

        public e(vu2 vu2Var) {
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

    public static final void Y2(ActionBarSearchNewView actionBarSearchNewView, View view) {
        cr3.f(actionBarSearchNewView, "$actionBarView");
        com.snaptube.premium.search.c.a.c();
        actionBarSearchNewView.m();
    }

    private final void Z2() {
        String string;
        final ActionBarSearchNewView actionBarSearchNewView = c3().c;
        actionBarSearchNewView.setupLeftButton(R.drawable.ic_left, new View.OnClickListener() { // from class: o.q64
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LocalSearchFragment.a3(LocalSearchFragment.this, view);
            }
        }, R.color.content_main);
        cr3.e(actionBarSearchNewView, "this");
        X2(actionBarSearchNewView);
        actionBarSearchNewView.r();
        if (h3()) {
            string = getString(R.string.vault_search);
        } else {
            string = getString(R.string.myfiles_search);
        }
        cr3.e(string, "if (secret) {\n        ge…g.myfiles_search)\n      }");
        actionBarSearchNewView.setEditTextHint(string);
        actionBarSearchNewView.setTextChangeListener(new ActionBarSearchView.g() { // from class: o.r64
            @Override // com.snaptube.premium.search.ActionBarSearchView.g
            public final void a(String str, SearchConst$SearchFrom searchConst$SearchFrom) {
                LocalSearchFragment.this.o3(str, searchConst$SearchFrom);
            }
        });
        actionBarSearchNewView.getSearchTextView().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: o.s64
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                boolean b3;
                b3 = LocalSearchFragment.b3(ActionBarSearchNewView.this, textView, i, keyEvent);
                return b3;
            }
        });
    }

    public static final void a3(LocalSearchFragment localSearchFragment, View view) {
        cr3.f(localSearchFragment, "this$0");
        localSearchFragment.onBackPressed();
    }

    public static final boolean b3(ActionBarSearchNewView actionBarSearchNewView, TextView textView, int i, KeyEvent keyEvent) {
        cr3.f(actionBarSearchNewView, "$this_apply");
        if (i == 3) {
            xm3.c(actionBarSearchNewView.getSearchTextView());
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LocalPlaybackViewModel f3() {
        return (LocalPlaybackViewModel) this.m.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j3() {
        g87 m0 = f3().m0();
        j24 viewLifecycleOwner = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner, "viewLifecycleOwner");
        FlowKt.c(m0, viewLifecycleOwner, null, new vu2() { // from class: com.snaptube.premium.search.local.LocalSearchFragment$initPlayingState$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((PlaybackStateCompat) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull PlaybackStateCompat playbackStateCompat) {
                LocalSearchAdapter g3;
                LocalSearchAdapter g32;
                cr3.f(playbackStateCompat, RemoteConfigConstants$ResponseFieldKey.STATE);
                g3 = LocalSearchFragment.this.g3();
                g3.v();
                String e0 = LocalSearchFragment.this.f3().e0();
                if (e0 != null) {
                    g32 = LocalSearchFragment.this.g3();
                    g32.B(e0, playbackStateCompat.getState());
                }
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o3(String str, SearchConst$SearchFrom searchConst$SearchFrom) {
        ProductionEnv.debugLog("LocalSearchFragment", str + ", " + searchConst$SearchFrom);
        i3().u0(str);
    }

    public static final void s3(LocalSearchFragment localSearchFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        cr3.f(localSearchFragment, "this$0");
        cr3.f(baseQuickAdapter, PubnativeInsightCrashModel.ERROR_ADAPTER);
        cr3.f(view, "<anonymous parameter 1>");
        Object item = baseQuickAdapter.getItem(i);
        if (item instanceof ry6.d) {
            ry6.d dVar = (ry6.d) item;
            if (dVar.getItemType() == 5) {
                localSearchFragment.l3(dVar);
            } else {
                localSearchFragment.m3(dVar);
            }
        }
    }

    public final void X2(final ActionBarSearchNewView actionBarSearchNewView) {
        View inflate = LayoutInflater.from(actionBarSearchNewView.getContext()).inflate(R.layout.actionbar_search_action_item_layout, (ViewGroup) actionBarSearchNewView, false);
        cr3.d(inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) inflate;
        ImageView imageView = (ImageView) viewGroup.findViewById(R.id.menu_icon);
        cr3.e(imageView, "icon");
        ik3.b(imageView, R.drawable.ic_search, R.color.content_main);
        viewGroup.setOnClickListener(new View.OnClickListener() { // from class: o.t64
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LocalSearchFragment.Y2(ActionBarSearchNewView.this, view);
            }
        });
        actionBarSearchNewView.p(viewGroup);
    }

    public final ir2 c3() {
        return (ir2) this.k.getValue();
    }

    public final ap4 d3() {
        return (ap4) this.j.getValue();
    }

    public final lc3 e3() {
        lc3 lc3Var = this.g;
        if (lc3Var != null) {
            return lc3Var;
        }
        cr3.w("mediaDb");
        return null;
    }

    public final LocalSearchAdapter g3() {
        return (LocalSearchAdapter) this.i.getValue();
    }

    public final boolean h3() {
        return ((Boolean) this.f.a(this, p[0])).booleanValue();
    }

    public final LocalSearchViewModel i3() {
        LocalSearchViewModel localSearchViewModel = this.h;
        if (localSearchViewModel != null) {
            return localSearchViewModel;
        }
        cr3.w("viewModel");
        return null;
    }

    public final boolean k3() {
        if (!(getActivity() instanceof LocalSearchActivity) && !(getActivity() instanceof VaultLocalSearchActivity)) {
            return false;
        }
        return true;
    }

    public final void l3(ry6.d dVar) {
        TaskInfo i = dVar.i();
        if (i != null) {
            new jo3(i).execute();
        }
    }

    public final void m3(ry6.d dVar) {
        IMediaFile g = dVar.g();
        if (g != null) {
            e3().Y(g.z()).x0(pu6.d()).W(yh.c()).v0(new c(g, this, dVar));
        }
        TaskInfo i = dVar.i();
        if (i != null) {
            OpenMediaFileAction.a(i.i(), i.r.name(), OpenMediaFileAction.From.MYFILES_SEARCH).execute();
        }
    }

    public final void n3(final ry6.d dVar) {
        Context context;
        Context context2;
        if (dVar.getItemType() == 5) {
            TaskInfo i = dVar.i();
            if (i != null) {
                TaskInfoDBUtils.h(i.a);
                return;
            }
            return;
        }
        IMediaFile g = dVar.g();
        if (g != null && (context2 = getContext()) != null) {
            ap4 d3 = d3();
            cr3.e(context2, "ctx");
            d3.e(context2, g, "local_search", new DownloadItemActionDialog.b() { // from class: o.o64
            });
        }
        TaskInfo i2 = dVar.i();
        if (i2 != null && (context = getContext()) != null) {
            ap4 d32 = d3();
            cr3.e(context, "ctx");
            d32.g(context, i2, new DownloadItemActionDialog.b() { // from class: o.o64
            });
        }
    }

    @Override // o.ef5
    public boolean onBackPressed() {
        if (k3()) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return true;
            }
            return true;
        }
        xm3.c(c3().c.getSearchTextView());
        return fr2.a(this).O();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        lc3 j = ((com.snaptube.premium.app.a) fb1.a(GlobalConfig.getAppContext())).j();
        cr3.e(j, "get<AppComponent>(Global…etAppContext()).mediaDB()");
        p3(j);
        q3((LocalSearchViewModel) new n(this, new b(e3(), h3())).a(LocalSearchViewModel.class));
        LocalPlaybackViewModel f3 = f3();
        FragmentActivity requireActivity = requireActivity();
        cr3.e(requireActivity, "requireActivity()");
        f3.V(new LocalPlayController(requireActivity));
        requireActivity().bindService(new Intent(requireActivity(), PlayerService.class), this.n, 1);
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        u3();
        return c3().b();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        requireActivity().unbindService(this.n);
        super.onDestroy();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        t3();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Z2();
        r3();
        i3().g0().i(getViewLifecycleOwner(), new e(new vu2() { // from class: com.snaptube.premium.search.local.LocalSearchFragment$onViewCreated$1

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
            @DebugMetadata(c = "com.snaptube.premium.search.local.LocalSearchFragment$onViewCreated$1$1", f = "LocalSearchFragment.kt", i = {}, l = {114}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.snaptube.premium.search.local.LocalSearchFragment$onViewCreated$1$1  reason: invalid class name */
            /* loaded from: classes4.dex */
            public static final class AnonymousClass1 extends SuspendLambda implements jv2 {
                int label;
                final /* synthetic */ LocalSearchFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(LocalSearchFragment localSearchFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = localSearchFragment;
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
                            c.b(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        c.b(obj);
                        this.label = 1;
                        if (yi1.a(50L, this) == f) {
                            return f;
                        }
                    }
                    this.this$0.j3();
                    return dd8.a;
                }

                @Override // o.jv2
                @Nullable
                public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
                    return ((AnonymousClass1) create(c61Var, continuation)).invokeSuspend(dd8.a);
                }
            }

            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List) obj);
                return dd8.a;
            }

            public final void invoke(List<? extends ry6> list) {
                ir2 c3;
                LocalSearchAdapter g3;
                ProductionEnv.debugLog("LocalSearchFragment", "data load : " + list);
                c3 = LocalSearchFragment.this.c3();
                if (c3.b.isComputingLayout()) {
                    return;
                }
                g3 = LocalSearchFragment.this.g3();
                cr3.e(list, "it");
                g3.z(list);
                j24 viewLifecycleOwner = LocalSearchFragment.this.getViewLifecycleOwner();
                cr3.e(viewLifecycleOwner, "viewLifecycleOwner");
                k24.a(viewLifecycleOwner).f(new AnonymousClass1(LocalSearchFragment.this, null));
            }
        }));
        if (k3()) {
            c3().d.setVisibility(8);
            return;
        }
        View view2 = c3().d;
        cr3.e(view2, "binding.statusBarView");
        io7.m(view2, 0, 1, null);
    }

    public final void p3(lc3 lc3Var) {
        cr3.f(lc3Var, "<set-?>");
        this.g = lc3Var;
    }

    public final void q3(LocalSearchViewModel localSearchViewModel) {
        cr3.f(localSearchViewModel, "<set-?>");
        this.h = localSearchViewModel;
    }

    public final void r3() {
        c3().b.setLayoutManager(new LinearLayoutManager(getContext()));
        c3().b.setAdapter(g3());
        c3().b.setItemAnimator(null);
        g3().setOnItemClickListener(new OnItemClickListener() { // from class: o.p64
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                LocalSearchFragment.s3(LocalSearchFragment.this, baseQuickAdapter, view, i);
            }
        });
        g3().E(new vu2() { // from class: com.snaptube.premium.search.local.LocalSearchFragment$setupRecyclerView$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ry6.d) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull ry6.d dVar) {
                cr3.f(dVar, "it");
                LocalSearchFragment.this.n3(dVar);
            }
        });
    }

    public final void t3() {
        c3().c.requestFocus();
        xm3.e(c3().c.getSearchTextView());
    }

    public final void u3() {
        rx.c c2 = RxBus.d().c(1125, 2, 1257, 9);
        FragmentEvent fragmentEvent = FragmentEvent.DESTROY_VIEW;
        rx.c g = c2.g(B2(fragmentEvent));
        cr3.e(g, "getInstance().filter(\n  …gmentEvent.DESTROY_VIEW))");
        ObservableKt.i(g, new vu2() { // from class: com.snaptube.premium.search.local.LocalSearchFragment$subscribeUpdate$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                LocalSearchFragment.this.i3().t0();
            }
        });
        rx.c g2 = RxBus.d().c(1153, 1137).g(B2(fragmentEvent));
        cr3.e(g2, "getInstance().filter(\n  …gmentEvent.DESTROY_VIEW))");
        ObservableKt.i(g2, new vu2() { // from class: com.snaptube.premium.search.local.LocalSearchFragment$subscribeUpdate$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                String str;
                LocalSearchAdapter g3;
                LocalSearchAdapter g32;
                if (dVar == null) {
                    return;
                }
                int i = dVar.a;
                if (i == 1137) {
                    Object obj = dVar.d;
                    List list = obj instanceof List ? (List) obj : null;
                    if (list == null || (str = (String) CollectionsKt___CollectionsKt.a0(list)) == null) {
                        return;
                    }
                    g3 = LocalSearchFragment.this.g3();
                    g3.C(str);
                } else if (i != 1153) {
                } else {
                    Object obj2 = dVar.d;
                    String str2 = obj2 instanceof String ? (String) obj2 : null;
                    if (str2 != null) {
                        g32 = LocalSearchFragment.this.g3();
                        g32.C(str2);
                    }
                }
            }
        });
    }
}
