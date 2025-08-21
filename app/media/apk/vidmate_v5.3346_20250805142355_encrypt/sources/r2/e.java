package r2;

import android.annotation.TargetApi;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.os.Build;
import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: com.google.firebase:firebase-messaging@@20.1.6 */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicInteger f4273a = new AtomicInteger((int) SystemClock.elapsedRealtime());

    public static PendingIntent a(Context context, Intent intent) {
        return PendingIntent.getBroadcast(context, f4273a.incrementAndGet(), new Intent("com.google.firebase.MESSAGING_EVENT").setComponent(new ComponentName(context, "com.google.firebase.iid.FirebaseInstanceIdReceiver")).putExtra("wrapped_intent", intent), 1073741824);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(78:1|2|3|(1:5)|238|7|(3:9|10|(76:12|(70:14|(1:16)|17|(1:19)|20|(1:22)|23|(59:25|(1:209)|29|(1:31)|32|(1:34)(2:199|(1:204)(1:203))|35|(1:37)|38|(1:40)(5:187|(1:189)|190|(1:192)(1:198)|(1:194)(2:195|(1:197)))|41|(1:43)(5:166|(5:169|(1:182)(1:175)|(3:177|178|179)(1:181)|180|167)|183|184|(1:186))|44|(1:46)(1:165)|(1:48)|49|(41:161|162|(1:55)|56|(1:58)(1:152)|59|(1:61)|62|(33:64|(1:150)|(1:69)|70|(29:72|(1:148)|(1:77)|78|(25:80|(1:82)|(1:84)|85|(21:143|144|(1:89)|90|(3:133|134|(18:136|(1:138)|139|(1:94)|95|(4:97|98|99|(2:101|(12:103|(3:105|(1:108)|109)|110|(1:112)|113|(1:115)|116|(1:118)|119|(1:121)|122|123)(2:125|126))(2:127|128))|132|(0)|110|(0)|113|(0)|116|(0)|119|(0)|122|123)(2:140|141))|92|(0)|95|(0)|132|(0)|110|(0)|113|(0)|116|(0)|119|(0)|122|123)|87|(0)|90|(0)|92|(0)|95|(0)|132|(0)|110|(0)|113|(0)|116|(0)|119|(0)|122|123)|147|(0)|85|(0)|87|(0)|90|(0)|92|(0)|95|(0)|132|(0)|110|(0)|113|(0)|116|(0)|119|(0)|122|123)|149|(0)|78|(0)|147|(0)|85|(0)|87|(0)|90|(0)|92|(0)|95|(0)|132|(0)|110|(0)|113|(0)|116|(0)|119|(0)|122|123)|151|(0)|70|(0)|149|(0)|78|(0)|147|(0)|85|(0)|87|(0)|90|(0)|92|(0)|95|(0)|132|(0)|110|(0)|113|(0)|116|(0)|119|(0)|122|123)|51|(43:153|154|(1:156)(1:159)|157|(0)|56|(0)(0)|59|(0)|62|(0)|151|(0)|70|(0)|149|(0)|78|(0)|147|(0)|85|(0)|87|(0)|90|(0)|92|(0)|95|(0)|132|(0)|110|(0)|113|(0)|116|(0)|119|(0)|122|123)|53|(0)|56|(0)(0)|59|(0)|62|(0)|151|(0)|70|(0)|149|(0)|78|(0)|147|(0)|85|(0)|87|(0)|90|(0)|92|(0)|95|(0)|132|(0)|110|(0)|113|(0)|116|(0)|119|(0)|122|123)|210|(61:219|220|221|(1:218)|29|(0)|32|(0)(0)|35|(0)|38|(0)(0)|41|(0)(0)|44|(0)(0)|(0)|49|(0)|51|(0)|53|(0)|56|(0)(0)|59|(0)|62|(0)|151|(0)|70|(0)|149|(0)|78|(0)|147|(0)|85|(0)|87|(0)|90|(0)|92|(0)|95|(0)|132|(0)|110|(0)|113|(0)|116|(0)|119|(0)|122|123)|214|(1:216)|218|29|(0)|32|(0)(0)|35|(0)|38|(0)(0)|41|(0)(0)|44|(0)(0)|(0)|49|(0)|51|(0)|53|(0)|56|(0)(0)|59|(0)|62|(0)|151|(0)|70|(0)|149|(0)|78|(0)|147|(0)|85|(0)|87|(0)|90|(0)|92|(0)|95|(0)|132|(0)|110|(0)|113|(0)|116|(0)|119|(0)|122|123)|225|(72:227|(1:229)|17|(0)|20|(0)|23|(0)|210|(1:212)|219|220|221|(0)|218|29|(0)|32|(0)(0)|35|(0)|38|(0)(0)|41|(0)(0)|44|(0)(0)|(0)|49|(0)|51|(0)|53|(0)|56|(0)(0)|59|(0)|62|(0)|151|(0)|70|(0)|149|(0)|78|(0)|147|(0)|85|(0)|87|(0)|90|(0)|92|(0)|95|(0)|132|(0)|110|(0)|113|(0)|116|(0)|119|(0)|122|123)(1:233)|230|(1:232)|17|(0)|20|(0)|23|(0)|210|(0)|219|220|221|(0)|218|29|(0)|32|(0)(0)|35|(0)|38|(0)(0)|41|(0)(0)|44|(0)(0)|(0)|49|(0)|51|(0)|53|(0)|56|(0)(0)|59|(0)|62|(0)|151|(0)|70|(0)|149|(0)|78|(0)|147|(0)|85|(0)|87|(0)|90|(0)|92|(0)|95|(0)|132|(0)|110|(0)|113|(0)|116|(0)|119|(0)|122|123))|234|17|(0)|20|(0)|23|(0)|210|(0)|219|220|221|(0)|218|29|(0)|32|(0)(0)|35|(0)|38|(0)(0)|41|(0)(0)|44|(0)(0)|(0)|49|(0)|51|(0)|53|(0)|56|(0)(0)|59|(0)|62|(0)|151|(0)|70|(0)|149|(0)|78|(0)|147|(0)|85|(0)|87|(0)|90|(0)|92|(0)|95|(0)|132|(0)|110|(0)|113|(0)|116|(0)|119|(0)|122|123) */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0174, code lost:
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0175, code lost:
        r10 = java.lang.String.valueOf(r10);
        r12 = new java.lang.StringBuilder(r10.length() + 35);
        r12.append("Couldn't get own application info: ");
        r12.append(r10);
        android.util.Log.w("FirebaseMessaging", r12.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0016, code lost:
        if (r2 != null) goto L7;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x05ca  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x05e8  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x046d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0317 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0347 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x04bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0272  */
    /* JADX WARN: Type inference failed for: r14v41, types: [int] */
    /* JADX WARN: Type inference failed for: r14v83 */
    /* JADX WARN: Type inference failed for: r14v84 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static r2.d b(android.content.Context r14, s0.h r15) {
        /*
            Method dump skipped, instructions count: 1539
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.e.b(android.content.Context, s0.h):r2.d");
    }

    @TargetApi(26)
    public static boolean c(Resources resources, int i6) {
        if (Build.VERSION.SDK_INT != 26) {
            return true;
        }
        try {
            if (!(resources.getDrawable(i6, null) instanceof AdaptiveIconDrawable)) {
                return true;
            }
            return false;
        } catch (Resources.NotFoundException unused) {
            return false;
        }
    }
}
