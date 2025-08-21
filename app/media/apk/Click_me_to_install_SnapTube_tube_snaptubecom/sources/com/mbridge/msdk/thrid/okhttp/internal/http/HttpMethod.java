package com.mbridge.msdk.thrid.okhttp.internal.http;

import com.google.firebase.perf.FirebasePerformance;
/* loaded from: classes3.dex */
public final class HttpMethod {
    private HttpMethod() {
    }

    public static boolean invalidatesCache(String str) {
        if (!str.equals(FirebasePerformance.HttpMethod.POST) && !str.equals(FirebasePerformance.HttpMethod.PATCH) && !str.equals(FirebasePerformance.HttpMethod.PUT) && !str.equals(FirebasePerformance.HttpMethod.DELETE) && !str.equals("MOVE")) {
            return false;
        }
        return true;
    }

    public static boolean permitsRequestBody(String str) {
        if (!str.equals(FirebasePerformance.HttpMethod.GET) && !str.equals(FirebasePerformance.HttpMethod.HEAD)) {
            return true;
        }
        return false;
    }

    public static boolean redirectsToGet(String str) {
        return !str.equals("PROPFIND");
    }

    public static boolean redirectsWithBody(String str) {
        return str.equals("PROPFIND");
    }

    public static boolean requiresRequestBody(String str) {
        if (!str.equals(FirebasePerformance.HttpMethod.POST) && !str.equals(FirebasePerformance.HttpMethod.PUT) && !str.equals(FirebasePerformance.HttpMethod.PATCH) && !str.equals("PROPPATCH") && !str.equals("REPORT")) {
            return false;
        }
        return true;
    }
}
