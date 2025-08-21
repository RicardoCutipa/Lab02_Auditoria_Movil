package com.dayuwuxian.safebox.ui.media;

import android.content.Context;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.dayuwuxian.safebox.R$layout;
import com.dayuwuxian.safebox.bean.MediaFile;
import com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment;
import com.dayuwuxian.safebox.ui.media.DownloadMediaListFragment;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.ui.library.R$drawable;
import com.snaptube.util.ProductionEnv;
import com.snaptube.util.ViewExtKt;
import com.wandoujia.base.R$id;
import com.wandoujia.base.R$string;
import com.wandoujia.base.utils.RxBus;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.cr3;
import o.dd8;
import o.fk8;
import o.io7;
import o.lq6;
import o.nf1;
import o.qq4;
import o.qr7;
import o.tm4;
import o.tq2;
import o.v3;
import o.vu2;
import o.w3;
import o.x94;
import o.xz0;
import o.yh;
import o.zp7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 C2\u00020\u0001:\u0001DB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0003J\u001f\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001c\u0010\u0003J\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u0007¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b#\u0010\u0003J\u000f\u0010$\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010\u0003J\u0019\u0010&\u001a\u00020\u000e2\b\b\u0002\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010'J\u0011\u0010)\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u000eH\u0002¢\u0006\u0004\b+\u0010\u0003R\u0016\u0010.\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00101\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010-R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006E"}, d2 = {"Lcom/dayuwuxian/safebox/ui/media/DownloadMediaListFragment;", "Lcom/dayuwuxian/safebox/ui/base/BaseSafeBoxFragment;", "<init>", "()V", "", "S2", "()Z", "", "H2", "()I", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "N2", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "inflater", "onCreateOptionsMenu", "(Landroid/view/Menu;Landroid/view/MenuInflater;)V", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onResume", "Lo/tm4;", "m3", "()Lo/tm4;", "selectedSize", "y3", "(I)V", "onDestroy", "G2", SnapAdConstants.VALUE_CONTAINER_STATUS_LOADING, "s3", "(Z)V", "", "l3", "()Ljava/lang/String;", "r3", CampaignEx.JSON_KEY_AD_K, "Z", "lastSelectedAll", "l", "I", "type", "m", "Lo/tm4;", PubnativeInsightCrashModel.ERROR_ADAPTER, "n", "needRefresh", "Lo/xz0;", o.a, "Lo/xz0;", "subscriptions", "", TtmlNode.TAG_P, "J", "lastClickTime", "Lo/tq2;", "q", "Lo/tq2;", "viewBinding", CampaignEx.JSON_KEY_AD_R, "a", "safebox_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nDownloadMediaListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadMediaListFragment.kt\ncom/dayuwuxian/safebox/ui/media/DownloadMediaListFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,207:1\n1#2:208\n1855#3,2:209\n*S KotlinDebug\n*F\n+ 1 DownloadMediaListFragment.kt\ncom/dayuwuxian/safebox/ui/media/DownloadMediaListFragment\n*L\n96#1:209,2\n*E\n"})
/* loaded from: classes2.dex */
public final class DownloadMediaListFragment extends BaseSafeBoxFragment {
    public static final a r = new a(null);
    public boolean k;
    public boolean n;
    public long p;
    public tq2 q;
    public int l = 2;
    public tm4 m = new tm4();

