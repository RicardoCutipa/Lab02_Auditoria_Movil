package com.snaptube.premium.search;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.snaptube.premium.R;
import com.snaptube.premium.search.SearchSuggestionTextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.concurrent.NotThreadSafe;
import o.ul3;
@NotThreadSafe
/* loaded from: classes4.dex */
public class SearchSuggestionTextViewSwitcher extends TextSwitcher implements ViewSwitcher.ViewFactory, b {
    public int a;
    public Context b;
    public List c;
    public long d;
    public a e;

    /* loaded from: classes4.dex */
    public static class a extends Handler {
        public final WeakReference a;

        public a(SearchSuggestionTextViewSwitcher searchSuggestionTextViewSwitcher) {
            super(Looper.getMainLooper());
            this.a = new WeakReference(searchSuggestionTextViewSwitcher);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            SearchSuggestionTextViewSwitcher searchSuggestionTextViewSwitcher;
            if (message.what == 1 && (searchSuggestionTextViewSwitcher = (SearchSuggestionTextViewSwitcher) this.a.get()) != null) {
                searchSuggestionTextViewSwitcher.a = searchSuggestionTextViewSwitcher.d();
                searchSuggestionTextViewSwitcher.e();
            }
            super.handleMessage(message);
        }
    }

    public SearchSuggestionTextViewSwitcher(Context context) {
        super(context);
        this.a = 0;
        this.d = Long.MAX_VALUE;
        this.b = context;
        c();
    }

    @Override // com.snaptube.premium.search.b
    public void a() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).clearFocus();
        }
    }

    public final void c() {
        setTag(Long.valueOf(SystemClock.uptimeMillis()));
        this.e = new a(this);
        setFactory(this);
        setInAnimation(AnimationUtils.loadAnimation(this.b, R.anim.in_animator));
        setOutAnimation(AnimationUtils.loadAnimation(this.b, R.anim.out_animator));
    }

    public int d() {
        int i = this.a + 1;
        if (i > this.c.size() - 1) {
            return 0;
        }
        return i;
    }

    public void e() {
        int i;
        List list = this.c;
        if (list != null && (i = this.a) >= 0 && i < list.size()) {
            setTextHint((String) this.c.get(this.a));
        }
    }

    @Override // com.snaptube.premium.search.b
    public SearchSuggestionTextView getCurrentSearchSuggestionTextView() {
        return (SearchSuggestionTextView) getCurrentView();
    }

    @Override // com.snaptube.premium.search.b
    public List<SearchSuggestionTextView> getSuggestionTextViews() {
        int childCount = getChildCount();
        ArrayList arrayList = new ArrayList(childCount);
        for (int i = 0; i < childCount; i++) {
            arrayList.add((SearchSuggestionTextView) getChildAt(i));
        }
        return arrayList;
    }

    @Override // android.widget.ViewSwitcher.ViewFactory
    public View makeView() {
        SearchSuggestionTextView searchSuggestionTextView = (SearchSuggestionTextView) ul3.a(this.b, R.layout.actionbar_search_suggestion_view, null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 16;
        searchSuggestionTextView.setLayoutParams(layoutParams);
        return searchSuggestionTextView;
    }

    public void setChildTextViewEnable(Boolean bool) {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof SearchSuggestionTextView) {
                childAt.setEnabled(bool.booleanValue());
                childAt.setClickable(bool.booleanValue());
                childAt.setLongClickable(bool.booleanValue());
                if (Build.VERSION.SDK_INT >= 23) {
                    childAt.setContextClickable(bool.booleanValue());
                }
            }
        }
    }

    public void setIndex(int i) {
        this.a = i;
    }

    @Override // com.snaptube.premium.search.b
    public void setRequestSuggestionListener(SearchSuggestionTextView.d dVar) {
        for (SearchSuggestionTextView searchSuggestionTextView : getSuggestionTextViews()) {
            searchSuggestionTextView.setRequestSuggestionListener(dVar);
        }
    }

    public void setTextHint(String str) {
        ((TextView) getNextView()).setHint(str);
        showNext();
    }

    public SearchSuggestionTextViewSwitcher(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 0;
        this.d = Long.MAX_VALUE;
        this.b = context;
        c();
    }
}
