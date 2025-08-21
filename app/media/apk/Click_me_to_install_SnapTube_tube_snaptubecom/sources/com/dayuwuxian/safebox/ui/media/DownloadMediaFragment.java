package com.dayuwuxian.safebox.ui.media;

import android.content.Context;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.dayuwuxian.safebox.R$layout;
import com.dayuwuxian.safebox.bean.MediaFile;
import com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment;
import com.dayuwuxian.safebox.ui.media.DownloadMediaFragment;
import com.dayuwuxian.safebox.ui.media.DownloadMediaListFragment;
import com.google.android.material.tabs.TabLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.wandoujia.base.R$string;
import com.wandoujia.base.utils.RxBus;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.cr3;
import o.dd8;
import o.fk8;
import o.lq6;
import o.nf1;
import o.qr7;
import o.sq2;
import o.u70;
import o.vu0;
import o.vu2;
import o.w3;
import o.x94;
import o.yh;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rx.c;
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 +2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0003R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/dayuwuxian/safebox/ui/media/DownloadMediaFragment;", "Lcom/dayuwuxian/safebox/ui/base/BaseSafeBoxFragment;", "<init>", "()V", "", "H2", "()I", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "inflater", "onCreateOptionsMenu", "(Landroid/view/Menu;Landroid/view/MenuInflater;)V", "N2", "onDestroy", "Lo/u70;", CampaignEx.JSON_KEY_AD_K, "Lo/u70;", PubnativeInsightCrashModel.ERROR_ADAPTER, "l", "I", "videoSelectedCount", "m", "audioSelectedCount", "Lo/qr7;", "n", "Lo/qr7;", "subscription", "", o.a, "J", "lastClickTime", "Lo/sq2;", TtmlNode.TAG_P, "Lo/sq2;", "viewBinding", "q", "a", "safebox_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nDownloadMediaFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadMediaFragment.kt\ncom/dayuwuxian/safebox/ui/media/DownloadMediaFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,128:1\n1855#2:129\n1856#2:131\n1#3:130\n*S KotlinDebug\n*F\n+ 1 DownloadMediaFragment.kt\ncom/dayuwuxian/safebox/ui/media/DownloadMediaFragment\n*L\n81#1:129\n81#1:131\n*E\n"})
/* loaded from: classes2.dex */
public final class DownloadMediaFragment extends BaseSafeBoxFragment {
    public static final a q = new a(null);
    public u70 k;
    public int l;
    public int m;
    public qr7 n;

