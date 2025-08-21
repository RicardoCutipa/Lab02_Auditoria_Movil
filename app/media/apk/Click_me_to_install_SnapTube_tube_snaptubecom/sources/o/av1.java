package o;

import android.content.Context;
import android.view.ViewGroup;
import com.chad.library.adapter.base.binder.BaseItemBinder;
import com.phoenix.download.card.model.TaskCardModel;
import com.snaptube.mixed_list.view.ItemViewWrapper;
import com.snaptube.premium.files.binder.viewholder.DownloadingViewHolder;
import com.snaptube.premium.files.downloading.view.DownloadingItemView;
import com.snaptube.premium.files.pojo.DownloadData;
import com.snaptube.premium.model.VideoMyThingsCardModel;
import o.km7;
/* loaded from: classes4.dex */
public final class av1 extends BaseItemBinder {
    public final mg5 a;
    public final t50 b;
    public final km7.a c;

    public av1(mg5 mg5Var, t50 t50Var, km7.a aVar) {
        cr3.f(t50Var, "multiSelector");
        cr3.f(aVar, "multiCallback");
        this.a = mg5Var;
        this.b = t50Var;
        this.c = aVar;
    }

    @Override // com.chad.library.adapter.base.binder.BaseItemBinder
    /* renamed from: a */
    public void convert(DownloadingViewHolder downloadingViewHolder, DownloadData downloadData) {
        TaskCardModel taskCardModel;
        cr3.f(downloadingViewHolder, "holder");
        cr3.f(downloadData, "data");
        if (downloadData.d() instanceof VideoMyThingsCardModel) {
            Object d = downloadData.d();
            cr3.d(d, "null cannot be cast to non-null type com.snaptube.premium.model.VideoMyThingsCardModel");
            taskCardModel = ((VideoMyThingsCardModel) d).k();
        } else {
            Object d2 = downloadData.d();
            cr3.d(d2, "null cannot be cast to non-null type com.phoenix.download.card.model.TaskCardModel");
            taskCardModel = (TaskCardModel) d2;
        }
        downloadingViewHolder.U(this.c, taskCardModel, this.a);
    }

    @Override // com.chad.library.adapter.base.binder.BaseItemBinder
    /* renamed from: b */
    public DownloadingViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        cr3.f(viewGroup, "parent");
        Context context = viewGroup.getContext();
        cr3.e(context, "parent.context");
        return new DownloadingViewHolder(new ItemViewWrapper(viewGroup.getContext(), new DownloadingItemView(context, null, 0, 6, null), this.b), this.b);
    }
}
