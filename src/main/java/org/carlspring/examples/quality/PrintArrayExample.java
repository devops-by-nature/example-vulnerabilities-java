package org.carlspring.examples.quality;

/**
 * Code Quality: Implicit conversion from array to string (prints [I@1a2b3c)
 */
public class PrintArrayExample
{

    public String render(int[] values)
    {
        // BAD: returns something like "[I@5e2de80c"
        String bad = "" + values;

        return bad;
    }

}
