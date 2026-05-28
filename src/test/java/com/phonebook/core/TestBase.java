package com.phonebook.core;

import com.google.gson.Gson;
import com.phonebook.utils.PropertiesLoader;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import org.testng.asserts.SoftAssert;

public class TestBase {
    protected Gson gson = new Gson();
    protected OkHttpClient client = new OkHttpClient();
    protected SoftAssert softAssert = new SoftAssert();

    public static final MediaType JSON = MediaType.get("application/json; charset=utf8");

    public static final String baseUri = PropertiesLoader.loadProperty("url");
    public static final String loginPath = PropertiesLoader.loadProperty("log.in");
    public static final String contactPath = PropertiesLoader.loadProperty("contact.controller");

    public static final String email = PropertiesLoader.loadProperty("valid.email");
    public static final String password = PropertiesLoader.loadProperty("valid.password");

    public static final String token = PropertiesLoader.loadProperty("token");
    public static final String auth = PropertiesLoader.loadProperty("auth");

}


// eyJhbGciOiJIUzI1NiJ9.eyJyb2xlcyI6WyJST0xFX1VTRVIiXSwic3ViIjoibXlsaWJlcnR5MUBnbWFpbC5jb20iLCJpc3MiOiJSZWd1bGFpdCIsImV4cCI6MTc4MDQyMjEzNiwiaWF0IjoxNzc5ODIyMTM2fQ.psRI_ZH4DTe_G1EghhxfJZPCC6mxJg6LZAB5QvQr3bM