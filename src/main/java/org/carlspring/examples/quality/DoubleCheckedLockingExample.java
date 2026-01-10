package org.carlspring.examples.quality;

/**
 * Code Quality: Double-checked locking is not thread-safe
 *
 * @author carlspring
 */
public class DoubleCheckedLockingExample
{

    private static Object instance;

    public static Object getInstance()
    {
        if (instance == null)
        {
            synchronized (DoubleCheckedLockingExample.class)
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
