package com.snaptube.premium.activity;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import androidx.appcompat.app.ActionBar;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.R;
import com.snaptube.premium.views.MarqueeTextView;
import com.wandoujia.em.common.protomodel.Card;
import javax.inject.Inject;
import o.d93;
import o.el;
import o.fb1;
import o.vc3;
import o.wc3;
/* loaded from: classes3.dex */
public class BaseMixedListActivity extends BaseSwipeBackActivity implements vc3, d93 {
    public String h;
    public boolean i;
    public boolean j;
    public MarqueeTextView k;
    @Inject
    wc3 l;

    /* loaded from: classes3.dex */
    public interface a {
        void E(BaseMixedListActivity baseMixedListActivity);
    }

    public final void E0(ActionBar actionBar) {
        MarqueeTextView marqueeTextView = (MarqueeTextView) getLayoutInflater().inflate(R.layout.marquee_actionbar_title, (ViewGroup) findViewById(16908290), false);
        this.k = marqueeTextView;
        actionBar.setCustomView(marqueeTextView);
        actionBar.setDisplayShowTitleEnabled(false);
        actionBar.setDisplayShowCustomEnabled(true);
        this.k.setText(G0(getIntent()));
    }

    public String G0(Intent intent) {
        String stringExtra = intent.getStringExtra("title");
        if (TextUtils.isEmpty(stringExtra)) {
            return getString(R.string.app_name);
        }
        return stringExtra;
    }

    public boolean H0(Intent intent) {
        if (intent == null || intent.getData() == null) {
            return false;
        }
        String uri = intent.getData().toString();
        if (!URLUtil.isNetworkUrl(uri)) {
            return false;
        }
        this.h = el.a(Uri.parse(uri));
        String stringExtra = intent.getStringExtra(IntentUtil.POS);
        if (!TextUtils.isEmpty(stringExtra) && !TextUtils.isEmpty(this.h)) {
            this.h = Uri.parse(this.h).buildUpon().appendQueryParameter(IntentUtil.POS, stringExtra).toString();
        }
        MarqueeTextView marqueeTextView = this.k;
        if (marqueeTextView != null) {
            marqueeTextView.setText(G0(intent));
        }
        this.i = intent.getBooleanExtra("refresh", false);
        this.j = intent.getBooleanExtra("refresh_on_resume", false);
        return true;
    }

    public void L0() {
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(true);
            E0(supportActionBar);
        }
    }

    @Override // o.d93
    public void f() {
        MarqueeTextView marqueeTextView = this.k;
        if (marqueeTextView != null) {
            marqueeTextView.a();
        }
    }

    @Override // o.vc3
    public boolean g0(Context context, Card card, Intent intent) {
        return this.l.g0(context, card, intent);
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((a) fb1.a(this)).E(this);
        if (!H0(getIntent())) {
            finish();
        } else {
            L0();
        }
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (!isFinishing()) {
            H0(intent);
        }
    }
}
