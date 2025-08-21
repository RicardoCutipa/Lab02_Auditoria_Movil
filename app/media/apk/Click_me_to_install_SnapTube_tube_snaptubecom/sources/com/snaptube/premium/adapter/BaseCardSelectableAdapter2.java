package com.snaptube.premium.adapter;

import android.content.Context;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import androidx.appcompat.view.a;
import com.snaptube.premium.R;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.mvc.BaseController;
import com.wandoujia.mvc.BaseModel;
import com.wandoujia.mvc.BaseView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import o.mx4;
/* loaded from: classes3.dex */
public abstract class BaseCardSelectableAdapter2 extends BaseAdapter {
    public final Context a;
    public Menu b;
    public final a.InterfaceC0002a c = new a();
    public final Set d = new HashSet();
    public List e;
    public ViewGroup f;
    public mx4 g;

    /* loaded from: classes3.dex */
    public class ContainerView extends FrameLayout {
        public View a;
        public View b;
        public boolean c;

        /* JADX INFO: Access modifiers changed from: private */
        public void setNeedInterceptTouchEvent(boolean z) {
            this.c = z;
        }

        public final void e() {
            this.b.setVisibility(8);
        }

        public final void f(View view, View view2) {
            this.a = view;
            this.b = view2;
            addView(view);
            addView(view2);
        }

        public final void g() {
            this.b.setVisibility(0);
            this.a.setClickable(false);
        }

        public View getCoverView() {
            return this.b;
        }

        public View getOriginView() {
            return this.a;
        }

        @Override // android.view.View
        public Object getTag(int i) {
            return this.a.getTag(i);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return this.c;
        }

        public ContainerView(Context context) {
            super(context);
        }
    }

    /* loaded from: classes3.dex */
    public class a implements a.InterfaceC0002a {
        public a() {
        }

        @Override // androidx.appcompat.view.a.InterfaceC0002a
        public boolean onActionItemClicked(androidx.appcompat.view.a aVar, MenuItem menuItem) {
            return BaseCardSelectableAdapter2.this.p(menuItem);
        }

        @Override // androidx.appcompat.view.a.InterfaceC0002a
        public boolean onCreateActionMode(androidx.appcompat.view.a aVar, Menu menu) {
            return BaseCardSelectableAdapter2.this.s(menu);
        }

        @Override // androidx.appcompat.view.a.InterfaceC0002a
        public void onDestroyActionMode(androidx.appcompat.view.a aVar) {
            BaseCardSelectableAdapter2.this.t();
            BaseCardSelectableAdapter2.this.g = null;
            BaseCardSelectableAdapter2.this.z();
        }

        @Override // androidx.appcompat.view.a.InterfaceC0002a
        public boolean onPrepareActionMode(androidx.appcompat.view.a aVar, Menu menu) {
            return BaseCardSelectableAdapter2.this.u(menu);
        }
    }

    /* loaded from: classes3.dex */
    public class b implements View.OnLongClickListener {
        public final /* synthetic */ long a;

        public b(long j) {
            this.a = j;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            BaseCardSelectableAdapter2.this.r(this.a);
            return true;
        }
    }

    /* loaded from: classes3.dex */
    public class c implements View.OnLongClickListener {
        public final /* synthetic */ long a;

        public c(long j) {
            this.a = j;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            BaseCardSelectableAdapter2.this.r(this.a);
            return true;
        }
    }

    /* loaded from: classes3.dex */
    public class d implements View.OnClickListener {
        public final /* synthetic */ long a;

        public d(long j) {
            this.a = j;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseCardSelectableAdapter2.this.q(this.a);
        }
    }

    public BaseCardSelectableAdapter2(Context context) {
        this.a = context;
    }

    public final void A() {
        mx4 mx4Var = this.g;
        if (mx4Var != null) {
            mx4Var.n(this.d.size());
            this.g.o(this.d.size(), h());
            B();
        }
    }

    public final void B() {
        MenuItem findItem;
        Menu menu = this.b;
        if (menu != null && (findItem = menu.findItem(R.id.menu_batch_delete)) != null) {
            findItem.setEnabled(!this.d.isEmpty());
        }
    }

    public final void d(long j) {
        if (this.d.contains(Long.valueOf(j))) {
            return;
        }
        this.d.add(Long.valueOf(j));
        if (this.g == null) {
            x(this.a);
        } else {
            notifyDataSetChanged();
        }
        A();
    }

