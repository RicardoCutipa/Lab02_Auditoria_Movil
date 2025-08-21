package com.snaptube.premium.comment;

import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.mixed_list.fragment.NetworkMixedListFragment;
import com.snaptube.mixed_list.imageload.ImageLoaderWrapper;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.YtbPlaylistFragment;
import com.snaptube.premium.activity.YtbVideoDetailsFragment;
import com.snaptube.premium.comment.CommentDealController;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import o.d14;
import o.ig1;
import o.ih3;
import o.j24;
import o.jg1;
import o.nf1;
import o.qr7;
import o.ru0;
import o.t69;
import o.tv0;
import o.uv0;
import o.vm8;
import o.vv7;
import o.w3;
import o.xv0;
import o.zr7;
@Metadata(d1 = {"\u0000o\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\b\u0006*\u0001J\u0018\u0000 N2\u00020\u0001:\u0001+B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\fJ\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\n¢\u0006\u0004\b \u0010\fJ\u0017\u0010#\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b%\u0010$J\u0017\u0010&\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b&\u0010$J\u0017\u0010'\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b'\u0010$J\u0015\u0010(\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b(\u0010\u001fJ\r\u0010)\u001a\u00020\n¢\u0006\u0004\b)\u0010\fJ\r\u0010*\u001a\u00020\n¢\u0006\u0004\b*\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001a\u00109\u001a\b\u0012\u0004\u0012\u000206058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010@\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010G\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010I\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010\u0018R\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010L¨\u0006O"}, d2 = {"Lcom/snaptube/premium/comment/CommentDealController;", "Lo/jg1;", "Lcom/snaptube/mixed_list/fragment/NetworkMixedListFragment;", "fragment", "Lo/ih3;", "userManager", "Lcom/snaptube/premium/youtube/comment/a;", "recommendCardsViewModel", "<init>", "(Lcom/snaptube/mixed_list/fragment/NetworkMixedListFragment;Lo/ih3;Lcom/snaptube/premium/youtube/comment/a;)V", "Lo/dd8;", "f0", "()V", "", "s", "()Z", "e0", "T", "", "t", "()I", "Landroid/content/Intent;", o.a, "()Landroid/content/Intent;", "Z", "inputMode", "X", "(I)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, SnapAdConstants.KEY_Y, "(Landroid/view/View;)V", CampaignEx.JSON_KEY_AD_R, "Lo/j24;", "owner", "u", "(Lo/j24;)V", "M", "F", "onDestroy", "N", "V", "W", "a", "Lcom/snaptube/mixed_list/fragment/NetworkMixedListFragment;", "getFragment", "()Lcom/snaptube/mixed_list/fragment/NetworkMixedListFragment;", "b", "Lo/ih3;", "getUserManager", "()Lo/ih3;", c.a, "Lcom/snaptube/premium/youtube/comment/a;", "", "Lcom/wandoujia/em/common/protomodel/Card;", "d", "Ljava/util/List;", "comments", "Lo/uv0;", "e", "Lo/uv0;", "commentEventViewModel", f.c, "Landroid/view/View;", "bottomInputView", "Lo/qr7;", "g", "Lo/qr7;", "notifyCommentSubscription", h.a, "I", "sortType", "i", "isLastCommentVisible", "com/snaptube/premium/comment/CommentDealController$b", "j", "Lcom/snaptube/premium/comment/CommentDealController$b;", "recyclerViewScrollListener", CampaignEx.JSON_KEY_AD_K, "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class CommentDealController implements jg1 {
    public static final a k = new a(null);
    public final NetworkMixedListFragment a;
    public final ih3 b;
    public final com.snaptube.premium.youtube.comment.a c;
    public final List d;
    public uv0 e;
    public View f;
    public qr7 g;
    public int h;
    public boolean i;
    public final b j;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends RecyclerView.q {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            cr3.f(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i);
            if (i == 0) {
                if (CommentDealController.this.s()) {
                    CommentDealController.this.f0();
                } else {
                    CommentDealController.this.r();
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            cr3.f(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i, i2);
            if (!CommentDealController.this.T()) {
                CommentDealController.this.i = false;
            }
            if (CommentDealController.this.e0()) {
                xv0.h();
                CommentDealController.this.i = true;
            }
        }
    }

    public CommentDealController(NetworkMixedListFragment networkMixedListFragment, ih3 ih3Var, com.snaptube.premium.youtube.comment.a aVar) {
        cr3.f(networkMixedListFragment, "fragment");
        cr3.f(ih3Var, "userManager");
        this.a = networkMixedListFragment;
        this.b = ih3Var;
        this.c = aVar;
        this.d = new ArrayList();
        this.j = new b();
    }

    public static final void C(CommentDealController commentDealController, View view) {
        cr3.f(commentDealController, "this$0");
        if (!ru0.c(commentDealController.d)) {
            xv0.a();
            uv0 uv0Var = commentDealController.e;
            if (uv0Var != null) {
                uv0Var.y(new tv0((Card) commentDealController.d.get(0), commentDealController.o()));
            }
        }
    }

    public static final void S(CommentDealController commentDealController) {
        cr3.f(commentDealController, "this$0");
        commentDealController.X(32);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean T() {
        RecyclerView.LayoutManager layoutManager;
        if (this.a.w3() == null) {
            return false;
        }
        RecyclerView w3 = this.a.w3();
        RecyclerView.LayoutManager layoutManager2 = null;
        if (w3 != null) {
            layoutManager = w3.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (layoutManager == null) {
            return false;
        }
        int t = t();
        RecyclerView w32 = this.a.w3();
        if (w32 != null) {
            layoutManager2 = w32.getLayoutManager();
        }
        if (t > d14.d(layoutManager2)) {
            return false;
        }
        return true;
    }

    private final void X(int i) {
        Window window;
        FragmentActivity activity;
        Window window2;
        if (this.a.getActivity() != null) {
            FragmentActivity activity2 = this.a.getActivity();
            if (activity2 != null) {
                window = activity2.getWindow();
            } else {
                window = null;
            }
            if (window != null && (activity = this.a.getActivity()) != null && (window2 = activity.getWindow()) != null) {
                window2.setSoftInputMode(i);
            }
        }
    }

    private final void Z() {
        zr7.a(this.g);
        this.g = RxBus.d().c(1074).g(RxBus.f).s0(new w3() { // from class: o.rv0
            @Override // o.w3
            public final void call(Object obj) {
                CommentDealController.b0(CommentDealController.this, (RxBus.d) obj);
            }
        }, new w3() { // from class: o.sv0
            @Override // o.w3
            public final void call(Object obj) {
                CommentDealController.d0((Throwable) obj);
            }
        });
    }

    public static final void b0(CommentDealController commentDealController, RxBus.d dVar) {
        LiveData liveData;
        cr3.f(commentDealController, "this$0");
        if (dVar != null) {
            Object obj = dVar.d;
            if ((obj instanceof Card) && dVar.b == 1 && dVar.a == 1074) {
                cr3.d(obj, "null cannot be cast to non-null type com.wandoujia.em.common.protomodel.Card");
                Card card = (Card) obj;
                if (commentDealController.h == 0) {
                    if (!TextUtils.isEmpty(commentDealController.a.U4())) {
                        return;
                    }
                    List t = commentDealController.a.o3().t();
                    if (ru0.c(t)) {
                        return;
                    }
                    Integer num = ((Card) t.get(t.size() - 1)).cardId;
                    if (num != null && num.intValue() == 1198) {
                        commentDealController.a.o3().k(t.size() - 1, card);
                    } else {
                        commentDealController.a.o3().l(card);
                    }
                    commentDealController.d.add(card);
                } else if (!ru0.c(commentDealController.d)) {
                    com.snaptube.premium.youtube.comment.a aVar = commentDealController.c;
                    if (aVar != null) {
                        liveData = aVar.W();
                    } else {
                        liveData = null;
                    }
                    if (liveData != null) {
                        commentDealController.d.add(1, card);
                        NetworkMixedListFragment networkMixedListFragment = commentDealController.a;
                        if (networkMixedListFragment instanceof YtbPlaylistFragment) {
                            ((YtbPlaylistFragment) networkMixedListFragment).m6();
                        } else if (networkMixedListFragment instanceof YtbVideoDetailsFragment) {
                            ((YtbVideoDetailsFragment) networkMixedListFragment).P5();
                        }
                    }
                }
            }
        }
    }

    public static final void d0(Throwable th) {
        ProductionEnv.throwExceptForDebugging(new IllegalStateException(th));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean e0() {
        if (vv7.U(this.a.getActivity()) && !this.a.isDetached() && !this.a.isStateSaved() && (!this.d.isEmpty()) && T() && !this.i) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f0() {
        View view = this.f;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    private final Intent o() {
        Intent intent = new Intent("phoenix.intent.action.comment.show_input");
        intent.putExtra("intent_type", 1);
        intent.putExtra("intent_show_name", false);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean s() {
        if (vv7.U(this.a.getActivity()) && !this.a.isDetached() && !this.a.isStateSaved() && this.b.d() && (!this.d.isEmpty()) && T() && !vm8.e(this.d)) {
            return true;
        }
        return false;
    }

    private final int t() {
        return (this.a.o3().getItemCount() - this.d.size()) - 1;
    }

    private final void y(View view) {
        View findViewById = view.findViewById(R.id.layout_bottom_input);
        this.f = findViewById;
        if (findViewById != null) {
            findViewById.setBackgroundResource(R.color.background_block_normal_color);
        }
        V();
        View view2 = this.f;
        if (view2 != null) {
            view2.setOnClickListener(new View.OnClickListener() { // from class: o.qv0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    CommentDealController.C(CommentDealController.this, view3);
                }
            });
        }
    }

    @Override // o.jg1
    public void F(j24 j24Var) {
        cr3.f(j24Var, "owner");
        r();
    }

    @Override // o.jg1
    public void M(j24 j24Var) {
        cr3.f(j24Var, "owner");
        if (s()) {
            f0();
        }
    }

    public final void N(View view) {
        RecyclerView w3;
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        View view2 = this.a.getView();
        if (view2 != null) {
            view2.postDelayed(new Runnable() { // from class: o.pv0
                @Override // java.lang.Runnable
                public final void run() {
                    CommentDealController.S(CommentDealController.this);
                }
            }, 500L);
        }
        y(view);
        if (this.a.w3() != null && (w3 = this.a.w3()) != null) {
            w3.addOnScrollListener(this.j);
        }
        Z();
    }

    public final void V() {
        ImageView imageView;
        View view = this.f;
        if (view != null) {
            imageView = (ImageView) view.findViewById(R.id.source_icon);
        } else {
            imageView = null;
        }
        t69 f = this.b.f();
        if (f == null) {
            return;
        }
        String d = f.d();
        if (d == null) {
            d = "";
        }
        ImageLoaderWrapper.c().a(this.f).o(d).j(R.drawable.icon_default_avatar).f(R.drawable.icon_default_avatar).d(true).g(imageView);
    }

    public final void W() {
        X(48);
        this.f = null;
    }

    @Override // o.jg1
    public void onDestroy(j24 j24Var) {
        cr3.f(j24Var, "owner");
        zr7.a(this.g);
        RecyclerView w3 = this.a.w3();
        if (w3 != null) {
            w3.removeOnScrollListener(this.j);
        }
    }

    @Override // o.jg1
    public /* synthetic */ void onStart(j24 j24Var) {
        ig1.e(this, j24Var);
    }

    @Override // o.jg1
    public /* synthetic */ void onStop(j24 j24Var) {
        ig1.f(this, j24Var);
    }

    public final void r() {
        View view = this.f;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // o.jg1
    public void u(j24 j24Var) {
        cr3.f(j24Var, "owner");
        this.e = uv0.c.a(this.a);
    }
}
