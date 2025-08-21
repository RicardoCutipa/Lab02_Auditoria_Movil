package com.phoenix.view.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.o;
import com.snaptube.premium.R;
import com.snaptube.premium.R$styleable;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.wandoujia.base.view.EventListPopupWindow;
import java.util.ArrayList;
import java.util.List;
import o.ib8;
import o.jk1;
import o.k49;
import o.u3;
/* loaded from: classes3.dex */
public class SubActionButton extends AppCompatImageButton {
    public final View.OnClickListener d;
    public List e;
    public boolean f;
    public int g;
    public View.OnClickListener h;
    public e i;

    /* loaded from: classes3.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SubActionButton.this.h == null) {
                SubActionButton.this.e();
            } else {
                SubActionButton.this.h.onClick(view);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b implements AdapterView.OnItemClickListener {
        public final /* synthetic */ EventListPopupWindow a;
        public final /* synthetic */ d b;

        public b(EventListPopupWindow eventListPopupWindow, d dVar) {
            this.a = eventListPopupWindow;
            this.b = dVar;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i, long j) {
            this.a.dismiss();
            f item = this.b.getItem(i);
            if (item != null && item.a() != null) {
                item.a().execute();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class c implements View.OnClickListener {
        public final /* synthetic */ List a;

        public c(List list) {
            this.a = list;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            u3 u3Var;
            if (!this.a.isEmpty() && (u3Var = ((f) this.a.get(0)).d) != null) {
                u3Var.execute();
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class d extends BaseAdapter {
        public List a;

        /* loaded from: classes3.dex */
        public class a implements CompoundButton.OnCheckedChangeListener {
            public final /* synthetic */ f a;

            public a(f fVar) {
                this.a = fVar;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (this.a.a() != null) {
                    this.a.a().execute();
                }
            }
        }

        public d(List list) {
            this.a = new ArrayList(list);
        }

        @Override // android.widget.Adapter
        /* renamed from: a */
        public f getItem(int i) {
            if (i >= 0 && i < getCount()) {
                return (f) this.a.get(i);
            }
            return null;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            List list = this.a;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            int i2;
            LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
            if (view == null) {
                view = from.inflate(R.layout.p4_more_menu_item_view, viewGroup, false);
            }
            f item = getItem(i);
            ((TextView) view.findViewById(R.id.text_view)).setText(item.b);
            if (item.f) {
                item.f = Config.o4();
            }
            View findViewById = view.findViewById(R.id.dot_view);
            if (item.f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            findViewById.setVisibility(i2);
            CheckBox checkBox = (CheckBox) view.findViewById(R.id.checkbox);
            if (item.d()) {
                checkBox.setVisibility(0);
                checkBox.setChecked(item.e);
                checkBox.setOnCheckedChangeListener(new a(item));
            } else {
                checkBox.setVisibility(8);
                checkBox.setOnCheckedChangeListener(null);
            }
            return view;
        }
    }

    /* loaded from: classes3.dex */
    public interface e {
        void a(o oVar);
    }

    public SubActionButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = new a();
        c(context, attributeSet);
    }

    private void c(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SubActionButton, 0, 0);
            this.f = obtainStyledAttributes.getBoolean(1, false);
            int resourceId = obtainStyledAttributes.getResourceId(0, R.drawable.ic_item_more);
            this.g = resourceId;
            setImageResource(resourceId);
            obtainStyledAttributes.recycle();
        }
    }

    private void setPopupHorizontalMargin(o oVar) {
        if (oVar != null && oVar.N() != null && oVar.N().getParent() != null) {
            View view = (View) oVar.N().getParent();
            if (view.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                int b2 = jk1.b(PhoenixApplication.y(), 12);
                layoutParams.rightMargin = b2;
                layoutParams.leftMargin = b2;
                view.setLayoutParams(layoutParams);
            }
        }
    }

    public final void d(List list, boolean z) {
        this.e = list;
        if (list != null && !list.isEmpty()) {
            if (!this.f && list.size() <= 1) {
                setImageResource(((f) list.get(0)).c);
                setOnClickListener(new c(list));
                return;
            }
            setImageResource(this.g);
            setOnClickListener(this.d);
            return;
        }
        setImageDrawable(null);
        setOnClickListener(null);
    }

    public final void e() {
        if (!k49.a(getContext(), this)) {
            return;
        }
        EventListPopupWindow eventListPopupWindow = new EventListPopupWindow(getContext());
        d dVar = new d(this.e);
        eventListPopupWindow.k0(this);
        eventListPopupWindow.r0(true);
        eventListPopupWindow.D0(Config.Y3(getContext()));
        eventListPopupWindow.C0(true);
        eventListPopupWindow.m0(ib8.j(getContext(), dVar));
        eventListPopupWindow.y(dVar);
        eventListPopupWindow.t0(new b(eventListPopupWindow, dVar));
        eventListPopupWindow.a();
        setPopupHorizontalMargin(eventListPopupWindow);
        e eVar = this.i;
        if (eVar != null) {
            eVar.a(eventListPopupWindow);
        }
    }

    public View.OnClickListener getExpandMenuListener() {
        return this.d;
    }

    public void setAlwaysShowAsAction(boolean z) {
        this.f = z;
    }

    public void setData(List<f> list) {
        d(list, true);
    }

    public void setDataWithoutNotifyDataChanged(List<f> list) {
        d(list, false);
    }

    @Override // androidx.appcompat.widget.AppCompatImageButton, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
    }

    public void setMoreMenuClickListener(View.OnClickListener onClickListener) {
        this.h = onClickListener;
    }

    public void setPopupShowListener(e eVar) {
        this.i = eVar;
    }

    public SubActionButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.SubActionButtonStyle);
        this.d = new a();
        c(context, attributeSet);
    }

    /* loaded from: classes3.dex */
    public static class f {
        public final int a;
        public String b;
        public int c;
        public u3 d;
        public boolean e;
        public boolean f;

        public f(String str, u3 u3Var) {
            this.a = 0;
            this.b = str;
            this.c = 0;
            this.d = u3Var;
            this.f = false;
        }

        public u3 a() {
            return this.d;
        }

        public int b() {
            return this.c;
        }

        public String c() {
            return this.b;
        }

        public boolean d() {
            if (this.a == 1) {
                return true;
            }
            return false;
        }

        public void e(int i) {
            this.c = i;
        }

        public f(String str, int i, u3 u3Var) {
            this.a = 0;
            this.b = str;
            this.c = i;
            this.d = u3Var;
            this.f = false;
        }

        public f(String str, boolean z, u3 u3Var) {
            this.a = 0;
            this.b = str;
            this.c = 0;
            this.d = u3Var;
            this.f = z;
        }

        public f(String str, int i, u3 u3Var, boolean z) {
            this.a = 0;
            this.b = str;
            this.c = i;
            this.d = u3Var;
            this.f = z;
        }
    }

    public SubActionButton(Context context) {
        super(context);
        this.d = new a();
        c(context, null);
    }
}
