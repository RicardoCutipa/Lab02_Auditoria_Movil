package o;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Surface;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.k;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.h;
import com.google.android.exoplayer2.trackselection.b;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.snaptube.ads.mraid.SnapAdConstants;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Locale;
import o.ug;
/* loaded from: classes2.dex */
public class b52 implements ug {
    public static final NumberFormat f;
    public final com.google.android.exoplayer2.trackselection.b a;
    public final String b;
    public final k.c c = new k.c();
    public final k.b d = new k.b();
    public final long e = SystemClock.elapsedRealtime();

    static {
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        f = numberFormat;
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
        numberFormat.setGroupingUsed(false);
    }

    public b52(com.google.android.exoplayer2.trackselection.b bVar, String str) {
        this.a = bVar;
        this.b = str;
    }

    public static String J(int i, int i2) {
        if (i < 2) {
            return "N/A";
        }
        if (i2 != 0) {
            if (i2 != 8) {
                if (i2 == 16) {
                    return "YES";
                }
                throw new IllegalStateException();
            }
            return "YES_NOT_SEAMLESS";
        }
        return "NO";
    }

    public static String K(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return "?";
                        }
                        return "INTERNAL";
                    }
                    return "AD_INSERTION";
                }
                return "SEEK_ADJUSTMENT";
            }
            return "SEEK";
        }
        return "PERIOD_TRANSITION";
    }

    public static String N(int i) {
        if (i != 0) {
            if (i != 1) {
                return "?";
            }
            return "TRANSIENT_AUDIO_FOCUS_LOSS";
        }
        return "NONE";
    }

    public static String O(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return "?";
                }
                return "ALL";
            }
            return "ONE";
        }
        return "OFF";
    }

    public static String P(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return "?";
                    }
                    return "ENDED";
                }
                return "READY";
            }
            return "BUFFERING";
        }
        return "IDLE";
    }

    public static String Q(long j) {
        if (j == C.TIME_UNSET) {
            return "?";
        }
        return f.format(((float) j) / 1000.0f);
    }

    public static String R(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return "?";
                }
                return "DYNAMIC";
            }
            return "RESET";
        }
        return "PREPARED";
    }

    public static String S(com.google.android.exoplayer2.trackselection.c cVar, TrackGroup trackGroup, int i) {
        boolean z;
        if (cVar != null && cVar.getTrackGroup() == trackGroup && cVar.indexOf(i) != -1) {
            z = true;
        } else {
            z = false;
        }
        return T(z);
    }

    public static String T(boolean z) {
        if (z) {
            return "[X]";
        }
        return "[ ]";
    }

    @Override // o.ug
    public void A(ug.a aVar, int i, long j, long j2) {
        Y(aVar, "audioTrackUnderrun", i + ", " + j + ", " + j2 + "]", null);
    }

    @Override // o.ug
    public void B(ug.a aVar, int i, ne1 ne1Var) {
        W(aVar, "decoderEnabled", ni8.d0(i));
    }

    @Override // o.ug
    public void D(ug.a aVar, int i) {
        int i2 = aVar.b.i();
        int p = aVar.b.p();
        U("timeline [" + M(aVar) + ", periodCount=" + i2 + ", windowCount=" + p + ", reason=" + R(i));
        for (int i3 = 0; i3 < Math.min(i2, 3); i3++) {
            aVar.b.f(i3, this.d);
            U("  period [" + Q(this.d.h()) + "]");
        }
        if (i2 > 3) {
            U("  ...");
        }
        for (int i4 = 0; i4 < Math.min(p, 3); i4++) {
            aVar.b.n(i4, this.c);
            U("  window [" + Q(this.c.c()) + ", " + this.c.f + ", " + this.c.g + "]");
        }
        if (p > 3) {
            U("  ...");
        }
        U("]");
    }

    @Override // o.ug
    public void F(ug.a aVar) {
        V(aVar, "mediaPeriodCreated");
    }

    @Override // o.ug
    public void G(ug.a aVar, int i) {
        W(aVar, "audioSessionId", Integer.toString(i));
    }

    @Override // o.ug
    public void H(ug.a aVar, ExoPlaybackException exoPlaybackException) {
        Z(aVar, "playerFailed", exoPlaybackException);
    }

    @Override // o.ug
    public void I(ug.a aVar, h.c cVar) {
        W(aVar, "upstreamDiscarded", Format.R(cVar.c));
    }

    public final String L(ug.a aVar, String str, String str2, Throwable th) {
        String e;
        String str3 = str + " [" + M(aVar);
        if (str2 != null) {
            str3 = str3 + ", " + str2;
        }
        if (!TextUtils.isEmpty(ga4.e(th))) {
            str3 = str3 + "\n  " + e.replace("\n", "\n  ") + '\n';
        }
        return str3 + "]";
    }

    public final String M(ug.a aVar) {
        String str = "window=" + aVar.c;
        if (aVar.d != null) {
            str = str + ", period=" + aVar.b.b(aVar.d.a);
            if (aVar.d.b()) {
                str = (str + ", adGroup=" + aVar.d.b) + ", ad=" + aVar.d.c;
            }
        }
        return "eventTime=" + Q(aVar.a - this.e) + ", mediaPos=" + Q(aVar.f) + ", " + str;
    }

    public void U(String str) {
        ga4.b(this.b, str);
    }

    public final void V(ug.a aVar, String str) {
        U(L(aVar, str, null, null));
    }

    public final void W(ug.a aVar, String str, String str2) {
        U(L(aVar, str, str2, null));
    }

    public void X(String str) {
        ga4.c(this.b, str);
    }

    public final void Y(ug.a aVar, String str, String str2, Throwable th) {
        X(L(aVar, str, str2, th));
    }

    public final void Z(ug.a aVar, String str, Throwable th) {
        X(L(aVar, str, null, th));
    }

    @Override // o.ug
    public void a(ug.a aVar, int i, int i2) {
        W(aVar, "surfaceSize", i + ", " + i2);
    }

    public final void a0(ug.a aVar, String str, Exception exc) {
        Y(aVar, "internalError", str, exc);
    }

    @Override // o.ug
    public void b(ug.a aVar, int i) {
        W(aVar, "playbackSuppressionReason", N(i));
    }

    public final void b0(Metadata metadata, String str) {
        for (int i = 0; i < metadata.d(); i++) {
            U(str + metadata.c(i));
        }
    }

    @Override // o.ug
    public void c(ug.a aVar, boolean z) {
        W(aVar, SnapAdConstants.VALUE_CONTAINER_STATUS_LOADING, Boolean.toString(z));
    }

    @Override // o.ug
    public void d(ug.a aVar, Surface surface) {
        W(aVar, "renderedFirstFrame", String.valueOf(surface));
    }

    @Override // o.ug
    public void e(ug.a aVar, TrackGroupArray trackGroupArray, a78 a78Var) {
        b.a aVar2;
        int i;
        com.google.android.exoplayer2.trackselection.b bVar = this.a;
        if (bVar != null) {
            aVar2 = bVar.g();
        } else {
            aVar2 = null;
        }
        if (aVar2 == null) {
            W(aVar, "tracks", "[]");
            return;
        }
        U("tracks [" + M(aVar));
        int c = aVar2.c();
        int i2 = 0;
        while (true) {
            String str = "  ]";
            String str2 = " [";
            if (i2 >= c) {
                break;
            }
            TrackGroupArray e = aVar2.e(i2);
            com.google.android.exoplayer2.trackselection.c a = a78Var.a(i2);
            if (e.a > 0) {
                StringBuilder sb = new StringBuilder();
                i = c;
                sb.append("  Renderer:");
                sb.append(i2);
                sb.append(" [");
                U(sb.toString());
                int i3 = 0;
                while (i3 < e.a) {
                    TrackGroup a2 = e.a(i3);
                    TrackGroupArray trackGroupArray2 = e;
                    String str3 = str;
                    String J = J(a2.a, aVar2.a(i2, i3, false));
                    U("    Group:" + i3 + ", adaptive_supported=" + J + str2);
                    int i4 = 0;
                    while (i4 < a2.a) {
                        String S = S(a, a2, i4);
                        String e2 = hh6.e(aVar2.f(i2, i3, i4));
                        String str4 = str2;
                        U("      " + S + " Track:" + i4 + ", " + Format.R(a2.a(i4)) + ", supported=" + e2);
                        i4++;
                        str2 = str4;
                    }
                    U("    ]");
                    i3++;
                    e = trackGroupArray2;
                    str = str3;
                }
                String str5 = str;
                if (a != null) {
                    int i5 = 0;
                    while (true) {
                        if (i5 >= a.length()) {
                            break;
                        }
                        Metadata metadata = a.getFormat(i5).g;
                        if (metadata != null) {
                            U("    Metadata [");
                            b0(metadata, "      ");
                            U("    ]");
                            break;
                        }
                        i5++;
                    }
                }
                U(str5);
            } else {
                i = c;
            }
            i2++;
            c = i;
        }
        String str6 = " [";
        TrackGroupArray g = aVar2.g();
        if (g.a > 0) {
            U("  Renderer:None [");
            int i6 = 0;
            while (i6 < g.a) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("    Group:");
                sb2.append(i6);
                String str7 = str6;
                sb2.append(str7);
                U(sb2.toString());
                TrackGroup a3 = g.a(i6);
                for (int i7 = 0; i7 < a3.a; i7++) {
                    String T = T(false);
                    String e3 = hh6.e(0);
                    U("      " + T + " Track:" + i7 + ", " + Format.R(a3.a(i7)) + ", supported=" + e3);
                }
                U("    ]");
                i6++;
                str6 = str7;
            }
            U("  ]");
        }
        U("]");
    }

    @Override // o.ug
    public void g(ug.a aVar, boolean z) {
        W(aVar, "shuffleModeEnabled", Boolean.toString(z));
    }

    @Override // o.ug
    public void h(ug.a aVar, Metadata metadata) {
        U("metadata [" + M(aVar));
        b0(metadata, "  ");
        U("]");
    }

    @Override // o.ug
    public void i(ug.a aVar, int i) {
        W(aVar, "repeatMode", O(i));
    }

    @Override // o.ug
    public void j(ug.a aVar) {
        V(aVar, "mediaPeriodReadingStarted");
    }

    @Override // o.ug
    public void k(ug.a aVar, int i, String str, long j) {
        W(aVar, "decoderInitialized", ni8.d0(i) + ", " + str);
    }

    @Override // o.ug
    public void l(ug.a aVar, int i, Format format) {
        W(aVar, "decoderInputFormat", ni8.d0(i) + ", " + Format.R(format));
    }

    @Override // o.ug
    public void m(ug.a aVar, boolean z, int i) {
        W(aVar, RemoteConfigConstants$ResponseFieldKey.STATE, z + ", " + P(i));
    }

    @Override // o.ug
    public void n(ug.a aVar) {
        V(aVar, "seekProcessed");
    }

    @Override // o.ug
    public void o(ug.a aVar) {
        V(aVar, "mediaPeriodReleased");
    }

    @Override // o.ug
    public void q(ug.a aVar, h.b bVar, h.c cVar, IOException iOException, boolean z) {
        a0(aVar, "loadError", iOException);
    }

    @Override // o.ug
    public void r(ug.a aVar, int i, long j) {
        W(aVar, "droppedFrames", Integer.toString(i));
    }

    @Override // o.ug
    public void s(ug.a aVar, int i) {
        W(aVar, "positionDiscontinuity", K(i));
    }

    @Override // o.ug
    public void t(ug.a aVar, boolean z) {
        W(aVar, "isPlaying", Boolean.toString(z));
    }

    @Override // o.ug
    public void u(ug.a aVar, int i, ne1 ne1Var) {
        W(aVar, "decoderDisabled", ni8.d0(i));
    }

    @Override // o.ug
    public void v(ug.a aVar) {
        V(aVar, "seekStarted");
    }

    @Override // o.ug
    public void w(ug.a aVar, int i, int i2, int i3, float f2) {
        W(aVar, "videoSize", i + ", " + i2);
    }

    @Override // o.ug
    public void x(ug.a aVar, h.c cVar) {
        W(aVar, "downstreamFormat", Format.R(cVar.c));
    }

    @Override // o.ug
    public void y(ug.a aVar, float f2) {
        W(aVar, "volume", Float.toString(f2));
    }

    @Override // o.ug
    public void z(ug.a aVar, it5 it5Var) {
        W(aVar, "playbackParameters", ni8.A("speed=%.2f, pitch=%.2f, skipSilence=%s", Float.valueOf(it5Var.a), Float.valueOf(it5Var.b), Boolean.valueOf(it5Var.c)));
    }

    @Override // o.ug
    public void C(ug.a aVar, h.b bVar, h.c cVar) {
    }

    @Override // o.ug
    public void f(ug.a aVar, h.b bVar, h.c cVar) {
    }

    @Override // o.ug
    public void p(ug.a aVar, h.b bVar, h.c cVar) {
    }

    @Override // o.ug
    public void E(ug.a aVar, int i, long j, long j2) {
    }
}
