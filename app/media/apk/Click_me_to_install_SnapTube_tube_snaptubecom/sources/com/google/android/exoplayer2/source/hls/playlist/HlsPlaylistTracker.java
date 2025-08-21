package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import com.google.android.exoplayer2.source.h;
import java.io.IOException;
import o.e43;
import o.k43;
import o.t44;
/* loaded from: classes2.dex */
public interface HlsPlaylistTracker {

    /* loaded from: classes2.dex */
    public static final class PlaylistResetException extends IOException {
        public final Uri url;

        public PlaylistResetException(Uri uri) {
            this.url = uri;
        }
    }

    /* loaded from: classes2.dex */
    public static final class PlaylistStuckException extends IOException {
        public final Uri url;

        public PlaylistStuckException(Uri uri) {
            this.url = uri;
        }
    }

    /* loaded from: classes2.dex */
    public interface a {
        HlsPlaylistTracker a(e43 e43Var, t44 t44Var, k43 k43Var);
    }

    /* loaded from: classes2.dex */
    public interface b {
        void b();

        boolean c(Uri uri, long j);
    }

    /* loaded from: classes2.dex */
    public interface c {
        void c(HlsMediaPlaylist hlsMediaPlaylist);
    }

    void a(b bVar);

    void c(Uri uri);

    long d();

    com.google.android.exoplayer2.source.hls.playlist.b f();

    void g(Uri uri);

    void h(b bVar);

    boolean j(Uri uri);

    boolean k();

    void l(Uri uri, h.a aVar, c cVar);

    void m();

    HlsMediaPlaylist n(Uri uri, boolean z);

    void stop();
}
