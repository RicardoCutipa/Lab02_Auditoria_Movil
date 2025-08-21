package com.snaptube.premium.search;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.BaseSwipeBackActivity;
import com.wandoujia.em.common.protomodel.Card;
import o.vc3;
@Deprecated
/* loaded from: classes4.dex */
public class MixedSearchActivity extends BaseSwipeBackActivity implements vc3 {
    public MixedSearchResultFragment h;

    @Override // o.vc3
    public boolean g0(Context context, Card card, Intent intent) {
        return this.h.g0(context, card, intent);
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String uri;
        super.onCreate(bundle);
        setContentView(R.layout.activity_mixed_search);
        this.h = new MixedSearchResultFragment();
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        Uri data = getIntent().getData();
        if (data == null) {
            uri = "";
        } else {
            uri = data.toString();
        }
        extras.putString("url", uri);
        extras.putString("action", getIntent().getAction());
        this.h.setArguments(extras);
        getSupportFragmentManager().beginTransaction().add(R.id.content_frame, this.h).commitNow();
    }
}
