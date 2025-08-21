package com.google.ads.interactivemedia.v3.impl.data;
/* loaded from: classes2.dex */
final class u extends ai {
    private Float volume;

    @Override // com.google.ads.interactivemedia.v3.impl.data.ai
    public final ah build() {
        String str;
        String str2 = "";
        if (this.volume == null) {
            str2 = "".concat(" volume");
        }
        if (!str2.isEmpty()) {
            if (str2.length() != 0) {
                str = "Missing required properties:".concat(str2);
            } else {
                str = new String("Missing required properties:");
            }
            throw new IllegalStateException(str);
        }
        return new t(this.volume.floatValue(), null);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.ai
    public final ai volume(float f) {
        this.volume = Float.valueOf(f);
        return this;
    }
}
