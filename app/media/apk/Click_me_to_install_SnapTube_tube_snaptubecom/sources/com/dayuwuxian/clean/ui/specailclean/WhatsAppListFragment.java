package com.dayuwuxian.clean.ui.specailclean;

import android.app.Activity;
import android.content.DialogInterface;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dayuwuxian.clean.R$drawable;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.bean.SpecialItem;
import com.dayuwuxian.clean.ui.base.BaseCleanFragment;
import com.dayuwuxian.clean.ui.specailclean.WhatsAppListFragment;
import com.dayuwuxian.clean.util.AppUtil;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.R$plurals;
import com.wandoujia.base.R$string;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.base.utils.ThreadPool;
import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import o.aq0;
import o.cj7;
import o.do7;
import o.hl0;
import o.nf3;
import o.pd1;
import o.q18;
import o.qq4;
import o.re7;
import o.w09;
import o.x09;
import o.zp0;
/* loaded from: classes2.dex */
public class WhatsAppListFragment extends BaseCleanFragment implements View.OnClickListener {
    public List n;
    public w09 p;
    public TextView q;
    public boolean t;
    public String u;
    public boolean v;
    public BigDecimal w;
    public boolean x;
    public boolean z;

    /* renamed from: o  reason: collision with root package name */
    public long f106o = 0;
    public final Set r = new HashSet();
    public final Set s = new HashSet();
    public Object y = new Object();

    public static /* synthetic */ int I3(SpecialItem specialItem, SpecialItem specialItem2) {
        return specialItem2.getDate().compareTo(specialItem.getDate());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J3(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (!((x09) this.p.getItem(i)).isHeader()) {
            q2(new File(((SpecialItem) ((x09) this.p.getItem(i)).e().a()).getPath()));
        }
    }

    public static WhatsAppListFragment S3(List list, String str, Long l) {
        WhatsAppListFragment whatsAppListFragment = new WhatsAppListFragment();
        whatsAppListFragment.n = list;
        whatsAppListFragment.u = str;
        whatsAppListFragment.f106o = l.longValue();
        return whatsAppListFragment;
    }

    private void T3() {
        int i;
        nf3 property = ReportPropertyBuilder.e().setEventName("Clean").setAction("whatsapp_detail_page_exposure").setProperty("file_type", F3()).setProperty("total_scan_size", Long.valueOf(this.f106o / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED));
        List list = this.n;
        if (list != null) {
            i = list.size();
        } else {
            i = 0;
        }
        nf3 property2 = property.setProperty("task_amount", Integer.valueOf(i));
        ProductionEnv.debugLog("SpecialClean", property2.toString());
        property2.reportEvent();
    }

    public final void C3(Menu menu) {
        int i;
        menu.clear();
        SubMenu addSubMenu = menu.addSubMenu(0, R$id.menu_select_all_file, 0, R$string.menu_sort_playlist_title);
        if (this.v) {
            i = R$drawable.ic_unselect_all_old;
        } else {
            i = R$drawable.ic_select_all_old;
        }
        addSubMenu.setIcon(i);
        qq4.h(addSubMenu.getItem(), 2);
    }

    public final void D3() {
        boolean z = !this.v;
        this.v = z;
        if (!z) {
            this.r.clear();
        }
        for (T t : this.p.getData()) {
            if (t.isHeader()) {
                t.h(this.v);
                if (this.v) {
                    this.s.add(t);
                } else {
                    this.s.remove(t);
                }
            } else {
                t.i(this.v);
                if (this.v) {
                    this.r.add(t);
                }
            }
        }
        W3(this.r);
        this.p.notifyDataSetChanged();
    }

    public final List E3(List list) {
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        Collections.sort(list, new Comparator() { // from class: o.e19
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int I3;
                I3 = WhatsAppListFragment.I3((SpecialItem) obj, (SpecialItem) obj2);
                return I3;
            }
        });
        Iterator it2 = list.iterator();
        String str = null;
        x09 x09Var = null;
        while (it2.hasNext()) {
            SpecialItem specialItem = (SpecialItem) it2.next();
            String b = pd1.b(specialItem.getDate());
            if (!TextUtils.equals(str, b)) {
                x09Var = new x09(true, null, null);
                x09Var.k(b);
                arrayList.add(x09Var);
                str = b;
            }
            if (x09Var != null) {
                x09Var.l(x09Var.d() + specialItem.getSize());
            }
            arrayList.add(new x09(false, x09Var, new hl0(specialItem, false)));
        }
        return arrayList;
    }

