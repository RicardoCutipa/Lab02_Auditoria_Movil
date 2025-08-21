package com.snaptube.premium.files.downloaded.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import com.chad.library.adapter.base.BaseBinderAdapter;
import com.chad.library.adapter.base.binder.BaseItemBinder;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.mbridge.msdk.MBridgeConstans;
import com.phoenix.card.models.CardViewModel;
import com.phoenix.download.card.model.TaskCardModel;
import com.snaptube.multiselect.pojo.SelectAllStatus;
import com.snaptube.premium.R;
import com.snaptube.premium.ads.AdOldListDelegate;
import com.snaptube.premium.files.binder.viewholder.DownloadedItemViewHolder;
import com.snaptube.premium.files.downloaded.adapter.DownloadedTaskAdapter;
import com.snaptube.premium.files.pojo.DownloadData;
import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.snaptube.premium.model.VideoMyThingsCardModel;
import com.snaptube.premium.views.DownloadEmptyView;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.b;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.av1;
import o.ay7;
import o.cr3;
import o.e74;
import o.i14;
import o.it3;
import o.k24;
import o.km7;
import o.kt1;
import o.lt1;
import o.ma8;
import o.nf1;
import o.pn2;
import o.pp1;
import o.s17;
import o.tu2;
import o.ut1;
import o.vu0;
import o.wu0;
import o.yp1;
import o.zd0;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class DownloadedTaskAdapter extends BaseBinderAdapter implements LoadMoreModule {
    public static final a j = new a(null);
    public final Fragment a;
    public final km7.b b;
    public final RecyclerView c;
    public final boolean d;
    public final i14 e;
    public List f;
    public int g;
    public it3 h;
    public final i14 i;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public /* synthetic */ DownloadedTaskAdapter(Fragment fragment, km7.b bVar, RecyclerView recyclerView, boolean z, int i, nf1 nf1Var) {
        this(fragment, bVar, recyclerView, (i & 8) != 0 ? false : z);
    }

    private final AdOldListDelegate J() {
        return (AdOldListDelegate) this.i.getValue();
    }

    private final boolean S(int i) {
        int itemViewType = getItemViewType(i);
        if (itemViewType == 2 || itemViewType == 1) {
            return true;
        }
        return false;
    }

    public static final void W() {
        RxBus.d().f(1249);
    }

    private final void Z() {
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

    public static final void b0(List list, List list2, DownloadedTaskAdapter downloadedTaskAdapter) {
        cr3.f(downloadedTaskAdapter, "this$0");
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                DownloadData i = yp1.a.i(downloadedTaskAdapter.f, ((Number) it2.next()).longValue());
                if (i != null) {
                    downloadedTaskAdapter.remove(i);
                }
            }
        }
        if (list2 != null) {
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                DownloadData j2 = yp1.a.j(downloadedTaskAdapter.f, (String) it3.next());
                if (j2 != null) {
                    downloadedTaskAdapter.remove(j2);
                }
            }
        }
        downloadedTaskAdapter.V();
    }

    public static final void f0(DownloadedTaskAdapter downloadedTaskAdapter, List list) {
        cr3.f(downloadedTaskAdapter, "this$0");
        cr3.f(list, "$filterList");
        List<Object> data = downloadedTaskAdapter.getData();
        cr3.d(data, "null cannot be cast to non-null type kotlin.collections.MutableList<com.snaptube.premium.files.pojo.DownloadData<*>>");
        g.e b = g.b(new lt1(ma8.c(data), list));
        cr3.e(b, "calculateDiff(\n         …ist\n          )\n        )");
        downloadedTaskAdapter.setDiffNewData(b, ma8.c(list));
        downloadedTaskAdapter.V();
    }

    public static final void u(DownloadedTaskAdapter downloadedTaskAdapter, View view) {
        cr3.f(downloadedTaskAdapter, "this$0");
        downloadedTaskAdapter.Z();
    }

    public final boolean D() {
        if (R()) {
            g0();
            if (this.f.isEmpty()) {
                Y(true);
            }
            return true;
        }
        return false;
    }

    public final boolean E(int i, DownloadData downloadData) {
        CardViewModel.MediaType mediaType;
        CardViewModel B = ((VideoMyThingsCardModel) downloadData.d()).B();
        if (B != null) {
            mediaType = B.getMediaType();
        } else {
            mediaType = null;
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && (mediaType == CardViewModel.MediaType.VIDEO || mediaType == CardViewModel.MediaType.AUDIO || mediaType == CardViewModel.MediaType.AUDIO_WITH_META || mediaType == CardViewModel.MediaType.AD)) {
                    return false;
                }
            } else if (mediaType != CardViewModel.MediaType.AUDIO && mediaType != CardViewModel.MediaType.AUDIO_WITH_META) {
                return false;
            }
        } else if (mediaType != CardViewModel.MediaType.VIDEO) {
            return false;
        }
        return true;
    }

    public final void F(int i) {
        this.g = i;
        if (this.f.isEmpty()) {
            g0();
            return;
        }
        List I = I(i);
        if (I.isEmpty()) {
            g0();
        } else {
            e0(I);
        }
    }

    public final int G() {
        LinearLayoutManager linearLayoutManager;
        int i;
        RecyclerView.LayoutManager layoutManager = this.c.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        } else {
            linearLayoutManager = null;
        }
        if (linearLayoutManager != null) {
            i = linearLayoutManager.findFirstVisibleItemPosition();
        } else {
            i = 0;
        }
        int i2 = -1;
        if (i < getData().size() && i >= 0) {
            int i3 = 0;
            while (true) {
                Object obj = getData().get(i3);
                if (!(obj instanceof DownloadData)) {
                    obj = null;
                }
                DownloadData downloadData = (DownloadData) obj;
                if (downloadData != null && downloadData.g() == 2) {
                    i2++;
                }
                if (i3 == i) {
                    break;
                }
                i3++;
            }
        }
        if (i2 <= 0) {
            return 0;
        }
        return i2;
    }

    public final DownloadedItemViewHolder H(String str) {
        DownloadedItemViewHolder downloadedItemViewHolder;
        RecyclerView.a0 findViewHolderForAdapterPosition;
        String str2;
        VideoMyThingsCardModel videoMyThingsCardModel;
        e74 q;
        LocalVideoAlbumInfo n;
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        Iterator<Object> it2 = getData().iterator();
        int i = 0;
        while (true) {
            downloadedItemViewHolder = null;
            if (it2.hasNext()) {
                Object next = it2.next();
                if (!(next instanceof DownloadData)) {
                    next = null;
                }
                DownloadData downloadData = (DownloadData) next;
                if (downloadData != null && (videoMyThingsCardModel = (VideoMyThingsCardModel) downloadData.d()) != null && (q = videoMyThingsCardModel.q()) != null && (n = q.n()) != null) {
                    str2 = n.getFilePath();
                } else {
                    str2 = null;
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
        if (i < 0 || (findViewHolderForAdapterPosition = this.c.findViewHolderForAdapterPosition(i)) == null) {
            return null;
        }
        cr3.e(findViewHolderForAdapterPosition, "findViewHolderForAdapterPosition(index)");
        if (findViewHolderForAdapterPosition instanceof DownloadedItemViewHolder) {
            downloadedItemViewHolder = findViewHolderForAdapterPosition;
        }
        return downloadedItemViewHolder;
    }

    public final List I(int i) {
        if (i == 0) {
            return new ArrayList(this.f);
        }
        List list = this.f;
        List j2 = vu0.j();
        for (Object obj : list) {
            if (E(i, (DownloadData) obj)) {
                if (j2.isEmpty()) {
                    j2 = new ArrayList();
                }
                ma8.c(j2).add(obj);
            }
        }
        return j2;
    }

    public final int K() {
        int itemCount = getItemCount();
        int i = 0;
        for (int i2 = 0; i2 < itemCount; i2++) {
            if (S(i2)) {
                i++;
            }
        }
        return i;
    }

    public final List L() {
        return this.f;
    }

    public final DownloadEmptyView M() {
        return (DownloadEmptyView) this.e.getValue();
    }

    public final List N() {
        List selectedPositions = this.b.S().getSelectedPositions();
        cr3.e(selectedPositions, "multiOwners.getMultiSelector().selectedPositions");
        ArrayList<Integer> arrayList = new ArrayList();
        for (Object obj : selectedPositions) {
            Integer num = (Integer) obj;
            cr3.e(num, "it");
            if (num.intValue() >= 0 && num.intValue() < getData().size()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(wu0.t(arrayList, 10));
        for (Integer num2 : arrayList) {
            List<Object> data = getData();
            cr3.e(num2, "it");
            Object obj2 = data.get(num2.intValue());
            cr3.d(obj2, "null cannot be cast to non-null type com.snaptube.premium.files.pojo.DownloadData<com.snaptube.premium.model.VideoMyThingsCardModel>");
            arrayList2.add(Long.valueOf(((VideoMyThingsCardModel) ((DownloadData) obj2).d()).q().n().getId()));
        }
        return arrayList2;
    }

    public final List O() {
        List<Object> data = getData();
        ArrayList arrayList = new ArrayList();
        for (Object obj : data) {
            cr3.d(obj, "null cannot be cast to non-null type com.snaptube.premium.files.pojo.DownloadData<*>");
            DownloadData downloadData = (DownloadData) obj;
            if (downloadData.g() == 2 || downloadData.g() == 1) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final int P() {
        int i = this.g;
        if (i == 0) {
            return R.string.files_no_files;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return R.string.files_no_files;
                }
                return R.string.files_no_picture;
            }
            return R.string.files_no_music;
        }
        return R.string.files_no_video;
    }

    public final DownloadEmptyView Q() {
        return DownloadEmptyView.C.a(getContext(), P(), false);
    }

    public final boolean R() {
        if (K() <= 0) {
            return true;
        }
        return false;
    }

    public final boolean T() {
        RecyclerView.LayoutManager layoutManager = this.c.getLayoutManager();
        cr3.d(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        if (((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition() == 0) {
            return true;
        }
        return false;
    }

    public final void U() {
        ViewGroup.LayoutParams layoutParams = M().getLayoutParams();
        cr3.d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = pn2.a(64.0f);
        M().requestLayout();
    }

    public final void V() {
        this.c.postDelayed(new Runnable() { // from class: o.fu1
            @Override // java.lang.Runnable
            public final void run() {
                DownloadedTaskAdapter.W();
            }
        }, 30L);
    }

    public final void X(long j2) {
        int i = 0;
        for (Object obj : getData()) {
            int i2 = i + 1;
            if (i < 0) {
                vu0.s();
            }
            cr3.d(obj, "null cannot be cast to non-null type com.snaptube.premium.files.pojo.DownloadData<*>");
            if (((DownloadData) obj).a(j2)) {
                notifyItemChanged(i + getHeaderLayoutCount());
                return;
            }
            i = i2;
        }
    }

    public final void Y(boolean z) {
        if (!this.d) {
            RxBus.d().g(1248, Boolean.valueOf(z));
        }
    }

    public final void a0(final List list, final List list2) {
        ProductionEnv.debugLog("DownloadedTaskAdapter", "removeDownloadDataList...");
        this.c.post(new Runnable() { // from class: o.hu1
            @Override // java.lang.Runnable
            public final void run() {
                DownloadedTaskAdapter.b0(list, list2, this);
            }
        });
    }

    public final void c0(List list) {
        it3 d;
        cr3.f(list, "list");
        ProductionEnv.debugLog("DownloadedTaskAdapter", "setDownloadedList..." + list);
        if (list.isEmpty()) {
            this.f.clear();
            g0();
            Y(true);
            return;
        }
        it3 it3Var = this.h;
        if (it3Var != null) {
            it3.a.a(it3Var, null, 1, null);
        }
        d = zd0.d(k24.a(this.a), null, null, new DownloadedTaskAdapter$setDownloadedList$1(this, list, null), 3, null);
        this.h = d;
    }

    public final void d0(List list, List list2) {
        cr3.f(list, "list");
        cr3.f(list2, "selectIndexList");
        if (list.isEmpty()) {
            this.f.clear();
            g0();
            return;
        }
        ProductionEnv.debugLog("DownloadedTaskAdapter", "setDownloadedSelectList..." + list + " " + list2);
        this.f.addAll(list);
        getData().clear();
        getData().add(new SelectAllStatus(this.b.S(), list.size(), 0, 4, null));
        getData().addAll(list);
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            int intValue = ((Number) it2.next()).intValue() + 1;
            if (intValue >= 0 && intValue < getData().size()) {
                this.b.S().setSelected(intValue, getItemId(intValue), true);
            }
        }
        notifyDataSetChanged();
    }

    public final void e0(final List list) {
        ProductionEnv.debugLog("DownloadedTaskAdapter", "setFilterDownloadList..." + list);
        setList(vu0.j());
        this.c.post(new Runnable() { // from class: o.iu1
            @Override // java.lang.Runnable
            public final void run() {
                DownloadedTaskAdapter.f0(DownloadedTaskAdapter.this, list);
            }
        });
    }

    public final void g0() {
        setList(vu0.j());
        setEmptyView(M());
        M().q0(P());
        U();
        V();
    }

    @Override // com.chad.library.adapter.base.BaseBinderAdapter, com.chad.library.adapter.base.BaseQuickAdapter
    public int getDefItemViewType(int i) {
        Object obj = getData().get(i);
        cr3.d(obj, "null cannot be cast to non-null type com.chad.library.adapter.base.entity.MultiItemEntity");
        int itemType = ((MultiItemEntity) obj).getItemType();
        if (itemType != 100 && itemType != 101) {
            return itemType;
        }
        return (i << 16) | itemType;
    }

    @Override // com.chad.library.adapter.base.BaseBinderAdapter
    public BaseItemBinder getItemBinder(int i) {
        return super.getItemBinder(i & 65535);
    }

    public final void h0(TaskInfo taskInfo) {
        DownloadData downloadData;
        ay7 p;
        TaskInfo b;
        VideoMyThingsCardModel videoMyThingsCardModel;
        cr3.f(taskInfo, "taskInfo");
        int i = 0;
        for (Object obj : getData()) {
            int i2 = i + 1;
            if (i < 0) {
                vu0.s();
            }
            if (obj instanceof DownloadData) {
                TaskCardModel taskCardModel = null;
                if (obj instanceof DownloadData) {
                    downloadData = obj;
                } else {
                    downloadData = null;
                }
                DownloadData downloadData2 = downloadData;
                if (downloadData2 != null && (videoMyThingsCardModel = (VideoMyThingsCardModel) downloadData2.d()) != null) {
                    taskCardModel = videoMyThingsCardModel.k();
                }
                if (taskCardModel != null && (p = taskCardModel.p()) != null && (b = p.b()) != null && b.a == taskInfo.a) {
                    DownloadData g = yp1.a.g(taskInfo);
                    getData().remove(i);
                    getData().add(i, g);
                    this.f.remove(CollectionsKt___CollectionsKt.d0(this.f, obj));
                    this.f.add(g);
                    notifyItemChanged(i + getHeaderLayoutCount());
                    return;
                }
            }
            i = i2;
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void remove(Object obj) {
        cr3.f(obj, "data");
        ProductionEnv.debugLog("DownloadedTaskAdapter", "remove..." + obj);
        ma8.a(this.f).remove(obj);
        super.remove((DownloadedTaskAdapter) obj);
        D();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadedTaskAdapter(Fragment fragment, km7.b bVar, RecyclerView recyclerView, boolean z) {
        super(null, 1, null);
        cr3.f(fragment, "fragment");
        cr3.f(bVar, "multiOwners");
        cr3.f(recyclerView, "recyclerView");
        this.a = fragment;
        this.b = bVar;
        this.c = recyclerView;
        this.d = z;
        this.e = b.b(new tu2() { // from class: com.snaptube.premium.files.downloaded.adapter.DownloadedTaskAdapter$emptyView$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final DownloadEmptyView invoke() {
                DownloadEmptyView Q;
                Q = DownloadedTaskAdapter.this.Q();
                return Q;
            }
        });
        this.f = new ArrayList();
        this.i = b.b(new tu2() { // from class: com.snaptube.premium.files.downloaded.adapter.DownloadedTaskAdapter$adOldListDelegate$2
            @Override // o.tu2
            @NotNull
            public final AdOldListDelegate invoke() {
                return new AdOldListDelegate(AdOldListDelegate.ListType.DOWNLOAD, true);
            }
        });
        addItemBinder(2, DownloadData.class, new ut1(false, bVar), null);
        addItemBinder(1, DownloadData.class, new av1(null, bVar.S(), bVar), null);
        addItemBinder(10, SelectAllStatus.class, new s17(new View.OnClickListener() { // from class: o.gu1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DownloadedTaskAdapter.u(DownloadedTaskAdapter.this, view);
            }
        }), null);
        addItemBinder(100, DownloadData.class, new pp1(J()), null);
        addItemBinder(101, DownloadData.class, new kt1(), null);
    }
}
