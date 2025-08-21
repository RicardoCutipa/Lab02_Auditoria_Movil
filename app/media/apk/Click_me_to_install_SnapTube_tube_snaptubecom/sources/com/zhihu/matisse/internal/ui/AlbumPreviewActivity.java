package com.zhihu.matisse.internal.ui;

import android.database.Cursor;
import android.os.Bundle;
import com.zhihu.matisse.internal.entity.Album;
import com.zhihu.matisse.internal.entity.Item;
import java.util.ArrayList;
import o.c27;
import o.l36;
import o.tf;
/* loaded from: classes5.dex */
public class AlbumPreviewActivity extends BasePreviewActivity implements tf.a {
    public tf p = new tf();
    public boolean q;

    @Override // o.tf.a
    public void X1() {
    }

    @Override // o.tf.a
    public void Y0(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(Item.f(cursor));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        l36 l36Var = (l36) this.c.getAdapter();
        l36Var.b(arrayList);
        l36Var.notifyDataSetChanged();
        if (!this.q) {
            this.q = true;
            int indexOf = arrayList.indexOf((Item) getIntent().getParcelableExtra("extra_item"));
            this.c.setCurrentItem(indexOf, false);
            this.i = indexOf;
        }
    }

    @Override // com.zhihu.matisse.internal.ui.BasePreviewActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!c27.b().p) {
            setResult(0);
            finish();
            return;
        }
        this.p.d(this, this);
        this.p.b((Album) getIntent().getParcelableExtra("extra_album"));
        Item item = (Item) getIntent().getParcelableExtra("extra_item");
        if (this.b.f) {
            this.e.setCheckedNum(this.a.e(item));
        } else {
            this.e.setChecked(this.a.k(item));
        }
        E0(item);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.p.e();
    }
}