    public void e() {
        for (int i = 0; i < getCount(); i++) {
            if (m(i)) {
                this.d.add(Long.valueOf(getItemId(i)));
            }
        }
        notifyDataSetChanged();
        A();
    }

    public View f() {
        FrameLayout frameLayout = new FrameLayout(this.a);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setBackgroundColor(this.a.getResources().getColor(R.color.selectable_cover_shadow));
        return frameLayout;
    }

    @Override // android.widget.Adapter
    /* renamed from: g */
    public BaseModel getItem(int i) {
        return (BaseModel) this.e.get(i);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.e;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        BaseView baseView;
        View view2;
        ContainerView containerView;
        this.f = viewGroup;
        BaseController baseController = null;
        if (view instanceof ContainerView) {
            view2 = ((ContainerView) view).getOriginView();
            if (view2 instanceof BaseView) {
                baseController = (BaseController) view2.getTag(R.id.card_controller);
                baseView = (BaseView) view2;
                containerView = view;
            } else {
                baseView = null;
                containerView = view;
            }
        } else {
            ContainerView containerView2 = new ContainerView(this.a);
            BaseView o2 = o(i, getItem(i), containerView2);
            BaseController n = n(i, getItem(i));
            View view3 = o2.getView();
            if (!view3.isLongClickable()) {
                view3.setTag(R.id.card_controller, n);
                containerView2.f(view3, f());
                baseView = o2;
                baseController = n;
                view2 = view3;
                containerView = containerView2;
            } else {
                throw new IllegalStateException("The origin view in SelectableAdapter can't be longClickable.");
            }
        }
        if (baseController != null && baseView != null) {
            baseController.bind(baseView, getItem(i));
        }
        ContainerView containerView3 = (ContainerView) containerView;
        containerView3.setNeedInterceptTouchEvent(l());
        if (k(getItemId(i))) {
            containerView3.g();
        } else {
            containerView3.e();
        }
        long itemId = getItemId(i);
        view2.setOnLongClickListener(new b(itemId));
        containerView.setOnLongClickListener(new c(itemId));
        containerView.setOnClickListener(new d(itemId));
        return containerView;
    }

    public final int h() {
        if (this.e == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            if (m(i2)) {
                i++;
            }
        }
        return i;
    }

    public List i() {
        List list = this.e;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < getCount(); i++) {
                if (k(getItemId(i))) {
                    arrayList.add(getItem(i));
                }
            }
            return arrayList;
        }
        return Collections.EMPTY_LIST;
    }

    public void j() {
        mx4 mx4Var = this.g;
        if (mx4Var != null) {
            mx4Var.d();
        }
    }

    public final boolean k(long j) {
        return this.d.contains(Long.valueOf(j));
    }

    public final boolean l() {
        if (this.g != null) {
            return true;
        }
        return false;
    }

    public abstract boolean m(int i);

    public abstract BaseController n(int i, BaseModel baseModel);

    public abstract BaseView o(int i, BaseModel baseModel, ViewGroup viewGroup);

    public abstract boolean p(MenuItem menuItem);

    public void q(long j) {
        if (l()) {
            v(j);
        }
    }

    public void r(long j) {
        v(j);
    }

    public boolean s(Menu menu) {
        this.b = menu;
        return true;
    }

    public void t() {
    }

    public boolean u(Menu menu) {
        return true;
    }

    public final void v(long j) {
        if (this.d.contains(Long.valueOf(j))) {
            y(j);
        } else {
            d(j);
        }
    }

    public void w(List list) {
        this.e = list;
        notifyDataSetChanged();
        if (list != null && !list.isEmpty()) {
            ProductionEnv.d("BaseCardAdapter", "set data : model class is " + ((BaseModel) list.get(0)).getClass().getSimpleName());
            return;
        }
        ProductionEnv.d("BaseCardAdapter", "set data : list is null or empty");
    }

    public void x(Context context) {
        if (this.g == null) {
            this.g = new mx4.c(context, this.c).a();
        }
        A();
        notifyDataSetChanged();
    }

    public final void y(long j) {
        if (!this.d.contains(Long.valueOf(j))) {
            return;
        }
        this.d.remove(Long.valueOf(j));
        if (this.d.isEmpty()) {
            j();
        } else {
            notifyDataSetChanged();
        }
        notifyDataSetChanged();
        A();
    }

    public void z() {
        this.d.clear();
        notifyDataSetChanged();
        B();
        A();
    }
}
