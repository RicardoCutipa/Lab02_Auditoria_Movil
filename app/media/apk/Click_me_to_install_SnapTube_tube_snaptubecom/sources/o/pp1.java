package o;

import android.view.ViewGroup;
import com.chad.library.adapter.base.binder.BaseItemBinder;
import com.snaptube.premium.ads.AdOldListDelegate;
import com.snaptube.premium.files.pojo.DownloadData;
import com.snaptube.premium.model.VideoMyThingsCardModel;
/* loaded from: classes4.dex */
public final class pp1 extends BaseItemBinder {
    public final AdOldListDelegate a;

    public pp1(AdOldListDelegate adOldListDelegate) {
        cr3.f(adOldListDelegate, "adOldListDelegate");
        this.a = adOldListDelegate;
    }

    @Override // com.chad.library.adapter.base.binder.BaseItemBinder
    /* renamed from: a */
    public void convert(AdOldListDelegate.AdViewHolder adViewHolder, DownloadData downloadData) {
        cr3.f(adViewHolder, "holder");
        cr3.f(downloadData, "data");
        adViewHolder.O(yp1.a.d((VideoMyThingsCardModel) downloadData.d()));
    }

    @Override // com.chad.library.adapter.base.binder.BaseItemBinder
    /* renamed from: b */
    public AdOldListDelegate.AdViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        cr3.f(viewGroup, "parent");
        AdOldListDelegate.AdViewHolder a = this.a.a(viewGroup.getContext());
        cr3.e(a, "adOldListDelegate.createViewHolder(parent.context)");
        return a;
    }
}
