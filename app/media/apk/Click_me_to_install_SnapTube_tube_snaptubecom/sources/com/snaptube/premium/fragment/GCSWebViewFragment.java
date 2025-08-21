package com.snaptube.premium.fragment;

import android.app.Activity;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.URLUtil;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.fragment.TabHostFragment;
import com.wandoujia.base.config.GlobalConfig;
import io.intercom.android.sdk.models.carousel.ActionType;
import java.util.regex.Pattern;
import kotlin.Pair;
import o.az2;
import o.bo6;
import o.bw2;
import o.fz8;
import o.jk1;
import o.mr4;
import o.og8;
import o.qz3;
import o.xh4;
import o.yv6;
import org.mozilla.javascript.Token;
/* loaded from: classes4.dex */
public class GCSWebViewFragment extends BaseWebViewFragment implements mr4, yv6, TabHostFragment.c {
    public static Pattern s = Pattern.compile("(?:.*\\.)?google\\.com(\\..+)?/url\\?");
    public static Pattern t = Pattern.compile("(?:.*\\.)?google\\.com(\\..+)?/search\\?");
    public static Pattern u = Pattern.compile("(?:.*\\.)?google\\.com(\\..+)?/sorry/index");
    public String l;
    public String m;
    public String n;

    /* renamed from: o  reason: collision with root package name */
    public String f436o;
    public String p;
    public String q;
    public boolean r = false;

