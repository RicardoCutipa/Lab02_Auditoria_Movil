package com.snaptube.extractor.pluginlib.youtube.potoken;

import com.snaptube.extractor.pluginlib.youtube.potoken.exception.PoTokenException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.av3;
import o.ca8;
import o.cr3;
import o.gl0;
import o.kc8;
import o.ou3;
import o.qv3;
import o.vu2;
import o.wq7;
import o.wu0;
import o.xa8;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public abstract class JavaScripUtilKt {
    public static final ou3 a(av3 av3Var) {
        cr3.f(av3Var, "<this>");
        if (av3Var.l()) {
            return av3Var.f();
        }
        return null;
    }

    public static final byte[] b(String str) {
        ByteString a = ByteString.Companion.a(wq7.F(wq7.F(wq7.F(str, '-', '+', false, 4, null), '_', '/', false, 4, null), '.', '=', false, 4, null));
        if (a != null) {
            return a.toByteArray();
        }
        throw new PoTokenException("Cannot base64 decode");
    }

    public static final String c(String str) {
        return e(b(str));
    }

    public static final String d(String str) {
        byte[] b = b(str);
        ArrayList arrayList = new ArrayList(b.length);
        for (byte b2 : b) {
            arrayList.add(Byte.valueOf((byte) (b2 + 97)));
        }
        return wq7.u(CollectionsKt___CollectionsKt.F0(arrayList));
    }

    public static final String e(byte[] bArr) {
        return "new Uint8Array([" + ArraysKt___ArraysKt.L(bArr, RequestTimeModel.DELIMITER, null, null, 0, null, new vu2() { // from class: com.snaptube.extractor.pluginlib.youtube.potoken.JavaScripUtilKt$newUint8Array$1
            @NotNull
            public final CharSequence invoke(byte b) {
                return xa8.f(xa8.b(b));
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).byteValue());
            }
        }, 30, null) + "])";
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ca A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String f(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.extractor.pluginlib.youtube.potoken.JavaScripUtilKt.f(java.lang.String):java.lang.String");
    }

    public static final Pair g(String str) {
        cr3.f(str, "rawIntegrityTokenData");
        ou3 f = new qv3().b(str).f();
        String k = f.r(0).k();
        cr3.e(k, "integrityTokenData.get(0).asString");
        return ca8.a(c(k), Long.valueOf(f.r(1).i()));
    }

    public static final String h(String str) {
        cr3.f(str, "identifier");
        byte[] bytes = str.getBytes(gl0.b);
        cr3.e(bytes, "this as java.lang.String).getBytes(charset)");
        return e(bytes);
    }

    public static final String i(String str) {
        cr3.f(str, "poToken");
        ByteString.a aVar = ByteString.Companion;
        List<String> C0 = StringsKt__StringsKt.C0(str, new String[]{RequestTimeModel.DELIMITER}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList(wu0.t(C0, 10));
        for (String str2 : C0) {
            arrayList.add(Byte.valueOf(kc8.a(str2)));
        }
        return wq7.G(wq7.G(ByteString.a.h(aVar, CollectionsKt___CollectionsKt.F0(arrayList), 0, 0, 3, null).base64(), "+", "-", false, 4, null), "/", "_", false, 4, null);
    }
}