    /* renamed from: o  reason: collision with root package name */
    public long f115o;
    public sq2 p;

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final void c3(DownloadMediaFragment downloadMediaFragment, View view) {
        cr3.f(downloadMediaFragment, "this$0");
        if (System.currentTimeMillis() - downloadMediaFragment.f115o > 500) {
            downloadMediaFragment.f115o = System.currentTimeMillis();
            lq6.c("download_lock");
            ArrayList<MediaFile> arrayList = new ArrayList();
            u70 u70Var = null;
            if (downloadMediaFragment.l != 0) {
                u70 u70Var2 = downloadMediaFragment.k;
                if (u70Var2 == null) {
                    cr3.w(PubnativeInsightCrashModel.ERROR_ADAPTER);
                    u70Var2 = null;
                }
                List b = u70Var2.b();
                if (b != null && !b.isEmpty()) {
                    u70 u70Var3 = downloadMediaFragment.k;
                    if (u70Var3 == null) {
                        cr3.w(PubnativeInsightCrashModel.ERROR_ADAPTER);
                        u70Var3 = null;
                    }
                    if (u70Var3.getItem(0) instanceof DownloadMediaListFragment) {
                        u70 u70Var4 = downloadMediaFragment.k;
                        if (u70Var4 == null) {
                            cr3.w(PubnativeInsightCrashModel.ERROR_ADAPTER);
                            u70Var4 = null;
                        }
                        Fragment item = u70Var4.getItem(0);
                        cr3.d(item, "null cannot be cast to non-null type com.dayuwuxian.safebox.ui.media.DownloadMediaListFragment");
                        arrayList.addAll(((DownloadMediaListFragment) item).m3().v());
                    }
                }
            }
            if (downloadMediaFragment.m != 0) {
                u70 u70Var5 = downloadMediaFragment.k;
                if (u70Var5 == null) {
                    cr3.w(PubnativeInsightCrashModel.ERROR_ADAPTER);
                    u70Var5 = null;
                }
                List b2 = u70Var5.b();
                if (b2 != null && !b2.isEmpty()) {
                    u70 u70Var6 = downloadMediaFragment.k;
                    if (u70Var6 == null) {
                        cr3.w(PubnativeInsightCrashModel.ERROR_ADAPTER);
                        u70Var6 = null;
                    }
                    if (u70Var6.getItem(1) instanceof DownloadMediaListFragment) {
                        u70 u70Var7 = downloadMediaFragment.k;
                        if (u70Var7 == null) {
                            cr3.w(PubnativeInsightCrashModel.ERROR_ADAPTER);
                        } else {
                            u70Var = u70Var7;
                        }
                        Fragment item2 = u70Var.getItem(1);
                        cr3.d(item2, "null cannot be cast to non-null type com.dayuwuxian.safebox.ui.media.DownloadMediaListFragment");
                        arrayList.addAll(((DownloadMediaListFragment) item2).m3().v());
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (MediaFile mediaFile : arrayList) {
                String h = mediaFile.h();
                if (h != null) {
                    arrayList2.add(h);
                }
            }
            x94.a.a(arrayList);
            fk8 M2 = downloadMediaFragment.M2();
            if (M2 != null) {
                Context context = view.getContext();
                cr3.e(context, "it.context");
                M2.o(context, true, arrayList2);
            }
        }
    }

    public static final void d3(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void e3(DownloadMediaFragment downloadMediaFragment, Throwable th) {
        cr3.f(downloadMediaFragment, "this$0");
        FragmentActivity activity = downloadMediaFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment
    public int H2() {
        return R$layout.fragment_download_media;
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment
    public void N2() {
        int i;
        String string = getString(R$string.feedback_select_hint);
        cr3.e(string, "getString(com.wandoujia.…ing.feedback_select_hint)");
        X2(string);
        ArrayList arrayList = new ArrayList();
        DownloadMediaListFragment.a aVar = DownloadMediaListFragment.r;
        int i2 = 1;
        arrayList.add(aVar.a(1));
        arrayList.add(aVar.a(2));
        sq2 sq2Var = this.p;
        sq2 sq2Var2 = null;
        if (sq2Var == null) {
            cr3.w("viewBinding");
            sq2Var = null;
        }
        sq2Var.g.setOnClickListener(new View.OnClickListener() { // from class: o.jr1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DownloadMediaFragment.c3(DownloadMediaFragment.this, view);
            }
        });
        c W = RxBus.d().c(1135).W(yh.c());
        final vu2 vu2Var = new vu2() { // from class: com.dayuwuxian.safebox.ui.media.DownloadMediaFragment$initAfterViewCreated$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                FragmentActivity activity = DownloadMediaFragment.this.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        };
        this.n = W.s0(new w3() { // from class: o.kr1
            @Override // o.w3
            public final void call(Object obj) {
                DownloadMediaFragment.d3(vu2.this, obj);
            }
        }, new w3() { // from class: o.lr1
            @Override // o.w3
            public final void call(Object obj) {
                DownloadMediaFragment.e3(DownloadMediaFragment.this, (Throwable) obj);
            }
        });
        u70 u70Var = new u70(getChildFragmentManager());
        this.k = u70Var;
        u70Var.c(vu0.m(getString(R$string.video), getString(R$string.audio)), arrayList);
        sq2 sq2Var3 = this.p;
        if (sq2Var3 == null) {
            cr3.w("viewBinding");
            sq2Var3 = null;
        }
        TabLayout tabLayout = sq2Var3.f;
        sq2 sq2Var4 = this.p;
        if (sq2Var4 == null) {
            cr3.w("viewBinding");
            sq2Var4 = null;
        }
        tabLayout.setupWithViewPager(sq2Var4.d);
        sq2 sq2Var5 = this.p;
        if (sq2Var5 == null) {
            cr3.w("viewBinding");
            sq2Var5 = null;
        }
        ViewPager viewPager = sq2Var5.d;
        u70 u70Var2 = this.k;
        if (u70Var2 == null) {
            cr3.w(PubnativeInsightCrashModel.ERROR_ADAPTER);
            u70Var2 = null;
        }
        viewPager.setAdapter(u70Var2);
        sq2 sq2Var6 = this.p;
        if (sq2Var6 == null) {
            cr3.w("viewBinding");
        } else {
            sq2Var2 = sq2Var6;
        }
        ViewPager viewPager2 = sq2Var2.d;
        Bundle arguments = getArguments();
        if (arguments != null) {
            i = arguments.getInt("type");
        } else {
            i = 1;
        }
        if (i == 1) {
            i2 = 0;
        }
        viewPager2.setCurrentItem(i2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        cr3.f(menu, "menu");
        cr3.f(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        menu.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        qr7 qr7Var = this.n;
        if (qr7Var != null) {
            if (!qr7Var.isUnsubscribed()) {
                qr7Var.unsubscribe();
            }
            this.n = null;
        }
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        sq2 a2 = sq2.a(view);
        cr3.e(a2, "bind(view)");
        this.p = a2;
        super.onViewCreated(view, bundle);
    }
}
