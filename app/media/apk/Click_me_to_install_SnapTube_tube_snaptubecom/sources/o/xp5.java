package o;

import androidx.recyclerview.widget.g;
import com.dayuwuxian.clean.bean.PhotoHeader;
import com.dayuwuxian.clean.bean.PhotoItemData;
/* loaded from: classes2.dex */
public final class xp5 extends g.f {
    @Override // androidx.recyclerview.widget.g.f
    /* renamed from: a */
    public boolean areContentsTheSame(PhotoItemData photoItemData, PhotoItemData photoItemData2) {
        cr3.f(photoItemData, "oldItem");
        cr3.f(photoItemData2, "newItem");
        return cr3.a(photoItemData, photoItemData2);
    }

    @Override // androidx.recyclerview.widget.g.f
    /* renamed from: b */
    public boolean areItemsTheSame(PhotoItemData photoItemData, PhotoItemData photoItemData2) {
        cr3.f(photoItemData, "oldItem");
        cr3.f(photoItemData2, "newItem");
        if ((photoItemData.getData() instanceof PhotoHeader) && (photoItemData2.getData() instanceof PhotoHeader)) {
            return cr3.a(((PhotoHeader) photoItemData.getData()).getTag(), ((PhotoHeader) photoItemData2.getData()).getTag());
        }
        return cr3.a(photoItemData, photoItemData2);
    }

    @Override // androidx.recyclerview.widget.g.f
    /* renamed from: c */
    public Object getChangePayload(PhotoItemData photoItemData, PhotoItemData photoItemData2) {
        cr3.f(photoItemData, "oldItem");
        cr3.f(photoItemData2, "newItem");
        if (photoItemData2.getData() instanceof PhotoHeader) {
            return Long.valueOf(((PhotoHeader) photoItemData2.getData()).getAllSize());
        }
        return super.getChangePayload(photoItemData, photoItemData2);
    }
}
