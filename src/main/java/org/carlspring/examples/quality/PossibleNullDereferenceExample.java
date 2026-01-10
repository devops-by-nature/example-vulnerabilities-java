package org.carlspring.examples.quality;

/**
 * Code Quality: Dereferenced variable may be null
 *
 * @author carlspring
 */
public class PossibleNullDereferenceExample
{

    public int lengthOf(String s)
    {
        if (System.currentTimeMillis() % 2 == 0)
        {
            s = null;
        }

        return s.length(); // may be null
    }

}
