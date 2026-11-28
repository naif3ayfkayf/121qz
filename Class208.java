/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import manthe.Class1008;
import manthe.Class938;

public class Class208 {
    private final Gson field_0 = new GsonBuilder().excludeFieldsWithoutExposeAnnotation().create();
    HttpURLConnection field_1;

    public Class1008 a(String string) {
        try {
            URL uRL = new URL("http://api.thealtening.com/v2/license?key=" + string);
            this.field_1 = (HttpURLConnection)uRL.openConnection();
            this.field_1.setRequestMethod("GET");
            this.field_1.setUseCaches(false);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.field_1.getInputStream()));
            StringBuffer stringBuffer = new StringBuffer();
            while (true) {
                String string2;
                if ((string2 = bufferedReader.readLine()) == null) {
                    bufferedReader.close();
                    return (Class1008)this.field_0.fromJson(stringBuffer.toString(), Class1008.class);
                }
                stringBuffer.append(string2);
                stringBuffer.append('\r');
            }
        }
        catch (Exception exception) {
            Class938.a(exception);
            try {
                if (this.field_1.getResponseCode() == 403) {
                    return null;
                }
                System.out.println("Unhandled error code: " + this.field_1.getResponseCode());
            }
            catch (IOException iOException) {
                Class938.a(iOException);
            }
            return null;
        }
    }
}

