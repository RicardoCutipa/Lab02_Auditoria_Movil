package io.intercom.android.sdk.models;

import o.nv3;
/* loaded from: classes5.dex */
public class Sheet {
    private final String body;

    /* loaded from: classes5.dex */
    public static final class Builder {
        nv3 sheet_request_body;
        String sheet_title;

        public Sheet build() {
            return new Sheet(this);
        }
    }

    public Sheet(Builder builder) {
        String av3Var;
        nv3 nv3Var = builder.sheet_request_body;
        if (nv3Var == null) {
            av3Var = "";
        } else {
            av3Var = nv3Var.toString();
        }
        this.body = av3Var;
    }

    public String getBody() {
        return this.body;
    }
}
