package org.carlspring.examples.vulnerabilities;

/**
 * Vulnerability: Command Injection (user input concatenated into shell command).
 *
 * @author carlspring
 */
public class CommandInjectionExample
{

    public Process ping(String host) throws Exception
    {
        String cmd = "sh -c \"ping -c 1 " + host + "\"";
        return Runtime.getRuntime().exec(cmd);
    }

}
