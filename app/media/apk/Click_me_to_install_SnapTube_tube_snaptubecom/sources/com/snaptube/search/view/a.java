package com.snaptube.search.view;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.BaseViewHolder;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.snaptube.mixed_list.view.list.FlowLayout;
import com.snaptube.premium.R;
import com.snaptube.premium.search.model.Filter;
import com.snaptube.premium.search.model.FilterData;
import com.snaptube.premium.search.model.FilterOption;
import com.snaptube.search.view.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.bj4;
import o.bv8;
import o.cr3;
import o.r22;
import o.wu0;
/* loaded from: classes4.dex */
public final class a extends r22 {
    public b a;
    public RecyclerView b;
    public TextView c;
    public FilterData d;

    /* renamed from: com.snaptube.search.view.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public final class C0455a extends BaseQuickAdapter {
        public C0455a(List list) {
            super(R.layout.item_dialog_filter, list);
        }

        public static final void o(FilterOption filterOption, View view, a aVar, Filter filter, View view2) {
            cr3.f(filterOption, "$option");
            cr3.f(aVar, "this$0");
            cr3.f(filter, "$item");
            if (filterOption.getSelected() && !filterOption.getRemovable()) {
                return;
            }
            view.setSelected(!view.isSelected());
            filterOption.setSelected(!filterOption.getSelected());
            aVar.dismiss();
            b bVar = aVar.a;
            if (bVar != null) {
                String title = filter.getTitle();
                cr3.c(title);
                bVar.a(filterOption, title);
            }
        }

        @Override // com.chad.library.adapter.base.BaseQuickAdapter
        /* renamed from: n */
        public void convert(BaseViewHolder baseViewHolder, final Filter filter) {
            cr3.f(baseViewHolder, "holder");
            cr3.f(filter, "item");
            baseViewHolder.setText(R.id.tv_title, filter.getTitle());
            FlowLayout flowLayout = (FlowLayout) baseViewHolder.getView(R.id.filter_flow);
            flowLayout.removeAllViews();
            List<FilterOption> filterOptions = filter.getFilterOptions();
            if (filterOptions != null) {
                final a aVar = a.this;
                ArrayList<View> arrayList = new ArrayList(wu0.t(filterOptions, 10));
                for (final FilterOption filterOption : filterOptions) {
                    final View b = bv8.b(getContext(), R.layout.item_filter_option);
                    TextView textView = (TextView) b.findViewById(R.id.tv_option);
                    ImageView imageView = (ImageView) b.findViewById(R.id.iv_cancel);
                    b.setSelected(filterOption.getSelected());
                    textView.setEnabled(filterOption.getEnabled());
                    b.setEnabled(filterOption.getEnabled());
                    int i = 8;
                    if (b.isSelected()) {
                        textView.setTypeface(Typeface.DEFAULT_BOLD);
                        cr3.e(imageView, "ivCancel");
                        if (filterOption.getRemovable()) {
                            i = 0;
                        }
                        imageView.setVisibility(i);
                    } else {
                        textView.setTypeface(Typeface.DEFAULT);
                        cr3.e(imageView, "ivCancel");
                        imageView.setVisibility(8);
                    }
                    textView.setText(filterOption.getName());
                    b.setOnClickListener(new View.OnClickListener() { // from class: o.fj2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            a.C0455a.o(FilterOption.this, b, aVar, filter, view);
                        }
                    });
                    arrayList.add(b);
                }
                for (View view : arrayList) {
                    flowLayout.addView(view);
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public interface b {
        void a(FilterOption filterOption, String str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super(context);
        cr3.f(context, "context");
    }

    @Override // o.r22
    public int c() {
        return R.layout.dialog_filter_new;
    }

    @Override // o.r22
    public void d() {
        View findViewById = findViewById(R.id.filter_recycler);
        cr3.e(findViewById, "findViewById(R.id.filter_recycler)");
        RecyclerView recyclerView = (RecyclerView) findViewById;
        this.b = recyclerView;
        if (recyclerView == null) {
            cr3.w("filterRecycler");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        View findViewById2 = findViewById(R.id.tv_filter_title);
        cr3.e(findViewById2, "findViewById(R.id.tv_filter_title)");
        this.c = (TextView) findViewById2;
    }

    public final void f(FilterData filterData) {
        List list;
        cr3.f(filterData, "filterData");
        RecyclerView recyclerView = this.b;
        TextView textView = null;
        if (recyclerView == null) {
            cr3.w("filterRecycler");
            recyclerView = null;
        }
        List<Filter> filters = filterData.getFilters();
        if (filters != null) {
            list = CollectionsKt___CollectionsKt.M0(filters);
        } else {
            list = null;
        }
        recyclerView.setAdapter(new C0455a(list));
        TextView textView2 = this.c;
        if (textView2 == null) {
            cr3.w("tvTitle");
        } else {
            textView = textView2;
        }
        textView.setText(filterData.getTitle());
        this.d = filterData;
    }

    public final void g(b bVar) {
        cr3.f(bVar, "callback");
        this.a = bVar;
    }

    @Override // android.app.Dialog
    public void onStart() {
        WindowManager.LayoutParams layoutParams;
        super.onStart();
        Window window = getWindow();
        if (window != null) {
            layoutParams = window.getAttributes();
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            layoutParams.width = bj4.b(getContext().getResources().getDisplayMetrics().widthPixels * 0.8f);
        }
        if (layoutParams != null) {
            layoutParams.height = bj4.b(getContext().getResources().getDisplayMetrics().heightPixels * 0.7f);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setAttributes(layoutParams);
        }
    }
}
