package org.carlspring.examples.vulnerabilities;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/**
 * Vulnerability: Hardcoded secret + weak mode (AES/ECB).
 *
 * @author carlspring
 */
public class HardcodedKeyCryptoExample
{

    private static final String HARDCODED_KEY = "0123456789abcdef"; // 16 bytes

    public byte[] encrypt(String plaintext) throws Exception
    {
        SecretKeySpec key = new SecretKeySpec(HARDCODED_KEY.getBytes("UTF-8"), "AES");

        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, key);

        return cipher.doFinal(plaintext.getBytes("UTF-8"));
    }

}
