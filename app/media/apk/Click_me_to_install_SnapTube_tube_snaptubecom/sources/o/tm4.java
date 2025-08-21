package o;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import com.chad.library.adapter.base.viewholder.multiselect.MultiSelector;
import com.dayuwuxian.safebox.R$layout;
import com.dayuwuxian.safebox.adapter.viewholder.AudioVideoViewHolder;
import com.dayuwuxian.safebox.adapter.viewholder.MediaViewHolder;
import com.dayuwuxian.safebox.bean.MediaFile;
import com.phoenix.view.SelectItemWrapper;
import com.snaptube.premium.base.ui.R$drawable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
/* loaded from: classes2.dex */
public final class tm4 extends androidx.recyclerview.widget.n {
    public b c;
    public View.OnLongClickListener d;
    public RecyclerView e;
    public xv5 f;
    public final MultiSelector g;
    public boolean h;

    /* loaded from: classes2.dex */
    public static final class a extends g.f {
        @Override // androidx.recyclerview.widget.g.f
        /* renamed from: a */
        public boolean areContentsTheSame(MediaFile mediaFile, MediaFile mediaFile2) {
            cr3.f(mediaFile, "oldItem");
            cr3.f(mediaFile2, "newItem");
            return false;
        }

        @Override // androidx.recyclerview.widget.g.f
        /* renamed from: b */
        public boolean areItemsTheSame(MediaFile mediaFile, MediaFile mediaFile2) {
            cr3.f(mediaFile, "oldItem");
            cr3.f(mediaFile2, "newItem");
            if (mediaFile.e() == mediaFile2.e()) {
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a();
    }

    /* loaded from: classes2.dex */
    public static final class c extends km7 {
        public c() {
        }

        @Override // o.km7, o.t50, com.chad.library.adapter.base.viewholder.multiselect.MultiSelector
        public void clearSelections() {
            super.clearSelections();
            b s = tm4.this.s();
            if (s != null) {
                s.a();
            }
        }

        @Override // o.km7, o.t50, com.chad.library.adapter.base.viewholder.multiselect.MultiSelector
        public void setSelected(int i, long j, boolean z) {
            super.setSelected(i, j, z);
            b s = tm4.this.s();
            if (s != null) {
                s.a();
            }
        }
    }

    public tm4() {
        super(new a());
        this.g = new c();
        this.h = true;
    }

    public static /* synthetic */ void E(tm4 tm4Var, List list, Runnable runnable, int i, Object obj) {
        if ((i & 2) != 0) {
            runnable = null;
        }
        tm4Var.D(list, runnable);
    }

    private final int p(int i) {
        if (i != 1 && i != 2) {
            return R$layout.item_media_file_image;
        }
        return R$layout.item_media_file;
    }

    public final void A(xv5 xv5Var) {
        Long l;
        cr3.f(xv5Var, "data");
        if (!cr3.a(this.f, xv5Var)) {
            xv5 xv5Var2 = this.f;
            if (xv5Var2 != null) {
                l = Long.valueOf(xv5Var2.a());
            } else {
                l = null;
            }
            int m = m(l);
            if (m >= 0) {
                notifyItemChanged(m, xv5Var);
            }
            int m2 = m(Long.valueOf(xv5Var.a()));
            if (m2 >= 0) {
                notifyItemChanged(m2, xv5Var);
            }
            this.f = xv5Var;
        }
    }

    public final void B(boolean z) {
        if (z) {
            List i = i();
            cr3.e(i, "currentList");
            int i2 = 0;
            for (Object obj : i) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    vu0.s();
                }
                MediaFile mediaFile = (MediaFile) obj;
                this.g.setSelected(i2, getItemId(i2), true);
                i2 = i3;
            }
            return;
        }
        this.g.clearSelections();
        List i4 = i();
        cr3.e(i4, "currentList");
        k(CollectionsKt___CollectionsKt.M0(i4));
    }

    public final void C(b bVar) {
        this.c = bVar;
    }

    public final void D(List list, Runnable runnable) {
        B(false);
        l(list, runnable);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        Long l;
        MediaFile mediaFile = (MediaFile) i().get(i);
        if (mediaFile != null) {
            l = Long.valueOf(mediaFile.e());
        } else {
            l = null;
        }
        if (l != null && l.longValue() > 0) {
            return l.longValue();
        }
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        MediaFile mediaFile = (MediaFile) i().get(i);
        if (mediaFile != null) {
            return mediaFile.q();
        }
        return 0;
    }

    public final int m(Long l) {
        List<MediaFile> i = i();
        cr3.e(i, "currentList");
        int i2 = 0;
        for (MediaFile mediaFile : i) {
            long e = mediaFile.e();
            if (l == null || e != l.longValue()) {
                i2++;
            } else {
                return i2;
            }
        }
        return -1;
    }

    public final MediaFile n(int i) {
        List i2 = i();
        cr3.e(i2, "currentList");
        return (MediaFile) CollectionsKt___CollectionsKt.b0(i2, i);
    }

    public final RecyclerView o() {
        return this.e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        cr3.f(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.e = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.a0 a0Var, int i) {
        cr3.f(a0Var, "holder");
        onBindViewHolder(a0Var, i, new ArrayList());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.a0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        cr3.f(viewGroup, "parent");
        Context context = viewGroup.getContext();
        cr3.d(context, "null cannot be cast to non-null type com.dayuwuxian.safebox.interfaces.VaultModelProvider");
        fk8 A = ((qk8) context).A();
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(p(i), viewGroup, false);
        if (i == 3) {
            cr3.e(inflate, "itemView");
            return new MediaViewHolder(inflate, this.g, A, this.d);
        }
        SelectItemWrapper selectItemWrapper = new SelectItemWrapper(viewGroup.getContext(), inflate, this.g, this.h);
        selectItemWrapper.setSelectViewRes(R$drawable.selector_check_selector);
        return new AudioVideoViewHolder(selectItemWrapper, this.g, A, this.d);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        cr3.f(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.e = null;
    }

    public final MultiSelector q() {
        return this.g;
    }

    public final List r() {
        List<Integer> selectedPositions = this.g.getSelectedPositions();
        cr3.e(selectedPositions, "multiSelector.selectedPositions");
        return selectedPositions;
    }

    public final b s() {
        return this.c;
    }

    public final boolean t() {
        return this.g.isSelectable();
    }

    public final boolean u() {
        if (w() == i().size() && i().size() != 0) {
            return true;
        }
        return false;
    }

    public final List v() {
        List<Integer> selectedPositions = this.g.getSelectedPositions();
        cr3.e(selectedPositions, "multiSelector.selectedPositions");
        ArrayList arrayList = new ArrayList();
        for (Integer num : selectedPositions) {
            cr3.e(num, "it");
            MediaFile n = n(num.intValue());
            if (n != null) {
                arrayList.add(n);
            }
        }
        return arrayList;
    }

    public final int w() {
        return this.g.getSelectedPositions().size();
    }

    public final void x(View.OnLongClickListener onLongClickListener) {
        this.d = onLongClickListener;
    }

    public final void y(boolean z) {
        this.g.setSelectable(z);
    }

    public final void z(boolean z) {
        this.h = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.a0 a0Var, int i, List list) {
        cr3.f(a0Var, "holder");
        cr3.f(list, "payloads");
        if (a0Var instanceof qc3) {
            ((qc3) a0Var).y((MediaFile) i().get(i), this.f, list);
        }
    }
}
