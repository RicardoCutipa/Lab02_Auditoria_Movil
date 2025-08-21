package com.dayuwuxian.clean.ui.media;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.ui.base.BaseCleanFragment;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.premium.base.ui.R$drawable;
import com.snaptube.premium.view.rebacktop.FastScrollLinearLayoutManager;
import com.snaptube.premium.view.rebacktop.ReBackUpHelper;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel;
import o.bq0;
import o.do7;
import o.ir0;
import o.j50;
import o.jg3;
import o.oh2;
import o.qr7;
import o.w3;
import o.yh;
/* loaded from: classes2.dex */
public class FileListFragment extends BaseCleanFragment implements SwipeRefreshLayout.j, View.OnClickListener, jg3 {
    public bq0.a A;
    public List B = new ArrayList();
    public SwipeRefreshLayout n;

    /* renamed from: o  reason: collision with root package name */
    public RecyclerView f102o;
    public oh2 p;
    public int q;
    public int r;
    public qr7 s;
    public View t;
    public View u;
    public ImageView v;
    public boolean w;
    public boolean x;
    public qr7 y;
    public ViewGroup z;

    /* loaded from: classes2.dex */
    public class a implements bq0.a {
        public a() {
        }

        @Override // o.bq0.a
        public void a(boolean z, j50 j50Var) {
            int indexOf = FileListFragment.this.p.getData().indexOf(j50Var);
            if (indexOf > -1) {
                FileListFragment.this.p.r(indexOf, z);
            }
        }

        @Override // o.bq0.a
        public void b(boolean z) {
            if (z) {
                FileListFragment.this.H3();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements w3 {
        public b() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(List list) {
            String str;
            String str2;
            String str3;
            FileListFragment.this.t.setVisibility(8);
            FileListFragment.this.n.setRefreshing(false);
            FileListFragment.this.u.setVisibility(8);
            if (list != null && list.size() != 0) {
                FileListFragment.this.u.setVisibility(8);
                FileListFragment.this.z.setVisibility(0);
            } else {
                FileListFragment.this.z.setVisibility(8);
                FileListFragment.this.u.setVisibility(0);
            }
            if (FileListFragment.this.getParentFragment() instanceof DeleteFileFragment) {
                str = ((DeleteFileFragment) FileListFragment.this.getParentFragment()).I3();
            } else {
                str = "SORT_BY_DATE_ADDED_DESC";
            }
            FileListFragment.this.p.s(list, str);
            FileListFragment.this.H3();
            if (FileListFragment.this.p.getData().size() > 0 && FileListFragment.this.p.l().size() == 0 && (FileListFragment.this.getParentFragment() instanceof DeleteFileFragment)) {
                ((DeleteFileFragment) FileListFragment.this.getParentFragment()).H3();
            }
            if (FileListFragment.this.q == 1) {
                str2 = "video";
            } else {
                str2 = MimeTypes.BASE_TYPE_AUDIO;
            }
            FileListFragment fileListFragment = FileListFragment.this;
            float D3 = fileListFragment.D3(fileListFragment.p.getData());
            if (FileListFragment.this.r == 1) {
                str3 = "all";
            } else {
                str3 = SnaptubeNativeAdModel.NETWORK_NAME;
            }
            ir0.H(str2, D3, str3);
        }
    }

    /* loaded from: classes2.dex */
    public class c implements w3 {
        public c() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            FileListFragment.this.t.setVisibility(8);
            FileListFragment.this.z.setVisibility(8);
            FileListFragment.this.n.setRefreshing(false);
            FileListFragment.this.u.setVisibility(0);
        }
    }

    public static Fragment F3(int i, int i2) {
        FileListFragment fileListFragment = new FileListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        bundle.putInt("source", i2);
        fileListFragment.setArguments(bundle);
        return fileListFragment;
    }

    public final void C3() {
        String str;
        String str2;
        if (this.q == 1) {
            str = "video";
        } else {
            str = MimeTypes.BASE_TYPE_AUDIO;
        }
        if (this.r == 1) {
            str2 = "all";
        } else {
            str2 = SnaptubeNativeAdModel.NETWORK_NAME;
        }
        ir0.B(str, str2);
        qr7 qr7Var = this.s;
        if (qr7Var != null) {
            if (!qr7Var.isUnsubscribed()) {
                this.s.unsubscribe();
            }
            this.s = null;
        }
        if (getParentFragment() instanceof DeleteFileFragment) {
            ((DeleteFileFragment) getParentFragment()).V3();
        }
        this.s = V(this.q, this.r).W(yh.c()).s0(new b(), new c());
        this.n.setRefreshing(false);
    }

    public final float D3(List list) {
        BigDecimal bigDecimal = new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                bigDecimal = bigDecimal.add(new BigDecimal(((j50) it2.next()).e()));
            }
        }
        return (((float) bigDecimal.longValue()) * 1.0f) / 1048576.0f;
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.j
    public void E0() {
        C3();
    }

