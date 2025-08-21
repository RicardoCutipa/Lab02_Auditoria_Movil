package com.google.firebase.crashlytics.internal.common;

import android.os.Process;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes.dex */
class CLSUUID {

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicLong f501a = new AtomicLong(0);

    /* renamed from: b  reason: collision with root package name */
    public static String f502b;

    public CLSUUID(IdManager idManager) {
        long time = new Date().getTime();
        ByteBuffer allocate = ByteBuffer.allocate(4);
        allocate.putInt((int) (time / 1000));
        allocate.order(ByteOrder.BIG_ENDIAN);
        allocate.position(0);
        byte[] array = allocate.array();
        byte[] a6 = a(time % 1000);
        byte[] a7 = a(f501a.incrementAndGet());
        byte[] a8 = a(Integer.valueOf(Process.myPid()).shortValue());
        byte[] bArr = {array[0], array[1], array[2], array[3], a6[0], a6[1], a7[0], a7[1], a8[0], a8[1]};
        String sha1 = CommonUtils.sha1(idManager.getCrashlyticsInstallId());
        String hexify = CommonUtils.hexify(bArr);
        Locale locale = Locale.US;
        f502b = String.format(locale, "%s-%s-%s-%s", hexify.substring(0, 12), hexify.substring(12, 16), hexify.subSequence(16, 20), sha1.substring(0, 12)).toUpperCase(locale);
    }

    public static byte[] a(long j6) {
        ByteBuffer allocate = ByteBuffer.allocate(2);
        allocate.putShort((short) j6);
        allocate.order(ByteOrder.BIG_ENDIAN);
        allocate.position(0);
        return allocate.array();
    }

    public String toString() {
        return f502b;
    }
}
