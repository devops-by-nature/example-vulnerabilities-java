package org.carlspring.examples.vulnerabilities;

import java.security.MessageDigest;

/**
 * Vulnerability: Weak Hash Function (MD5).
 *
 * @author carlspring
 */
public class WeakHashExample
{

    public byte[] md5(byte[] input) throws Exception
    {
        MessageDigest md = MessageDigest.getInstance("MD5");
        return md.digest(input);
    }

}
