package com.snaptube.premium.search;

import android.content.Context;
import android.graphics.Rect;
import android.text.Editable;
import android.text.Html;
import android.text.Selection;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.DyAppCompatAutoCompleteTextView;
import com.snaptube.mixed_list.imageload.ImageLoaderWrapper;
import com.snaptube.premium.R;
import com.snaptube.premium.manager.SearchHistoryManager;
import com.snaptube.premium.search.SearchSuggestionTextView;
import com.snaptube.util.ProductionEnv;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o.bv8;
import o.e08;
import o.ik3;
import o.ld7;
import o.nd0;
import o.o18;
import o.rg3;
import o.vb7;
import o.vv7;
/* loaded from: classes4.dex */
public class SearchSuggestionTextView extends DyAppCompatAutoCompleteTextView {
    public e e;
    public c f;
    public d g;
    public vb7 h;
    public volatile boolean i;
    public volatile boolean j;

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchSuggestionTextView searchSuggestionTextView = SearchSuggestionTextView.this;
            searchSuggestionTextView.setAdapter(searchSuggestionTextView.e);
        }
    }

    /* loaded from: classes4.dex */
    public class b extends vb7 {
        public b() {
        }

        @Override // o.vb7, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ProductionEnv.debugLog("afterTextChanged: ", editable.toString());
            if (!TextUtils.isEmpty(editable)) {
                SearchSuggestionTextView.this.j = true;
                if (!SearchSuggestionTextView.this.i) {
                    SearchSuggestionTextView.this.i = true;
                    ProductionEnv.debugLog("afterTextChanged", "showDropdown == false");
                    return;
                }
                return;
            }
            SearchSuggestionTextView.this.j();
            SearchSuggestionTextView.this.j = false;
        }
    }

    /* loaded from: classes4.dex */
    public interface c {
        void a(String str);
    }

    /* loaded from: classes4.dex */
    public interface d {
        List a(String str);
    }

    /* loaded from: classes4.dex */
    public class e extends BaseAdapter implements Filterable {
        public List a;
        public String b;

        /* loaded from: classes4.dex */
        public class a implements View.OnClickListener {
            public final /* synthetic */ int a;
            public final /* synthetic */ rg3 b;

            public a(int i, rg3 rg3Var) {
                this.a = i;
                this.b = rg3Var;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                e.this.d(this.a);
                SearchHistoryManager.d().j(this.b.a());
            }
        }

        /* loaded from: classes4.dex */
        public class b extends Filter {
            public b() {
            }

            public final /* synthetic */ void b(Filter.FilterResults filterResults, CharSequence charSequence) {
                if (filterResults.count > 0) {
                    Object obj = filterResults.values;
                    if (obj instanceof List) {
                        e.this.g((List) obj, charSequence.toString());
                    }
                }
            }

            @Override // android.widget.Filter
            public CharSequence convertResultToString(Object obj) {
                if (obj instanceof rg3) {
                    return ((rg3) obj).a();
                }
                return super.convertResultToString(obj);
            }

            @Override // android.widget.Filter
            public Filter.FilterResults performFiltering(CharSequence charSequence) {
                List list;
                if (SearchSuggestionTextView.this.g != null) {
                    list = SearchSuggestionTextView.this.g.a(charSequence.toString());
                } else {
                    list = null;
                }
                Filter.FilterResults filterResults = new Filter.FilterResults();
                ArrayList arrayList = new ArrayList();
                if (list != null) {
                    arrayList.addAll(list);
                }
                filterResults.values = arrayList;
                filterResults.count = arrayList.size();
                return filterResults;
            }

            @Override // android.widget.Filter
            public void publishResults(final CharSequence charSequence, final Filter.FilterResults filterResults) {
                ProductionEnv.debugLog("publishResults", "filterResults count =" + filterResults.count);
                if (SearchSuggestionTextView.this.j && !SearchSuggestionTextView.this.isPerformingCompletion()) {
                    if (!SearchSuggestionTextView.this.i) {
                        SearchSuggestionTextView.this.i = true;
                        filterResults.count = 0;
                        return;
                    }
                    SearchSuggestionTextView.this.post(new Runnable() { // from class: o.vz6
                        @Override // java.lang.Runnable
                        public final void run() {
                            SearchSuggestionTextView.e.b.this.b(filterResults, charSequence);
                        }
                    });
                    return;
                }
                filterResults.count = 0;
            }
        }

        public final boolean a(int i) {
            List list = this.a;
            if (list == null || list.isEmpty() || i < 0 || i >= getCount()) {
                return true;
            }
            return false;
        }

        public void d(int i) {
            if (a(i)) {
                return;
            }
            this.a.remove(i);
            ProductionEnv.debugLog("removeHistory: ", "removeHistory");
            notifyDataSetChanged();
        }

        public final Object e(int i) {
            if (a(i)) {
                return null;
            }
            return this.a.get(i);
        }

        public final void f(String str, TextView textView, String str2) {
            SpannableString spannableString = new SpannableString(str);
            if (TextUtils.isEmpty(str2)) {
                textView.setText(spannableString);
                return;
            }
            try {
                Matcher matcher = Pattern.compile(e08.e(str2)).matcher(new SpannableString(str.toLowerCase()));
                while (matcher.find()) {
                    spannableString.setSpan(new ForegroundColorSpan(textView.getResources().getColor(R.color.text_accent_second_color)), matcher.start(), matcher.end(), 33);
                }
            } catch (Exception e) {
                ProductionEnv.logException("PatternSyntaxException", e);
            }
            textView.setText(spannableString);
        }

        public void g(List list, String str) {
            this.a = list;
            this.b = str;
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            List list = this.a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // android.widget.Filterable
        public Filter getFilter() {
            return new b();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return e(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i) {
            if (a(i)) {
                return 2;
            }
            return ((rg3) this.a.get(i)).getType();
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (a(i)) {
                return null;
            }
            rg3 rg3Var = (rg3) this.a.get(i);
            int itemViewType = getItemViewType(i);
            if (itemViewType != 0) {
                if (itemViewType != 1) {
                    if (view == null) {
                        view = bv8.c(viewGroup, R.layout.suggestion_item);
                    }
                    f(rg3Var.a(), (TextView) view.findViewById(R.id.suggestion_item_name), this.b);
                    ik3.b((ImageView) view.findViewById(R.id.suggestion_item_icon), R.drawable.ic_search, R.color.content_weak);
                } else {
                    if (view == null) {
                        view = bv8.c(viewGroup, R.layout.history_suggestion_item);
                    }
                    f(rg3Var.a(), (TextView) view.findViewById(R.id.suggestion_item_name), this.b);
                    ik3.b((ImageView) view.findViewById(R.id.suggestion_item_icon), R.drawable.ic_history, R.color.content_weak);
                    view.findViewById(R.id.delete_icon).setOnClickListener(new a(i, rg3Var));
                }
            } else {
                if (view == null) {
                    view = bv8.c(viewGroup, R.layout.suggestion_site);
                }
                ld7 ld7Var = (ld7) this.a.get(i);
                ((TextView) view.findViewById(R.id.tv_site_title)).setText(ld7Var.c());
                f(ld7Var.d(), (TextView) view.findViewById(R.id.tv_site_url), this.b);
                ImageView imageView = (ImageView) view.findViewById(R.id.iv_site_icon);
                if (!TextUtils.isEmpty(ld7Var.b())) {
                    ImageLoaderWrapper.c().b(view.getContext()).o(ld7Var.b()).g(imageView);
                } else {
                    nd0.a.e(ld7Var.d(), R.drawable.ic_website, imageView);
                }
            }
            return view;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 3;
        }

        public e() {
        }
    }

    public SearchSuggestionTextView(Context context) {
        this(context, null);
    }

    private int getMaxAvailableHeight() {
        View findViewById;
        int dropDownAnchor = getDropDownAnchor();
        if (dropDownAnchor == -1 || (findViewById = getRootView().findViewById(dropDownAnchor)) == null) {
            return -2;
        }
        Rect rect = new Rect();
        findViewById.getRootView().getWindowVisibleDisplayFrame(rect);
        int[] iArr = new int[2];
        findViewById.getLocationOnScreen(iArr);
        int height = rect.bottom - (iArr[1] + findViewById.getHeight());
        if (height < 0) {
            return -2;
        }
        return height;
    }

    private void h() {
        this.e = new e();
        o18.k(new a());
        b bVar = new b();
        this.h = bVar;
        addTextChangedListener(bVar);
        setInputType(getInputType() | 524288);
    }

    @Override // android.widget.AutoCompleteTextView
    public void dismissDropDown() {
        try {
            super.dismissDropDown();
        } catch (Throwable unused) {
        }
        ProductionEnv.debugLog("dismissDropDown", "dismissDropDown");
        try {
            Field declaredField = AutoCompleteTextView.class.getDeclaredField("mPopupCanBeUpdated");
            declaredField.setAccessible(true);
            declaredField.set(this, Boolean.TRUE);
        } catch (Throwable unused2) {
        }
    }

    @Override // android.view.View
    public boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4) {
            return false;
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.widget.AutoCompleteTextView
    public boolean enoughToFilter() {
        if (getText().length() >= 1) {
            return true;
        }
        return false;
    }

    public void i(String str) {
        removeTextChangedListener(this.h);
        k(str);
        addTextChangedListener(this.h);
    }

    public void j() {
        dismissDropDown();
    }

    public void k(String str) {
        this.i = false;
        if (TextUtils.isEmpty(str)) {
            setText((CharSequence) null);
            return;
        }
        setText(Html.fromHtml(str));
        Selection.setSelection(getText(), getText().toString().length());
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.Filter.FilterListener
    public void onFilterComplete(int i) {
        super.onFilterComplete(i);
        ProductionEnv.debugLog("onFilterComplete", "onFilterComplete");
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 84 || i == 66) {
            dismissDropDown();
            c cVar = this.f;
            if (cVar != null) {
                cVar.a(getText().toString());
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z) {
    }

    public void setOnSearchListener(c cVar) {
        this.f = cVar;
    }

    public void setRequestSuggestionListener(d dVar) {
        this.g = dVar;
    }

    @Override // android.widget.AutoCompleteTextView
    public void showDropDown() {
        if (vv7.U(getContext())) {
            ProductionEnv.debugLog("SearchSuggestionTextVie", "showDropDown");
            setDropDownHeight(getMaxAvailableHeight());
            super.showDropDown();
        }
    }

    public SearchSuggestionTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SearchSuggestionTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = true;
        this.j = true;
        h();
    }
}
