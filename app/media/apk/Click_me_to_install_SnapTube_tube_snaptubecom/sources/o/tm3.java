package o;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
/* loaded from: classes.dex */
public final class tm3 {
    private final c a;

    /* loaded from: classes.dex */
    public interface c {
        @Nullable
        Object a();

        @NonNull
        Uri b();

        @Nullable
        Uri c();

        @NonNull
        ClipDescription getDescription();

        void requestPermission();
    }

    public tm3(@NonNull Uri uri, @NonNull ClipDescription clipDescription, @Nullable Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.a = new a(uri, clipDescription, uri2);
        } else {
            this.a = new b(uri, clipDescription, uri2);
        }
    }

    @Nullable
    public static tm3 f(@Nullable Object obj) {
        if (obj == null || Build.VERSION.SDK_INT < 25) {
            return null;
        }
        return new tm3(new a(obj));
    }

    @NonNull
    public Uri a() {
        return this.a.b();
    }

    @NonNull
    public ClipDescription b() {
        return this.a.getDescription();
    }

    @Nullable
    public Uri c() {
        return this.a.c();
    }

    public void d() {
        this.a.requestPermission();
    }

    @Nullable
    public Object e() {
        return this.a.a();
    }

    @RequiresApi(25)
    /* loaded from: classes.dex */
    public static final class a implements c {
        @NonNull
        final InputContentInfo a;

        public a(@NonNull Object obj) {
            this.a = (InputContentInfo) obj;
        }

        @Override // o.tm3.c
        @NonNull
        public Object a() {
            return this.a;
        }

        @Override // o.tm3.c
        @NonNull
        public Uri b() {
            return this.a.getContentUri();
        }

        @Override // o.tm3.c
        @Nullable
        public Uri c() {
            return this.a.getLinkUri();
        }

        @Override // o.tm3.c
        @NonNull
        public ClipDescription getDescription() {
            return this.a.getDescription();
        }

        @Override // o.tm3.c
        public void requestPermission() {
            this.a.requestPermission();
        }

        public a(@NonNull Uri uri, @NonNull ClipDescription clipDescription, @Nullable Uri uri2) {
            this.a = new InputContentInfo(uri, clipDescription, uri2);
        }
    }

    private tm3(@NonNull c cVar) {
        this.a = cVar;
    }

    /* loaded from: classes.dex */
    public static final class b implements c {
        @NonNull
        private final Uri a;
        @NonNull
        private final ClipDescription b;
        @Nullable
        private final Uri c;

        public b(@NonNull Uri uri, @NonNull ClipDescription clipDescription, @Nullable Uri uri2) {
            this.a = uri;
            this.b = clipDescription;
            this.c = uri2;
        }

        @Override // o.tm3.c
        @Nullable
        public Object a() {
            return null;
        }

        @Override // o.tm3.c
        @NonNull
        public Uri b() {
            return this.a;
        }

        @Override // o.tm3.c
        @Nullable
        public Uri c() {
            return this.c;
        }

        @Override // o.tm3.c
        @NonNull
        public ClipDescription getDescription() {
            return this.b;
        }

        @Override // o.tm3.c
        public void requestPermission() {
        }
    }
}
