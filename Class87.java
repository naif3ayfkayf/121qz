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
import manthe.Class115;
import manthe.Class1151;
import manthe.Class938;

public class Class87 {
    private final Gson field_0 = new GsonBuilder().excludeFieldsWithoutExposeAnnotation().create();
    HttpURLConnection field_1;

    public Class115 a(String string) {
        try {
            String string2;
            URL uRL = new URL("http://api.thealtening.com/v2/generate?key=" + string);
            this.field_1 = (HttpURLConnection)uRL.openConnection();
            this.field_1.setRequestMethod("GET");
            this.field_1.setUseCaches(false);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.field_1.getInputStream()));
            StringBuffer stringBuffer = new StringBuffer();
            while ((string2 = bufferedReader.readLine()) != null) {
                stringBuffer.append(string2);
                stringBuffer.append('\r');
            }
            bufferedReader.close();
            Class1151 class1151 = (Class1151)this.field_0.fromJson(stringBuffer.toString(), Class1151.class);
            if (class1151.d() != null && !class1151.d().equals("")) {
                return new Class115(class1151.d());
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
        }
        return null;
    }
}

