/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javacrudmysql;

import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.extensions.java6.auth.oauth2.AuthorizationCodeInstalledApp;
import com.google.api.client.extensions.jetty.auth.oauth2.LocalServerReceiver;
import com.google.api.client.googleapis.auth.oauth2.GoogleAuthorizationCodeFlow;
import com.google.api.client.googleapis.auth.oauth2.GoogleClientSecrets;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpRequestFactory;
import com.google.api.client.http.HttpResponse;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.JsonParser;
import com.google.api.client.json.jackson2.JacksonFactory;
import com.google.api.client.util.store.FileDataStoreFactory;

import javax.swing.*;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class GoogleLogin {
    
private static final String CLIENT_SECRET_JSON = "client_secret_726548781424-3jnetdcdbef2qjf9e2248tvusi3qr37u.apps.googleusercontent.com.json";
private static final JsonFactory JSON_FACTORY = JacksonFactory.getDefaultInstance();
private static final List<String> SCOPES = Arrays.asList("openid", "profile", "email");

public static Credential authorize() throws IOException, GeneralSecurityException {
    InputStreamReader in = new InputStreamReader(new FileInputStream(new java.io.File(CLIENT_SECRET_JSON)));
    GoogleClientSecrets clientSecrets = GoogleClientSecrets.load(JSON_FACTORY, in);

    GoogleAuthorizationCodeFlow flow = new GoogleAuthorizationCodeFlow.Builder(
            GoogleNetHttpTransport.newTrustedTransport(), JSON_FACTORY, clientSecrets, SCOPES)
            .setDataStoreFactory(new FileDataStoreFactory(new java.io.File("tokens")))
            .setAccessType("offline")
            .build();

    return new AuthorizationCodeInstalledApp(flow, new LocalServerReceiver()).authorize("user");
}

public static String getUserName(Credential credential) throws IOException {
    HttpRequestFactory requestFactory = new NetHttpTransport().createRequestFactory(credential);
    GenericUrl url = new GenericUrl("https://openidconnect.googleapis.com/v1/userinfo");
    HttpRequest request = requestFactory.buildGetRequest(url);
    HttpResponse response = request.execute();

    JsonParser parser = JSON_FACTORY.createJsonParser(response.getContent());
    Map<String, Object> userInfo = parser.parse(Map.class);

    return (String) userInfo.get("name");
}

public static String login() {
    try {
        Credential credential = authorize();
        String namaUser = getUserName(credential);
        JOptionPane.showMessageDialog(null, "Login berhasil! Selamat datang, " + namaUser);

        return namaUser; 

    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Login gagal: " + e.getMessage());
        e.printStackTrace();
        return null; 
    }
}

public static void main(String[] args) {
    login();
}
}