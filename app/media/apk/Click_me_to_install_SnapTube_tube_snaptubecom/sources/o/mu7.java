package o;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.snaptube.premium.dialog.SnaptubeDialog;
import com.snaptube.premium.share.view.AbsShareDialogLayoutImpl;
import com.snaptube.premium.share.view.itemview.SysShareItemView;
import com.snaptube.premium.share.view.itemview.SysSharePagerView;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
public abstract class mu7 extends AbsShareDialogLayoutImpl {
    public View H;
    public fm1 I;

    /* loaded from: classes4.dex */
    public class a implements SysShareItemView.b {
        public a() {
        }

        @Override // com.snaptube.premium.share.view.itemview.SysShareItemView.b
        public void a(y67 y67Var) {
            mu7.this.Y(y67Var);
        }
    }

    /* loaded from: classes4.dex */
    public class b extends PagerAdapter {
        public List a;
        public SysShareItemView.b b;

        public b(List list, SysShareItemView.b bVar) {
            this.a = list;
            this.b = bVar;
        }

        public final List b(int i) {
            if (i >= 0 && i < getCount()) {
                return (List) this.a.get(i);
            }
            return null;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            if (obj instanceof View) {
                viewGroup.removeView((View) obj);
            }
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            List list = this.a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i) {
            List b = b(i);
            SysSharePagerView sysSharePagerView = new SysSharePagerView(viewGroup.getContext());
            sysSharePagerView.b(b, this.b);
            viewGroup.addView(sysSharePagerView, new ViewGroup.LayoutParams(-1, -1));
            return sysSharePagerView;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            if (view == obj) {
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X(View view) {
        k();
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public boolean A() {
        return u67.a.a();
    }

    public List V() {
        return com.snaptube.premium.share.f.q(this.h);
    }

    public abstract void Y(y67 y67Var);

    @Override // o.aa3
    public View a() {
        return this.I.e;
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl, o.aa3
    public View c(Context context, SnaptubeDialog snaptubeDialog) {
        super.c(context, snaptubeDialog);
        this.h = context;
        this.a = snaptubeDialog;
        fm1 c = fm1.c(LayoutInflater.from(context));
        this.I = c;
        this.H = c.b();
        this.I.e.setOnClickListener(new View.OnClickListener() { // from class: o.ku7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                mu7.W(view);
            }
        });
        this.I.b.setOnClickListener(new View.OnClickListener() { // from class: o.lu7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                mu7.this.X(view);
            }
        });
        List V = V();
        ArrayList arrayList = new ArrayList();
        int size = V.size();
        int i = 0;
        while (i < size) {
            ArrayList arrayList2 = new ArrayList();
            arrayList.add(arrayList2);
            int i2 = 0;
            while (i2 < 10 && i < size) {
                arrayList2.add((y67) V.get(i));
                i2++;
                i++;
            }
        }
        b bVar = new b(arrayList, new a());
        this.I.d.setAdapter(bVar);
        fm1 fm1Var = this.I;
        fm1Var.c.l(fm1Var.d, bVar.getCount());
        ViewGroup.LayoutParams layoutParams = this.I.c.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = jk1.b(context, 15) * arrayList.size();
        }
        return this.H;
    }

    @Override // o.aa3
    public View d() {
        return this.I.f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void W(View view) {
    }
}