    public final String F3() {
        if (TextUtils.equals(this.u, "Video")) {
            return "videos";
        }
        if (TextUtils.equals(this.u, "Images")) {
            return "images";
        }
        if (TextUtils.equals(this.u, "Audio")) {
            return "music";
        }
        if (TextUtils.equals(this.u, "Documents")) {
            return "documents";
        }
        if (TextUtils.equals(this.u, "Stickers")) {
            return "stickers";
        }
        if (TextUtils.equals(this.u, "VoiceNotes")) {
            return "voice";
        }
        return "un_known";
    }

    public long G3(Set set) {
        Iterator it2 = set.iterator();
        int i = 0;
        while (it2.hasNext()) {
            i = (int) (i + ((SpecialItem) ((x09) it2.next()).e().a()).getSize());
        }
        return i;
    }

    public final int H3() {
        if (TextUtils.equals(this.u, "Video")) {
            return R$string.search_video;
        }
        if (TextUtils.equals(this.u, "Images")) {
            return R$string.wacleaner_images_title;
        }
        if (TextUtils.equals(this.u, "Audio")) {
            return R$string.wacleaner_audio_title;
        }
        if (TextUtils.equals(this.u, "Documents")) {
            return R$string.wacleaner_documents_title;
        }
        if (TextUtils.equals(this.u, "Stickers")) {
            return R$string.wacleaner_stickers_title;
        }
        if (TextUtils.equals(this.u, "VoiceNotes")) {
            return R$string.wacleaner_voice_title;
        }
        return R$string.wacleaner_voice_title;
    }

    public final /* synthetic */ void K3(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        boolean z;
        if (this.z) {
            return;
        }
        x09 x09Var = (x09) this.p.getItem(i);
        boolean z2 = false;
        if (x09Var.isHeader()) {
            x09Var.h(!x09Var.f());
            int i2 = 1;
            for (int i3 = i + 1; i3 < this.p.getData().size() && !((x09) this.p.getItem(i3)).isHeader(); i3++) {
                ((x09) this.p.getItem(i3)).i(x09Var.f());
                i2++;
                if (((x09) this.p.getItem(i3)).g()) {
                    this.r.add((x09) this.p.getItem(i3));
                } else {
                    this.r.remove(this.p.getItem(i3));
                }
            }
            if (x09Var.f()) {
                this.s.add(x09Var);
            } else {
                this.s.remove(x09Var);
            }
            this.p.notifyItemRangeChanged(i, i2, this.y);
        } else {
            x09Var.i(!x09Var.g());
            if (x09Var.g()) {
                this.r.add(x09Var);
            } else {
                this.r.remove(x09Var);
            }
            x09 c = x09Var.c();
            if (x09Var.c().a() == x09Var.c().d()) {
                z = true;
            } else {
                z = false;
            }
            c.h(z);
            if (x09Var.c().f()) {
                this.s.add(x09Var.c());
            } else {
                this.s.remove(x09Var.c());
            }
            this.p.notifyItemChanged(i, this.y);
            w09 w09Var = this.p;
            w09Var.notifyItemChanged(w09Var.getData().indexOf(x09Var.c()), this.y);
        }
        if (this.s.size() + this.r.size() == this.p.getData().size()) {
            z2 = true;
        }
        X3(z2);
        W3(this.r);
    }

    public final /* synthetic */ void L3(Activity activity) {
        if (this.r.size() > 0) {
            this.t = true;
            for (x09 x09Var : this.r) {
                this.p.remove((w09) x09Var);
            }
            for (x09 x09Var2 : this.s) {
                this.p.remove((w09) x09Var2);
            }
            if (this.p.getData().size() > 0) {
                this.p.notifyDataSetChanged();
                this.x = false;
            } else {
                this.x = true;
                onBackPressed();
            }
        }
        W3(Collections.EMPTY_SET);
        if (R3(activity)) {
            zp0.j(G3(this.r) + zp0.e());
        }
    }

