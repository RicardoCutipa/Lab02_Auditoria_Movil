package com.snaptube.premium.search;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import com.snaptube.premium.R;
import com.snaptube.premium.search.ActionBarSearchView;
import com.snaptube.premium.search.SearchSuggestionTextView;
import com.snaptube.util.ProductionEnv;
import o.q48;
import o.ts7;
import o.xm3;
import o.z35;
/* loaded from: classes4.dex */
public abstract class ActionBarSearchView extends FrameLayout {
    public com.snaptube.premium.search.b a;
    public View b;
    public f c;
    public e d;
    public View e;
    public g f;
    public String g;
    public String h;
    public final View.OnClickListener i;

    /* loaded from: classes4.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!TextUtils.isEmpty(ActionBarSearchView.this.getSearchTextView().getText().toString())) {
                ActionBarSearchView.this.getSearchTextView().setText("");
                ActionBarSearchView.this.getSearchTextView().requestFocus();
                ActionBarSearchView.this.getSearchTextView().j();
                xm3.e(ActionBarSearchView.this.getSearchTextView());
                return;
            }
            ActionBarSearchView.d(ActionBarSearchView.this);
        }
    }

    /* loaded from: classes4.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.snaptube.premium.search.c.b();
            ActionBarSearchView.this.m();
        }
    }

    /* loaded from: classes4.dex */
    public class c implements TextWatcher {
        public c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                ActionBarSearchView.this.n();
            } else {
                ActionBarSearchView.this.o();
            }
            if (ActionBarSearchView.this.f != null) {
                ActionBarSearchView.this.f.a(editable.toString().trim(), SearchConst$SearchFrom.MANUAL);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: classes4.dex */
    public interface d {
    }

    /* loaded from: classes4.dex */
    public interface e {
        void a(String str);
    }

    /* loaded from: classes4.dex */
    public interface f {
        void a(String str, SearchConst$SearchFrom searchConst$SearchFrom);
    }

    /* loaded from: classes4.dex */
    public interface g {
        void a(String str, SearchConst$SearchFrom searchConst$SearchFrom);
    }

    public ActionBarSearchView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = new a();
        LayoutInflater.from(getContext()).inflate(getLayoutId(), (ViewGroup) this, true);
        l();
    }

    public static /* bridge */ /* synthetic */ d d(ActionBarSearchView actionBarSearchView) {
        actionBarSearchView.getClass();
        return null;
    }

    public final void e(SearchSuggestionTextView searchSuggestionTextView) {
        searchSuggestionTextView.setOnSearchListener(new SearchSuggestionTextView.c() { // from class: o.e4
            @Override // com.snaptube.premium.search.SearchSuggestionTextView.c
            public final void a(String str) {
                ActionBarSearchView.this.j(str);
            }
        });
        searchSuggestionTextView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: o.f4
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                ActionBarSearchView.this.k(adapterView, view, i, j);
            }
        });
        searchSuggestionTextView.addTextChangedListener(new c());
    }

    public void f() {
        this.a.a();
    }

    public void g(boolean z) {
        int i;
        View view = this.e;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    public abstract int getLayoutId();

    public SearchSuggestionTextView getSearchTextView() {
        return this.a.getCurrentSearchSuggestionTextView();
    }

    public com.snaptube.premium.search.b getSuggestionTextViewSwitcher() {
        return this.a;
    }

    public final CharSequence h(CharSequence charSequence) {
        return charSequence;
    }

    public void i(SearchConst$SearchFrom searchConst$SearchFrom) {
        String trim;
        f fVar;
        e eVar;
        f fVar2;
        if (!z35.B(getContext())) {
            q48.l(getContext(), R.string.no_network_tips2);
            return;
        }
        Editable text = getSearchTextView().getText();
        if (text == null) {
            trim = "";
        } else {
            trim = text.toString().trim();
        }
        CharSequence hint = getSearchTextView().getHint();
        if (!TextUtils.isEmpty(trim) && (fVar2 = this.c) != null) {
            fVar2.a(trim, searchConst$SearchFrom);
        } else if (TextUtils.isEmpty(trim)) {
            String str = this.h;
            if (str != null && (eVar = this.d) != null) {
                eVar.a(str);
            } else if (!TextUtils.isEmpty(this.g) && (fVar = this.c) != null) {
                fVar.a(this.g, SearchConst$SearchFrom.PRESET_WORD);
            } else {
                q48.l(getContext(), R.string.app_search_no_input);
            }
        } else {
            f fVar3 = this.c;
            if (fVar3 != null) {
                fVar3.a(hint.toString(), searchConst$SearchFrom);
            }
        }
    }

    public final /* synthetic */ void j(String str) {
        m();
    }

    public final /* synthetic */ void k(AdapterView adapterView, View view, int i, long j) {
        ProductionEnv.debugLog("SearchView onItemClick", "position=" + i + ", text=" + getSearchTextView().getAdapter().getItem(i));
        i(ts7.c(getSearchTextView().getAdapter().getItemViewType(i)));
    }

    public void l() {
        com.snaptube.premium.search.b bVar = (com.snaptube.premium.search.b) findViewById(R.id.search_box_edit);
        this.a = bVar;
        for (SearchSuggestionTextView searchSuggestionTextView : bVar.getSuggestionTextViews()) {
            e(searchSuggestionTextView);
        }
        getSearchTextView().setHint(h(getContext().getString(R.string.search_to_download)));
        View findViewById = findViewById(R.id.search_box_close);
        this.b = findViewById;
        findViewById.setOnClickListener(this.i);
        View findViewById2 = findViewById(R.id.search_button);
        this.e = findViewById2;
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(new b());
        }
        this.b.setVisibility(8);
    }

    public void m() {
        i(SearchConst$SearchFrom.YOUTUBE_MANUAL);
    }

    public void n() {
        this.b.setVisibility(8);
    }

    public void o() {
        this.b.setVisibility(0);
    }

    public void setDefaultAction(String str) {
        this.h = str;
    }

    public void setHitText(String str) {
        getSearchTextView().setHint(h(str));
    }

    public void setOnActionListener(e eVar) {
        this.d = eVar;
    }

    public void setOnCloseListener(d dVar) {
    }

    public void setOnSearchListener(f fVar) {
        this.c = fVar;
    }

    public void setPresetWords(String str) {
        this.g = str;
    }

    public void setQuery(String str) {
        getSearchTextView().k(str);
        i(null);
    }

    public void setRequestSuggestionListener(SearchSuggestionTextView.d dVar) {
        this.a.setRequestSuggestionListener(dVar);
    }

    public void setTextChangeListener(g gVar) {
        this.f = gVar;
    }

    public ActionBarSearchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = new a();
        LayoutInflater.from(getContext()).inflate(getLayoutId(), (ViewGroup) this, true);
        l();
    }

    public ActionBarSearchView(Context context) {
        super(context);
        this.i = new a();
        LayoutInflater.from(getContext()).inflate(getLayoutId(), (ViewGroup) this, true);
        l();
    }
}
