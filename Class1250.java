/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import manthe.Class216;

class Class1250
implements HostnameVerifier {
    final Class216 field_0;

    Class1250(Class216 class216) {
        this.field_0 = class216;
    }

    @Override
    public boolean verify(String string, SSLSession sSLSession) {
        return string.equals("authserver.thealtening.com") || string.equals("sessionserver.thealtening.com");
    }
}

