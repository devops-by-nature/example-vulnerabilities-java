package org.carlspring.examples.vulnerabilities;

import java.io.File;
import java.nio.file.Files;

/**
 * Vulnerability: Path Traversal (user-controlled file path).
 *
 * @author carlspring
 */
public class PathTraversalExample
{

    public String readFile(String baseDir, String userProvidedPath) throws Exception
    {
        File f = new File(baseDir, userProvidedPath); // ../ can escape baseDir
        return Files.readString(f.toPath());
    }

}
