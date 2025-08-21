package com.snaptube.premium.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.snaptube.premium.views.VideoEnabledWebView;
/* loaded from: classes4.dex */
public class YouTubeSearchFragment extends VideoWebViewFragment {
    @Override // com.snaptube.premium.fragment.VideoWebViewFragment, com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        WebView webView = this.E.d;
        if (webView instanceof VideoEnabledWebView) {
            ((VideoEnabledWebView) webView).setInterceptTouchEvent(true);
        }
        return onCreateView;
    }
}
