package com.snaptube.premium.whatsapp.gallery;

import android.os.Bundle;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager2.widget.ViewPager2;
import com.snaptube.base.BaseActivity;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.whatsapp.gallery.GalleryActivity;
import com.wandoujia.em.common.protomodel.Card;
import java.util.ArrayList;
import java.util.HashMap;
import o.ik3;
import o.io7;
import o.m03;
import o.q48;
import o.ru0;
import o.z19;
/* loaded from: classes4.dex */
public class GalleryActivity extends BaseActivity {
    public static boolean n;
    public ViewPager2 b;
    public TextView c;
    public View d;
    public View e;
    public ImageView f;
    public TextView g;
    public com.snaptube.premium.whatsapp.gallery.a h;
    public int i;
    public String j;
    public int k;
    public ArrayList l;
    public HashMap m = new HashMap();

    /* loaded from: classes4.dex */
    public class a extends ViewPager2.i {
        public a() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void c(int i) {
            GalleryActivity.this.N0(i);
            GalleryActivity.this.O0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G0(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H0(View view) {
        Q0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L0(View view) {
        P0();
    }

    private void P0() {
        Card card = (Card) this.l.get(this.i);
        Boolean bool = (Boolean) this.m.get(Integer.valueOf(this.i));
        Boolean bool2 = Boolean.TRUE;
        if (bool != bool2 && !z19.h(card)) {
            z19.a(this, (Card) this.l.get(this.i), true, this.j);
            ik3.b(this.f, R.drawable.ic_finish, R.color.white_opacity100);
            this.g.setText(R.string.saved);
            this.m.put(Integer.valueOf(this.i), bool2);
        } else {
            q48.e(this, R.string.toast_file_exist);
        }
        new ReportPropertyBuilder().setEventName("Click").setAction("whatsapp_page").setProperty("extra_info", "download whatsapp media from gallery").setProperty("position_source", this.j).setProperty("card_id", 3002).reportEvent();
    }

    public final void D0() {
        ViewPager2 viewPager2 = this.b;
        if (viewPager2 == null) {
            return;
        }
        int childCount = viewPager2.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.b.getChildAt(i);
            if (childAt instanceof VideoGalleryView) {
                ((VideoGalleryView) childAt).q();
            }
        }
    }

    public final String E0() {
        return String.valueOf(this.i + 1) + "/" + String.valueOf(this.k);
    }

    public final void N0(int i) {
        this.i = i;
        if (i >= this.l.size()) {
            return;
        }
        Card card = (Card) this.l.get(this.i);
        if (((Boolean) this.m.get(Integer.valueOf(i))) != Boolean.TRUE && !z19.h(card)) {
            ik3.b(this.f, R.drawable.ic_download, R.color.white_opacity100);
            this.g.setText(R.string.download);
            return;
        }
        ik3.b(this.f, R.drawable.ic_finish, R.color.white_opacity100);
        this.g.setText(R.string.saved);
    }

    public final void O0() {
        this.c.setText(E0());
    }

    public final void Q0() {
        if (m03.W(Config.w2())) {
            z19.p(this, (Card) this.l.get(this.i));
            new ReportPropertyBuilder().setEventName("Click").setAction("whatsapp_page").setProperty("extra_info", "share whatsapp media from gallery").setProperty("position_source", this.j).setProperty("card_id", 3002).reportEvent();
            return;
        }
        q48.g(this, R.string.install_first, "WhatsApp");
    }

    @Override // com.snaptube.base.BaseActivity
    public boolean fitsSystemWindowForRoot() {
        return false;
    }

    @Override // com.snaptube.base.BaseActivity
    public boolean forceUseNightMode() {
        return true;
    }

    @Override // com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_gallery);
        n = Config.q1();
        this.b = (ViewPager2) findViewById(R.id.view_pager);
        this.c = (TextView) findViewById(R.id.tv_title);
        this.d = findViewById(R.id.gallery_share);
        this.e = findViewById(R.id.gallery_download);
        this.f = (ImageView) findViewById(R.id.iv_gallery_download);
        this.g = (TextView) findViewById(R.id.tv_galley_download);
        findViewById(R.id.iv_back).setOnClickListener(new View.OnClickListener() { // from class: o.lw2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GalleryActivity.this.G0(view);
            }
        });
        int i = 0;
        io7.e(findViewById(R.id.bottom_mask), false, true, true);
        try {
            this.l = (ArrayList) getIntent().getSerializableExtra("key_list");
            this.i = getIntent().getIntExtra("key_position", 0);
            this.j = getIntent().getStringExtra("position_source");
        } catch (Exception unused) {
        }
        new ReportPropertyBuilder().setEventName("Click").setAction("whatsapp_page").setProperty("extra_info", "enter gallery page").setProperty("position_source", this.j).setProperty("card_id", 3002).reportEvent();
        if (ru0.c(this.l)) {
            finish();
        }
        this.k = this.l.size();
        com.snaptube.premium.whatsapp.gallery.a aVar = new com.snaptube.premium.whatsapp.gallery.a(this, this.l);
        this.h = aVar;
        this.b.setAdapter(aVar);
        this.b.setCurrentItem(this.i, false);
        this.b.j(new a());
        this.d.setOnClickListener(new View.OnClickListener() { // from class: o.mw2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GalleryActivity.this.H0(view);
            }
        });
        this.e.setOnClickListener(new View.OnClickListener() { // from class: o.nw2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GalleryActivity.this.L0(view);
            }
        });
        O0();
        int i2 = this.i;
        if (i2 < 0) {
            this.i = 0;
        } else {
            i = i2;
        }
        N0(i);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        O0();
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        D0();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        D0();
    }
}
