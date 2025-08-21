package com.snaptube.premium.whatsapp;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import o.cr3;
import o.vu2;
import org.jetbrains.annotations.NotNull;
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class WhatsAppStatusHelper$appendWhatsAppMultiAccountPaths$4 extends FunctionReferenceImpl implements vu2 {
    public static final WhatsAppStatusHelper$appendWhatsAppMultiAccountPaths$4 INSTANCE = new WhatsAppStatusHelper$appendWhatsAppMultiAccountPaths$4();

    public WhatsAppStatusHelper$appendWhatsAppMultiAccountPaths$4() {
        super(1, File.class, "isDirectory", "isDirectory()Z", 0);
    }

    @Override // o.vu2
    @NotNull
    public final Boolean invoke(@NotNull File file) {
        cr3.f(file, "p0");
        return Boolean.valueOf(file.isDirectory());
    }
}
