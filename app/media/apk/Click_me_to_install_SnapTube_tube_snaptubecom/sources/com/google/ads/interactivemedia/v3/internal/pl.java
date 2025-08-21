package com.google.ads.interactivemedia.v3.internal;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.EOFException;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
/* loaded from: classes2.dex */
public final class pl implements pt {
    private final int b;

    public pl() {
        this(0);
    }

    private static boolean b(fq fqVar) {
        if (!(fqVar instanceof iw) && !(fqVar instanceof hg)) {
            return false;
        }
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.pt
    public final pu a(fq fqVar, Uri uri, bs bsVar, List<bs> list, fa faVar, ve veVar, fr frVar) throws InterruptedException, IOException {
        fq qhVar;
        pu a;
        if (fqVar != null) {
            if (b(fqVar)) {
                return a(fqVar);
            }
            if (fqVar instanceof qh) {
                a = a(new qh(bsVar.x, veVar));
            } else if (fqVar instanceof hy) {
                a = a(new hy());
            } else if (fqVar instanceof hw) {
                a = a(new hw());
            } else {
                a = fqVar instanceof gp ? a(new gp()) : null;
            }
            if (a == null) {
                String simpleName = fqVar.getClass().getSimpleName();
                throw new IllegalArgumentException(simpleName.length() != 0 ? "Unexpected previousExtractor type: ".concat(simpleName) : new String("Unexpected previousExtractor type: "));
            }
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            lastPathSegment = "";
        }
        if (!MimeTypes.TEXT_VTT.equals(bsVar.h) && !lastPathSegment.endsWith(".webvtt") && !lastPathSegment.endsWith(".vtt")) {
            if (lastPathSegment.endsWith(".aac")) {
                qhVar = new hy();
            } else if (!lastPathSegment.endsWith(".ac3") && !lastPathSegment.endsWith(".ec3")) {
                if (lastPathSegment.endsWith(".mp3")) {
                    qhVar = new gp(0, 0L);
                } else if (!lastPathSegment.endsWith(".mp4") && !lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) && !lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) && !lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
                    qhVar = a(this.b, bsVar, list, veVar);
                } else {
                    qhVar = new hg(0, veVar, null, faVar, list != null ? list : Collections.emptyList());
                }
            } else {
                qhVar = new hw();
            }
        } else {
            qhVar = new qh(bsVar.x, veVar);
        }
        frVar.a();
        if (a(qhVar, frVar)) {
            return a(qhVar);
        }
        if (!(qhVar instanceof qh)) {
            qh qhVar2 = new qh(bsVar.x, veVar);
            if (a(qhVar2, frVar)) {
                return a(qhVar2);
            }
        }
        if (!(qhVar instanceof hy)) {
            hy hyVar = new hy();
            if (a(hyVar, frVar)) {
                return a(hyVar);
            }
        }
        if (!(qhVar instanceof hw)) {
            hw hwVar = new hw();
            if (a(hwVar, frVar)) {
                return a(hwVar);
            }
        }
        if (!(qhVar instanceof gp)) {
            gp gpVar = new gp(0, 0L);
            if (a(gpVar, frVar)) {
                return a(gpVar);
            }
        }
        if (!(qhVar instanceof hg)) {
            hg hgVar = new hg(0, veVar, null, faVar, list != null ? list : Collections.emptyList());
            if (a(hgVar, frVar)) {
                return a(hgVar);
            }
        }
        if (!(qhVar instanceof iw)) {
            iw a2 = a(this.b, bsVar, list, veVar);
            if (a(a2, frVar)) {
                return a(a2);
            }
        }
        return a(qhVar);
    }

    private pl(int i) {
        this.b = 0;
    }

    private static iw a(int i, bs bsVar, List<bs> list, ve veVar) {
        int i2 = i | 16;
        if (list != null) {
            i2 = i | 48;
        } else {
            list = Collections.singletonList(bs.a(null, MimeTypes.APPLICATION_CEA608, 0, null));
        }
        String str = bsVar.e;
        if (!TextUtils.isEmpty(str)) {
            if (!MimeTypes.AUDIO_AAC.equals(un.e(str))) {
                i2 |= 2;
            }
            if (!MimeTypes.VIDEO_H264.equals(un.d(str))) {
                i2 |= 4;
            }
        }
        return new iw(2, veVar, new jc(i2, list));
    }

    private static pu a(fq fqVar) {
        return new pu(fqVar, (fqVar instanceof hy) || (fqVar instanceof hw) || (fqVar instanceof gp), b(fqVar));
    }

    private static boolean a(fq fqVar, fr frVar) throws InterruptedException, IOException {
        try {
            boolean a = fqVar.a(frVar);
            frVar.a();
            return a;
        } catch (EOFException unused) {
            frVar.a();
            return false;
        } catch (Throwable th) {
            frVar.a();
            throw th;
        }
    }
}
