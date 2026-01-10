package org.carlspring.examples.vulnerabilities;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import java.net.URL;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;

/**
 * Vulnerability: TLS disabled (trust-all certs + accept-all hostnames).
 *
 * @author carlspring
 */
public class InsecureTlsExample
{

    public String fetch(String httpsUrl) throws Exception
    {
        TrustManager[] trustAll = new TrustManager[] {
                new X509TrustManager()
                {
                    @Override
                    public void checkClientTrusted(X509Certificate[] chain, String authType)
                    {
                    }

                    @Override
                    public void checkServerTrusted(X509Certificate[] chain, String authType)
                    {
                    }

                    @Override
                    public X509Certificate[] getAcceptedIssuers()
                    {
                        return new X509Certificate[0];
                    }
                }
        };

        SSLContext sc = SSLContext.getInstance("TLS");
        sc.init(null, trustAll, new SecureRandom());

        HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());

        HostnameVerifier allowAllHosts = (hostname, session) -> true;
        HttpsURLConnection.setDefaultHostnameVerifier(allowAllHosts);

        URL url = new URL(httpsUrl);
        HttpsURLConnection con = (HttpsURLConnection) url.openConnection();
        con.setRequestMethod("GET");

        return new String(con.getInputStream().readAllBytes(), "UTF-8");
    }

}
