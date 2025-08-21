package o;

import com.chad.library.adapter.base.BaseBinderAdapter;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.snaptube.premium.R;
import com.snaptube.premium.files.pojo.DownloadData;
import com.snaptube.premium.views.DownloadEmptyView;
import o.km7;
/* loaded from: classes4.dex */
public final class dv1 extends BaseBinderAdapter {
    public final mg5 a;
    public final t50 b;
    public final km7.a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dv1(mg5 mg5Var, t50 t50Var, km7.a aVar) {
        super(null, 1, null);
        cr3.f(mg5Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        cr3.f(t50Var, "multiSelector");
        cr3.f(aVar, "multiCallback");
        this.a = mg5Var;
        this.b = t50Var;
        this.c = aVar;
        BaseBinderAdapter.addItemBinder$default(this, 1, DownloadData.class, new av1(mg5Var, t50Var, aVar), null, 8, null);
        setHasStableIds(true);
    }

    private final void t() {
        getData().clear();
        setEmptyView(DownloadEmptyView.a.b(DownloadEmptyView.C, getContext(), R.string.download_task_empty, false, 4, null));
    }

    @Override // com.chad.library.adapter.base.BaseBinderAdapter, com.chad.library.adapter.base.BaseQuickAdapter
    public int getDefItemViewType(int i) {
        Object obj = getData().get(i);
        cr3.d(obj, "null cannot be cast to non-null type com.chad.library.adapter.base.entity.MultiItemEntity");
        return ((MultiItemEntity) obj).getItemType();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        DownloadData downloadData;
        if (i >= getData().size()) {
            return super.getItemId(i);
        }
        Object obj = getData().get(i);
        if (obj instanceof DownloadData) {
            downloadData = (DownloadData) obj;
        } else {
            downloadData = null;
        }
        if (downloadData != null) {
            return downloadData.f();
        }
        return i;
    }

    public final void q() {
        if (u()) {
            t();
        }
    }

    public final int r() {
        int itemCount = getItemCount();
        int i = 0;
        for (int i2 = 0; i2 < itemCount; i2++) {
            if (v(i2)) {
                i++;
            }
        }
        return i;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void remove(Object obj) {
        cr3.f(obj, "data");
        super.remove((dv1) obj);
        q();
    }

    public final int s() {
        return this.b.getSelectedPositions().size();
    }

    public final boolean u() {
        if (r() <= 0) {
            return true;
        }
        return false;
    }

    public final boolean v(int i) {
        int itemViewType = getItemViewType(i);
        if (itemViewType == 2 || itemViewType == 1) {
            return true;
        }
        return false;
    }
}
