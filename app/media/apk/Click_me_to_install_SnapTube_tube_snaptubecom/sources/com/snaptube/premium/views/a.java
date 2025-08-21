package com.snaptube.premium.views;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.util.ViewExtKt;
import com.wandoujia.base.view.EventListPopupWindow;
import java.util.List;
import o.cr3;
import o.ik3;
import o.jk1;
import o.nf1;
import o.y41;
/* loaded from: classes4.dex */
public final class a {
    public static final C0442a a = new C0442a(null);

    /* renamed from: com.snaptube.premium.views.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static final class C0442a {
        public C0442a() {
        }

        public final EventListPopupWindow a(Context context, List list) {
            cr3.f(context, "ctx");
            cr3.f(list, "menuItems");
            EventListPopupWindow eventListPopupWindow = new EventListPopupWindow(context);
            eventListPopupWindow.y(new b(list));
            eventListPopupWindow.n0(8388613);
            eventListPopupWindow.c(y41.e(context, R.drawable.shape_corner_4dp_bg));
            eventListPopupWindow.r0(true);
            eventListPopupWindow.g(-jk1.a(context, 8.0f));
            eventListPopupWindow.m0(jk1.a(context, 224.0f));
            eventListPopupWindow.D0(Config.Y3(context));
            return eventListPopupWindow;
        }

        public /* synthetic */ C0442a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends BaseAdapter {
        public final List a;

        /* renamed from: com.snaptube.premium.views.a$b$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C0443a {
            public final View a;
            public TextView b;
            public ImageView c;
            public ImageView d;
            public final View e;

            public C0443a(View view) {
                cr3.f(view, "itemView");
                this.a = view;
                View findViewById = view.findViewById(R.id.tv_menu_title);
                cr3.e(findViewById, "itemView.findViewById(R.id.tv_menu_title)");
                this.b = (TextView) findViewById;
                View findViewById2 = view.findViewById(R.id.iv_menu_icon);
                cr3.e(findViewById2, "itemView.findViewById(R.id.iv_menu_icon)");
                this.c = (ImageView) findViewById2;
                View findViewById3 = view.findViewById(R.id.iv_dot);
                cr3.e(findViewById3, "itemView.findViewById(R.id.iv_dot)");
                this.d = (ImageView) findViewById3;
                View findViewById4 = view.findViewById(R.id.divider);
                cr3.e(findViewById4, "itemView.findViewById(R.id.divider)");
                this.e = findViewById4;
            }

            public final void a(c cVar) {
                cr3.f(cVar, "item");
                ViewExtKt.g(this.d, cVar.d());
                ViewExtKt.g(this.e, cVar.a());
                this.b.setText(cVar.e());
                if (cVar.b() == 0) {
                    this.c.setVisibility(8);
                    return;
                }
                this.c.setVisibility(0);
                ik3.b(this.c, cVar.b(), R.color.content_main);
            }
        }

        public b(List list) {
            cr3.f(list, "menuItems");
            this.a = list;
        }

        @Override // android.widget.Adapter
        /* renamed from: a */
        public c getItem(int i) {
            return (c) this.a.get(i);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.a.size();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return getItem(i).c();
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            C0443a c0443a;
            cr3.f(viewGroup, "parent");
            if (view == null) {
                view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_comm_menu, viewGroup, false);
                cr3.e(view, "from(parent.context)\n   …comm_menu, parent, false)");
                c0443a = new C0443a(view);
                view.setTag(c0443a);
            } else {
                Object tag = view.getTag();
                cr3.d(tag, "null cannot be cast to non-null type com.snaptube.premium.views.ListPopupMenu.MenuAdapter.ViewHolder");
                c0443a = (C0443a) tag;
            }
            c0443a.a((c) this.a.get(i));
            return view;
        }
    }

    /* loaded from: classes4.dex */
    public static final class c {
        public final int a;
        public String b;
        public final int c;
        public final boolean d;
        public final boolean e;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public c(int i, String str, int i2) {
            this(i, str, i2, false, false, 24, null);
            cr3.f(str, "title");
        }

        public final boolean a() {
            return this.e;
        }

        public final int b() {
            return this.c;
        }

        public final int c() {
            return this.a;
        }

        public final boolean d() {
            return this.d;
        }

        public final String e() {
            return this.b;
        }

        public c(int i, String str, int i2, boolean z, boolean z2) {
            cr3.f(str, "title");
            this.a = i;
            this.b = str;
            this.c = i2;
            this.d = z;
            this.e = z2;
        }

        public /* synthetic */ c(int i, String str, int i2, boolean z, boolean z2, int i3, nf1 nf1Var) {
            this(i, str, i2, (i3 & 8) != 0 ? false : z, (i3 & 16) != 0 ? false : z2);
        }
    }

    public static final EventListPopupWindow a(Context context, List list) {
        return a.a(context, list);
    }
}
