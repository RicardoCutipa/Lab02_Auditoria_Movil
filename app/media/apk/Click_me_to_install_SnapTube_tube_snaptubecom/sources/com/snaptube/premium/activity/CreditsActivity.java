package com.snaptube.premium.activity;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.widget.Toolbar;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.CreditsActivity;
import com.snaptube.premium.viewmodel.UiDarkConfig;
import o.qq4;
import o.tu2;
import o.v45;
import o.x77;
/* loaded from: classes3.dex */
public class CreditsActivity extends BaseSwipeBackActivity {

    /* loaded from: classes3.dex */
    public class a implements View.OnLongClickListener {
        public a() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            BaseDragonActivity.e2(view.getContext());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean P0() {
        return Boolean.valueOf(v45.b(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer T0() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X0(View view) {
        finish();
    }

    public final void O0() {
        findViewById(R.id.title).setOnLongClickListener(new a());
    }

    public final /* synthetic */ Boolean Q0() {
        return Boolean.valueOf(v45.b(this));
    }

    public final /* synthetic */ Integer W0() {
        return Integer.valueOf(getResources().getColor(R.color.bg));
    }

    @Override // com.snaptube.base.BaseActivity
    public UiDarkConfig o0() {
        return new UiDarkConfig(new tu2() { // from class: o.z71
            @Override // o.tu2
            public final Object invoke() {
                Boolean P0;
                P0 = CreditsActivity.this.P0();
                return P0;
            }
        }, new tu2() { // from class: o.a81
            @Override // o.tu2
            public final Object invoke() {
                Boolean Q0;
                Q0 = CreditsActivity.this.Q0();
                return Q0;
            }
        }, new tu2() { // from class: o.b81
            @Override // o.tu2
            public final Object invoke() {
                Integer T0;
                T0 = CreditsActivity.T0();
                return T0;
            }
        }, new tu2() { // from class: o.c81
            @Override // o.tu2
            public final Object invoke() {
                Integer W0;
                W0 = CreditsActivity.this.W0();
                return W0;
            }
        });
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_credits);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: o.d81
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreditsActivity.this.X0(view);
            }
        });
        setSupportActionBar(toolbar);
        ListView listView = (ListView) findViewById(R.id.list);
        listView.setDividerHeight(0);
        listView.setAdapter((ListAdapter) new ArrayAdapter(this, (int) R.layout.credit_item, getResources().getStringArray(R.array.credits)));
        O0();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        qq4.h(menu.add(0, R.id.menu_share, 0, R.string.share).setIcon(R.drawable.ic_share_black), 2);
        return true;
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.menu_share) {
            x77.r0(this, "credits", "expo", "", false);
        } else if (itemId == 16908332) {
            finish();
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