    /* renamed from: o  reason: collision with root package name */
    public final xz0 f116o = new xz0();

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public final Fragment a(int i) {
            DownloadMediaListFragment downloadMediaListFragment = new DownloadMediaListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("type", i);
            downloadMediaListFragment.setArguments(bundle);
            return downloadMediaListFragment;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes2.dex */
    public static final class b extends RecyclerView.i {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void a() {
            boolean z;
            tq2 tq2Var = DownloadMediaListFragment.this.q;
            if (tq2Var == null) {
                cr3.w("viewBinding");
                tq2Var = null;
            }
            LinearLayout b = tq2Var.b.b();
            cr3.e(b, "viewBinding.layEmpty.root");
            if (DownloadMediaListFragment.this.m.getItemCount() == 0) {
                z = true;
            } else {
                z = false;
            }
            ViewExtKt.g(b, z);
        }
    }

    /* loaded from: classes2.dex */
    public static final class c implements tm4.b {
        public c() {
        }

        @Override // o.tm4.b
        public void a() {
            if (DownloadMediaListFragment.this.k != DownloadMediaListFragment.this.m.u()) {
                DownloadMediaListFragment downloadMediaListFragment = DownloadMediaListFragment.this;
                downloadMediaListFragment.k = downloadMediaListFragment.m.u();
                FragmentActivity activity = DownloadMediaListFragment.this.getActivity();
                if (activity != null) {
                    activity.invalidateOptionsMenu();
                }
            }
            DownloadMediaListFragment downloadMediaListFragment2 = DownloadMediaListFragment.this;
            downloadMediaListFragment2.y3(downloadMediaListFragment2.m.w());
        }
    }

    public static final void n3(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void o3(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void p3(DownloadMediaListFragment downloadMediaListFragment, Throwable th) {
        cr3.f(downloadMediaListFragment, "this$0");
        FragmentActivity activity = downloadMediaListFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final void q3(DownloadMediaListFragment downloadMediaListFragment, View view) {
        cr3.f(downloadMediaListFragment, "this$0");
        if (System.currentTimeMillis() - downloadMediaListFragment.p > 500) {
            downloadMediaListFragment.p = System.currentTimeMillis();
            lq6.c("download_lock");
            ArrayList<MediaFile> arrayList = new ArrayList();
            arrayList.addAll(downloadMediaListFragment.m.v());
            ArrayList arrayList2 = new ArrayList();
            for (MediaFile mediaFile : arrayList) {
                String h = mediaFile.h();
                if (h != null) {
                    arrayList2.add(h);
                }
            }
            x94.a.a(arrayList);
            fk8 M2 = downloadMediaListFragment.M2();
            if (M2 != null) {
                Context context = view.getContext();
                cr3.e(context, "it.context");
                M2.o(context, true, arrayList2);
            }
        }
    }

    public static /* synthetic */ void t3(DownloadMediaListFragment downloadMediaListFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        downloadMediaListFragment.s3(z);
    }

    public static final void u3(DownloadMediaListFragment downloadMediaListFragment, boolean z) {
        cr3.f(downloadMediaListFragment, "this$0");
        tq2 tq2Var = downloadMediaListFragment.q;
        if (tq2Var == null) {
            cr3.w("viewBinding");
            tq2Var = null;
        }
        ProgressBar progressBar = tq2Var.c;
        cr3.e(progressBar, "viewBinding.pbFragmentDownloadMediaLoading");
        ViewExtKt.g(progressBar, z);
    }

    public static final void v3(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void w3(boolean z, DownloadMediaListFragment downloadMediaListFragment, Throwable th) {
        cr3.f(downloadMediaListFragment, "this$0");
        if (z) {
            lq6.h(downloadMediaListFragment.l3(), downloadMediaListFragment.m.i());
        }
        ProductionEnv.printStacktrace(th);
    }

    public static final void x3(boolean z, DownloadMediaListFragment downloadMediaListFragment) {
        cr3.f(downloadMediaListFragment, "this$0");
        if (z) {
            lq6.h(downloadMediaListFragment.l3(), downloadMediaListFragment.m.i());
        }
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment
    public void G2() {
        t3(this, false, 1, null);
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment
    public int H2() {
        return R$layout.fragment_download_media_list;
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment
    public void N2() {
        int i;
        setHasOptionsMenu(true);
        Bundle arguments = getArguments();
        int i2 = 2;
        if (arguments != null) {
            i2 = arguments.getInt("type", 2);
        }
        this.l = i2;
        if (i2 == 1) {
            i = R$string.video;
        } else {
            i = R$string.audio;
        }
        String string = getString(i);
        cr3.e(string, "getString(if (type == Me…ujia.base.R.string.audio)");
        X2(string);
        xz0 xz0Var = this.f116o;
        rx.c W = RxBus.d().c(1125).W(yh.c());
        final vu2 vu2Var = new vu2() { // from class: com.dayuwuxian.safebox.ui.media.DownloadMediaListFragment$initAfterViewCreated$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                FragmentActivity activity = DownloadMediaListFragment.this.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        };
        xz0Var.a(W.r0(new w3() { // from class: o.mr1
            @Override // o.w3
            public final void call(Object obj) {
                DownloadMediaListFragment.n3(vu2.this, obj);
            }
        }));
        r3();
        tq2 tq2Var = this.q;
        tq2 tq2Var2 = null;
        if (tq2Var == null) {
            cr3.w("viewBinding");
            tq2Var = null;
        }
        tq2Var.d.setLayoutManager(new LinearLayoutManager(getContext()));
        tq2 tq2Var3 = this.q;
        if (tq2Var3 == null) {
            cr3.w("viewBinding");
            tq2Var3 = null;
        }
        tq2Var3.d.setAdapter(this.m);
        this.m.registerAdapterDataObserver(new b());
        this.m.y(true);
        this.m.z(false);
        this.m.C(new c());
        xz0 xz0Var2 = this.f116o;
        rx.c W2 = RxBus.d().c(1135).W(yh.c());
        final vu2 vu2Var2 = new vu2() { // from class: com.dayuwuxian.safebox.ui.media.DownloadMediaListFragment$initAfterViewCreated$4
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                FragmentActivity activity = DownloadMediaListFragment.this.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        };
        xz0Var2.a(W2.s0(new w3() { // from class: o.nr1
            @Override // o.w3
            public final void call(Object obj) {
                DownloadMediaListFragment.o3(vu2.this, obj);
            }
        }, new w3() { // from class: o.or1
            @Override // o.w3
            public final void call(Object obj) {
                DownloadMediaListFragment.p3(DownloadMediaListFragment.this, (Throwable) obj);
            }
        }));
        tq2 tq2Var4 = this.q;
        if (tq2Var4 == null) {
            cr3.w("viewBinding");
        } else {
            tq2Var2 = tq2Var4;
        }
        tq2Var2.f.setOnClickListener(new View.OnClickListener() { // from class: o.pr1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DownloadMediaListFragment.q3(DownloadMediaListFragment.this, view);
            }
        });
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment
    public boolean S2() {
        return true;
    }

    public final String l3() {
        int i = this.l;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                return "exposure_select_image_file";
            }
            return "exposure_select_audio_file";
        }
        return "exposure_select_video_file";
    }

    public final tm4 m3() {
        return this.m;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        int i;
        cr3.f(menu, "menu");
        cr3.f(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        List i2 = this.m.i();
        if (i2 != null && (!i2.isEmpty())) {
            SubMenu addSubMenu = menu.addSubMenu(0, R$id.action_menu_select_all, 0, R$string.actionmode_select_all);
            boolean u = this.m.u();
            this.k = u;
            if (u) {
                i = R$drawable.ic_unselect_all;
            } else {
                i = R$drawable.ic_select_all;
            }
            addSubMenu.setIcon(i);
            qq4.h(addSubMenu.getItem(), 2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f116o.b();
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        cr3.f(menuItem, "item");
        tm4 tm4Var = this.m;
        tm4Var.B(!tm4Var.u());
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.invalidateOptionsMenu();
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.n) {
            s3(false);
        }
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        tq2 a2 = tq2.a(view);
        cr3.e(a2, "bind(view)");
        this.q = a2;
        super.onViewCreated(view, bundle);
        io7.f(view, false, true, false, 1, null);
    }

    public final void r3() {
        ImageView imageView;
        View view = getView();
        if (view != null && (imageView = (ImageView) view.findViewById(com.dayuwuxian.safebox.R$id.iv_tips_img)) != null) {
            ViewExtKt.e(imageView, com.snaptube.premium.base.ui.R$drawable.ic_myfiles_no_download);
        }
    }

    public final void s3(final boolean z) {
        qr7 qr7Var;
        rx.c k;
        rx.c x;
        fk8 M2 = M2();
        if (M2 != null && (k = M2.k(false, this.l)) != null && (x = k.x(new v3() { // from class: o.qr1
            @Override // o.v3
            public final void call() {
                DownloadMediaListFragment.u3(DownloadMediaListFragment.this, z);
            }
        })) != null) {
            final vu2 vu2Var = new vu2() { // from class: com.dayuwuxian.safebox.ui.media.DownloadMediaListFragment$loadData$2
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((List) obj);
                    return dd8.a;
                }

                public final void invoke(List<MediaFile> list) {
                    tq2 tq2Var = DownloadMediaListFragment.this.q;
                    if (tq2Var == null) {
                        cr3.w("viewBinding");
                        tq2Var = null;
                    }
                    ProgressBar progressBar = tq2Var.c;
                    cr3.e(progressBar, "viewBinding.pbFragmentDownloadMediaLoading");
                    ViewExtKt.g(progressBar, false);
                    tm4 tm4Var = DownloadMediaListFragment.this.m;
                    cr3.e(list, "it");
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (!((MediaFile) obj).z()) {
                            arrayList.add(obj);
                        }
                    }
                    tm4.E(tm4Var, arrayList, null, 2, null);
                    FragmentActivity activity = DownloadMediaListFragment.this.getActivity();
                    if (activity != null) {
                        activity.invalidateOptionsMenu();
                    }
                }
            };
            qr7Var = x.t0(new w3() { // from class: o.rr1
                @Override // o.w3
                public final void call(Object obj) {
                    DownloadMediaListFragment.v3(vu2.this, obj);
                }
            }, new w3() { // from class: o.sr1
                @Override // o.w3
                public final void call(Object obj) {
                    DownloadMediaListFragment.w3(z, this, (Throwable) obj);
                }
            }, new v3() { // from class: o.tr1
                @Override // o.v3
                public final void call() {
                    DownloadMediaListFragment.x3(z, this);
                }
            });
        } else {
            qr7Var = null;
        }
        this.f116o.a(qr7Var);
    }

    public final void y3(int i) {
        boolean z;
        String string;
        tq2 tq2Var = this.q;
        tq2 tq2Var2 = null;
        if (tq2Var == null) {
            cr3.w("viewBinding");
            tq2Var = null;
        }
        TextView textView = tq2Var.f;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        textView.setEnabled(z);
        tq2 tq2Var3 = this.q;
        if (tq2Var3 == null) {
            cr3.w("viewBinding");
        } else {
            tq2Var2 = tq2Var3;
        }
        TextView textView2 = tq2Var2.f;
        if (i != 0) {
            if (i != 1) {
                zp7 zp7Var = zp7.a;
                String string2 = getString(R$string.lock_number_format);
                cr3.e(string2, "getString(com.wandoujia.…tring.lock_number_format)");
                string = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
                cr3.e(string, "format(format, *args)");
            } else {
                string = getString(R$string.lock_one_file);
            }
        } else {
            string = getString(R$string.label_lock);
        }
        textView2.setText(string);
    }
}
