package com.beaglebuddy.ape;

import com.beaglebuddy.exception.ParseException;
/* loaded from: classes.dex */
public class APEHeader extends APEFooter {
    public APEHeader(byte[] bArr) throws ParseException {
        super(bArr, "header");
    }

    @Override // com.beaglebuddy.ape.APEFooter
    public String toString() {
        return toString("header");
    }
}
