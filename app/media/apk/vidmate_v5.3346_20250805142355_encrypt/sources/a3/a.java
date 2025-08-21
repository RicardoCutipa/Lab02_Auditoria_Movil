package a3;

import com.tencent.shadow.core.manager.installplugin.encrypt.IDecryptor;
/* compiled from: XorDecryptor.kt */
/* loaded from: classes.dex */
public final class a implements IDecryptor {
    /* JADX WARN: Removed duplicated region for block: B:40:0x0115 A[Catch: IOException -> 0x0119, TRY_LEAVE, TryCatch #0 {IOException -> 0x0119, blocks: (B:38:0x010d, B:40:0x0115), top: B:45:0x010d }] */
    @Override // com.tencent.shadow.core.manager.installplugin.encrypt.IDecryptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void decrypt(com.tencent.shadow.core.manager.installplugin.PluginConfig r16, java.io.File r17, java.io.File r18, java.io.File r19, java.io.File r20) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a3.a.decrypt(com.tencent.shadow.core.manager.installplugin.PluginConfig, java.io.File, java.io.File, java.io.File, java.io.File):void");
    }

    @Override // com.tencent.shadow.core.manager.installplugin.encrypt.IDecryptor
    public final String getEncryptType() {
        return "xor";
    }
}
