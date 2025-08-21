package com.wandoujia.zendesk.imagechoice;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.ui.library.R$color;
import com.wandoujia.base.R$string;
import com.zhihu.matisse.MimeType;
import com.zhihu.matisse.R$id;
import com.zhihu.matisse.R$style;
import com.zhihu.matisse.internal.entity.Album;
import com.zhihu.matisse.internal.entity.Item;
import com.zhihu.matisse.ui.MatisseActionActivity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import o.a27;
import o.c27;
import o.cr3;
import o.de9;
import o.ej4;
import o.i4;
import o.io7;
import o.nf1;
import o.v45;
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 #2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0013\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u0011H\u0002¢\u0006\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/wandoujia/zendesk/imagechoice/ZendeskFileChooseActivity;", "Lcom/zhihu/matisse/ui/MatisseActionActivity;", "<init>", "()V", "Lo/dd8;", "Q0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lo/a27;", "x0", "()Lo/a27;", "Lcom/zhihu/matisse/internal/entity/Album;", "album", "Lcom/zhihu/matisse/internal/entity/Item;", "item", "", "adapterPosition", "h2", "(Lcom/zhihu/matisse/internal/entity/Album;Lcom/zhihu/matisse/internal/entity/Item;I)V", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "onDestroy", "O0", GuardianManager.COUNT, "T0", "(I)V", "resId", "", "P0", "(I)Ljava/lang/String;", SnapAdConstants.KEY_X, "a", "feedback_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class ZendeskFileChooseActivity extends MatisseActionActivity {
    public static final a x = new a(null);
    public static int y = 9;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(int i) {
            ZendeskFileChooseActivity.y = i;
        }

        public final void b(Fragment fragment, int i) {
            cr3.f(fragment, "fragment");
            ej4.d(fragment).a(MimeType.ofAll()).i(R$style.Matisse_Snaptube).a(true).g(true).f(false).j(0.85f).e(Integer.MAX_VALUE).h(ZendeskFileChooseActivity.class).b().c(0);
            a(i);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements i4 {
        public b() {
        }

        @Override // o.i4
        public void a(List list) {
            cr3.f(list, "pathList");
            Intent intent = new Intent();
            intent.putStringArrayListExtra("path_list", new ArrayList<>(list));
            ZendeskFileChooseActivity.this.setResult(1001, intent);
            ZendeskFileChooseActivity.this.finish();
        }

        @Override // o.i4
        public void b(TextView textView, int i) {
            cr3.f(textView, "actionView");
            ZendeskFileChooseActivity.this.T0(i);
        }
    }

    private final void Q0() {
        T0(0);
        c27.b().A = new b();
    }

    public final void O0() {
        View view;
        boolean b2 = v45.b(this);
        Resources resources = getResources();
        int i = R$color.bg;
        io7.i(this, b2, b2, resources.getColor(i), getResources().getColor(i), false, false, 48, null);
        ViewGroup viewGroup = (ViewGroup) findViewById(16908290);
        if (viewGroup != null) {
            view = viewGroup.getChildAt(0);
        } else {
            view = null;
        }
        if (view != null) {
            view.setFitsSystemWindows(true);
        }
    }

    public final String P0(int i) {
        String string = getApplicationContext().getString(i);
        cr3.e(string, "applicationContext.getString(resId)");
        return string;
    }

    public final void T0(int i) {
        TextView textView = this.t;
        String P0 = P0(R$string.select2);
        int i2 = y;
        textView.setText(P0 + "（" + i + "/" + i2 + "）");
    }

    @Override // com.zhihu.matisse.ui.MatisseActionActivity, o.sf.e
    public void h2(Album album, Item item, int i) {
        Intent intent = new Intent(this, ZendeskImagePreviewActivity.class);
        intent.putExtra("extra_album", album);
        intent.putExtra("extra_item", item);
        intent.putExtra("extra_default_bundle", this.c.h());
        intent.putExtra("extra_result_original_enable", this.m);
        startActivityForResult(intent, 23);
    }

    @Override // com.zhihu.matisse.ui.MatisseActionActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        c27.b().g = y;
        c27.b().b = false;
        super.onCreate(bundle);
        O0();
        Q0();
    }

    @Override // com.zhihu.matisse.ui.MatisseActionActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        boolean onCreateOptionsMenu = super.onCreateOptionsMenu(menu);
        if (menu != null) {
            menu.removeItem(R$id.menu_action_deselect_all);
        }
        if (menu != null) {
            menu.removeItem(R$id.menu_action_select_all);
        }
        return onCreateOptionsMenu;
    }

    @Override // com.zhihu.matisse.ui.MatisseActionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        c27.a().A = null;
        super.onDestroy();
    }

    @Override // com.zhihu.matisse.ui.MatisseActionActivity
    public a27 x0() {
        return new de9(this);
    }
}
