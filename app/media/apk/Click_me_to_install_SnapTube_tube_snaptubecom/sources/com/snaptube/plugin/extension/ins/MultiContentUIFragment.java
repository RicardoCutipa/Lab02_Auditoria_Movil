package com.snaptube.plugin.extension.ins;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.utils.MediaUtil;
import com.snaptube.permission.PermissionHelper;
import com.snaptube.permission.a;
import com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment;
import com.snaptube.plugin.extension.ins.MultiContentUIFragment;
import com.snaptube.plugin.extension.ins.view.DownloadButton;
import com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewBinder;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.StartDownloadAdViewModel;
import com.snaptube.plugin.extension.nonlifecycle.youtubemode.StartDownloadEvent;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.controller.DialogHelper;
import com.snaptube.premium.utils.LifecycleKtxKt;
import com.snaptube.premium.views.viewanimator.ViewAnimatorHelper;
import com.snaptube.ui.anim.ViewAnimator;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import com.wandoujia.base.utils.RxBus;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import o.ax4;
import o.ax7;
import o.ca3;
import o.cn0;
import o.cq1;
import o.dd8;
import o.e08;
import o.er1;
import o.ev8;
import o.f70;
import o.h28;
import o.in3;
import o.jk1;
import o.ju8;
import o.kj3;
import o.kt8;
import o.ln;
import o.lo5;
import o.no5;
import o.o24;
import o.ou0;
import o.q48;
import o.rd5;
import o.si6;
import o.tu2;
import o.vp1;
import o.vu2;
import o.vv7;
import o.wn0;
import o.xi6;
import o.xp2;
import o.yd7;
import o.yw1;
import o.z06;
import o.zr1;
import o.zw4;
/* loaded from: classes3.dex */
public class MultiContentUIFragment extends LifecycleFragment {
    public DownloadButton c;
    public c d;
    public String e;
    public VideoInfo f;
    public in3 i;
    public ChooseFormatAdRewardViewBinder j;
    public d k;
    public final float g = jk1.b(PhoenixApplication.y(), 4);
    public final ou0 h = new ou0(new HashSet());
    public final ax4 l = new ax4();
    public final View.OnClickListener m = new View.OnClickListener() { // from class: o.nw4
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MultiContentUIFragment.this.n3(view);
        }
    };
    public final View.OnClickListener n = new View.OnClickListener() { // from class: o.ow4
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MultiContentUIFragment.this.o3(view);
        }
    };

    /* renamed from: o  reason: collision with root package name */
    public boolean f396o = false;

    /* loaded from: classes3.dex */
    public class a implements si6 {
        public final /* synthetic */ ju8 a;

        public a(ju8 ju8Var) {
            this.a = ju8Var;
        }

        @Override // o.si6
        /* renamed from: a */
        public boolean d(Drawable drawable, Object obj, ax7 ax7Var, DataSource dataSource, boolean z) {
            yd7.a(this.a);
            return false;
        }

        @Override // o.si6
        public boolean c(GlideException glideException, Object obj, ax7 ax7Var, boolean z) {
            yd7.a(this.a);
            return false;
        }
    }

    /* loaded from: classes3.dex */
    public class b extends lo5.a {
        public b() {
        }

        @Override // o.lo5.a, com.snaptube.permission.PermissionHelper.a
        public void b() {
            MultiContentUIFragment.this.Z2();
        }
    }

    /* loaded from: classes3.dex */
    public class c extends RecyclerView.Adapter {
        public final List a = new ArrayList();

        /* loaded from: classes3.dex */
        public class a extends RecyclerView.a0 implements ca3 {
            public final ImageView a;
            public final TextView b;
            public final ImageView c;
            public final ImageView d;
            public final View e;
            public int f;

            public a(View view) {
                super(view);
                this.a = (ImageView) view.findViewById(R.id.cover);
                this.b = (TextView) view.findViewById(R.id.video_duration);
                this.c = (ImageView) view.findViewById(R.id.video_icon);
                this.d = (ImageView) view.findViewById(R.id.check);
                this.e = view.findViewById(R.id.cover_skeleton);
                view.setOnClickListener(new View.OnClickListener() { // from class: o.xw4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        MultiContentUIFragment.c.a.this.S(view2);
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void S(View view) {
                if (MultiContentUIFragment.this.h.t(Integer.valueOf(this.f))) {
                    MultiContentUIFragment.this.h.w(Integer.valueOf(this.f));
                } else {
                    MultiContentUIFragment.this.h.q(Integer.valueOf(this.f));
                }
                MultiContentUIFragment.this.d.notifyItemChanged(this.f);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ dd8 U(f70 f70Var) {
                f70Var.c(MultiContentUIFragment.this);
                return null;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void V(int i) {
                int i2;
                ImageView imageView = this.d;
                if (MultiContentUIFragment.this.h.t(Integer.valueOf(i))) {
                    i2 = R.drawable.ic_selected_yellow;
                } else {
                    i2 = R.drawable.ic_unselected;
                }
                imageView.setImageResource(i2);
            }

            public void R(e eVar, int i) {
                int i2;
                this.f = i;
                if (eVar != null) {
                    Format format = eVar.b;
                    VideoInfo videoInfo = eVar.a;
                    if (format != null && videoInfo != null && this.a != null && this.b != null && this.d != null) {
                        boolean v = xp2.v(format);
                        if (!TextUtils.isEmpty(videoInfo.getThumbnailUrl())) {
                            if (!eVar.c) {
                                eVar.c = true;
                                MultiContentUIFragment.this.v3(this.a, this.e, videoInfo.getThumbnailUrl(), v);
                            } else {
                                kj3.k(this.a, videoInfo.getThumbnailUrl(), xi6.D0(MultiContentUIFragment.this.f3(v)), yw1.j(), null);
                            }
                        }
                        TextView textView = this.b;
                        if (v) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        textView.setVisibility(i2);
                        if (v) {
                            long durationInSecond = videoInfo.getDurationInSecond();
                            if (durationInSecond <= 0) {
                                this.c.setVisibility(0);
                                this.b.setVisibility(8);
                            } else {
                                this.c.setVisibility(8);
                                this.b.setVisibility(0);
                                this.b.setText(e08.q(durationInSecond * 1000));
                            }
                        } else {
                            this.c.setVisibility(8);
                            this.b.setVisibility(8);
                        }
                        V(i);
                    }
                }
            }

            @Override // o.ca3
            public void o(Activity activity, ImageView imageView, View view, String str, Bitmap bitmap, final f70 f70Var) {
                ViewAnimatorHelper.v(activity, imageView, view, str, bitmap, new tu2() { // from class: o.yw4
                    @Override // o.tu2
                    public final Object invoke() {
                        dd8 U;
                        U = MultiContentUIFragment.c.a.this.U(f70Var);
                        return U;
                    }
                });
            }

            @Override // o.ca3
            public ImageView v() {
                return this.a;
            }
        }

        public c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.a.size();
        }

        public final Pair k() {
            for (Integer num : (Set) MultiContentUIFragment.this.h.f()) {
                int intValue = num.intValue();
                if (intValue >= 0 && intValue < this.a.size()) {
                    return new Pair(num, (e) this.a.get(intValue));
                }
            }
            return null;
        }

        public final List l() {
            ArrayList arrayList = new ArrayList();
            for (Integer num : (Set) MultiContentUIFragment.this.h.f()) {
                int intValue = num.intValue();
                if (intValue >= 0 && intValue < this.a.size()) {
                    arrayList.add((e) this.a.get(intValue));
                }
            }
            return arrayList;
        }

        public void m() {
            boolean z;
            String str;
            boolean z2;
            VideoInfo videoInfo;
            Format format;
            zr1 a2;
            List l = l();
            if (!l.isEmpty()) {
                Map e3 = MultiContentUIFragment.this.e3();
                if (l.size() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                ArrayList arrayList = new ArrayList();
                long j = 0;
                int i = 0;
                while (i < l.size()) {
                    e eVar = (e) l.get(i);
                    if (eVar != null) {
                        Format format2 = eVar.b;
                        VideoInfo videoInfo2 = eVar.a;
                        if (format2 != null && videoInfo2 != null) {
                            String title = videoInfo2.getTitle();
                            if (z) {
                                videoInfo = videoInfo2;
                                z2 = z;
                                format = format2;
                                a2 = cq1.b(title, false, false, false, format2, i);
                            } else {
                                z2 = z;
                                videoInfo = videoInfo2;
                                format = format2;
                                a2 = cq1.a(title, false, false, false, format);
                            }
                            arrayList.add(er1.k().j(videoInfo).g(format).f(a2).h(e3).e());
                            j += format.getSize();
                            wn0.g(videoInfo, format, MultiContentUIFragment.this.getArguments());
                            i++;
                            z = z2;
                        }
                    }
                    z2 = z;
                    i++;
                    z = z2;
                }
                if (er1.k().f(MultiContentUIFragment.this.requireActivity(), arrayList, j) == l.size()) {
                    MultiContentUIFragment.this.j.o();
                    StartDownloadAdViewModel.y(MultiContentUIFragment.this.getArguments());
                    vp1.g();
                    ChooseFormatViewModel d3 = MultiContentUIFragment.this.d3();
                    if (d3 != null) {
                        str = d3.D();
                        xp2.H(MultiContentUIFragment.this.getArguments());
                    } else {
                        str = "";
                    }
                    RxBus.d().g(1134, new StartDownloadEvent(LifecycleKtxKt.d(MultiContentUIFragment.this.requireContext()), Collections.singletonList(MultiContentUIFragment.this.f.getSource()), str, MultiContentUIFragment.this.f, null, MultiContentUIFragment.this.getArguments()));
                    if (!z06.a(cn0.j(MultiContentUIFragment.this.getArguments())) && MultiContentUIFragment.this.getContext() != null) {
                        q48.n(MultiContentUIFragment.this.getContext(), MultiContentUIFragment.this.getString(R.string.new_toast_start_downloading), 1);
                    }
                    ProductionEnv.d("MultiContentUIFragment", "Start downloading…");
                }
                MultiContentUIFragment.this.dismiss();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: n */
        public void onBindViewHolder(a aVar, int i) {
            if (i >= 0 && i <= this.a.size() - 1) {
                MultiContentUIFragment.this.E3(aVar.itemView);
                aVar.R((e) this.a.get(i), i);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: o */
        public void onBindViewHolder(a aVar, int i, List list) {
            if (list.isEmpty()) {
                onBindViewHolder(aVar, i);
                return;
            }
            for (Object obj : list) {
                if (obj.equals("select_changed")) {
                    aVar.V(i);
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: p */
        public a onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ins_style_list_item, (ViewGroup) null));
        }

        public void q(List list) {
            this.a.clear();
            this.a.addAll(list);
            MultiContentUIFragment.this.y3();
            notifyDataSetChanged();
        }
    }

    /* loaded from: classes3.dex */
    public class d extends RecyclerView.l {
        public final int a;
        public final int b;
        public final GridLayoutManager.c c;

        public d(Context context, GridLayoutManager.c cVar, int i) {
            this.b = (int) (MultiContentUIFragment.this.g / 2.0f);
            this.c = cVar;
            this.a = i;
        }

        private int f(int i, int i2) {
            int i3 = -1;
            int i4 = 0;
            for (int i5 = 0; i5 <= i; i5++) {
                int spanSize = this.c.getSpanSize(i5);
                i4 += spanSize;
                if (i4 <= i2) {
                    i3++;
                } else {
                    i4 = spanSize;
                    i3 = 0;
                }
            }
            return i3;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.x xVar) {
            boolean z;
            if (recyclerView.getLayoutDirection() == 1) {
                z = true;
            } else {
                z = false;
            }
            rect.bottom = this.b * 2;
            int f = f(recyclerView.getChildAdapterPosition(view), this.a);
            if (f == 0) {
                if (z) {
                    rect.left = this.b;
                    rect.right = 0;
                    return;
                }
                rect.left = 0;
                rect.right = this.b;
            } else if (f == this.a - 1) {
                if (z) {
                    rect.left = 0;
                    rect.right = this.b;
                    return;
                }
                rect.left = this.b;
                rect.right = 0;
            } else {
                int i = this.b;
                rect.left = i;
                rect.right = i;
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class e {
        public final VideoInfo a;
        public final Format b;
        public boolean c = false;

        public e(VideoInfo videoInfo, Format format) {
            this.a = videoInfo;
            this.b = format;
        }

        public Format c() {
            return this.b;
        }
    }

    public static List B3(VideoInfo videoInfo) {
        List<Format> formats;
        Format format;
        if (videoInfo == null || (formats = videoInfo.getFormats()) == null) {
            return null;
        }
        if (formats.size() == 1) {
            if (TextUtils.isEmpty(videoInfo.getThumbnailUrl()) && (format = formats.get(0)) != null) {
                videoInfo.setThumbnailUrl(h28.a(format));
            }
            return Collections.singletonList(new e(videoInfo, formats.get(0)));
        }
        ArrayList arrayList = new ArrayList();
        for (Format format2 : formats) {
            VideoInfo videoInfo2 = new VideoInfo();
            videoInfo2.setTitle(videoInfo.getTitle());
            videoInfo2.setDurationInSecond(videoInfo.getDurationInSecond());
            videoInfo2.setSource(videoInfo.getSource());
            videoInfo2.setFormats(formats);
            videoInfo2.setThumbnailUrl(h28.a(format2));
            videoInfo2.setExtractorType(videoInfo.getExtractorType());
            arrayList.add(new e(videoInfo2, format2));
        }
        return arrayList;
    }

    private void C3(VideoInfo videoInfo) {
        List B3;
        this.f = videoInfo;
        if (videoInfo != null && (B3 = B3(videoInfo)) != null && !B3.isEmpty()) {
            if (B3.size() == 1) {
                h3((e) B3.get(0));
            } else {
                g3(B3);
            }
            er1.c(this.e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z2() {
        VideoInfo videoInfo;
        final List<Format> formats;
        FragmentActivity activity = getActivity();
        if (activity != null && (videoInfo = this.f) != null && (formats = videoInfo.getFormats()) != null && !formats.isEmpty()) {
            if (er1.m(this.f.getSource(), formats.get(0))) {
                DialogHelper.a(activity, new DialogInterface.OnClickListener() { // from class: o.tw4
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        MultiContentUIFragment.this.l3(formats, dialogInterface, i);
                    }
                });
            } else {
                x3(formats);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ChooseFormatViewModel d3() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof LifecycleFragment) {
            o24 a2 = kt8.a((LifecycleFragment) parentFragment);
            if (a2 instanceof ChooseFormatViewModel) {
                return (ChooseFormatViewModel) a2;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismiss() {
        ChooseFormatViewModel d3 = d3();
        if (d3 != null) {
            d3.w();
        }
    }

    private void i3() {
        if (getArguments() != null) {
            this.e = getArguments().getStringArrayList("urls").get(0);
        }
        if (this.e == null) {
            dismiss();
        }
    }

    private void j3() {
        View view = getView();
        if (view == null) {
            dismiss();
            return;
        }
        if (getParentFragment() != null && getParentFragment().getView() != null) {
            this.c = (DownloadButton) getParentFragment().getView().findViewById(R.id.download_button);
        } else {
            DownloadButton downloadButton = (DownloadButton) view.findViewById(R.id.download_tv);
            this.c = downloadButton;
            downloadButton.setVisibility(0);
        }
        this.i.g.setVisibility(8);
        this.i.f.setItemAnimator(null);
        this.h.i(getViewLifecycleOwner(), new rd5() { // from class: o.uw4
            @Override // o.rd5
            public final void onChanged(Object obj) {
                MultiContentUIFragment.this.m3((Set) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o3(View view) {
        this.h.s();
        c cVar = this.d;
        cVar.notifyItemRangeChanged(0, cVar.getItemCount(), "select_changed");
        wn0.p(false, getArguments(), 0);
    }

    public static /* synthetic */ dd8 u3() {
        return null;
    }

    private void w3() {
        this.j.m(this, this.c);
        this.j.l(this, this.c, new vu2() { // from class: o.vw4
            @Override // o.vu2
            public final Object invoke(Object obj) {
                dd8 p3;
                p3 = MultiContentUIFragment.this.p3((Boolean) obj);
                return p3;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y3() {
        if (this.d != null) {
            this.h.s();
            int itemCount = this.d.getItemCount();
            HashSet hashSet = new HashSet();
            for (int i = 0; i < itemCount; i++) {
                hashSet.add(Integer.valueOf(i));
            }
            this.h.r(hashSet);
        }
    }

    public final void A3(Activity activity, View view) {
        String thumbnailUrl = this.f.getThumbnailUrl();
        if (view != null && thumbnailUrl != null) {
            ViewAnimatorHelper.v(activity, this.i.l, view, thumbnailUrl, ev8.c(this.i.l), new tu2() { // from class: o.ww4
                @Override // o.tu2
                public final Object invoke() {
                    dd8 u3;
                    u3 = MultiContentUIFragment.u3();
                    return u3;
                }
            });
        }
    }

    @Override // com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment
    public o24 B2() {
        return this.l;
    }

    public final void D3(List list, int i) {
        if (list != null && i != 0) {
            this.i.g.setVisibility(0);
            this.i.k.setVisibility(8);
            this.i.f.setVisibility(0);
            GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), i);
            this.i.f.setLayoutManager(gridLayoutManager);
            c cVar = new c();
            this.d = cVar;
            this.i.f.setAdapter(cVar);
            try {
                d dVar = this.k;
                if (dVar != null) {
                    this.i.f.removeItemDecoration(dVar);
                }
            } catch (Throwable unused) {
            }
            d dVar2 = new d(getContext(), gridLayoutManager.getSpanSizeLookup(), i);
            this.k = dVar2;
            this.i.f.addItemDecoration(dVar2);
            this.d.q(list);
            ViewAnimator.i(this.i.f).b(0.0f, 1.0f).a().m(500L).s();
        }
    }

    public final void E3(View view) {
        float f;
        boolean booleanValue = ((Boolean) this.j.h().d0().getValue()).booleanValue();
        view.setEnabled(!booleanValue);
        if (booleanValue) {
            f = 0.5f;
        } else {
            f = 1.0f;
        }
        view.setAlpha(f);
    }

    public final void a3(List list) {
        if (d3() != null && d3().I()) {
            kotlin.Pair I = ViewAnimatorHelper.I(vv7.i(getContext()));
            if (I.getFirst() != null && !((Activity) I.getFirst()).isFinishing()) {
                if (k3()) {
                    A3((Activity) I.getFirst(), (View) I.getSecond());
                } else {
                    z3((Activity) I.getFirst(), (View) I.getSecond(), list);
                }
            }
        }
    }

    public final void b3() {
        if (getActivity() == null) {
            return;
        }
        if (!no5.g()) {
            PermissionHelper.a.j(this, new a.C0382a().g(no5.e()).d(1).b(true).e(R.string.allow_files_access_to_save_downloaded_files).i(NativeAdPresenter.DOWNLOAD).a(), new b());
            return;
        }
        Z2();
    }

    public final void c3() {
        int i = 0;
        int i2 = 0;
        for (e eVar : this.d.l()) {
            if (xp2.v(eVar.c())) {
                i2++;
            } else {
                i++;
            }
        }
        this.i.i.setText(zw4.a(requireContext(), i, 0, i2));
    }

    public final Map e3() {
        return cn0.e(getArguments());
    }

    public final Drawable f3(boolean z) {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        if (z) {
            return ln.b(context, R.drawable.ic_ins_video_placeholder);
        }
        return ln.b(context, R.drawable.ic_ins_image_placeholder);
    }

    public final void g3(List list) {
        int i = 2;
        if (list.size() != 2) {
            i = 3;
        }
        D3(list, i);
    }

    public final void h3(e eVar) {
        if (eVar != null && eVar.a != null && eVar.b != null) {
            this.i.g.setVisibility(8);
            this.i.k.setVisibility(0);
            this.i.f.setVisibility(8);
            this.c.setEnabled(true);
            boolean n = MediaUtil.n(eVar.b.getExt());
            if (!TextUtils.isEmpty(eVar.a.getThumbnailUrl())) {
                in3 in3Var = this.i;
                v3(in3Var.l, in3Var.j, eVar.a.getThumbnailUrl(), n);
            }
        }
    }

    public final boolean k3() {
        if (this.d == null) {
            return true;
        }
        return false;
    }

    public final /* synthetic */ void l3(List list, DialogInterface dialogInterface, int i) {
        x3(list);
    }

    public final /* synthetic */ void m3(Set set) {
        if (PhoenixApplication.y() == null) {
            return;
        }
        c cVar = this.d;
        if (cVar != null && cVar.getItemCount() >= 2) {
            this.i.g.setVisibility(0);
            DownloadButton downloadButton = this.c;
            if (downloadButton != null) {
                downloadButton.setEnabled(!this.h.u());
            }
            if (set.size() == this.d.getItemCount()) {
                this.i.h.setImageResource(R.drawable.ic_check);
                this.i.i.setText(R.string.all_selected);
                this.i.g.setOnClickListener(this.n);
                return;
            } else if (set.isEmpty()) {
                this.i.h.setImageResource(R.drawable.ic_clean_uncheck);
                this.i.i.setText(getString(R.string.selected_tips, MBridgeConstans.ENDCARD_URL_TYPE_PL));
                this.i.g.setOnClickListener(this.m);
                return;
            } else {
                this.i.h.setImageResource(R.drawable.ic_part_selected);
                c3();
                this.i.g.setOnClickListener(this.n);
                return;
            }
        }
        this.i.g.setVisibility(8);
    }

    public final /* synthetic */ void n3(View view) {
        y3();
        c cVar = this.d;
        cVar.notifyItemRangeChanged(0, cVar.getItemCount(), "select_changed");
        wn0.p(true, getArguments(), this.h.x());
    }

    @Override // com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.j = new ChooseFormatAdRewardViewBinder(getArguments());
        getLifecycle().a(this.j.h());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        in3 c2 = in3.c(layoutInflater);
        this.i = c2;
        return c2.b();
    }

    @Override // com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment, androidx.fragment.app.Fragment
    public void onResume() {
        String source;
        super.onResume();
        if (!this.f396o) {
            this.f396o = true;
            VideoInfo videoInfo = this.f;
            if (videoInfo == null) {
                source = null;
            } else {
                source = videoInfo.getSource();
            }
            wn0.k(source, getArguments(), this.f, Boolean.FALSE);
        }
    }

    @Override // com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        j3();
        i3();
        ChooseFormatViewModel d3 = d3();
        if (d3 != null) {
            d3.G().i(getViewLifecycleOwner(), new rd5() { // from class: o.pw4
                @Override // o.rd5
                public final void onChanged(Object obj) {
                    MultiContentUIFragment.this.q3((VideoInfo) obj);
                }
            });
        }
        w3();
        this.j.q(requireContext(), this, this.c).n(new tu2() { // from class: o.qw4
            @Override // o.tu2
            public final Object invoke() {
                dd8 r3;
                r3 = MultiContentUIFragment.this.r3();
                return r3;
            }
        }).j(new tu2() { // from class: o.rw4
            @Override // o.tu2
            public final Object invoke() {
                VideoInfo s3;
                s3 = MultiContentUIFragment.this.s3();
                return s3;
            }
        }).i(new tu2() { // from class: o.sw4
            @Override // o.tu2
            public final Object invoke() {
                Format t3;
                t3 = MultiContentUIFragment.this.t3();
                return t3;
            }
        });
    }

    public final /* synthetic */ dd8 p3(Boolean bool) {
        if (k3()) {
            E3(this.i.k);
        } else {
            c cVar = this.d;
            if (cVar != null) {
                cVar.notifyDataSetChanged();
            }
        }
        this.i.g.setEnabled(!bool.booleanValue());
        return null;
    }

    public final /* synthetic */ void q3(VideoInfo videoInfo) {
        if (videoInfo != null && !videoInfo.equals(this.f)) {
            C3(videoInfo);
        }
    }

    public final /* synthetic */ dd8 r3() {
        b3();
        return null;
    }

    public final /* synthetic */ VideoInfo s3() {
        return this.f;
    }

    public final /* synthetic */ Format t3() {
        List<Format> formats = this.f.getFormats();
        if (formats != null && !formats.isEmpty()) {
            return formats.get(0);
        }
        return null;
    }

    public final void v3(ImageView imageView, View view, String str, boolean z) {
        View view2;
        if (getActivity() != null && (view2 = (View) view.getParent()) != null) {
            Drawable f3 = f3(z);
            ju8 b2 = yd7.b(view, R.layout.layout_skeleton_cover);
            ImageView imageView2 = (ImageView) view2.findViewById(R.id.skeleton_iv_cover);
            imageView2.setVisibility(0);
            imageView2.setImageDrawable(f3);
            kj3.k(imageView, str, xi6.D0(f3), yw1.j(), new a(b2));
        }
    }

    public final void x3(List list) {
        String str;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        a3(list);
        if (list.size() == 1) {
            Map e3 = e3();
            wn0.g(this.f, (Format) list.get(0), getArguments());
            if (er1.k().f(activity, Collections.singletonList(er1.k().j(this.f).g((Format) list.get(0)).f(cq1.a(this.f.getTitle(), false, false, false, (Format) list.get(0))).h(e3).e()), ((Format) list.get(0)).getSize()) == 1) {
                this.j.o();
                StartDownloadAdViewModel.y(getArguments());
                vp1.g();
                Context context = getContext();
                ChooseFormatViewModel d3 = d3();
                if (d3 != null) {
                    str = d3.D();
                    xp2.H(getArguments());
                } else {
                    str = "";
                }
                RxBus.d().g(1134, new StartDownloadEvent(LifecycleKtxKt.d(requireContext()), Collections.singletonList(this.f.getSource()), str, this.f, (Format) list.get(0), getArguments()));
                if (!z06.a(cn0.j(getArguments())) && e08.w(str) && context != null) {
                    String title = this.f.getTitle();
                    if (!TextUtils.isEmpty(title)) {
                        title = title.substring(0, Math.min(title.length(), 20));
                    }
                    q48.n(context, PhoenixApplication.y().getString(R.string.toast_start_downloading, title), 1);
                }
            }
            dismiss();
            return;
        }
        c cVar = this.d;
        if (cVar != null) {
            cVar.m();
        }
    }

    public final void z3(Activity activity, View view, List list) {
        c.a aVar;
        Bitmap bitmap;
        Pair k = this.d.k();
        if (view == null || k == null || (aVar = (c.a) this.i.f.findViewHolderForAdapterPosition(((Integer) k.first).intValue())) == null) {
            return;
        }
        String thumbnailUrl = ((e) k.second).a.getThumbnailUrl();
        ImageView v = aVar.v();
        if (v != null && thumbnailUrl != null) {
            if (v.getDrawable() instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) v.getDrawable()).getBitmap();
            } else {
                bitmap = null;
            }
            aVar.o(activity, v, view, thumbnailUrl, bitmap, new StartDownloadEvent(LifecycleKtxKt.d(requireContext()), Collections.singletonList(this.f.getSource()), "", this.f, (Format) list.get(0), getArguments()));
        }
    }
}
