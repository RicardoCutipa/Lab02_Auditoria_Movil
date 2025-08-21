package o;

import android.content.Context;
import android.content.DialogInterface;
import com.snaptube.premium.R;
import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.snaptube.premium.reyclerbin.DeleteDownloadHelper;
import com.wandoujia.base.utils.RxBus;
import java.util.LinkedList;
import java.util.List;
/* loaded from: classes4.dex */
public class dk1 extends com.wandoujia.base.view.c {
    public Context s;
    public List t;
    public String u;
    public List v;
    public DialogInterface.OnClickListener w;
    public long x;
    public boolean y;

    public dk1(Context context, String str) {
        super(context);
        this.x = 0L;
        this.y = false;
        this.s = context;
        this.u = str;
        e0();
    }

    private void e0() {
        int i;
        boolean z;
        List list = this.t;
        if (list != null && !list.isEmpty()) {
            i = this.t.size();
            z = true;
        } else {
            i = 1;
            z = false;
        }
        List list2 = this.v;
        if (list2 != null && list2.size() > 0) {
            i += this.v.size();
            z = true;
        }
        y(this.s.getResources().getQuantityString(R.plurals.delete_item, i, Integer.valueOf(i)));
        C(this.s.getString(R.string.myfiles_delete_confirm));
        this.y = z;
        s(-1, this.s.getString(R.string.delete_all_uppercase), new DialogInterface.OnClickListener() { // from class: o.bk1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                dk1.this.f0(dialogInterface, i2);
            }
        }, null);
        s(-2, this.s.getString(R.string.cancel), new DialogInterface.OnClickListener() { // from class: o.ck1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                dialogInterface.dismiss();
            }
        }, null);
    }

    public final List b0() {
        LinkedList linkedList = new LinkedList();
        List<LocalVideoAlbumInfo> list = this.t;
        if (list == null) {
            linkedList.add(this.u);
        } else {
            for (LocalVideoAlbumInfo localVideoAlbumInfo : list) {
                linkedList.add(localVideoAlbumInfo.getFilePath());
            }
        }
        return linkedList;
    }

    public final void d0() {
        new DeleteDownloadHelper(this.s, b0(), this.v).i(this.x);
    }

    public final /* synthetic */ void f0(DialogInterface dialogInterface, int i) {
        d0();
        DialogInterface.OnClickListener onClickListener = this.w;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
        RxBus.d().g(1260, Boolean.valueOf(this.y));
    }

    public dk1 h0(long j) {
        this.x = j;
        return this;
    }

    public dk1(Context context, List list, List list2, DialogInterface.OnClickListener onClickListener) {
        super(context);
        this.x = 0L;
        this.y = false;
        this.s = context;
        this.t = list;
        this.v = list2;
        this.w = onClickListener;
        e0();
    }
}
