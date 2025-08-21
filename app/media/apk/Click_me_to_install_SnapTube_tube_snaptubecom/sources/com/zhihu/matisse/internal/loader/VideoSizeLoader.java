package com.zhihu.matisse.internal.loader;

import android.content.Context;
import android.net.Uri;
import android.util.Pair;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import o.mp4;
import o.ou2;
import o.pu6;
import o.xq8;
import rx.c;
/* loaded from: classes5.dex */
public final class VideoSizeLoader {
    public static final HashMap a = new LinkedHashMap<Long, xq8>(200, 0.75f, true) { // from class: com.zhihu.matisse.internal.loader.VideoSizeLoader.1
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<Long, xq8> entry) {
            if (size() > 400) {
                return true;
            }
            return false;
        }
    };

    /* loaded from: classes5.dex */
    public class a implements ou2 {
        public final /* synthetic */ long a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ Uri c;

        public a(long j, Context context, Uri uri) {
            this.a = j;
            this.b = context;
            this.c = uri;
        }

        @Override // o.ou2, java.util.concurrent.Callable
        /* renamed from: a */
        public xq8 call() {
            xq8 xq8Var = (xq8) VideoSizeLoader.a.get(Long.valueOf(this.a));
            if (xq8Var != null) {
                VideoSizeLoader.a.remove(Long.valueOf(this.a));
            } else {
                Pair a = mp4.a(this.b, this.c);
                xq8Var = new xq8(this.a, ((Long) a.first).longValue(), ((Long) a.second).longValue());
            }
            VideoSizeLoader.a.put(Long.valueOf(this.a), xq8Var);
            return xq8Var;
        }
    }

    public static c b(Context context, long j, Uri uri) {
        return c.K(new a(j, context, uri)).x0(pu6.d());
    }
}
