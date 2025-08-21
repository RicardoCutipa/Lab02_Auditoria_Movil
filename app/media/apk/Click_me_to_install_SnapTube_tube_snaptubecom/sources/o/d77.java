package o;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.premium.R;
import com.snaptube.premium.dialog.SnaptubeDialog;
import com.snaptube.premium.share.view.AbsShareDialogLayoutImpl;
import com.snaptube.premium.share.view.itemview.ShareSnaptubeItemView;
import java.util.List;
/* loaded from: classes4.dex */
public abstract class d77 extends AbsShareDialogLayoutImpl {
    public View H;
    public View I;
    public View J;
    public ImageView K;
    public View L;
    public TextView M;
    public TextView N;
    public RecyclerView O;
    public RecyclerView P;
    public View Q;
    public FrameLayout R;
    public boolean S;
    public boolean T;
    public boolean U;
    public String V;

    /* loaded from: classes4.dex */
    public class a implements ze5 {
        public a() {
        }

        @Override // o.ze5
        public WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat) {
            et8.a(view, view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), windowInsetsCompat.f(WindowInsetsCompat.Type.c()).d);
            return windowInsetsCompat;
        }
    }

    /* loaded from: classes4.dex */
    public static class b extends RecyclerView.Adapter {
        public ShareSnaptubeItemView.a a;
        public List b;

        public b(List list, ShareSnaptubeItemView.a aVar) {
            this.b = list;
            this.a = aVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            List list = this.b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public final y77 i(int i) {
            if (i >= 0 && i < getItemCount()) {
                return (y77) this.b.get(i);
            }
            return null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: j */
        public void onBindViewHolder(c cVar, int i) {
            cVar.O(i(i));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: k */
        public c onCreateViewHolder(ViewGroup viewGroup, int i) {
            ShareSnaptubeItemView shareSnaptubeItemView = new ShareSnaptubeItemView(viewGroup.getContext());
            shareSnaptubeItemView.setOnItemClickListener(this.a);
            return new c(shareSnaptubeItemView);
        }
    }

    /* loaded from: classes4.dex */
    public static class c extends RecyclerView.a0 {
        public ShareSnaptubeItemView a;

        public c(View view) {
            super(view);
            this.a = (ShareSnaptubeItemView) view;
        }

        public void O(y77 y77Var) {
            this.a.n0(y77Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f0(View view) {
        k();
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public boolean A() {
        return u67.a.a();
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public void E() {
        super.E();
        this.S = true;
    }

    public void W(View view) {
        this.I = view.findViewById(R.id.share_content_layout);
        this.J = view.findViewById(R.id.share_mask_view);
        this.K = (ImageView) view.findViewById(R.id.share_logo);
        this.L = view.findViewById(R.id.cancel);
        this.M = (TextView) view.findViewById(R.id.share_apk_title);
        this.N = (TextView) view.findViewById(R.id.share_link_title);
        this.O = (RecyclerView) view.findViewById(R.id.share_apk_recyclerview);
        this.P = (RecyclerView) view.findViewById(R.id.share_link_recyclerview);
        this.Q = view.findViewById(R.id.divider_line);
        this.R = (FrameLayout) view.findViewById(R.id.fl_share_header);
    }

    public abstract List X();

    public int Y() {
        return R.layout.dialog_share_snaptube_link_apk_view;
    }

    public RecyclerView.LayoutManager Z() {
        return new GridLayoutManager(this.h, 4);
    }

    @Override // o.aa3
    public View a() {
        return this.I;
    }

    public List a0() {
        return com.snaptube.premium.share.f.m(this.h);
    }

    public RecyclerView.Adapter b0(List list) {
        return new b(list, new ShareSnaptubeItemView.a() { // from class: o.c77
            @Override // com.snaptube.premium.share.view.itemview.ShareSnaptubeItemView.a
            public final void a(y77 y77Var) {
                d77.this.h0(y77Var);
            }
        });
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl, o.aa3
    public View c(Context context, SnaptubeDialog snaptubeDialog) {
        super.c(context, snaptubeDialog);
        this.a = snaptubeDialog;
        this.h = context;
        View a2 = b14.a(LayoutInflater.from(context), Y(), null, false, m());
        this.H = a2;
        W(a2);
        View i0 = i0(this.R);
        if (i0 != null) {
            this.R.addView(i0);
        }
        this.I.setOnClickListener(null);
        this.L.setOnClickListener(new View.OnClickListener() { // from class: o.a77
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d77.this.f0(view);
            }
        });
        if (TextUtils.isEmpty(this.m)) {
            this.m = context.getString(R.string.share_snaptube);
        }
        List X = X();
        if (!ru0.c(X) && !this.T) {
            this.O.setLayoutManager(Z());
            this.O.setAdapter(b0(X));
            this.O.addItemDecoration(d0());
        } else {
            this.M.setVisibility(8);
            this.O.setVisibility(8);
            this.Q.setVisibility(8);
        }
        List a0 = a0();
        this.P.setLayoutManager(Z());
        this.P.setAdapter(new b(a0, new ShareSnaptubeItemView.a() { // from class: o.b77
            @Override // com.snaptube.premium.share.view.itemview.ShareSnaptubeItemView.a
            public final void a(y77 y77Var) {
                d77.this.g0(y77Var);
            }
        }));
        this.P.addItemDecoration(d0());
        if (ru0.c(X) || ru0.c(a0)) {
            this.Q.setVisibility(8);
        }
        if (this.U) {
            e0();
        }
        ViewCompat.setOnApplyWindowInsetsListener(this.I, new a());
        return this.H;
    }

    public String c0(String str) {
        if (TextUtils.equals(str, "<url>")) {
            return com.snaptube.premium.share.c.c("bottom_share", this.t);
        }
        return com.snaptube.premium.share.c.d(this.j);
    }

    @Override // o.aa3
    public View d() {
        return this.J;
    }

    public RecyclerView.l d0() {
        return new gi7(4, 0, jk1.b(this.h, 24), false, true, this.h.getResources().getBoolean(R.bool.is_right_to_left));
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl, o.aa3
    public void e() {
        com.snaptube.premium.share.e eVar = this.C;
        if (eVar != null) {
            eVar.i();
        }
        if (this.S) {
            this.S = false;
            nu7.Z(vv7.i(this.h), this.l, this.a.isNeedCloseByFinishEvent(), this.i);
            this.i = null;
            return;
        }
        super.e();
    }

    public final void e0() {
        this.N.setVisibility(8);
        this.P.setVisibility(8);
        this.Q.setVisibility(8);
    }

    public final /* synthetic */ void g0(y77 y77Var) {
        l0(y77Var, "<url>");
        k0(y77Var);
    }

    public final /* synthetic */ void h0(y77 y77Var) {
        l0(y77Var, "<no_url>");
        j0(y77Var);
    }

    public View i0(ViewGroup viewGroup) {
        return null;
    }

    public abstract void j0(y77 y77Var);

    public abstract void k0(y77 y77Var);

    public void l0(y77 y77Var, String str) {
        String str2;
        if (TextUtils.equals("copy link", y77Var.a)) {
            str2 = "click_copy_link";
        } else if (TextUtils.equals("share link", y77Var.a)) {
            str2 = "click_share_link";
        } else if (TextUtils.equals("share video file", y77Var.a)) {
            str2 = "click_share_video_file";
        } else if (TextUtils.equals("watch later", y77Var.a)) {
            str2 = "click_watch_later";
        } else if (TextUtils.equals("remove watch later", y77Var.a)) {
            str2 = "click_remove_from_watch_later";
        } else {
            str2 = null;
        }
        if (str2 != null) {
            com.snaptube.premium.share.c.b(str2, this.l).u(c0(str)).q(y77Var.a).p(str).o(this.e).f(this.t).g("expo").l(this.k).t(this.m).w();
        }
    }
}
