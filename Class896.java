/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;
import manthe.Class216;

class Class896
implements X509TrustManager {
    final Class216 field_0;

    Class896(Class216 class216) {
        this.field_0 = class216;
    }

    @Override
    public X509Certificate[] getAcceptedIssuers() {
        return null;
    }

    @Override
    public void checkClientTrusted(X509Certificate[] x509CertificateArray, String string) {
    }

    @Override
    public void checkServerTrusted(X509Certificate[] x509CertificateArray, String string) {
    }
}

