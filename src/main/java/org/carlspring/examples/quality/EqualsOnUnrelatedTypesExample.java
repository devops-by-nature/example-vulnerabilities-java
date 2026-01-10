package org.carlspring.examples.quality;

/**
 * Code Quality: Equals on unrelated (incomparable) types
 *
 * @author carlspring
 */
public class EqualsOnUnrelatedTypesExample
{

    public boolean equalsWeird(Object x)
    {
        // Always false at runtime for most objects because String and Integer are unrelated
        return "123".equals(123);
    }

}
