package org.carlspring.examples.quality;

import java.util.Arrays;

/**
 * Code Quality: Equals or hashCode on arrays
 *
 * @author carlspring
 */
public class EqualsOnArrayExample
{

    private final byte[] bytes;

    public EqualsOnArrayExample(byte[] bytes)
    {
        this.bytes = bytes;
    }

    @Override
    public boolean equals(Object o)
    {
        if (!(o instanceof EqualsOnArrayExample))
        {
            return false;
        }

        EqualsOnArrayExample other = (EqualsOnArrayExample) o;

        // BAD: compares references not contents
        return this.bytes.equals(other.bytes);
    }

    @Override
    public int hashCode()
    {
        // BAD: hashCode of array identity not contents
        return bytes.hashCode();
    }

    public int correctHashCodeForContrastOnly()
    {
        return Arrays.hashCode(bytes);
    }

}
