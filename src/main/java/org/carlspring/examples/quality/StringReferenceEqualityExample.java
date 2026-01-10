package org.carlspring.examples.quality;

/**
 * Code Quality: Reference equality test on strings (== instead of equals)
 *
 * @author carlspring
 */
public class StringReferenceEqualityExample
{

    public boolean isAdmin(String role)
    {
        return role == "ADMIN";
    }

}