    /* loaded from: classes4.dex */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            FrameLayout frameLayout = GCSWebViewFragment.this.j;
            if (frameLayout != null && frameLayout.getViewTreeObserver().isAlive()) {
                int i3 = GCSWebViewFragment.this.i3();
                int b = jk1.b(GCSWebViewFragment.this.getContext(), Token.SET);
                GCSWebViewFragment gCSWebViewFragment = GCSWebViewFragment.this;
                gCSWebViewFragment.r3(gCSWebViewFragment.j, i3, b);
                GCSWebViewFragment.this.j.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        }
    }

    @Override // com.snaptube.premium.fragment.TabHostFragment.c
    public void L1() {
        WebView Q2 = Q2();
        if (Q2 != null) {
            Q2.scrollTo(0, 0);
        }
    }

    @Override // o.yv6
    public void T0() {
        bw2.l("/search/web");
        bo6.K().h("/search/web", null);
    }

    @Override // com.snaptube.premium.fragment.BaseWebViewFragment
    public void T2() {
    }

    @Override // o.mr4
    public void Z1(Bundle bundle) {
        String string;
        if (bundle == null || (string = bundle.getString("phoenix.intent.extra.SEARCH_QUERY")) == null) {
            return;
        }
        W2(m3(string).toString());
    }

    @Override // com.snaptube.premium.fragment.BaseWebViewFragment
    public void Z2() {
        super.Z2();
        this.j.setVisibility(0);
    }

    public final void h3() {
        FrameLayout frameLayout = this.j;
        if (frameLayout == null) {
            return;
        }
        frameLayout.getViewTreeObserver().addOnGlobalLayoutListener(new a());
    }

    public int i3() {
        return 0;
    }

    public String j3() {
        return "google";
    }

    public final String k3() {
        if ("google".equals(j3())) {
            return "search_google";
        }
        return "search_google_" + j3();
    }

    public final String l3(String str) {
        String i = og8.i(str, "pref");
        if (!TextUtils.isEmpty(i) && i.contains("redirect")) {
            String i2 = og8.i(str, "q");
            if (URLUtil.isNetworkUrl(i2)) {
                return i2;
            }
            return "";
        }
        return "";
    }

    public final Uri m3(String str) {
        return Uri.parse(this.m).buildUpon().appendQueryParameter(this.n, str).build();
    }

    @Override // com.snaptube.premium.fragment.BaseWebViewFragment
    public boolean n(WebView webView, String str) {
        if (s3(str)) {
            if (getContext() != null && !fz8.a.b(getContext(), str, k3())) {
                NavigationManager.X0(getContext(), q3(str), "search", false, k3(), null, true);
                return true;
            }
            return true;
        }
        return super.n(webView, str);
    }

    public final void n3() {
        if (!TextUtils.isEmpty(this.p)) {
            W2(this.p);
        } else if (!TextUtils.isEmpty(this.f436o)) {
            V2(m3(this.f436o));
        }
    }

    public final void o3() {
        n3();
        c3(false);
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (!getUserVisibleHint()) {
            this.r = true;
            return;
        }
        this.r = false;
        n3();
    }

    @Override // com.snaptube.premium.fragment.BaseWebViewFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        SharedPreferences sharedPreferences = activity.getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0);
        this.m = og8.p(sharedPreferences.getString("/search/web/base_url", "https://www.google.com/search?tbm=vid"), "hl", qz3.a());
        this.n = sharedPreferences.getString("/search/web/query_name", "q");
        this.l = sharedPreferences.getString("/search/web/result_url_prefix", "https://www.google.com/url?");
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.f436o = getArguments().getString("phoenix.intent.extra.SEARCH_QUERY");
        }
        if (bundle != null) {
            this.p = bundle.getString("key.last_url");
        }
    }

    @Override // com.snaptube.premium.fragment.BaseWebViewFragment, com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.j.setVisibility(4);
        h3();
        return onCreateView;
    }

    @Override // com.snaptube.premium.fragment.BaseWebViewFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (!getUserVisibleHint()) {
            return;
        }
        p3();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (Q2() != null) {
            bundle.putString("key.last_url", Q2().getUrl());
        }
    }

    public final void p3() {
        String j3 = j3();
        Pair pair = (Pair) az2.a().get(j3);
        if (pair == null) {
            return;
        }
        Boolean bool = (Boolean) pair.getFirst();
        Boolean bool2 = (Boolean) pair.getSecond();
        Boolean bool3 = Boolean.TRUE;
        if (bool3.equals(bool)) {
            o3();
            bool = Boolean.FALSE;
        }
        if (bool3.equals(bool2)) {
            W2("about:blank");
            Y2();
            bool2 = Boolean.FALSE;
        }
        xh4.a(az2.a(), j3, new Pair(bool, bool2));
    }

    public final String q3(String str) {
        if (!u.matcher(str).find()) {
            return str;
        }
        String i = og8.i(str, ActionType.CONTINUE);
        if (TextUtils.isEmpty(i)) {
            return str;
        }
        String i2 = og8.i(i, this.n);
        if (TextUtils.isEmpty(i2)) {
            return str;
        }
        return og8.p(str, ActionType.CONTINUE, Uri.parse(this.m).buildUpon().appendQueryParameter(this.n, i2).build().toString());
    }

    public final void r3(View view, int i, int i2) {
        int height = view.getHeight() - 10;
        long uptimeMillis = SystemClock.uptimeMillis();
        long uptimeMillis2 = SystemClock.uptimeMillis();
        view.dispatchTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis2 + 10, 0, view.getWidth() / 2.0f, height, 0));
        float f = height - i;
        view.dispatchTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis2 + 20, 2, view.getWidth() / 2.0f, f, 0));
        view.dispatchTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis2 + 30, 1, view.getWidth() / 2.0f, f, 0));
        WebView Q2 = Q2();
        if (Q2 != null) {
            Q2.scrollBy(0, i2);
        }
    }

    public final boolean s3(String str) {
        if (str.startsWith(this.l)) {
            return false;
        }
        if (s.matcher(str).find()) {
            this.q = l3(str);
            return false;
        } else if (TextUtils.equals(this.q, str)) {
            this.q = "";
            return false;
        } else {
            return !t.matcher(str).find();
        }
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (isAdded() && z) {
            p3();
            if (this.r) {
                this.r = false;
                n3();
            }
        }
    }
}
