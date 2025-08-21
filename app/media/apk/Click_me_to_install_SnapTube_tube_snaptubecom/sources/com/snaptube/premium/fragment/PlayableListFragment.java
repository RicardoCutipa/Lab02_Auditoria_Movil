package com.snaptube.premium.fragment;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.n;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.premium.fragment.PlayableListFragment;
import com.snaptube.premium.fragment.youtube.AdCardInjectFragment;
import com.snaptube.premium.playback.feed.FeedPlaybackViewModel;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import o.cr3;
import o.d14;
import o.ic3;
import o.iu4;
import o.jo8;
import o.ph1;
import o.q18;
import o.rc3;
import o.rd5;
import o.ri0;
import o.t34;
import o.td3;
import o.ug3;
import o.x7;
import o.xe3;
import o.zt7;
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0003_`aB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u0006J\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0006J\u000f\u0010\u0018\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001cH\u0016¢\u0006\u0004\b!\u0010\u001fJ\u000f\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b#\u0010$J!\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u00020\f2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010.\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\u0017H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0017H\u0014¢\u0006\u0004\b0\u0010\u0019J\u001f\u00101\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\u0017H\u0004¢\u0006\u0004\b1\u00102J#\u00106\u001a\u000605R\u00020\u00002\u0006\u00104\u001a\u0002032\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0017H\u0016¢\u0006\u0004\b8\u0010\u0019J%\u0010:\u001a\u00020\u000e2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u00109\u001a\u00020\u000eH\u0004¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0017H\u0004¢\u0006\u0004\b<\u0010\u0019J\u000f\u0010=\u001a\u00020\fH\u0016¢\u0006\u0004\b=\u0010\u0006J\u0017\u0010@\u001a\u00020\f2\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\fH\u0016¢\u0006\u0004\bB\u0010\u0006J\u0017\u0010E\u001a\u00020\f2\u0006\u0010D\u001a\u00020CH\u0014¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\fH\u0004¢\u0006\u0004\bG\u0010\u0006R\u001a\u0010L\u001a\u00020\u00038\u0014X\u0094\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u0018\u0010O\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR,\u0010T\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070Q0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u001c\u0010Z\u001a\u0004\u0018\u00010U8BX\u0082\u0004¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u0018\u0010^\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]¨\u0006b"}, d2 = {"Lcom/snaptube/premium/fragment/PlayableListFragment;", "Lcom/snaptube/premium/fragment/youtube/AdCardInjectFragment;", "Lo/td3;", "Lo/xe3;", "Lo/ug3;", "<init>", "()V", "", "Lcom/wandoujia/em/common/protomodel/Card;", "cards", "B5", "(Ljava/util/List;)Ljava/util/List;", "Lo/dd8;", "A5", "", "position", "", "delayMillis", "y5", "(IJ)V", "D5", "(I)V", "P5", "", "K5", "()Z", "G5", "(ILjava/util/List;)Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "Lo/iu4;", "V3", "()Lo/iu4;", "Lcom/snaptube/exoplayer/impl/VideoDetailInfo;", "video", "Lrx/c;", "Ljava/lang/Void;", "j2", "(Lcom/snaptube/exoplayer/impl/VideoDetailInfo;)Lrx/c;", "u0", "(Lcom/snaptube/exoplayer/impl/VideoDetailInfo;)V", "useAnimation", "M1", "(IZ)Z", "C4", "O5", "(IZ)V", "Landroid/content/Context;", "context", "Lcom/snaptube/premium/fragment/PlayableListFragment$a;", "L5", "(Landroid/content/Context;I)Lcom/snaptube/premium/fragment/PlayableListFragment$a;", "x1", "beginPos", "C5", "(Ljava/util/List;I)I", "I5", "onDestroyView", "", "key", "X0", "(Ljava/lang/String;)V", "onResume", "Lo/t34;", "listInfo", "N5", "(Lo/t34;)V", "H5", "v0", "Lo/xe3;", "F5", "()Lo/xe3;", "preloadTrigger", "w0", "Ljava/lang/String;", "mListInfoKey", "Lo/rd5;", "Lkotlin/Pair;", "x0", "Lo/rd5;", "mRcmdVideoObserver", "Lcom/snaptube/premium/playback/feed/FeedPlaybackViewModel;", "y0", "Lcom/snaptube/premium/playback/feed/FeedPlaybackViewModel;", "E5", "()Lcom/snaptube/premium/playback/feed/FeedPlaybackViewModel;", "mPlaybackViewModel", "Ljava/lang/Runnable;", "z0", "Ljava/lang/Runnable;", "mFindViewHolderAndStartPlayRunnable", "a", "b", com.snaptube.player_guide.c.a, "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nPlayableListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayableListFragment.kt\ncom/snaptube/premium/fragment/PlayableListFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 String.kt\ncom/snaptube/ktx/text/StringKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 View.kt\ncom/snaptube/ktx/view/ViewKt\n*L\n1#1,347:1\n766#2:348\n857#2,2:349\n13#3,2:351\n1#4:353\n24#5:354\n*S KotlinDebug\n*F\n+ 1 PlayableListFragment.kt\ncom/snaptube/premium/fragment/PlayableListFragment\n*L\n87#1:348\n87#1:349,2\n201#1:351,2\n226#1:354\n*E\n"})
/* loaded from: classes4.dex */
public class PlayableListFragment extends AdCardInjectFragment implements td3, xe3, ug3 {
    public String w0;
    public final FeedPlaybackViewModel y0;
    public Runnable z0;
    public final xe3 v0 = ph1.a;
    public final rd5 x0 = new rd5() { // from class: o.gs5
        @Override // o.rd5
        public final void onChanged(Object obj) {
            PlayableListFragment.J5(PlayableListFragment.this, (Pair) obj);
        }
    };

    /* loaded from: classes4.dex */
    public class a extends m {
        public final int q;
        public final /* synthetic */ PlayableListFragment r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(PlayableListFragment playableListFragment, Context context, int i) {
            super(context);
            cr3.f(context, "context");
            this.r = playableListFragment;
            this.q = i;
        }

        @Override // androidx.recyclerview.widget.m, androidx.recyclerview.widget.RecyclerView.w
        public void o(View view, RecyclerView.x xVar, RecyclerView.w.a aVar) {
            cr3.f(view, "targetView");
            cr3.f(xVar, RemoteConfigConstants$ResponseFieldKey.STATE);
            cr3.f(aVar, "action");
            int t = t(view, z());
            int u = u(view, B());
            int w = w((int) Math.sqrt((t * t) + (u * u)));
            if (w > 0) {
                aVar.d(-t, -u, w, this.j);
            }
            this.r.y5(this.q, w);
        }
    }

    /* loaded from: classes4.dex */
    public final class b extends a {
        public final /* synthetic */ PlayableListFragment s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(PlayableListFragment playableListFragment, Context context, int i) {
            super(playableListFragment, context, i);
            cr3.f(context, "context");
            this.s = playableListFragment;
        }

        @Override // androidx.recyclerview.widget.m
        public int s(int i, int i2, int i3, int i4, int i5) {
            return (i3 + ((i4 - i3) / 2)) - (i + ((i2 - i) / 2));
        }

        @Override // androidx.recyclerview.widget.m
        public int x(int i) {
            return (int) (super.x(i) * 2.5d);
        }
    }

    /* loaded from: classes4.dex */
    public final class c extends a {
        public final /* synthetic */ PlayableListFragment s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(PlayableListFragment playableListFragment, Context context, int i) {
            super(playableListFragment, context, i);
            cr3.f(context, "context");
            this.s = playableListFragment;
        }

        @Override // androidx.recyclerview.widget.m
        public int s(int i, int i2, int i3, int i4, int i5) {
            return i3 - i;
        }

        @Override // androidx.recyclerview.widget.m
        public int w(int i) {
            return 300;
        }
    }

    /* loaded from: classes4.dex */
    public static final class d implements ViewTreeObserver.OnGlobalLayoutListener {
        public d() {
        }

        public static final void b(PlayableListFragment playableListFragment) {
            RecyclerView w3;
            cr3.f(playableListFragment, "this$0");
            RecyclerView w32 = playableListFragment.w3();
            if (w32 != null && w32.isAttachedToWindow()) {
                RecyclerView w33 = playableListFragment.w3();
                if ((w33 == null || !w33.isComputingLayout()) && (w3 = playableListFragment.w3()) != null) {
                    w3.invalidateItemDecorations();
                }
            }
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            RecyclerView w3;
            ViewTreeObserver viewTreeObserver;
            ViewTreeObserver viewTreeObserver2;
            if (FragmentKt.d(PlayableListFragment.this) && (w3 = PlayableListFragment.this.w3()) != null && (viewTreeObserver = w3.getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
                RecyclerView w32 = PlayableListFragment.this.w3();
                if (w32 != null && (viewTreeObserver2 = w32.getViewTreeObserver()) != null) {
                    viewTreeObserver2.removeOnGlobalLayoutListener(this);
                }
                Handler handler = q18.a;
                final PlayableListFragment playableListFragment = PlayableListFragment.this;
                handler.post(new Runnable() { // from class: o.hs5
                    @Override // java.lang.Runnable
                    public final void run() {
                        PlayableListFragment.d.b(PlayableListFragment.this);
                    }
                });
            }
        }
    }

    public static final void J5(PlayableListFragment playableListFragment, Pair pair) {
        List list;
        RecyclerView w3;
        cr3.f(playableListFragment, "this$0");
        cr3.f(pair, "it");
        iu4 iu4Var = playableListFragment.w;
        if (iu4Var != null) {
            list = iu4Var.t();
        } else {
            list = null;
        }
        if (list == null) {
            return;
        }
        int intValue = ((Number) pair.component1()).intValue();
        List list2 = (List) pair.component2();
        if (intValue >= 0 && intValue < playableListFragment.w.t().size() && (w3 = playableListFragment.w3()) != null && w3.getScrollState() == 0) {
            ProductionEnv.debugLog("feedlist", "insert card to adapter, position: " + intValue);
            List B5 = playableListFragment.B5(list2);
            if (!playableListFragment.G5(intValue, B5)) {
                playableListFragment.w.n(intValue, B5);
                if (playableListFragment.K5()) {
                    try {
                        RecyclerView w32 = playableListFragment.w3();
                        if (w32 != null) {
                            w32.scrollBy(0, 1);
                        }
                        RecyclerView w33 = playableListFragment.w3();
                        if (w33 != null) {
                            w33.scrollBy(0, -1);
                        }
                    } catch (Exception e) {
                        ProductionEnv.errorLog("feedlist", "fake scroll error", e);
                    }
                }
            }
        }
    }

    public static final void M5(PlayableListFragment playableListFragment) {
        cr3.f(playableListFragment, "this$0");
        if (playableListFragment.isResumed()) {
            playableListFragment.P5();
        }
    }

    public static final void z5(PlayableListFragment playableListFragment, int i) {
        cr3.f(playableListFragment, "this$0");
        playableListFragment.D5(i);
    }

    public final void A5() {
        RecyclerView.LayoutManager layoutManager;
        RecyclerView.a0 a0Var;
        RecyclerView w3 = w3();
        if (w3 != null) {
            layoutManager = w3.getLayoutManager();
        } else {
            layoutManager = null;
        }
        List<Integer> a2 = d14.a(layoutManager, 0.001f);
        if (a2 == null) {
            return;
        }
        for (Integer num : a2) {
            RecyclerView w32 = w3();
            if (w32 != null) {
                cr3.e(num, "position");
                a0Var = w32.findViewHolderForAdapterPosition(num.intValue());
            } else {
                a0Var = null;
            }
            if (a0Var instanceof rc3) {
                ((rc3) a0Var).j();
            }
        }
    }

    public final List B5(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Card card = (Card) obj;
            int F = ri0.F(card);
            Iterator it2 = this.w.t().iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (ri0.F((Card) it2.next()) == F) {
                        String E = ri0.E(card);
                        ProductionEnv.debugLog("feedlist", "recommend the same video and video url is " + E);
                        break;
                    }
                } else {
                    arrayList.add(obj);
                    break;
                }
            }
        }
        return arrayList;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public boolean C4() {
        return false;
    }

    public final int C5(List list, int i) {
        RecyclerView.a0 a0Var;
        cr3.f(list, "cards");
        int size = list.size();
        while (i < size) {
            String E = ri0.E((Card) list.get(i));
            if (E != null && E.length() != 0) {
                return i;
            }
            RecyclerView w3 = w3();
            if (w3 != null) {
                a0Var = w3.findViewHolderForAdapterPosition(i);
            } else {
                a0Var = null;
            }
            if ((a0Var instanceof x7) && ((x7) a0Var).D0((Card) list.get(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final void D5(int i) {
        RecyclerView.a0 a0Var;
        ic3 ic3Var = null;
        this.z0 = null;
        RecyclerView w3 = w3();
        if (w3 != null && ViewCompat.isAttachedToWindow(w3)) {
            RecyclerView w32 = w3();
            if (w32 != null) {
                a0Var = w32.findViewHolderForAdapterPosition(i);
            } else {
                a0Var = null;
            }
            if (a0Var instanceof ic3) {
                ic3Var = (ic3) a0Var;
            }
            if (ic3Var != null) {
                ic3Var.Y1(0);
            }
            ProductionEnv.debugLog("feedlist", "start play holder: " + a0Var);
        }
    }

    public final FeedPlaybackViewModel E5() {
        FeedPlaybackViewModel feedPlaybackViewModel = this.y0;
        if (feedPlaybackViewModel != null) {
            return feedPlaybackViewModel;
        }
        if (!x1()) {
            return null;
        }
        return (FeedPlaybackViewModel) new n(this).a(FeedPlaybackViewModel.class);
    }

    public xe3 F5() {
        return this.v0;
    }

    public boolean G5(int i, List list) {
        cr3.f(list, "cards");
        return false;
    }

    public final void H5() {
        ViewTreeObserver viewTreeObserver;
        RecyclerView w3 = w3();
        if (w3 != null && (viewTreeObserver = w3.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new d());
        }
    }

    public final boolean I5() {
        if (this.z0 != null) {
            return true;
        }
        return false;
    }

    public boolean K5() {
        return false;
    }

    public a L5(Context context, int i) {
        cr3.f(context, "context");
        return new b(this, context, i);
    }

    @Override // o.td3
    public boolean M1(int i, boolean z) {
        List list;
        int C5;
        iu4 iu4Var = this.w;
        if (iu4Var != null) {
            list = iu4Var.t();
        } else {
            list = null;
        }
        if (list == null || i < 0 || i >= this.w.getItemCount() || (C5 = C5(list, i + 1)) == -1) {
            return false;
        }
        RxBus.d().f(1063);
        O5(C5, z);
        return true;
    }

    public void N5(t34 t34Var) {
        cr3.f(t34Var, "listInfo");
    }

    public final void O5(int i, boolean z) {
        RecyclerView.LayoutManager layoutManager;
        RecyclerView.LayoutManager layoutManager2;
        A5();
        if (z) {
            Context context = getContext();
            if (context == null) {
                return;
            }
            a L5 = L5(context, i);
            L5.p(i);
            RecyclerView w3 = w3();
            if (w3 != null && (layoutManager2 = w3.getLayoutManager()) != null) {
                layoutManager2.startSmoothScroll(L5);
                return;
            }
            return;
        }
        RecyclerView w32 = w3();
        LinearLayoutManager linearLayoutManager = null;
        if (w32 != null) {
            layoutManager = w32.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        }
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPositionWithOffset(i, 0);
            y5(i, 0L);
        }
    }

    public final void P5() {
        zt7 zt7Var;
        t34 b2;
        RecyclerView w3;
        String str = this.w0;
        if (str == null || (b2 = (zt7Var = zt7.a).b(str)) == null) {
            return;
        }
        N5(b2);
        RecyclerView w32 = w3();
        if (w32 != null && w32.isComputingLayout() && (w3 = w3()) != null) {
            w3.stopScroll();
        }
        zt7Var.f(this, b2, true);
        H5();
        zt7Var.e(str);
        t5(o3());
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public iu4 V3() {
        return new jo8(this);
    }

    @Override // o.ug3
    public void X0(String str) {
        cr3.f(str, "key");
        this.w0 = str;
    }

    @Override // o.xe3
    public rx.c j2(VideoDetailInfo videoDetailInfo) {
        return F5().j2(videoDetailInfo);
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        LiveData C;
        super.onCreate(bundle);
        FeedPlaybackViewModel E5 = E5();
        if (E5 != null && (C = E5.C()) != null) {
            C.i(this, this.x0);
        }
        if (bundle != null) {
            this.w0 = bundle.getString("key.sync_list.provider");
        }
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Runnable runnable = this.z0;
        if (runnable != null) {
            q18.a.removeCallbacks(runnable);
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        q18.a.post(new Runnable() { // from class: o.es5
            @Override // java.lang.Runnable
            public final void run() {
                PlayableListFragment.M5(PlayableListFragment.this);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        cr3.f(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putString("key.sync_list.provider", this.w0);
    }

    @Override // o.xe3
    public void u0(VideoDetailInfo videoDetailInfo) {
        F5().u0(videoDetailInfo);
    }

    @Override // o.td3
    public boolean x1() {
        boolean z;
        Iterator<String> it2 = GlobalConfig.getInsertableNextPaths().iterator();
        while (true) {
            z = false;
            if (!it2.hasNext()) {
                break;
            }
            String next = it2.next();
            String str = this.S;
            if (str != null) {
                cr3.e(next, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
                z = true;
                if (StringsKt__StringsKt.R(str, next, false, 2, null)) {
                    break;
                }
            }
        }
        return z;
    }

    public final void y5(final int i, long j) {
        Runnable runnable = this.z0;
        if (runnable != null) {
            q18.a.removeCallbacks(runnable);
        }
        Runnable runnable2 = new Runnable() { // from class: o.fs5
            @Override // java.lang.Runnable
            public final void run() {
                PlayableListFragment.z5(PlayableListFragment.this, i);
            }
        };
        this.z0 = runnable2;
        q18.a.postDelayed(runnable2, j);
    }
}
