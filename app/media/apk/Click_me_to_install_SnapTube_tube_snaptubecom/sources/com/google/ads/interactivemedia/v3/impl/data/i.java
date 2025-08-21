package com.google.ads.interactivemedia.v3.impl.data;
/* loaded from: classes2.dex */
final class i extends w {
    private Integer height;
    private Integer left;
    private Integer top;
    private Integer width;

    @Override // com.google.ads.interactivemedia.v3.impl.data.w
    public final v build() {
        String str;
        String str2 = "";
        if (this.left == null) {
            str2 = "".concat(" left");
        }
        if (this.top == null) {
            str2 = String.valueOf(str2).concat(" top");
        }
        if (this.height == null) {
            str2 = String.valueOf(str2).concat(" height");
        }
        if (this.width == null) {
            str2 = String.valueOf(str2).concat(" width");
        }
        if (!str2.isEmpty()) {
            if (str2.length() != 0) {
                str = "Missing required properties:".concat(str2);
            } else {
                str = new String("Missing required properties:");
            }
            throw new IllegalStateException(str);
        }
        return new h(this.left.intValue(), this.top.intValue(), this.height.intValue(), this.width.intValue(), null);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.w
    public final w height(int i) {
        this.height = Integer.valueOf(i);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.w
    public final w left(int i) {
        this.left = Integer.valueOf(i);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.w
    public final w top(int i) {
        this.top = Integer.valueOf(i);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.w
    public final w width(int i) {
        this.width = Integer.valueOf(i);
        return this;
    }
}