    public final /* synthetic */ void M3() {
        this.r.clear();
        W3(this.r);
        this.z = false;
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public void N2() {
        super.N2();
        T3();
    }

    public final /* synthetic */ void N3(List list) {
        boolean z;
        V3(this.r);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            x09 x09Var = (x09) it2.next();
            try {
                z = new File(((SpecialItem) x09Var.e().a()).getPath()).delete();
            } catch (Exception e) {
                e.printStackTrace();
                z = false;
            }
            if (z) {
                cj7.a.b((SpecialItem) x09Var.e().a());
            }
        }
        if (!this.x) {
            RxBus.d().f(1162);
        }
        q18.c(new Runnable() { // from class: o.g19
            @Override // java.lang.Runnable
            public final void run() {
                WhatsAppListFragment.this.M3();
            }
        });
    }

    public final /* synthetic */ void O3() {
        final ArrayList arrayList = new ArrayList(this.r);
        ThreadPool.a(new Runnable() { // from class: o.f19
            @Override // java.lang.Runnable
            public final void run() {
                WhatsAppListFragment.this.N3(arrayList);
            }
        });
    }

    public final /* synthetic */ void P3(List list, Activity activity) {
        w09 w09Var = this.p;
        if (w09Var != null) {
            w09Var.getData().clear();
            this.p.getData().addAll(list);
            this.p.notifyDataSetChanged();
            W3(this.r);
            if (R3(activity)) {
                zp0.j(zp0.e() - G3(this.r));
            }
        }
        if (this.x) {
            RxBus.d().i(new RxBus.d(1162));
        }
        RxBus.d().i(new RxBus.d(1163));
        this.z = false;
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public int Q2() {
        return R$layout.fragment_whats_app_list;
    }

    public final /* synthetic */ void Q3(final Activity activity, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        if (i == -1) {
            this.z = true;
            U3("whatsapp_cleaner_start");
            final ArrayList arrayList = new ArrayList(this.p.getData());
            re7.c(activity.findViewById(16908290), AppUtil.M(R$string.wacleaner_delete_done, Integer.valueOf(this.r.size()), AppUtil.m(this.w)), new Runnable() { // from class: o.b19
                @Override // java.lang.Runnable
                public final void run() {
                    WhatsAppListFragment.this.L3(activity);
                }
            }, new Runnable() { // from class: o.c19
                @Override // java.lang.Runnable
                public final void run() {
                    WhatsAppListFragment.this.O3();
                }
            }, new Runnable() { // from class: o.d19
                @Override // java.lang.Runnable
                public final void run() {
                    WhatsAppListFragment.this.P3(arrayList, activity);
                }
            });
        }
    }

    public final boolean R3(Activity activity) {
        if (activity.getIntent() != null && TextUtils.equals("clean_finish_page", activity.getIntent().getStringExtra("clean_from"))) {
            return true;
        }
        return false;
    }

    public void U3(String str) {
        nf3 action = ReportPropertyBuilder.e().setEventName("Clean").setProperty("file_type", F3()).setAction(str);
        ProductionEnv.debugLog("SpecialClean", action.toString());
        action.reportEvent();
    }

    public void V3(Set set) {
        nf3 action = ReportPropertyBuilder.e().setEventName("Clean").setProperty("file_type", F3()).setProperty("file_size", Long.valueOf(G3(set) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED)).setAction("whatsapp_cleaner_end");
        ProductionEnv.debugLog("SpecialClean", action.toString());
        action.reportEvent();
    }

    public final void W3(Collection collection) {
        boolean z;
        TextView textView = this.q;
        if (collection.size() != 0) {
            z = true;
        } else {
            z = false;
        }
        textView.setEnabled(z);
        Iterator it2 = collection.iterator();
        long j = 0;
        while (it2.hasNext()) {
            j += ((SpecialItem) ((x09) it2.next()).e().a()).getSize();
        }
        this.w = new BigDecimal(j);
        this.q.setText(AppUtil.L(R$string.delete) + " " + AppUtil.m(this.w));
    }

    public final void X3(boolean z) {
        if (this.v != z) {
            this.v = z;
            if (getActivity() != null) {
                getActivity().invalidateOptionsMenu();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0040, code lost:
        if (android.text.TextUtils.equals(r6.u, "Stickers") != false) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Y2() {
        /*
            r6 = this;
            int r0 = com.dayuwuxian.clean.R$id.rcv_fragment_whats_app_list_display
            android.view.View r0 = r6.O2(r0)
            androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
            int r1 = com.dayuwuxian.clean.R$id.tv_fragment_whats_app_list_delete
            android.view.View r1 = r6.O2(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r6.q = r1
            r1.setOnClickListener(r6)
            java.util.List r1 = r6.n
            java.util.List r1 = r6.E3(r1)
            if (r1 == 0) goto L43
            int r2 = r1.size()
            r3 = 1
            if (r2 <= r3) goto L43
            java.lang.String r2 = r6.u
            java.lang.String r4 = "Video"
            boolean r2 = android.text.TextUtils.equals(r2, r4)
            if (r2 != 0) goto L44
            java.lang.String r2 = r6.u
            java.lang.String r4 = "Images"
            boolean r2 = android.text.TextUtils.equals(r2, r4)
            if (r2 != 0) goto L44
            java.lang.String r2 = r6.u
            java.lang.String r4 = "Stickers"
            boolean r2 = android.text.TextUtils.equals(r2, r4)
            if (r2 == 0) goto L43
            goto L44
        L43:
            r3 = 0
        L44:
            o.w09 r2 = new o.w09
            int r4 = com.dayuwuxian.clean.R$layout.item_fragment_whats_app_list_header
            if (r3 == 0) goto L4d
            int r5 = com.dayuwuxian.clean.R$layout.item_fragment_whats_app_list_grid
            goto L4f
        L4d:
            int r5 = com.dayuwuxian.clean.R$layout.item_fragment_whats_app_list
        L4f:
            r2.<init>(r4, r5, r1)
            r6.p = r2
            r2.r(r3)
            if (r3 == 0) goto L64
            androidx.recyclerview.widget.GridLayoutManager r1 = new androidx.recyclerview.widget.GridLayoutManager
            android.content.Context r2 = r6.getContext()
            r4 = 3
            r1.<init>(r2, r4)
            goto L6d
        L64:
            androidx.recyclerview.widget.LinearLayoutManager r1 = new androidx.recyclerview.widget.LinearLayoutManager
            android.content.Context r2 = r6.getContext()
            r1.<init>(r2)
        L6d:
            r0.setLayoutManager(r1)
            if (r3 == 0) goto L7d
            o.uz2 r1 = new o.uz2
            r2 = 1082130432(0x40800000, float:4.0)
            r3 = 0
            r1.<init>(r2, r2, r3, r3)
            r0.addItemDecoration(r1)
        L7d:
            o.w09 r1 = r6.p
            r0.setAdapter(r1)
            o.w09 r0 = r6.p
            o.z09 r1 = new o.z09
            r1.<init>()
            r0.setOnItemClickListener(r1)
            o.w09 r0 = r6.p
            o.a19 r1 = new o.a19
            r1.<init>()
            r0.setOnItemChildClickListener(r1)
            int r0 = r6.H3()
            r6.p3(r0)
            java.util.Set r0 = r6.r
            r6.W3(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dayuwuxian.clean.ui.specailclean.WhatsAppListFragment.Y2():void");
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public boolean d3() {
        return !do7.c(getActivity());
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public boolean onBackPressed() {
        String str;
        if (this.t) {
            RxBus d = RxBus.d();
            if (this.x) {
                str = this.u;
            } else {
                str = null;
            }
            d.i(new RxBus.d(1162, str));
        }
        return super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        aq0 aq0Var = new aq0(view.getContext());
        String quantityString = getResources().getQuantityString(R$plurals.wacleaner_delete_title, this.r.size(), Integer.valueOf(this.r.size()));
        final FragmentActivity activity = getActivity();
        aq0Var.d(quantityString).e(R$string.wacleaner_delete_hint).i(R$string.delete).h(new DialogInterface.OnClickListener() { // from class: o.y09
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WhatsAppListFragment.this.Q3(activity, dialogInterface, i);
            }
        }).show();
        U3("whatsapp_cleaner_confirm_popup");
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        C3(menu);
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment, androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R$id.menu_select_all_file) {
            if (this.z) {
                return true;
            }
            D3();
            getActivity().invalidateOptionsMenu();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public boolean s3() {
        return false;
    }
}
