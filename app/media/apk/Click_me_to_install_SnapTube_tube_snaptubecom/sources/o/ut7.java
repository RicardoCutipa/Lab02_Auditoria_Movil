package o;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.BaseViewHolder;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.R;
import com.snaptube.premium.clean.CleanJunkStatusManager;
import com.snaptube.premium.configs.Config;
import com.wandoujia.download.storage.DownloadRootDirStore;
import com.wandoujia.download.utils.StorageUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes3.dex */
public final class ut7 extends r22 {
    public static final b g = new b(null);
    public final long a;
    public final String b;
    public c c;
    public d d;
    public RecyclerView e;
    public TextView f;

    /* loaded from: classes3.dex */
    public static final class a implements MultiItemEntity {
        @Override // com.chad.library.adapter.base.entity.MultiItemEntity
        public int getItemType() {
            return 1;
        }
    }

    /* loaded from: classes3.dex */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public interface c {
        void a();

        void b(String str, int i);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lo/ut7$d;", "Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter;", "Lcom/chad/library/adapter/base/entity/MultiItemEntity;", "Landroidx/recyclerview/widget/BaseViewHolder;", "<init>", "()V", "holder", "item", "Lo/dd8;", "m", "(Landroidx/recyclerview/widget/BaseViewHolder;Lcom/chad/library/adapter/base/entity/MultiItemEntity;)V", "Lo/ut7$e;", "storageInfo", com.mbridge.msdk.foundation.same.report.o.a, "(Landroidx/recyclerview/widget/BaseViewHolder;Lo/ut7$e;)V", "n", "(Landroidx/recyclerview/widget/BaseViewHolder;)V", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes3.dex */
    public static final class d extends BaseMultiItemQuickAdapter<MultiItemEntity, BaseViewHolder> {
        public d() {
            super(null, 1, null);
            addItemType(0, R.layout.choose_storage_item);
            addItemType(1, R.layout.choose_storage_clean_item);
        }

        @Override // com.chad.library.adapter.base.BaseQuickAdapter
        /* renamed from: m */
        public void convert(BaseViewHolder baseViewHolder, MultiItemEntity multiItemEntity) {
            cr3.f(baseViewHolder, "holder");
            cr3.f(multiItemEntity, "item");
            int itemType = multiItemEntity.getItemType();
            if (itemType != 0) {
                if (itemType == 1) {
                    n(baseViewHolder);
                    return;
                }
                return;
            }
            o(baseViewHolder, (e) multiItemEntity);
        }

        public final void n(BaseViewHolder baseViewHolder) {
            baseViewHolder.setText(R.id.tv_title, getContext().getString(R.string.change_path_clean_junk, e08.m(CleanJunkStatusManager.a.o())));
        }

        public final void o(BaseViewHolder baseViewHolder, e eVar) {
            int i;
            int i2;
            String string;
            int i3;
            int c = eVar.c();
            if (c == 0) {
                i = R.drawable.ic_choose_storage_internal_storage;
            } else {
                i = R.drawable.ic_choose_storage_sd_card;
            }
            baseViewHolder.setImageResource(R.id.iv_storage, i);
            Context context = getContext();
            if (c == 0) {
                i2 = R.string.storage_options_phone;
            } else {
                i2 = R.string.storage_options_Sdcard;
            }
            baseViewHolder.setText(R.id.tv_storage_name, context.getString(i2));
            if (eVar.e()) {
                string = getContext().getString(R.string.enough_space_reminder, e08.m(di2.y(eVar.b())), "");
            } else {
                string = getContext().getString(R.string.not_enough_space_reminder, e08.m(di2.y(eVar.b())), "");
            }
            cr3.e(string, "if (storageInfo.isEnough….toDouble()), \"\")\n      }");
            baseViewHolder.setText(R.id.tv_storage_desc, string);
            baseViewHolder.setImageResource(R.id.iv_action, R.drawable.selector_check_selector);
            baseViewHolder.setGone(R.id.progress_storage_space, false);
            ProgressBar progressBar = (ProgressBar) baseViewHolder.getView(R.id.progress_storage_space);
            Context context2 = getContext();
            if (eVar.e()) {
                i3 = R.drawable.bg_progress_bar_dialog;
            } else {
                i3 = R.drawable.bg_progress_bar_dialog_disable;
            }
            progressBar.setProgressDrawable(ContextCompat.getDrawable(context2, i3));
            ((ProgressBar) baseViewHolder.getView(R.id.progress_storage_space)).setProgress((int) ((((float) (eVar.d() - eVar.a())) / ((float) eVar.d())) * 100));
            DownloadRootDirStore downloadRootDirStore = DownloadRootDirStore.a;
            ((ImageView) baseViewHolder.getView(R.id.iv_action)).setSelected(downloadRootDirStore.o(eVar.b(), downloadRootDirStore.e()));
            ev8.f(baseViewHolder.itemView, eVar.e());
        }
    }

    /* loaded from: classes3.dex */
    public static final class e implements MultiItemEntity {
        public final int a;
        public final String b;
        public final long c;
        public final long d;
        public final long e;
        public final boolean f;

        public e(int i, String str, long j) {
            cr3.f(str, "storagePath");
            this.a = i;
            this.b = str;
            this.c = j;
            this.d = di2.y(str);
            this.e = di2.x(str);
            this.f = com.phoenix.download.b.e(str, j);
        }

        public final long a() {
            return this.d;
        }

        public final String b() {
            return this.b;
        }

        public final int c() {
            return this.a;
        }

        public final long d() {
            return this.e;
        }

        public final boolean e() {
            return this.f;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            if (this.a == eVar.a && cr3.a(this.b, eVar.b) && this.c == eVar.c) {
                return true;
            }
            return false;
        }

        @Override // com.chad.library.adapter.base.entity.MultiItemEntity
        public int getItemType() {
            return 0;
        }

        public int hashCode() {
            return (((this.a * 31) + this.b.hashCode()) * 31) + gq5.a(this.c);
        }

        public String toString() {
            int i = this.a;
            String str = this.b;
            long j = this.c;
            return "StorageInfo(storageType=" + i + ", storagePath=" + str + ", requiredSize=" + j + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ut7(Context context, long j, String str) {
        super(context);
        cr3.f(context, "context");
        cr3.f(str, IntentUtil.POS);
        this.a = j;
        this.b = str;
    }

    private final CharSequence f() {
        String p = rm.p(this.a);
        String string = getContext().getString(R.string.change_path_notice1, p, "");
        cr3.e(string, "context.getString(com.wa…th_notice1, sizeText, \"\")");
        SpannableString spannableString = new SpannableString(string);
        cr3.e(p, "sizeText");
        int c0 = StringsKt__StringsKt.c0(string, p, 0, false, 6, null);
        spannableString.setSpan(new StyleSpan(1), c0, p.length() + c0, 17);
        return spannableString;
    }

    public static final void h(ut7 ut7Var, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        cr3.f(ut7Var, "this$0");
        cr3.f(baseQuickAdapter, "<anonymous parameter 0>");
        cr3.f(view, "<anonymous parameter 1>");
        d dVar = ut7Var.d;
        if (dVar == null) {
            cr3.w("storageAdapter");
            dVar = null;
        }
        MultiItemEntity multiItemEntity = (MultiItemEntity) dVar.getItem(i);
        int itemType = multiItemEntity.getItemType();
        if (itemType != 0) {
            if (itemType == 1) {
                es1.d(CleanJunkStatusManager.a.o());
                c cVar = ut7Var.c;
                if (cVar != null) {
                    cVar.a();
                    return;
                }
                return;
            }
            return;
        }
        cr3.d(multiItemEntity, "null cannot be cast to non-null type com.phoenix.download.dialog.SwitchStorageDialog.StorageInfo");
        e eVar = (e) multiItemEntity;
        String b2 = eVar.b();
        c cVar2 = ut7Var.c;
        if (cVar2 != null) {
            cVar2.b(b2, eVar.c());
        }
        if (eVar.c() == 0) {
            es1.c(ut7Var.b, true, CleanJunkStatusManager.a.o());
        }
    }

    @Override // o.r22
    public int c() {
        return R.layout.dialog_choose_storage;
    }

    public final void g() {
        d dVar = new d();
        ArrayList arrayList = new ArrayList();
        List<Pair> j = StorageUtil.j();
        if (j.isEmpty()) {
            String K = Config.K();
            int i = !StorageUtil.n(K) ? 1 : 0;
            cr3.e(K, "downloadRootDir");
            arrayList.add(new e(i, K, this.a));
        } else {
            cr3.e(j, "storagePaths");
            for (Pair pair : j) {
                Integer num = (Integer) pair.second;
                String str = (String) pair.first;
                cr3.e(num, "storageType");
                int intValue = num.intValue();
                cr3.e(str, "storagePath");
                arrayList.add(new e(intValue, str, this.a));
            }
        }
        if (cq0.a(Long.valueOf(CleanJunkStatusManager.a.o()))) {
            arrayList.add(new a());
        }
        dVar.setNewInstance(arrayList);
        RecyclerView recyclerView = this.e;
        if (recyclerView != null) {
            recyclerView.setAdapter(dVar);
        }
        this.d = dVar;
    }

    public final void i(c cVar) {
        this.c = cVar;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.e = (RecyclerView) findViewById(R.id.rv_storage);
        this.f = (TextView) findViewById(R.id.tv_title);
        g();
        RecyclerView recyclerView = this.e;
        if (recyclerView != null) {
            recyclerView.addItemDecoration(new zz3(getContext(), 1, R.drawable.dialog_item_divider, false));
        }
        TextView textView = this.f;
        if (textView != null) {
            textView.setText(f());
        }
        d dVar = this.d;
        if (dVar == null) {
            cr3.w("storageAdapter");
            dVar = null;
        }
        dVar.setOnItemClickListener(new OnItemClickListener() { // from class: o.tt7
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                ut7.h(ut7.this, baseQuickAdapter, view, i);
            }
        });
        es1.f(CleanJunkStatusManager.a.o(), this.b);
    }
}
