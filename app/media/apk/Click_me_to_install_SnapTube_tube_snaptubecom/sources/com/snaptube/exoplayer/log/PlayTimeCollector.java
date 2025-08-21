package com.snaptube.exoplayer.log;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.player_guide.f;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import o.cr3;
import o.nf1;
import o.ur5;
import o.wv6;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u0000 <2\u00020\u0001:\u0003=\u001f>B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010\u0003R$\u0010%\u001a\u00020 2\u0006\u0010!\u001a\u00020 8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0012\u0010\"\u001a\u0004\b#\u0010$R$\u0010'\u001a\u00020 2\u0006\u0010!\u001a\u00020 8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001f\u0010\"\u001a\u0004\b&\u0010$R$\u0010)\u001a\u00020 2\u0006\u0010!\u001a\u00020 8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b(\u0010$R$\u0010,\u001a\u00020 2\u0006\u0010!\u001a\u00020 8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b*\u0010\"\u001a\u0004\b+\u0010$R$\u0010-\u001a\u00020 2\u0006\u0010!\u001a\u00020 8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b#\u0010\"\u001a\u0004\b*\u0010$R\u0016\u0010.\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\"R\u0016\u00100\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010\"R\u0016\u00103\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u00102R\u0016\u00106\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u00105R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00105R\u0016\u00109\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00105R\u0016\u0010;\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00105¨\u0006?"}, d2 = {"Lcom/snaptube/exoplayer/log/PlayTimeCollector;", "Landroid/os/Parcelable;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "Lcom/snaptube/exoplayer/log/PlayTimeCollector$Status;", "status", "Lo/dd8;", "C", "(Lcom/snaptube/exoplayer/log/PlayTimeCollector$Status;)V", "", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "a", "q", h.a, "i", "z", "A", TtmlNode.TAG_P, "D", "s", "n", "B", "j", "E", "b", "", "<set-?>", "J", "e", "()J", "foregroundExcludeLockTime", com.snaptube.player_guide.c.a, "backgroundExcludeLockTime", f.c, "lockTime", "d", "getPauseTime", "pauseTime", "bufferingTime", "playStartTime", "g", "phaseStartTime", "Lcom/snaptube/exoplayer/log/PlayTimeCollector$CollectPhase;", "Lcom/snaptube/exoplayer/log/PlayTimeCollector$CollectPhase;", "collectPhase", "", "Z", "isStopped", "isStarted", CampaignEx.JSON_KEY_AD_K, "isPause", "l", "isBuffering", "m", "CollectPhase", "Status", "exoplayer_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class PlayTimeCollector implements Parcelable {
    public long a;
    public long b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;
    public CollectPhase h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public static final b m = new b(null);
    @JvmField
    @NotNull
    public static final Parcelable.Creator<PlayTimeCollector> CREATOR = new a();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/snaptube/exoplayer/log/PlayTimeCollector$CollectPhase;", "", "(Ljava/lang/String;I)V", "FRONT_PLAY", "BACKGROUND_PLAY", "LOCK_PLAY", "PAUSE", "BUFFERING", "exoplayer_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public enum CollectPhase {
        FRONT_PLAY,
        BACKGROUND_PLAY,
        LOCK_PLAY,
        PAUSE,
        BUFFERING
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/snaptube/exoplayer/log/PlayTimeCollector$Status;", "", "(Ljava/lang/String;I)V", "NONE", "BUFFERING", "PLAY", "START", "PAUSE", "RESUME", "STOP", "ERROR", "SCREEN_ON", "SCREEN_OFF", "APP_FRONT", "APP_BACKGROUND", "exoplayer_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public enum Status {
        NONE,
        BUFFERING,
        PLAY,
        START,
        PAUSE,
        RESUME,
        STOP,
        ERROR,
        SCREEN_ON,
        SCREEN_OFF,
        APP_FRONT,
        APP_BACKGROUND
    }

    /* loaded from: classes3.dex */
    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public PlayTimeCollector createFromParcel(Parcel parcel) {
            cr3.f(parcel, "parcel");
            return new PlayTimeCollector(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public PlayTimeCollector[] newArray(int i) {
            return new PlayTimeCollector[i];
        }
    }

    /* loaded from: classes3.dex */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[Status.values().length];
            try {
                iArr[Status.PLAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Status.START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Status.PAUSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Status.RESUME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Status.STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Status.SCREEN_OFF.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Status.SCREEN_ON.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Status.APP_FRONT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Status.APP_BACKGROUND.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[Status.BUFFERING.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[Status.ERROR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[Status.NONE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            a = iArr;
            int[] iArr2 = new int[CollectPhase.values().length];
            try {
                iArr2[CollectPhase.FRONT_PLAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[CollectPhase.BACKGROUND_PLAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[CollectPhase.LOCK_PLAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[CollectPhase.PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[CollectPhase.BUFFERING.ordinal()] = 5;
            } catch (NoSuchFieldError unused17) {
            }
            b = iArr2;
        }
    }

    public PlayTimeCollector() {
        this.h = CollectPhase.BUFFERING;
        this.j = true;
        this.l = true;
    }

    public final void A() {
        p();
    }

    public final void B() {
    }

    public final void C(Status status) {
        cr3.f(status, "status");
        ProductionEnv.d("PlayTimeCollector", "onStatusChanged: " + status);
        switch (c.a[status.ordinal()]) {
            case 1:
                q();
                return;
            case 2:
                B();
                return;
            case 3:
                n();
                return;
            case 4:
                s();
                return;
            case 5:
                D();
                return;
            case 6:
                z();
                return;
            case 7:
                A();
                return;
            case 8:
                i();
                return;
            case 9:
                h();
                return;
            case 10:
                j();
                return;
            case 11:
            case 12:
                a();
                return;
            default:
                return;
        }
    }

    public final void D() {
        b();
        this.i = true;
    }

    public final void E() {
        CollectPhase collectPhase;
        CollectPhase collectPhase2 = this.h;
        ProductionEnv.d("PlayTimeCollector", "switchCollectPhase: old phase: " + collectPhase2);
        Context appContext = GlobalConfig.getAppContext();
        if (this.k) {
            collectPhase = CollectPhase.PAUSE;
        } else if (this.l) {
            collectPhase = CollectPhase.BUFFERING;
        } else if (!wv6.i(appContext)) {
            collectPhase = CollectPhase.LOCK_PLAY;
        } else if (ur5.d()) {
            collectPhase = CollectPhase.BACKGROUND_PLAY;
        } else {
            collectPhase = CollectPhase.FRONT_PLAY;
        }
        this.h = collectPhase;
        this.g = SystemClock.elapsedRealtime();
        CollectPhase collectPhase3 = this.h;
        ProductionEnv.d("PlayTimeCollector", "switchCollectPhase: new phase: " + collectPhase3);
    }

    public final void a() {
        p();
        this.g = 0L;
        this.l = false;
    }

    public final void b() {
        boolean z = this.j;
        if (z && !this.i && this.g != 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.g;
            int i = c.b[this.h.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                this.e += elapsedRealtime;
                            }
                        } else {
                            this.d += elapsedRealtime;
                        }
                    } else {
                        this.c += elapsedRealtime;
                    }
                } else {
                    this.b += elapsedRealtime;
                }
            } else {
                this.a += elapsedRealtime;
            }
            ProductionEnv.d("PlayTimeCollector", "collect phase(" + this.h + "): " + elapsedRealtime);
            return;
        }
        ProductionEnv.d("PlayTimeCollector", "collectPhaseTime: ignore collect isStarted: " + z + " isStopped:" + this.i + " phaseStartTime: " + this.g);
    }

    public final long c() {
        return this.b;
    }

    public final long d() {
        return this.e;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final long e() {
        return this.a;
    }

    public final long f() {
        return this.c;
    }

    public final void h() {
        p();
    }

    public final void i() {
        p();
    }

    public final void j() {
        this.l = true;
        this.k = false;
        p();
    }

    public final void n() {
        this.k = true;
        this.l = false;
        p();
    }

    public final void p() {
        b();
        E();
    }

    public final void q() {
        this.j = true;
        this.f = SystemClock.elapsedRealtime();
        E();
    }

    public final void s() {
        this.k = false;
        this.l = false;
        p();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        cr3.f(parcel, "parcel");
        parcel.writeLong(this.f);
        parcel.writeLong(this.g);
        parcel.writeByte(this.i ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.j ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.k ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.l ? (byte) 1 : (byte) 0);
        parcel.writeSerializable(this.h);
        parcel.writeLong(this.a);
        parcel.writeLong(this.b);
        parcel.writeLong(this.c);
        parcel.writeLong(this.d);
        parcel.writeLong(this.e);
    }

    public final void z() {
        p();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlayTimeCollector(Parcel parcel) {
        this();
        cr3.f(parcel, "parcel");
        this.f = parcel.readLong();
        this.g = parcel.readLong();
        this.i = parcel.readByte() != 0;
        this.j = parcel.readByte() != 0;
        this.k = parcel.readByte() != 0;
        this.l = parcel.readByte() != 0;
        Serializable readSerializable = parcel.readSerializable();
        cr3.d(readSerializable, "null cannot be cast to non-null type com.snaptube.exoplayer.log.PlayTimeCollector.CollectPhase");
        this.h = (CollectPhase) readSerializable;
        this.a = parcel.readLong();
        this.b = parcel.readLong();
        this.c = parcel.readLong();
        this.d = parcel.readLong();
        this.e = parcel.readLong();
    }
}
