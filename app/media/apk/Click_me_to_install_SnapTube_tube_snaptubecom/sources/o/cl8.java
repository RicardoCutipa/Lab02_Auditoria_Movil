package o;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseBinderAdapter;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.dayuwuxian.safebox.bean.MediaFile;
import com.dayuwuxian.safebox.bean.MediaType;
import java.util.Iterator;
import java.util.List;
import o.km7;
/* loaded from: classes2.dex */
public final class cl8 extends BaseBinderAdapter implements LoadMoreModule {
    public final Fragment a;
    public final km7.b b;
    public final RecyclerView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cl8(Fragment fragment, km7.b bVar, RecyclerView recyclerView) {
        super(null, 1, null);
        cr3.f(fragment, "fragment");
        cr3.f(bVar, "multiOwners");
        cr3.f(recyclerView, "recyclerView");
        this.a = fragment;
        this.b = bVar;
        this.c = recyclerView;
        addItemBinder(2, MediaFile.class, new tk8(bVar), null);
        addItemBinder(1, MediaFile.class, new tk8(bVar), null);
        addItemBinder(3, MediaFile.class, new al8(bVar), null);
        addItemBinder(8000, sk8.class, new rk8(new View.OnClickListener() { // from class: o.bl8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                cl8.r(cl8.this, view);
            }
        }), null);
    }

    public static final void r(cl8 cl8Var, View view) {
        cr3.f(cl8Var, "this$0");
        cl8Var.s();
    }

    @Override // com.chad.library.adapter.base.BaseBinderAdapter, com.chad.library.adapter.base.BaseQuickAdapter
    public int getDefItemViewType(int i) {
        Object obj = getData().get(i);
        cr3.d(obj, "null cannot be cast to non-null type com.chad.library.adapter.base.entity.MultiItemEntity");
        return ((MultiItemEntity) obj).getItemType();
    }

    public final void s() {
        km7 S = this.b.S();
        if (S.getSelectedPositions().size() < getData().size() - 1) {
            int size = getData().size();
            for (int i = 1; i < size; i++) {
                S.setSelected(i, getItemId(i), true);
            }
            return;
        }
        S.clearSelections();
    }

    public final void t(List list) {
        cr3.f(list, "pathList");
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            Iterator<Object> it3 = getData().iterator();
            int i = 0;
            while (true) {
                if (it3.hasNext()) {
                    Object next = it3.next();
                    String str2 = null;
                    if (!(next instanceof MediaFile)) {
                        next = null;
                    }
                    MediaFile mediaFile = (MediaFile) next;
                    if (mediaFile != null) {
                        str2 = mediaFile.h();
                    }
                    if (cr3.a(str2, str)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i != -1) {
                remove(i);
            }
        }
    }

    public final void u(int i, List list, List list2) {
        cr3.f(list, "dataList");
        cr3.f(list2, "selectIndexList");
        getData().clear();
        if (i == MediaType.AUDIO.getId() || i == MediaType.VIDEO.getId()) {
            getData().add(new sk8(this.b.S(), list.size(), 0, 4, null));
        }
        getData().addAll(list);
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            int intValue = ((Number) it2.next()).intValue();
            if (i != MediaType.IMAGE.getId()) {
                intValue++;
            }
            if (intValue >= 0 && intValue < getData().size()) {
                this.b.S().setSelected(intValue, getItemId(intValue), true);
            }
        }
        notifyDataSetChanged();
    }
}
