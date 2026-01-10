package org.carlspring.examples.quality;

/**
 * Code Quality: Missing Override annotation
 *
 * @author carlspring
 */
public class MissingOverrideAnnotationExample
{

    static class Parent
    {

        public String name()
        {
            return "parent";
        }

    }

    static class Child extends Parent
    {

        // No @Override
        public String name()
        {
            return "child";
        }

    }

}
