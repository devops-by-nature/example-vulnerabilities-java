package org.carlspring.examples.quality;

/**
 * Code Quality: Double-checked locking is not thread-safe
 *
 * @author carlspring
 */
public class AndAnotherDoubleCheckedLockingExample
{

    private static Object instance;

    public static Object getInstance()
    {
        if (instance == null)
        {
            synchronized (AnotherDoubleCheckedLockingExample.class)
            {
                if (instance == null)
                {
                    instance = new Object();
                }
            }
        }

        return instance;
    }

}
