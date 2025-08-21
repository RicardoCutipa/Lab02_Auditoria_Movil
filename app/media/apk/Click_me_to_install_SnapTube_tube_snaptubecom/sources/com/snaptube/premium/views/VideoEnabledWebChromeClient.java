package com.snaptube.premium.views;

import android.media.MediaPlayer;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import android.widget.VideoView;
import o.sr8;
/* loaded from: classes4.dex */
public class VideoEnabledWebChromeClient extends BaseWebChromeClient implements MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener {
    private View activityNonVideoView;
    private ViewGroup activityVideoView;
    private boolean isVideoFullscreen;
    private View loadingView;
    private a toggledFullscreenCallback;
    private WebChromeClient.CustomViewCallback videoViewCallback;
    private FrameLayout videoViewContainer;
    private VideoEnabledWebView webView;

    /* loaded from: classes4.dex */
    public interface a {
    }

    public VideoEnabledWebChromeClient(View view, ViewGroup viewGroup, VideoEnabledWebView videoEnabledWebView, sr8.b bVar, long j) {
        super(videoEnabledWebView.getContext(), bVar, j, videoEnabledWebView.getClass().getSimpleName());
        this.activityNonVideoView = view;
        this.activityVideoView = viewGroup;
        this.webView = videoEnabledWebView;
        this.isVideoFullscreen = false;
    }

    @Override // com.snaptube.premium.views.BaseWebChromeClient, android.webkit.WebChromeClient
    public View getVideoLoadingProgressView() {
        View view = this.loadingView;
        if (view != null) {
            view.setVisibility(0);
            return this.loadingView;
        }
        return super.getVideoLoadingProgressView();
    }

    @Override // com.snaptube.premium.views.BaseWebChromeClient
    public boolean isVideoFullscreen() {
        return this.isVideoFullscreen;
    }

    @Override // com.snaptube.premium.views.BaseWebChromeClient
    public boolean onBackPressed() {
        if (this.isVideoFullscreen) {
            onHideCustomView();
            return true;
        }
        return false;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        onHideCustomView();
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        return false;
    }

    @Override // com.snaptube.premium.views.BaseWebChromeClient, android.webkit.WebChromeClient
    public void onHideCustomView() {
        if (this.isVideoFullscreen) {
            this.activityVideoView.setVisibility(4);
            this.activityNonVideoView.setVisibility(0);
            this.activityVideoView.removeView(this.videoViewContainer);
            WebChromeClient.CustomViewCallback customViewCallback = this.videoViewCallback;
            if (customViewCallback != null && !customViewCallback.getClass().getName().contains(".chromium.")) {
                this.videoViewCallback.onCustomViewHidden();
            }
            this.isVideoFullscreen = false;
            this.videoViewContainer = null;
            this.videoViewCallback = null;
        }
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        View view = this.loadingView;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // com.snaptube.premium.views.BaseWebChromeClient, android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        if (view instanceof FrameLayout) {
            FrameLayout frameLayout = (FrameLayout) view;
            View focusedChild = frameLayout.getFocusedChild();
            this.isVideoFullscreen = true;
            this.videoViewContainer = frameLayout;
            this.videoViewCallback = customViewCallback;
            this.activityVideoView.addView(frameLayout, new ViewGroup.LayoutParams(-1, -1));
            this.activityVideoView.setVisibility(0);
            this.activityNonVideoView.setVisibility(4);
            if (focusedChild instanceof VideoView) {
                VideoView videoView = (VideoView) focusedChild;
                videoView.setOnPreparedListener(this);
                videoView.setOnCompletionListener(this);
                videoView.setOnErrorListener(this);
                return;
            }
            VideoEnabledWebView videoEnabledWebView = this.webView;
            if (videoEnabledWebView != null && videoEnabledWebView.getSettings().getJavaScriptEnabled() && (focusedChild instanceof SurfaceView)) {
                this.webView.loadUrl((((((((("javascript:var _ytrp_html5_video_last;") + "var _ytrp_html5_video = document.getElementsByTagName('video')[0];") + "if (_ytrp_html5_video != undefined && _ytrp_html5_video != _ytrp_html5_video_last) {") + "_ytrp_html5_video_last = _ytrp_html5_video;") + "function _ytrp_html5_video_ended() {") + "_VideoEnabledWebView.notifyVideoEnd();") + "}") + "_ytrp_html5_video.addEventListener('ended', _ytrp_html5_video_ended);") + "}");
            }
        }
    }

    public void setLoadingView(View view) {
        this.loadingView = view;
    }

    public void setOnToggledFullscreen(a aVar) {
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
        onShowCustomView(view, customViewCallback);
    }
}
