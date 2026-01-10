package org.carlspring.examples.vulnerabilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 * Vulnerability: SQL Injection (string concatenation into SQL).
 *
 * @author carlspring
 */
public class SqlInjectionExample
{

    public String findUserByName(String userInput) throws Exception
    {
        String url = "jdbc:h2:mem:test";
        try (Connection c = DriverManager.getConnection(url);
             Statement st = c.createStatement())
        {
            String sql = "SELECT id FROM users WHERE username = '" + userInput + "'";
            ResultSet rs = st.executeQuery(sql);

            if (rs.next())
            {
                return rs.getString(1);
            }

            return null;
        }
    }

}
