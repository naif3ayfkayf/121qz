/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Scanner;
import javax.net.ssl.HttpsURLConnection;
import manthe.Class173;
import manthe.Class938;
import manthe.Class946;

public class Class70 {
    private final Gson field_0 = new GsonBuilder().excludeFieldsWithoutExposeAnnotation().create();
    HttpsURLConnection field_1;

    public <T extends Class173> T a(String string, Class946 class946, Class<T> clazz) {
        try {
            URL uRL = new URL("https://authserver." + Class938.field_6.e().d().a() + ".com/" + string);
            String string2 = this.field_0.toJson((Object)class946);
            this.field_1 = (HttpsURLConnection)uRL.openConnection();
            this.field_1.setRequestMethod("POST");
            this.field_1.setRequestProperty("Content-Type", "application/json");
            this.field_1.setRequestProperty("Content-Length", "" + string2.getBytes().length);
            this.field_1.setRequestProperty("Content-Language", "en-US");
            this.field_1.setUseCaches(false);
            this.field_1.setDoInput(true);
            this.field_1.setDoOutput(true);
            DataOutputStream dataOutputStream = new DataOutputStream(this.field_1.getOutputStream());
            dataOutputStream.writeBytes(string2);
            dataOutputStream.flush();
            dataOutputStream.close();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.field_1.getInputStream()));
            StringBuffer stringBuffer = new StringBuffer();
            while (true) {
                String string3;
                if ((string3 = bufferedReader.readLine()) == null) {
                    bufferedReader.close();
                    return (T)((Class173)this.field_0.fromJson(stringBuffer.toString(), clazz));
                }
                stringBuffer.append(string3);
                stringBuffer.append('\r');
            }
        }
        catch (Exception exception) {
            try {
                if (this.field_1.getResponseCode() == 403) {
                    Scanner scanner = new Scanner(this.field_1.getErrorStream());
                    return (T)((Class173)this.field_0.fromJson(scanner.nextLine(), clazz));
                }
                System.out.println("Unhandled error code: " + this.field_1.getResponseCode());
            }
            catch (IOException iOException) {
                Class938.a(iOException);
            }
            Class938.a(exception);
            return null;
        }
    }
}