    public boolean E3() {
        ViewGroup viewGroup = this.z;
        if (viewGroup != null && viewGroup.getVisibility() == 0 && this.p.l().size() == 0) {
            return true;
        }
        return false;
    }

    public void G3(List list) {
        if (this.p != null) {
            this.B.clear();
            this.B.addAll(this.p.getData());
            this.p.p(list);
            if (this.p.getItemCount() == 0) {
                this.z.setVisibility(8);
                this.u.setVisibility(0);
            }
        }
    }

    @Override // o.jg3
    public void H(String str) {
        oh2 oh2Var = this.p;
        if (oh2Var != null && oh2Var.getItemCount() > 0) {
            this.p.t(str);
        }
    }

    public final void H3() {
        int i;
        oh2 oh2Var = this.p;
        if (oh2Var == null) {
            return;
        }
        List l = oh2Var.l();
        this.w = false;
        this.x = false;
        if (l != null && l.size() != 0) {
            if (l.size() == this.p.getItemCount()) {
                this.x = true;
            } else {
                this.w = false;
                this.x = false;
            }
        } else {
            this.w = true;
        }
        ImageView imageView = this.v;
        if (this.x) {
            i = R$drawable.ic_check;
        } else {
            i = com.dayuwuxian.clean.R$drawable.ic_uncheck;
        }
        imageView.setImageResource(i);
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public void N2() {
        super.N2();
        E0();
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public int Q2() {
        return R$layout.fragment_file_list;
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public void Y2() {
        this.t = O2(R$id.loading_view);
        this.u = O2(R$id.empty_view);
        this.z = (ViewGroup) O2(R$id.ll_fragment_file_list_container);
        this.n = (SwipeRefreshLayout) O2(R$id.refresh_fragment_file_list_refresh);
        this.f102o = (RecyclerView) O2(R$id.recycler);
        this.v = (ImageView) O2(R$id.iv_fragment_file_list_select);
        O2(R$id.ll_fragment_file_list_all).setOnClickListener(this);
        this.p = new oh2();
        ReBackUpHelper.a(this.f102o, O2(R$id.bt_reback_top), new FastScrollLinearLayoutManager(getContext()), this);
        this.f102o.setAdapter(this.p);
        this.n.setOnRefreshListener(this);
        if (getArguments() != null) {
            this.q = getArguments().getInt("type", 2);
            ImageView imageView = (ImageView) O2(R$id.iv_empty_view);
            int i = this.q;
            if (i == 2) {
                imageView.setImageResource(com.dayuwuxian.clean.R$drawable.pic_default_music);
            } else if (i == 1) {
                imageView.setImageResource(com.dayuwuxian.clean.R$drawable.pic_default_video);
            }
            this.r = getArguments().getInt("source", 1);
        }
        bq0 f = bq0.f();
        a aVar = new a();
        this.A = aVar;
        f.d(aVar);
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public boolean d3() {
        return !do7.c(getActivity());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R$id.ll_fragment_file_list_all || !bq0.f().i()) {
            return;
        }
        if (this.x) {
            this.p.i();
        } else {
            this.p.q();
        }
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        qr7 qr7Var = this.s;
        if (qr7Var != null) {
            if (!qr7Var.isUnsubscribed()) {
                this.s.unsubscribe();
            }
            this.s = null;
        }
        qr7 qr7Var2 = this.y;
        if (qr7Var2 != null) {
            if (!qr7Var2.isUnsubscribed()) {
                this.y.unsubscribe();
            }
            this.y = null;
        }
        bq0.f().l(this.A);
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public boolean s3() {
        return false;
    }

    public void t() {
        oh2 oh2Var = this.p;
        if (oh2Var != null) {
            oh2Var.o(this.B);
            this.B.clear();
            if (this.p.getItemCount() == 0) {
                this.z.setVisibility(8);
                this.u.setVisibility(0);
                return;
            }
            this.z.setVisibility(0);
            this.u.setVisibility(8);
        }
    }
}
