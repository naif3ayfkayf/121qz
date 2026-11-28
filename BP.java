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
import manthe.dw_0;
import manthe.on;
import manthe.p2;

public class BP {
    private final Gson a = new GsonBuilder().excludeFieldsWithoutExposeAnnotation().create();
    HttpsURLConnection b;

    public <T extends dw_0> T a(String string, p2 p22, Class<T> clazz) {
        try {
            URL uRL = new URL("https://authserver." + on.p.e().d().a() + ".com/" + string);
            String string2 = this.a.toJson((Object)p22);
            this.b = (HttpsURLConnection)uRL.openConnection();
            this.b.setRequestMethod("POST");
            this.b.setRequestProperty("Content-Type", "application/json");
            this.b.setRequestProperty("Content-Length", "" + string2.getBytes().length);
            this.b.setRequestProperty("Content-Language", "en-US");
            this.b.setUseCaches(false);
            this.b.setDoInput(true);
            this.b.setDoOutput(true);
            DataOutputStream dataOutputStream = new DataOutputStream(this.b.getOutputStream());
            dataOutputStream.writeBytes(string2);
            dataOutputStream.flush();
            dataOutputStream.close();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.b.getInputStream()));
            StringBuffer stringBuffer = new StringBuffer();
            while (true) {
                String string3;
                if ((string3 = bufferedReader.readLine()) == null) {
                    bufferedReader.close();
                    return (T)((dw_0)this.a.fromJson(stringBuffer.toString(), clazz));
                }
                stringBuffer.append(string3);
                stringBuffer.append('\r');
            }
        }
        catch (Exception exception) {
            try {
                if (this.b.getResponseCode() == 403) {
                    Scanner scanner = new Scanner(this.b.getErrorStream());
                    return (T)((dw_0)this.a.fromJson(scanner.nextLine(), clazz));
                }
                System.out.println("Unhandled error code: " + this.b.getResponseCode());
            }
            catch (IOException iOException) {
                on.a(iOException);
            }
            on.a(exception);
            return null;
        }
    }
}

