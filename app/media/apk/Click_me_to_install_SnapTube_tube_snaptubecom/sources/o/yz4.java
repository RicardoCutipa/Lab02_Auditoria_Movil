package o;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.sdk.component.NP.EW.Jjt;
import com.bytedance.sdk.component.NP.EW.Mw;
import com.bytedance.sdk.component.NP.EW.NP;
import com.bytedance.sdk.component.NP.EW.YB;
import com.bytedance.sdk.component.NP.EW.dms;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.SocketTimeoutException;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public class yz4 implements wi9 {
    public File c;
    public File d;
    public long e;
    public RandomAccessFile i;
    public final com.bykv.vk.openvk.EW.EW.EW.lc.lc j;
    public volatile long a = -2147483648L;
    public final Object b = new Object();
    public volatile long f = -1;
    public volatile boolean g = false;
    public volatile boolean h = false;

    public yz4(Context context, com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar) {
        this.e = 0L;
        this.i = null;
        this.j = lcVar;
        try {
            this.c = b05.c(lcVar.NP(), lcVar.Wd());
            this.d = b05.d(lcVar.NP(), lcVar.Wd());
            if (h()) {
                this.i = new RandomAccessFile(this.d, CampaignEx.JSON_KEY_AD_R);
            } else {
                this.i = new RandomAccessFile(this.c, "rw");
            }
            if (!h()) {
                this.e = this.c.length();
                c();
            }
        } catch (Throwable unused) {
            lcVar.dms();
        }
    }

    @Override // o.wi9
    public void NP() {
        try {
            if (!this.g) {
                this.i.close();
            }
            File file = this.c;
            if (file != null) {
                file.setLastModified(System.currentTimeMillis());
            }
            File file2 = this.d;
            if (file2 != null) {
                file2.setLastModified(System.currentTimeMillis());
            }
        } catch (Throwable unused) {
        }
        this.g = true;
    }

    @Override // o.wi9
    public int a(long j, byte[] bArr, int i, int i2) {
        try {
            if (j == this.a) {
                return -1;
            }
            int i3 = 0;
            int i4 = 0;
            while (!this.g) {
                synchronized (this.b) {
                    if (j < m()) {
                        this.i.seek(j);
                        i4 = this.i.read(bArr, i, i2);
                    } else {
                        i3 += 33;
                        this.b.wait(33L);
                    }
                }
                if (i4 > 0) {
                    return i4;
                }
                if (i3 >= 20000) {
                    throw new SocketTimeoutException();
                }
            }
            return -1;
        } catch (Throwable th) {
            if (th instanceof IOException) {
                throw th;
            }
            throw new IOException();
        }
    }

    public void c() {
        YB.EW ew;
        if (bj9.g() != null) {
            ew = bj9.g().NP();
        } else {
            ew = new YB.EW("v_cache");
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ew.EW(this.j.Mw(), timeUnit).NP(this.j.PS(), timeUnit).lc(this.j.UtC(), timeUnit);
        YB EW = ew.EW();
        this.j.Wd();
        dms.EW ew2 = new dms.EW();
        EW.EW(ew2.EW("RANGE", "bytes=" + this.e + "-").NP(this.j.dms()).EW().EW("videoLoadWhenPlaying").EW(9).NP()).EW(new a());
    }

    public final boolean h() {
        return this.d.exists();
    }

    public final void j() {
        synchronized (this.b) {
            if (h()) {
                this.j.dms();
                this.j.Wd();
            } else if (this.c.renameTo(this.d)) {
                RandomAccessFile randomAccessFile = this.i;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.i = new RandomAccessFile(this.d, "rw");
                this.j.Wd();
                this.j.dms();
            } else {
                throw new IOException("Error renaming file " + this.c + " to " + this.d + " for completion!");
            }
        }
    }

    @Override // o.wi9
    public long lc() {
        if (h()) {
            this.a = this.d.length();
        } else {
            synchronized (this.b) {
                int i = 0;
                do {
                    try {
                        if (this.a == -2147483648L) {
                            i += 15;
                            try {
                                this.b.wait(5L);
                            } catch (InterruptedException unused) {
                                throw new IOException("total length InterruptException");
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } while (i <= 20000);
                return -1L;
            }
        }
        return this.a;
    }

    public final long m() {
        if (h()) {
            return this.d.length();
        }
        return this.c.length();
    }

    /* loaded from: classes.dex */
    public class a implements com.bytedance.sdk.component.NP.EW.lc {
        public a() {
        }

        @Override // com.bytedance.sdk.component.NP.EW.lc
        public void EW(NP np, IOException iOException) {
            yz4.this.h = false;
            yz4.this.a = -1L;
        }

        @Override // com.bytedance.sdk.component.NP.EW.lc
        public void EW(NP np, Jjt jjt) {
            Mw mw;
            InputStream inputStream;
            boolean z;
            boolean z2;
            int i;
            if (jjt == null) {
                yz4.this.h = false;
                yz4 yz4Var = yz4.this;
                yz4Var.a = yz4Var.f;
                return;
            }
            InputStream inputStream2 = null;
            try {
                yz4.this.h = jjt.Zd();
                if (!yz4.this.h) {
                    yz4.this.h = false;
                    yz4 yz4Var2 = yz4.this;
                    yz4Var2.a = yz4Var2.f;
                    mw = null;
                } else {
                    mw = jjt.bTk();
                    try {
                        if (yz4.this.h && mw != null) {
                            yz4.this.a = mw.EW() + yz4.this.e;
                            inputStream2 = mw.lc();
                        }
                        inputStream = inputStream2;
                        if (inputStream == null) {
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Throwable unused) {
                                    return;
                                }
                            }
                            if (z2) {
                                if (i == 0) {
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        try {
                            byte[] bArr = new byte[FragmentTransaction.TRANSIT_EXIT_MASK];
                            long j = yz4.this.e;
                            long j2 = 0;
                            loop0: while (true) {
                                int i2 = 0;
                                do {
                                    int read = inputStream.read(bArr, i2, 8192 - i2);
                                    if (read == -1) {
                                        break loop0;
                                    }
                                    i2 += read;
                                    j2 += read;
                                    if (j2 % PlaybackStateCompat.ACTION_PLAY_FROM_URI != 0 && j2 != yz4.this.a - yz4.this.e) {
                                        z = false;
                                        long unused2 = yz4.this.a;
                                        long unused3 = yz4.this.e;
                                        yz4.this.j.Wd();
                                        yz4.this.j.dms();
                                    }
                                    z = true;
                                    long unused22 = yz4.this.a;
                                    long unused32 = yz4.this.e;
                                    yz4.this.j.Wd();
                                    yz4.this.j.dms();
                                } while (!z);
                                synchronized (yz4.this.b) {
                                    b05.b(yz4.this.i, bArr, Long.valueOf(j).intValue(), i2, yz4.this.j.Wd());
                                }
                                j += i2;
                            }
                            long unused4 = yz4.this.e;
                            long unused5 = yz4.this.a;
                            long unused6 = yz4.this.a;
                            long unused7 = yz4.this.e;
                            yz4.this.j.dms();
                            inputStream2 = inputStream;
                        } catch (Throwable unused8) {
                            try {
                                yz4.this.h = false;
                                yz4 yz4Var3 = yz4.this;
                                yz4Var3.a = yz4Var3.f;
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Throwable unused9) {
                                        return;
                                    }
                                }
                                if (mw != null) {
                                    mw.close();
                                }
                                jjt.close();
                                if (yz4.this.h && yz4.this.c.length() == yz4.this.a) {
                                    yz4.this.j();
                                    return;
                                }
                                return;
                            } finally {
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Throwable unused10) {
                                    }
                                }
                                if (mw != null) {
                                    mw.close();
                                }
                                jjt.close();
                                if (yz4.this.h && yz4.this.c.length() == yz4.this.a) {
                                    yz4.this.j();
                                }
                            }
                        }
                    } catch (Throwable unused11) {
                        inputStream = null;
                    }
                }
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                    } catch (Throwable unused12) {
                        return;
                    }
                }
                if (mw != null) {
                    mw.close();
                }
                jjt.close();
                if (yz4.this.h && yz4.this.c.length() == yz4.this.a) {
                    yz4.this.j();
                }
            } catch (Throwable unused13) {
                mw = null;
                inputStream = null;
            }
        }
    }
}
