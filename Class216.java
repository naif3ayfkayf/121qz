/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.net.MalformedURLException;
import java.net.URL;
import java.security.SecureRandom;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import manthe.Class1146;
import manthe.Class1250;
import manthe.Class896;
import manthe.Class938;
import manthe.Class958;

public class Class216 {
    private boolean field_0 = false;
    private SSLSocketFactory field_1;
    private HostnameVerifier field_2;
    private final Object field_3;
    private final Object field_4;
    private final Object field_5;
    private final Object field_6;
    private final Class1146 field_7 = Class938.field_6.M();

    public Class216() {
        this.field_3 = this.field_7.field_96.field_0.f(null);
        this.field_4 = this.field_7.field_96.field_1.f(null);
        this.field_5 = this.field_7.field_96.field_2.f(null);
        this.field_6 = this.field_7.field_96.field_3.f(null);
    }

    private URL method_0(String string) {
        try {
            return new URL(string);
        }
        catch (MalformedURLException malformedURLException) {
            throw new Error("Couldn't create constant for " + string, malformedURLException);
        }
    }

    public void d() {
        if (!this.field_0 && Class938.field_6.e().d() == Class958.field_1) {
            if (this.field_1 == null) {
                this.field_1 = HttpsURLConnection.getDefaultSSLSocketFactory();
                this.field_2 = HttpsURLConnection.getDefaultHostnameVerifier();
            }
            this.field_7.field_96.field_0.a(null, "https://sessionserver.thealtening.com/session/minecraft/");
            this.field_7.field_96.field_1.a(null, this.method_0("https://sessionserver.thealtening.com/session/minecraft/join"));
            this.field_7.field_96.field_2.a(null, this.method_0("https://sessionserver.thealtening.com/session/minecraft/hasJoined"));
            this.field_7.field_96.field_3.a(null, (Object)new String[]{".minecraft.net", ".mojang.com", ".thealtening.com"});
            this.method_1();
            this.method_2();
            this.field_0 = true;
        }
    }

    public void c() {
        if (this.field_0) {
            this.field_7.field_96.field_0.a(null, this.field_3);
            this.field_7.field_96.field_1.a(null, this.field_4);
            this.field_7.field_96.field_2.a(null, this.field_5);
            this.field_7.field_96.field_3.a(null, this.field_6);
            HttpsURLConnection.setDefaultSSLSocketFactory(this.field_1);
            HttpsURLConnection.setDefaultHostnameVerifier(this.field_2);
            this.field_1 = null;
            this.field_2 = null;
            this.field_0 = false;
        }
    }

    private void method_1() {
        TrustManager[] trustManagerArray = new TrustManager[]{new Class896(this)};
        try {
            SSLContext sSLContext = SSLContext.getInstance("SSL");
            sSLContext.init(null, trustManagerArray, new SecureRandom());
            HttpsURLConnection.setDefaultSSLSocketFactory(sSLContext.getSocketFactory());
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private void method_2() {
        HttpsURLConnection.setDefaultHostnameVerifier(new Class1250(this));
    }
}

