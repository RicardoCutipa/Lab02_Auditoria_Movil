package o;

import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.binder.BaseItemBinder;
import com.snaptube.mixed_list.view.ItemViewWrapper;
import com.snaptube.premium.R;
import com.snaptube.premium.files.binder.viewholder.DownloadedItemViewHolder;
import com.snaptube.premium.files.pojo.DownloadData;
import com.snaptube.premium.model.VideoMyThingsCardModel;
import java.util.List;
import o.km7;
/* loaded from: classes4.dex */
public final class ut1 extends BaseItemBinder {
    public final boolean a;
    public final km7.b b;

    public ut1(boolean z, km7.b bVar) {
        cr3.f(bVar, "multiSelectorOwner");
        this.a = z;
        this.b = bVar;
    }

    @Override // com.chad.library.adapter.base.binder.BaseItemBinder
    /* renamed from: a */
    public void convert(DownloadedItemViewHolder downloadedItemViewHolder, DownloadData downloadData) {
        cr3.f(downloadedItemViewHolder, "holder");
        cr3.f(downloadData, "data");
        downloadedItemViewHolder.W(this.b, (VideoMyThingsCardModel) downloadData.d());
    }

    @Override // com.chad.library.adapter.base.binder.BaseItemBinder
    /* renamed from: b */
    public void convert(DownloadedItemViewHolder downloadedItemViewHolder, DownloadData downloadData, List list) {
        boolean a;
        boolean a2;
        cr3.f(downloadedItemViewHolder, "holder");
        cr3.f(downloadData, "data");
        cr3.f(list, "payloads");
        for (Object obj : list) {
            boolean z = true;
            if (cr3.a(obj, 3)) {
                a = true;
            } else {
                a = cr3.a(obj, 1);
            }
            if (a) {
                a2 = true;
            } else {
                a2 = cr3.a(obj, 2);
            }
            if (!a2) {
                z = cr3.a(obj, 0);
            }
            if (z) {
                downloadedItemViewHolder.i0((VideoMyThingsCardModel) downloadData.d());
            }
        }
    }

    @Override // com.chad.library.adapter.base.binder.BaseItemBinder
    /* renamed from: c */
    public DownloadedItemViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        cr3.f(viewGroup, "parent");
        View c = bv8.c(viewGroup, R.layout.files_downloaded_item);
        if (!this.a) {
            c.findViewById(R.id.sub_action_button).setTag(R.id.more_from, "Downloaded");
        }
        return new DownloadedItemViewHolder(new ItemViewWrapper(c.getContext(), c, this.b.S()), this.b.S());
    }
}
