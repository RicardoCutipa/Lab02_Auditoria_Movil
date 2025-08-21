package o;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.phoenix.download.card.model.TaskCardModel;
import com.snaptube.premium.files.pojo.DownloadData;
import com.snaptube.premium.files.view.DownloadThumbView;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
public final class uu1 extends RecyclerView.Adapter {
    public final List a = new ArrayList();

    /* loaded from: classes4.dex */
    public static final class a extends RecyclerView.a0 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            cr3.f(view, "itemView");
        }

        public final void O(DownloadData downloadData) {
            DownloadThumbView downloadThumbView;
            cr3.f(downloadData, "downloadData");
            View view = this.itemView;
            if (view instanceof DownloadThumbView) {
                downloadThumbView = (DownloadThumbView) view;
            } else {
                downloadThumbView = null;
            }
            if (downloadThumbView == null) {
                return;
            }
            Object tag = downloadThumbView.getTag();
            if ((tag instanceof TaskCardModel) && ((TaskCardModel) tag).p().b().a == downloadData.f() && downloadThumbView.d0()) {
                return;
            }
            com.snaptube.premium.files.view.a.c(downloadThumbView, (TaskCardModel) downloadData.d());
            downloadThumbView.setTag(downloadData.d());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.a.size();
    }

    public final void i(List list, jj5 jj5Var) {
        dd8 dd8Var;
        cr3.f(list, "datas");
        this.a.clear();
        this.a.addAll(list);
        notifyItemChanged(0);
        if (jj5Var != null) {
            if (jj5Var.c() == 3) {
                notifyItemChanged(jj5Var.b());
                if (jj5Var.b() != jj5Var.a()) {
                    notifyItemChanged(jj5Var.a());
                }
            } else {
                notifyDataSetChanged();
            }
            dd8Var = dd8.a;
        } else {
            dd8Var = null;
        }
        if (dd8Var == null) {
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: j */
    public void onBindViewHolder(a aVar, int i) {
        cr3.f(aVar, "holder");
        aVar.itemView.setZ((getItemCount() + 1) - i);
        aVar.O((DownloadData) this.a.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: k */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        cr3.f(viewGroup, "parent");
        Context context = viewGroup.getContext();
        cr3.e(context, "parent.context");
        return new a(new DownloadThumbView(context, null, 0, 6, null));
    }

    public final void l(long j, vu2 vu2Var) {
        int i = -1;
        int i2 = 0;
        for (Object obj : this.a) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                vu0.s();
            }
            if (((DownloadData) obj).f() == j) {
                i = i2;
            }
            i2 = i3;
        }
        if (i >= 0) {
            if (vu2Var != null) {
                vu2Var.invoke(Integer.valueOf(i));
            }
            this.a.remove(i);
            notifyItemRemoved(i);
            if (this.a.size() > 1) {
                notifyItemChanged(0);
                return;
            }
            return;
        }
        notifyDataSetChanged();
    }
}
