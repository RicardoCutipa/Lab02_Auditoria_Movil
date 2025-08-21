package com.snaptube.premium.vault.ui;

import android.os.Bundle;
import android.view.Menu;
import android.view.View;
import android.widget.AdapterView;
import android.widget.TextView;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.wandoujia.base.utils.RxBus;
import com.zhihu.matisse.ui.MatisseActionActivity;
import java.util.List;
import kotlin.Metadata;
import o.c27;
import o.cr3;
import o.i4;
import o.lq6;
import o.qr7;
import o.rb7;
import o.y41;
import o.yh;
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0017\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u0003R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/snaptube/premium/vault/ui/ImageChooseActivity;", "Lcom/zhihu/matisse/ui/MatisseActionActivity;", "<init>", "()V", "Lo/dd8;", "L0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/widget/AdapterView;", "parent", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "position", "", "id", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "onDestroy", "O0", "N0", "Lo/qr7;", SnapAdConstants.KEY_X, "Lo/qr7;", "lockSubscribe", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class ImageChooseActivity extends MatisseActionActivity {
    public qr7 x;

    /* loaded from: classes4.dex */
    public static final class a extends rb7 {
        public a() {
        }

        @Override // o.rb7
        /* renamed from: d */
        public void c(RxBus.d dVar) {
            cr3.f(dVar, "t");
            ImageChooseActivity.this.finish();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements i4 {
        public b() {
        }

        @Override // o.i4
        public void a(List list) {
            cr3.f(list, "pathList");
            NavigationManager.E0(ImageChooseActivity.this, list, true, "vault");
        }

        @Override // o.i4
        public void b(TextView textView, int i) {
            cr3.f(textView, "actionView");
            if (i > 0) {
                textView.setText(ImageChooseActivity.this.getString(R.string.lock_number_format, Integer.valueOf(i)));
            } else {
                textView.setText(ImageChooseActivity.this.getString(R.string.label_lock));
            }
        }
    }

    private final void L0() {
        TextView textView = this.t;
        if (textView != null) {
            textView.setText(R.string.label_lock);
        }
    }

    public final void N0() {
        lq6.c("vault_image_list_switch");
    }

    public final void O0() {
        this.x = RxBus.d().c(1135, 1125).W(yh.c()).v0(new a());
        c27.b().A = new b();
    }

    @Override // com.zhihu.matisse.ui.MatisseActionActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        getDelegate().O(2);
        super.onCreate(bundle);
        getWindow().setNavigationBarColor(y41.d(this, R.color.vault_primary_color));
        O0();
        L0();
    }

    @Override // com.zhihu.matisse.ui.MatisseActionActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        boolean onCreateOptionsMenu = super.onCreateOptionsMenu(menu);
        if (menu != null) {
            menu.removeItem(R.id.menu_action_deselect_all);
        }
        if (menu != null) {
            menu.removeItem(R.id.menu_action_select_all);
        }
        return onCreateOptionsMenu;
    }

    @Override // com.zhihu.matisse.ui.MatisseActionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        qr7 qr7Var = this.x;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
        }
        c27.a().A = null;
        super.onDestroy();
    }

    @Override // com.zhihu.matisse.ui.MatisseActionActivity, android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        super.onItemClick(adapterView, view, i, j);
        N0();
    }
}
