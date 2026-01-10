package org.carlspring.examples.vulnerabilities;

import java.util.Random;

/**
 * @author carlspring
 */
public class InsecureRandomExample
{
    
    public String sessionToken()
    {
        Random r = new Random();
        return Long.toHexString(r.nextLong());
    }
    
}
