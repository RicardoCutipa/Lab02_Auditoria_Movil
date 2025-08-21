package com.snaptube.premium.playback.history;

import android.content.Intent;
import android.net.Uri;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import java.util.ArrayDeque;
import java.util.Iterator;
import kotlin.LazyThreadSafetyMode;
import kotlin.b;
import o.cr3;
import o.i14;
import o.tu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class VideoHistoryStack {
    public Intent a;
    public final i14 b = b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.premium.playback.history.VideoHistoryStack$backStack$2
        @Override // o.tu2
        @NotNull
        public final ArrayDeque<Intent> invoke() {
            return new ArrayDeque<>();
        }
    });

    public final ArrayDeque a() {
        return (ArrayDeque) this.b.getValue();
    }

    public final boolean b(Intent intent, Intent intent2) {
        String str;
        if (intent2 == null) {
            return false;
        }
        Uri data = intent.getData();
        String str2 = null;
        if (data != null) {
            str = data.getQueryParameter("url");
        } else {
            str = null;
        }
        Uri data2 = intent2.getData();
        if (data2 != null) {
            str2 = data2.getQueryParameter("url");
        }
        return cr3.a(str, str2);
    }

    public final Intent c() {
        if (a().isEmpty()) {
            return null;
        }
        return (Intent) a().peek();
    }

    public final Intent d() {
        if (a().isEmpty()) {
            return null;
        }
        return (Intent) a().pop();
    }

    public final void e() {
        Intent intent;
        Intent intent2 = (Intent) a().peek();
        if ((intent2 == null || !b(intent2, this.a)) && (intent = this.a) != null) {
            a().push(intent);
        }
    }

    public final void f(Intent intent) {
        cr3.f(intent, "currentVideo");
        this.a = intent;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int size = a().size();
        sb.append("stack(" + size + ")-->[");
        Iterator it2 = a().iterator();
        while (it2.hasNext()) {
            String stringExtra = ((Intent) it2.next()).getStringExtra(IntentUtil.VIDEO_TITLE);
            sb.append(stringExtra + " , ");
        }
        sb.delete(sb.length() - 3, sb.length());
        String sb2 = sb.toString();
        cr3.e(sb2, "sb.toString()");
        return sb2;
    }
}
