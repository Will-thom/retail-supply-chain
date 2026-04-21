package com.retail.supplychain.sap_consumer;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class Application {

    private static final String SAP_MOCK_URL = "http://mock-sap-service:8085/sap";

    public static void main(String[] args) {

        System.out.println("SAP Consumer started!");

        while (true) {
            try {
                String requestXml = buildRequest();

                String response = callSapMock(requestXml);

                System.out.println("Response from SAP:");
                System.out.println(response);

                Thread.sleep(10000);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private static String buildRequest() {
        return "<Request><OrderId>123</OrderId></Request>";
    }

    private static String callSapMock(String xml) throws Exception {

        URL url = new URL(SAP_MOCK_URL);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();

        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/xml");
        conn.setDoOutput(true);

        OutputStream os = conn.getOutputStream();
        os.write(xml.getBytes("UTF-8"));
        os.close();

        BufferedReader reader = new BufferedReader(
                new InputStreamReader(conn.getInputStream())
        );

        String line;
        StringBuilder response = new StringBuilder();

        while ((line = reader.readLine()) != null) {
            response.append(line);
        }

        reader.close();

        return response.toString();
    }
}