package com.snaptube.premium.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import com.snaptube.mixed_list.fragment.ChannelsFragment;
import com.snaptube.mixed_list.fragment.NetworkMixedListFragment;
import com.snaptube.mixed_list.view.FABBatchDownload;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.CommonMixedListActivity;
import com.snaptube.premium.batch_download.a;
import com.wandoujia.base.utils.RxBus;
import java.net.URISyntaxException;
import o.ba3;
/* loaded from: classes3.dex */
public class CommonMixedListActivity extends BaseMixedListActivity implements ba3, a.InterfaceC0403a {
    public NetworkMixedListFragment m;

    private void W0() {
        Bundle arguments;
        if (TextUtils.isEmpty(this.h)) {
            return;
        }
        NetworkMixedListFragment Q0 = Q0(this.h);
        this.m = Q0;
        Q0.j5(this.h).f5(this.i).h5(this.j);
        if (getIntent().getExtras() != null) {
            if (this.m.getArguments() == null) {
                arguments = new Bundle();
            } else {
                arguments = this.m.getArguments();
            }
            arguments.putAll(getIntent().getExtras());
            this.m.setArguments(arguments);
        }
        getSupportFragmentManager().beginTransaction().replace(O0(), this.m).commit();
        getSupportFragmentManager().executePendingTransactions();
    }

    public int O0() {
        return R.id.content_fragment;
    }

    public final /* synthetic */ void P0(View view) {
        super.onBackPressed();
    }

    public NetworkMixedListFragment Q0(String str) {
        if (str.startsWith("/list/channels")) {
            return new ChannelsFragment();
        }
        if (str.startsWith("list/creator/") && str.endsWith("snaplists")) {
            return new ChannelsFragment();
        }
        return new NetworkMixedListFragment();
    }

    public final void T0() {
        NetworkMixedListFragment networkMixedListFragment = this.m;
        if (networkMixedListFragment != null) {
            networkMixedListFragment.T0();
        }
    }

    @Override // o.ba3
    public void o(RxBus.d dVar) {
        String str = (String) dVar.d;
        if (!TextUtils.isEmpty(str) && str.indexOf("?") >= 0 && !TextUtils.isEmpty(this.h) && this.h.indexOf("?") >= 0 && TextUtils.equals(str.substring(0, str.indexOf("?")), this.h.substring(0, str.indexOf("?")))) {
            finish();
        }
    }

    @Override // com.snaptube.premium.activity.BaseMixedListActivity, com.snaptube.premium.activity.BaseSwipeBackActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_common_mixed_list);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: o.jw0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommonMixedListActivity.this.P0(view);
            }
        });
        L0();
        W0();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        int i;
        super.onCreateOptionsMenu(menu);
        if (this.h.startsWith("/list/channels")) {
            i = R.menu.menu_back_to_home;
        } else {
            i = 0;
        }
        if (i == 0) {
            return false;
        }
        getMenuInflater().inflate(i, menu);
        return true;
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.snaptube.premium.activity.BaseMixedListActivity, com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (!isFinishing()) {
            W0();
            T0();
        }
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            onBackPressed();
            return true;
        } else if (itemId == R.id.back_to_home) {
            try {
                g0(this, null, Intent.parseUri("intent://snaptubeapp.com/explore/#Intent;scheme=http;action=android.intent.action.VIEW;end;", 1));
            } catch (URISyntaxException e) {
                e.printStackTrace();
            }
            return true;
        } else {
            return super.onOptionsItemSelected(menuItem);
        }
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        T0();
    }

    @Override // com.snaptube.premium.batch_download.a.InterfaceC0403a
    public FABBatchDownload z1() {
        return (FABBatchDownload) findViewById(R.id.fab_batch_download);
    }
}
