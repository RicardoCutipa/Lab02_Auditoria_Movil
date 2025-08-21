package io.intercom.android.sdk.conversation;

import android.webkit.WebView;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Collection;
/* loaded from: classes5.dex */
public class JavascriptRunner {
    private final Collection<Runnable> actionsAfterLoad;
    private boolean hasLoaded;
    private final WebView webView;

    public JavascriptRunner(WebView webView) {
        this(webView, new ArrayList());
    }

    public synchronized void clearPendingScripts() {
        this.actionsAfterLoad.clear();
    }

    public synchronized void reset() {
        this.hasLoaded = false;
        clearPendingScripts();
    }

    public synchronized void run(final String str) {
        try {
            Runnable runnable = new Runnable() { // from class: io.intercom.android.sdk.conversation.JavascriptRunner.1
                @Override // java.lang.Runnable
                public void run() {
                    WebView webView = JavascriptRunner.this.webView;
                    webView.loadUrl("javascript:" + str);
                }
            };
            if (this.hasLoaded) {
                this.webView.post(runnable);
            } else {
                this.actionsAfterLoad.add(runnable);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void runPendingScripts() {
        try {
            this.hasLoaded = true;
            for (Runnable runnable : this.actionsAfterLoad) {
                runnable.run();
            }
            clearPendingScripts();
        } catch (Throwable th) {
            throw th;
        }
    }

    @VisibleForTesting
    public JavascriptRunner(WebView webView, Collection<Runnable> collection) {
        this.hasLoaded = false;
        this.webView = webView;
        this.actionsAfterLoad = collection;
    }
}
