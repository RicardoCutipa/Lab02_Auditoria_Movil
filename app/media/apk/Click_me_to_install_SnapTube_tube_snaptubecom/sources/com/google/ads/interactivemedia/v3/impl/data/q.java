package com.google.ads.interactivemedia.v3.impl.data;
/* loaded from: classes2.dex */
final class q extends ae {
    private Boolean attached;
    private v bounds;
    private Boolean hidden;
    private String type;

    @Override // com.google.ads.interactivemedia.v3.impl.data.ae
    public final ae attached(boolean z) {
        this.attached = Boolean.valueOf(z);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.ae
    public final ae bounds(v vVar) {
        if (vVar != null) {
            this.bounds = vVar;
            return this;
        }
        throw new NullPointerException("Null bounds");
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.ae
    public final ad build() {
        String str;
        String str2 = "";
        if (this.attached == null) {
            str2 = "".concat(" attached");
        }
        if (this.bounds == null) {
            str2 = String.valueOf(str2).concat(" bounds");
        }
        if (this.hidden == null) {
            str2 = String.valueOf(str2).concat(" hidden");
        }
        if (this.type == null) {
            str2 = String.valueOf(str2).concat(" type");
        }
        if (!str2.isEmpty()) {
            if (str2.length() != 0) {
                str = "Missing required properties:".concat(str2);
            } else {
                str = new String("Missing required properties:");
            }
            throw new IllegalStateException(str);
        }
        return new p(this.attached.booleanValue(), this.bounds, this.hidden.booleanValue(), this.type, null);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.ae
    public final ae hidden(boolean z) {
        this.hidden = Boolean.valueOf(z);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.ae
    public final ae type(String str) {
        if (str != null) {
            this.type = str;
            return this;
        }
        throw new NullPointerException("Null type");
    }
}
